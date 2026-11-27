package com.example.springbootREST.service;

import com.example.springbootREST.model.JobPost;
import com.example.springbootREST.repo.JobRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.lang.Contract;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Service
public class JobService {
    @Autowired
    private JobRepo repo;
    public void addJob(JobPost jobpost){
        repo.save(jobpost);
    }
    public List<JobPost> getallJob(){
        return repo.findAll();
    }

    public JobPost getJob(int jobpostid) {
        return repo.findById(jobpostid).orElse(new JobPost());
    }
    public void updateJob(JobPost jobpost){
        repo.save(jobpost);
    }

    public void deleteJob(int jobpostid) {
        repo.deleteById(jobpostid);
    }

    public void load() {
            List<JobPost> jobs = new ArrayList<>(Arrays.asList(
            new JobPost(1, "Software Engineer", "Exciting opportunity for a skilled software engineer.", 3, List.of("Java", "Spring", "SQL")),
            new JobPost(2, "Data Scientist", "Join our data science team and work on cutting-edge projects.", 5, List.of("Python", "Machine Learning", "TensorFlow")),
            new JobPost(3, "Frontend Developer", "Create amazing user interfaces with our talented frontend team.", 2, List.of("JavaScript", "React", "CSS")),
            new JobPost(4, "Network Engineer", "Design and maintain our robust network infrastructure.", 4, List.of("Cisco", "Routing", "Firewalls")),
            new JobPost(5, "UX Designer", "Shape the user experience with your creative design skills.", 3, List.of("UI/UX Design", "Adobe XD", "Prototyping"))
        ));
            repo.saveAll(jobs);
    }

    public List<JobPost> search(String keyword) {
        return repo.findByPostProfileContainingIgnoreCaseOrPostDescContainingIgnoreCase(keyword,keyword);
    }
}

