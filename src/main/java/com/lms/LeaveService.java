package com.lms;
public class LeaveService {
    public boolean processLeave(int balance, int requestedDays) {
        return !(requestedDays <= 0 || requestedDays > balance);
    }
}
