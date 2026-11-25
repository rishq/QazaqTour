package com.facebook.login;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public enum c {
    SUCCESS("success"),
    CANCEL("cancel"),
    ERROR("error");

    public final String b;

    c(String str) {
        this.b = str;
    }

    /* JADX INFO: renamed from: values, reason: to resolve conflict with enum method */
    public static c[] valuesCustom() {
        return (c[]) Arrays.copyOf(values(), 3);
    }

    public final String getLoggingValue() {
        return this.b;
    }
}
