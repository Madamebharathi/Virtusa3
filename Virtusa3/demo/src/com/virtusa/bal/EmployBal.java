package com.virtusa.bal;

import com.virtusa.exception.EmployException;
import com.virtusa.model.Employ;

import java.util.ArrayList;
import java.util.List;

public class EmployBal {

    static List<Employ> employList = new ArrayList<>();

    public String addEmployBal(Employ employ) throws EmployException {
        for (Employ e : employList) {
            if (e.getEmpno() == employ.getEmpno()) {
                throw new EmployException("Employ number already exists");
            }
        }
        employList.add(employ);
        return "Employ added successfully";
    }

    public List<Employ> showEmployBal() {
        return employList;
    }

    public Employ searchEmployBal(int empno) {
        for (Employ e : employList) {
            if (e.getEmpno() == empno) {
                return e;
            }
        }
        return null;
    }

    public String deleteEmployBal(int empno) {
        Employ employ = searchEmployBal(empno);
        if (employ != null) {
            employList.remove(employ);
            return "Employ deleted successfully";
        }
        return "Employ not found";
    }

    public String updateEmployBal(Employ employ) throws EmployException {
        Employ existing = searchEmployBal(employ.getEmpno());
        if (existing == null) {
            throw new EmployException("Employ not found");
        }
        existing.setName(employ.getName());
        existing.setGender(employ.getGender());
        existing.setDept(employ.getDept());
        existing.setDesig(employ.getDesig());
        existing.setBasic(employ.getBasic());
        return "Employ updated successfully";
    }
}
