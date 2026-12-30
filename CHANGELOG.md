## Change log
----------------------

Version 7.0-SNAPSHOT
-------------

CHANGED:

- update of gradle to new version 9.9.4
- update of gradle plugins: grgit to version 5.3.4, version-catalog-update to 1.1.3; versions keeps its version 0.67.0 under its new id
  'io.github.ben-manes.versions'
- the library needs JDK 25 now, 6.1 needed 17
- the jar no longer contains `test.properties`, `test_en_GB.properties` and `test_de_DE.properties`.
  They are the tests' bundles and sat in `src/main/resources`, so every consumer had a bundle named
  `test` on its classpath; they are in `src/test/resources` now. No consumer under astrapi69 reads
  them, checked in the issue (#28)
- every public member carries its Javadoc, and a Javadoc error or warning breaks the build: 104 members had
  none or an incomplete one, among them everything Lombok generated for the six model classes. These six
  (`BundleKey`, `ResourceBundleKey`, `KeyValueLists`, `KeySearchBean`, `UsedKeysSearchResult`,
  `UnusedKeysSearchResult`) are written out now; their public and protected members, texts, hash values and
  serialized form are the same (#58)
- the javadoc jar holds no web fonts any more, which made it about 4 MB larger; the pages use the fonts of the system

REMOVED:

- the dependencies gson-extensions, json-extensions and snakeyaml, which no class of this library used. A
  consumer that uses one of them without declaring it has to declare it now, gson-extensions among them for
  the conversion between JSON and properties (#34)

FIXED:

- the Javadoc jar no longer depends on the language of the machine that builds it (#58)
- `ResourceBundleExtensions.getStringQuietly` returns an empty default for a missing key, not the warning
  text `Warning:!!!Missing key is '<key>'!!!`. For a caller this means: `""` as the default shows nothing;
  whoever wants the warning passes `null` or no default (#60)


Version 6.1
-------------

CHANGED:

- releases go to Maven Central through the Central Portal, as in the rest of the family: the
  `com.gradleup.nmcp` plugin uploads, the maintainer releases each deployment in the Portal, and a
  `RELEASE-*` tag runs the new `publish.yml`. The OSSRH staging endpoint this project published to
  is shut down; its settings are gone, and snapshots resolve from the Central Portal's snapshot
  repository (#23)

FIXED:

- apostrophes in a value were lost: `ResourceBundleExtensions.getStringQuietly(bundle, key, defaultValue)`
  and the other variants without parameters ran the value through `MessageFormat`, which reads an
  apostrophe as the start of a quoted section, so `don't` came back as `dont`; and the variants with
  parameters formatted the value twice, so a doubled apostrophe was lost as well and `''{0}''` came back
  without its quotes. A value read without parameters now comes back as the bundle holds it, and one
  read with parameters is formatted once (#21). For a caller this means: a value read without
  parameters that holds `''` comes back with both apostrophes, and one that holds `{0}` keeps it
  instead of turning it into `null`

Version 6.0
-------------

ADDED:

- new module-info.java file for modularization
- new libs.versions.toml file for new automatic catalog versions update
- new class PropertiesExtensions that provides helper methods for Properties objects

CHANGED:

- update of JDK to version 17
- update of gradle version to 8.10.2
- update of gradle-plugin dependency com.github.ben-manes.versions.gradle.plugin to new version 0.51.0
- update of gradle-plugin dependency com.diffplug.spotless:spotless-plugin-gradle to new version 7.0.0.BETA2
- update of dependency lombok version to 1.18.34
- update of dependency silly-collection to new minor version 28
- update of dependency file-worker version to 17.4
- update of test dependency test-object version to 9
- update of test dependency testng version to 7.10.2
- update of dependency silly-io version to 3
- update of dependency json-extensions version to 3
- remove of unused class NgxTranslateJsonFileToPropertiesFile
- replaced obsolete package.html with package-info.java files

Version 5
-------------

ADDED:

- new gradle-plugin com.diffplug.spotless:spotless-plugin-gradle in version 6.11.0

CHANGED:

- update of JDK to newer version 11
- update of gradle version to 7.5.1
- update of gradle-plugin dependency com.github.ben-manes.versions.gradle.plugin to new version 0.43.0
- update of gradle-plugin dependency org.ajoberstar.grgit:grgit-gradle to new version 5.0.0
- update of dependency lombok version to 1.18.24
- update of dependency silly-collection to new minor version 20.1
- update of dependency jobj-core version to 7
- update of dependency file-worker version to 11.4
- update of dependency snakeyaml version to 1.33
- update of test dependency test-object version to 7.1
- update of test dependency jobj-contract-verifier version to 4
- update of test dependency testng version to 7.6.1

Version 4.4
-------------

ADDED:

- new gradle-plugin org.ajoberstar.grgit:grgit-gradle in version 4.1.1 for create git tags
- new gradle options for improve gradle build performance
- new methods for split properties keys to parts in List and to concatenate properties parts back again

CHANGED:

- update gradle to new version 7.3.3
- update of com.github.ben-manes.versions.gradle.plugin to new version 0.41.0
- update of dependency jobj-core version to 5.2
- update of dependency file-worker version to 8.1
- update of dependency snakeyaml version to 1.30
- update of test dependency test-objects version to 5.7
- update of test dependency jobj-contract-verifier version to 3.5
- update of test dependency testng version to 7.5

Version 4.3
-------------

CHANGED:

- downgrade to openjdk8

Version 4.2
-------------

ADDED:

- new class PropertiesKeyExtensions provides methods for split properties keys to parts and to concatenate properties parts back again
- new class NgxTranslateJsonFileToPropertiesFile that can convert a ngx-translate json file to a java properties file
  with the corresponding line number
- new dependency jsonExtensions in the version 1.2
- new dependency gsonExtensions in the version 1.5

CHANGED:

- update of dependency file-worker version to 8

Version 4.1
-------------

ADDED:

- new dependency throw-able added in version 1.7

CHANGED:

- update of gradle to new version 7.2
- changed to new package io.github.astrapi69
- increase code coverage
- update of dependency lombok version to 1.18.22
- update of dependency snakeyaml version to 1.29
- update of dependency file-worker version to 5.10
- update of dependency commons-io version to 2.11.0
- update of dependency silly-collections version to 18
- update of dependency silly-io version to 1.6
- update of dependency silly-beans version to 1.2
- update of dependency jobj-core version to 3.9
- update of test dependency test-objects version to 5.5
- update of test dependency meanbean-factories version to 1.3
- update of test dependency testng version to 7.4.0

Version 4
-------------

ADDED:

- new method for get Locale object from language code and country code
- added new constant for a regular expression pattern that can find comments in properties file
- new idea run configurations for gradle builds created

CHANGED:

- update jdk from version 8 to 11
- update of gradle to new version 6.7.1

- update of dependency lombok version to 1.18.16
- update of dependency snakeyaml version to 1.27
- update of dependency file-worker version to 5.7
- update of dependency commons-io version to 2.8.0
- update of dependency silly-collections version to 8.4
- update of dependency silly-io version to 1.3
- update of dependency silly-beans version to 1.1
- update of dependency jobj-core version to 3.6
- update of test dependency test-objects version to 5.3
- update of test dependency meanbean-factories version to 2
- update of test dependency testng version to 7.3.0
- remove of test dependency junit version
- remove of test dependency mockito-core
- tagged method getLocale with country code as deprecated
- deleted obsolete eclipse launch scripts
- extracted project properties to gradle.properties
- extracted project gradle plugin versions to buildscript.ext area in gradle.properties

Version 3.2
-------------

ADDED:

- added gradle nature to project

CHANGED:

- changed from mvn module project to simple project
- removed maven nature

Version 3.1
-------------

ADDED:

- new dependency jobj-core added in version 3.1

CHANGED:

- update of test-objects version to 5.2
- update of jobject-clone version to 3.1.2
- update of jobj-contract-verifier version to 3.1.2

Version 3.0.3
-------------

ADDED:

- new dependency silly-beans added in version 1

CHANGED:

- removed dependency jcommons-lang

Version 3.0.2
-------------

ADDED:

- new dependency silly-io added in version 1.1

CHANGED:

- update of parent version to 4.8
- update of jcommons-lang to 5.2.1
- update of jobject-extensions to 3.1.1
- update of file-worker version to 5.2
- update of nv-i18n version to 1.25

Version 3.0.1
-------------

CHANGED:

- update of parent version to 4.4
- update of jcommons-lang to 5.1
- update of silly-collections version to 5
- update of jobject-extensions to 2.5
- update of file-worker version to 5.0.1
- update of meanbean-factories to 1.1.1
- removed logging dependencies

Version 3
-------------

CHANGED:

- update of parent version to 4.1
- update of jcommons-lang to 4.35
- update of silly-collections version to 4.33
- update of jobject-extensions to 1.12
- update of file-worker version to 4.23

Version 2.22
-------------

CHANGED:

- update of parent version to 4
- update of jcommons-lang to 4.34
- update of test-objects version to 4.28
- update of silly-collections version to 4.31
- update of jobject-extensions to 1.11
- update of meanbean-factories to 1.1

Version 2.21
-------------

CHANGED:

- update of parent version to 3.11
- removed unneeded .0 at the end of version
- update of file-worker version to 4.20
- update of silly-collections version to 4.28.0

Version 2.20.0
-------------

CHANGED:

- update of parent version to 3.10.0
- overload method getCountryName with new parameter defaultCountryName
- update of silly-collections version to 4.27.0
- update of test-objects version to 4.24.0
- update of jcommons-lang to 4.30.0
- update of jobject-extensions to 1.10.0

Version 2.19.0
-------------

ADDED:

- new method for format a pattern string with arguments in ResourceBundleExtensions
- new method for get the country name from a given country code
- new method for get the language name from a given language code

CHANGED:

- update of parent version to 3.9.0
- removed deprecated methods from class PropertiesFileExtensions
- update of silly-collections version to 4.25.0
- update of test-objects version to 4.23.0

Version 2.18.0
-------------

ADDED:

- new unit tests

CHANGED:

- update of parent version and of dependencies versions
- javadoc extended and improved
- unit tests extended
- improve of code coverage

Version 2.17.0
-------------

ADDED:

- this changelog file
- provide package.html for the javadoc of new packages
- Donation buttons extended for paypal and bitcoin
- added new meanbean dependency for better unit testing of beans

CHANGED:

- update of parent version and of dependencies versions
- javadoc extended and improved

Notable links:
[keep a changelog](http://keepachangelog.com/en/1.0.0/) Don’t let your friends dump git logs into changelogs
