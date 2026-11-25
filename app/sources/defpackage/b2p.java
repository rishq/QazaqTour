package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class b2p {
    public o71 b;
    public wz4 c;
    public float d = 1.0f;
    public huh e = huh.Ltr;

    public static /* synthetic */ void f(b2p b2pVar, yr9 yr9Var, long j, ee3 ee3Var, int i) {
        if ((i & 4) != 0) {
            ee3Var = null;
        }
        b2pVar.e(yr9Var, j, 1.0f, ee3Var);
    }

    public abstract void a(float f);

    public abstract void b(wz4 wz4Var);

    public final void e(yr9 yr9Var, long j, float f, wz4 wz4Var) {
        if (this.d != f) {
            a(f);
            this.d = f;
        }
        if (!Intrinsics.f(this.c, wz4Var)) {
            b(wz4Var);
            this.c = wz4Var;
        }
        huh layoutDirection = yr9Var.getLayoutDirection();
        if (this.e != layoutDirection) {
            c(layoutDirection);
            this.e = layoutDirection;
        }
        int i = (int) (j >> 32);
        float fIntBitsToFloat = Float.intBitsToFloat((int) (yr9Var.e() >> 32)) - Float.intBitsToFloat(i);
        int i2 = (int) (j & 4294967295L);
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (yr9Var.e() & 4294967295L)) - Float.intBitsToFloat(i2);
        ((s0f) yr9Var.B0().b).u(0.0f, 0.0f, fIntBitsToFloat, fIntBitsToFloat2);
        if (f > 0.0f) {
            try {
                if (Float.intBitsToFloat(i) > 0.0f && Float.intBitsToFloat(i2) > 0.0f) {
                    h(yr9Var);
                }
            } finally {
                ((s0f) yr9Var.B0().b).u(-0.0f, -0.0f, -fIntBitsToFloat, -fIntBitsToFloat2);
            }
        }
    }

    public long g() {
        return 9205357640488583168L;
    }

    public abstract void h(yr9 yr9Var);

    public void c(huh huhVar) {
    }
}
