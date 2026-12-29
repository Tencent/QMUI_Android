/*
 * Tencent is pleased to support the open source community by making QMUI_Android available.
 *
 * Copyright (C) 2026 ff66ccff. All rights reserved.
 *
 * Licensed under the MIT License (the "License"); you may not use this file except in
 * compliance with the License. You may obtain a copy of the License at
 *
 * http://opensource.org/licenses/MIT
 *
 * Unless required by applicable law or agreed to in writing, software distributed under the License is
 * distributed on an "AS IS" BASIS, WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND,
 * either express or implied. See the License for the specific language governing permissions and
 * limitations under the License.
 */

package com.qmuiteam.qmui.layout;

import android.content.Context;
import android.view.View;
import android.view.View.MeasureSpec;

import androidx.test.platform.app.InstrumentationRegistry;

import org.junit.Before;
import org.junit.Test;

import static org.junit.Assert.assertEquals;

public class QMUILayoutHelperTest {
    private QMUILayoutHelper mHelper;

    @Before
    public void setUp() {
        Context context = InstrumentationRegistry.getInstrumentation().getTargetContext();
        mHelper = new QMUILayoutHelper(context, null, 0, new View(context));
        mHelper.setHeightLimit(80);
    }

    @Test
    public void exactHeightIsCappedWithoutWidthLimit() {
        int spec = mHelper.getMeasuredHeightSpec(MeasureSpec.makeMeasureSpec(200, MeasureSpec.EXACTLY));
        assertEquals(80, MeasureSpec.getSize(spec));
        assertEquals(MeasureSpec.EXACTLY, MeasureSpec.getMode(spec));
    }

    @Test
    public void atMostHeightIsIndependentOfWidthLimit() {
        mHelper.setWidthLimit(120);
        int spec = mHelper.getMeasuredHeightSpec(MeasureSpec.makeMeasureSpec(200, MeasureSpec.AT_MOST));
        assertEquals(80, MeasureSpec.getSize(spec));
        assertEquals(MeasureSpec.AT_MOST, MeasureSpec.getMode(spec));
    }
}
