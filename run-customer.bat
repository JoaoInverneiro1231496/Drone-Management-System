@ECHO OFF
SET BASE_CP=shodrone.app.customer.console\target\shodrone.app.customer.console-0.1.0.jar;shodrone.app.customer.console\target\dependency\*;

java -cp %BASE_CP% shodrone.app.customer.console.ShodroneCustomerApp