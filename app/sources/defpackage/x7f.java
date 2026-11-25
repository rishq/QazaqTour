package defpackage;

import ch.qos.logback.classic.net.SyslogAppender;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class x7f extends sb20 {
    public float[] b;
    public v71 h;
    public Function1 i;
    public float l;
    public float m;
    public float n;
    public float q;
    public float r;
    public final ArrayList c = new ArrayList();
    public boolean d = true;
    public long e = vz4.j;
    public List f = qd20.a;
    public boolean g = true;
    public final y31 j = new y31(this, 14);
    public String k = "";
    public float o = 1.0f;
    public float p = 1.0f;
    public boolean s = true;

    @Override // defpackage.sb20
    public final void a(yr9 yr9Var) {
        if (this.s) {
            float[] fArrA = this.b;
            if (fArrA == null) {
                fArrA = hmk.a();
                this.b = fArrA;
            } else {
                hmk.d(fArrA);
            }
            hmk.f(this.q + this.m, this.r + this.n, fArrA);
            float f = this.l;
            if (fArrA.length >= 16) {
                double d = ((double) f) * 0.017453292519943295d;
                float fSin = (float) Math.sin(d);
                float fCos = (float) Math.cos(d);
                float f2 = fArrA[0];
                float f3 = fArrA[4];
                float f4 = (fSin * f3) + (fCos * f2);
                float f5 = -fSin;
                float f6 = (f3 * fCos) + (f2 * f5);
                float f7 = fArrA[1];
                float f8 = fArrA[5];
                float f9 = (fSin * f8) + (fCos * f7);
                float f10 = (f8 * fCos) + (f7 * f5);
                float f11 = fArrA[2];
                float f12 = fArrA[6];
                float f13 = (fSin * f12) + (fCos * f11);
                float f14 = (f12 * fCos) + (f11 * f5);
                float f15 = fArrA[3];
                float f16 = fArrA[7];
                float f17 = (fSin * f16) + (fCos * f15);
                fArrA[0] = f4;
                fArrA[1] = f9;
                fArrA[2] = f13;
                fArrA[3] = f17;
                fArrA[4] = f6;
                fArrA[5] = f10;
                fArrA[6] = f14;
                fArrA[7] = (fCos * f16) + (f5 * f15);
            }
            float f18 = this.o;
            float f19 = this.p;
            if (fArrA.length >= 16) {
                fArrA[0] = fArrA[0] * f18;
                fArrA[1] = fArrA[1] * f18;
                fArrA[2] = fArrA[2] * f18;
                fArrA[3] = fArrA[3] * f18;
                fArrA[4] = fArrA[4] * f19;
                fArrA[5] = fArrA[5] * f19;
                fArrA[6] = fArrA[6] * f19;
                fArrA[7] = fArrA[7] * f19;
                fArrA[8] = fArrA[8] * 1.0f;
                fArrA[9] = fArrA[9] * 1.0f;
                fArrA[10] = fArrA[10] * 1.0f;
                fArrA[11] = fArrA[11] * 1.0f;
            }
            hmk.f(-this.m, -this.n, fArrA);
            this.s = false;
        }
        if (this.g) {
            if (!this.f.isEmpty()) {
                v71 v71VarA = this.h;
                if (v71VarA == null) {
                    v71VarA = z71.a();
                    this.h = v71VarA;
                }
                e78.U(this.f, v71VarA);
            }
            this.g = false;
        }
        rt60 rt60VarB0 = yr9Var.B0();
        long jO = rt60VarB0.o();
        rt60VarB0.k().q();
        try {
            s0f s0fVar = (s0f) rt60VarB0.b;
            float[] fArr = this.b;
            if (fArr != null) {
                ((rt60) s0fVar.c).k().t(fArr);
            }
            v71 v71Var = this.h;
            if (!this.f.isEmpty() && v71Var != null) {
                s0fVar.i(v71Var, 1);
            }
            ArrayList arrayList = this.c;
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                ((sb20) arrayList.get(i)).a(yr9Var);
            }
        } finally {
            u.D(rt60VarB0, jO);
        }
    }

    @Override // defpackage.sb20
    public final Function1 b() {
        return this.i;
    }

    @Override // defpackage.sb20
    public final void d(y31 y31Var) {
        this.i = y31Var;
    }

    public final void e(int i, sb20 sb20Var) {
        ArrayList arrayList = this.c;
        if (i < arrayList.size()) {
            arrayList.set(i, sb20Var);
        } else {
            arrayList.add(sb20Var);
        }
        g(sb20Var);
        sb20Var.d(this.j);
        c();
    }

    public final void f(long j) {
        if (this.d && j != 16) {
            long j2 = this.e;
            if (j2 == 16) {
                this.e = j;
                return;
            }
            y9a y9aVar = qd20.a;
            if (vz4.h(j2) == vz4.h(j) && vz4.g(j2) == vz4.g(j) && vz4.e(j2) == vz4.e(j)) {
                return;
            }
            this.d = false;
            this.e = vz4.j;
        }
    }

    public final void g(sb20 sb20Var) {
        if (!(sb20Var instanceof sqp)) {
            if (sb20Var instanceof x7f) {
                x7f x7fVar = (x7f) sb20Var;
                if (x7fVar.d && this.d) {
                    f(x7fVar.e);
                    return;
                } else {
                    this.d = false;
                    this.e = vz4.j;
                    return;
                }
            }
            return;
        }
        sqp sqpVar = (sqp) sb20Var;
        yl3 yl3Var = sqpVar.b;
        if (this.d && yl3Var != null) {
            if (yl3Var instanceof wrw) {
                f(((wrw) yl3Var).a);
            } else {
                this.d = false;
                this.e = vz4.j;
            }
        }
        yl3 yl3Var2 = sqpVar.g;
        if (this.d && yl3Var2 != null) {
            if (yl3Var2 instanceof wrw) {
                f(((wrw) yl3Var2).a);
            } else {
                this.d = false;
                this.e = vz4.j;
            }
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("VGroup: ");
        sb.append(this.k);
        ArrayList arrayList = this.c;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            sb20 sb20Var = (sb20) arrayList.get(i);
            sb.append(SyslogAppender.DEFAULT_STACKTRACE_PATTERN);
            sb.append(sb20Var.toString());
            sb.append("\n");
        }
        return sb.toString();
    }
}
