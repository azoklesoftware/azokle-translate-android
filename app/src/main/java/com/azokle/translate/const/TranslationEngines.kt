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

package com.azokle.translate.const

import com.azokle.translate.api.ap.ApEngine
import com.azokle.translate.api.deepl.DeeplEngine
import com.azokle.translate.api.gl.GlEngine
import com.azokle.translate.api.lt.LTEngine
import com.azokle.translate.api.lv.LVEngine
import com.azokle.translate.api.mh.MhEngine
import com.azokle.translate.api.mm.MMEngine
import com.azokle.translate.api.or.OneRingEngine
import com.azokle.translate.api.po.PonsEngine
import com.azokle.translate.api.reverso.ReversoEngine
import com.azokle.translate.api.st.STEngine
import com.azokle.translate.api.wm.WmEngine

object TranslationEngines {
    val engines = listOf(

        LVEngine(),
        LTEngine(),
        DeeplEngine(),
        MMEngine(),
        ReversoEngine(),
        STEngine(),
        MhEngine(),
        WmEngine(),
        GlEngine(),
        ApEngine(),
        OneRingEngine(),
        PonsEngine()
    ).map {
        it.createOrRecreate()
    }

    fun updateAll() = engines.forEach { it.createOrRecreate() }
}
