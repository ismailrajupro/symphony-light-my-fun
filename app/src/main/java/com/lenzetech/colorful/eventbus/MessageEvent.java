package com.lenzetech.colorful.eventbus;

/* JADX INFO: loaded from: classes.dex */
public class MessageEvent {
    private byte[] bytesInfo;
    private EventType eventType;

    public MessageEvent(EventType eventType, byte[] bArr) {
        setEventType(eventType);
        setBytesInfo(bArr);
    }

    public byte[] getBytesInfo() {
        return this.bytesInfo;
    }

    public void setBytesInfo(byte[] bArr) {
        this.bytesInfo = bArr;
    }

    public EventType getEventType() {
        return this.eventType;
    }

    public void setEventType(EventType eventType) {
        this.eventType = eventType;
    }
}
