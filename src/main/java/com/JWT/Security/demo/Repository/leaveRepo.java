package com.JWT.Security.demo.Repository;

import com.JWT.Security.demo.Model.Leave;
import com.JWT.Security.demo.Model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface leaveRepo extends JpaRepository<Leave,Integer> {
    List<Leave> findAllByUserId(Integer userId);
    List<Leave> findAllByUser(User user);
    List<Leave> findAllByUserEmail(String emailId);

    List<Leave> findByNoOfDaysGreaterThan(Integer noOfDays);
}
