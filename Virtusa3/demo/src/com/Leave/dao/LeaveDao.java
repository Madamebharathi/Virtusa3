package com.Leave.dao;

import com.Leave.model.LeaveDetails;
import java.util.List;

public interface LeaveDao {
    void addLeave(LeaveDetails leave);
    List<LeaveDetails> showLeave();
    LeaveDetails searchLeave(int leaveId);
    void updateLeave(LeaveDetails leave);
    void deleteLeave(int leaveId);
}
