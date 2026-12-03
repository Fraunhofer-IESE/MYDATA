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

package de.fraunhofer.iese.mydata.sdk.spring.libtest;

import de.fraunhofer.iese.mydata.core.policy.event.Event;
import de.fraunhofer.iese.mydata.sdk.reactive.common.EventParameter;
import de.fraunhofer.iese.mydata.sdk.reactive.common.EventSpecification;
import de.fraunhofer.iese.mydata.sdk.reactive.common.PepServiceDescription;

import io.reactivex.rxjava3.core.Observable;

@PepServiceDescription(componentName = "libtestpep")
public interface LibTestPep {

  @EventSpecification(action = "read")
  Observable<Event> enforceRead(@EventParameter(name = "id") String id,
      @EventParameter(name = "data") Object data);

  @EventSpecification(action = "pip-test-1")
  Observable<Event> pipTest1(@EventParameter(name = "text") String text);

  @EventSpecification(action = "pip-test-2")
  Observable<Event> pipTest2(@EventParameter(name = "text") String text);

  @EventSpecification(action = "pxp-test-1")
  Observable<Event> pxpTest1(@EventParameter(name = "text") String text);

  @EventSpecification(action = "pxp-test-2")
  Observable<Event> pxpTest2(@EventParameter(name = "text") String text);

}
