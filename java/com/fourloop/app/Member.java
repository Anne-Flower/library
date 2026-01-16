package com.fourloop.app;

public class Member {
    String firstName;
    String lastName;

    public Member(String firstName, String lastName) {
        this.firstName = firstName;
        this.lastName = lastName;
    }

    public String getMemberString(){
        return (firstName + " " + lastName);
    }

    public void displayMember() {
        System.out.println(this.getMemberString());
    }

}
