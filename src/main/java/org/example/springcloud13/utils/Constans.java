package org.example.springcloud13.utils;

public class Constans {

    // CLIENT CONTROLLER
    public static final String CLIENT_BASE_URL = "/clients";
    public static final String CLIENT_GET_BY_ID = "/{id}";
    public static final String CLIENT_DELETE_BY_ID = "/{id}";
    public static final String CLIENT_UPDATE_URL = "/{id}";

    // TRIP CONTROLLER
    public static final String TRIP_BASE_URL = "/trips";
    public static final String TRIP_GET_BY_ID = "/{id}";
    public static final String TRIP_DELETE_BY_ID = "/{id}";
    public static final String TRIP_UPDATE_URL = "/{id}";
    public static final String ADD_CLIENT_TO_TRIP = "/addClient/{idTrip}";
}
