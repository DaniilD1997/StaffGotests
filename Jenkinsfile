currentBuild.displayName = "${BRANCH} ${TAGS}"
def nodeName = "${NODE}"
timeout(15) {
    node(nodeName) {

        checkout scm: [
                    $class: 'GitSCM',
                    branches: [[name: 'New-branch']],
                    userRemoteConfigs:[[
                            credentialsId: '4b8b6c4e-6010-4dbf-9742-0094dbc621ed',
                            url: 'git@gitlab.com:staff-go/staffgotests.git'
                    ]]
        ]

        catchError(buildResult: 'UNSTABLE', stageResult: 'UNSTABLE') {
            withEnv(['JAVA_TOOL_OPTIONS=-Dfile.encoding=UTF-8 -Dstdout.encoding=UTF-8 -Dstderr.encoding=UTF-8']) {
            labelledShell(label: 'Run tests', script: '''
                sh 'rm -f src/test/resources/FailedTests.txt'
                ./gradlew --stop
                mkdir -p folderTests
                chmod +x gradlew
                ./gradlew clean myTags -x test -DcustomTags=UI --continue
            ''')
        }
    }
        archiveArtifacts(artifacts: "src/test/resources/FailedTests.txt")

        allure([
                includeProperties: false,
                jdk: '',
                properties: [],
                reportBuildPolicy: 'ALWAYS',
                results: [[path: 'build/allure-results']]
        ])
    }
}