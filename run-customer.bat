@ECHO OFF
SET BASE_CP=shodrone.customer.app.server\target\shodrone.customer.app.server-0.1.0.jar;shodrone.customer.app.server\target\dependency\*;

java -cp %BASE_CP% shodrone.customer.app.server.HttpServer