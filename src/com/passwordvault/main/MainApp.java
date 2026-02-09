package com.passwordvault.main;

import com.passwordvault.dao.UserDAO;
import com.passwordvault.dao.VaultEntryDAO;
import com.passwordvault.model.User;
import com.passwordvault.model.VaultEntry;
import com.passwordvault.util.DBConnection;

import java.util.Scanner;

public class MainApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        boolean loop = true;
        while(loop){
            System.out.println("\n--- MAIN MENU ---");
            System.out.println("1. Register");
            System.out.println("2. Login");
            System.out.println("3. Exit");
            System.out.println("Enter choice: ");
            int choice = sc.nextInt();
            switch (choice){
                case 1:
                    System.out.println("Enter username:");
                    String username = sc.next();
                    System.out.println("Enter password:");
                    String password = sc.next();
                    User user = new User();
                    user.setUsername(username);
                    user.setPassword(password);
                    UserDAO userDAO = new UserDAO();
                    boolean bool = userDAO.registerUser(user);
                    if(bool){
                        System.out.println("User registered successfully");
                    }else{
                        System.out.println("Registration failed");
                    }
                    break;
                case 2:
                    System.out.println("Enter username:");
                    String username1 = sc.next();
                    System.out.println("Enter password:");
                    String password1 = sc.next();
                    User user1 = new User();
                    user1.setUsername(username1);
                    user1.setPassword(password1);
                    UserDAO userDAO1 = new UserDAO();
                    int userId = userDAO1.loginUser(user1);
                    if(userId!=-1){
                        System.out.println("Login successful");
                        System.out.println("Welcome "+user1.getUsername());
                        boolean isLoggedIn = true;
                        while (isLoggedIn) {
                            System.out.println("\n--- VAULT MENU ---");
                            System.out.println("1. Add Password");
                            System.out.println("2. View Passwords");
                            System.out.println("3. Delete Password");
                            System.out.println("4. Update Password");
                            System.out.println("5. Logout");
                            System.out.println("Enter choice: ");
                            int vaultChoice = sc.nextInt();
                            switch (vaultChoice) {
                                case 1:
                                    System.out.println("Enter site name:");
                                    String siteName = sc.next();
                                    System.out.println("Enter site username:");
                                    String siteUsername = sc.next();
                                    System.out.println("Enter site password:");
                                    String sitePassword = sc.next();
                                    VaultEntry entry = new VaultEntry();
                                    entry.setSiteName(siteName);
                                    entry.setSiteUsername(siteUsername);
                                    entry.setSitePassword(sitePassword);
                                    entry.setUserId(userId);
                                    VaultEntryDAO vaultDAO = new VaultEntryDAO();
                                    boolean added = vaultDAO.addEntry(entry);
                                    if(added){
                                        System.out.println("Password saved successfully \uD83D\uDD10");
                                    }else{
                                        System.out.println("Failed to save password");
                                    }
                                    break;

                                case 2:
                                    VaultEntryDAO vaultDAO2 = new VaultEntryDAO();
                                    vaultDAO2.viewEntries(userId);
                                    break;

                                case 3:
                                    VaultEntryDAO vaultDAO3 = new VaultEntryDAO();
                                    vaultDAO3.viewEntries(userId);
                                    System.out.println("Enter Entry ID to delete:");
                                    int entryId = sc.nextInt();
                                    boolean deleted = vaultDAO3.deleteEntry(entryId, userId);
                                    if (deleted) {
                                        System.out.println("Password deleted successfully");
                                    } else {
                                        System.out.println("Invalid ID or deletion failed");
                                    }
                                    break;

                                case 4:
                                    VaultEntryDAO vaultDAO4 = new VaultEntryDAO();
                                    vaultDAO4.viewEntries(userId);
                                    System.out.println("Enter Entry ID to update:");
                                    int entryID = sc.nextInt();
                                    System.out.println("Enter new username:");
                                    String newUsername = sc.next();
                                    System.out.println("Enter new password:");
                                    String newPassword = sc.next();
                                    boolean updated = vaultDAO4.updateEntry(entryID, userId, newUsername, newPassword);
                                    if (updated) {
                                        System.out.println("Password updated successfully");
                                    } else {
                                        System.out.println("Update failed. Invalid ID.");
                                    }
                                    break;

                                case 5:
                                    System.out.println("Logged out successfully");
                                    isLoggedIn = false;
                                    break;

                                default:
                                    System.out.println("Invalid choice");
                            }
                        }
                    }else{
                        System.out.println("Invalid credentials");
                    }
                    break;
                case 3:
                    System.out.println("Exited successfully");
                    loop = false;
                    break;

                default:
                    System.out.println("Invalid choice");
            }
        }
    }
}
