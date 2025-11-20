package com.Leave.dao;

import com.Leave.model.LeaveDetails;
import java.util.ArrayList;
import java.util.List;

public class LeaveDaoImpl implements LeaveDao {

    private static List<LeaveDetails> leaveList = new ArrayList<>();

    @Override
    public void addLeave(LeaveDetails leave) {
        leaveList.add(leave);
    }

    @Override
    public List<LeaveDetails> showLeave() {
        return leaveList;
    }

    @Override
    public LeaveDetails searchLeave(int leaveId) {
        for (LeaveDetails l : leaveList) {
            if (l.getLeaveId() == leaveId) {
                return l;
            }
        }
        return null;
    }

    @Override
    public void updateLeave(LeaveDetails leave) {
        for (int i = 0; i < leaveList.size(); i++) {
            if (leaveList.get(i).getLeaveId() == leave.getLeaveId()) {
                leaveList.set(i, leave);
                return;
            }
        }
    }

    @Override
    public void deleteLeave(int leaveId) {
        leaveList.removeIf(l -> l.getLeaveId() == leaveId);
    }
}
