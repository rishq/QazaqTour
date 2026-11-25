package defpackage;

import android.graphics.Bitmap;
import androidx.compose.runtime.b;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class nd20 extends sb20 {
    public final x7f b;
    public boolean c;
    public final tr9 d;
    public Function0 e;
    public final uhl f;
    public ee3 g;
    public final uhl h;
    public long i;
    public float j;
    public float k;
    public final ld20 l;

    public nd20(x7f x7fVar) {
        this.b = x7fVar;
        x7fVar.i = new ld20(this, (byte) 0);
        this.c = true;
        this.d = new tr9();
        this.e = vuh.o;
        vlf vlfVar = vlf.t;
        this.f = b.d(null, vlfVar);
        this.h = b.d(new bhw(0L), vlfVar);
        this.i = 9205357640488583168L;
        this.j = 1.0f;
        this.k = 1.0f;
        this.l = new ld20(this, (byte) 1);
    }

    @Override // defpackage.sb20
    public final void a(yr9 yr9Var) {
        e(yr9Var, 1.0f, null);
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0045  */
    /* JADX WARN: Code duplicated, block: B:34:0x0066 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:35:0x0068  */
    /* JADX WARN: Code duplicated, block: B:38:0x0077  */
    /* JADX WARN: Code duplicated, block: B:40:0x0081  */
    /* JADX WARN: Code duplicated, block: B:51:0x0118  */
    public final void e(yr9 yr9Var, float f, wz4 wz4Var) {
        int i;
        ee3 ee3Var;
        l61 l61VarF;
        char c;
        long j;
        long jC;
        wz4 wz4Var2;
        int i2;
        int i3;
        x7f x7fVar = this.b;
        boolean z = x7fVar.d;
        uhl uhlVar = this.f;
        if (!z || x7fVar.e == 16) {
            i = 0;
        } else {
            wz4 wz4Var3 = (wz4) ((nqw) uhlVar).getValue();
            y9a y9aVar = qd20.a;
            if (!(wz4Var3 instanceof ee3) ? wz4Var3 == null : (i3 = ((ee3) wz4Var3).c) == 5 || i3 == 3) {
                i = 0;
            } else if (!(wz4Var instanceof ee3) ? wz4Var == null : (i2 = ((ee3) wz4Var).c) == 5 || i2 == 3) {
                i = 0;
            } else {
                i = 1;
            }
        }
        boolean z2 = this.c;
        tr9 tr9Var = this.d;
        if (z2 || !bhw.b(this.i, yr9Var.e())) {
            if (i == 1) {
                jC = x7fVar.e;
                y9a y9aVar2 = qd20.a;
                if (vz4.d(jC) != 1.0f) {
                    jC = vz4.c(jC, 1.0f);
                }
                ee3Var = new ee3(jC, 5);
            } else {
                ee3Var = null;
            }
            this.g = ee3Var;
            float fIntBitsToFloat = Float.intBitsToFloat((int) (yr9Var.e() >> 32));
            uhl uhlVar2 = this.h;
            this.j = fIntBitsToFloat / Float.intBitsToFloat((int) (((bhw) ((nqw) uhlVar2).getValue()).a >> 32));
            this.k = Float.intBitsToFloat((int) (yr9Var.e() & 4294967295L)) / Float.intBitsToFloat((int) (((bhw) ((nqw) uhlVar2).getValue()).a & 4294967295L));
            long jCeil = (((long) ((int) Math.ceil(Float.intBitsToFloat((int) (yr9Var.e() >> 32))))) << 32) | (((long) ((int) Math.ceil(Float.intBitsToFloat((int) (yr9Var.e() & 4294967295L))))) & 4294967295L);
            huh layoutDirection = yr9Var.getLayoutDirection();
            l61VarF = tr9Var.a;
            d31 d31VarA = tr9Var.b;
            if (l61VarF != null || d31VarA == null) {
                c = ' ';
                j = 4294967295L;
            } else {
                int i4 = (int) (jCeil >> 32);
                Bitmap bitmap = l61VarF.a;
                c = ' ';
                j = 4294967295L;
                if (i4 > bitmap.getWidth() || ((int) (jCeil & 4294967295L)) > bitmap.getHeight() || tr9Var.d != i) {
                }
                tr9Var.c = jCeil;
                m74 m74Var = tr9Var.e;
                l74 l74Var = m74Var.b;
                long jK0 = bb20.K0(jCeil);
                j39 j39Var = l74Var.a;
                huh huhVar = l74Var.b;
                k74 k74Var = l74Var.c;
                d31 d31Var = d31VarA;
                long j2 = l74Var.d;
                l74Var.a = yr9Var;
                l74Var.b = layoutDirection;
                l74Var.c = d31Var;
                l74Var.d = jK0;
                d31Var.q();
                yr9.o0(m74Var, vz4.b, 0L, 0L, 0.0f, null, null, 62);
                this.l.invoke(m74Var);
                d31Var.i();
                l74Var.a = j39Var;
                l74Var.b = huhVar;
                l74Var.c = k74Var;
                l74Var.d = j2;
                l61VarF.a.prepareToDraw();
                this.c = false;
                this.i = yr9Var.e();
            }
            l61VarF = eo1.f((int) (jCeil >> c), (int) (jCeil & j), i, 24);
            d31VarA = e31.a(l61VarF);
            tr9Var.a = l61VarF;
            tr9Var.b = d31VarA;
            tr9Var.d = i;
            tr9Var.c = jCeil;
            m74 m74Var2 = tr9Var.e;
            l74 l74Var2 = m74Var2.b;
            long jK1 = bb20.K0(jCeil);
            j39 j39Var2 = l74Var2.a;
            huh huhVar2 = l74Var2.b;
            k74 k74Var2 = l74Var2.c;
            d31 d31Var2 = d31VarA;
            long j3 = l74Var2.d;
            l74Var2.a = yr9Var;
            l74Var2.b = layoutDirection;
            l74Var2.c = d31Var2;
            l74Var2.d = jK1;
            d31Var2.q();
            yr9.o0(m74Var2, vz4.b, 0L, 0L, 0.0f, null, null, 62);
            this.l.invoke(m74Var2);
            d31Var2.i();
            l74Var2.a = j39Var2;
            l74Var2.b = huhVar2;
            l74Var2.c = k74Var2;
            l74Var2.d = j3;
            l61VarF.a.prepareToDraw();
            this.c = false;
            this.i = yr9Var.e();
        } else {
            l61 l61Var = tr9Var.a;
            if (i != (l61Var != null ? l61Var.a() : 0)) {
                if (i == 1) {
                    jC = x7fVar.e;
                    y9a y9aVar3 = qd20.a;
                    if (vz4.d(jC) != 1.0f) {
                        jC = vz4.c(jC, 1.0f);
                    }
                    ee3Var = new ee3(jC, 5);
                } else {
                    ee3Var = null;
                }
                this.g = ee3Var;
                float fIntBitsToFloat2 = Float.intBitsToFloat((int) (yr9Var.e() >> 32));
                uhl uhlVar3 = this.h;
                this.j = fIntBitsToFloat2 / Float.intBitsToFloat((int) (((bhw) ((nqw) uhlVar3).getValue()).a >> 32));
                this.k = Float.intBitsToFloat((int) (yr9Var.e() & 4294967295L)) / Float.intBitsToFloat((int) (((bhw) ((nqw) uhlVar3).getValue()).a & 4294967295L));
                long jCeil2 = (((long) ((int) Math.ceil(Float.intBitsToFloat((int) (yr9Var.e() >> 32))))) << 32) | (((long) ((int) Math.ceil(Float.intBitsToFloat((int) (yr9Var.e() & 4294967295L))))) & 4294967295L);
                huh layoutDirection2 = yr9Var.getLayoutDirection();
                l61VarF = tr9Var.a;
                d31 d31VarA2 = tr9Var.b;
                if (l61VarF != null) {
                    c = ' ';
                    j = 4294967295L;
                    l61VarF = eo1.f((int) (jCeil2 >> c), (int) (jCeil2 & j), i, 24);
                    d31VarA2 = e31.a(l61VarF);
                    tr9Var.a = l61VarF;
                    tr9Var.b = d31VarA2;
                    tr9Var.d = i;
                } else {
                    c = ' ';
                    j = 4294967295L;
                    l61VarF = eo1.f((int) (jCeil2 >> c), (int) (jCeil2 & j), i, 24);
                    d31VarA2 = e31.a(l61VarF);
                    tr9Var.a = l61VarF;
                    tr9Var.b = d31VarA2;
                    tr9Var.d = i;
                }
                tr9Var.c = jCeil2;
                m74 m74Var3 = tr9Var.e;
                l74 l74Var3 = m74Var3.b;
                long jK2 = bb20.K0(jCeil2);
                j39 j39Var3 = l74Var3.a;
                huh huhVar3 = l74Var3.b;
                k74 k74Var3 = l74Var3.c;
                d31 d31Var3 = d31VarA2;
                long j4 = l74Var3.d;
                l74Var3.a = yr9Var;
                l74Var3.b = layoutDirection2;
                l74Var3.c = d31Var3;
                l74Var3.d = jK2;
                d31Var3.q();
                yr9.o0(m74Var3, vz4.b, 0L, 0L, 0.0f, null, null, 62);
                this.l.invoke(m74Var3);
                d31Var3.i();
                l74Var3.a = j39Var3;
                l74Var3.b = huhVar3;
                l74Var3.c = k74Var3;
                l74Var3.d = j4;
                l61VarF.a.prepareToDraw();
                this.c = false;
                this.i = yr9Var.e();
            }
        }
        if (wz4Var != null) {
            wz4Var2 = wz4Var;
        } else {
            wz4Var2 = ((wz4) ((nqw) uhlVar).getValue()) != null ? (wz4) ((nqw) uhlVar).getValue() : this.g;
        }
        l61 l61Var2 = tr9Var.a;
        if (l61Var2 == null) {
            gmg.b("drawCachedImage must be invoked first before attempting to draw the result into another destination");
        }
        yr9.k0(yr9Var, l61Var2, tr9Var.c, 0L, f, wz4Var2, 0, 858);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Params: \tname: \n\tviewportWidth: ");
        uhl uhlVar = this.h;
        sb.append(Float.intBitsToFloat((int) (((bhw) ((nqw) uhlVar).getValue()).a >> 32)));
        sb.append("\n\tviewportHeight: ");
        sb.append(Float.intBitsToFloat((int) (((bhw) ((nqw) uhlVar).getValue()).a & 4294967295L)));
        sb.append("\n");
        return sb.toString();
    }
}
