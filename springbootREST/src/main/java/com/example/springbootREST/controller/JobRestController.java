package com.example.springbootREST.controller;


import com.example.springbootREST.model.JobPost;
import com.example.springbootREST.service.JobService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin(origins = "http://localhost:3000")
public class JobRestController {
    @Autowired
    private JobService service;

    @GetMapping("jobPost/keyword/{keyword}")
    public List<JobPost> searchBykeyword(@PathVariable("keyword") String keyword){
        return service.search(keyword);
    }

    @GetMapping(path="/jobPosts")
     public List<JobPost> getAllJobs(){
         return service.getallJob();
     }

     @GetMapping("jobPost/{jobpostid}")
     public JobPost getJob(@PathVariable int jobpostid) {
        return service.getJob(jobpostid);
     }
     @PostMapping(value = "/jobPost")
     public void addJob(@RequestBody JobPost jobpost){
        service.addJob(jobpost);
     }
     @PutMapping("/jobPost")
     public JobPost updateJob(@RequestBody JobPost jobpost){
        service.updateJob(jobpost);
        return service.getJob(jobpost.getPostId());
     }
     @DeleteMapping("jobPost/{jobpostid}")
     public String deleteJob(@PathVariable int jobpostid){
        service.deleteJob(jobpostid);
        return "deleted";
     }
     @GetMapping("load")
     public String loadData(){
        service.load();
        return "success";
     }



}
