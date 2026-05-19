package com.kaveesha.pos.system.Exceptions;

import org.apache.catalina.mbeans.SparseUserDatabaseMBean;

public class UserException extends Exception {
    public UserException(String message) {
        super(message);
    }
}
