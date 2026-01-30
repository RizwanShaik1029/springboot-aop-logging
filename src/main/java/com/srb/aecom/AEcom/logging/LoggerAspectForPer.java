package com.srb.aecom.AEcom.logging;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import java.io.File;
import java.io.FileWriter;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Component
@Aspect
public class LoggerAspectForPer {

    private static final Logger LOGGER = LoggerFactory.getLogger(LoggerAspectForPer.class);
    private static final String BASE_PATH = "C:/logs";

    @Around("execution(* com.srb.aecom.AEcom.service..*(..))")
    public Object logPerform(ProceedingJoinPoint jp) throws Throwable {
        long start = System.currentTimeMillis();

        Object obj = jp.proceed();

        long end = System.currentTimeMillis();

        writeLogToFile(jp.getSignature().toShortString(), end-start);

        LOGGER.info("time taken "+(end-start));

        return obj;
    }
    public void writeLogToFile(String methodName, long timeTaken) {
        try {
            String date = LocalDate.now().toString();
            File dateFolder = new File(BASE_PATH + "/" + date);
            if (!dateFolder.exists()) {
                dateFolder.mkdirs();
            }

            File logFile = new File(dateFolder, "application_log");
            try (FileWriter writer = new FileWriter(logFile, true)) {
                writer.write(
                        LocalDateTime.now() +
                                " | Method: " + methodName +
                                " | Time Taken: " + timeTaken + " ms\n"
                );

            }
        } catch (Exception e) {
            e.printStackTrace();
        }

    }
}
