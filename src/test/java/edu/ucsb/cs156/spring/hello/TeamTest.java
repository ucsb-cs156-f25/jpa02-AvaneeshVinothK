package edu.ucsb.cs156.spring.hello;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertFalse;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class TeamTest {

    Team team;

    @BeforeEach
    public void setup() {
        team = new Team("test-team");    
    }

    @Test
    public void getName_returns_correct_name() {
       assert(team.getName().equals("test-team"));
    }

   @Test
    public void toString_returns_correct_string() {
        assertEquals("Team(name=test-team, members=[])", team.toString());
    }

    @Test
    public void equals_returns_correct_value() {
        Team t1 = new Team("f25-11");
        Team t2 = new Team("f25-11");
        Team t3 = new Team("f25-11");
        Team t4 = new Team("f25");
        t1.addMember("Avaneesh K.");
        t2.addMember("Avaneesh K.");
        t3.addMember("Bob B.");
        t4.addMember("Avaneesh K.");
        String diff_class = "different class";
        // Case 1 Same Object
        assertTrue(t1.equals(t1), "Object should equal itself");

        // Case 2 Different Class
        assertFalse(t1.equals(diff_class));

        //Case 3 
        assertTrue(t1.equals(t2));
        assertFalse(t1.equals(t3));
        assertFalse(t1.equals(t4));
    }

    @Test
    public void hashCode_returns_consistent_value() {
        Team t1 = new Team();
        t1.setName("foo");
        t1.addMember("bar");
        Team t2 = new Team();
        t2.setName("foo");
        t2.addMember("bar");
        assertEquals(t1.hashCode(), t2.hashCode());
        int result = t1.hashCode();
        int expectedResult = 130294;
        assertEquals(expectedResult, result);
    }
}
