package com.wipro.candidate.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

import com.wipro.candidate.bean.CandidateBean;
import com.wipro.candidate.util.DBUtil;

public class CandidateDAO {

    public String generateCandidateId(String name) {
        String prefix = name.substring(0, 2).toUpperCase();
        int num = (int)(Math.random() * 9000) + 1000;
        return prefix + num;
    }

    public boolean addCandidate(CandidateBean c) {

        boolean status = false;

        try {
            Connection con = DBUtil.getDBConnection();
            PreparedStatement ps = con.prepareStatement(
                "INSERT INTO candidate_tbl VALUES (?,?,?,?,?,?,?)"
            );

            // ✅ CORRECT getter names
            ps.setString(1, c.getCandidateId());
            ps.setString(2, c.getName());
            ps.setInt(3, c.getMark1());
            ps.setInt(4, c.getMark2());
            ps.setInt(5, c.getMark3());
            ps.setString(6, c.getResult());
            ps.setString(7, c.getGrade());

            int rows = ps.executeUpdate();
            status = rows > 0;

            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return status;
    }

    public ArrayList<CandidateBean> getByResult(String criteria) {

        ArrayList<CandidateBean> list = new ArrayList<>();

        try {
            Connection con = DBUtil.getDBConnection();
            PreparedStatement ps;

            if (criteria.equalsIgnoreCase("ALL")) {
                ps = con.prepareStatement("SELECT * FROM candidate_tbl");
            } else {
                ps = con.prepareStatement(
                    "SELECT * FROM candidate_tbl WHERE result=?"
                );
                ps.setString(1, criteria);
            }

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                CandidateBean c = new CandidateBean();
                c.setCandidateId(rs.getString(1));
                c.setName(rs.getString(2));
                c.setMark1(rs.getInt(3));
                c.setMark2(rs.getInt(4));
                c.setMark3(rs.getInt(5));
                c.setResult(rs.getString(6));
                c.setGrade(rs.getString(7));
                list.add(c);
            }

            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }
}
