package com.alura.ForumHub.utils.interfaces;

public interface IConvertData {
    <T> String transformInJson(T object);
    <T> T getDataByJson(String json, Class<T> tClass);
}
