// Make sure Surefire ran the JUnit 5 tests (the JUnit 4 provider would find none and still pass)
def report = new File(basedir, 'target/surefire-reports/TEST-info.freelibrary.sample.JUnitBomTest.xml')
assert report.isFile()

def suite = new groovy.xml.XmlSlurper().parse(report)
assert suite.@tests.toInteger() == 3
assert suite.@failures.toInteger() == 0
assert suite.@errors.toInteger() == 0
assert suite.@skipped.toInteger() == 0

// This project declares no PMD or Checkstyle plugin, so neither should run (both are opt-in for child projects)
assert !new File(basedir, 'target/pmd.xml').exists()
assert !new File(basedir, 'target/checkstyle-result.xml').exists()
