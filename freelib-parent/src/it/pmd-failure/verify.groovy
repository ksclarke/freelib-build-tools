def buildLog = new File(basedir, 'build.log').getText('UTF-8')
assert buildLog.contains('PMD Failure') || buildLog.contains('pmd')
assert buildLog.contains('UnusedPrivateField')
