/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */


package com.cache;

public interface Cache<K, V> {
    V get(K key);
    void put(K key, V value);
    int size();
    void clear();
}