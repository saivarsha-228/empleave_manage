package com.lms;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
public class LeaveServiceTest {
    LeaveService service = new LeaveService();
    @Test 
    void testApproval() { 
        assertTrue(service.processLeave(10, 5)); 
    }
    @Test 
    void testReject() { 
        assertFalse(service.processLeave(5, 10)); 
    }
}
