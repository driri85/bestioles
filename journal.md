## TP 7

### 4

| Run     | Heure | Durée    | Lien du run  |
| ------- |-------|----------|--------------|
| prévu   | 00:48 | 2 min    | —            |
| 1er run | 00:48 | 1.05 min | 147915263263 |
| 2e run  | 00:49 | 47 sec   | 48190071580  |


## 5

1er run : maven cache is not found
2eme run: Cache restored from key: setup-java-Linux-x64-maven-25892b02d1c672b6be532c73e7e5cfed1dae98849844e9548fce73ef56c4cb18

## 7

```shell
[ERROR] Failed to execute goal org.apache.maven.plugins:maven-compiler-plugin:3.16.0:compile (default-compile) on project ***: Fatal error compiling: error: release version 27 not supported -> [Help 1]
```

### 9

```shell
{"version":"0.0.1-SNAPSHOT"}
```

### 10

```shell
Warning: No files were found with the provided path: traget/bestioles-*.jar. No artifacts will be uploaded.
```

couleur du job: vert


### pour aller plus loin

```shell
Stderr:
    None
 mariadb Pulling 

no matching manifest for windows(10.0.26100)/amd64 in the manifest list entries

```

## TP 08

### 1
| Test                                   | Préparé                                                | Exécuté                               | Vérifié                                            |
|----------------------------------------|--------------------------------------------------------|---------------------------------------|----------------------------------------------------|
| `parse_reads_the_three_numbers` (l. 15) | la chaîne `"1.4.2"`                                    | `Version.parse(...)`                  | `major() == 1`, `minor() == 4`, `patch() == 2`     |
| `next_minor_resets_the_patch` (l. 25)  | une version 1.4.2, obtenue par `Version.parse("1.4.2")` | `.nextMinor()`                        | le résultat s'écrit `"1.5.0"`                      |
| `compare_is_numeric` (l. 33)           | deux versions, 1.10.0 et 1.9.0                         | `compareTo(...)`                      | le résultat est `> 0`, donc 1.10.0 est après 1.9.0 |
| `parse_rejects_garbage` (l. 39)        | la chaîne mal formée `"1.4"`                           | `Version.parse("1.4")`, dans la lambda | une `IllegalArgumentException` est levée           |

### 2

| Moment  | Tests | Couverture `Version` | Couverture `App` |
| ------- |-------|----------------------|------------------|
| étape 2 | 4     | 72%                  | 0%               |
| étape 6 | 6     | 74%                  | 0%               |
| étape 8 | 7     | 82%                  | 0%               |


### 3

```shell
[ERROR] Failed to execute goal org.apache.maven.plugins:maven-compiler-plugin:3.13.0:testCompile (default-testCompile) on project projet-ci-cd: Compilation failure
[ERROR] /home/adrien/Nextcloud/Adrien/SDV/M1/CI-CD/bestioles/src/test/java/org/sebsy/cicd/VersionTest.java:[34,46] cannot find symbol
[ERROR]   symbol:   method nextMajor()
[ERROR]   location: class org.sebsy.cicd.Version
```

### 4

```shell
[INFO] Tests run: 5, Failures: 0, Errors: 0, Skipped: 0
```

### 7

Prediction: verify va crashé car couverture de version < 80%

```shell
[WARNING] Rule violated for class org.sebsy.cicd.Version: instructions covered ratio is 0.74, but expected minimum is 0.80
```

### 12

```shell
[ERROR] Low: Comparison of String objects using == or != in org.sebsy.cicd.App.health(HttpExchange) [org.sebsy.cicd.App] At App.java:[line 38] ES_COMPARING_STRINGS_WITH_EQ
```

### 13

```shell
Some checks were not successful
4 failing, 2 expected, 1 successful checks.
```

### Pour aller plus loin

```shell
[INFO] ------------------------------------------------------------------------
[ERROR] BUILD FAILURE
[INFO] ------------------------------------------------------------------------
[INFO] Total time:  3.255 s
[INFO] Finished at: 2026-12-08T15:58:24+01:00
[INFO] ------------------------------------------------------------------------
```
```shell
[ERROR] Failed to execute goal com.diffplug.spotless:spotless-maven-plugin:3.10.4:check (spotless) on project projet-ci-cd: Unable to format file /home/adrien/Nextcloud/Adrien/SDV/M1/CI-CD/projet-ci-cd/src/main/java/org/sebsy/cicd/App.java
[ERROR] Step 'palantir-java-format' found problem in 'App.java':
[ERROR] App.java:L19 palantir-java-format(palantir-java-format) error: java.lang.NoSuchFieldError: Class com.sun.tools.javac.tree.JCTree$JCCompilationUnit does not have member field 'com.sun.tools.javac.tree.EndPosTable endPositions' (...)
```

Pour mesurer comme SonarQube Cloud la couverture du seul code nouveau, et non de toute la classe, `jacoco:check` devrait connaître les lignes ajoutées ou modifiées depuis une référence (branche `main`, tag ou version précédente), donc avoir accès à l'historique Git.
