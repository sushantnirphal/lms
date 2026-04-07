package com.airtribe.lms.utils;

import java.nio.file.AtomicMoveNotSupportedException;
import java.util.concurrent.atomic.AtomicInteger;

public class IdGenerator {

    private static final AtomicInteger bookCounter = new AtomicInteger(100);
    private static final AtomicInteger patronCounter = new AtomicInteger(100);
    private static final AtomicInteger loanCounter = new AtomicInteger(100);
    private static final AtomicInteger reservationCounter = new AtomicInteger(100);


    public static String generateBookId(){
        return "BookId:"+bookCounter.incrementAndGet();
    }

    public static String generatePatronId(){
        return "PatronId:"+patronCounter.incrementAndGet();
    }
    public static String generateLoanId(){
        return "LoanId:"+loanCounter.incrementAndGet();
    }
    public static String generateReservationId(){
        return "ReservationId:"+reservationCounter.incrementAndGet();
    }

}
