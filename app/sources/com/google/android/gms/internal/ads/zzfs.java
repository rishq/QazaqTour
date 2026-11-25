package com.google.android.gms.internal.ads;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public class zzfs extends IOException {
    public final int b;

    public zzfs() {
        this.b = 2008;
    }

    public zzfs(String str, int i) {
        super(str);
        this.b = i;
    }

    public zzfs(String str, Exception exc, int i) {
        super(str, exc);
        this.b = i;
    }

    public zzfs(int i, Exception exc) {
        super(exc);
        this.b = i;
    }
}
