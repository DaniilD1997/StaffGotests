timeout(15) {
    node("windowsAgent") {
        environment {
                JAVA_TOOL_OPTIONS = '-Dfile.encoding=UTF-8 -Dstdout.encoding=UTF-8 -Dstderr.encoding=UTF-8'
            }
        checkout scm: [
                    $class: 'GitSCM',
                    branches: [[name: 'New-branch']],
                    userRemoteConfigs:[[
                            credentialsId: '4b8b6c4e-6010-4dbf-9742-0094dbc621ed',
                            url: 'git@gitlab.com:staff-go/staffgotests.git'
                    ]]
        ]

        catchError(buildResult: 'UNSTABLE', stageResult: 'UNSTABLE') {
            labelledShell(label: 'Run tests', script: '''
                mkdir -p folderTests
                chmod +x gradlew
                ./gradlew clean myTags -x test -DcustomTags=UI --continue
            ''')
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