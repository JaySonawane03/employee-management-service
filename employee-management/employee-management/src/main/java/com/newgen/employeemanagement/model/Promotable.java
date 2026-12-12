package com.newgen.employeemanagement.model;

public interface Promotable {

    String nextRole();

    default void promote() {
        System.out.println("Congratulations! You are being promoted to " + nextRole());
    }
}
