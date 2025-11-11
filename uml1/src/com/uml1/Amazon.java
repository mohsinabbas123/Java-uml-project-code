package com.uml1;

import java.util.ArrayList;
import java.util.List;

public class Amazon implements CloudHostingProvider, CDNProvider, CloudStorageProvider {
	 private final List<String> servers = new ArrayList<>();
	    private final List<String> storedFiles = new ArrayList<>();

	    @Override
	    public void createServer(String region) {
	        String serverName = "amazon-server-" + region + "-" + (servers.size() + 1);
	        servers.add(serverName);
	        System.out.println("Amazon: Created server '" + serverName + "' in region " + region);
	    }

	    @Override
	    public void listServers(String region) {
	        System.out.println("Amazon: Servers (filter region='" + region + "'):");
	        for (String s : servers) {
	            if (s.contains(region)) {
	                System.out.println("  - " + s);
	            }
	        }
	    }

	    @Override
	    public String getCDNAddress() {
	      
	        return "https://cdn.amazon.example.com";
	    }

	    @Override
	    public void storeFile(String name) {
	        storedFiles.add(name);
	        System.out.println("Amazon: Stored file '" + name + "'");
	    }

	    @Override
	    public String getFile(String name) {
	        if (storedFiles.contains(name)) {
	            return "Amazon: Content of '" + name + "'";
	        } else {
	            return "Amazon: File '" + name + "' not found";
	        }
	    }
	}


