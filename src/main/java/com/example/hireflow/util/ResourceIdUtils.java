package com.example.hireflow.util;

import com.example.hireflow.model.enums.ResourceType;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;
import org.springframework.util.DigestUtils;

import java.time.LocalDate;
import java.util.Date;

@Component
@Service
public class ResourceIdUtils {

    public static String generateJobApplicationId(String jobId, String candidateId){
        return generateGlobalResourceId(ResourceType.JOBAPPLICATION,jobId,candidateId);
    }

    public static String generateResumeId(String candidateId){
        return generateGlobalResourceId(ResourceType.RESUME, candidateId);
    }

    public static String generateJobId(Date date){
        return generateGlobalResourceId(ResourceType.JOB, date);
    }
    public static String generateOrganizationResourceId(String name){
        return generateGlobalResourceId(ResourceType.ORGANIZATION,name);
    }
    public static String generateUserResourceId(String role,String id) {
        if(role.equalsIgnoreCase("Employee")) {
            return generateGlobalResourceId(ResourceType.EMPLOYEE, id);
        }
        else if(role.equalsIgnoreCase("Candidate")) {
            return generateGlobalResourceId(ResourceType.CANDIDATE, id);
        }
        else if(role.equalsIgnoreCase("Admin")){
            return generateGlobalResourceId(ResourceType.ADMIN, id);
        }
        return null;
    }

    public static String generateGlobalResourceId(ResourceType type, Object... args) {
        boolean isCaseSensitive = false;
        final String prefix = ((type != null && type != ResourceType.UNDEFINED)
                ? type.persistValue()
                : "default")
                + "-";

        StringBuilder md5Input = new StringBuilder();
        for (Object arg : args) {
            if (arg != null) {
                if (md5Input.length() == 0) {
                    md5Input.append(arg.toString());
                } else {
                    md5Input.append(":").append(arg.toString());
                }
            }
        }
        String md5Hash;
        if (isCaseSensitive) {
            md5Hash = DigestUtils.md5DigestAsHex(md5Input.toString().getBytes()).toLowerCase();

        } else {
            md5Hash = DigestUtils.md5DigestAsHex(md5Input.toString().toLowerCase().getBytes()).toLowerCase();

        }
        return prefix + md5Hash;
    }
}
