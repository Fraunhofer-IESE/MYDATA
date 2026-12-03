# ![](../assets/images/code-commit.svg) Migration Guides

## Migration from MYDATA Control Technologies 3.x to 4.0

### Prerequisites
* MYDATA Control Technologies 4.0 requires at least Spring 5 (e.g., 5.2.5.RELEASE).
Make sure, that the Spring dependencies in your Project are at least Spring 5.
Example packages: org.springframework.spring-beans, org.springframework.spring-webmvc
* MYDATA Control Technologies 4.0 requires at least Spring Boot 2.2.4.RELEASE.
Example packages: org.springframework.boot.spring-boot-test
* MYDATA Control Technologies 4.0 requires at least Gson 2.8.6 (package com.google.code.gson.gson).

### Step by Step Migration
- Update the version property in the `properties` section of your `pom.xml` file.

```xml
<mydata.version>4.0.0</mydata.version>
```

- Update the Maven artifact names used in MYDATA 4.0 according to the artifact names documented in that release; do not use the 5.0 `mydata-*` coordinates in this historical migration step.

- `Alive check url` is not longer necessary and developers should not use it any longer and remove it throughout the code and properties.

- Change the PMP url by removing the `/ws` at the end, so that just the server name and port remains.

- Replace all old imports (package names changed from ind2uce to mydata). Commonly used imports are now:

```java
import de.fraunhofer.iese.mydata.policy.event.Event;
import de.fraunhofer.iese.mydata.policy.exception.EvaluationUndecidableException;
import de.fraunhofer.iese.mydata.policy.exception.InhibitException;

```

- When replacing the old imports, consider replacing the PEP calls too. With MYDATA Control Technologies 4.0 there are a few helper (like [MyDataUtil](../api-sdk/de/fraunhofer/iese/mydata/sdk/util/MyDataUtil.html) that enable an easier handling of PEPs (see also [Using a custom PEP](../sdk/howto_library.html#_enforce_data_using_a_custom_reactive_pep)):

```java
MyPep myPep = ...;
User u = new User("John Doe");
final User enforcedUser;
try {
  final Event enforcedEvent = MyDataUtil.checkedBlockingGet(myPep.enforceUser(user));
  enforcedUser = (User) enforcedEvent.getValueForName("user");
} catch (IOException e) {
  throw new AccessPermissionDeniedException("There is a problem with the communication channel to the PDP. This will result in inhibition.", e);
} catch (InhibitException e) {
  final String msg = e.getMessage();
  throw new AccessPermissionDeniedException("PDP decided to inhibit the access" + (msg != null ? ": " + msg : "."), e);
} catch (EvaluationUndecidableException e) {
  throw new AccessPermissionDeniedException("PDP reported that the evaluation is undecidable. This will result in inhibition.", e);
} catch (RuntimeException e) { // catch any other RuntimeExceptions
  LOG.error("Exception occured", e);
  throw new AccessPermissionDeniedException("Internal error, have a look into the log files. For now: This will result in inhibition.");
}
System.out.println(enforcedUser.getName());
```

- In your PEP definition, remove old annotations like `@PEPServiceDescription` or `@ProvidedModifiers`. Replace them with `@Modifiers` in case you want to scan all your packages for available modifiers. `@Modifiers(packageNames = {"de.fraunhofer.iese.mydata.sdk.pep.modifiers"})` will limit the search scope and provides a better performance. Relevant imports in PEPs are:

```java
import de.fraunhofer.iese.mydata.policy.event.Event;
import de.fraunhofer.iese.mydata.reactive.common.EventParameter;
import de.fraunhofer.iese.mydata.reactive.common.EventSpecification;
import de.fraunhofer.iese.mydata.reactive.common.Modifiers;
import io.reactivex.rxjava3.core.Observable;
```

- Also in your PEP definition, remove the no longer valid `scope` parameter from the `@EventSpecification`

- Where ever you instantiate and use the `Event` class, remove the usage of the `scope` from the constructor.

- MYDATA Control Technologies 4.0 replaced the `scope` by `solutionId`. For consistency reasons, you can rename existing variable names.

> ℹ️
> The `solutionId`, `componentId` and `clientId` needs to be written in lowercase.

- Replace the initialization of the MYDATA Control Technologies environment according to your needs. In MYDATA Control Technologies 4.0, there are several modes available that are initialized differently. Please read the manual pages to learn all about it: [Working with the library](../sdk/howto_library.html#_working_with_the_library)

- For non Spring Boot applications, the registration of a custom PEP is different. Learn more about it in the manual: [Register a custom PEP](../sdk/howto_library.html#_enforce_data_using_a_custom_reactive_pep)

## Migration from MYDATA Control Technologies 4.x to 5.0

### Maven artifacts

MYDATA Control Technologies 5.0 introduces the `mydata-*` artifact names. Update your dependencies as follows:

| 4.x artifact | 5.0 artifact |
|---|---|
| `core` | `mydata-core` |
| `pdp` | `mydata-pdp` |
| `connectors-rest` | `mydata-connectors-rest` |
| `sdk` | `mydata-sdk` |
| `sdk-spring` | `mydata-sdk-spring` |

Example:

```xml
<properties>
  <mydata.version>5.0.0</mydata.version>
</properties>

<dependency>
  <groupId>de.fraunhofer.iese.mydata</groupId>
  <artifactId>mydata-sdk</artifactId>
  <version>${mydata.version}</version>
</dependency>
```

For Spring applications, replace `sdk-spring` with `mydata-sdk-spring`. `mydata-pdp` remains optional; add `mydata-pdp` explicitly when using a local operational mode or Event History.

### Java packages

Update imports for the 5.0 package structure:

| 4.x package area | 5.0 package area |
|---|---|
| `de.fraunhofer.iese.mydata` (SDK root classes) | `de.fraunhofer.iese.mydata.sdk` |
| `de.fraunhofer.iese.mydata.pep.*` | `de.fraunhofer.iese.mydata.sdk.pep.*` |
| `de.fraunhofer.iese.mydata.reactive.*` | `de.fraunhofer.iese.mydata.sdk.reactive.*` |
| `de.fraunhofer.iese.mydata.util.*` | `de.fraunhofer.iese.mydata.sdk.util.*` |
| `de.fraunhofer.iese.mydata.autoconfiguration.*` | `de.fraunhofer.iese.mydata.sdk.spring.autoconfiguration.*` |

For example:

```java
import de.fraunhofer.iese.mydata.sdk.IMyDataEnvironment;
import de.fraunhofer.iese.mydata.sdk.spring.eventhistory.EnableEventHistory;
```

After updating imports and dependencies, remove stale compiled classes or rebuild the application cleanly so that 4.x classes are not retained on the classpath.
