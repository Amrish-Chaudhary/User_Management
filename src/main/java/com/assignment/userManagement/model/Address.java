package com.assignment.userManagement.model;


public record Address (

     int id,
     String street,
     String suite,
     String city,
     String zipcode,
     Geo geo
)
{}
