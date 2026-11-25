package defpackage;

import io.ktor.sse.ServerSentEventKt;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public class w86 {
    public float A;
    public int B;
    public float C;
    public int[] D;
    public float E;
    public boolean F;
    public boolean G;
    public int H;
    public int I;
    public final j76 J;
    public final j76 K;
    public final j76 L;
    public final j76 M;
    public final j76 N;
    public final j76 O;
    public final j76 P;
    public final j76 Q;
    public final j76[] R;
    public final ArrayList S;
    public final boolean[] T;
    public v86[] U;
    public w86 V;
    public int W;
    public int X;
    public float Y;
    public int Z;
    public boolean a;
    public int a0;
    public cd4 b;
    public int b0;
    public cd4 c;
    public int c0;
    public y0g d;
    public int d0;
    public fg20 e;
    public int e0;
    public final boolean[] f;
    public float f0;
    public boolean g;
    public float g0;
    public int h;
    public Object h0;
    public int i;
    public int i0;
    public final p230 j;
    public boolean j0;
    public String k;
    public String k0;
    public boolean l;
    public int l0;
    public boolean m;
    public int m0;
    public boolean n;
    public final float[] n0;
    public boolean o;
    public final w86[] o0;
    public int p;
    public final w86[] p0;
    public int q;
    public w86 q0;
    public int r;
    public w86 r0;
    public int s;
    public int s0;
    public int t;
    public int t0;
    public final int[] u;
    public int v;
    public int w;
    public float x;
    public int y;
    public int z;

    public w86() {
        this.a = false;
        this.d = null;
        this.e = null;
        this.f = new boolean[]{true, true};
        this.g = true;
        this.h = -1;
        this.i = -1;
        this.j = new p230(this);
        this.l = false;
        this.m = false;
        this.n = false;
        this.o = false;
        this.p = -1;
        this.q = -1;
        this.r = 0;
        this.s = 0;
        this.t = 0;
        this.u = new int[2];
        this.v = 0;
        this.w = 0;
        this.x = 1.0f;
        this.y = 0;
        this.z = 0;
        this.A = 1.0f;
        this.B = -1;
        this.C = 1.0f;
        this.D = new int[]{Integer.MAX_VALUE, Integer.MAX_VALUE};
        this.E = Float.NaN;
        this.F = false;
        this.G = false;
        this.H = 0;
        this.I = 0;
        j76 j76Var = new j76(this, i76.LEFT);
        this.J = j76Var;
        j76 j76Var2 = new j76(this, i76.TOP);
        this.K = j76Var2;
        j76 j76Var3 = new j76(this, i76.RIGHT);
        this.L = j76Var3;
        j76 j76Var4 = new j76(this, i76.BOTTOM);
        this.M = j76Var4;
        j76 j76Var5 = new j76(this, i76.BASELINE);
        this.N = j76Var5;
        this.O = new j76(this, i76.CENTER_X);
        this.P = new j76(this, i76.CENTER_Y);
        j76 j76Var6 = new j76(this, i76.CENTER);
        this.Q = j76Var6;
        this.R = new j76[]{j76Var, j76Var3, j76Var2, j76Var4, j76Var5, j76Var6};
        this.S = new ArrayList();
        this.T = new boolean[2];
        v86 v86Var = v86.FIXED;
        this.U = new v86[]{v86Var, v86Var};
        this.V = null;
        this.W = 0;
        this.X = 0;
        this.Y = 0.0f;
        this.Z = -1;
        this.a0 = 0;
        this.b0 = 0;
        this.c0 = 0;
        this.f0 = 0.5f;
        this.g0 = 0.5f;
        this.i0 = 0;
        this.j0 = false;
        this.k0 = null;
        this.l0 = 0;
        this.m0 = 0;
        this.n0 = new float[]{-1.0f, -1.0f};
        this.o0 = new w86[]{null, null};
        this.p0 = new w86[]{null, null};
        this.q0 = null;
        this.r0 = null;
        this.s0 = -1;
        this.t0 = -1;
        a();
    }

    public static void I(int i, int i2, String str, StringBuilder sb) {
        if (i == i2) {
            return;
        }
        fbu.s(i, str, " :   ", ",\n", sb);
    }

    public static void J(StringBuilder sb, String str, float f, float f2) {
        if (f == f2) {
            return;
        }
        sb.append(str);
        sb.append(" :   ");
        sb.append(f);
        sb.append(",\n");
    }

    public static void q(StringBuilder sb, String str, int i, int i2, int i3, int i4, int i5, float f, v86 v86Var) {
        sb.append(str);
        sb.append(" :  {\n");
        String string = v86Var.toString();
        if (!v86.FIXED.toString().equals(string)) {
            rr4.B(sb, "      behavior", " :   ", string, ",\n");
        }
        I(i, 0, "      size", sb);
        I(i2, 0, "      min", sb);
        I(i3, Integer.MAX_VALUE, "      max", sb);
        I(i4, 0, "      matchMin", sb);
        I(i5, 0, "      matchDef", sb);
        J(sb, "      matchPercent", f, 1.0f);
        sb.append("    },\n");
    }

    public static void r(StringBuilder sb, String str, j76 j76Var) {
        if (j76Var.f == null) {
            return;
        }
        cy3.s(sb, "    ", str, " : [ '");
        sb.append(j76Var.f);
        sb.append("'");
        if (j76Var.h != Integer.MIN_VALUE || j76Var.g != 0) {
            sb.append(",");
            sb.append(j76Var.g);
            if (j76Var.h != Integer.MIN_VALUE) {
                sb.append(",");
                sb.append(j76Var.h);
                sb.append(",");
            }
        }
        sb.append(" ] ,\n");
    }

    public final boolean A() {
        j76 j76Var = this.K;
        j76 j76Var2 = j76Var.f;
        if (j76Var2 != null && j76Var2.f == j76Var) {
            return true;
        }
        j76 j76Var3 = this.M;
        j76 j76Var4 = j76Var3.f;
        return j76Var4 != null && j76Var4.f == j76Var3;
    }

    public final boolean B() {
        return this.g && this.i0 != 8;
    }

    public boolean C() {
        if (this.l) {
            return true;
        }
        return this.J.c && this.L.c;
    }

    public boolean D() {
        if (this.m) {
            return true;
        }
        return this.K.c && this.M.c;
    }

    public void E() {
        this.J.j();
        this.K.j();
        this.L.j();
        this.M.j();
        this.N.j();
        this.O.j();
        this.P.j();
        this.Q.j();
        this.V = null;
        this.E = Float.NaN;
        this.W = 0;
        this.X = 0;
        this.Y = 0.0f;
        this.Z = -1;
        this.a0 = 0;
        this.b0 = 0;
        this.c0 = 0;
        this.d0 = 0;
        this.e0 = 0;
        this.f0 = 0.5f;
        this.g0 = 0.5f;
        v86[] v86VarArr = this.U;
        v86 v86Var = v86.FIXED;
        v86VarArr[0] = v86Var;
        v86VarArr[1] = v86Var;
        this.h0 = null;
        this.i0 = 0;
        this.l0 = 0;
        this.m0 = 0;
        float[] fArr = this.n0;
        fArr[0] = -1.0f;
        fArr[1] = -1.0f;
        this.p = -1;
        this.q = -1;
        int[] iArr = this.D;
        iArr[0] = Integer.MAX_VALUE;
        iArr[1] = Integer.MAX_VALUE;
        this.s = 0;
        this.t = 0;
        this.x = 1.0f;
        this.A = 1.0f;
        this.w = Integer.MAX_VALUE;
        this.z = Integer.MAX_VALUE;
        this.v = 0;
        this.y = 0;
        this.B = -1;
        this.C = 1.0f;
        boolean[] zArr = this.f;
        zArr[0] = true;
        zArr[1] = true;
        this.G = false;
        boolean[] zArr2 = this.T;
        zArr2[0] = false;
        zArr2[1] = false;
        this.g = true;
        int[] iArr2 = this.u;
        iArr2[0] = 0;
        iArr2[1] = 0;
        this.h = -1;
        this.i = -1;
    }

    public final void F() {
        w86 w86Var = this.V;
        if (w86Var != null && (w86Var instanceof x86)) {
            ((x86) w86Var).getClass();
        }
        ArrayList arrayList = this.S;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((j76) arrayList.get(i)).j();
        }
    }

    public final void G() {
        this.l = false;
        this.m = false;
        this.n = false;
        this.o = false;
        ArrayList arrayList = this.S;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            j76 j76Var = (j76) arrayList.get(i);
            j76Var.c = false;
            j76Var.b = 0;
        }
    }

    public void H(rt60 rt60Var) {
        this.J.k();
        this.K.k();
        this.L.k();
        this.M.k();
        this.N.k();
        this.Q.k();
        this.O.k();
        this.P.k();
    }

    public final void K(int i) {
        this.c0 = i;
        this.F = i > 0;
    }

    /* JADX WARN: Code duplicated, block: B:39:0x0086 A[PHI: r0
  0x0086: PHI (r0v2 int) = (r0v1 int), (r0v0 int), (r0v0 int), (r0v0 int), (r0v0 int), (r0v0 int) binds: [B:46:0x0086, B:36:0x007f, B:24:0x0051, B:26:0x0057, B:28:0x0063, B:30:0x0067] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:39:0x0086 -> B:40:0x0087). Please report as a decompilation issue!!! */
    public final void L(String str) {
        float fAbs;
        int i = 0;
        if (str == null || str.length() == 0) {
            this.Y = 0.0f;
            return;
        }
        int length = str.length();
        int iIndexOf = str.indexOf(44);
        int i2 = 0;
        int i3 = -1;
        if (iIndexOf > 0 && iIndexOf < length - 1) {
            String strSubstring = str.substring(0, iIndexOf);
            if (!strSubstring.equalsIgnoreCase("W")) {
                i2 = strSubstring.equalsIgnoreCase("H") ? 1 : -1;
            }
            i3 = i2;
            i2 = iIndexOf + 1;
        }
        int iIndexOf2 = str.indexOf(58);
        try {
            if (iIndexOf2 < 0 || iIndexOf2 >= length - 1) {
                String strSubstring2 = str.substring(i2);
                if (strSubstring2.length() > 0) {
                    fAbs = Float.parseFloat(strSubstring2);
                } else {
                    fAbs = i;
                }
            } else {
                String strSubstring3 = str.substring(i2, iIndexOf2);
                String strSubstring4 = str.substring(iIndexOf2 + 1);
                if (strSubstring3.length() <= 0 || strSubstring4.length() <= 0) {
                    fAbs = i;
                } else {
                    float f = Float.parseFloat(strSubstring3);
                    float f2 = Float.parseFloat(strSubstring4);
                    if (f <= 0.0f || f2 <= 0.0f) {
                        fAbs = i;
                    } else {
                        fAbs = i3 == 1 ? Math.abs(f2 / f) : Math.abs(f / f2);
                    }
                }
            }
        } catch (NumberFormatException unused) {
        }
        i = (fAbs > i ? 1 : (fAbs == i ? 0 : -1));
        if (i > 0) {
            this.Y = fAbs;
            this.Z = i3;
        }
    }

    public final void M(int i, int i2) {
        if (this.l) {
            return;
        }
        this.J.l(i);
        this.L.l(i2);
        this.a0 = i;
        this.W = i2 - i;
        this.l = true;
    }

    public final void N(int i, int i2) {
        if (this.m) {
            return;
        }
        this.K.l(i);
        this.M.l(i2);
        this.b0 = i;
        this.X = i2 - i;
        if (this.F) {
            this.N.l(i + this.c0);
        }
        this.m = true;
    }

    public final void O(int i) {
        this.X = i;
        int i2 = this.e0;
        if (i < i2) {
            this.X = i2;
        }
    }

    public final void P(v86 v86Var) {
        this.U[0] = v86Var;
    }

    public final void Q(int i, int i2, int i3, float f) {
        this.s = i;
        this.v = i2;
        if (i3 == Integer.MAX_VALUE) {
            i3 = 0;
        }
        this.w = i3;
        this.x = f;
        if (f <= 0.0f || f >= 1.0f || i != 0) {
            return;
        }
        this.s = 2;
    }

    public final void R(v86 v86Var) {
        this.U[1] = v86Var;
    }

    public final void S(int i, int i2, int i3, float f) {
        this.t = i;
        this.y = i2;
        if (i3 == Integer.MAX_VALUE) {
            i3 = 0;
        }
        this.z = i3;
        this.A = f;
        if (f <= 0.0f || f >= 1.0f || i != 0) {
            return;
        }
        this.t = 2;
    }

    public final void T(int i) {
        this.W = i;
        int i2 = this.d0;
        if (i < i2) {
            this.W = i2;
        }
    }

    public void U(boolean z, boolean z2) {
        int i;
        int i2;
        y0g y0gVar = this.d;
        boolean z3 = z & y0gVar.g;
        fg20 fg20Var = this.e;
        boolean z4 = z2 & fg20Var.g;
        int i3 = y0gVar.h.g;
        int i4 = fg20Var.h.g;
        int i5 = y0gVar.i.g;
        int i6 = fg20Var.i.g;
        int i7 = i6 - i4;
        if (i5 - i3 < 0 || i7 < 0 || i3 == Integer.MIN_VALUE || i3 == Integer.MAX_VALUE || i4 == Integer.MIN_VALUE || i4 == Integer.MAX_VALUE || i5 == Integer.MIN_VALUE || i5 == Integer.MAX_VALUE || i6 == Integer.MIN_VALUE || i6 == Integer.MAX_VALUE) {
            i5 = 0;
            i6 = 0;
            i3 = 0;
            i4 = 0;
        }
        int i8 = i5 - i3;
        int i9 = i6 - i4;
        if (z3) {
            this.a0 = i3;
        }
        if (z4) {
            this.b0 = i4;
        }
        if (this.i0 == 8) {
            this.W = 0;
            this.X = 0;
            return;
        }
        if (z3) {
            if (this.U[0] == v86.FIXED && i8 < (i2 = this.W)) {
                i8 = i2;
            }
            this.W = i8;
            int i10 = this.d0;
            if (i8 < i10) {
                this.W = i10;
            }
        }
        if (z4) {
            if (this.U[1] == v86.FIXED && i9 < (i = this.X)) {
                i9 = i;
            }
            this.X = i9;
            int i11 = this.e0;
            if (i9 < i11) {
                this.X = i11;
            }
        }
    }

    public void V(xci xciVar, boolean z) {
        int i;
        int i2;
        fg20 fg20Var;
        y0g y0gVar;
        xciVar.getClass();
        int iN = xci.n(this.J);
        int iN2 = xci.n(this.K);
        int iN3 = xci.n(this.L);
        int iN4 = xci.n(this.M);
        if (z && (y0gVar = this.d) != null) {
            u39 u39Var = y0gVar.h;
            if (u39Var.j) {
                u39 u39Var2 = y0gVar.i;
                if (u39Var2.j) {
                    iN = u39Var.g;
                    iN3 = u39Var2.g;
                }
            }
        }
        if (z && (fg20Var = this.e) != null) {
            u39 u39Var3 = fg20Var.h;
            if (u39Var3.j) {
                u39 u39Var4 = fg20Var.i;
                if (u39Var4.j) {
                    iN2 = u39Var3.g;
                    iN4 = u39Var4.g;
                }
            }
        }
        int i3 = iN4 - iN2;
        if (iN3 - iN < 0 || i3 < 0 || iN == Integer.MIN_VALUE || iN == Integer.MAX_VALUE || iN2 == Integer.MIN_VALUE || iN2 == Integer.MAX_VALUE || iN3 == Integer.MIN_VALUE || iN3 == Integer.MAX_VALUE || iN4 == Integer.MIN_VALUE || iN4 == Integer.MAX_VALUE) {
            iN = 0;
            iN2 = 0;
            iN3 = 0;
            iN4 = 0;
        }
        int i4 = iN3 - iN;
        int i5 = iN4 - iN2;
        this.a0 = iN;
        this.b0 = iN2;
        if (this.i0 == 8) {
            this.W = 0;
            this.X = 0;
            return;
        }
        v86[] v86VarArr = this.U;
        v86 v86Var = v86VarArr[0];
        v86 v86Var2 = v86.FIXED;
        if (v86Var == v86Var2 && i4 < (i2 = this.W)) {
            i4 = i2;
        }
        if (v86VarArr[1] == v86Var2 && i5 < (i = this.X)) {
            i5 = i;
        }
        this.W = i4;
        this.X = i5;
        int i6 = this.e0;
        if (i5 < i6) {
            this.X = i6;
        }
        int i7 = this.d0;
        if (i4 < i7) {
            this.W = i7;
        } else {
            i7 = i4;
        }
        int i8 = this.w;
        if (i8 > 0 && v86Var == v86.MATCH_CONSTRAINT) {
            this.W = Math.min(i7, i8);
        }
        int i9 = this.z;
        if (i9 > 0 && this.U[1] == v86.MATCH_CONSTRAINT) {
            this.X = Math.min(this.X, i9);
        }
        int i10 = this.W;
        if (i4 != i10) {
            this.h = i10;
        }
        int i11 = this.X;
        if (i5 != i11) {
            this.i = i11;
        }
    }

    public final void a() {
        j76 j76Var = this.J;
        ArrayList arrayList = this.S;
        arrayList.add(j76Var);
        arrayList.add(this.K);
        arrayList.add(this.L);
        arrayList.add(this.M);
        arrayList.add(this.O);
        arrayList.add(this.P);
        arrayList.add(this.Q);
        arrayList.add(this.N);
    }

    public final void b(x86 x86Var, xci xciVar, HashSet hashSet, int i, boolean z) {
        if (z) {
            if (!hashSet.contains(this)) {
                return;
            }
            oo3.B(x86Var, xciVar, this);
            hashSet.remove(this);
            c(xciVar, x86Var.d0(64));
        }
        if (i == 0) {
            HashSet hashSet2 = this.J.a;
            if (hashSet2 != null) {
                Iterator it = hashSet2.iterator();
                while (it.hasNext()) {
                    ((j76) it.next()).d.b(x86Var, xciVar, hashSet, i, true);
                }
            }
            HashSet hashSet3 = this.L.a;
            if (hashSet3 != null) {
                Iterator it2 = hashSet3.iterator();
                while (it2.hasNext()) {
                    ((j76) it2.next()).d.b(x86Var, xciVar, hashSet, i, true);
                }
                return;
            }
            return;
        }
        HashSet hashSet4 = this.K.a;
        if (hashSet4 != null) {
            Iterator it3 = hashSet4.iterator();
            while (it3.hasNext()) {
                ((j76) it3.next()).d.b(x86Var, xciVar, hashSet, i, true);
            }
        }
        HashSet hashSet5 = this.M.a;
        if (hashSet5 != null) {
            Iterator it4 = hashSet5.iterator();
            while (it4.hasNext()) {
                ((j76) it4.next()).d.b(x86Var, xciVar, hashSet, i, true);
            }
        }
        HashSet hashSet6 = this.N.a;
        if (hashSet6 != null) {
            Iterator it5 = hashSet6.iterator();
            while (it5.hasNext()) {
                ((j76) it5.next()).d.b(x86Var, xciVar, hashSet, i, true);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:124:0x020b  */
    /* JADX WARN: Code duplicated, block: B:128:0x0213  */
    /* JADX WARN: Code duplicated, block: B:131:0x021c  */
    /* JADX WARN: Code duplicated, block: B:133:0x0222  */
    /* JADX WARN: Code duplicated, block: B:134:0x022d  */
    /* JADX WARN: Code duplicated, block: B:137:0x0239  */
    /* JADX WARN: Code duplicated, block: B:138:0x0242  */
    /* JADX WARN: Code duplicated, block: B:148:0x0268  */
    /* JADX WARN: Code duplicated, block: B:160:0x0292  */
    /* JADX WARN: Code duplicated, block: B:164:0x02a1  */
    /* JADX WARN: Code duplicated, block: B:167:0x02aa  */
    /* JADX WARN: Code duplicated, block: B:168:0x02ad  */
    /* JADX WARN: Code duplicated, block: B:171:0x02bd  */
    /* JADX WARN: Code duplicated, block: B:173:0x02c4  */
    /* JADX WARN: Code duplicated, block: B:176:0x02cb  */
    /* JADX WARN: Code duplicated, block: B:178:0x02d0  */
    /* JADX WARN: Code duplicated, block: B:181:0x02ef  */
    /* JADX WARN: Code duplicated, block: B:183:0x02f7  */
    /* JADX WARN: Code duplicated, block: B:186:0x02fd  */
    /* JADX WARN: Code duplicated, block: B:190:0x0305  */
    /* JADX WARN: Code duplicated, block: B:254:0x03ba  */
    /* JADX WARN: Code duplicated, block: B:256:0x03be  */
    /* JADX WARN: Code duplicated, block: B:263:0x03d9 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:264:0x03db  */
    /* JADX WARN: Code duplicated, block: B:276:0x0406  */
    /* JADX WARN: Code duplicated, block: B:280:0x041e A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:283:0x0424  */
    /* JADX WARN: Code duplicated, block: B:285:0x0427 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:288:0x042e  */
    /* JADX WARN: Code duplicated, block: B:291:0x043a  */
    /* JADX WARN: Code duplicated, block: B:294:0x0441  */
    /* JADX WARN: Code duplicated, block: B:296:0x0445  */
    /* JADX WARN: Code duplicated, block: B:299:0x045f  */
    /* JADX WARN: Code duplicated, block: B:318:0x04a6  */
    /* JADX WARN: Code duplicated, block: B:334:0x054e  */
    /* JADX WARN: Code duplicated, block: B:350:0x059f  */
    /* JADX WARN: Code duplicated, block: B:353:0x05af  */
    /* JADX WARN: Code duplicated, block: B:355:0x05b2  */
    /* JADX WARN: Code duplicated, block: B:377:0x05ea  */
    /* JADX WARN: Code duplicated, block: B:379:0x05f0  */
    /* JADX WARN: Code duplicated, block: B:381:0x0602  */
    /* JADX WARN: Code duplicated, block: B:383:0x060f  */
    /* JADX WARN: Code duplicated, block: B:385:0x0613  */
    /* JADX WARN: Code duplicated, block: B:386:0x061b  */
    /* JADX WARN: Code duplicated, block: B:392:0x0677  */
    /* JADX WARN: Code duplicated, block: B:394:0x067d  */
    /* JADX WARN: Code duplicated, block: B:396:0x0686  */
    /* JADX WARN: Code duplicated, block: B:397:0x06ad  */
    /* JADX WARN: Code duplicated, block: B:400:0x06d9  */
    /* JADX WARN: Code duplicated, block: B:41:0x0099  */
    /* JADX WARN: Code duplicated, block: B:46:0x00a3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:47:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:49:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:53:0x00be  */
    /* JADX WARN: Code duplicated, block: B:57:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:60:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:64:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:67:0x0104  */
    /* JADX WARN: Code duplicated, block: B:70:0x0116  */
    /* JADX WARN: Code duplicated, block: B:74:0x0126  */
    /* JADX WARN: Code duplicated, block: B:78:0x0130  */
    /* JADX WARN: Code duplicated, block: B:82:0x0148  */
    /* JADX WARN: Code duplicated, block: B:85:0x0153  */
    /* JADX WARN: Code duplicated, block: B:89:0x016b  */
    /* JADX WARN: Code duplicated, block: B:92:0x0176  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v21 */
    /* JADX WARN: Type inference failed for: r10v27 */
    /* JADX WARN: Type inference failed for: r10v28 */
    /* JADX WARN: Type inference failed for: r12v24 */
    /* JADX WARN: Type inference failed for: r12v25 */
    /* JADX WARN: Type inference failed for: r12v36 */
    /* JADX WARN: Type inference failed for: r12v7, types: [boolean] */
    /* JADX WARN: Type inference failed for: r17v8, types: [boolean] */
    /* JADX WARN: Type inference failed for: r18v0 */
    /* JADX WARN: Type inference failed for: r18v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r18v2 */
    /* JADX WARN: Type inference failed for: r19v12 */
    /* JADX WARN: Type inference failed for: r19v4 */
    /* JADX WARN: Type inference failed for: r19v5 */
    /* JADX WARN: Type inference failed for: r19v8, types: [boolean] */
    /* JADX WARN: Type inference failed for: r20v3, types: [boolean] */
    /* JADX WARN: Type inference failed for: r27v3 */
    /* JADX WARN: Type inference failed for: r27v4, types: [boolean] */
    /* JADX WARN: Type inference failed for: r27v6 */
    /* JADX WARN: Type inference failed for: r27v7 */
    /* JADX WARN: Type inference failed for: r27v8 */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v15, types: [boolean] */
    /* JADX WARN: Type inference failed for: r3v16 */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r4v21, types: [boolean] */
    /* JADX WARN: Type inference failed for: r4v22, types: [boolean] */
    /* JADX WARN: Type inference failed for: r4v23 */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r59v0, types: [w86] */
    /* JADX WARN: Type inference failed for: r9v15, types: [boolean] */
    public void c(xci xciVar, boolean z) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        boolean z2;
        HashSet hashSet;
        w86 w86Var;
        x86 x86Var;
        WeakReference weakReference;
        WeakReference weakReference2;
        w86 w86Var2;
        x86 x86Var2;
        WeakReference weakReference3;
        WeakReference weakReference4;
        boolean[] zArr;
        j76 j76Var;
        boolean[] zArr2;
        ?? r12;
        boolean z3;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        v86 v86Var;
        v86 v86Var2;
        boolean z4;
        v86 v86Var3;
        boolean z5;
        float f;
        int i13;
        int i14;
        zrw zrwVar;
        zrw zrwVar2;
        int i15;
        int i16;
        int i17;
        boolean z6;
        boolean z7;
        boolean z8;
        v86 v86Var4;
        v86 v86Var5;
        boolean z9;
        j76 j76Var2;
        j76 j76Var3;
        zrw zrwVar3;
        zrw zrwVar4;
        v86 v86Var6;
        ?? r19;
        ?? r3;
        ?? r4;
        int i18;
        zrw zrwVar5;
        zrw zrwVar6;
        zrw zrwVar7;
        int i19;
        int i20;
        int i21;
        int i22;
        zrw zrwVar8;
        int i23;
        float f2;
        j76 j76Var4;
        ?? r27;
        fg20 fg20Var;
        y0g y0gVar;
        int i24;
        int i25;
        ?? Z;
        boolean zA;
        y0g y0gVar2;
        fg20 fg20Var2;
        boolean z10;
        xci xciVar2 = xciVar;
        j76 j76Var5 = this.J;
        zrw zrwVarK = xciVar2.k(j76Var5);
        j76 j76Var6 = this.L;
        zrw zrwVarK2 = xciVar2.k(j76Var6);
        j76 j76Var7 = this.K;
        zrw zrwVarK3 = xciVar2.k(j76Var7);
        j76 j76Var8 = this.M;
        zrw zrwVarK4 = xciVar2.k(j76Var8);
        j76 j76Var9 = this.N;
        zrw zrwVarK5 = xciVar2.k(j76Var9);
        w86 w86Var3 = this.V;
        if (w86Var3 != null) {
            v86[] v86VarArr = w86Var3.U;
            i2 = 0;
            v86 v86Var7 = v86VarArr[0];
            v86 v86Var8 = v86.WRAP_CONTENT;
            i3 = v86Var7 == v86Var8 ? 1 : 0;
            i4 = v86VarArr[1] == v86Var8 ? 1 : 0;
            int i26 = this.r;
            if (i26 != 1) {
                i = 1;
                if (i26 == 2) {
                    i3 = 0;
                } else if (i26 == 3) {
                }
            } else {
                i = 1;
                i4 = 0;
            }
            i5 = this.i0;
            boolean[] zArr3 = this.T;
            i6 = i4;
            if (i5 != 8 && !this.j0) {
                ArrayList arrayList = this.S;
                int size = arrayList.size();
                i7 = i3;
                int i27 = i2;
                while (true) {
                    if (i27 >= size) {
                        if (zArr3[i2] || zArr3[i]) {
                            break;
                            break;
                        }
                        return;
                    }
                    int i28 = size;
                    HashSet hashSet2 = ((j76) arrayList.get(i27)).a;
                    if (hashSet2 != null && hashSet2.size() > 0) {
                        break;
                    }
                    i27++;
                    size = i28;
                }
            } else {
                i7 = i3;
            }
            z2 = this.l;
            if (z2 || this.m) {
                if (z2) {
                    xciVar2.d(zrwVarK, this.a0);
                    xciVar2.d(zrwVarK2, this.a0 + this.W);
                    if (i7 != 0 && (w86Var2 = this.V) != null) {
                        x86Var2 = (x86) w86Var2;
                        weakReference3 = x86Var2.L0;
                        if (weakReference3 != null || weakReference3.get() == null || j76Var5.d() > ((j76) x86Var2.L0.get()).d()) {
                            x86Var2.L0 = new WeakReference(j76Var5);
                        }
                        weakReference4 = x86Var2.N0;
                        if (weakReference4 != null || weakReference4.get() == null || j76Var6.d() > ((j76) x86Var2.N0.get()).d()) {
                            x86Var2.N0 = new WeakReference(j76Var6);
                        }
                    }
                }
                if (this.m) {
                    xciVar2.d(zrwVarK3, this.b0);
                    xciVar2.d(zrwVarK4, this.b0 + this.X);
                    hashSet = j76Var9.a;
                    if (hashSet != null && hashSet.size() > 0) {
                        xciVar2.d(zrwVarK5, this.b0 + this.c0);
                    }
                    if (i6 != 0 && (w86Var = this.V) != null) {
                        x86Var = (x86) w86Var;
                        weakReference = x86Var.K0;
                        if (weakReference != null || weakReference.get() == null || j76Var7.d() > ((j76) x86Var.K0.get()).d()) {
                            x86Var.K0 = new WeakReference(j76Var7);
                        }
                        weakReference2 = x86Var.M0;
                        if (weakReference2 != null || weakReference2.get() == null || j76Var8.d() > ((j76) x86Var.M0.get()).d()) {
                            x86Var.M0 = new WeakReference(j76Var8);
                        }
                    }
                }
                if (this.l && this.m) {
                    ?? r13 = i2;
                    this.l = r13;
                    this.m = r13;
                    return;
                }
            }
            zArr = this.f;
            if (z || (y0gVar2 = this.d) == null || (fg20Var2 = this.e) == null) {
                j76Var = j76Var9;
                zArr2 = zArr;
            } else {
                j76Var = j76Var9;
                u39 u39Var = y0gVar2.h;
                zArr2 = zArr;
                if (u39Var.j && y0gVar2.i.j && fg20Var2.h.j && fg20Var2.i.j) {
                    xciVar2.d(zrwVarK, u39Var.g);
                    xciVar2.d(zrwVarK2, this.d.i.g);
                    xciVar2.d(zrwVarK3, this.e.h.g);
                    xciVar2.d(zrwVarK4, this.e.i.g);
                    xciVar2.d(zrwVarK5, this.e.k.g);
                    if (this.V == null) {
                        z10 = false;
                    } else {
                        if (i7 != 0 && zArr2[0] && !z()) {
                            xciVar2.f(xciVar2.k(this.V.L), zrwVarK2, 0, 8);
                        }
                        if (i6 == 0 || !zArr2[i] || A()) {
                            z10 = false;
                        } else {
                            z10 = false;
                            xciVar2.f(xciVar2.k(this.V.M), zrwVarK4, 0, 8);
                        }
                    }
                    this.l = z10;
                    this.m = z10;
                    return;
                }
            }
            if (this.V != null) {
                if (y(0)) {
                    ((x86) this.V).X(this, 0);
                    int i29 = i;
                    i25 = i29 == true ? 1 : 0;
                    Z = i29;
                } else {
                    i25 = i;
                    Z = z();
                }
                if (y(i25)) {
                    ((x86) this.V).X(this, i25);
                    zA = true;
                } else {
                    zA = A();
                }
                if (Z != 0 && i7 != 0 && this.i0 != 8 && j76Var5.f == null && j76Var6.f == null) {
                    xciVar2.f(xciVar2.k(this.V.L), zrwVarK2, 0, 1);
                }
                if (!zA && i6 != 0 && this.i0 != 8 && j76Var7.f == null && j76Var8.f == null && j76Var == null) {
                    xciVar2.f(xciVar2.k(this.V.M), zrwVarK4, 0, 1);
                }
                z3 = zA;
                r12 = Z;
            } else {
                j76Var5 = j76Var5;
                r12 = 0;
                z3 = false;
            }
            i8 = this.W;
            i9 = this.d0;
            if (i8 >= i9) {
                i9 = i8;
            }
            i10 = this.X;
            i11 = this.e0;
            if (i10 < i11) {
                i12 = i11;
            } else {
                i12 = i10;
            }
            v86[] v86VarArr2 = this.U;
            v86Var = v86VarArr2[0];
            v86Var2 = v86.MATCH_CONSTRAINT;
            if (v86Var != v86Var2) {
                z4 = true;
            } else {
                z4 = false;
            }
            v86Var3 = v86VarArr2[1];
            if (v86Var3 != v86Var2) {
                z5 = true;
            } else {
                z5 = false;
            }
            int i30 = this.Z;
            this.B = i30;
            float f3 = this.Y;
            this.C = f3;
            f = f3;
            i13 = this.s;
            i14 = this.t;
            if (f > 0.0f) {
                zrwVar = zrwVarK4;
                if (this.i0 != 8) {
                    if (v86Var == v86Var2 || i13 != 0) {
                        i16 = i13;
                    } else {
                        i16 = 3;
                    }
                    if (v86Var3 == v86Var2 || i14 != 0) {
                        i24 = i14;
                    } else {
                        i24 = 3;
                    }
                    if (v86Var != v86Var2 && v86Var3 == v86Var2) {
                        zrwVar2 = zrwVarK5;
                        if (i16 == 3 && i24 == 3) {
                            if (i30 == -1) {
                                if (z4 && !z5) {
                                    this.B = 0;
                                    i30 = 0;
                                } else if (!z4 && z5) {
                                    this.B = 1;
                                    if (i30 == -1) {
                                        this.C = 1.0f / f;
                                    }
                                    i30 = 1;
                                }
                            }
                            if (i30 == 0 && (!j76Var7.h() || !j76Var8.h())) {
                                this.B = 1;
                            } else if (this.B == 1 && (!j76Var5.h() || !j76Var6.h())) {
                                this.B = 0;
                            }
                            if (this.B == -1 && (!j76Var7.h() || !j76Var8.h() || !j76Var5.h() || !j76Var6.h())) {
                                if (j76Var7.h() && j76Var8.h()) {
                                    this.B = 0;
                                } else if (j76Var5.h() && j76Var6.h()) {
                                    this.C = 1.0f / this.C;
                                    this.B = 1;
                                }
                            }
                            int i31 = this.B;
                            if (i31 == -1) {
                                int i32 = this.v;
                                if (i32 > 0 && this.y == 0) {
                                    this.B = 0;
                                    i31 = 0;
                                } else if (i32 == 0 && this.y > 0) {
                                    this.C = 1.0f / this.C;
                                    this.B = 1;
                                    i31 = 1;
                                }
                            }
                            i30 = i31;
                        }
                        j76Var = j76Var;
                        i15 = i12;
                        z6 = true;
                        i17 = i24;
                        int[] iArr = this.u;
                        iArr[0] = i16;
                        iArr[1] = i17;
                        if (z6 || !(i30 == 0 || i30 == -1)) {
                            z7 = false;
                        } else {
                            z7 = true;
                        }
                        if (z6 || !(i30 == 1 || i30 == -1)) {
                            z8 = false;
                        } else {
                            z8 = true;
                        }
                        v86Var4 = this.U[0];
                        v86Var5 = v86.WRAP_CONTENT;
                        if (v86Var4 == v86Var5 || !(this instanceof x86)) {
                            z9 = false;
                        } else {
                            z9 = true;
                        }
                        if (z9) {
                            i9 = 0;
                        }
                        j76Var2 = this.Q;
                        boolean z11 = !j76Var2.h();
                        boolean z12 = zArr3[0];
                        boolean z13 = zArr3[1];
                        if (this.p != 2 || this.l) {
                            j76Var3 = j76Var;
                            zrwVar3 = zrwVarK;
                            zrwVar4 = zrwVarK2;
                            v86Var6 = v86Var5;
                            r19 = r12;
                            r3 = i7;
                            r4 = i6;
                            i18 = i16;
                        } else {
                            if (z && (y0gVar = this.d) != null) {
                                u39 u39Var2 = y0gVar.h;
                                if (u39Var2.j && y0gVar.i.j) {
                                    if (z) {
                                        xciVar2.d(zrwVarK, u39Var2.g);
                                        xciVar2.d(zrwVarK2, this.d.i.g);
                                        if (this.V != null && i7 != 0 && zArr2[0] && !z()) {
                                            xciVar2.f(xciVar2.k(this.V.L), zrwVarK2, 0, 8);
                                        }
                                    }
                                    j76Var3 = j76Var;
                                    zrwVar3 = zrwVarK;
                                    zrwVar4 = zrwVarK2;
                                    v86Var6 = v86Var5;
                                    r19 = r12;
                                    r3 = i7;
                                    r4 = i6;
                                    i18 = i16;
                                }
                            }
                            w86 w86Var4 = this.V;
                            zrw zrwVarK6 = w86Var4 != null ? xciVar2.k(w86Var4.L) : null;
                            w86 w86Var5 = this.V;
                            zrw zrwVarK7 = w86Var5 != null ? xciVar2.k(w86Var5.J) : null;
                            boolean z14 = zArr2[0];
                            v86[] v86VarArr3 = this.U;
                            ?? r5 = i7;
                            i18 = i16;
                            v86 v86Var9 = v86VarArr3[0];
                            ?? r110 = r12;
                            int i33 = this.a0;
                            int i34 = this.d0;
                            int i35 = this.D[0];
                            float f4 = this.f0;
                            boolean z15 = v86VarArr3[1] == v86Var2;
                            zrwVar4 = zrwVarK2;
                            zrwVar3 = zrwVarK;
                            ?? r6 = i6;
                            j76Var3 = j76Var;
                            v86Var6 = v86Var5;
                            xciVar2 = xciVar;
                            e(xciVar2, true, r5, r6, z14, zrwVarK7, zrwVarK6, v86Var9, z9, this.J, this.L, i33, i9, i34, i35, f4, z7, z15, r110, z3, z12, i18, i17, this.v, this.w, this.x, z11);
                            r3 = r5;
                            r4 = r6;
                            r19 = r110;
                        }
                        if (z || (fg20Var = this.e) == null) {
                            zrwVar5 = r32;
                            zrwVar6 = zrwVar;
                            zrwVar7 = zrwVar2;
                            i19 = 0;
                            i20 = 8;
                            i21 = 1;
                            i22 = 1;
                        } else {
                            u39 u39Var3 = fg20Var.h;
                            if (u39Var3.j && fg20Var.i.j) {
                                int i36 = u39Var3.g;
                                zrwVar5 = zrwVarK3;
                                xciVar2.d(zrwVar5, i36);
                                zrwVar6 = zrwVar;
                                xciVar2.d(zrwVar6, this.e.i.g);
                                zrwVar7 = zrwVar2;
                                xciVar2.d(zrwVar7, this.e.k.g);
                                w86 w86Var6 = this.V;
                                if (w86Var6 == null || z3 || r4 == 0) {
                                    i19 = 0;
                                    i20 = 8;
                                    i21 = 1;
                                } else {
                                    i21 = 1;
                                    if (zArr2[1]) {
                                        i19 = 0;
                                        i20 = 8;
                                        xciVar2.f(xciVar2.k(w86Var6.M), zrwVar6, 0, 8);
                                    } else {
                                        i19 = 0;
                                        i20 = 8;
                                    }
                                }
                                i22 = i19;
                            } else {
                                zrwVar5 = r32;
                                zrwVar6 = zrwVar;
                                zrwVar7 = zrwVar2;
                                i19 = 0;
                                i20 = 8;
                                i21 = 1;
                                i22 = 1;
                            }
                        }
                        if (this.q == 2) {
                            i22 = i19;
                        }
                        if (i22 != 0 || this.m) {
                            zrwVar8 = zrwVar5;
                        } else {
                            int i37 = (this.U[i21] == v86Var6 && (this instanceof x86)) ? i21 : i19;
                            int i38 = i37 != 0 ? i19 : i15;
                            w86 w86Var7 = this.V;
                            zrw zrwVarK8 = w86Var7 != null ? xciVar2.k(w86Var7.M) : null;
                            w86 w86Var8 = this.V;
                            zrw zrwVarK9 = w86Var8 != null ? xciVar2.k(w86Var8.K) : null;
                            int i39 = this.c0;
                            if (i39 <= 0) {
                                r27 = z11;
                                if (this.i0 == i20) {
                                    j76Var4 = j76Var3;
                                    if (j76Var4.f != null) {
                                        xciVar2.e(zrwVar7, zrwVar5, i39, i20);
                                        xciVar2.e(zrwVar7, xciVar2.k(j76Var4.f), j76Var4.e(), i20);
                                        if (r4 != 0) {
                                            xciVar2.f(zrwVarK8, xciVar2.k(j76Var8), i19, 5);
                                        }
                                        r27 = i19;
                                    } else if (this.i0 == i20) {
                                        xciVar2.e(zrwVar7, zrwVar5, j76Var4.e(), i20);
                                        r27 = z11;
                                    } else {
                                        xciVar2.e(zrwVar7, zrwVar5, i39, i20);
                                        r27 = z11;
                                    }
                                }
                            } else {
                                j76Var4 = j76Var3;
                                if (j76Var4.f != null) {
                                    xciVar2.e(zrwVar7, zrwVar5, i39, i20);
                                    xciVar2.e(zrwVar7, xciVar2.k(j76Var4.f), j76Var4.e(), i20);
                                    if (r4 != 0) {
                                        xciVar2.f(zrwVarK8, xciVar2.k(j76Var8), i19, 5);
                                    }
                                    r27 = i19;
                                } else if (this.i0 == i20) {
                                    xciVar2.e(zrwVar7, zrwVar5, j76Var4.e(), i20);
                                    r27 = z11;
                                } else {
                                    xciVar2.e(zrwVar7, zrwVar5, i39, i20);
                                    r27 = z11;
                                }
                            }
                            boolean z16 = zArr2[i21];
                            v86[] v86VarArr4 = this.U;
                            int i40 = i19;
                            int i41 = i21;
                            zrwVar8 = zrwVar5;
                            xciVar2 = xciVar;
                            e(xciVar2, false, r4, r3, z16, zrwVarK9, zrwVarK8, v86VarArr4[i21], i37, this.K, this.M, this.b0, i38, this.e0, this.D[i41], this.g0, z8, v86VarArr4[i40] == v86Var2 ? i41 : i40, z3, r19, z13, i17, i18, this.y, this.z, this.A, r27);
                        }
                        if (z6) {
                            i23 = this.B;
                            f2 = this.C;
                            if (i23 == 1) {
                                n52 n52VarL = xciVar2.l();
                                n52VarL.d.g(zrwVar6, -1.0f);
                                n52VarL.d.g(zrwVar8, 1.0f);
                                n52VarL.d.g(zrwVar4, f2);
                                n52VarL.d.g(zrwVar3, -f2);
                                xciVar2.c(n52VarL);
                            } else {
                                n52 n52VarL2 = xciVar2.l();
                                n52VarL2.d.g(zrwVar4, -1.0f);
                                n52VarL2.d.g(zrwVar3, 1.0f);
                                n52VarL2.d.g(zrwVar6, f2);
                                n52VarL2.d.g(zrwVar8, -f2);
                                xciVar2.c(n52VarL2);
                            }
                        }
                        if (j76Var2.h()) {
                            w86 w86Var9 = j76Var2.f.d;
                            float radians = (float) Math.toRadians(this.E + 90.0f);
                            int iE = j76Var2.e();
                            i76 i76Var = i76.LEFT;
                            zrw zrwVarK10 = xciVar2.k(k(i76Var));
                            i76 i76Var2 = i76.TOP;
                            zrw zrwVarK11 = xciVar2.k(k(i76Var2));
                            i76 i76Var3 = i76.RIGHT;
                            zrw zrwVarK12 = xciVar2.k(k(i76Var3));
                            i76 i76Var4 = i76.BOTTOM;
                            zrw zrwVarK13 = xciVar2.k(k(i76Var4));
                            zrw zrwVarK14 = xciVar2.k(w86Var9.k(i76Var));
                            zrw zrwVarK15 = xciVar2.k(w86Var9.k(i76Var2));
                            zrw zrwVarK16 = xciVar2.k(w86Var9.k(i76Var3));
                            zrw zrwVarK17 = xciVar2.k(w86Var9.k(i76Var4));
                            n52 n52VarL3 = xciVar2.l();
                            double d = radians;
                            double dSin = Math.sin(d);
                            double d2 = iE;
                            n52VarL3.d.g(zrwVarK15, 0.5f);
                            n52VarL3.d.g(zrwVarK17, 0.5f);
                            n52VarL3.d.g(zrwVarK11, -0.5f);
                            n52VarL3.d.g(zrwVarK13, -0.5f);
                            n52VarL3.b = -((float) (dSin * d2));
                            xciVar2.c(n52VarL3);
                            n52 n52VarL4 = xciVar2.l();
                            float fCos = (float) (Math.cos(d) * d2);
                            n52VarL4.d.g(zrwVarK14, 0.5f);
                            n52VarL4.d.g(zrwVarK16, 0.5f);
                            n52VarL4.d.g(zrwVarK10, -0.5f);
                            n52VarL4.d.g(zrwVarK12, -0.5f);
                            n52VarL4.b = -fCos;
                            xciVar2.c(n52VarL4);
                        }
                        this.l = false;
                        this.m = false;
                    }
                    zrwVar2 = zrwVarK5;
                    if (v86Var != v86Var2 && i16 == 3) {
                        this.B = 0;
                        i9 = (int) (i10 * f);
                        j76Var = j76Var;
                        i15 = i12;
                        i30 = 0;
                        if (v86Var3 != v86Var2) {
                            i16 = 4;
                            z6 = false;
                        }
                        i17 = i24;
                        int[] iArr2 = this.u;
                        iArr2[0] = i16;
                        iArr2[1] = i17;
                        if (z6) {
                            z7 = false;
                        } else {
                            z7 = false;
                        }
                        if (z6) {
                            z8 = false;
                        } else {
                            z8 = false;
                        }
                        v86Var4 = this.U[0];
                        v86Var5 = v86.WRAP_CONTENT;
                        if (v86Var4 == v86Var5) {
                            z9 = false;
                        } else {
                            z9 = false;
                        }
                        if (z9) {
                            i9 = 0;
                        }
                        j76Var2 = this.Q;
                        boolean z17 = !j76Var2.h();
                        boolean z18 = zArr3[0];
                        boolean z19 = zArr3[1];
                        if (this.p != 2) {
                            j76Var3 = j76Var;
                            zrwVar3 = zrwVarK;
                            zrwVar4 = zrwVarK2;
                            v86Var6 = v86Var5;
                            r19 = r12;
                            r3 = i7;
                            r4 = i6;
                            i18 = i16;
                        } else {
                            j76Var3 = j76Var;
                            zrwVar3 = zrwVarK;
                            zrwVar4 = zrwVarK2;
                            v86Var6 = v86Var5;
                            r19 = r12;
                            r3 = i7;
                            r4 = i6;
                            i18 = i16;
                        }
                        if (z) {
                            zrwVar5 = r32;
                            zrwVar6 = zrwVar;
                            zrwVar7 = zrwVar2;
                            i19 = 0;
                            i20 = 8;
                            i21 = 1;
                            i22 = 1;
                        } else {
                            zrwVar5 = r32;
                            zrwVar6 = zrwVar;
                            zrwVar7 = zrwVar2;
                            i19 = 0;
                            i20 = 8;
                            i21 = 1;
                            i22 = 1;
                        }
                        if (this.q == 2) {
                            i22 = i19;
                        }
                        if (i22 != 0) {
                            zrwVar8 = zrwVar5;
                        } else {
                            zrwVar8 = zrwVar5;
                        }
                        if (z6) {
                            i23 = this.B;
                            f2 = this.C;
                            if (i23 == 1) {
                                n52 n52VarL5 = xciVar2.l();
                                n52VarL5.d.g(zrwVar6, -1.0f);
                                n52VarL5.d.g(zrwVar8, 1.0f);
                                n52VarL5.d.g(zrwVar4, f2);
                                n52VarL5.d.g(zrwVar3, -f2);
                                xciVar2.c(n52VarL5);
                            } else {
                                n52 n52VarL6 = xciVar2.l();
                                n52VarL6.d.g(zrwVar4, -1.0f);
                                n52VarL6.d.g(zrwVar3, 1.0f);
                                n52VarL6.d.g(zrwVar6, f2);
                                n52VarL6.d.g(zrwVar8, -f2);
                                xciVar2.c(n52VarL6);
                            }
                        }
                        if (j76Var2.h()) {
                            w86 w86Var10 = j76Var2.f.d;
                            float radians2 = (float) Math.toRadians(this.E + 90.0f);
                            int iE2 = j76Var2.e();
                            i76 i76Var5 = i76.LEFT;
                            zrw zrwVarK18 = xciVar2.k(k(i76Var5));
                            i76 i76Var6 = i76.TOP;
                            zrw zrwVarK19 = xciVar2.k(k(i76Var6));
                            i76 i76Var7 = i76.RIGHT;
                            zrw zrwVarK110 = xciVar2.k(k(i76Var7));
                            i76 i76Var8 = i76.BOTTOM;
                            zrw zrwVarK111 = xciVar2.k(k(i76Var8));
                            zrw zrwVarK112 = xciVar2.k(w86Var10.k(i76Var5));
                            zrw zrwVarK113 = xciVar2.k(w86Var10.k(i76Var6));
                            zrw zrwVarK114 = xciVar2.k(w86Var10.k(i76Var7));
                            zrw zrwVarK115 = xciVar2.k(w86Var10.k(i76Var8));
                            n52 n52VarL7 = xciVar2.l();
                            double d3 = radians2;
                            double dSin2 = Math.sin(d3);
                            double d4 = iE2;
                            n52VarL7.d.g(zrwVarK113, 0.5f);
                            n52VarL7.d.g(zrwVarK115, 0.5f);
                            n52VarL7.d.g(zrwVarK19, -0.5f);
                            n52VarL7.d.g(zrwVarK111, -0.5f);
                            n52VarL7.b = -((float) (dSin2 * d4));
                            xciVar2.c(n52VarL7);
                            n52 n52VarL8 = xciVar2.l();
                            float fCos2 = (float) (Math.cos(d3) * d4);
                            n52VarL8.d.g(zrwVarK112, 0.5f);
                            n52VarL8.d.g(zrwVarK114, 0.5f);
                            n52VarL8.d.g(zrwVarK18, -0.5f);
                            n52VarL8.d.g(zrwVarK110, -0.5f);
                            n52VarL8.b = -fCos2;
                            xciVar2.c(n52VarL8);
                        }
                        this.l = false;
                        this.m = false;
                    }
                    if (v86Var3 == v86Var2 || i24 != 3) {
                        j76Var = j76Var;
                        i15 = i12;
                    } else {
                        this.B = 1;
                        if (i30 == -1) {
                            float f5 = 1.0f / f;
                            this.C = f5;
                            f = f5;
                        }
                        i15 = (int) (i8 * f);
                        if (v86Var != v86Var2) {
                            i30 = 1;
                            i17 = 4;
                        } else {
                            j76Var = j76Var;
                            i30 = 1;
                        }
                    }
                    z6 = true;
                    i17 = i24;
                    int[] iArr3 = this.u;
                    iArr3[0] = i16;
                    iArr3[1] = i17;
                    if (z6) {
                        z7 = false;
                    } else {
                        z7 = false;
                    }
                    if (z6) {
                        z8 = false;
                    } else {
                        z8 = false;
                    }
                    v86Var4 = this.U[0];
                    v86Var5 = v86.WRAP_CONTENT;
                    if (v86Var4 == v86Var5) {
                        z9 = false;
                    } else {
                        z9 = false;
                    }
                    if (z9) {
                        i9 = 0;
                    }
                    j76Var2 = this.Q;
                    boolean z110 = !j76Var2.h();
                    boolean z111 = zArr3[0];
                    boolean z112 = zArr3[1];
                    if (this.p != 2) {
                        j76Var3 = j76Var;
                        zrwVar3 = zrwVarK;
                        zrwVar4 = zrwVarK2;
                        v86Var6 = v86Var5;
                        r19 = r12;
                        r3 = i7;
                        r4 = i6;
                        i18 = i16;
                    } else {
                        j76Var3 = j76Var;
                        zrwVar3 = zrwVarK;
                        zrwVar4 = zrwVarK2;
                        v86Var6 = v86Var5;
                        r19 = r12;
                        r3 = i7;
                        r4 = i6;
                        i18 = i16;
                    }
                    if (z) {
                        zrwVar5 = r32;
                        zrwVar6 = zrwVar;
                        zrwVar7 = zrwVar2;
                        i19 = 0;
                        i20 = 8;
                        i21 = 1;
                        i22 = 1;
                    } else {
                        zrwVar5 = r32;
                        zrwVar6 = zrwVar;
                        zrwVar7 = zrwVar2;
                        i19 = 0;
                        i20 = 8;
                        i21 = 1;
                        i22 = 1;
                    }
                    if (this.q == 2) {
                        i22 = i19;
                    }
                    if (i22 != 0) {
                        zrwVar8 = zrwVar5;
                    } else {
                        zrwVar8 = zrwVar5;
                    }
                    if (z6) {
                        i23 = this.B;
                        f2 = this.C;
                        if (i23 == 1) {
                            n52 n52VarL9 = xciVar2.l();
                            n52VarL9.d.g(zrwVar6, -1.0f);
                            n52VarL9.d.g(zrwVar8, 1.0f);
                            n52VarL9.d.g(zrwVar4, f2);
                            n52VarL9.d.g(zrwVar3, -f2);
                            xciVar2.c(n52VarL9);
                        } else {
                            n52 n52VarL10 = xciVar2.l();
                            n52VarL10.d.g(zrwVar4, -1.0f);
                            n52VarL10.d.g(zrwVar3, 1.0f);
                            n52VarL10.d.g(zrwVar6, f2);
                            n52VarL10.d.g(zrwVar8, -f2);
                            xciVar2.c(n52VarL10);
                        }
                    }
                    if (j76Var2.h()) {
                        w86 w86Var11 = j76Var2.f.d;
                        float radians3 = (float) Math.toRadians(this.E + 90.0f);
                        int iE3 = j76Var2.e();
                        i76 i76Var9 = i76.LEFT;
                        zrw zrwVarK116 = xciVar2.k(k(i76Var9));
                        i76 i76Var10 = i76.TOP;
                        zrw zrwVarK117 = xciVar2.k(k(i76Var10));
                        i76 i76Var11 = i76.RIGHT;
                        zrw zrwVarK118 = xciVar2.k(k(i76Var11));
                        i76 i76Var12 = i76.BOTTOM;
                        zrw zrwVarK119 = xciVar2.k(k(i76Var12));
                        zrw zrwVarK1110 = xciVar2.k(w86Var11.k(i76Var9));
                        zrw zrwVarK1111 = xciVar2.k(w86Var11.k(i76Var10));
                        zrw zrwVarK1112 = xciVar2.k(w86Var11.k(i76Var11));
                        zrw zrwVarK1113 = xciVar2.k(w86Var11.k(i76Var12));
                        n52 n52VarL11 = xciVar2.l();
                        double d5 = radians3;
                        double dSin3 = Math.sin(d5);
                        double d6 = iE3;
                        n52VarL11.d.g(zrwVarK1111, 0.5f);
                        n52VarL11.d.g(zrwVarK1113, 0.5f);
                        n52VarL11.d.g(zrwVarK117, -0.5f);
                        n52VarL11.d.g(zrwVarK119, -0.5f);
                        n52VarL11.b = -((float) (dSin3 * d6));
                        xciVar2.c(n52VarL11);
                        n52 n52VarL12 = xciVar2.l();
                        float fCos3 = (float) (Math.cos(d5) * d6);
                        n52VarL12.d.g(zrwVarK1110, 0.5f);
                        n52VarL12.d.g(zrwVarK1112, 0.5f);
                        n52VarL12.d.g(zrwVarK116, -0.5f);
                        n52VarL12.d.g(zrwVarK118, -0.5f);
                        n52VarL12.b = -fCos3;
                        xciVar2.c(n52VarL12);
                    }
                    this.l = false;
                    this.m = false;
                }
                z6 = false;
                int[] iArr4 = this.u;
                iArr4[0] = i16;
                iArr4[1] = i17;
                if (z6) {
                    z7 = false;
                } else {
                    z7 = false;
                }
                if (z6) {
                    z8 = false;
                } else {
                    z8 = false;
                }
                v86Var4 = this.U[0];
                v86Var5 = v86.WRAP_CONTENT;
                if (v86Var4 == v86Var5) {
                    z9 = false;
                } else {
                    z9 = false;
                }
                if (z9) {
                    i9 = 0;
                }
                j76Var2 = this.Q;
                boolean z113 = !j76Var2.h();
                boolean z114 = zArr3[0];
                boolean z115 = zArr3[1];
                if (this.p != 2) {
                    j76Var3 = j76Var;
                    zrwVar3 = zrwVarK;
                    zrwVar4 = zrwVarK2;
                    v86Var6 = v86Var5;
                    r19 = r12;
                    r3 = i7;
                    r4 = i6;
                    i18 = i16;
                } else {
                    j76Var3 = j76Var;
                    zrwVar3 = zrwVarK;
                    zrwVar4 = zrwVarK2;
                    v86Var6 = v86Var5;
                    r19 = r12;
                    r3 = i7;
                    r4 = i6;
                    i18 = i16;
                }
                if (z) {
                    zrwVar5 = r32;
                    zrwVar6 = zrwVar;
                    zrwVar7 = zrwVar2;
                    i19 = 0;
                    i20 = 8;
                    i21 = 1;
                    i22 = 1;
                } else {
                    zrwVar5 = r32;
                    zrwVar6 = zrwVar;
                    zrwVar7 = zrwVar2;
                    i19 = 0;
                    i20 = 8;
                    i21 = 1;
                    i22 = 1;
                }
                if (this.q == 2) {
                    i22 = i19;
                }
                if (i22 != 0) {
                    zrwVar8 = zrwVar5;
                } else {
                    zrwVar8 = zrwVar5;
                }
                if (z6) {
                    i23 = this.B;
                    f2 = this.C;
                    if (i23 == 1) {
                        n52 n52VarL13 = xciVar2.l();
                        n52VarL13.d.g(zrwVar6, -1.0f);
                        n52VarL13.d.g(zrwVar8, 1.0f);
                        n52VarL13.d.g(zrwVar4, f2);
                        n52VarL13.d.g(zrwVar3, -f2);
                        xciVar2.c(n52VarL13);
                    } else {
                        n52 n52VarL14 = xciVar2.l();
                        n52VarL14.d.g(zrwVar4, -1.0f);
                        n52VarL14.d.g(zrwVar3, 1.0f);
                        n52VarL14.d.g(zrwVar6, f2);
                        n52VarL14.d.g(zrwVar8, -f2);
                        xciVar2.c(n52VarL14);
                    }
                }
                if (j76Var2.h()) {
                    w86 w86Var12 = j76Var2.f.d;
                    float radians4 = (float) Math.toRadians(this.E + 90.0f);
                    int iE4 = j76Var2.e();
                    i76 i76Var13 = i76.LEFT;
                    zrw zrwVarK1114 = xciVar2.k(k(i76Var13));
                    i76 i76Var14 = i76.TOP;
                    zrw zrwVarK1115 = xciVar2.k(k(i76Var14));
                    i76 i76Var15 = i76.RIGHT;
                    zrw zrwVarK1116 = xciVar2.k(k(i76Var15));
                    i76 i76Var16 = i76.BOTTOM;
                    zrw zrwVarK1117 = xciVar2.k(k(i76Var16));
                    zrw zrwVarK1118 = xciVar2.k(w86Var12.k(i76Var13));
                    zrw zrwVarK1119 = xciVar2.k(w86Var12.k(i76Var14));
                    zrw zrwVarK11110 = xciVar2.k(w86Var12.k(i76Var15));
                    zrw zrwVarK11111 = xciVar2.k(w86Var12.k(i76Var16));
                    n52 n52VarL15 = xciVar2.l();
                    double d7 = radians4;
                    double dSin4 = Math.sin(d7);
                    double d8 = iE4;
                    n52VarL15.d.g(zrwVarK1119, 0.5f);
                    n52VarL15.d.g(zrwVarK11111, 0.5f);
                    n52VarL15.d.g(zrwVarK1115, -0.5f);
                    n52VarL15.d.g(zrwVarK1117, -0.5f);
                    n52VarL15.b = -((float) (dSin4 * d8));
                    xciVar2.c(n52VarL15);
                    n52 n52VarL16 = xciVar2.l();
                    float fCos4 = (float) (Math.cos(d7) * d8);
                    n52VarL16.d.g(zrwVarK1118, 0.5f);
                    n52VarL16.d.g(zrwVarK11110, 0.5f);
                    n52VarL16.d.g(zrwVarK1114, -0.5f);
                    n52VarL16.d.g(zrwVarK1116, -0.5f);
                    n52VarL16.b = -fCos4;
                    xciVar2.c(n52VarL16);
                }
                this.l = false;
                this.m = false;
            }
            zrwVar = zrwVarK4;
            zrwVar2 = zrwVarK5;
            i15 = i12;
            i16 = i13;
            i17 = i14;
            z6 = false;
            int[] iArr5 = this.u;
            iArr5[0] = i16;
            iArr5[1] = i17;
            if (z6) {
                z7 = false;
            } else {
                z7 = false;
            }
            if (z6) {
                z8 = false;
            } else {
                z8 = false;
            }
            v86Var4 = this.U[0];
            v86Var5 = v86.WRAP_CONTENT;
            if (v86Var4 == v86Var5) {
                z9 = false;
            } else {
                z9 = false;
            }
            if (z9) {
                i9 = 0;
            }
            j76Var2 = this.Q;
            boolean z116 = !j76Var2.h();
            boolean z117 = zArr3[0];
            boolean z118 = zArr3[1];
            if (this.p != 2) {
                j76Var3 = j76Var;
                zrwVar3 = zrwVarK;
                zrwVar4 = zrwVarK2;
                v86Var6 = v86Var5;
                r19 = r12;
                r3 = i7;
                r4 = i6;
                i18 = i16;
            } else {
                j76Var3 = j76Var;
                zrwVar3 = zrwVarK;
                zrwVar4 = zrwVarK2;
                v86Var6 = v86Var5;
                r19 = r12;
                r3 = i7;
                r4 = i6;
                i18 = i16;
            }
            if (z) {
                zrwVar5 = r32;
                zrwVar6 = zrwVar;
                zrwVar7 = zrwVar2;
                i19 = 0;
                i20 = 8;
                i21 = 1;
                i22 = 1;
            } else {
                zrwVar5 = r32;
                zrwVar6 = zrwVar;
                zrwVar7 = zrwVar2;
                i19 = 0;
                i20 = 8;
                i21 = 1;
                i22 = 1;
            }
            if (this.q == 2) {
                i22 = i19;
            }
            if (i22 != 0) {
                zrwVar8 = zrwVar5;
            } else {
                zrwVar8 = zrwVar5;
            }
            if (z6) {
                i23 = this.B;
                f2 = this.C;
                if (i23 == 1) {
                    n52 n52VarL17 = xciVar2.l();
                    n52VarL17.d.g(zrwVar6, -1.0f);
                    n52VarL17.d.g(zrwVar8, 1.0f);
                    n52VarL17.d.g(zrwVar4, f2);
                    n52VarL17.d.g(zrwVar3, -f2);
                    xciVar2.c(n52VarL17);
                } else {
                    n52 n52VarL18 = xciVar2.l();
                    n52VarL18.d.g(zrwVar4, -1.0f);
                    n52VarL18.d.g(zrwVar3, 1.0f);
                    n52VarL18.d.g(zrwVar6, f2);
                    n52VarL18.d.g(zrwVar8, -f2);
                    xciVar2.c(n52VarL18);
                }
            }
            if (j76Var2.h()) {
                w86 w86Var13 = j76Var2.f.d;
                float radians5 = (float) Math.toRadians(this.E + 90.0f);
                int iE5 = j76Var2.e();
                i76 i76Var17 = i76.LEFT;
                zrw zrwVarK11112 = xciVar2.k(k(i76Var17));
                i76 i76Var18 = i76.TOP;
                zrw zrwVarK11113 = xciVar2.k(k(i76Var18));
                i76 i76Var19 = i76.RIGHT;
                zrw zrwVarK11114 = xciVar2.k(k(i76Var19));
                i76 i76Var110 = i76.BOTTOM;
                zrw zrwVarK11115 = xciVar2.k(k(i76Var110));
                zrw zrwVarK11116 = xciVar2.k(w86Var13.k(i76Var17));
                zrw zrwVarK11117 = xciVar2.k(w86Var13.k(i76Var18));
                zrw zrwVarK11118 = xciVar2.k(w86Var13.k(i76Var19));
                zrw zrwVarK11119 = xciVar2.k(w86Var13.k(i76Var110));
                n52 n52VarL19 = xciVar2.l();
                double d9 = radians5;
                double dSin5 = Math.sin(d9);
                double d10 = iE5;
                n52VarL19.d.g(zrwVarK11117, 0.5f);
                n52VarL19.d.g(zrwVarK11119, 0.5f);
                n52VarL19.d.g(zrwVarK11113, -0.5f);
                n52VarL19.d.g(zrwVarK11115, -0.5f);
                n52VarL19.b = -((float) (dSin5 * d10));
                xciVar2.c(n52VarL19);
                n52 n52VarL110 = xciVar2.l();
                float fCos5 = (float) (Math.cos(d9) * d10);
                n52VarL110.d.g(zrwVarK11116, 0.5f);
                n52VarL110.d.g(zrwVarK11118, 0.5f);
                n52VarL110.d.g(zrwVarK11112, -0.5f);
                n52VarL110.d.g(zrwVarK11114, -0.5f);
                n52VarL110.b = -fCos5;
                xciVar2.c(n52VarL110);
            }
            this.l = false;
            this.m = false;
        }
        i = 1;
        i2 = 0;
        i4 = i2;
        i3 = i4;
        i5 = this.i0;
        boolean[] zArr4 = this.T;
        i6 = i4;
        if (i5 != 8) {
            i7 = i3;
        } else {
            i7 = i3;
        }
        z2 = this.l;
        if (z2) {
            if (z2) {
                xciVar2.d(zrwVarK, this.a0);
                xciVar2.d(zrwVarK2, this.a0 + this.W);
                if (i7 != 0) {
                    x86Var2 = (x86) w86Var2;
                    weakReference3 = x86Var2.L0;
                    if (weakReference3 != null) {
                        x86Var2.L0 = new WeakReference(j76Var5);
                    } else {
                        x86Var2.L0 = new WeakReference(j76Var5);
                    }
                    weakReference4 = x86Var2.N0;
                    if (weakReference4 != null) {
                        x86Var2.N0 = new WeakReference(j76Var6);
                    } else {
                        x86Var2.N0 = new WeakReference(j76Var6);
                    }
                }
            }
            if (this.m) {
                xciVar2.d(zrwVarK3, this.b0);
                xciVar2.d(zrwVarK4, this.b0 + this.X);
                hashSet = j76Var9.a;
                if (hashSet != null) {
                    xciVar2.d(zrwVarK5, this.b0 + this.c0);
                }
                if (i6 != 0) {
                    x86Var = (x86) w86Var;
                    weakReference = x86Var.K0;
                    if (weakReference != null) {
                        x86Var.K0 = new WeakReference(j76Var7);
                    } else {
                        x86Var.K0 = new WeakReference(j76Var7);
                    }
                    weakReference2 = x86Var.M0;
                    if (weakReference2 != null) {
                        x86Var.M0 = new WeakReference(j76Var8);
                    } else {
                        x86Var.M0 = new WeakReference(j76Var8);
                    }
                }
            }
            if (this.l) {
                ?? r14 = i2;
                this.l = r14;
                this.m = r14;
                return;
            }
        } else {
            if (z2) {
                xciVar2.d(zrwVarK, this.a0);
                xciVar2.d(zrwVarK2, this.a0 + this.W);
                if (i7 != 0) {
                    x86Var2 = (x86) w86Var2;
                    weakReference3 = x86Var2.L0;
                    if (weakReference3 != null) {
                        x86Var2.L0 = new WeakReference(j76Var5);
                    } else {
                        x86Var2.L0 = new WeakReference(j76Var5);
                    }
                    weakReference4 = x86Var2.N0;
                    if (weakReference4 != null) {
                        x86Var2.N0 = new WeakReference(j76Var6);
                    } else {
                        x86Var2.N0 = new WeakReference(j76Var6);
                    }
                }
            }
            if (this.m) {
                xciVar2.d(zrwVarK3, this.b0);
                xciVar2.d(zrwVarK4, this.b0 + this.X);
                hashSet = j76Var9.a;
                if (hashSet != null) {
                    xciVar2.d(zrwVarK5, this.b0 + this.c0);
                }
                if (i6 != 0) {
                    x86Var = (x86) w86Var;
                    weakReference = x86Var.K0;
                    if (weakReference != null) {
                        x86Var.K0 = new WeakReference(j76Var7);
                    } else {
                        x86Var.K0 = new WeakReference(j76Var7);
                    }
                    weakReference2 = x86Var.M0;
                    if (weakReference2 != null) {
                        x86Var.M0 = new WeakReference(j76Var8);
                    } else {
                        x86Var.M0 = new WeakReference(j76Var8);
                    }
                }
            }
            if (this.l) {
                ?? r15 = i2;
                this.l = r15;
                this.m = r15;
                return;
            }
        }
        zArr = this.f;
        if (z) {
            j76Var = j76Var9;
            zArr2 = zArr;
        } else {
            j76Var = j76Var9;
            zArr2 = zArr;
        }
        if (this.V != null) {
            if (y(0)) {
                ((x86) this.V).X(this, 0);
                int i210 = i;
                i25 = i210 == true ? 1 : 0;
                Z = i210;
            } else {
                i25 = i;
                Z = z();
            }
            if (y(i25)) {
                ((x86) this.V).X(this, i25);
                zA = true;
            } else {
                zA = A();
            }
            if (Z != 0) {
            }
            if (!zA) {
                xciVar2.f(xciVar2.k(this.V.M), zrwVarK4, 0, 1);
            }
            z3 = zA;
            r12 = Z;
        } else {
            j76Var5 = j76Var5;
            r12 = 0;
            z3 = false;
        }
        i8 = this.W;
        i9 = this.d0;
        if (i8 >= i9) {
            i9 = i8;
        }
        i10 = this.X;
        i11 = this.e0;
        if (i10 < i11) {
            i12 = i11;
        } else {
            i12 = i10;
        }
        v86[] v86VarArr5 = this.U;
        v86Var = v86VarArr5[0];
        v86Var2 = v86.MATCH_CONSTRAINT;
        if (v86Var != v86Var2) {
            z4 = true;
        } else {
            z4 = false;
        }
        v86Var3 = v86VarArr5[1];
        if (v86Var3 != v86Var2) {
            z5 = true;
        } else {
            z5 = false;
        }
        int i310 = this.Z;
        this.B = i310;
        float f6 = this.Y;
        this.C = f6;
        f = f6;
        i13 = this.s;
        i14 = this.t;
        if (f > 0.0f) {
            zrwVar = zrwVarK4;
            if (this.i0 != 8) {
                if (v86Var == v86Var2) {
                    i16 = i13;
                } else {
                    i16 = i13;
                }
                if (v86Var3 == v86Var2) {
                    i24 = i14;
                } else {
                    i24 = i14;
                }
                if (v86Var != v86Var2) {
                    zrwVar2 = zrwVarK5;
                    if (v86Var != v86Var2) {
                        if (v86Var3 == v86Var2) {
                        }
                        z6 = true;
                    } else {
                        if (v86Var3 == v86Var2) {
                        }
                        z6 = true;
                    }
                    i17 = i24;
                    int[] iArr6 = this.u;
                    iArr6[0] = i16;
                    iArr6[1] = i17;
                    if (z6) {
                        z7 = false;
                    } else {
                        z7 = false;
                    }
                    if (z6) {
                        z8 = false;
                    } else {
                        z8 = false;
                    }
                    v86Var4 = this.U[0];
                    v86Var5 = v86.WRAP_CONTENT;
                    if (v86Var4 == v86Var5) {
                        z9 = false;
                    } else {
                        z9 = false;
                    }
                    if (z9) {
                        i9 = 0;
                    }
                    j76Var2 = this.Q;
                    boolean z119 = !j76Var2.h();
                    boolean z1110 = zArr4[0];
                    boolean z1111 = zArr4[1];
                    if (this.p != 2) {
                        j76Var3 = j76Var;
                        zrwVar3 = zrwVarK;
                        zrwVar4 = zrwVarK2;
                        v86Var6 = v86Var5;
                        r19 = r12;
                        r3 = i7;
                        r4 = i6;
                        i18 = i16;
                    } else {
                        j76Var3 = j76Var;
                        zrwVar3 = zrwVarK;
                        zrwVar4 = zrwVarK2;
                        v86Var6 = v86Var5;
                        r19 = r12;
                        r3 = i7;
                        r4 = i6;
                        i18 = i16;
                    }
                    if (z) {
                        zrwVar5 = r32;
                        zrwVar6 = zrwVar;
                        zrwVar7 = zrwVar2;
                        i19 = 0;
                        i20 = 8;
                        i21 = 1;
                        i22 = 1;
                    } else {
                        zrwVar5 = r32;
                        zrwVar6 = zrwVar;
                        zrwVar7 = zrwVar2;
                        i19 = 0;
                        i20 = 8;
                        i21 = 1;
                        i22 = 1;
                    }
                    if (this.q == 2) {
                        i22 = i19;
                    }
                    if (i22 != 0) {
                        zrwVar8 = zrwVar5;
                    } else {
                        zrwVar8 = zrwVar5;
                    }
                    if (z6) {
                        i23 = this.B;
                        f2 = this.C;
                        if (i23 == 1) {
                            n52 n52VarL111 = xciVar2.l();
                            n52VarL111.d.g(zrwVar6, -1.0f);
                            n52VarL111.d.g(zrwVar8, 1.0f);
                            n52VarL111.d.g(zrwVar4, f2);
                            n52VarL111.d.g(zrwVar3, -f2);
                            xciVar2.c(n52VarL111);
                        } else {
                            n52 n52VarL112 = xciVar2.l();
                            n52VarL112.d.g(zrwVar4, -1.0f);
                            n52VarL112.d.g(zrwVar3, 1.0f);
                            n52VarL112.d.g(zrwVar6, f2);
                            n52VarL112.d.g(zrwVar8, -f2);
                            xciVar2.c(n52VarL112);
                        }
                    }
                    if (j76Var2.h()) {
                        w86 w86Var14 = j76Var2.f.d;
                        float radians6 = (float) Math.toRadians(this.E + 90.0f);
                        int iE6 = j76Var2.e();
                        i76 i76Var111 = i76.LEFT;
                        zrw zrwVarK111110 = xciVar2.k(k(i76Var111));
                        i76 i76Var112 = i76.TOP;
                        zrw zrwVarK111111 = xciVar2.k(k(i76Var112));
                        i76 i76Var113 = i76.RIGHT;
                        zrw zrwVarK111112 = xciVar2.k(k(i76Var113));
                        i76 i76Var114 = i76.BOTTOM;
                        zrw zrwVarK111113 = xciVar2.k(k(i76Var114));
                        zrw zrwVarK111114 = xciVar2.k(w86Var14.k(i76Var111));
                        zrw zrwVarK111115 = xciVar2.k(w86Var14.k(i76Var112));
                        zrw zrwVarK111116 = xciVar2.k(w86Var14.k(i76Var113));
                        zrw zrwVarK111117 = xciVar2.k(w86Var14.k(i76Var114));
                        n52 n52VarL113 = xciVar2.l();
                        double d11 = radians6;
                        double dSin6 = Math.sin(d11);
                        double d12 = iE6;
                        n52VarL113.d.g(zrwVarK111115, 0.5f);
                        n52VarL113.d.g(zrwVarK111117, 0.5f);
                        n52VarL113.d.g(zrwVarK111111, -0.5f);
                        n52VarL113.d.g(zrwVarK111113, -0.5f);
                        n52VarL113.b = -((float) (dSin6 * d12));
                        xciVar2.c(n52VarL113);
                        n52 n52VarL114 = xciVar2.l();
                        float fCos6 = (float) (Math.cos(d11) * d12);
                        n52VarL114.d.g(zrwVarK111114, 0.5f);
                        n52VarL114.d.g(zrwVarK111116, 0.5f);
                        n52VarL114.d.g(zrwVarK111110, -0.5f);
                        n52VarL114.d.g(zrwVarK111112, -0.5f);
                        n52VarL114.b = -fCos6;
                        xciVar2.c(n52VarL114);
                    }
                    this.l = false;
                    this.m = false;
                }
                zrwVar2 = zrwVarK5;
                if (v86Var != v86Var2) {
                    if (v86Var3 == v86Var2) {
                    }
                    z6 = true;
                } else {
                    if (v86Var3 == v86Var2) {
                    }
                    z6 = true;
                }
                i17 = i24;
                int[] iArr7 = this.u;
                iArr7[0] = i16;
                iArr7[1] = i17;
                if (z6) {
                    z7 = false;
                } else {
                    z7 = false;
                }
                if (z6) {
                    z8 = false;
                } else {
                    z8 = false;
                }
                v86Var4 = this.U[0];
                v86Var5 = v86.WRAP_CONTENT;
                if (v86Var4 == v86Var5) {
                    z9 = false;
                } else {
                    z9 = false;
                }
                if (z9) {
                    i9 = 0;
                }
                j76Var2 = this.Q;
                boolean z1112 = !j76Var2.h();
                boolean z1113 = zArr4[0];
                boolean z1114 = zArr4[1];
                if (this.p != 2) {
                    j76Var3 = j76Var;
                    zrwVar3 = zrwVarK;
                    zrwVar4 = zrwVarK2;
                    v86Var6 = v86Var5;
                    r19 = r12;
                    r3 = i7;
                    r4 = i6;
                    i18 = i16;
                } else {
                    j76Var3 = j76Var;
                    zrwVar3 = zrwVarK;
                    zrwVar4 = zrwVarK2;
                    v86Var6 = v86Var5;
                    r19 = r12;
                    r3 = i7;
                    r4 = i6;
                    i18 = i16;
                }
                if (z) {
                    zrwVar5 = r32;
                    zrwVar6 = zrwVar;
                    zrwVar7 = zrwVar2;
                    i19 = 0;
                    i20 = 8;
                    i21 = 1;
                    i22 = 1;
                } else {
                    zrwVar5 = r32;
                    zrwVar6 = zrwVar;
                    zrwVar7 = zrwVar2;
                    i19 = 0;
                    i20 = 8;
                    i21 = 1;
                    i22 = 1;
                }
                if (this.q == 2) {
                    i22 = i19;
                }
                if (i22 != 0) {
                    zrwVar8 = zrwVar5;
                } else {
                    zrwVar8 = zrwVar5;
                }
                if (z6) {
                    i23 = this.B;
                    f2 = this.C;
                    if (i23 == 1) {
                        n52 n52VarL115 = xciVar2.l();
                        n52VarL115.d.g(zrwVar6, -1.0f);
                        n52VarL115.d.g(zrwVar8, 1.0f);
                        n52VarL115.d.g(zrwVar4, f2);
                        n52VarL115.d.g(zrwVar3, -f2);
                        xciVar2.c(n52VarL115);
                    } else {
                        n52 n52VarL116 = xciVar2.l();
                        n52VarL116.d.g(zrwVar4, -1.0f);
                        n52VarL116.d.g(zrwVar3, 1.0f);
                        n52VarL116.d.g(zrwVar6, f2);
                        n52VarL116.d.g(zrwVar8, -f2);
                        xciVar2.c(n52VarL116);
                    }
                }
                if (j76Var2.h()) {
                    w86 w86Var15 = j76Var2.f.d;
                    float radians7 = (float) Math.toRadians(this.E + 90.0f);
                    int iE7 = j76Var2.e();
                    i76 i76Var115 = i76.LEFT;
                    zrw zrwVarK111118 = xciVar2.k(k(i76Var115));
                    i76 i76Var116 = i76.TOP;
                    zrw zrwVarK111119 = xciVar2.k(k(i76Var116));
                    i76 i76Var117 = i76.RIGHT;
                    zrw zrwVarK1111110 = xciVar2.k(k(i76Var117));
                    i76 i76Var118 = i76.BOTTOM;
                    zrw zrwVarK1111111 = xciVar2.k(k(i76Var118));
                    zrw zrwVarK1111112 = xciVar2.k(w86Var15.k(i76Var115));
                    zrw zrwVarK1111113 = xciVar2.k(w86Var15.k(i76Var116));
                    zrw zrwVarK1111114 = xciVar2.k(w86Var15.k(i76Var117));
                    zrw zrwVarK1111115 = xciVar2.k(w86Var15.k(i76Var118));
                    n52 n52VarL117 = xciVar2.l();
                    double d13 = radians7;
                    double dSin7 = Math.sin(d13);
                    double d14 = iE7;
                    n52VarL117.d.g(zrwVarK1111113, 0.5f);
                    n52VarL117.d.g(zrwVarK1111115, 0.5f);
                    n52VarL117.d.g(zrwVarK111119, -0.5f);
                    n52VarL117.d.g(zrwVarK1111111, -0.5f);
                    n52VarL117.b = -((float) (dSin7 * d14));
                    xciVar2.c(n52VarL117);
                    n52 n52VarL118 = xciVar2.l();
                    float fCos7 = (float) (Math.cos(d13) * d14);
                    n52VarL118.d.g(zrwVarK1111112, 0.5f);
                    n52VarL118.d.g(zrwVarK1111114, 0.5f);
                    n52VarL118.d.g(zrwVarK111118, -0.5f);
                    n52VarL118.d.g(zrwVarK1111110, -0.5f);
                    n52VarL118.b = -fCos7;
                    xciVar2.c(n52VarL118);
                }
                this.l = false;
                this.m = false;
                j76Var = j76Var;
                i15 = i12;
                z6 = true;
                i17 = i24;
                int[] iArr8 = this.u;
                iArr8[0] = i16;
                iArr8[1] = i17;
                if (z6) {
                    z7 = false;
                } else {
                    z7 = false;
                }
                if (z6) {
                    z8 = false;
                } else {
                    z8 = false;
                }
                v86Var4 = this.U[0];
                v86Var5 = v86.WRAP_CONTENT;
                if (v86Var4 == v86Var5) {
                    z9 = false;
                } else {
                    z9 = false;
                }
                if (z9) {
                    i9 = 0;
                }
                j76Var2 = this.Q;
                boolean z1115 = !j76Var2.h();
                boolean z1116 = zArr4[0];
                boolean z1117 = zArr4[1];
                if (this.p != 2) {
                    j76Var3 = j76Var;
                    zrwVar3 = zrwVarK;
                    zrwVar4 = zrwVarK2;
                    v86Var6 = v86Var5;
                    r19 = r12;
                    r3 = i7;
                    r4 = i6;
                    i18 = i16;
                } else {
                    j76Var3 = j76Var;
                    zrwVar3 = zrwVarK;
                    zrwVar4 = zrwVarK2;
                    v86Var6 = v86Var5;
                    r19 = r12;
                    r3 = i7;
                    r4 = i6;
                    i18 = i16;
                }
                if (z) {
                    zrwVar5 = r32;
                    zrwVar6 = zrwVar;
                    zrwVar7 = zrwVar2;
                    i19 = 0;
                    i20 = 8;
                    i21 = 1;
                    i22 = 1;
                } else {
                    zrwVar5 = r32;
                    zrwVar6 = zrwVar;
                    zrwVar7 = zrwVar2;
                    i19 = 0;
                    i20 = 8;
                    i21 = 1;
                    i22 = 1;
                }
                if (this.q == 2) {
                    i22 = i19;
                }
                if (i22 != 0) {
                    zrwVar8 = zrwVar5;
                } else {
                    zrwVar8 = zrwVar5;
                }
                if (z6) {
                    i23 = this.B;
                    f2 = this.C;
                    if (i23 == 1) {
                        n52 n52VarL119 = xciVar2.l();
                        n52VarL119.d.g(zrwVar6, -1.0f);
                        n52VarL119.d.g(zrwVar8, 1.0f);
                        n52VarL119.d.g(zrwVar4, f2);
                        n52VarL119.d.g(zrwVar3, -f2);
                        xciVar2.c(n52VarL119);
                    } else {
                        n52 n52VarL1110 = xciVar2.l();
                        n52VarL1110.d.g(zrwVar4, -1.0f);
                        n52VarL1110.d.g(zrwVar3, 1.0f);
                        n52VarL1110.d.g(zrwVar6, f2);
                        n52VarL1110.d.g(zrwVar8, -f2);
                        xciVar2.c(n52VarL1110);
                    }
                }
                if (j76Var2.h()) {
                    w86 w86Var16 = j76Var2.f.d;
                    float radians8 = (float) Math.toRadians(this.E + 90.0f);
                    int iE8 = j76Var2.e();
                    i76 i76Var119 = i76.LEFT;
                    zrw zrwVarK1111116 = xciVar2.k(k(i76Var119));
                    i76 i76Var1110 = i76.TOP;
                    zrw zrwVarK1111117 = xciVar2.k(k(i76Var1110));
                    i76 i76Var1111 = i76.RIGHT;
                    zrw zrwVarK1111118 = xciVar2.k(k(i76Var1111));
                    i76 i76Var1112 = i76.BOTTOM;
                    zrw zrwVarK1111119 = xciVar2.k(k(i76Var1112));
                    zrw zrwVarK11111110 = xciVar2.k(w86Var16.k(i76Var119));
                    zrw zrwVarK11111111 = xciVar2.k(w86Var16.k(i76Var1110));
                    zrw zrwVarK11111112 = xciVar2.k(w86Var16.k(i76Var1111));
                    zrw zrwVarK11111113 = xciVar2.k(w86Var16.k(i76Var1112));
                    n52 n52VarL1111 = xciVar2.l();
                    double d15 = radians8;
                    double dSin8 = Math.sin(d15);
                    double d16 = iE8;
                    n52VarL1111.d.g(zrwVarK11111111, 0.5f);
                    n52VarL1111.d.g(zrwVarK11111113, 0.5f);
                    n52VarL1111.d.g(zrwVarK1111117, -0.5f);
                    n52VarL1111.d.g(zrwVarK1111119, -0.5f);
                    n52VarL1111.b = -((float) (dSin8 * d16));
                    xciVar2.c(n52VarL1111);
                    n52 n52VarL1112 = xciVar2.l();
                    float fCos8 = (float) (Math.cos(d15) * d16);
                    n52VarL1112.d.g(zrwVarK11111110, 0.5f);
                    n52VarL1112.d.g(zrwVarK11111112, 0.5f);
                    n52VarL1112.d.g(zrwVarK1111116, -0.5f);
                    n52VarL1112.d.g(zrwVarK1111118, -0.5f);
                    n52VarL1112.b = -fCos8;
                    xciVar2.c(n52VarL1112);
                }
                this.l = false;
                this.m = false;
            }
            z6 = false;
            int[] iArr9 = this.u;
            iArr9[0] = i16;
            iArr9[1] = i17;
            if (z6) {
                z7 = false;
            } else {
                z7 = false;
            }
            if (z6) {
                z8 = false;
            } else {
                z8 = false;
            }
            v86Var4 = this.U[0];
            v86Var5 = v86.WRAP_CONTENT;
            if (v86Var4 == v86Var5) {
                z9 = false;
            } else {
                z9 = false;
            }
            if (z9) {
                i9 = 0;
            }
            j76Var2 = this.Q;
            boolean z1118 = !j76Var2.h();
            boolean z1119 = zArr4[0];
            boolean z11110 = zArr4[1];
            if (this.p != 2) {
                j76Var3 = j76Var;
                zrwVar3 = zrwVarK;
                zrwVar4 = zrwVarK2;
                v86Var6 = v86Var5;
                r19 = r12;
                r3 = i7;
                r4 = i6;
                i18 = i16;
            } else {
                j76Var3 = j76Var;
                zrwVar3 = zrwVarK;
                zrwVar4 = zrwVarK2;
                v86Var6 = v86Var5;
                r19 = r12;
                r3 = i7;
                r4 = i6;
                i18 = i16;
            }
            if (z) {
                zrwVar5 = r32;
                zrwVar6 = zrwVar;
                zrwVar7 = zrwVar2;
                i19 = 0;
                i20 = 8;
                i21 = 1;
                i22 = 1;
            } else {
                zrwVar5 = r32;
                zrwVar6 = zrwVar;
                zrwVar7 = zrwVar2;
                i19 = 0;
                i20 = 8;
                i21 = 1;
                i22 = 1;
            }
            if (this.q == 2) {
                i22 = i19;
            }
            if (i22 != 0) {
                zrwVar8 = zrwVar5;
            } else {
                zrwVar8 = zrwVar5;
            }
            if (z6) {
                i23 = this.B;
                f2 = this.C;
                if (i23 == 1) {
                    n52 n52VarL1113 = xciVar2.l();
                    n52VarL1113.d.g(zrwVar6, -1.0f);
                    n52VarL1113.d.g(zrwVar8, 1.0f);
                    n52VarL1113.d.g(zrwVar4, f2);
                    n52VarL1113.d.g(zrwVar3, -f2);
                    xciVar2.c(n52VarL1113);
                } else {
                    n52 n52VarL1114 = xciVar2.l();
                    n52VarL1114.d.g(zrwVar4, -1.0f);
                    n52VarL1114.d.g(zrwVar3, 1.0f);
                    n52VarL1114.d.g(zrwVar6, f2);
                    n52VarL1114.d.g(zrwVar8, -f2);
                    xciVar2.c(n52VarL1114);
                }
            }
            if (j76Var2.h()) {
                w86 w86Var17 = j76Var2.f.d;
                float radians9 = (float) Math.toRadians(this.E + 90.0f);
                int iE9 = j76Var2.e();
                i76 i76Var1113 = i76.LEFT;
                zrw zrwVarK11111114 = xciVar2.k(k(i76Var1113));
                i76 i76Var1114 = i76.TOP;
                zrw zrwVarK11111115 = xciVar2.k(k(i76Var1114));
                i76 i76Var1115 = i76.RIGHT;
                zrw zrwVarK11111116 = xciVar2.k(k(i76Var1115));
                i76 i76Var1116 = i76.BOTTOM;
                zrw zrwVarK11111117 = xciVar2.k(k(i76Var1116));
                zrw zrwVarK11111118 = xciVar2.k(w86Var17.k(i76Var1113));
                zrw zrwVarK11111119 = xciVar2.k(w86Var17.k(i76Var1114));
                zrw zrwVarK111111110 = xciVar2.k(w86Var17.k(i76Var1115));
                zrw zrwVarK111111111 = xciVar2.k(w86Var17.k(i76Var1116));
                n52 n52VarL1115 = xciVar2.l();
                double d17 = radians9;
                double dSin9 = Math.sin(d17);
                double d18 = iE9;
                n52VarL1115.d.g(zrwVarK11111119, 0.5f);
                n52VarL1115.d.g(zrwVarK111111111, 0.5f);
                n52VarL1115.d.g(zrwVarK11111115, -0.5f);
                n52VarL1115.d.g(zrwVarK11111117, -0.5f);
                n52VarL1115.b = -((float) (dSin9 * d18));
                xciVar2.c(n52VarL1115);
                n52 n52VarL1116 = xciVar2.l();
                float fCos9 = (float) (Math.cos(d17) * d18);
                n52VarL1116.d.g(zrwVarK11111118, 0.5f);
                n52VarL1116.d.g(zrwVarK111111110, 0.5f);
                n52VarL1116.d.g(zrwVarK11111114, -0.5f);
                n52VarL1116.d.g(zrwVarK11111116, -0.5f);
                n52VarL1116.b = -fCos9;
                xciVar2.c(n52VarL1116);
            }
            this.l = false;
            this.m = false;
        }
        zrwVar = zrwVarK4;
        zrwVar2 = zrwVarK5;
        i15 = i12;
        i16 = i13;
        i17 = i14;
        z6 = false;
        int[] iArr10 = this.u;
        iArr10[0] = i16;
        iArr10[1] = i17;
        if (z6) {
            z7 = false;
        } else {
            z7 = false;
        }
        if (z6) {
            z8 = false;
        } else {
            z8 = false;
        }
        v86Var4 = this.U[0];
        v86Var5 = v86.WRAP_CONTENT;
        if (v86Var4 == v86Var5) {
            z9 = false;
        } else {
            z9 = false;
        }
        if (z9) {
            i9 = 0;
        }
        j76Var2 = this.Q;
        boolean z11111 = !j76Var2.h();
        boolean z11112 = zArr4[0];
        boolean z11113 = zArr4[1];
        if (this.p != 2) {
            j76Var3 = j76Var;
            zrwVar3 = zrwVarK;
            zrwVar4 = zrwVarK2;
            v86Var6 = v86Var5;
            r19 = r12;
            r3 = i7;
            r4 = i6;
            i18 = i16;
        } else {
            j76Var3 = j76Var;
            zrwVar3 = zrwVarK;
            zrwVar4 = zrwVarK2;
            v86Var6 = v86Var5;
            r19 = r12;
            r3 = i7;
            r4 = i6;
            i18 = i16;
        }
        if (z) {
            zrwVar5 = r32;
            zrwVar6 = zrwVar;
            zrwVar7 = zrwVar2;
            i19 = 0;
            i20 = 8;
            i21 = 1;
            i22 = 1;
        } else {
            zrwVar5 = r32;
            zrwVar6 = zrwVar;
            zrwVar7 = zrwVar2;
            i19 = 0;
            i20 = 8;
            i21 = 1;
            i22 = 1;
        }
        if (this.q == 2) {
            i22 = i19;
        }
        if (i22 != 0) {
            zrwVar8 = zrwVar5;
        } else {
            zrwVar8 = zrwVar5;
        }
        if (z6) {
            i23 = this.B;
            f2 = this.C;
            if (i23 == 1) {
                n52 n52VarL1117 = xciVar2.l();
                n52VarL1117.d.g(zrwVar6, -1.0f);
                n52VarL1117.d.g(zrwVar8, 1.0f);
                n52VarL1117.d.g(zrwVar4, f2);
                n52VarL1117.d.g(zrwVar3, -f2);
                xciVar2.c(n52VarL1117);
            } else {
                n52 n52VarL1118 = xciVar2.l();
                n52VarL1118.d.g(zrwVar4, -1.0f);
                n52VarL1118.d.g(zrwVar3, 1.0f);
                n52VarL1118.d.g(zrwVar6, f2);
                n52VarL1118.d.g(zrwVar8, -f2);
                xciVar2.c(n52VarL1118);
            }
        }
        if (j76Var2.h()) {
            w86 w86Var18 = j76Var2.f.d;
            float radians10 = (float) Math.toRadians(this.E + 90.0f);
            int iE10 = j76Var2.e();
            i76 i76Var1117 = i76.LEFT;
            zrw zrwVarK111111112 = xciVar2.k(k(i76Var1117));
            i76 i76Var1118 = i76.TOP;
            zrw zrwVarK111111113 = xciVar2.k(k(i76Var1118));
            i76 i76Var1119 = i76.RIGHT;
            zrw zrwVarK111111114 = xciVar2.k(k(i76Var1119));
            i76 i76Var11110 = i76.BOTTOM;
            zrw zrwVarK111111115 = xciVar2.k(k(i76Var11110));
            zrw zrwVarK111111116 = xciVar2.k(w86Var18.k(i76Var1117));
            zrw zrwVarK111111117 = xciVar2.k(w86Var18.k(i76Var1118));
            zrw zrwVarK111111118 = xciVar2.k(w86Var18.k(i76Var1119));
            zrw zrwVarK111111119 = xciVar2.k(w86Var18.k(i76Var11110));
            n52 n52VarL1119 = xciVar2.l();
            double d19 = radians10;
            double dSin10 = Math.sin(d19);
            double d110 = iE10;
            n52VarL1119.d.g(zrwVarK111111117, 0.5f);
            n52VarL1119.d.g(zrwVarK111111119, 0.5f);
            n52VarL1119.d.g(zrwVarK111111113, -0.5f);
            n52VarL1119.d.g(zrwVarK111111115, -0.5f);
            n52VarL1119.b = -((float) (dSin10 * d110));
            xciVar2.c(n52VarL1119);
            n52 n52VarL11110 = xciVar2.l();
            float fCos10 = (float) (Math.cos(d19) * d110);
            n52VarL11110.d.g(zrwVarK111111116, 0.5f);
            n52VarL11110.d.g(zrwVarK111111118, 0.5f);
            n52VarL11110.d.g(zrwVarK111111112, -0.5f);
            n52VarL11110.d.g(zrwVarK111111114, -0.5f);
            n52VarL11110.b = -fCos10;
            xciVar2.c(n52VarL11110);
        }
        this.l = false;
        this.m = false;
    }

    public boolean d() {
        return this.i0 != 8;
    }

    /* JADX WARN: Code duplicated, block: B:221:0x03c1  */
    /* JADX WARN: Code duplicated, block: B:223:0x03c5  */
    /* JADX WARN: Code duplicated, block: B:230:0x03d9  */
    /* JADX WARN: Code duplicated, block: B:232:0x03ff  */
    /* JADX WARN: Code duplicated, block: B:241:0x041c  */
    /* JADX WARN: Code duplicated, block: B:258:0x044f  */
    /* JADX WARN: Code duplicated, block: B:260:0x0455  */
    /* JADX WARN: Code duplicated, block: B:271:0x046a  */
    /* JADX WARN: Code duplicated, block: B:276:0x0474  */
    /* JADX WARN: Code duplicated, block: B:278:0x0478  */
    /* JADX WARN: Code duplicated, block: B:279:0x047a  */
    /* JADX WARN: Code duplicated, block: B:282:0x0482  */
    /* JADX WARN: Code duplicated, block: B:288:0x0490 A[PHI: r0
  0x0490: PHI (r0v16 int) = (r0v15 int), (r0v20 int), (r0v20 int), (r0v20 int) binds: [B:281:0x0480, B:283:0x0486, B:284:0x0488, B:286:0x048c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:291:0x04a2 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:292:0x04a4  */
    /* JADX WARN: Code duplicated, block: B:293:0x04a9  */
    /* JADX WARN: Code duplicated, block: B:295:0x04ac  */
    /* JADX WARN: Code duplicated, block: B:304:0x04c3  */
    /* JADX WARN: Code duplicated, block: B:338:0x0520  */
    public final void e(xci xciVar, boolean z, boolean z2, boolean z3, boolean z4, zrw zrwVar, zrw zrwVar2, v86 v86Var, boolean z5, j76 j76Var, j76 j76Var2, int i, int i2, int i3, int i4, float f, boolean z6, boolean z7, boolean z8, boolean z9, boolean z10, int i5, int i6, int i7, int i8, float f2, boolean z11) {
        int iMin;
        int i9;
        int i10;
        boolean z12;
        zrw zrwVarK;
        zrw zrwVarK2;
        j76 j76Var3;
        zrw zrwVar3;
        int i11;
        int i12;
        boolean z13;
        boolean z14;
        boolean z15;
        boolean z16;
        w86 w86Var;
        boolean z17;
        int iMin2;
        boolean z18;
        int i13;
        int iE;
        int i14;
        int i15;
        HashSet hashSet;
        boolean z19;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        boolean z20;
        boolean z21;
        int i22;
        xciVar = xciVar;
        int i23 = i7;
        int i24 = i8;
        zrw zrwVarK3 = xciVar.k(j76Var);
        zrw zrwVarK4 = xciVar.k(j76Var2);
        zrw zrwVarK5 = xciVar.k(j76Var.f);
        zrw zrwVarK6 = xciVar.k(j76Var2.f);
        boolean zH = j76Var.h();
        boolean zH2 = j76Var2.h();
        boolean zH3 = this.Q.h();
        int i25 = zH2 ? (zH ? 1 : 0) + 1 : zH ? 1 : 0;
        if (zH3) {
            i25++;
        }
        int i26 = i25;
        int i27 = z6 ? 3 : i5;
        int iOrdinal = v86Var.ordinal();
        boolean z22 = (iOrdinal == 0 || iOrdinal == 1 || iOrdinal != 2 || i27 == 4) ? false : true;
        int i28 = this.h;
        if (i28 != -1 && z) {
            this.h = -1;
            i2 = i28;
            z22 = false;
        }
        int i29 = this.i;
        if (i29 == -1 || z) {
            i29 = i2;
        } else {
            this.i = -1;
            z22 = false;
        }
        int i30 = i29;
        if (this.i0 == 8) {
            z22 = false;
            iMin = 0;
        } else {
            iMin = i30;
        }
        if (z11) {
            if (!zH && !zH2 && !zH3) {
                xciVar.d(zrwVarK3, i);
            } else if (zH && !zH2) {
                i9 = 8;
                xciVar.e(zrwVarK3, zrwVarK5, j76Var.e(), 8);
            }
            i9 = 8;
        } else {
            i9 = 8;
        }
        if (z22 != 0) {
            if (i26 == 2 || z6 || !(i27 == 1 || i27 == 0)) {
                if (i23 == -2) {
                    i23 = iMin;
                }
                if (i24 == -2) {
                    i24 = iMin;
                }
                if (iMin > 0 && i27 != 1) {
                    iMin = 0;
                }
                if (i23 > 0) {
                    xciVar.f(zrwVarK4, zrwVarK3, i23, 8);
                    iMin = Math.max(iMin, i23);
                }
                if (i24 > 0) {
                    if (!z2 || i27 != 1) {
                        xciVar.g(zrwVarK4, zrwVarK3, i24, 8);
                    }
                    iMin = Math.min(iMin, i24);
                }
                if (i27 == 1) {
                    if (z2) {
                        xciVar.e(zrwVarK4, zrwVarK3, iMin, 8);
                    } else if (z8) {
                        xciVar.e(zrwVarK4, zrwVarK3, iMin, 5);
                        xciVar.g(zrwVarK4, zrwVarK3, iMin, 8);
                    } else {
                        xciVar.e(zrwVarK4, zrwVarK3, iMin, 5);
                        xciVar.g(zrwVarK4, zrwVarK3, iMin, 8);
                    }
                } else if (i27 == 2) {
                    i76 i76Var = j76Var.e;
                    i76 i76Var2 = i76.TOP;
                    if (i76Var == i76Var2 || i76Var == i76.BOTTOM) {
                        zrwVarK = xciVar.k(this.V.k(i76Var2));
                        zrwVarK2 = xciVar.k(this.V.k(i76.BOTTOM));
                    } else {
                        zrwVarK = xciVar.k(this.V.k(i76.LEFT));
                        zrwVarK2 = xciVar.k(this.V.k(i76.RIGHT));
                    }
                    n52 n52VarL = xciVar.l();
                    int i31 = i23;
                    n52VarL.d.g(zrwVarK4, -1.0f);
                    n52VarL.d.g(zrwVarK3, 1.0f);
                    n52VarL.d.g(zrwVarK2, f2);
                    n52VarL.d.g(zrwVarK, -f2);
                    xciVar.c(n52VarL);
                    if (z2) {
                        z22 = false;
                    }
                    z12 = z4;
                    i10 = i31;
                } else {
                    i10 = i23;
                    z12 = true;
                }
            } else {
                int iMax = Math.max(i23, iMin);
                if (i24 > 0) {
                    iMax = Math.min(i24, iMax);
                }
                xciVar.e(zrwVarK4, zrwVarK3, iMax, 8);
                z12 = z4;
                i10 = i23;
                z22 = false;
            }
            if (z11 || z8) {
                boolean z23 = z12;
                if (i26 >= 2 && z2 && z23) {
                    xciVar.f(zrwVarK3, zrwVar, 0, 8);
                    j76 j76Var4 = this.N;
                    boolean z24 = z || j76Var4.f == null;
                    if (!z && (j76Var3 = j76Var4.f) != null) {
                        w86 w86Var2 = j76Var3.d;
                        if (w86Var2.Y != 0.0f) {
                            v86[] v86VarArr = w86Var2.U;
                            v86 v86Var2 = v86VarArr[0];
                            v86 v86Var3 = v86.MATCH_CONSTRAINT;
                            if (v86Var2 == v86Var3 && v86VarArr[1] == v86Var3) {
                                z24 = true;
                            } else {
                                z24 = false;
                            }
                        } else {
                            z24 = false;
                        }
                    }
                    if (z24) {
                        xciVar.f(zrwVar2, zrwVarK4, 0, 8);
                        return;
                    }
                    return;
                }
                return;
            }
            if (zH || zH2 || zH3) {
                if (zH && !zH2) {
                    j76Var2 = j76Var2;
                    zrwVarK4 = zrwVarK4;
                    z12 = z12;
                    zrwVar3 = zrwVarK6;
                    z17 = z2;
                    i22 = (z2 && (j76Var.f.d instanceof o13)) ? 8 : 5;
                } else if (zH || !zH2) {
                    zrwVar3 = zrwVarK6;
                    if (zH && zH2) {
                        w86 w86Var3 = j76Var.f.d;
                        w86 w86Var4 = j76Var2.f.d;
                        z12 = z12;
                        w86 w86Var5 = this.V;
                        int i32 = 6;
                        if (z22) {
                            if (i27 == 0) {
                                if (i24 != 0 || i10 != 0) {
                                    i20 = 5;
                                    i21 = 5;
                                    z20 = true;
                                    z21 = false;
                                    z14 = true;
                                } else if (zrwVarK5.g && zrwVar3.g) {
                                    xciVar.e(zrwVarK3, zrwVarK5, j76Var.e(), 8);
                                    xciVar.e(zrwVarK4, zrwVar3, -j76Var2.e(), 8);
                                    return;
                                } else {
                                    i20 = 8;
                                    i21 = 8;
                                    z20 = false;
                                    z21 = true;
                                    z14 = false;
                                }
                                if ((w86Var3 instanceof o13) || (w86Var4 instanceof o13)) {
                                    i11 = i20;
                                    zrwVarK5 = zrwVarK5;
                                    xciVar = xciVar;
                                    i27 = i27;
                                    zrwVarK3 = zrwVarK3;
                                    zrwVarK4 = zrwVarK4;
                                    i32 = 6;
                                    z15 = z21;
                                    zrwVar2 = zrwVar2;
                                    z13 = z20;
                                    i12 = 4;
                                } else {
                                    i11 = i20;
                                    zrwVarK5 = zrwVarK5;
                                    xciVar = xciVar;
                                    zrwVarK3 = zrwVarK3;
                                    zrwVarK4 = zrwVarK4;
                                    i32 = 6;
                                    z15 = z21;
                                    z13 = z20;
                                    i12 = i21;
                                    i27 = i27;
                                    zrwVar2 = zrwVar2;
                                }
                            } else {
                                if (i27 == 2) {
                                    if ((w86Var3 instanceof o13) || (w86Var4 instanceof o13)) {
                                        i11 = 5;
                                    } else {
                                        xciVar = xciVar;
                                        i27 = i27;
                                        zrwVarK3 = zrwVarK3;
                                        zrwVarK4 = zrwVarK4;
                                        zrwVarK5 = zrwVarK5;
                                        i32 = 6;
                                        i11 = 5;
                                        i12 = 5;
                                    }
                                    z13 = true;
                                    z14 = true;
                                    z15 = false;
                                    zrwVar2 = zrwVar2;
                                } else if (i27 == 1) {
                                    i11 = 8;
                                } else if (i27 == 3) {
                                    i27 = i27;
                                    if (this.B == -1) {
                                        if (z9) {
                                            xciVar = xciVar;
                                            zrwVar2 = zrwVar2;
                                            zrwVarK3 = zrwVarK3;
                                            zrwVarK4 = zrwVarK4;
                                            zrwVarK5 = zrwVarK5;
                                            i32 = z2 ? 5 : 4;
                                        } else {
                                            xciVar = xciVar;
                                            zrwVar2 = zrwVar2;
                                            zrwVarK3 = zrwVarK3;
                                            zrwVarK4 = zrwVarK4;
                                            zrwVarK5 = zrwVarK5;
                                            i32 = 8;
                                        }
                                        i11 = 8;
                                    } else {
                                        if (z6) {
                                            if (i6 == 2 || i6 == 1) {
                                                i18 = 5;
                                                i19 = 4;
                                            } else {
                                                i18 = 8;
                                                i19 = 5;
                                            }
                                            i12 = i19;
                                            z13 = true;
                                            z14 = true;
                                            z15 = true;
                                        } else {
                                            if (i24 > 0) {
                                                xciVar = xciVar;
                                                zrwVar2 = zrwVar2;
                                                zrwVarK3 = zrwVarK3;
                                                zrwVarK4 = zrwVarK4;
                                                zrwVarK5 = zrwVarK5;
                                                i32 = 6;
                                                i11 = 5;
                                            } else if (i24 != 0 || i10 != 0) {
                                                xciVar = xciVar;
                                                zrwVar2 = zrwVar2;
                                                zrwVarK3 = zrwVarK3;
                                                zrwVarK4 = zrwVarK4;
                                                zrwVarK5 = zrwVarK5;
                                                i32 = 6;
                                                i11 = 5;
                                                i12 = 4;
                                            } else if (z9) {
                                                i18 = (w86Var3 == w86Var5 || w86Var4 == w86Var5) ? 5 : 4;
                                                i12 = 4;
                                                z13 = true;
                                                z14 = true;
                                                z15 = true;
                                            } else {
                                                xciVar = xciVar;
                                                zrwVar2 = zrwVar2;
                                                zrwVarK3 = zrwVarK3;
                                                zrwVarK4 = zrwVarK4;
                                                zrwVarK5 = zrwVarK5;
                                                i32 = 6;
                                                i11 = 5;
                                                i12 = 8;
                                            }
                                            z13 = true;
                                            z14 = true;
                                            z15 = true;
                                        }
                                        i11 = i18;
                                        xciVar = xciVar;
                                    }
                                    i12 = 5;
                                    z13 = true;
                                    z14 = true;
                                    z15 = true;
                                } else {
                                    i11 = 5;
                                    i12 = 4;
                                    z13 = false;
                                    z14 = false;
                                }
                                i12 = 4;
                                z13 = true;
                                z14 = true;
                                z15 = false;
                                zrwVar2 = zrwVar2;
                            }
                            if (z14 || zrwVarK5 != zrwVar3 || w86Var3 == w86Var5) {
                                z16 = true;
                            } else {
                                z14 = false;
                                z16 = false;
                            }
                            if (z13) {
                                if (z22 && !z7 && !z9 && zrwVarK5 == zrwVar && zrwVar3 == zrwVar2) {
                                    i17 = 8;
                                    z17 = false;
                                    i16 = 8;
                                    z19 = false;
                                } else {
                                    z17 = z2;
                                    z19 = z16;
                                    i16 = i11;
                                    i17 = i32;
                                }
                                zrw zrwVar4 = zrwVarK5;
                                w86Var = w86Var4;
                                xciVar.b(zrwVarK3, zrwVar4, j76Var.e(), f, zrwVar3, zrwVarK4, j76Var2.e(), i17);
                                zrwVarK5 = zrwVar4;
                                i11 = i16;
                                z16 = z19;
                            } else {
                                w86Var = w86Var4;
                                z17 = z2;
                            }
                            if (this.i0 != 8 && ((hashSet = j76Var2.a) == null || hashSet.size() <= 0)) {
                                return;
                            }
                            if (z14) {
                                if (z17 && zrwVarK5 != zrwVar3 && !z22 && ((w86Var3 instanceof o13) || (w86Var instanceof o13))) {
                                    i11 = 6;
                                }
                                xciVar.f(zrwVarK3, zrwVarK5, j76Var.e(), i11);
                                xciVar.g(zrwVarK4, zrwVar3, -j76Var2.e(), i11);
                            }
                            if (z17 || !z10 || (w86Var3 instanceof o13) || (w86Var instanceof o13) || w86Var == w86Var5) {
                                iMin2 = i12;
                                z18 = z16;
                            } else {
                                iMin2 = 6;
                                i11 = 6;
                                z18 = true;
                            }
                            if (z18) {
                                if (z15 && (!z9 || z3)) {
                                    if (w86Var3 != w86Var5 && w86Var != w86Var5) {
                                        i32 = iMin2;
                                    }
                                    if ((w86Var3 instanceof ldf) || (w86Var instanceof ldf)) {
                                        i32 = 5;
                                    }
                                    if ((w86Var3 instanceof o13) || (w86Var instanceof o13)) {
                                        i32 = 5;
                                    }
                                    if (z9) {
                                        i15 = 5;
                                    } else {
                                        i15 = i32;
                                    }
                                    iMin2 = Math.max(i15, iMin2);
                                }
                                if (z17) {
                                    iMin2 = Math.min(i11, iMin2);
                                    if (z6 || z9 || !(w86Var3 == w86Var5 || w86Var == w86Var5)) {
                                        i14 = iMin2;
                                    } else {
                                        i14 = 4;
                                    }
                                } else {
                                    i14 = iMin2;
                                }
                                xciVar.e(zrwVarK3, zrwVarK5, j76Var.e(), i14);
                                xciVar.e(zrwVarK4, zrwVar3, -j76Var2.e(), i14);
                            }
                            if (z17) {
                                if (zrwVar == zrwVarK5) {
                                    iE = j76Var.e();
                                } else {
                                    iE = 0;
                                }
                                if (zrwVarK5 != zrwVar) {
                                    xciVar.f(zrwVarK3, zrwVar, iE, 5);
                                }
                            }
                            if (z17 || !z22 || i3 != 0 || i10 != 0) {
                                i13 = 5;
                            } else if (z22 && i27 == 3) {
                                xciVar.f(zrwVarK4, zrwVarK3, 0, 8);
                                i13 = 5;
                            } else {
                                i13 = 5;
                                xciVar.f(zrwVarK4, zrwVarK3, 0, 5);
                            }
                        } else {
                            if (zrwVarK5.g && zrwVar3.g) {
                                xciVar.b(zrwVarK3, zrwVarK5, j76Var.e(), f, zrwVar3, zrwVarK4, j76Var2.e(), 8);
                                if (z2 && z12) {
                                    int iE2 = j76Var2.f != null ? j76Var2.e() : 0;
                                    if (zrwVar3 != zrwVar2) {
                                        xciVar.f(zrwVar2, zrwVarK4, iE2, 5);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            }
                            i11 = 5;
                            i12 = 4;
                            z13 = true;
                            z14 = true;
                        }
                        z15 = false;
                        if (z14) {
                            z16 = true;
                        } else {
                            z16 = true;
                        }
                        if (z13) {
                            if (z22) {
                                z17 = z2;
                                z19 = z16;
                                i16 = i11;
                                i17 = i32;
                            } else {
                                z17 = z2;
                                z19 = z16;
                                i16 = i11;
                                i17 = i32;
                            }
                            zrw zrwVar5 = zrwVarK5;
                            w86Var = w86Var4;
                            xciVar.b(zrwVarK3, zrwVar5, j76Var.e(), f, zrwVar3, zrwVarK4, j76Var2.e(), i17);
                            zrwVarK5 = zrwVar5;
                            i11 = i16;
                            z16 = z19;
                        } else {
                            w86Var = w86Var4;
                            z17 = z2;
                        }
                        if (this.i0 != 8) {
                        }
                        if (z14) {
                            if (z17) {
                                i11 = 6;
                            }
                            xciVar.f(zrwVarK3, zrwVarK5, j76Var.e(), i11);
                            xciVar.g(zrwVarK4, zrwVar3, -j76Var2.e(), i11);
                        }
                        if (z17) {
                            iMin2 = i12;
                            z18 = z16;
                        } else {
                            iMin2 = i12;
                            z18 = z16;
                        }
                        if (z18) {
                            if (z15) {
                                if (w86Var3 != w86Var5) {
                                    i32 = iMin2;
                                }
                                if (w86Var3 instanceof ldf) {
                                    i32 = 5;
                                } else {
                                    i32 = 5;
                                }
                                if (w86Var3 instanceof o13) {
                                    i32 = 5;
                                } else {
                                    i32 = 5;
                                }
                                if (z9) {
                                    i15 = 5;
                                } else {
                                    i15 = i32;
                                }
                                iMin2 = Math.max(i15, iMin2);
                            }
                            if (z17) {
                                iMin2 = Math.min(i11, iMin2);
                                if (z6) {
                                    i14 = iMin2;
                                } else {
                                    i14 = iMin2;
                                }
                            } else {
                                i14 = iMin2;
                            }
                            xciVar.e(zrwVarK3, zrwVarK5, j76Var.e(), i14);
                            xciVar.e(zrwVarK4, zrwVar3, -j76Var2.e(), i14);
                        }
                        if (z17) {
                            if (zrwVar == zrwVarK5) {
                                iE = j76Var.e();
                            } else {
                                iE = 0;
                            }
                            if (zrwVarK5 != zrwVar) {
                                xciVar.f(zrwVarK3, zrwVar, iE, 5);
                            }
                        }
                        if (z17) {
                            i13 = 5;
                        } else {
                            i13 = 5;
                        }
                    }
                    i22 = i13;
                } else {
                    zrwVar3 = zrwVarK6;
                    xciVar.e(zrwVarK4, zrwVar3, -j76Var2.e(), 8);
                    if (z2) {
                        xciVar.f(zrwVarK3, zrwVar, 0, 5);
                        j76Var2 = j76Var2;
                        i13 = 5;
                        zrwVarK4 = zrwVarK4;
                        z12 = z12;
                    }
                    z17 = z2;
                    i22 = i13;
                }
                if (z17 || !z12) {
                    return;
                }
                int iE3 = j76Var2.f != null ? j76Var2.e() : 0;
                if (zrwVar3 != zrwVar2) {
                    xciVar.f(zrwVar2, zrwVarK4, iE3, i22);
                    return;
                }
                return;
            }
            zrwVar3 = zrwVarK6;
            i13 = 5;
            z17 = z2;
            i22 = i13;
            if (z17) {
                return;
            } else {
                return;
            }
        }
        if (z5) {
            xciVar.e(zrwVarK4, zrwVarK3, 0, 3);
            if (i3 > 0) {
                xciVar.f(zrwVarK4, zrwVarK3, i3, i9);
            }
            if (i4 < Integer.MAX_VALUE) {
                xciVar.g(zrwVarK4, zrwVarK3, i4, i9);
            }
        } else {
            xciVar.e(zrwVarK4, zrwVarK3, iMin, i9);
        }
        z12 = z4;
        i10 = i23;
        if (z11) {
        }
        boolean z25 = z12;
        if (i26 >= 2) {
        }
    }

    public final void f(i76 i76Var, w86 w86Var, i76 i76Var2, int i) {
        i76 i76Var3;
        i76 i76Var4;
        boolean z;
        i76 i76Var5 = i76.CENTER;
        if (i76Var == i76Var5) {
            if (i76Var2 != i76Var5) {
                i76 i76Var6 = i76.LEFT;
                if (i76Var2 == i76Var6 || i76Var2 == i76.RIGHT) {
                    f(i76Var6, w86Var, i76Var2, 0);
                    f(i76.RIGHT, w86Var, i76Var2, 0);
                    k(i76Var5).a(w86Var.k(i76Var2), 0);
                    return;
                }
                i76 i76Var7 = i76.TOP;
                if (i76Var2 == i76Var7 || i76Var2 == i76.BOTTOM) {
                    f(i76Var7, w86Var, i76Var2, 0);
                    f(i76.BOTTOM, w86Var, i76Var2, 0);
                    k(i76Var5).a(w86Var.k(i76Var2), 0);
                    return;
                }
                return;
            }
            i76 i76Var8 = i76.LEFT;
            j76 j76VarK = k(i76Var8);
            i76 i76Var9 = i76.RIGHT;
            j76 j76VarK2 = k(i76Var9);
            i76 i76Var10 = i76.TOP;
            j76 j76VarK3 = k(i76Var10);
            i76 i76Var11 = i76.BOTTOM;
            j76 j76VarK4 = k(i76Var11);
            boolean z2 = true;
            if ((j76VarK == null || !j76VarK.h()) && (j76VarK2 == null || !j76VarK2.h())) {
                f(i76Var8, w86Var, i76Var8, 0);
                f(i76Var9, w86Var, i76Var9, 0);
                z = true;
            } else {
                z = false;
            }
            if ((j76VarK3 == null || !j76VarK3.h()) && (j76VarK4 == null || !j76VarK4.h())) {
                f(i76Var10, w86Var, i76Var10, 0);
                f(i76Var11, w86Var, i76Var11, 0);
            } else {
                z2 = false;
            }
            if (z && z2) {
                k(i76Var5).a(w86Var.k(i76Var5), 0);
                return;
            }
            if (z) {
                i76 i76Var12 = i76.CENTER_X;
                k(i76Var12).a(w86Var.k(i76Var12), 0);
                return;
            } else {
                if (z2) {
                    i76 i76Var13 = i76.CENTER_Y;
                    k(i76Var13).a(w86Var.k(i76Var13), 0);
                    return;
                }
                return;
            }
        }
        i76 i76Var14 = i76.CENTER_X;
        if (i76Var == i76Var14 && (i76Var2 == (i76Var4 = i76.LEFT) || i76Var2 == i76.RIGHT)) {
            j76 j76VarK5 = k(i76Var4);
            j76 j76VarK6 = w86Var.k(i76Var2);
            j76 j76VarK7 = k(i76.RIGHT);
            j76VarK5.a(j76VarK6, 0);
            j76VarK7.a(j76VarK6, 0);
            k(i76Var14).a(j76VarK6, 0);
            return;
        }
        i76 i76Var15 = i76.CENTER_Y;
        if (i76Var == i76Var15 && (i76Var2 == (i76Var3 = i76.TOP) || i76Var2 == i76.BOTTOM)) {
            j76 j76VarK8 = w86Var.k(i76Var2);
            k(i76Var3).a(j76VarK8, 0);
            k(i76.BOTTOM).a(j76VarK8, 0);
            k(i76Var15).a(j76VarK8, 0);
            return;
        }
        if (i76Var == i76Var14 && i76Var2 == i76Var14) {
            i76 i76Var16 = i76.LEFT;
            k(i76Var16).a(w86Var.k(i76Var16), 0);
            i76 i76Var17 = i76.RIGHT;
            k(i76Var17).a(w86Var.k(i76Var17), 0);
            k(i76Var14).a(w86Var.k(i76Var2), 0);
            return;
        }
        if (i76Var == i76Var15 && i76Var2 == i76Var15) {
            i76 i76Var18 = i76.TOP;
            k(i76Var18).a(w86Var.k(i76Var18), 0);
            i76 i76Var19 = i76.BOTTOM;
            k(i76Var19).a(w86Var.k(i76Var19), 0);
            k(i76Var15).a(w86Var.k(i76Var2), 0);
            return;
        }
        j76 j76VarK9 = k(i76Var);
        j76 j76VarK10 = w86Var.k(i76Var2);
        if (j76VarK9.i(j76VarK10)) {
            i76 i76Var20 = i76.BASELINE;
            if (i76Var == i76Var20) {
                j76 j76VarK11 = k(i76.TOP);
                j76 j76VarK12 = k(i76.BOTTOM);
                if (j76VarK11 != null) {
                    j76VarK11.j();
                }
                if (j76VarK12 != null) {
                    j76VarK12.j();
                }
            } else if (i76Var == i76.TOP || i76Var == i76.BOTTOM) {
                j76 j76VarK13 = k(i76Var20);
                if (j76VarK13 != null) {
                    j76VarK13.j();
                }
                j76 j76VarK14 = k(i76Var5);
                if (j76VarK14.f != j76VarK10) {
                    j76VarK14.j();
                }
                j76 j76VarF = k(i76Var).f();
                j76 j76VarK15 = k(i76Var15);
                if (j76VarK15.h()) {
                    j76VarF.j();
                    j76VarK15.j();
                }
            } else if (i76Var == i76.LEFT || i76Var == i76.RIGHT) {
                j76 j76VarK16 = k(i76Var5);
                if (j76VarK16.f != j76VarK10) {
                    j76VarK16.j();
                }
                j76 j76VarF2 = k(i76Var).f();
                j76 j76VarK17 = k(i76Var14);
                if (j76VarK17.h()) {
                    j76VarF2.j();
                    j76VarK17.j();
                }
            }
            j76VarK9.a(j76VarK10, i);
        }
    }

    public final void g(j76 j76Var, j76 j76Var2, int i) {
        if (j76Var.d == this) {
            f(j76Var.e, j76Var2.d, j76Var2.e, i);
        }
    }

    public void h(w86 w86Var, HashMap map) {
        this.p = w86Var.p;
        this.q = w86Var.q;
        this.s = w86Var.s;
        this.t = w86Var.t;
        int[] iArr = w86Var.u;
        int i = iArr[0];
        int[] iArr2 = this.u;
        iArr2[0] = i;
        iArr2[1] = iArr[1];
        this.v = w86Var.v;
        this.w = w86Var.w;
        this.y = w86Var.y;
        this.z = w86Var.z;
        this.A = w86Var.A;
        this.B = w86Var.B;
        this.C = w86Var.C;
        int[] iArr3 = w86Var.D;
        this.D = Arrays.copyOf(iArr3, iArr3.length);
        this.E = w86Var.E;
        this.F = w86Var.F;
        this.J.j();
        this.K.j();
        this.L.j();
        this.M.j();
        this.N.j();
        this.O.j();
        this.P.j();
        this.Q.j();
        this.U = (v86[]) Arrays.copyOf(this.U, 2);
        this.V = this.V == null ? null : (w86) map.get(w86Var.V);
        this.W = w86Var.W;
        this.X = w86Var.X;
        this.Y = w86Var.Y;
        this.Z = w86Var.Z;
        this.a0 = w86Var.a0;
        this.b0 = w86Var.b0;
        this.c0 = w86Var.c0;
        this.d0 = w86Var.d0;
        this.e0 = w86Var.e0;
        this.f0 = w86Var.f0;
        this.g0 = w86Var.g0;
        this.h0 = w86Var.h0;
        this.i0 = w86Var.i0;
        this.j0 = w86Var.j0;
        this.k0 = w86Var.k0;
        this.l0 = w86Var.l0;
        this.m0 = w86Var.m0;
        float[] fArr = w86Var.n0;
        float f = fArr[0];
        float[] fArr2 = this.n0;
        fArr2[0] = f;
        fArr2[1] = fArr[1];
        w86[] w86VarArr = w86Var.o0;
        w86 w86Var2 = w86VarArr[0];
        w86[] w86VarArr2 = this.o0;
        w86VarArr2[0] = w86Var2;
        w86VarArr2[1] = w86VarArr[1];
        w86[] w86VarArr3 = w86Var.p0;
        w86 w86Var3 = w86VarArr3[0];
        w86[] w86VarArr4 = this.p0;
        w86VarArr4[0] = w86Var3;
        w86VarArr4[1] = w86VarArr3[1];
        w86 w86Var4 = w86Var.q0;
        this.q0 = w86Var4 == null ? null : (w86) map.get(w86Var4);
        w86 w86Var5 = w86Var.r0;
        this.r0 = w86Var5 != null ? (w86) map.get(w86Var5) : null;
    }

    public final void i(xci xciVar) {
        xciVar.k(this.J);
        xciVar.k(this.K);
        xciVar.k(this.L);
        xciVar.k(this.M);
        if (this.c0 > 0) {
            xciVar.k(this.N);
        }
    }

    public final void j() {
        if (this.d == null) {
            y0g y0gVar = new y0g(this);
            y0gVar.h.e = t39.LEFT;
            y0gVar.i.e = t39.RIGHT;
            y0gVar.f = 0;
            this.d = y0gVar;
        }
        if (this.e == null) {
            fg20 fg20Var = new fg20(this);
            u39 u39Var = new u39(fg20Var);
            fg20Var.k = u39Var;
            fg20Var.l = null;
            fg20Var.h.e = t39.TOP;
            fg20Var.i.e = t39.BOTTOM;
            u39Var.e = t39.BASELINE;
            fg20Var.f = 1;
            this.e = fg20Var;
        }
    }

    public j76 k(i76 i76Var) {
        switch (u86.a[i76Var.ordinal()]) {
            case 1:
                return this.J;
            case 2:
                return this.K;
            case 3:
                return this.L;
            case 4:
                return this.M;
            case 5:
                return this.N;
            case 6:
                return this.Q;
            case 7:
                return this.O;
            case 8:
                return this.P;
            default:
                k530.h(i76Var.name());
            case 9:
                return null;
        }
    }

    public final v86 l(int i) {
        if (i == 0) {
            return this.U[0];
        }
        if (i == 1) {
            return this.U[1];
        }
        return null;
    }

    public final int m() {
        if (this.i0 == 8) {
            return 0;
        }
        return this.X;
    }

    public final w86 n(int i) {
        j76 j76Var;
        j76 j76Var2;
        if (i != 0) {
            if (i == 1 && (j76Var2 = (j76Var = this.M).f) != null && j76Var2.f == j76Var) {
                return j76Var2.d;
            }
            return null;
        }
        j76 j76Var3 = this.L;
        j76 j76Var4 = j76Var3.f;
        if (j76Var4 == null || j76Var4.f != j76Var3) {
            return null;
        }
        return j76Var4.d;
    }

    public final w86 o(int i) {
        j76 j76Var;
        j76 j76Var2;
        if (i != 0) {
            if (i == 1 && (j76Var2 = (j76Var = this.K).f) != null && j76Var2.f == j76Var) {
                return j76Var2.d;
            }
            return null;
        }
        j76 j76Var3 = this.J;
        j76 j76Var4 = j76Var3.f;
        if (j76Var4 == null || j76Var4.f != j76Var3) {
            return null;
        }
        return j76Var4.d;
    }

    public void p(StringBuilder sb) {
        sb.append("  " + this.k + ":{\n");
        StringBuilder sb2 = new StringBuilder("    actualWidth:");
        sb2.append(this.W);
        sb.append(sb2.toString());
        sb.append("\n");
        sb.append("    actualHeight:" + this.X);
        sb.append("\n");
        sb.append("    actualLeft:" + this.a0);
        sb.append("\n");
        sb.append("    actualTop:" + this.b0);
        sb.append("\n");
        r(sb, "left", this.J);
        r(sb, "top", this.K);
        r(sb, "right", this.L);
        r(sb, "bottom", this.M);
        r(sb, "baseline", this.N);
        r(sb, "centerX", this.O);
        r(sb, "centerY", this.P);
        int i = this.W;
        int i2 = this.d0;
        int i3 = this.D[0];
        int i4 = this.v;
        int i5 = this.s;
        float f = this.x;
        v86 v86Var = this.U[0];
        float[] fArr = this.n0;
        float f2 = fArr[0];
        q(sb, "    width", i, i2, i3, i4, i5, f, v86Var);
        int i6 = this.X;
        int i7 = this.e0;
        int i8 = this.D[1];
        int i9 = this.y;
        int i10 = this.t;
        float f3 = this.A;
        v86 v86Var2 = this.U[1];
        float f4 = fArr[1];
        q(sb, "    height", i6, i7, i8, i9, i10, f3, v86Var2);
        float f5 = this.Y;
        int i11 = this.Z;
        if (f5 != 0.0f) {
            sb.append("    dimensionRatio");
            sb.append(" :  [");
            sb.append(f5);
            sb.append(",");
            sb.append(i11);
            sb.append("");
            sb.append("],\n");
        }
        J(sb, "    horizontalBias", this.f0, 0.5f);
        J(sb, "    verticalBias", this.g0, 0.5f);
        I(this.l0, 0, "    horizontalChainStyle", sb);
        I(this.m0, 0, "    verticalChainStyle", sb);
        sb.append("  }");
    }

    public final int s() {
        if (this.i0 == 8) {
            return 0;
        }
        return this.W;
    }

    public final int t() {
        w86 w86Var = this.V;
        return (w86Var == null || !(w86Var instanceof x86)) ? this.a0 : ((x86) w86Var).B0 + this.a0;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(this.k0 != null ? u.p(new StringBuilder("id: "), this.k0, ServerSentEventKt.SPACE) : "");
        sb.append("(");
        sb.append(this.a0);
        sb.append(", ");
        sb.append(this.b0);
        sb.append(") - (");
        sb.append(this.W);
        sb.append(" x ");
        return d6e.q(sb, ")", this.X);
    }

    public final int u() {
        w86 w86Var = this.V;
        return (w86Var == null || !(w86Var instanceof x86)) ? this.b0 : ((x86) w86Var).C0 + this.b0;
    }

    /* JADX WARN: Code duplicated, block: B:29:0x003a A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:30:0x003b A[RETURN] */
    public final boolean v(int i) {
        if (i == 0) {
            if ((this.J.f != null ? 1 : 0) + (this.L.f != null ? 1 : 0) < 2) {
                return true;
            }
            return false;
        }
        if ((this.K.f != null ? 1 : 0) + (this.M.f != null ? 1 : 0) + (this.N.f != null ? 1 : 0) < 2) {
            return true;
        }
        return false;
    }

    public final boolean w(int i, int i2) {
        j76 j76Var;
        j76 j76Var2;
        j76 j76Var3;
        j76 j76Var4;
        if (i == 0) {
            j76 j76Var5 = this.J;
            j76 j76Var6 = j76Var5.f;
            if (j76Var6 == null || !j76Var6.c || (j76Var4 = (j76Var3 = this.L).f) == null || !j76Var4.c) {
                return false;
            }
            return (j76Var4.d() - j76Var3.e()) - (j76Var5.e() + j76Var5.f.d()) >= i2;
        }
        j76 j76Var7 = this.K;
        j76 j76Var8 = j76Var7.f;
        if (j76Var8 == null || !j76Var8.c || (j76Var2 = (j76Var = this.M).f) == null || !j76Var2.c) {
            return false;
        }
        return (j76Var2.d() - j76Var.e()) - (j76Var7.e() + j76Var7.f.d()) >= i2;
    }

    public final void x(i76 i76Var, w86 w86Var, i76 i76Var2, int i, int i2) {
        k(i76Var).b(w86Var.k(i76Var2), i, i2, true);
    }

    public final boolean y(int i) {
        j76 j76Var;
        j76 j76Var2;
        int i2 = i * 2;
        j76[] j76VarArr = this.R;
        j76 j76Var3 = j76VarArr[i2];
        j76 j76Var4 = j76Var3.f;
        return (j76Var4 == null || j76Var4.f == j76Var3 || (j76Var2 = (j76Var = j76VarArr[i2 + 1]).f) == null || j76Var2.f != j76Var) ? false : true;
    }

    public final boolean z() {
        j76 j76Var = this.J;
        j76 j76Var2 = j76Var.f;
        if (j76Var2 != null && j76Var2.f == j76Var) {
            return true;
        }
        j76 j76Var3 = this.L;
        j76 j76Var4 = j76Var3.f;
        return j76Var4 != null && j76Var4.f == j76Var3;
    }

    public w86(int i, int i2) {
        this.a = false;
        this.d = null;
        this.e = null;
        this.f = new boolean[]{true, true};
        this.g = true;
        this.h = -1;
        this.i = -1;
        this.j = new p230(this);
        this.l = false;
        this.m = false;
        this.n = false;
        this.o = false;
        this.p = -1;
        this.q = -1;
        this.r = 0;
        this.s = 0;
        this.t = 0;
        this.u = new int[2];
        this.v = 0;
        this.w = 0;
        this.x = 1.0f;
        this.y = 0;
        this.z = 0;
        this.A = 1.0f;
        this.B = -1;
        this.C = 1.0f;
        this.D = new int[]{Integer.MAX_VALUE, Integer.MAX_VALUE};
        this.E = Float.NaN;
        this.F = false;
        this.G = false;
        this.H = 0;
        this.I = 0;
        j76 j76Var = new j76(this, i76.LEFT);
        this.J = j76Var;
        j76 j76Var2 = new j76(this, i76.TOP);
        this.K = j76Var2;
        j76 j76Var3 = new j76(this, i76.RIGHT);
        this.L = j76Var3;
        j76 j76Var4 = new j76(this, i76.BOTTOM);
        this.M = j76Var4;
        j76 j76Var5 = new j76(this, i76.BASELINE);
        this.N = j76Var5;
        this.O = new j76(this, i76.CENTER_X);
        this.P = new j76(this, i76.CENTER_Y);
        j76 j76Var6 = new j76(this, i76.CENTER);
        this.Q = j76Var6;
        this.R = new j76[]{j76Var, j76Var3, j76Var2, j76Var4, j76Var5, j76Var6};
        this.S = new ArrayList();
        this.T = new boolean[2];
        v86 v86Var = v86.FIXED;
        this.U = new v86[]{v86Var, v86Var};
        this.V = null;
        this.Y = 0.0f;
        this.Z = -1;
        this.c0 = 0;
        this.f0 = 0.5f;
        this.g0 = 0.5f;
        this.i0 = 0;
        this.j0 = false;
        this.k0 = null;
        this.l0 = 0;
        this.m0 = 0;
        this.n0 = new float[]{-1.0f, -1.0f};
        this.o0 = new w86[]{null, null};
        this.p0 = new w86[]{null, null};
        this.q0 = null;
        this.r0 = null;
        this.s0 = -1;
        this.t0 = -1;
        this.a0 = 0;
        this.b0 = 0;
        this.W = i;
        this.X = i2;
        a();
    }
}
