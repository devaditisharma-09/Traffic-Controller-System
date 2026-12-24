package com.traffic.logic;

public class AdminService {

    private UserService userService = new UserService();
    private ComplaintService complaintService = new ComplaintService();
    private ParkingService parkingService = new ParkingService();
    private TrafficLogger trafficLogger = new TrafficLogger();

    public void viewUsers() {
        userService.getAllUsers();
    }

    public void viewComplaints() {
        complaintService.viewAllComplaints();
    }

    public void viewParking() {
        parkingService.viewAllParking();
    }

    public void viewTrafficStatistics() {
        trafficLogger.viewSignalStatistics();
    }
}


