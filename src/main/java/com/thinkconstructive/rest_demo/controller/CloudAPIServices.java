package com.thinkconstructive.rest_demo.controller;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.thinkconstructive.rest_demo.model.CloudVender;

// This class is a REST controller that will handle HTTP requests related to cloud API services.
//Annotation @RestController indicates that this class is a REST controller, which means it will handle HTTP requests and return responses in a RESTful manner.
//Annotation @RequestMapping is used to map HTTP requests to handler methods of MVC and REST controllers
@RestController
@RequestMapping("/cloudvender")
public class CloudAPIServices {

    CloudVender cloudVender;

@GetMapping("{venderID}")
    public CloudVender getCloudVenderDetails(String venderID) {
         

        return cloudVender;

        // return new CloudVender("c1", "Example Cloud Vender", "123 Cloud Street, Cloud City", "555-1234");

    }
        @PostMapping
        public String createCloudVenderDetails(@RequestBody CloudVender cloudVender) {
            this.cloudVender = cloudVender;
            return "Cloud Vender details created successfully!";

        }
        
        @PutMapping
        public String updateCloudVenderDetails(@RequestBody CloudVender cloudVender) {
            this.cloudVender = cloudVender;
            return "Cloud Vender details updated successfully!";

        }

        @DeleteMapping("{venderId}")
        public String deleteCloudVenderDetails(String venderId) {
            this.cloudVender = null;
            return "Cloud Vender details deleted successfully!";

        }


}
 