@ECHO OFF
SET BASE_CP=shodrone.core\target\shodrone.core-0.1.0.jar;shodrone.core\target\dependency\*;

java -cp %BASE_CP% hello.HelloWorld