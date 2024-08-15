# Midas
Project repo for the JPMC Advanced Software Engineering Forage program
Task 1 :-Setup dependencies and adding yml spring  bootstrap server and kafka.
Task 2:- Adding a Queue in between frontend and Backend to communicate indirectly .
 Ans :- Sent to Kafka: {"senderId":6,"recipientId":7,"amount":122.86}
Sent to Kafka: {"senderId":5,"recipientId":2,"amount":42.87}
Sent to Kafka: {"senderId":7,"recipientId":4,"amount":161.79}
Sent to Kafka: {"senderId":8,"recipientId":7,"amount":22.22}

 Task 3:- H2 Database integration 
 Sub Task 1:- adding dependencies
 <dependency>
 <groupId>org.springframework.boot</groupId>
 <artifactId>spring-boot-starter-data-jpa</artifactId>
 </dependency>
<dependency>
    <groupId>com.h2database</groupId>
    <artifactId>h2</artifactId>
    <scope>runtime</scope>
</dependency>

subtask2 :- Adding configuration of h2 in yml

datasource:
url: jdbc:h2:mem:midasdb
driverClassName: org.h2.Driver
username: sa
password: password
jpa:
database-platform: org.hibernate.dialect.H2Dialect
hibernate:
ddl-auto: update
h2:
console:
enabled: true

subtask3:- using jdc
| Field            | Value                         |
| ---------------- | ----------------------------- |
| **JDBC URL**     | `jdbc:h2:mem:midasdb`         |
| **Username**     | `sa`                          |
| **Password**     | `password`                    |
| **Driver Class** | `org.h2.Driver` (auto-filled) |


Using debugger,s evaluate expression to find
databaseConduit.findByName("waldorf").getBalance()

submitted .
Task 4

Rest api 
wilbur amount 3476.20


Task  5
Created a balance controller
then checked provided balance  class

