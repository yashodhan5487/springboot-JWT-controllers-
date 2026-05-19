package com.JWT.Security.demo.Controller;

import com.JWT.Security.demo.Model.LeaveRequest;
import com.JWT.Security.demo.Security.JwtUtility;
import com.JWT.Security.demo.Service.LeaveService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/leave")
public class leaveController {

    @Autowired
    JwtUtility  jwtUtility;

    @Autowired
    LeaveService leaveService;

    @PostMapping("/user")
    public ResponseEntity<Object> addLeaveRequest(@RequestHeader("Authorization") String authHeader,
                                                  @RequestBody LeaveRequest leaveRequest) {
        String jwt = authHeader.substring(7);
        String username = jwtUtility.extractUsername(jwt);
        return leaveService.addLeaveRequest(username,leaveRequest);
    }

    @PutMapping("/comment")
    public ResponseEntity<Object> updateUserComment(@RequestHeader("Authorization") String authHeader,
                                                    @RequestParam int leaveId, @RequestParam String comment) {
        String jwt = authHeader.substring(7);
        String username = jwtUtility.extractUsername(jwt);
        return leaveService.updateUserComment(username,leaveId,comment);
    }

    @GetMapping("/user")
    public ResponseEntity<Object> getLeaves(@RequestHeader("Authorization") String authHeader) {
        String jwt = authHeader.substring(7);
        String username = jwtUtility.extractUsername(jwt);
        return leaveService.getLeaves(username);
    }

    @PutMapping("/status")
    public ResponseEntity<Object> updateLeaveStatus(@RequestHeader("Authorization") String authHeader,
                                                    @RequestParam int leaveId, @RequestParam String status) {
        String jwt = authHeader.substring(7);
        String username = jwtUtility.extractUsername(jwt);
        return leaveService.updateLeaveStatus(username, leaveId,status);
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Object> deleteLeave(@RequestHeader("Authorization") String authHeader,
                                              @PathVariable int id) {
        String jwt = authHeader.substring(7);
        String username = jwtUtility.extractUsername(jwt);
        return leaveService.deleteLeave(username, id);
    }

    @GetMapping("/days")
    public ResponseEntity<Object> getLeaveByNoOfDays(@RequestHeader("Authorization") String authHeader,
                                                     @RequestParam int noOfDays) {
        String jwt = authHeader.substring(7);
        String username = jwtUtility.extractUsername(jwt);
        return leaveService.getLeaveByNoOfDays(username, noOfDays);
    }

}
