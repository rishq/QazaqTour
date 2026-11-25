package defpackage;

import ch.qos.logback.core.net.SyslogConstants;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class bq3 {
    public static final float a;
    public static final float b;
    public static final cso c;

    static {
        new cso(16.0f, 8.0f, 16.0f, 8.0f);
        a = 64.0f;
        b = 36.0f;
        c = new cso(8.0f, 8.0f, 8.0f, 8.0f);
    }

    public static pl8 a(long j, long j2, long j3, long j4, rk5 rk5Var, int i) {
        long jU;
        long jC;
        if ((i & 1) != 0) {
            j = ((t05) ((wce) rk5Var).n(u05.a)).d();
        }
        long j5 = j;
        if ((i & 2) != 0) {
            j2 = u05.b(j5, rk5Var);
        }
        long j6 = j2;
        if ((i & 4) != 0) {
            bx9 bx9Var = u05.a;
            wce wceVar = (wce) rk5Var;
            jU = uq50.u(vz4.c(((t05) wceVar.n(bx9Var)).c(), 0.12f), ((t05) wceVar.n(bx9Var)).f());
        } else {
            jU = j3;
        }
        if ((i & 8) != 0) {
            bx9 bx9Var2 = u05.a;
            wce wceVar2 = (wce) rk5Var;
            long jC2 = ((t05) wceVar2.n(bx9Var2)).c();
            long j7 = ((vz4) wceVar2.n(wa6.a)).a;
            if (((t05) wceVar2.n(bx9Var2)).g()) {
                uq50.R(j7);
            } else {
                uq50.R(j7);
            }
            jC = vz4.c(jC2, 0.38f);
        } else {
            jC = j4;
        }
        return new pl8(j5, j6, jU, jC);
    }

    public static sl8 b(float f, float f2, rk5 rk5Var, int i, int i2) {
        if ((i2 & 1) != 0) {
            f = 2.0f;
        }
        float f3 = f;
        float f4 = (i2 & 2) != 0 ? 8.0f : f2;
        float f5 = (i2 & 8) != 0 ? 4.0f : 8.0f;
        float f6 = (i2 & 16) != 0 ? 4.0f : 8.0f;
        boolean z = ((((i & 14) ^ 6) > 4 && ((wce) rk5Var).e(f3)) || (i & 6) == 4) | ((((i & SyslogConstants.LOG_ALERT) ^ 48) > 32 && ((wce) rk5Var).e(f4)) || (i & 48) == 32) | ((((i & 896) ^ 384) > 256 && ((wce) rk5Var).e(0.0f)) || (i & 384) == 256) | ((((i & 7168) ^ 3072) > 2048 && ((wce) rk5Var).e(f5)) || (i & 3072) == 2048) | ((((57344 & i) ^ 24576) > 16384 && ((wce) rk5Var).e(f6)) || (i & 24576) == 16384);
        wce wceVar = (wce) rk5Var;
        Object objO0 = wceVar.o0();
        if (z || objO0 == qk5.a) {
            sl8 sl8Var = new sl8(f3, f4, 0.0f, f5, f6);
            wceVar.R0(sl8Var);
            objO0 = sl8Var;
        }
        return (sl8) objO0;
    }

    public static pl8 c(long j, rk5 rk5Var, int i) {
        long j2 = vz4.i;
        if ((i & 2) != 0) {
            j = ((t05) ((wce) rk5Var).n(u05.a)).d();
        }
        long j3 = j;
        bx9 bx9Var = u05.a;
        wce wceVar = (wce) rk5Var;
        long jC = ((t05) wceVar.n(bx9Var)).c();
        long j4 = ((vz4) wceVar.n(wa6.a)).a;
        if (((t05) wceVar.n(bx9Var)).g()) {
            uq50.R(j4);
        } else {
            uq50.R(j4);
        }
        return new pl8(j2, j3, j2, vz4.c(jC, 0.38f));
    }
}
