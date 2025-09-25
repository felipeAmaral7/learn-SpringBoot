package com.learnspring.screenmatch.service;

public interface IConverteDados {
    <T> T getDate (String json, Class<T> clazz);
}
