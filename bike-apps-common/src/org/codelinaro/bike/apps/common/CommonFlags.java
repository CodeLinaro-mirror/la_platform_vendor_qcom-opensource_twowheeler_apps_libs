/*
 * Copyright 2019 The Android Open Source Project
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

package org.codelinaro.bike.apps.common;


import android.content.Context;
import android.content.res.Resources;

import androidx.annotation.NonNull;

import org.codelinaro.bike.ui.utils.CarUiUtils;

/** Singleton class regrouping common library feature flags. */
public class CommonFlags {

    @SuppressWarnings("StaticFieldLeak") // We store the application context, not an activity.
    private static CommonFlags sInstance;

    /** Returns the singleton. */
    public static CommonFlags getInstance(Context context) {
        if (sInstance == null) {
            sInstance = new CommonFlags(context);
        }
        return sInstance;
    }

    private final Context mApplicationContext;
    private Boolean mFlagImproperImageRefs;

    private CommonFlags(@NonNull Context context) {
        mApplicationContext = context.getApplicationContext();
    }

    /**
     * Returns whether improper image references should be flagged (typically tinting the images
     * in red with {@link R.color.improper_image_refs_tint_color}. This special mode is intended for
     * third party app developers so they can notice quickly that they are sending improper image
     * references. Such references include :
     * <li>remote image instead of a local content uri</li>
     * <li>bitmap sent over the binder instead of a local content uri</li>
     * <li>bitmap icon instead of a vector drawable</li>
     * <p/>
     *
     * To activate, either overlay R.bool.flag_improper_image_references to true, or use adb:
     * <code>
     *     adb root
     *     adb shell setprop org.codelinaro.bike.apps.common.FlagNonLocalImages 1
     *     adb shell am force-stop APP_PACKAGE # eg: APP_PACKAGE= org.codelinaro.bike.media
     * </code>
     */
    public boolean shouldFlagImproperImageRefs() {
        if (mFlagImproperImageRefs == null) {
            Resources res = mApplicationContext.getResources();
            mFlagImproperImageRefs = res.getBoolean(R.bool.flag_improper_image_references)
                    || "1".equals(CarUiUtils.getSystemProperty(res,
                    R.string.flag_non_local_images_system_property_name));
        }
        return mFlagImproperImageRefs;
    }
}
