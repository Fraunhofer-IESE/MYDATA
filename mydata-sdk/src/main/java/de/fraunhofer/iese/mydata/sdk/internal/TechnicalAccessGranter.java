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

package de.fraunhofer.iese.mydata.sdk.internal;

import de.fraunhofer.iese.mydata.sdk.environment.IMyDataEnvironment;

/**
 * The TechnicalAccessGranter can provide programmatically access to the
 * {@link IMyDataEnvironmentTechnicalAccess} face of an
 * {@link IMyDataEnvironment} This utility shall only be used by MYDATA
 * Library-Developers and NOT by MYDATA Library Users.
 *
 * @see IMyDataEnvironmentTechnicalAccess
 */
public class TechnicalAccessGranter {
  private TechnicalAccessGranter() {
    throw new IllegalStateException("Utility class");
  }

  /**
   * Provides access to the {@link IMyDataEnvironmentTechnicalAccess} face of an
   * {@link IMyDataEnvironment}.
   *
   * @param myDataEnvironment the myDataEnvironment
   * @return the Technical Access Face of the MyDataEnvironment
   */
  public static IMyDataEnvironmentTechnicalAccess getTechnicalAccess(final IMyDataEnvironment myDataEnvironment) {
    if (!(myDataEnvironment instanceof IMyDataEnvironmentTechnicalAccess)) {
      throw new RuntimeException("Unsupported IMyDataEnvironment-Implementation");
    } else {
      return (IMyDataEnvironmentTechnicalAccess) myDataEnvironment;
    }
  }
}
