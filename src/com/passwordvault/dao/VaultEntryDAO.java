package com.passwordvault.dao;

import com.passwordvault.model.VaultEntry;
import com.passwordvault.util.AESEncryption;
import com.passwordvault.util.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class VaultEntryDAO {
    public boolean addEntry(VaultEntry entry) {
        Connection con = null;
        PreparedStatement ps = null;
        try {
            con = DBConnection.getConnection();
            String query = "INSERT INTO vault_entries (site_name, site_username, site_password, user_id) VALUES (?,?,?,?)";
            ps = con.prepareStatement(query);
            ps.setString(1, entry.getSiteName());
            ps.setString(2, entry.getSiteUsername());
            ps.setString(3, AESEncryption.encrypt(entry.getSitePassword()));
            ps.setInt(4, entry.getUserId());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println(e.getMessage());
            return false;
        } finally {
            try {
                if (ps != null) ps.close();
                if (con != null) con.close();
            } catch (SQLException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    public void viewEntries(int userId) {
        Connection con = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        try {
            con = DBConnection.getConnection();
            String query = "SELECT id,site_name, site_username, site_password FROM vault_entries WHERE user_id = ?";
            ps = con.prepareStatement(query);
            ps.setInt(1, userId);
            rs = ps.executeQuery();
            System.out.println("\n--- YOUR SAVED PASSWORDS ---");
            boolean hasData = false;
            while (rs.next()) {
                hasData = true;
                System.out.println("---------------------------");
                System.out.println("ID            : " + rs.getString("id"));
                System.out.println("Site Name     : " + rs.getString("site_name"));
                System.out.println("Username      : " + rs.getString("site_username"));
                System.out.println("Password      : " + AESEncryption.decrypt(rs.getString("site_password")));
            }
            if (!hasData) {
                System.out.println("No passwords saved yet.");
            }
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        } finally {
            try {
                if (rs != null) rs.close();
                if (ps != null) ps.close();
                if (con != null) con.close();
            } catch (SQLException e) {
                System.out.println(e.getMessage());
            }
        }

    }
    public boolean deleteEntry(int entryId, int userId){
        Connection con = null;
        PreparedStatement ps = null;
        try {
            con = DBConnection.getConnection();
            String query = "DELETE FROM vault_entries WHERE id = ? AND user_id = ?";
            ps = con.prepareStatement(query);
            ps.setInt(1, entryId);
            ps.setInt(2, userId);
            int affectedRows = ps.executeUpdate();
            return affectedRows > 0;
        } catch (SQLException e) {
            System.out.println(e.getMessage());
            return false;
        } finally {
            try {
                if (ps != null) ps.close();
                if (con != null) con.close();
            } catch (SQLException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    public boolean updateEntry(int entryId, int userId, String newUsername, String newPassword) {
        Connection con = null;
        PreparedStatement ps = null;
        try {
            con = DBConnection.getConnection();
            String query = "UPDATE vault_entries SET site_username = ?, site_password = ? WHERE id = ? AND user_id = ?";
            ps = con.prepareStatement(query);
            ps.setString(1, newUsername);
            ps.setString(2, AESEncryption.encrypt(newPassword));
            ps.setInt(3, entryId);
            ps.setInt(4, userId);
            int affectedRows = ps.executeUpdate();
            return affectedRows > 0;
        } catch (SQLException e) {
            System.out.println(e.getMessage());
            return false;
        } finally {
            try {
                if (ps != null) ps.close();
                if (con != null) con.close();
            } catch (SQLException e) {
                System.out.println(e.getMessage());
            }
        }
    }

}
