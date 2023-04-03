/*
 * Copyright (C) 2021 The Android Open Source Project
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *      http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
/*
 * Changes from Qualcomm Innovation Center are provided under the following license:
 *
 * Copyright (c) 2023 Qualcomm Innovation Center, Inc. All rights reserved.
 * SPDX-License-Identifier: BSD-3-Clause-Clear
 */
package org.codelinaro.bike.ui.recyclerview;

import android.widget.LinearLayout;

import androidx.annotation.IntDef;
import androidx.recyclerview.widget.RecyclerView.LayoutManager;

import org.codelinaro.bike.ui.recyclerview.CarUiRecyclerView.CarUiRecyclerViewLayout;
import org.codelinaro.bike.ui.recyclerview.CarUiRecyclerView.Size;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/**
 * CarUi proxy class for {@link LayoutManager}
 */
public interface CarUiLayoutStyle {

    @IntDef({HORIZONTAL, VERTICAL})
    @Retention(RetentionPolicy.SOURCE)
    @interface Orientation {
    }
    int HORIZONTAL = LinearLayout.HORIZONTAL;
    int VERTICAL = LinearLayout.VERTICAL;

    /** Returns number of recyclerview spans */
    int getSpanCount();

    /** Returns {@link CarUiRecyclerViewLayout} */
    @CarUiRecyclerViewLayout
    int getLayoutType();

    /** Returns layout direction {@link Orientation} */
    @Orientation
    int getOrientation();

    /** Returns true if layout is reversed */
    boolean getReverseLayout();

    /** Returns CarUiRecyclerView size */
    @Size
    int getSize();
}
