package com.jaya.data;

public record LoginCase (String username, String password, Expected expected){

    @Override
    public String toString(){
        return "%s / %s -> %s".formatted(username.isEmpty()? "<empty>" : username, password, expected);
    }
}
