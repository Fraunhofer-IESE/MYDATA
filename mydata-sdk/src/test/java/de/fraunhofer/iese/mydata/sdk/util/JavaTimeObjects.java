/*
 * =================================LICENSE_START=================================
 * MYDATA Control Technologies
 *
 * Copyright (C) 2016 - present Fraunhofer-Gesellschaft zur Foerderung der
 * angewandten Forschung e.V. acting on behalf of its Fraunhofer Institute
 * for Experimental Software Engineering (IESE)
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
 * =================================LICENSE_END===================================
 */

package de.fraunhofer.iese.mydata.sdk.util;

import java.time.OffsetDateTime;
import java.time.OffsetTime;
import java.time.ZoneOffset;

public class JavaTimeObjects {
  public ZoneOffset zoneOffset;
  public OffsetDateTime offsetDateTime;
  public OffsetTime offsetTime;

  public JavaTimeObjects() {
    zoneOffset = ZoneOffset.UTC;
    offsetDateTime = OffsetDateTime.now();
    offsetTime = OffsetTime.now();
  }
}
