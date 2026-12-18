/*
 * Copyright (c) 2021-2025 Kingsrook, LLC
 * SPDX-License-Identifier: Apache-2.0
 */

/*
 * QQQ - Low-code Application Framework for Engineers.
 * Copyright (C) 2021-2025.  Kingsrook, LLC
 * 651 N Broad St Ste 205 # 6917 | Middletown DE 19709 | United States
 * contact@kingsrook.com
 * https://github.com/Kingsrook/
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     https://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package com.kingsrook.qbits.webperf.spi;


import java.io.Serializable;
import java.util.List;


/*******************************************************************************
 ** The public URLs to test (design §3.3). The default reads the site's
 ** sitemap (SitemapUrlSource). Implementations return absolute http(s) URLs on
 ** the site under test, never admin, preview or draft URLs.
 *******************************************************************************/
public interface UrlSource extends Serializable
{
   /*******************************************************************************
    ** The URLs to test, in a stable order, without duplicates.
    **
    ** @return the URLs
    ** @throws Exception when the source cannot be read (the sync records the
    **                   failure and changes nothing)
    *******************************************************************************/
   List<String> urls() throws Exception;
}
