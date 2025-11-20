package com.Leave.service;

import com.Leave.model.LeaveDetails;
import com.Leave.dao.LeaveDao;

import java.util.Date;

public class LeaveService {

    public LeaveDao dao;

    public LeaveService(LeaveDao dao) {
        this.dao = dao;
    }

    private void validate(LeaveDetails leave) throws Exception {

        Date today = new Date();

        if (leave.getLeaveStartDate().before(today)) {
            throw new Exception("Start Date cannot be yesterday or past date.");
        }

        if (leave.getLeaveEndDate().before(today)) {
            throw new Exception("End Date cannot be yesterday or past date.");
        }

        if (leave.getLeaveStartDate().after(leave.getLeaveEndDate())) {
            throw new Exception("Start Date cannot be greater than End Date.");
        }
    }

    private int calculateDays(Date start, Date end) {
        long diff = end.getTime() - start.getTime();
        return (int) (diff / (1000 * 60 * 60 * 24)) + 1;
    }

    public void addLeave(LeaveDetails leave) throws Exception {
        validate(leave);
        leave.setNoOfDays(calculateDays(leave.getLeaveStartDate(), leave.getLeaveEndDate()));
        leave.setAppliedOn(new Date());
        dao.addLeave(leave);
    }

    public void updateLeave(LeaveDetails leave) throws Exception {
        validate(leave);
        leave.setNoOfDays(calculateDays(leave.getLeaveStartDate(), leave.getLeaveEndDate()));
        leave.setAppliedOn(new Date());
        dao.updateLeave(leave);
    }
}
