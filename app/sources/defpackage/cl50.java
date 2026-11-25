package defpackage;

import android.os.SystemClock;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class cl50 {
    public final lpi a;
    public final long b;
    public final vl8 c;

    public cl50(lpi lpiVar, long j, vl8 vl8Var) {
        this.a = lpiVar;
        this.c = vl8Var;
        vl8Var.getClass();
        this.b = SystemClock.elapsedRealtime() + j;
    }
}
