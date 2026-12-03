@picocli.groovy.PicocliScript

import groovy.ant.AntBuilder
import groovy.cli.picocli.CliBuilder
import picocli.CommandLine.Option
import groovy.transform.Field

@Option(names = ["--dlc"], description = "OpenEdge installation directory", required = true)
@Field String dlc

def dlcHome = new File(dlc as String).canonicalFile
if (!dlcHome.isDirectory()) {
    throw new IllegalArgumentException("OpenEdge installation directory does not exist: ${dlcHome}")
}

def workDir = new File('build/groovy-pct-smoke').canonicalFile
def sourceDir = new File(workDir, 'src')
def outputDir = new File(workDir, 'classes')
sourceDir.mkdirs()
outputDir.mkdirs()

def procedureName = 'groovyPctSmoke.p'
new File(sourceDir, procedureName).text = '''\
DEFINE OUTPUT PARAMETER smokeResult AS CHARACTER NO-UNDO.
ASSIGN smokeResult = "groovy-pct-ok".
RETURN "0".
'''

def ant = new AntBuilder()
ant.taskdef(resource: 'PCT.properties')

ant.PCTCompile(dlcHome: dlcHome.absolutePath, destDir: outputDir.absolutePath) {
    fileset(dir: sourceDir.absolutePath) {
        include(name: '*.p')
    }
}

ant.PCTRun(procedure: procedureName, dlcHome: dlcHome.absolutePath) {
    Propath {
        pathelement(location: outputDir.absolutePath)
    }
    OutputParameter(name: 'smokeResult')
}

def result = ant.project.properties.smokeResult
assert result == 'groovy-pct-ok' : "Unexpected PCT output parameter: ${result}"
println "Groovy-PCT smoke test passed (output parameter: ${result})"
