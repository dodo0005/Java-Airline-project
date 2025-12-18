package com.example.airline.dto;

public class UpdateBookRequest {

    private String typeOfSeat;

    public UpdateBookRequest() {}  // default constructor

    public UpdateBookRequest(String typeOfSeat) {
        this.typeOfSeat = typeOfSeat;
    }

    public String getTypeOfSeat() {
        return typeOfSeat;
    }

    public void setTypeOfSeat(String typeOfSeat) {
        this.typeOfSeat = typeOfSeat;
    }
}
