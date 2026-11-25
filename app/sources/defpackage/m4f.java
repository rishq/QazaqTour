package defpackage;

import android.graphics.Outline;
import android.graphics.Path;
import android.graphics.RectF;
import android.os.Build;
import java.util.Locale;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class m4f {
    public final o4f a;
    public Outline f;
    public float j;
    public p45 k;
    public v71 l;
    public v71 m;
    public boolean n;
    public m74 o;
    public o71 p;
    public int q;
    public boolean s;
    public long t;
    public long u;
    public long v;
    public boolean w;
    public RectF x;
    public j39 b = e78.b;
    public huh c = huh.Ltr;
    public Function1 d = zoa.x;
    public final gp e = new gp(this, 27);
    public boolean g = true;
    public long h = 0;
    public long i = 9205357640488583168L;
    public final lp3 r = new lp3();

    static {
        String lowerCase = Build.FINGERPRINT.toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        lowerCase.equals("robolectric");
    }

    public m4f(o4f o4fVar) {
        this.a = o4fVar;
        o4fVar.s(false);
        this.t = 0L;
        this.u = 0L;
        this.v = 9205357640488583168L;
    }

    public final void a() {
        Outline outline;
        if (this.g) {
            boolean z = this.w;
            Outline outline2 = null;
            o4f o4fVar = this.a;
            if (z || o4fVar.O() > 0.0f) {
                v71 v71Var = this.l;
                if (v71Var != null) {
                    RectF rectF = this.x;
                    if (rectF == null) {
                        rectF = new RectF();
                        this.x = rectF;
                    }
                    boolean z2 = v71Var instanceof v71;
                    if (!z2) {
                        k530.o("Unable to obtain android.graphics.Path");
                        return;
                    }
                    Path path = v71Var.a;
                    path.computeBounds(rectF, false);
                    int i = Build.VERSION.SDK_INT;
                    if (i > 28 || path.isConvex()) {
                        outline = this.f;
                        if (outline == null) {
                            outline = new Outline();
                            this.f = outline;
                        }
                        if (i >= 30) {
                            k.u(outline, v71Var);
                        } else {
                            if (!z2) {
                                k530.o("Unable to obtain android.graphics.Path");
                                return;
                            }
                            outline.setConvexPath(path);
                        }
                        this.n = !outline.canClip();
                    } else {
                        Outline outline3 = this.f;
                        if (outline3 != null) {
                            outline3.setEmpty();
                        }
                        this.n = true;
                        outline = null;
                    }
                    this.l = v71Var;
                    if (outline != null) {
                        outline.setAlpha(o4fVar.b());
                        outline2 = outline;
                    }
                    o4fVar.C(outline2, (4294967295L & ((long) Math.round(rectF.height()))) | (((long) Math.round(rectF.width())) << 32));
                    if (this.n && this.w) {
                        o4fVar.s(false);
                        o4fVar.f();
                    } else {
                        o4fVar.s(this.w);
                    }
                } else {
                    o4fVar.s(this.w);
                    Outline outline4 = this.f;
                    if (outline4 == null) {
                        outline4 = new Outline();
                        this.f = outline4;
                    }
                    Outline outline5 = outline4;
                    long jK0 = bb20.K0(this.u);
                    long j = this.h;
                    long j2 = this.i;
                    if (j2 != 9205357640488583168L) {
                        jK0 = j2;
                    }
                    int i2 = (int) (j >> 32);
                    int i3 = (int) (j & 4294967295L);
                    int i4 = (int) (jK0 >> 32);
                    int i5 = (int) (jK0 & 4294967295L);
                    outline5.setRoundRect(Math.round(Float.intBitsToFloat(i2)), Math.round(Float.intBitsToFloat(i3)), Math.round(Float.intBitsToFloat(i4) + Float.intBitsToFloat(i2)), Math.round(Float.intBitsToFloat(i5) + Float.intBitsToFloat(i3)), this.j);
                    outline5.setAlpha(o4fVar.b());
                    o4fVar.C(outline5, (4294967295L & ((long) Math.round(Float.intBitsToFloat(i5)))) | (((long) Math.round(Float.intBitsToFloat(i4))) << 32));
                }
            } else {
                o4fVar.s(false);
                o4fVar.C(null, 0L);
            }
        }
        this.g = false;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0068 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:24:0x006a A[LOOP:0: B:14:0x002d->B:24:0x006a, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:29:0x006d A[EDGE_INSN: B:29:0x006d->B:25:0x006d BREAK  A[LOOP:0: B:14:0x002d->B:24:0x006a], SYNTHETIC] */
    public final void b() {
        if (this.s && this.q == 0) {
            lp3 lp3Var = this.r;
            m4f m4fVar = (m4f) lp3Var.c;
            if (m4fVar != null) {
                m4fVar.q--;
                m4fVar.b();
                lp3Var.c = null;
            }
            ohl ohlVar = (ohl) lp3Var.e;
            if (ohlVar != null) {
                Object[] objArr = ohlVar.b;
                long[] jArr = ohlVar.a;
                int length = jArr.length - 2;
                if (length >= 0) {
                    int i = 0;
                    while (true) {
                        long j = jArr[i];
                        if ((((~j) << 7) & j & (-9187201950435737472L)) == -9187201950435737472L) {
                            if (i != length) {
                                break;
                                break;
                            }
                            i++;
                        } else {
                            int i2 = 8 - ((~(i - length)) >>> 31);
                            for (int i3 = 0; i3 < i2; i3++) {
                                if ((255 & j) < 128) {
                                    m4f m4fVar2 = (m4f) objArr[(i << 3) + i3];
                                    m4fVar2.q--;
                                    m4fVar2.b();
                                }
                                j >>= 8;
                            }
                            if (i2 != 8) {
                                break;
                            } else if (i != length) {
                                break;
                            } else {
                                i++;
                            }
                        }
                    }
                }
                ohlVar.b();
            }
            this.a.f();
        }
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0094 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:30:0x0096 A[LOOP:0: B:20:0x0059->B:30:0x0096, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:34:0x0099 A[EDGE_INSN: B:34:0x0099->B:31:0x0099 BREAK  A[LOOP:0: B:20:0x0059->B:30:0x0096], SYNTHETIC] */
    public final void c(yr9 yr9Var) {
        lp3 lp3Var = this.r;
        lp3Var.d = (m4f) lp3Var.c;
        ohl ohlVar = (ohl) lp3Var.e;
        if (ohlVar != null && ohlVar.h()) {
            ohl ohlVar2 = (ohl) lp3Var.f;
            if (ohlVar2 == null) {
                ohl ohlVar3 = kuu.a;
                ohlVar2 = new ohl();
                lp3Var.f = ohlVar2;
            }
            ohlVar2.j(ohlVar);
            ohlVar.b();
        }
        lp3Var.b = true;
        this.d.invoke(yr9Var);
        lp3Var.b = false;
        m4f m4fVar = (m4f) lp3Var.d;
        if (m4fVar != null) {
            m4fVar.q--;
            m4fVar.b();
        }
        ohl ohlVar4 = (ohl) lp3Var.f;
        if (ohlVar4 == null || !ohlVar4.h()) {
            return;
        }
        Object[] objArr = ohlVar4.b;
        long[] jArr = ohlVar4.a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i = 0;
            while (true) {
                long j = jArr[i];
                if ((((~j) << 7) & j & (-9187201950435737472L)) == -9187201950435737472L) {
                    if (i != length) {
                        break;
                        break;
                    }
                    i++;
                } else {
                    int i2 = 8 - ((~(i - length)) >>> 31);
                    for (int i3 = 0; i3 < i2; i3++) {
                        if ((255 & j) < 128) {
                            m4f m4fVar2 = (m4f) objArr[(i << 3) + i3];
                            m4fVar2.q--;
                            m4fVar2.b();
                        }
                        j >>= 8;
                    }
                    if (i2 != 8) {
                        break;
                    } else if (i != length) {
                        break;
                    } else {
                        i++;
                    }
                }
            }
        }
        ohlVar4.b();
    }

    public final p45 d() {
        p45 jeoVar;
        p45 p45Var = this.k;
        v71 v71Var = this.l;
        if (p45Var != null) {
            return p45Var;
        }
        if (v71Var != null) {
            ieo ieoVar = new ieo(v71Var);
            this.k = ieoVar;
            return ieoVar;
        }
        long jK0 = bb20.K0(this.u);
        long j = this.h;
        long j2 = this.i;
        if (j2 != 9205357640488583168L) {
            jK0 = j2;
        }
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j & 4294967295L));
        float fIntBitsToFloat3 = Float.intBitsToFloat((int) (jK0 >> 32)) + fIntBitsToFloat;
        float fIntBitsToFloat4 = Float.intBitsToFloat((int) (jK0 & 4294967295L)) + fIntBitsToFloat2;
        float f = this.j;
        if (f > 0.0f) {
            long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(f)) << 32) | (((long) Float.floatToRawIntBits(f)) & 4294967295L);
            float fIntBitsToFloat5 = Float.intBitsToFloat((int) (jFloatToRawIntBits >> 32));
            float fIntBitsToFloat6 = Float.intBitsToFloat((int) (jFloatToRawIntBits & 4294967295L));
            long jFloatToRawIntBits2 = (((long) Float.floatToRawIntBits(fIntBitsToFloat5)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat6)) & 4294967295L);
            jeoVar = new keo(new jwt(fIntBitsToFloat, fIntBitsToFloat2, fIntBitsToFloat3, fIntBitsToFloat4, jFloatToRawIntBits2, jFloatToRawIntBits2, jFloatToRawIntBits2, jFloatToRawIntBits2));
        } else {
            jeoVar = new jeo(new zis(fIntBitsToFloat, fIntBitsToFloat2, fIntBitsToFloat3, fIntBitsToFloat4));
        }
        this.k = jeoVar;
        return jeoVar;
    }

    public final void e(j39 j39Var, huh huhVar, long j, Function1 function1) {
        boolean zA = uug.a(this.u, j);
        o4f o4fVar = this.a;
        if (!zA) {
            this.u = j;
            long j2 = this.t;
            o4fVar.i((int) (j2 >> 32), (int) (j2 & 4294967295L), j);
            if (this.i == 9205357640488583168L) {
                this.g = true;
                a();
            }
        }
        this.b = j39Var;
        this.c = huhVar;
        this.d = function1;
        o4fVar.J(j39Var, huhVar, this, this.e);
    }

    public final void f(float f) {
        o4f o4fVar = this.a;
        if (o4fVar.b() == f) {
            return;
        }
        o4fVar.G(f);
    }

    public final void g(float f, long j, long j2) {
        if (z1o.d(this.h, j) && bhw.b(this.i, j2) && this.j == f && this.l == null) {
            return;
        }
        this.k = null;
        this.l = null;
        this.g = true;
        this.n = false;
        this.h = j;
        this.i = j2;
        this.j = f;
        a();
    }
}
