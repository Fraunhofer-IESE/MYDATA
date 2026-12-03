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

package de.fraunhofer.iese.mydata.sdk.pep.enforce;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

import de.fraunhofer.iese.mydata.sdk.util.DataFactory;
import de.fraunhofer.iese.mydata.sdk.util.User;
import de.fraunhofer.iese.mydata.core.component.ComponentId;
import de.fraunhofer.iese.mydata.core.component.information.method.InputParameterDescription;
import de.fraunhofer.iese.mydata.core.component.information.method.PepInterfaceDescription;
import de.fraunhofer.iese.mydata.sdk.pep.EventBuilder;
import de.fraunhofer.iese.mydata.sdk.pep.MockedPdpPmp;
import de.fraunhofer.iese.mydata.sdk.pep.PolicyEnforcementPoint;
import de.fraunhofer.iese.mydata.sdk.pep.common.DecisionEnforcer;
import de.fraunhofer.iese.mydata.sdk.pep.modifiers.basic.ReplaceModifierMethod;
import de.fraunhofer.iese.mydata.core.policy.decision.AuthorizationDecision;
import de.fraunhofer.iese.mydata.core.policy.decision.DecisionId;
import de.fraunhofer.iese.mydata.core.policy.decision.Modifier;
import de.fraunhofer.iese.mydata.core.policy.decision.ModifierEngine;
import de.fraunhofer.iese.mydata.core.policy.event.ActionId;
import de.fraunhofer.iese.mydata.core.policy.event.Event;
import de.fraunhofer.iese.mydata.core.policy.parameter.ModifierList;
import de.fraunhofer.iese.mydata.core.policy.parameter.Parameter;

import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

class PrimitiveReplacePepJunitTest extends AbstractModifierTest {

  private static List<PepInterfaceDescription> getPepInterfaceDescription() {
    final List<PepInterfaceDescription> pepInterfaceDescriptions = new ArrayList<>();

    final InputParameterDescription userInputParameterDescription = new InputParameterDescription(
        "user", "this is description of User", User.class);
    final InputParameterDescription messageInputParameterDescription = new InputParameterDescription(
        "message", "this is description of message", String.class);
    final List<InputParameterDescription> inputParameterDescriptions = new ArrayList<>();
    inputParameterDescriptions.add(userInputParameterDescription);
    inputParameterDescriptions.add(messageInputParameterDescription);
    final PepInterfaceDescription pepInterfaceDescription = new PepInterfaceDescription(
        new ActionId("urn:solution:ind2uce:test"), true, "", inputParameterDescriptions);
    pepInterfaceDescriptions.add(pepInterfaceDescription);
    return pepInterfaceDescriptions;
  }

  @Override
  protected AuthorizationDecision getAuthorizationDecision() {
    final AuthorizationDecision pdpAuthorizationDecision = mock(AuthorizationDecision.class);
    final ModifierList modifierList = new ModifierList();
    final Modifier messageModifier = new Modifier("message");
    final ModifierEngine appendModifierEngine = new ModifierEngine("replace");
    appendModifierEngine.addParameter(new Parameter<>("replaceWith", "Riedelberg"));
    messageModifier.addEngine(appendModifierEngine);
    modifierList.add(messageModifier);
    when(pdpAuthorizationDecision.getModifiers()).thenReturn(modifierList);
    when(pdpAuthorizationDecision.getId()).thenReturn(new DecisionId("urn:decision:remotePDP"));
    when(pdpAuthorizationDecision.isEventAllowed()).thenReturn(true);

    return pdpAuthorizationDecision;
  }

  @Test
  void primitiveTypeWithReplaceModifier() throws Exception {
    final DecisionEnforcer decisionEnforcer = new JsonPathDecisionEnforcer();
    decisionEnforcer.addModificationMethod(new ReplaceModifierMethod());
    final PolicyEnforcementPoint policyEnforcementPoint = new PolicyEnforcementPoint(
        this.mockedMyDataEnvironment, decisionEnforcer,
        new ComponentId("urn:component:ind2uce:pep:test"), getPepInterfaceDescription(),
        MockedPdpPmp.getMethodInterfaceDescription(), true);
    final User user = DataFactory.getUser();
    final Event event = new EventBuilder(new ActionId("urn:action:ind2uce:junit"))
        .withParameter("message", "Dortmund", String.class).withParameter("user", user, User.class)
        .getEvent();
    policyEnforcementPoint.enforce(event);
    final String modifiedString = (String) event.getParameterForName("message").getValue();
    assertEquals("Riedelberg", modifiedString);
  }

}
