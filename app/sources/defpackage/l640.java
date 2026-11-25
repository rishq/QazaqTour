package defpackage;

import android.os.SystemClock;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class l640 {
    public static final aij a;

    static {
        aij y540Var;
        try {
            SystemClock.elapsedRealtimeNanos();
            y540Var = new h540();
        } catch (Throwable unused) {
            SystemClock.elapsedRealtime();
            y540Var = new y540();
        }
        a = y540Var;
    }
}
