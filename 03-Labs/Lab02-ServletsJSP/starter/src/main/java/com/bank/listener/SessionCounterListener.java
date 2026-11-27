package com.bank.listener;

/* © Copyright 2026 Olivier Planson. All rights reserved. Reproduction prohibited. Made with IBM Bob. */

import jakarta.servlet.ServletContext;
import jakarta.servlet.annotation.WebListener;
import jakarta.servlet.http.*;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.logging.Logger;

/**
 * Session Counter Listener - Exercise 3
 * 
 * TODO: Implement session listener that:
 * 1. Tracks active user sessions
 * 2. Counts total sessions created
 * 3. Logs session lifecycle events
 * 4. Stores statistics in ServletContext
 * 
 * @author Your Name
 * @version 1.0
 */
@WebListener
public class SessionCounterListener implements HttpSessionListener, HttpSessionAttributeListener {
    
    private static final Logger LOGGER = Logger.getLogger(SessionCounterListener.class.getName());
    
    // TODO: Create thread-safe counters using AtomicInteger
    private static final AtomicInteger activeSessions = new AtomicInteger(0); // TODO: Initialize
    private static final AtomicInteger totalSessions = new AtomicInteger(0); // TODO: Initialize
    
    @Override
    public void sessionCreated(HttpSessionEvent se) {
        HttpSession session = se.getSession();
        
        // TODO: Increment counters
        int active = activeSessions.incrementAndGet(); // TODO: Increment activeSessions
        int total = totalSessions.incrementAndGet(); // TODO: Increment totalSessions
        
        // TODO: Store statistics in ServletContext
        session.getServletContext().setAttribute("activeSessions", active);
        session.getServletContext().setAttribute("totalSessions", total);

        // TODO: Log session creation with ID and counters
        LOGGER.info("Session created: " + session.getId() + ", activeSessions: " + active + ", totalSessions: " + total);
        
        // TODO: Set session timeout (30 minutes)
        session.setAttribute("timeout", 30);

        // TODO: Store creation time in session
        session.setAttribute("creationTime", session.getCreationTime());
    }
    
    @Override
    public void sessionDestroyed(HttpSessionEvent se) {
        HttpSession session = se.getSession();
        
        // TODO: Decrement active sessions counter
        int active = activeSessions.decrementAndGet(); // TODO: Decrement activeSessions
        
        // TODO: Update ServletContext
        session.getServletContext().setAttribute("activeSessions", active);
        
        // TODO: Calculate session duration
        Long creationTime = (Long) session.getAttribute("creationTime"); // TODO: Get creation time from session
        long duration = session.getCreationTime() - creationTime; // TODO: Calculate duration in seconds
        
        // TODO: Log session destruction with ID, active count, and duration
        LOGGER.info("Session created: " + session.getId() + ", activeSessions: " + active + ", duration: " + duration);
        
        // TODO: Log user logout if authenticated (check "user" attribute)
        LOGGER.info("User " + session.getAttribute("user") + " logged out");
    }
    
    @Override
    public void attributeAdded(HttpSessionBindingEvent se) {
        String name = se.getName();
        Object value = se.getValue();
        
        // TODO: Log user login if attribute name is "user"
        if (name.equals("user")) {
            LOGGER.info("User " + name + " logged in");
        }

        // TODO: Log attribute addition (use FINE level)
        LOGGER.fine("Adding: " + name + " :: " + value);
    }
    
    @Override
    public void attributeRemoved(HttpSessionBindingEvent se) {
        String name = se.getName();
        Object value = se.getValue();
        
        // TODO: Log user logout if attribute name is "user"
        if (name.equals("user")) {
            LOGGER.info("User " + name + " logged out");
        }

        // TODO: Log attribute removal (use FINE level)
        LOGGER.fine("Removing: " + name + " :: " + value);
    }

    @Override
    public void attributeReplaced(HttpSessionBindingEvent se) {
        String name = se.getName();
        Object oldValue = se.getValue();
        Object newValue = se.getSession().getAttribute(name);
        
        // TODO: Log attribute replacement (use FINE level)
        LOGGER.fine("Replaced: " + name + " :: " + oldValue + " with: " + newValue);
    }
    
    /**
     * TODO: Implement method to get the number of active sessions
     */
    public static int getActiveSessions() {
        return activeSessions.get(); // TODO: Return activeSessions count
    }
    
    /**
     * TODO: Implement method to get the total number of sessions created
     */
    public static int getTotalSessions() {
        return totalSessions.get(); // TODO: Return totalSessions count
    }
    
    /**
     * TODO: Implement method to reset counters (for testing)
     */
    public static void resetCounters() {
        // TODO: Reset both counters to 0
        // TODO: Log reset action
        activeSessions.set(0);
        totalSessions.set(0);
        LOGGER.info("Reset session counters to 0");
    }
}

// Made with Bob
