package com.JWT.Security.demo.Service;

import com.JWT.Security.demo.Enums.Status;
import com.JWT.Security.demo.Model.Leave;
import com.JWT.Security.demo.Model.LeaveRequest;
import com.JWT.Security.demo.Model.User;
import com.JWT.Security.demo.Repository.UserRepository;
import com.JWT.Security.demo.Repository.leaveRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import javax.management.relation.Role;
import java.util.HashSet;
import java.util.List;
import java.util.Optional;
import java.util.Set;

@Service
public class LeaveService {

    @Autowired
    leaveRepo leaveRepo;

    @Autowired
    UserRepository userReposiroty;

    public ResponseEntity<Object> addLeaveRequest(String username,LeaveRequest leaveRequest) {
        try {
            Optional<User> optionalUser = getUserByUsername(username);
            if(optionalUser.isEmpty()){
                // sanity check 1: User does not exist
                return ResponseEntity.status(404).body("Username not found: LeaveService");
            }
            User userDb = optionalUser.get();
            String role = userDb.getRole();
            // sanity check 2: Role checking
            if(!role.equals("USER")){
                return ResponseEntity.status(401).body("Unauthorized");
            }
            Leave leave = new Leave();
            leave.setAppliedOn(leaveRequest.getAppliedOn());
            leave.setCategory(leaveRequest.getCategory());
            leave.setDescription(leaveRequest.getDescription());
            leave.setNoOfDays(leaveRequest.getNoOfDays());
            leave.setStatus(Status.PENDING);
            // customization of user
            leave.setUser(userDb);

            Leave savedLeave = leaveRepo.save(leave);
            return ResponseEntity.status(201).body(savedLeave);

        }catch (Exception e){
            return ResponseEntity.status(500).body("Error in server"+e.getMessage());
        }
    }

    public ResponseEntity<Object> updateUserComment(String username,int leaveId,String comment) {
        try {
            Optional<User> optionalUser = getUserByUsername(username);
            if(optionalUser.isEmpty()){
                // sanity check 1: User does not exist
                return ResponseEntity.status(404).body("Username not found: LeaveService");
            }
            User userDb = optionalUser.get();
            String role = userDb.getRole();
            // sanity check 2: Role checking
            if(!role.equals("USER")){
                return ResponseEntity.status(401).body("Unauthorized");
            }

            Optional<Leave> optionalLeave = leaveRepo.findById(leaveId);

            if(optionalLeave.isEmpty()){
                return ResponseEntity.status(401).body("Leave not found: LeaveService");
            }

            Leave leave = optionalLeave.get();
            User user = leave.getUser();
            if(!userDb.getUsername().equals(user.getUsername())){
                return ResponseEntity.status(401).body("You do not own this leave request");
            }
            // update the comments
            leave.setDescription(comment);
            Leave savedLeave = leaveRepo.save(leave);
            return ResponseEntity.ok(savedLeave);


        }catch (Exception e){
            return ResponseEntity.status(500).body("Error in server"+e.getMessage());
        }
    }

    public ResponseEntity<Object> getLeaves(String username) {
        try {
            Optional<User> optionalUser = getUserByUsername(username);
            if(optionalUser.isEmpty()){
                // sanity check 1: User does not exist
                return ResponseEntity.status(404).body("Username not found: LeaveService");
            }
            User userDb = optionalUser.get();
            String role = userDb.getRole();
            // sanity check 2: Role checking
            if(role.equals("ADMIN")){
                return ResponseEntity.ok(leaveRepo.findAll());
            }else if(role.equals("USER")){
                List<Leave> leaves = leaveRepo.findAllByUserEmail(username);
                return ResponseEntity.ok(leaves);
            }else {
                return ResponseEntity.status(401).body("Unauthorized");
            }

        }catch (Exception e){
            return ResponseEntity.status(500).body("Error in server"+e.getMessage());
        }
    }

    public ResponseEntity<Object> updateLeaveStatus(String username,int leaveId,String status) {
        try {
            Optional<User> optionalUser = getUserByUsername(username);
            if(optionalUser.isEmpty()){
                // sanity check 1: User does not exist
                return ResponseEntity.status(404).body("Username not found: LeaveService");
            }
            User userDb = optionalUser.get();
            String role = userDb.getRole();
            // sanity check 2: Role checking
            if(!role.equals("ADMIN")){
                return ResponseEntity.status(401).body("Unauthorized");
            }
            Optional<Leave> optionalLeave = leaveRepo.findById(leaveId);

            if(optionalLeave.isEmpty()){
                return ResponseEntity.status(401).body("Leave not found: LeaveService");
            }

            Leave leave = optionalLeave.get();
            if(status.equals("APPROVED") || status.equals("REJECTED")){
                return ResponseEntity.status(401).body("Invalid status: LeaveService");
            }
            leave.setStatus(Status.valueOf(status.toUpperCase()));
            leaveRepo.save(leave);
            return ResponseEntity.ok("Leave status updated: "+status.toUpperCase());

        }catch (Exception e){
            return ResponseEntity.status(500).body("Error in server"+e.getMessage());
        }
    }

    public ResponseEntity<Object> deleteLeave(String username,int id) {
        try {
            Optional<User> optionalUser = getUserByUsername(username);
            if(optionalUser.isEmpty()){
                // sanity check 1: User does not exist
                return ResponseEntity.status(404).body("Username not found: LeaveService");
            }
            User userDb = optionalUser.get();
            String role = userDb.getRole();
            // sanity check 2: Role checking
            if(!role.equals("ADMIN")){
                return ResponseEntity.status(401).body("Unauthorized");
            }
            Optional<Leave> optionalLeave = leaveRepo.findById(id);
            if(optionalLeave.isEmpty()){
                return ResponseEntity.status(404).body("Leave not found: LeaveService");
            }
            Leave leave = optionalLeave.get();
            leaveRepo.delete(leave);
            return ResponseEntity.ok("Leave deleted: "+leave.getId());

        }catch (Exception e){
            return ResponseEntity.status(500).body("Error in server"+e.getMessage());
        }
    }

    public ResponseEntity<Object> getLeaveByNoOfDays(String username,int noOfDays) {
        try {
            Optional<User> optionalUser = getUserByUsername(username);
            if(optionalUser.isEmpty()){
                // sanity check 1: User does not exist
                return ResponseEntity.status(404).body("Username not found: LeaveService");
            }
            User userDb = optionalUser.get();
            String role = userDb.getRole();
            // sanity check 2: Role checking
            if(!role.equals("USER")){
                return ResponseEntity.status(401).body("Unauthorized");
            }

            List<Leave> leaves = leaveRepo.findByNoOfDaysGreaterThan(noOfDays);
            Set<String> usernames = new HashSet<>();
            for(Leave leave : leaves){
                usernames.add(leave.getUser().getUsername());
            }
            return ResponseEntity.ok(usernames);

        }catch (Exception e){
            return ResponseEntity.status(500).body("Error in server"+e.getMessage());
        }
    }

    private Optional<User> getUserByUsername(String username) {
        return userReposiroty.findByEmail(username);
    }
}
