package defpackage;

import ch.qos.logback.classic.Level;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public class e86 implements gls {
    public Object a;
    public final r5x b;
    public float b0;
    public float c0;
    public eg9 e0;
    public eg9 f0;
    public znk g0;
    public w86 h0;
    public final HashMap i0;
    public final HashMap j0;
    public l7c c = null;
    public byte d = 0;
    public byte e = 0;
    public float f = -1.0f;
    public float g = -1.0f;
    public float h = 0.5f;
    public float i = 0.5f;
    public int j = 0;
    public int k = 0;
    public int l = 0;
    public int m = 0;
    public int n = 0;
    public int o = 0;
    public int p = 0;
    public int q = 0;
    public int r = 0;
    public int s = 0;
    public int t = 0;
    public int u = 0;
    public int v = 0;
    public int w = 0;
    public float x = Float.NaN;
    public float y = Float.NaN;
    public float z = Float.NaN;
    public float A = Float.NaN;
    public float B = Float.NaN;
    public float C = Float.NaN;
    public float D = Float.NaN;
    public float E = Float.NaN;
    public float F = Float.NaN;
    public float G = Float.NaN;
    public float H = Float.NaN;
    public byte I = 0;
    public Object J = null;
    public Object K = null;
    public Object L = null;
    public Object M = null;
    public Object N = null;
    public Object O = null;
    public Object P = null;
    public Object Q = null;
    public Object R = null;
    public Object S = null;
    public e86 T = null;
    public Object U = null;
    public Object V = null;
    public e86 W = null;
    public Object X = null;
    public Object Y = null;
    public Object Z = null;
    public Object a0 = null;
    public n5x d0 = null;

    public e86(r5x r5xVar) {
        String str = eg9.i;
        eg9 eg9Var = new eg9(str);
        String str2 = eg9.j;
        eg9Var.h = str2;
        this.e0 = eg9Var;
        eg9 eg9Var2 = new eg9(str);
        eg9Var2.h = str2;
        this.f0 = eg9Var2;
        this.i0 = new HashMap();
        this.j0 = new HashMap();
        this.b = r5xVar;
    }

    @Override // defpackage.gls
    public w86 a() {
        w86 w86Var = this.h0;
        if (w86Var != null) {
            return w86Var;
        }
        w86 w86Var2 = new w86(this.e0.g, this.f0.g);
        this.h0 = w86Var2;
        w86Var2.h0 = this.g0;
        return w86Var2;
    }

    @Override // defpackage.gls
    public void apply() {
        if (this.h0 == null) {
            return;
        }
        l7c l7cVar = this.c;
        if (l7cVar != null) {
            l7cVar.apply();
        }
        this.e0.a(this.h0, 0);
        this.f0.a(this.h0, 1);
        this.J = j(this.J);
        this.K = j(this.K);
        this.L = j(this.L);
        this.M = j(this.M);
        this.N = j(this.N);
        this.O = j(this.O);
        this.P = j(this.P);
        this.Q = j(this.Q);
        this.R = j(this.R);
        this.S = j(this.S);
        this.U = j(this.U);
        this.V = j(this.V);
        this.X = j(this.X);
        this.Y = j(this.Y);
        this.Z = j(this.Z);
        d(this.h0, this.J, n5x.LEFT_TO_LEFT);
        d(this.h0, this.K, n5x.LEFT_TO_RIGHT);
        d(this.h0, this.L, n5x.RIGHT_TO_LEFT);
        d(this.h0, this.M, n5x.RIGHT_TO_RIGHT);
        d(this.h0, this.N, n5x.START_TO_START);
        d(this.h0, this.O, n5x.START_TO_END);
        d(this.h0, this.P, n5x.END_TO_START);
        d(this.h0, this.Q, n5x.END_TO_END);
        d(this.h0, this.R, n5x.TOP_TO_TOP);
        d(this.h0, this.S, n5x.TOP_TO_BOTTOM);
        d(this.h0, this.T, n5x.TOP_TO_BASELINE);
        d(this.h0, this.U, n5x.BOTTOM_TO_TOP);
        d(this.h0, this.V, n5x.BOTTOM_TO_BOTTOM);
        d(this.h0, this.W, n5x.BOTTOM_TO_BASELINE);
        d(this.h0, this.X, n5x.BASELINE_TO_BASELINE);
        d(this.h0, this.Y, n5x.BASELINE_TO_TOP);
        d(this.h0, this.Z, n5x.BASELINE_TO_BOTTOM);
        d(this.h0, this.a0, n5x.CIRCULAR_CONSTRAINT);
        byte b = this.d;
        if (b != 0) {
            this.h0.l0 = b;
        }
        byte b2 = this.e;
        if (b2 != 0) {
            this.h0.m0 = b2;
        }
        float f = this.f;
        if (f != -1.0f) {
            this.h0.n0[0] = f;
        }
        float f2 = this.g;
        if (f2 != -1.0f) {
            this.h0.n0[1] = f2;
        }
        w86 w86Var = this.h0;
        w86Var.f0 = this.h;
        w86Var.g0 = this.i;
        p230 p230Var = w86Var.j;
        p230Var.f = this.x;
        p230Var.g = this.y;
        p230Var.h = this.z;
        p230Var.i = this.A;
        p230Var.j = this.B;
        p230Var.k = this.C;
        p230Var.l = this.D;
        p230Var.m = this.E;
        p230Var.n = this.G;
        p230Var.o = this.H;
        p230Var.p = this.F;
        byte b3 = this.I;
        p230Var.q = b3;
        w86Var.i0 = b3;
        HashMap map = this.i0;
        for (String str : map.keySet()) {
            Integer num = (Integer) map.get(str);
            p230 p230Var2 = this.h0.j;
            int iIntValue = num.intValue();
            HashMap map2 = p230Var2.r;
            if (map2.containsKey(str)) {
                ((kw7) map2.get(str)).c = iIntValue;
            } else {
                kw7 kw7Var = new kw7();
                kw7Var.d = Float.NaN;
                kw7Var.a = str;
                kw7Var.b = (short) 902;
                kw7Var.c = iIntValue;
                map2.put(str, kw7Var);
            }
        }
        HashMap map3 = this.j0;
        for (String str2 : map3.keySet()) {
            float fFloatValue = ((Float) map3.get(str2)).floatValue();
            HashMap map4 = this.h0.j.r;
            if (map4.containsKey(str2)) {
                ((kw7) map4.get(str2)).d = fFloatValue;
            } else {
                kw7 kw7Var2 = new kw7();
                kw7Var2.c = Level.ALL_INT;
                kw7Var2.a = str2;
                kw7Var2.b = (short) 901;
                kw7Var2.d = fFloatValue;
                map4.put(str2, kw7Var2);
            }
        }
    }

    @Override // defpackage.gls
    public final void b(w86 w86Var) {
        if (w86Var == null) {
            return;
        }
        this.h0 = w86Var;
        w86Var.h0 = this.g0;
    }

    @Override // defpackage.gls
    public final l7c c() {
        return this.c;
    }

    public final void d(w86 w86Var, Object obj, n5x n5xVar) {
        w86 w86VarA = obj instanceof gls ? ((gls) obj).a() : null;
        if (w86VarA == null) {
            return;
        }
        int[] iArr = d86.a;
        int i = iArr[n5xVar.ordinal()];
        switch (iArr[n5xVar.ordinal()]) {
            case 1:
                i76 i76Var = i76.LEFT;
                w86Var.k(i76Var).b(w86VarA.k(i76Var), this.j, this.p, false);
                break;
            case 2:
                w86Var.k(i76.LEFT).b(w86VarA.k(i76.RIGHT), this.j, this.p, false);
                break;
            case 3:
                w86Var.k(i76.RIGHT).b(w86VarA.k(i76.LEFT), this.k, this.q, false);
                break;
            case 4:
                i76 i76Var2 = i76.RIGHT;
                w86Var.k(i76Var2).b(w86VarA.k(i76Var2), this.k, this.q, false);
                break;
            case 5:
                i76 i76Var3 = i76.LEFT;
                w86Var.k(i76Var3).b(w86VarA.k(i76Var3), this.l, this.r, false);
                break;
            case 6:
                w86Var.k(i76.LEFT).b(w86VarA.k(i76.RIGHT), this.l, this.r, false);
                break;
            case 7:
                w86Var.k(i76.RIGHT).b(w86VarA.k(i76.LEFT), this.m, this.s, false);
                break;
            case 8:
                i76 i76Var4 = i76.RIGHT;
                w86Var.k(i76Var4).b(w86VarA.k(i76Var4), this.m, this.s, false);
                break;
            case 9:
                i76 i76Var5 = i76.TOP;
                w86Var.k(i76Var5).b(w86VarA.k(i76Var5), this.n, this.t, false);
                break;
            case 10:
                w86Var.k(i76.TOP).b(w86VarA.k(i76.BOTTOM), this.n, this.t, false);
                break;
            case 11:
                w86Var.x(i76.TOP, w86VarA, i76.BASELINE, this.n, this.t);
                break;
            case 12:
                w86Var.k(i76.BOTTOM).b(w86VarA.k(i76.TOP), this.o, this.u, false);
                break;
            case 13:
                i76 i76Var6 = i76.BOTTOM;
                w86Var.k(i76Var6).b(w86VarA.k(i76Var6), this.o, this.u, false);
                break;
            case 14:
                w86Var.x(i76.BOTTOM, w86VarA, i76.BASELINE, this.o, this.u);
                break;
            case 15:
                w86Var.x(i76.BASELINE, w86VarA, i76.BOTTOM, this.v, this.w);
                break;
            case 16:
                w86Var.x(i76.BASELINE, w86VarA, i76.TOP, this.v, this.w);
                break;
            case 17:
                i76 i76Var7 = i76.BASELINE;
                w86Var.x(i76Var7, w86VarA, i76Var7, this.v, this.w);
                break;
            case 18:
                float f = this.b0;
                int i2 = (int) this.c0;
                i76 i76Var8 = i76.CENTER;
                w86Var.x(i76Var8, w86VarA, i76Var8, i2, 0);
                w86Var.E = f;
                break;
        }
    }

    public final void e(Object obj) {
        this.d0 = n5x.BOTTOM_TO_BOTTOM;
        this.V = obj;
    }

    public final void f() {
        n5x n5xVar = this.d0;
        if (n5xVar == null) {
            this.J = null;
            this.K = null;
            this.j = 0;
            this.L = null;
            this.M = null;
            this.k = 0;
            this.N = null;
            this.O = null;
            this.l = 0;
            this.P = null;
            this.Q = null;
            this.m = 0;
            this.R = null;
            this.S = null;
            this.n = 0;
            this.U = null;
            this.V = null;
            this.o = 0;
            this.X = null;
            this.a0 = null;
            this.h = 0.5f;
            this.i = 0.5f;
            this.p = 0;
            this.q = 0;
            this.r = 0;
            this.s = 0;
            this.t = 0;
            this.u = 0;
            return;
        }
        switch (d86.a[n5xVar.ordinal()]) {
            case 1:
            case 2:
                this.J = null;
                this.K = null;
                this.j = 0;
                this.p = 0;
                break;
            case 3:
            case 4:
                this.L = null;
                this.M = null;
                this.k = 0;
                this.q = 0;
                break;
            case 5:
            case 6:
                this.N = null;
                this.O = null;
                this.l = 0;
                this.r = 0;
                break;
            case 7:
            case 8:
                this.P = null;
                this.Q = null;
                this.m = 0;
                this.s = 0;
                break;
            case 9:
            case 10:
            case 11:
                this.R = null;
                this.S = null;
                this.T = null;
                this.n = 0;
                this.t = 0;
                break;
            case 12:
            case 13:
            case 14:
                this.U = null;
                this.V = null;
                this.W = null;
                this.o = 0;
                this.u = 0;
                break;
            case 17:
                this.X = null;
                break;
            case 18:
                this.a0 = null;
                break;
        }
    }

    public final void g() {
        if (this.N != null) {
            this.d0 = n5x.START_TO_START;
        } else {
            this.d0 = n5x.START_TO_END;
        }
        f();
        if (this.P != null) {
            this.d0 = n5x.END_TO_START;
        } else {
            this.d0 = n5x.END_TO_END;
        }
        f();
        if (this.J != null) {
            this.d0 = n5x.LEFT_TO_LEFT;
        } else {
            this.d0 = n5x.LEFT_TO_RIGHT;
        }
        f();
        if (this.L != null) {
            this.d0 = n5x.RIGHT_TO_LEFT;
        } else {
            this.d0 = n5x.RIGHT_TO_RIGHT;
        }
        f();
    }

    @Override // defpackage.gls
    public final Object getKey() {
        return this.a;
    }

    public final void h() {
        if (this.R != null) {
            this.d0 = n5x.TOP_TO_TOP;
        } else {
            this.d0 = n5x.TOP_TO_BOTTOM;
        }
        f();
        this.d0 = n5x.BASELINE_TO_BASELINE;
        f();
        if (this.U != null) {
            this.d0 = n5x.BOTTOM_TO_TOP;
        } else {
            this.d0 = n5x.BOTTOM_TO_BOTTOM;
        }
        f();
    }

    public final void i(Object obj) {
        this.d0 = n5x.END_TO_END;
        this.Q = obj;
    }

    public final Object j(Object obj) {
        if (obj == null) {
            return null;
        }
        return !(obj instanceof e86) ? (gls) this.b.c.get(obj) : obj;
    }

    public e86 k(int i) {
        n5x n5xVar = this.d0;
        if (n5xVar == null) {
            this.j = i;
            this.k = i;
            this.l = i;
            this.m = i;
            this.n = i;
            this.o = i;
            return this;
        }
        switch (d86.a[n5xVar.ordinal()]) {
            case 1:
            case 2:
                this.j = i;
                break;
            case 3:
            case 4:
                this.k = i;
                break;
            case 5:
            case 6:
                this.l = i;
                break;
            case 7:
            case 8:
                this.m = i;
                break;
            case 9:
            case 10:
            case 11:
                this.n = i;
                break;
            case 12:
            case 13:
            case 14:
                this.o = i;
                break;
            case 15:
            case 16:
            case 17:
                this.v = i;
                break;
            case 18:
                this.c0 = i;
                break;
        }
        return this;
    }

    public e86 l(Float f) {
        return k(this.b.c(f));
    }

    public final void m(int i) {
        n5x n5xVar = this.d0;
        if (n5xVar == null) {
            this.p = i;
            this.q = i;
            this.r = i;
            this.s = i;
            this.t = i;
            this.u = i;
            return;
        }
        switch (d86.a[n5xVar.ordinal()]) {
            case 1:
            case 2:
                this.p = i;
                break;
            case 3:
            case 4:
                this.q = i;
                break;
            case 5:
            case 6:
                this.r = i;
                break;
            case 7:
            case 8:
                this.s = i;
                break;
            case 9:
            case 10:
            case 11:
                this.t = i;
                break;
            case 12:
            case 13:
            case 14:
                this.u = i;
                break;
            case 15:
            case 16:
            case 17:
                this.w = i;
                break;
        }
    }

    public final void n(Float f) {
        m(this.b.c(f));
    }

    public final void o(Object obj) {
        this.d0 = n5x.START_TO_START;
        this.N = obj;
    }

    public final void p(Object obj) {
        this.d0 = n5x.TOP_TO_TOP;
        this.R = obj;
    }
}
