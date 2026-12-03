## Description

Sample JAR file with Groovy, ANT and PCT

## Download

From Maven Central: https://repo1.maven.org/maven2/eu/rssw/pct/groovy-pct/

## Smoke test

The sample script exercises the Groovy command-line parser, Ant integration,
PCT compilation, and running an OpenEdge procedure with an output parameter.
It generates a small ABL procedure and does not require a database. A local
OpenEdge installation with a compiler license is required.

```shell
java -jar groovy-pct-232.jar examples/smoke-test.groovy --dlc /path/to/openedge
```

On Windows PowerShell, provide the OpenEdge directory with `$env:DLC`:

```powershell
java -jar groovy-pct-232.jar examples/smoke-test.groovy --dlc $env:DLC
```

The generated source and compiled procedure are written under
`build/groovy-pct-smoke`.
