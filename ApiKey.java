package com.gatekeeper.model;

import jakarta.persistence.*;

@Entity
@Table(name = "api_keys")
public class ApiKey {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "key_value", unique = true, nullable = false)
    private String keyValue;

    @Column(nullable = false)
    private int limitPerMinute = 10;

    public Long getId() { return id; }
    public String getKeyValue() { return keyValue; }
    public void setKeyValue(String keyValue) { this.keyValue = keyValue; }
    public int getLimitPerMinute() { return limitPerMinute; }
    public void setLimitPerMinute(int limitPerMinute) { this.limitPerMinute = limitPerMinute; }
}