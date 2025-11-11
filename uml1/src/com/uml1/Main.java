package com.uml1;

public class Main {

	  public static void main(String[] args) {

	        // Use interfaces where possible (program to interface)
	        CloudStorageProvider storage = new Dropbox();
	        storage.storeFile("project.docx");
	        System.out.println(storage.getFile("project.docx"));

	        System.out.println("----");

	        // Amazon provides hosting + CDN + storage
	        Amazon amazon = new Amazon();
	        amazon.createServer("us-east-1");
	        amazon.createServer("us-east-1");
	        amazon.listServers("us-east-1");
	        amazon.storeFile("data.zip");
	        System.out.println(amazon.getFile("data.zip"));
	        System.out.println("CDN Address: " + amazon.getCDNAddress());
	    }
	}
