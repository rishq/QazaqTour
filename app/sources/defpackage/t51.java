package defpackage;

import android.content.Context;
import android.os.Build;
import android.widget.EdgeEffect;
import androidx.compose.runtime.b;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class t51 {
    public final j39 a;
    public long b = 9205357640488583168L;
    public final ay9 c;
    public final uhl d;
    public final boolean e;
    public boolean f;
    public long g;
    public long h;
    public final du8 i;

    public t51(Context context, j39 j39Var, long j, cso csoVar) {
        this.a = j39Var;
        ay9 ay9Var = new ay9(context, uq50.g0(j));
        this.c = ay9Var;
        this.d = b.d(Unit.a, jy9.B);
        this.e = true;
        this.g = 0L;
        this.h = -1L;
        s51 s51Var = new s51(this, (byte) 0);
        msq msqVar = owx.a;
        uwx uwxVar = new uwx(null, null, null, s51Var);
        this.i = Build.VERSION.SDK_INT >= 31 ? new scx(uwxVar, this, ay9Var) : new d1f(uwxVar, this, ay9Var, csoVar);
    }

    public final void a() {
        boolean z;
        ay9 ay9Var = this.c;
        EdgeEffect edgeEffect = ay9Var.d;
        boolean z2 = true;
        if (edgeEffect != null) {
            edgeEffect.onRelease();
            z = !edgeEffect.isFinished();
        } else {
            z = false;
        }
        EdgeEffect edgeEffect2 = ay9Var.e;
        if (edgeEffect2 != null) {
            edgeEffect2.onRelease();
            z = !edgeEffect2.isFinished() || z;
        }
        EdgeEffect edgeEffect3 = ay9Var.f;
        if (edgeEffect3 != null) {
            edgeEffect3.onRelease();
            z = !edgeEffect3.isFinished() || z;
        }
        EdgeEffect edgeEffect4 = ay9Var.g;
        if (edgeEffect4 != null) {
            edgeEffect4.onRelease();
            if (edgeEffect4.isFinished() && !z) {
                z2 = false;
            }
            z = z2;
        }
        if (z) {
            d();
        }
    }

    /* JADX WARN: Code duplicated, block: B:102:0x01be  */
    /* JADX WARN: Code duplicated, block: B:108:0x01dc  */
    /* JADX WARN: Code duplicated, block: B:110:0x01e4  */
    /* JADX WARN: Code duplicated, block: B:118:0x020a  */
    /* JADX WARN: Code duplicated, block: B:124:0x0228  */
    /* JADX WARN: Code duplicated, block: B:126:0x0230  */
    /* JADX WARN: Code duplicated, block: B:57:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Code duplicated, block: B:92:0x0185  */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0058, code lost:
    
        if (r19.invoke(r0, r3) == r4) goto L98;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object b(long r17, kotlin.jvm.functions.Function2 r19, defpackage.yk6 r20) {
        /*
            Method dump skipped, instruction units count: 596
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.t51.b(long, kotlin.jvm.functions.Function2, yk6):java.lang.Object");
    }

    public final long c() {
        long jY = this.b;
        if ((9223372034707292159L & jY) == 9205357640488583168L) {
            jY = o41.y(this.g);
        }
        float fIntBitsToFloat = Float.intBitsToFloat((int) (jY >> 32)) / Float.intBitsToFloat((int) (this.g >> 32));
        return (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (jY & 4294967295L)) / Float.intBitsToFloat((int) (this.g & 4294967295L)))) & 4294967295L) | (Float.floatToRawIntBits(fIntBitsToFloat) << 32);
    }

    public final void d() {
        if (this.e) {
            ((nqw) this.d).setValue(Unit.a);
        }
    }

    public final float e(long j) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (c() >> 32));
        int i = (int) (j & 4294967295L);
        float fIntBitsToFloat2 = Float.intBitsToFloat(i) / Float.intBitsToFloat((int) (this.g & 4294967295L));
        EdgeEffect edgeEffectF = this.c.f();
        float fC = -fIntBitsToFloat2;
        float f = 1.0f - fIntBitsToFloat;
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 31) {
            fC = ai1.c(edgeEffectF, fC, f);
        } else {
            edgeEffectF.onPull(fC, f);
        }
        return (i2 >= 31 ? ai1.b(edgeEffectF) : 0.0f) == 0.0f ? Float.intBitsToFloat((int) (4294967295L & this.g)) * (-fC) : Float.intBitsToFloat(i);
    }

    public final float f(long j) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (c() & 4294967295L));
        int i = (int) (j >> 32);
        float fIntBitsToFloat2 = Float.intBitsToFloat(i) / Float.intBitsToFloat((int) (this.g >> 32));
        EdgeEffect edgeEffectG = this.c.g();
        float f = 1.0f - fIntBitsToFloat;
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 31) {
            fIntBitsToFloat2 = ai1.c(edgeEffectG, fIntBitsToFloat2, f);
        } else {
            edgeEffectG.onPull(fIntBitsToFloat2, f);
        }
        return (i2 >= 31 ? ai1.b(edgeEffectG) : 0.0f) == 0.0f ? Float.intBitsToFloat((int) (this.g >> 32)) * fIntBitsToFloat2 : Float.intBitsToFloat(i);
    }

    public final float g(long j) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (c() & 4294967295L));
        int i = (int) (j >> 32);
        float fIntBitsToFloat2 = Float.intBitsToFloat(i) / Float.intBitsToFloat((int) (this.g >> 32));
        EdgeEffect edgeEffectH = this.c.h();
        float fC = -fIntBitsToFloat2;
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 31) {
            fC = ai1.c(edgeEffectH, fC, fIntBitsToFloat);
        } else {
            edgeEffectH.onPull(fC, fIntBitsToFloat);
        }
        return (i2 >= 31 ? ai1.b(edgeEffectH) : 0.0f) == 0.0f ? Float.intBitsToFloat((int) (this.g >> 32)) * (-fC) : Float.intBitsToFloat(i);
    }

    public final float h(long j) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (c() >> 32));
        int i = (int) (j & 4294967295L);
        float fIntBitsToFloat2 = Float.intBitsToFloat(i) / Float.intBitsToFloat((int) (this.g & 4294967295L));
        EdgeEffect edgeEffectI = this.c.i();
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 31) {
            fIntBitsToFloat2 = ai1.c(edgeEffectI, fIntBitsToFloat2, fIntBitsToFloat);
        } else {
            edgeEffectI.onPull(fIntBitsToFloat2, fIntBitsToFloat);
        }
        return (i2 >= 31 ? ai1.b(edgeEffectI) : 0.0f) == 0.0f ? Float.intBitsToFloat((int) (this.g & 4294967295L)) * fIntBitsToFloat2 : Float.intBitsToFloat(i);
    }

    public final void i(long j) {
        boolean zB = bhw.b(this.g, 0L);
        boolean zB2 = bhw.b(j, this.g);
        this.g = j;
        if (!zB2) {
            int iB = gmk.b(Float.intBitsToFloat((int) (j >> 32)));
            this.c.t((((long) gmk.b(Float.intBitsToFloat((int) (j & 4294967295L)))) & 4294967295L) | (((long) iB) << 32));
        }
        if (zB || zB2) {
            return;
        }
        a();
    }
}
