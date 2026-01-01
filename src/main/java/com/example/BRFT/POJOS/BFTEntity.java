package com.example.BRFT.POJOS;

import java.util.Date;

public class BFTEntity {

    private Long id;
    private String username;
    private String password;
    private boolean isBanned;
    private Date BannedDate;
    private int incorrectPasssWordAttempt;

    public BFTEntity(Long id, String username, String password, boolean isBanned, Date bannedDate , int incorrectPasssWordAttempt) {
        this.id = id;
        this.username = username;
        this.password = password;
        this.isBanned = isBanned;
        BannedDate = bannedDate;
        this.incorrectPasssWordAttempt=incorrectPasssWordAttempt;
    }

    public BFTEntity() {
    }

    @Override
    public String toString() {
        return "BFTEntity{" +
                "id=" + id +
                ", username='" + username + '\'' +
                ", password='" + password + '\'' +
                ", isBanned=" + isBanned +
                ", BannedDate=" + BannedDate +
                '}';
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public boolean isBanned() {
        return isBanned;
    }

    public void setBanned(boolean banned) {
        isBanned = banned;
    }

    public Date getBannedDate() {
        return BannedDate;
    }

    public void setBannedDate(Date bannedDate) {
        BannedDate = bannedDate;
    }

    public int getIncorrectPasssWordAttempt() {
        return incorrectPasssWordAttempt;
    }

    public void setIncorrectPasssWordAttempt(int incorrectPasssWordAttempt) {
        this.incorrectPasssWordAttempt = incorrectPasssWordAttempt;
    }
}
