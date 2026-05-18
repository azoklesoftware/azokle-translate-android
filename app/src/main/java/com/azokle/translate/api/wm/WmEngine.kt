/*
 * Copyright (c) 2025 Azokle Private Limited
 *
 * This program is free software: you can redistribute it and/or modify
 * it under the terms of the GNU General Public License as published by
 * the Free Software Foundation, either version 3 of the License, or
 * (at your option) any later version.
 *
 * This program is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
 * GNU General Public License for more details.
 *
 * You should have received a copy of the GNU General Public License
 * along with this program.  If not, see <https://www.gnu.org/licenses/>.
 */

package com.azokle.translate.api.wm

import com.azokle.translate.api.wm.obj.WmTranslationRequest
import com.azokle.translate.const.ApiKeyState
import com.azokle.translate.db.obj.Language
import com.azokle.translate.obj.Translation
import com.azokle.translate.util.RetrofitHelper
import com.azokle.translate.util.TranslationEngine
import java.util.*

class WmEngine: TranslationEngine(
    name = "MinT",
    apiKeyState = ApiKeyState.DISABLED,
    supportsSimTranslation = true,
    autoLanguageCode = null,
    defaultUrl = "https://translate.wmcloud.org/",
    urlModifiable = true
) {
    lateinit var api: WikimediaMinT

    override fun createOrRecreate(): TranslationEngine = apply {
        api = RetrofitHelper.createApi(this)
    }

    override suspend fun getLanguages(): List<Language> {
        val json = api.getLanguages()
        return json.entries.map {
            val languageName = runCatching { Locale.forLanguageTag(it.key).displayName }.getOrNull()
            Language(it.key, languageName ?: it.key)
        }
    }

    override suspend fun translate(query: String, source: String, target: String): Translation {
        val response = api.translate(source, target, WmTranslationRequest(query))
        return Translation(response.translation)
    }
}