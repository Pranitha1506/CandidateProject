package com.wipro.candidate.service;

import java.util.ArrayList;
import java.util.Scanner;

import com.wipro.candidate.bean.CandidateBean;
import com.wipro.candidate.dao.CandidateDAO;
import com.wipro.candidate.util.WrongDataException;

public class CandidateMain {

	public String addCandidate(CandidateBean candBean) {
	    try {
	        if (candBean == null ||
	            candBean.getName() == null ||
	            candBean.getName().trim().isEmpty() ||
	            candBean.getName().length() < 2 ||
	            candBean.getMark1() < 0 || candBean.getMark1() > 100 ||
	            candBean.getMark2() < 0 || candBean.getMark2() > 100 ||
	            candBean.getMark3() < 0 || candBean.getMark3() > 100) {

	            throw new WrongDataException("Invalid");
	        }

	        CandidateDAO dao = new CandidateDAO();
	        String id = dao.generateCandidateId(candBean.getName());
	        candBean.setCandidateId(id);

	        int total = candBean.getMark1() +
	                    candBean.getMark2() +
	                    candBean.getMark3();

	        if (total >= 240) {
	            candBean.setResult("PASS");
	            candBean.setGrade("Distinction");
	        } else if (total >= 180) {
	            candBean.setResult("PASS");
	            candBean.setGrade("First Class");
	        } else if (total >= 150) {
	            candBean.setResult("PASS");
	            candBean.setGrade("Second Class");
	        } else if (total >= 105) {
	            candBean.setResult("PASS");
	            candBean.setGrade("Third Class");
	        } else {
	            candBean.setResult("FAIL");
	            candBean.setGrade("No Grade");
	        }

	        boolean status = dao.addCandidate(candBean);

	        if (status)
	            return candBean.getCandidateId() + ":" + candBean.getResult();
	        else
	            return "Error";

	    } catch (WrongDataException e) {
	        return "Data incorrect";
	    }
	}



    public ArrayList<CandidateBean> displayAll(String criteria) {
        try {
            if (!(criteria.equalsIgnoreCase("PASS") ||
                  criteria.equalsIgnoreCase("FAIL") ||
                  criteria.equalsIgnoreCase("ALL"))) {
                throw new WrongDataException("Wrong Criteria");
            }

            CandidateDAO dao = new CandidateDAO();
            return dao.getByResult(criteria);

        } catch (WrongDataException e) {
            return null;
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        CandidateMain cm = new CandidateMain();

        while (true) {
            System.out.println("\n===== Candidate Management System =====");
            System.out.println("1. Add Candidate");
            System.out.println("2. View PASS Candidates");
            System.out.println("3. View FAIL Candidates");
            System.out.println("4. View ALL Candidates");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");

            int choice = sc.nextInt();

            switch (choice) {
            case 1:
                CandidateBean c = new CandidateBean();

                System.out.print("Enter Name: ");
                c.setName(sc.next());

                System.out.print("Enter Mark 1: ");
                c.setMark1(sc.nextInt());

                System.out.print("Enter Mark 2: ");
                c.setMark2(sc.nextInt());

                System.out.print("Enter Mark 3: ");
                c.setMark3(sc.nextInt());

                System.out.println(cm.addCandidate(c));
                break;

            case 2:
                display(cm.displayAll("PASS"));
                break;

            case 3:
                display(cm.displayAll("FAIL"));
                break;

            case 4:
                display(cm.displayAll("ALL"));
                break;

            case 5:
                System.out.println("Thank you!");
                sc.close();
                return;

            default:
                System.out.println("Invalid choice");
            }
        }
    }

    private static void display(ArrayList<CandidateBean> list) {
        if (list == null || list.isEmpty()) {
            System.out.println("No records found");
            return;
        }

        for (CandidateBean c : list) {
            System.out.println(
                c.getCandidateId() + " " +
                c.getName() + " " +
                c.getResult() + " " +
                c.getGrade()
            );
        }
    }
}
