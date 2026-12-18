// A Jenkinsfule is a declarative way of providing Jenkins with instructions for your pipeline. It uses Groovy syntax
// and because it lives within your workspace it can be managed like any other code source file

// first declaration is to create the pipeline itself
pipeline {

    // now we tell Jenkins what "agent" runs the job
    agent any

    // now we can specify the stages of work for the job
    stages{

        // we can organize our work into "stages" these are logical groupings of actions that need to happen
        // together
        stage('Clone') {
            // steps is where you declare the actions that are associated with the stage
            steps {
                // "sh" tells Jenkins to run a shell command. In this case we are chaining removing the old repo space
                // and cloning a fresh version in
                sh '''
                    rm -rf job-site
                    git clone https://github.com/EricTrainingRev/cicd.git job-site
                '''
            }
        }

        // once we have access to the repo we need to "build" our test resources
        stage('Build'){
            steps{
                // we can tell Jenkins where to run our commands
                dir('job-site'){
                    // note: we could combine this with the test command, but by separating it into a Build and then later
                    // a "Test" step it helps to narrow down, if needed, where a job failed
                    sh 'mvn compile'
                }
            }
        }

        // if the Build succeeds we move on to testing
        stage('Test'){
            steps{
                dir('job-site'){
                    // for Java this really could be combined with with the Build, keeping them separate here for fine-grade
                    // reporting purposes
                    sh 'mvn test'
                }
            }
            // here we specify that we always want to generate a surefire test report, whether or not any tests failed
            post{
                always{
                    dir('job-site'){
                        sh 'mvn surefire-report:report-only'
                    }
                }
            }
        }

        // Our application compiled, tests passed, here we create the packaged version of the app
        stage('Package'){
            steps{
                dir('job-site'){
                    // note we are skipping the testing here, since it was already done
                    sh 'mvn package -DskipTests'
                }
            }
        }
    }
        // Once the steps are completed we can tell Jenkins what build artifacts to save. On successfully completing
        // the job we want to save the newly created Jar file. Whether or not the job succeeded we always want to save
        // the test report
        post{
            success{
                archiveArtifacts artifacts: 'job-site/target/cicd*.jar', fingerprint: true
            }
            always{
                archiveArtifacts artifacts: 'job-site/target/reports/**', fingerprint: true
            }
        }
}