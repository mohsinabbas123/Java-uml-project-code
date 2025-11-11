package com.uml1;

import java.util.ArrayList;
import java.util.List;

public class Dropbox  implements CloudStorageProvider {

	 private final List<String> storedFiles = new ArrayList<>();

	    @Override
	    public void storeFile(String name) {
	        storedFiles.add(name);
	        System.out.println("Dropbox: Stored file '" + name + "'");
	    }

	    @Override
	    public String getFile(String name) {
	        if (storedFiles.contains(name)) {
	            return "Dropbox: Content of '" + name + "'";
	        } else {
	            return "Dropbox: File '" + name + "' not found";
	        }
	    }
	}
