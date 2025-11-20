package com.Leave.LeaveMain;
import com.Leave.model.LeaveDetails;
import com.Leave.dao.LeaveDaoImpl;
import com.Leave.service.LeaveService;

import java.text.SimpleDateFormat;
import java.util.*;

public class LeaveMain {
    public static void main(String[] args) throws Exception {

        Scanner sc = new Scanner(System.in);
        SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yyyy");

        LeaveService service = new LeaveService(new LeaveDaoImpl());

        while (true) {

            System.out.println("\n===== LEAVE MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Leave");
            System.out.println("2. Show Leave");
            System.out.println("3. Search Leave");
            System.out.println("4. Update Leave");
            System.out.println("5. Delete Leave");
            System.out.println("6. Exit");

            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    LeaveDetails leave = new LeaveDetails();

                    System.out.println("Enter Leave ID:");
                    leave.setLeaveId(sc.nextInt());

                    System.out.println("Enter Emp ID:");
                    leave.setEmpId(sc.nextInt());

                    System.out.println("Enter Start Date (dd-MM-yyyy):");
                    leave.setLeaveStartDate(sdf.parse(sc.next()));

                    System.out.println("Enter End Date (dd-MM-yyyy):");
                    leave.setLeaveEndDate(sdf.parse(sc.next()));

                    System.out.println("Enter Reason:");
                    leave.setLeaveReason(sc.next());

                    try {
                        service.addLeave(leave);
                        System.out.println("Leave Added Successfully.");
                    } catch (Exception e) {
                        System.out.println("Error: " + e.getMessage());
                    }
                    break;

                case 2:
                    for (LeaveDetails l : service.dao.showLeave()) {
                        System.out.println(l);
                    }
                    break;

                case 3:
                    System.out.println("Enter Leave ID:");
                    int lid = sc.nextInt();
                    LeaveDetails found = service.dao.searchLeave(lid);
                    System.out.println(found != null ? found : "Leave Not Found");
                    break;

                case 4:
                    LeaveDetails update = new LeaveDetails();

                    System.out.println("Enter Leave ID to Update:");
                    update.setLeaveId(sc.nextInt());

                    System.out.println("Enter Emp ID:");
                    update.setEmpId(sc.nextInt());

                    System.out.println("Enter Start Date (dd-MM-yyyy):");
                    update.setLeaveStartDate(sdf.parse(sc.next()));

                    System.out.println("Enter End Date (dd-MM-yyyy):");
                    update.setLeaveEndDate(sdf.parse(sc.next()));

                    System.out.println("Enter Reason:");
                    update.setLeaveReason(sc.next());

                    try {
                        service.updateLeave(update);
                        System.out.println("Updated Successfully!");
                    } catch (Exception e) {
                        System.out.println("Error: " + e.getMessage());
                    }
                    break;

                case 5:
                    System.out.println("Enter Leave ID to Delete:");
                    service.dao.deleteLeave(sc.nextInt());
                    System.out.println("Deleted Successfully!");
                    break;

                case 6:
                    System.exit(0);
            }
        }
    }
}
