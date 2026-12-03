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

package de.fraunhofer.iese.mydata.pdp.language.model.function.bool;

import de.fraunhofer.iese.mydata.core.exception.InvalidEntityException;
import de.fraunhofer.iese.mydata.pdp.language.model.ParameterListAdapter;
import de.fraunhofer.iese.mydata.core.policy.parameter.DataObject;

import jakarta.xml.bind.annotation.XmlAttribute;
import jakarta.xml.bind.annotation.XmlRootElement;
import jakarta.xml.bind.annotation.adapters.XmlJavaTypeAdapter;

import java.util.ArrayList;

/**
 * The Class PipOperator.
 */
@XmlRootElement
@SuppressWarnings({
    "javadoc", "rawtypes"
})
public class PipOperatorList extends PipOperator<ArrayList> {

  public PipOperatorList() throws InvalidEntityException {
    this.returnType = ArrayList.class;
  }

  @XmlAttribute(name = "default")
  @Override
  @XmlJavaTypeAdapter(ParameterListAdapter.class)
  public ArrayList getDefaultValue() {
    return super.getDefaultValue();
  }

  @Override
  public void setDefaultValue(ArrayList defaultValue) {
    super.setDefaultValue(defaultValue);
    super.setDefaultReturnValue(new DataObject<>(defaultValue, ArrayList.class));
  }
}
