def buildLog = new File(basedir, 'build.log').getText('UTF-8')
assert buildLog.contains('Failed during checkstyle execution') || buildLog.contains('Checkstyle violation')
