package com.qazaqtour.model.rpc;

import defpackage.u;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public class Meta {
    public int items;
    public String status;
    public String timestamp;

    public Meta(String str, int i, String str2) {
        this.status = str;
        this.items = i;
        this.timestamp = str2;
    }

    public int getItems() {
        return this.items;
    }

    public String getStatus() {
        return this.status;
    }

    public String getTimestamp() {
        return this.timestamp;
    }

    public void setItems(int i) {
        this.items = i;
    }

    public void setStatus(String str) {
        this.status = str;
    }

    public void setTimestamp(String str) {
        this.timestamp = str;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("Meta [status=");
        sb.append(this.status);
        sb.append(", items=");
        sb.append(this.items);
        sb.append(", timestamp=");
        return u.p(sb, this.timestamp, "]");
    }

    public Meta() {
    }
}
