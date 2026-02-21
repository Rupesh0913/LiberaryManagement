package com.airtribe.LibraryManagement.Util;

public class IdGenerator {

    private int bookCounter = 0;
    private int patronCounter = 0;
    private int loanCounter = 0;

    private static final IdGenerator INSTANCE;

    static {
        INSTANCE = new IdGenerator();
    }

    private IdGenerator(){}

    public static IdGenerator getInstance(){
        return INSTANCE;
    }

    public synchronized int nextBookId(){
        return ++bookCounter;
    }

    public synchronized int nextPatronId(){
        return ++patronCounter;
    }

    public synchronized int nextLoanId(){
        return ++loanCounter;
    }

}
