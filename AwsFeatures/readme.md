Run app using local profile
POST - localhost:8080/upload - file: select file from local
GET - localhost:8080/download/s3testfile.txt

Connect EC2 via windows - put jar and .pem file n single folder
    1. Reset existing permissions- 
    icacls.exe "spring-boot-app-key.pem" /reset
    2. Grant read access only to yourself.
    icacls.exe "spring-boot-app-key.pem" /grant:r "%username%:(R)"
    3. Disable permission inheritance.
    icacls.exe "spring-boot-app-key.pem" /inheritance:r
    4. Connect to your instance using its Public DNS
    ssh -i "spring-boot-app-key.pem" ec2-user@ec2-54-253-145-52.ap-southeast-2.compute.amazonaws.com
    5. Copy jar 
    scp -i "spring-boot-app-key.pem" AwsFeatures-0.0.1-SNAPSHOT.jar ec2-user@ec2-54-253-145-52.ap-southeast-2.compute.amazonaws.com:/home/ec2-user
    6. sudo yum update -y
    7. sudo yum install java-25-amazon-corretto-devel -y
    8. java -jar AwsFeatures-0.0.1-SNAPSHOT.jar --spring.profiles.active=local
    9. nohup command for running jar backside without SSH terminal open. 

Connect EC2 to S3 via ROLES
java -jar AwsFeatures-0.0.1-SNAPSHOT.jar --spring.profiles.active=dev

Connect Local to dynamoDB connect with local profile
    post/get/put - localhost:8080/products
    get - localhost:8080/products/1
    
    - All postman request present in - JAVA to AWS postman.postman_collection.json

Connect EC2 to DynamoDB via ROLES
    java -jar AwsFeatures-0.0.1-SNAPSHOT.jar --spring.profiles.active=dev


SQS - localhost:8080/sqs/push/{msg}