package com.telusko.JobApp.repo;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.springframework.stereotype.Repository;

import com.telusko.JobApp.model.JobPost;

@Repository 
public class JobRepo {

    List<JobPost> jobs = new ArrayList<>(Arrays.asList(
        new JobPost(1, "Java Backend Developer", "Develop REST APIs using Spring Boot and Hibernate.", 2, List.of("Java", "Spring Boot", "MySQL", "Hibernate")),

        new JobPost(2, "Frontend Developer", "Build responsive web applications and user interfaces.", 1, List.of("HTML", "CSS", "JavaScript", "React")),

        new JobPost(3, "Full Stack Developer", "Work on both frontend and backend development.", 3, List.of("Java", "Spring Boot", "React", "PostgreSQL")),

        new JobPost(4, "Python Developer", "Develop backend applications and automation solutions.", 2, List.of("Python", "Django", "REST API", "PostgreSQL")),

        new JobPost(5, "Cloud Engineer", "Manage cloud infrastructure and deployment pipelines.", 3, List.of("AWS", "Docker", "Kubernetes", "Jenkins"))
    ));
    
    public List<JobPost> getAllJobs(){
        return jobs;
    }

    public void addJob(JobPost jobPost){
        jobs.add(jobPost);
        System.out.println(jobs);
    }
}
