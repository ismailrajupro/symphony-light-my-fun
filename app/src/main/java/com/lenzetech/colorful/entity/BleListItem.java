package com.lenzetech.colorful.entity;

/* JADX INFO: loaded from: classes.dex */
public class BleListItem {
    public int bleStatus;
    public int id;
    public String mac;
    public String name;
    public int rssi;

    public BleListItem(String str, String str2, int i, int i2) {
        this.name = str;
        this.mac = str2;
        this.rssi = i;
        this.bleStatus = i2;
    }

    public String getName() {
        return this.name;
    }

    public void setName(String str) {
        this.name = str;
    }

    public String getMac() {
        return this.mac;
    }

    public void setMac(String str) {
        this.mac = str;
    }

    public int getRssi() {
        return this.rssi;
    }

    public void setRssi(int i) {
        this.rssi = i;
    }

    public int getBleStatus() {
        return this.bleStatus;
    }

    public void setBleStatus(int i) {
        this.bleStatus = i;
    }
}
