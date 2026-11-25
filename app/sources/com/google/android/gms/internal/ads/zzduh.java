package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public class zzduh extends Exception {
    public final int b;

    public zzduh(String str, Throwable th) {
        super(str, th);
        this.b = 1;
    }

    public zzduh(int i, String str) {
        super(str);
        this.b = i;
    }

    public zzduh(int i) {
        this.b = i;
    }
}
