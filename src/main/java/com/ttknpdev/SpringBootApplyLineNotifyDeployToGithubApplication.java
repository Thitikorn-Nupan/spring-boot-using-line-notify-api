package com.ttknpdev;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;


 @SpringBootApplication
public class SpringBootApplyLineNotifyDeployToGithubApplication {


    public static void main(String[] args) {
          SpringApplication.run(SpringBootApplyLineNotifyDeployToGithubApplication.class, args);
    }

    /*
    private final DateTimeFormatter DATETIME_FORMAT = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");
    private Object[] getSetOfCurrentDateTime() {
        ZonedDateTime currentTime = ZonedDateTime.now();
        return new Object[]{
                DATETIME_FORMAT.format(currentTime),
                currentTime.getDayOfMonth(),
                currentTime.getHour(),
                currentTime.getMinute()
        };
    }*/


}
