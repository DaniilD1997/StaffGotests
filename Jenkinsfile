timeout(15) {
    node("windowsAgent") {
        checkout scm: [
                    $class: 'GitSCM',
                    branches: [[name: 'New-branch']],
                    userRemoteConfigs:[[
                            credentialsId: '4b8b6c4e-6010-4dbf-9742-0094dbc621ed',
                            url: 'git@gitlab.com:staff-go/staffgotests.git'
                    ]]
        ]

        catchError(buildResult: 'UNSTABLE', stageResult: 'UNSTABLE') {
         script {
                            if (isUnix()) {
                                sh 'export LANG=en_US.UTF-8'
                            } else {
                                bat 'chcp 65001'
                            }
                        }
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