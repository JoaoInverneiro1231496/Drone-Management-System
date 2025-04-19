@ECHO OFF
SET BASE_CP=shodrone.bootstrap\target\shodrone.bootstrap-0.1.0.jar;shodrone.bootstrap\target\dependency\*;

java -cp %BASE_CP% shodrone.bootstrap.ShodroneBootstrap