package com.bank.web;

/* © Copyright 2026 Olivier Planson. All rights reserved. Reproduction prohibited. Made with IBM Bob. */

import com.bank.model.Client;
import com.bank.model.Account;
import com.bank.service.ClientService;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.HashMap;
import java.util.List;

/**
 * Controller servlet for managing clients.
 * Handles all client-related HTTP requests.
 * Uses JavaBeans pattern (no CDI).
 *
 * TODO: Implement the MVC controller pattern:
 * 1. Complete init() method
 * 2. Implement doGet() routing
 * 3. Implement doPost() form handling
 * 4. Add helper methods for each action
 */
@WebServlet(
    name = "ClientController",
    urlPatterns = {"/clients", "/client"},
    loadOnStartup = 1
)
public class ClientController extends HttpServlet {
    
    private ClientService clientService;
    
    // Configuration properties (read from ServletContext init parameters)
    private int defaultPageSize;
    private boolean deletionEnabled;
    private String appName;
    
    /**
     * Initialize the servlet.
     *
     * TODO: Implement this method
     * Steps:
     * 1. Create ClientService instance (JavaBean)
     * 2. Read configuration from ServletContext init parameters
     * 3. Add some sample data for testing
     * 4. Log initialization message
     */
    @Override
    public void init() throws ServletException {
        super.init();
        
        // TODO: Initialize clientService (JavaBean)
         clientService = new ClientService();
        
        // TODO: Read configuration from ServletContext
        // Example:
         String pageSizeParam = getServletContext().getInitParameter("web.pagination.default.size");
         defaultPageSize = (pageSizeParam != null) ? Integer.parseInt(pageSizeParam) : 10;

         String deletionEnabledParam = getServletContext().getInitParameter("feature.client.deletion.enabled");
         deletionEnabled = (deletionEnabledParam != null) ? Boolean.parseBoolean(deletionEnabledParam) : true;

        String appNameParam = getServletContext().getInitParameter("app.name");
         appName = (appNameParam != null) ? appNameParam : "Banking App";
        
        // TODO: Add sample data
        // Create 3-5 sample clients with accounts
        // Example:
         Client client1 = new Client("John Doe", "john@example.com");
         clientService.create(client1);
         Account account1 = new Account("FR7612345678901234567890123", 1000.0, "CHECKING", client1.getId());
         account1.setId(1L);
         client1.addAccount(account1);

        Client client2 = new Client("Etienne Kita", "etienne.kita@example.com");
        clientService.create(client2);
        Account account21 = new Account("FR7612345678901234567890777", 6700.0, "CHECKING", client2.getId());
        account21.setId(2L);
        Account account22 = new Account("FR7612345678901234567890778", 2000.0, "CHECKING", client2.getId());
        account22.setId(3L);
        client2.addAccount(account21);
        client2.addAccount(account22);

        Client client3 = new Client("Théo Constant", "theo.con@example.com");
        clientService.create(client3);
        Account account31 = new Account("FR7612345678901234567890727", 67.0, "CHECKING", client2.getId());
        account31.setId(4L);
        Account account32 = new Account("FR7612345678901234567890728", 6.9, "CHECKING", client2.getId());
        account32.setId(5L);
        Account account33 = new Account("FR7612345678901234567890729", -2.0, "CHECKING", client2.getId());
        account33.setId(6L);
        client3.addAccount(account31);
        client3.addAccount(account32);
        client3.addAccount(account33);

        log("ClientController initialized successfully");
    }
    
    /**
     * Handle GET requests.
     * Routes to appropriate handler based on action parameter.
     * 
     * TODO: Implement routing logic
     * Actions:
     * - null or "list": show client list
     * - "view": show client details
     * - "new": show empty form
     * - "edit": show form with client data
     */
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        
        String action = req.getParameter("action");
        
        // TODO: Implement
        if ("/clients".equals(req.getServletPath())) {
            listClients(req, resp);

        } else if ("/client".equals(req.getServletPath())) {
            if (action == null || "list".equals(action)) {
                resp.sendRedirect(req.getContextPath() + "/clients");
            } else if ("view".equals(action)) {
                req.setAttribute("deletionEnabled", deletionEnabled);
                viewClient(req, resp);
            } else if ("new".equals(action)) {
                showForm(req, resp);
            } else if ("edit".equals(action)) {
                var id = Long.parseLong(req.getParameter("id"));
                var client = clientService.findById(id);
                req.setAttribute("client", client);
                showForm(req, resp);
            } else {
                resp.sendError(HttpServletResponse.SC_BAD_REQUEST, "Unknown action: " + action);
            }
        } else {
            resp.sendError(HttpServletResponse.SC_NOT_FOUND);
        }
        
    }
    
    /**
     * Handle POST requests.
     * Processes form submissions.
     * 
     * TODO: Implement form handling
     * Actions:
     * - "create": create new client
     * - "update": update existing client
     * - "delete": delete client
     * Use PRG pattern (Post-Redirect-Get)
     */
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        
        String action = req.getParameter("action");
        
        // TODO: Implement form handling
        switch(action) {
            case "create":
                createClient(req, resp);
                break;
            case "update":
                updateClient(req, resp);
                break;
            case "delete":
                deleteClient(req, resp);
                break;
            default:
                resp.sendError(HttpServletResponse.SC_BAD_REQUEST, "Unknown action: " + action);
                return;
        }
        
    }
    
    /**
     * Display list of all clients.
     * 
     * TODO: Implement this method
     * Steps:
     * 1. Get all clients from service
     * 2. Set clients as request attribute
     * 3. Set other attributes (appName, deletionEnabled)
     * 4. Forward to client-list.jsp
     */
    private void listClients(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        
        // TODO: Get clients from service
        var clients = clientService.findAll();

        req.setAttribute("clients", clients);
        req.setAttribute("appName", appName);
        req.setAttribute("deletionEnabled", deletionEnabled);
        
        // TODO: Set attributes
        
        
        // TODO: Forward to JSP
        req.getRequestDispatcher("/WEB-INF/views/client-list.jsp").forward(req, resp);
        
    }
    
    /**
     * Display details of a specific client.
     * 
     * TODO: Implement this method
     * Steps:
     * 1. Get id parameter
     * 2. Find client by ID
     * 3. If not found, send 404 error
     * 4. Set client as request attribute
     * 5. Forward to client-details.jsp
     */
    private void viewClient(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        
        // TODO: Get id parameter and parse to Long
        var id = Long.parseLong(req.getParameter("id"));

        
        
        // TODO: Find client
        var iencli = clientService.findById(id);
        
        // TODO: Check if found
        if(iencli == null) {
            resp.sendError(HttpServletResponse.SC_NOT_FOUND, "Id not found");
        }
        
        // TODO: Set attribute and forward
        req.setAttribute("client", iencli);
        req.getRequestDispatcher("/WEB-INF/views/client-details.jsp").forward(req, resp);
    }
    
    /**
     * Show form for creating/editing client.
     * 
     * TODO: Implement this method
     * Steps:
     * 1. If editing, get id and find client
     * 2. Set client as attribute (null for new)
     * 3. Forward to client-form.jsp
     */
    private void showForm(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        //attribute for edit is set in doGet
        req.getRequestDispatcher("/WEB-INF/views/client-form.jsp").forward(req, resp);
        
    }
    
    /**
     * Create a new client.
     * 
     * TODO: Implement this method
     * Steps:
     * 1. Get form parameters (name, email)
     * 2. Validate input
     * 3. Create Client object
     * 4. Save using service
     * 5. Redirect to list with success message (PRG pattern)
     */
    private void createClient(HttpServletRequest req, HttpServletResponse resp)
            throws IOException, ServletException {

        var name = req.getParameter("name");
        var email = req.getParameter("email");

        if (name == null) {
            resp.sendRedirect("/client?action=new&error=name_required");
            return;
        }
        if (email == null) {
            resp.sendRedirect("/client?action=new&error=email_required");
            return;
        }

        clientService.create(new Client(name, email));

        resp.sendRedirect("/clients?message=created");

    }
    
    /**
     * Update an existing client.
     * 
     * TODO: Implement this method
     * Similar to createClient but:
     * 1. Get id parameter
     * 2. Find existing client
     * 3. Update fields
     * 4. Save using service
     * 5. Redirect to list
     */
    private void updateClient(HttpServletRequest req, HttpServletResponse resp)
            throws IOException, ServletException {

        var id = Long.parseLong(req.getParameter("id"));
        var name = req.getParameter("name");
        var email = req.getParameter("email");

        if (name == null) {
            resp.sendRedirect("/client?action=edit&error=name_required");
            return;
        }
        if (email == null) {
            resp.sendRedirect("/client?action=edit&error=email_required");
            return;
        }

        var client = clientService.findById(id);
        if(client == null) {
            resp.sendError(HttpServletResponse.SC_NOT_FOUND, "Client with id " + id + " does not exist");
            return;
        }
        client.setName(name);
        client.setEmail(email);

        clientService.update(client);

        resp.sendRedirect("/clients?message=updated");
    }
    
    /**
     * Delete a client.
     * 
     * TODO: Implement this method
     * Steps:
     * 1. Check if deletion is enabled (deletionEnabled)
     * 2. Get id parameter
     * 3. Delete using service
     * 4. Redirect to list
     */
    private void deleteClient(HttpServletRequest req, HttpServletResponse resp)
            throws IOException {

        var id = Long.parseLong(req.getParameter("id"));

        if (!deletionEnabled) {
            resp.sendError(HttpServletResponse.SC_FORBIDDEN, "Client deletion is disabled");
            return;
        }


        var client = clientService.findById(id);
        if(client == null) {
            resp.sendError(HttpServletResponse.SC_NOT_FOUND, "Client with id " + id + " does not exist");
            return;
        }
        clientService.delete(client.getId());

        resp.sendRedirect("/clients?message=deleted");
    }
    
    /**
     * Cleanup resources.
     */
    @Override
    public void destroy() {
        log("ClientController destroyed");
        super.destroy();
    }
}

// Made with Love <3, Etienne & Theo
