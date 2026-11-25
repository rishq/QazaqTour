package defpackage;

import io.netty.util.internal.shaded.org.jctools.util.Pow2;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class x86 extends w86 {
    public int B0;
    public int C0;
    public int x0;
    public ArrayList u0 = new ArrayList();
    public rt60 v0 = new rt60(this);
    public c78 w0 = new c78(this);
    public e83 y0 = null;
    public boolean z0 = false;
    public xci A0 = new xci();
    public int D0 = 0;
    public int E0 = 0;
    public ad4[] F0 = new ad4[4];
    public ad4[] G0 = new ad4[4];
    public int H0 = 257;
    public boolean I0 = false;
    public boolean J0 = false;
    public WeakReference K0 = null;
    public WeakReference L0 = null;
    public WeakReference M0 = null;
    public WeakReference N0 = null;
    public HashSet O0 = new HashSet();
    public d83 P0 = new d83();

    public static void c0(w86 w86Var, e83 e83Var, d83 d83Var) {
        int i;
        int i2;
        if (e83Var == null) {
            return;
        }
        int i3 = w86Var.i0;
        int[] iArr = w86Var.u;
        if (i3 == 8 || (w86Var instanceof ldf) || (w86Var instanceof o13)) {
            d83Var.e = 0;
            d83Var.f = 0;
            return;
        }
        v86[] v86VarArr = w86Var.U;
        d83Var.a = v86VarArr[0];
        d83Var.b = v86VarArr[1];
        d83Var.c = w86Var.s();
        d83Var.d = w86Var.m();
        d83Var.i = false;
        d83Var.j = 0;
        v86 v86Var = d83Var.a;
        v86 v86Var2 = v86.MATCH_CONSTRAINT;
        boolean z = v86Var == v86Var2;
        boolean z2 = d83Var.b == v86Var2;
        boolean z3 = z && w86Var.Y > 0.0f;
        boolean z4 = z2 && w86Var.Y > 0.0f;
        if (z && w86Var.v(0) && w86Var.s == 0 && !z3) {
            d83Var.a = v86.WRAP_CONTENT;
            if (z2 && w86Var.t == 0) {
                d83Var.a = v86.FIXED;
            }
            z = false;
        }
        if (z2 && w86Var.v(1) && w86Var.t == 0 && !z4) {
            d83Var.b = v86.WRAP_CONTENT;
            if (z && w86Var.s == 0) {
                d83Var.b = v86.FIXED;
            }
            z2 = false;
        }
        if (w86Var.C()) {
            d83Var.a = v86.FIXED;
            z = false;
        }
        if (w86Var.D()) {
            d83Var.b = v86.FIXED;
            z2 = false;
        }
        if (z3) {
            if (iArr[0] == 4) {
                d83Var.a = v86.FIXED;
            } else if (!z2) {
                v86 v86Var3 = d83Var.b;
                v86 v86Var4 = v86.FIXED;
                if (v86Var3 == v86Var4) {
                    i2 = d83Var.d;
                } else {
                    d83Var.a = v86.WRAP_CONTENT;
                    e83Var.b(w86Var, d83Var);
                    i2 = d83Var.f;
                }
                d83Var.a = v86Var4;
                d83Var.c = (int) (w86Var.Y * i2);
            }
        }
        if (z4) {
            if (iArr[1] == 4) {
                d83Var.b = v86.FIXED;
            } else if (!z) {
                v86 v86Var5 = d83Var.a;
                v86 v86Var6 = v86.FIXED;
                if (v86Var5 == v86Var6) {
                    i = d83Var.c;
                } else {
                    d83Var.b = v86.WRAP_CONTENT;
                    e83Var.b(w86Var, d83Var);
                    i = d83Var.e;
                }
                d83Var.b = v86Var6;
                int i4 = w86Var.Z;
                float f = w86Var.Y;
                if (i4 == -1) {
                    d83Var.d = (int) (i / f);
                } else {
                    d83Var.d = (int) (f * i);
                }
            }
        }
        e83Var.b(w86Var, d83Var);
        w86Var.T(d83Var.e);
        w86Var.O(d83Var.f);
        w86Var.F = d83Var.h;
        w86Var.K(d83Var.g);
        d83Var.j = 0;
    }

    @Override // defpackage.w86
    public final void E() {
        this.A0.t();
        this.B0 = 0;
        this.C0 = 0;
        this.u0.clear();
        super.E();
    }

    @Override // defpackage.w86
    public final void H(rt60 rt60Var) {
        super.H(rt60Var);
        int size = this.u0.size();
        for (int i = 0; i < size; i++) {
            ((w86) this.u0.get(i)).H(rt60Var);
        }
    }

    @Override // defpackage.w86
    public final void U(boolean z, boolean z2) {
        super.U(z, z2);
        int size = this.u0.size();
        for (int i = 0; i < size; i++) {
            ((w86) this.u0.get(i)).U(z, z2);
        }
    }

    public final void W(w86 w86Var) {
        this.u0.add(w86Var);
        w86 w86Var2 = w86Var.V;
        if (w86Var2 != null) {
            ((x86) w86Var2).u0.remove(w86Var);
            w86Var.E();
        }
        w86Var.V = this;
    }

    public final void X(w86 w86Var, int i) {
        if (i == 0) {
            int i2 = this.D0 + 1;
            ad4[] ad4VarArr = this.G0;
            if (i2 >= ad4VarArr.length) {
                ad4VarArr = (ad4[]) Arrays.copyOf(ad4VarArr, ad4VarArr.length * 2);
                this.G0 = ad4VarArr;
            }
            int i3 = this.D0;
            ad4VarArr[i3] = new ad4(w86Var, 0, this.z0);
            this.D0 = i3 + 1;
            return;
        }
        if (i == 1) {
            int i4 = this.E0 + 1;
            ad4[] ad4VarArr2 = this.F0;
            if (i4 >= ad4VarArr2.length) {
                ad4VarArr2 = (ad4[]) Arrays.copyOf(ad4VarArr2, ad4VarArr2.length * 2);
                this.F0 = ad4VarArr2;
            }
            int i5 = this.E0;
            ad4VarArr2[i5] = new ad4(w86Var, 1, this.z0);
            this.E0 = i5 + 1;
        }
    }

    public final void Y(xci xciVar) {
        x86 x86Var;
        xci xciVar2;
        HashSet hashSet = this.O0;
        boolean zD0 = d0(64);
        c(xciVar, zD0);
        int size = this.u0.size();
        boolean z = false;
        for (int i = 0; i < size; i++) {
            w86 w86Var = (w86) this.u0.get(i);
            boolean[] zArr = w86Var.T;
            zArr[0] = false;
            zArr[1] = false;
            if (w86Var instanceof o13) {
                z = true;
            }
        }
        if (z) {
            for (int i2 = 0; i2 < size; i2++) {
                w86 w86Var2 = (w86) this.u0.get(i2);
                if (w86Var2 instanceof o13) {
                    o13 o13Var = (o13) w86Var2;
                    for (int i3 = 0; i3 < o13Var.v0; i3++) {
                        w86 w86Var3 = o13Var.u0[i3];
                        if (o13Var.x0 || w86Var3.d()) {
                            int i4 = o13Var.w0;
                            if (i4 == 0 || i4 == 1) {
                                w86Var3.T[0] = true;
                            } else if (i4 == 2 || i4 == 3) {
                                w86Var3.T[1] = true;
                            }
                        }
                    }
                }
            }
        }
        hashSet.clear();
        for (int i5 = 0; i5 < size; i5++) {
            w86 w86Var4 = (w86) this.u0.get(i5);
            w86Var4.getClass();
            boolean z2 = w86Var4 instanceof po20;
            if (z2 || (w86Var4 instanceof ldf)) {
                if (z2) {
                    hashSet.add(w86Var4);
                } else {
                    w86Var4.c(xciVar, zD0);
                }
            }
        }
        while (hashSet.size() > 0) {
            int size2 = hashSet.size();
            Iterator it = hashSet.iterator();
            while (it.hasNext()) {
                po20 po20Var = (po20) ((w86) it.next());
                for (int i6 = 0; i6 < po20Var.v0; i6++) {
                    if (hashSet.contains(po20Var.u0[i6])) {
                        po20Var.c(xciVar, zD0);
                        hashSet.remove(po20Var);
                        break;
                    }
                }
            }
            if (size2 == hashSet.size()) {
                Iterator it2 = hashSet.iterator();
                while (it2.hasNext()) {
                    ((w86) it2.next()).c(xciVar, zD0);
                }
                hashSet.clear();
            }
        }
        if (xci.q) {
            HashSet<w86> hashSet2 = new HashSet();
            for (int i7 = 0; i7 < size; i7++) {
                w86 w86Var5 = (w86) this.u0.get(i7);
                w86Var5.getClass();
                if (!(w86Var5 instanceof po20) && !(w86Var5 instanceof ldf)) {
                    hashSet2.add(w86Var5);
                }
            }
            x86Var = this;
            xciVar2 = xciVar;
            x86Var.b(this, xciVar2, hashSet2, this.U[0] == v86.WRAP_CONTENT ? 0 : 1, false);
            for (w86 w86Var6 : hashSet2) {
                oo3.B(x86Var, xciVar2, w86Var6);
                w86Var6.c(xciVar2, zD0);
            }
        } else {
            x86Var = this;
            xciVar2 = xciVar;
            for (int i8 = 0; i8 < size; i8++) {
                w86 w86Var7 = (w86) x86Var.u0.get(i8);
                if (w86Var7 instanceof x86) {
                    v86[] v86VarArr = w86Var7.U;
                    v86 v86Var = v86VarArr[0];
                    v86 v86Var2 = v86VarArr[1];
                    v86 v86Var3 = v86.WRAP_CONTENT;
                    if (v86Var == v86Var3) {
                        w86Var7.P(v86.FIXED);
                    }
                    if (v86Var2 == v86Var3) {
                        w86Var7.R(v86.FIXED);
                    }
                    w86Var7.c(xciVar2, zD0);
                    if (v86Var == v86Var3) {
                        w86Var7.P(v86Var);
                    }
                    if (v86Var2 == v86Var3) {
                        w86Var7.R(v86Var2);
                    }
                } else {
                    oo3.B(x86Var, xciVar2, w86Var7);
                    if (!(w86Var7 instanceof po20) && !(w86Var7 instanceof ldf)) {
                        w86Var7.c(xciVar2, zD0);
                    }
                }
            }
        }
        if (x86Var.D0 > 0) {
            cn3.v(x86Var, xciVar2, null, 0);
        }
        if (x86Var.E0 > 0) {
            cn3.v(x86Var, xciVar2, null, 1);
        }
    }

    /* JADX WARN: Code duplicated, block: B:37:0x00ab  */
    public final boolean Z(int i, boolean z) {
        boolean z2;
        v86 v86Var;
        c78 c78Var = this.w0;
        ArrayList<t230> arrayList = (ArrayList) c78Var.f;
        x86 x86Var = (x86) c78Var.d;
        boolean z3 = false;
        v86 v86VarL = x86Var.l(0);
        v86 v86VarL2 = x86Var.l(1);
        int iT = x86Var.t();
        int iU = x86Var.u();
        if (z && (v86VarL == (v86Var = v86.WRAP_CONTENT) || v86VarL2 == v86Var)) {
            for (t230 t230Var : arrayList) {
                if (t230Var.f == i && !t230Var.k()) {
                    z = false;
                    break;
                }
            }
            if (i == 0) {
                if (z && v86VarL == v86.WRAP_CONTENT) {
                    x86Var.P(v86.FIXED);
                    x86Var.T(c78Var.d(x86Var, 0));
                    x86Var.d.e.d(x86Var.s());
                }
            } else if (z && v86VarL2 == v86.WRAP_CONTENT) {
                x86Var.R(v86.FIXED);
                x86Var.O(c78Var.d(x86Var, 1));
                x86Var.e.e.d(x86Var.m());
            }
        }
        v86[] v86VarArr = x86Var.U;
        if (i == 0) {
            v86 v86Var2 = v86VarArr[0];
            if (v86Var2 == v86.FIXED || v86Var2 == v86.MATCH_PARENT) {
                int iS = x86Var.s() + iT;
                x86Var.d.i.d(iS);
                x86Var.d.e.d(iS - iT);
                z2 = true;
            } else {
                z2 = false;
            }
        } else {
            v86 v86Var3 = v86VarArr[1];
            if (v86Var3 == v86.FIXED || v86Var3 == v86.MATCH_PARENT) {
                int iM = x86Var.m() + iU;
                x86Var.e.i.d(iM);
                x86Var.e.e.d(iM - iU);
                z2 = true;
            } else {
                z2 = false;
            }
        }
        c78Var.w();
        for (t230 t230Var2 : arrayList) {
            if (t230Var2.f == i && (t230Var2.b != x86Var || t230Var2.g)) {
                t230Var2.e();
            }
        }
        for (t230 t230Var3 : arrayList) {
            if (t230Var3.f == i && (z2 || t230Var3.b != x86Var)) {
                if (!t230Var3.h.j || !t230Var3.i.j || (!(t230Var3 instanceof cd4) && !t230Var3.e.j)) {
                    x86Var.P(v86VarL);
                    x86Var.R(v86VarL2);
                    return z3;
                }
            }
        }
        z3 = true;
        x86Var.P(v86VarL);
        x86Var.R(v86VarL2);
        return z3;
    }

    /* JADX WARN: Code duplicated, block: B:243:0x03f8  */
    /* JADX WARN: Code duplicated, block: B:245:0x040f  */
    /* JADX WARN: Code duplicated, block: B:249:0x0427  */
    /* JADX WARN: Code duplicated, block: B:252:0x0433  */
    /* JADX WARN: Code duplicated, block: B:254:0x043a A[LOOP:14: B:253:0x0438->B:254:0x043a, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:263:0x0458 A[LOOP:13: B:262:0x0456->B:263:0x0458, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:266:0x048e  */
    /* JADX WARN: Code duplicated, block: B:268:0x0494  */
    /* JADX WARN: Code duplicated, block: B:275:0x04c2  */
    /* JADX WARN: Code duplicated, block: B:278:0x04df  */
    /* JADX WARN: Code duplicated, block: B:279:0x04ec  */
    /* JADX WARN: Code duplicated, block: B:281:0x04ef  */
    /* JADX WARN: Code duplicated, block: B:286:0x0501  */
    /* JADX WARN: Code duplicated, block: B:293:0x052c A[PHI: r11 r13
  0x052c: PHI (r11v7 ??) = (r11v6 ??), (r11v10 ??), (r11v10 ??), (r11v10 ??) binds: [B:280:0x04ed, B:288:0x0512, B:289:0x0514, B:291:0x051a] A[DONT_GENERATE, DONT_INLINE]
  0x052c: PHI (r13v6 boolean) = (r13v5 boolean), (r13v8 boolean), (r13v8 boolean), (r13v8 boolean) binds: [B:280:0x04ed, B:288:0x0512, B:289:0x0514, B:291:0x051a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:295:0x0530  */
    /* JADX WARN: Code duplicated, block: B:296:0x0532  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v10 */
    /* JADX WARN: Type inference failed for: r11v11 */
    /* JADX WARN: Type inference failed for: r11v13 */
    /* JADX WARN: Type inference failed for: r11v14 */
    /* JADX WARN: Type inference failed for: r11v29 */
    /* JADX WARN: Type inference failed for: r11v30 */
    /* JADX WARN: Type inference failed for: r11v31 */
    /* JADX WARN: Type inference failed for: r11v32 */
    /* JADX WARN: Type inference failed for: r11v33 */
    /* JADX WARN: Type inference failed for: r11v34 */
    /* JADX WARN: Type inference failed for: r11v6 */
    /* JADX WARN: Type inference failed for: r11v7 */
    /* JADX WARN: Type inference failed for: r11v8 */
    /* JADX WARN: Type inference failed for: r14v1 */
    /* JADX WARN: Type inference failed for: r14v14 */
    /* JADX WARN: Type inference failed for: r14v15 */
    /* JADX WARN: Type inference failed for: r14v16 */
    /* JADX WARN: Type inference failed for: r14v2 */
    /* JADX WARN: Type inference failed for: r14v3 */
    /* JADX WARN: Type inference failed for: r14v38 */
    /* JADX WARN: Type inference failed for: r14v39 */
    /* JADX WARN: Type inference failed for: r14v4 */
    /* JADX WARN: Type inference failed for: r14v40 */
    /* JADX WARN: Type inference failed for: r14v5 */
    /* JADX WARN: Type inference failed for: r14v6 */
    /* JADX WARN: Type inference failed for: r27v0, types: [w86, x86] */
    /* JADX WARN: Type inference failed for: r8v3 */
    /* JADX WARN: Type inference failed for: r8v4, types: [boolean] */
    /* JADX WARN: Type inference failed for: r8v6 */
    public final void a0() {
        j76 j76Var;
        int i;
        boolean z;
        char c;
        boolean z2;
        ?? r14;
        int i2;
        boolean z3;
        int iMax;
        boolean z4;
        int iMax2;
        ?? r8;
        ?? r11;
        int i3;
        ?? r12;
        ?? r15;
        v86 v86Var;
        v86 v86Var2;
        int i4;
        int iMax3;
        int iMax4;
        int iMax5;
        int iMax6;
        v86 v86Var3;
        boolean zD0;
        int size;
        boolean z5;
        int i5;
        w86 w86Var;
        ?? r16;
        v86 v86Var4;
        int i6;
        j76 j76Var2;
        boolean[] zArr = oo3.h;
        xci xciVar = this.A0;
        this.a0 = 0;
        this.b0 = 0;
        this.I0 = false;
        this.J0 = false;
        int size2 = this.u0.size();
        int iMax7 = Math.max(0, s());
        int iMax8 = Math.max(0, m());
        v86[] v86VarArr = this.U;
        v86 v86Var5 = v86VarArr[1];
        v86 v86Var6 = v86VarArr[0];
        int i7 = this.x0;
        j76 j76Var3 = this.K;
        j76 j76Var4 = this.J;
        if (i7 == 0 && oo3.H(this.H0, 1)) {
            e83 e83Var = this.y0;
            v86[] v86VarArr2 = this.U;
            v86 v86Var7 = v86VarArr2[0];
            v86 v86Var8 = v86VarArr2[1];
            G();
            ArrayList arrayList = this.u0;
            int size3 = arrayList.size();
            for (int i8 = 0; i8 < size3; i8++) {
                ((w86) arrayList.get(i8)).G();
            }
            boolean z6 = this.z0;
            if (v86Var7 == v86.FIXED) {
                M(0, s());
            } else {
                j76Var4.l(0);
                this.a0 = 0;
            }
            boolean z7 = false;
            int i9 = 0;
            boolean z8 = false;
            while (i9 < size3) {
                boolean z9 = z7;
                w86 w86Var2 = (w86) arrayList.get(i9);
                int i10 = i9;
                if (w86Var2 instanceof ldf) {
                    ldf ldfVar = (ldf) w86Var2;
                    j76Var2 = j76Var4;
                    if (ldfVar.y0 == 1) {
                        int i11 = ldfVar.v0;
                        if (i11 != -1) {
                            ldfVar.W(i11);
                        } else if (ldfVar.w0 != -1 && C()) {
                            ldfVar.W(s() - ldfVar.w0);
                        } else if (C()) {
                            ldfVar.W((int) ((ldfVar.u0 * s()) + 0.5f));
                        }
                        z9 = true;
                    }
                } else {
                    j76Var2 = j76Var4;
                    if ((w86Var2 instanceof o13) && ((o13) w86Var2).Z() == 0) {
                        z7 = z9;
                        z8 = true;
                    }
                    i9 = i10 + 1;
                    j76Var4 = j76Var2;
                }
                z7 = z9;
                i9 = i10 + 1;
                j76Var4 = j76Var2;
            }
            j76Var = j76Var4;
            if (z7) {
                for (int i12 = 0; i12 < size3; i12 = i6 + 1) {
                    w86 w86Var3 = (w86) arrayList.get(i12);
                    if (w86Var3 instanceof ldf) {
                        ldf ldfVar2 = (ldf) w86Var3;
                        i6 = i12;
                        if (ldfVar2.y0 == 1) {
                            ut3.v0(0, e83Var, ldfVar2, z6);
                        }
                    } else {
                        i6 = i12;
                    }
                }
            }
            ut3.v0(0, e83Var, this, z6);
            if (z8) {
                for (int i13 = 0; i13 < size3; i13++) {
                    w86 w86Var4 = (w86) arrayList.get(i13);
                    if (w86Var4 instanceof o13) {
                        o13 o13Var = (o13) w86Var4;
                        if (o13Var.Z() == 0 && o13Var.Y()) {
                            ut3.v0(1, e83Var, o13Var, z6);
                        }
                    }
                }
            }
            if (v86Var8 == v86.FIXED) {
                N(0, m());
            } else {
                j76Var3.l(0);
                this.b0 = 0;
            }
            int i14 = 0;
            boolean z10 = false;
            boolean z11 = false;
            while (i14 < size3) {
                w86 w86Var5 = (w86) arrayList.get(i14);
                int i15 = i14;
                if (w86Var5 instanceof ldf) {
                    ldf ldfVar3 = (ldf) w86Var5;
                    if (ldfVar3.y0 == 0) {
                        int i16 = ldfVar3.v0;
                        if (i16 != -1) {
                            ldfVar3.W(i16);
                        } else if (ldfVar3.w0 != -1 && D()) {
                            ldfVar3.W(m() - ldfVar3.w0);
                        } else if (D()) {
                            ldfVar3.W((int) ((ldfVar3.u0 * m()) + 0.5f));
                        }
                        z10 = true;
                    }
                } else if ((w86Var5 instanceof o13) && ((o13) w86Var5).Z() == 1) {
                    z11 = true;
                }
                i14 = i15 + 1;
            }
            if (z10) {
                for (int i17 = 0; i17 < size3; i17++) {
                    w86 w86Var6 = (w86) arrayList.get(i17);
                    if (w86Var6 instanceof ldf) {
                        ldf ldfVar4 = (ldf) w86Var6;
                        if (ldfVar4.y0 == 0) {
                            ut3.U0(1, e83Var, ldfVar4);
                        }
                    }
                }
            }
            ut3.U0(0, e83Var, this);
            if (z11) {
                for (int i18 = 0; i18 < size3; i18++) {
                    w86 w86Var7 = (w86) arrayList.get(i18);
                    if (w86Var7 instanceof o13) {
                        o13 o13Var2 = (o13) w86Var7;
                        if (o13Var2.Z() == 1 && o13Var2.Y()) {
                            ut3.U0(1, e83Var, o13Var2);
                        }
                    }
                }
            }
            for (int i19 = 0; i19 < size3; i19++) {
                w86 w86Var8 = (w86) arrayList.get(i19);
                if (w86Var8.B() && ut3.a0(w86Var8)) {
                    c0(w86Var8, e83Var, ut3.a);
                    if (!(w86Var8 instanceof ldf)) {
                        ut3.v0(0, e83Var, w86Var8, z6);
                        ut3.U0(0, e83Var, w86Var8);
                    } else if (((ldf) w86Var8).y0 == 0) {
                        ut3.U0(0, e83Var, w86Var8);
                    } else {
                        ut3.v0(0, e83Var, w86Var8, z6);
                    }
                }
            }
            for (int i20 = 0; i20 < size2; i20++) {
                w86 w86Var9 = (w86) this.u0.get(i20);
                if (w86Var9.B() && !(w86Var9 instanceof ldf) && !(w86Var9 instanceof o13) && !(w86Var9 instanceof po20) && !w86Var9.G) {
                    v86 v86VarL = w86Var9.l(0);
                    v86 v86VarL2 = w86Var9.l(1);
                    v86 v86Var9 = v86.MATCH_CONSTRAINT;
                    if (v86VarL != v86Var9 || w86Var9.s == 1 || v86VarL2 != v86Var9 || w86Var9.t == 1) {
                        c0(w86Var9, this.y0, new d83());
                    }
                }
            }
        } else {
            j76Var = j76Var4;
        }
        if (size2 <= 2 || !((v86Var6 == (v86Var4 = v86.WRAP_CONTENT) || v86Var5 == v86Var4) && oo3.H(this.H0, 1024) && p9q.N(this, this.y0))) {
            i = iMax7;
            z = false;
        } else {
            if (v86Var6 == v86Var4) {
                if (iMax7 >= s() || iMax7 <= 0) {
                    iMax7 = s();
                } else {
                    T(iMax7);
                    this.I0 = true;
                }
            }
            if (v86Var5 == v86Var4) {
                if (iMax8 >= m() || iMax8 <= 0) {
                    iMax8 = m();
                } else {
                    O(iMax8);
                    this.J0 = true;
                }
            }
            i = iMax7;
            z = true;
        }
        boolean z12 = d0(64) || d0(128);
        xciVar.getClass();
        xciVar.h = false;
        if (this.H0 == 0 || !z12) {
            c = 1;
        } else {
            c = 1;
            xciVar.h = true;
        }
        ArrayList arrayList2 = this.u0;
        v86[] v86VarArr3 = this.U;
        v86 v86Var10 = v86VarArr3[0];
        v86 v86Var11 = v86.WRAP_CONTENT;
        boolean z13 = v86Var10 == v86Var11 || v86VarArr3[c] == v86Var11;
        this.D0 = 0;
        this.E0 = 0;
        for (int i21 = 0; i21 < size2; i21++) {
            w86 w86Var10 = (w86) this.u0.get(i21);
            if (w86Var10 instanceof x86) {
                ((x86) w86Var10).a0();
            }
        }
        boolean zD1 = d0(64);
        boolean z14 = z;
        int i22 = 0;
        ?? r17 = 1;
        while (r17 != 0) {
            int i23 = i22 + 1;
            try {
                xciVar.t();
                this.D0 = 0;
                this.E0 = 0;
                i(xciVar);
                for (int i24 = 0; i24 < size2; i24++) {
                    ((w86) this.u0.get(i24)).i(xciVar);
                }
                Y(xciVar);
                try {
                    WeakReference weakReference = this.K0;
                    if (weakReference == null || weakReference.get() == null) {
                        z2 = z13;
                    } else {
                        z2 = z13;
                        try {
                            xciVar.f(xciVar.k((j76) this.K0.get()), xciVar.k(j76Var3), 0, 5);
                            this.K0 = null;
                        } catch (Exception e) {
                            e = e;
                            r16 = 1;
                            e.printStackTrace();
                            System.out.println("EXCEPTION : " + e);
                            r14 = r16;
                            if (r14 != 0) {
                                zArr[2] = false;
                                zD0 = d0(64);
                                V(xciVar, zD0);
                                size = this.u0.size();
                                z5 = false;
                                i5 = 0;
                                while (i5 < size) {
                                    w86Var = (w86) this.u0.get(i5);
                                    w86Var.V(xciVar, zD0);
                                    boolean z15 = zD0;
                                    int i25 = size;
                                    if (w86Var.h == -1) {
                                        z5 = true;
                                    } else {
                                        z5 = true;
                                    }
                                    i5++;
                                    zD0 = z15;
                                    size = i25;
                                    z5 = z5;
                                }
                                z3 = z5;
                            } else {
                                V(xciVar, zD1);
                                for (i2 = 0; i2 < size2; i2++) {
                                    ((w86) this.u0.get(i2)).V(xciVar, zD1);
                                }
                                z3 = false;
                            }
                            if (z2) {
                                iMax3 = 0;
                                iMax4 = 0;
                                for (i4 = 0; i4 < size2; i4++) {
                                    w86 w86Var11 = (w86) this.u0.get(i4);
                                    iMax4 = Math.max(iMax4, w86Var11.s() + w86Var11.a0);
                                    iMax3 = Math.max(iMax3, w86Var11.m() + w86Var11.b0);
                                }
                                iMax5 = Math.max(this.d0, iMax4);
                                iMax6 = Math.max(this.e0, iMax3);
                                v86Var3 = v86.WRAP_CONTENT;
                                z3 = z3;
                                if (v86Var6 == v86Var3) {
                                    z3 = z3;
                                    if (s() < iMax5) {
                                        T(iMax5);
                                        this.U[0] = v86Var3;
                                        z3 = true;
                                        z14 = true;
                                    }
                                }
                                if (v86Var5 == v86Var3) {
                                    O(iMax6);
                                    this.U[1] = v86Var3;
                                    z3 = true;
                                    z14 = true;
                                }
                            }
                            iMax = Math.max(this.d0, s());
                            z4 = z3;
                            if (iMax > s()) {
                                T(iMax);
                                this.U[0] = v86.FIXED;
                                z4 = true;
                                z14 = true;
                            }
                            iMax2 = Math.max(this.e0, m());
                            if (iMax2 > m()) {
                                O(iMax2);
                                r8 = 1;
                                this.U[1] = v86.FIXED;
                                r11 = 1;
                                z14 = true;
                            } else {
                                r8 = 1;
                                r11 = z4;
                            }
                            if (z14) {
                                i3 = 8;
                                r12 = r11;
                            } else {
                                v86Var = this.U[0];
                                v86Var2 = v86.WRAP_CONTENT;
                                r11 = r11;
                                r11 = r11;
                                if (v86Var == v86Var2) {
                                    r11 = r11;
                                    if (s() > i) {
                                        this.I0 = r8;
                                        this.U[0] = v86.FIXED;
                                        T(i);
                                        ?? r13 = r8;
                                        z14 = r13 == true ? 1 : 0;
                                        r11 = r13;
                                    }
                                }
                                if (this.U[r8] == v86Var2) {
                                    i3 = 8;
                                    r12 = r11;
                                } else {
                                    i3 = 8;
                                    r12 = r11;
                                }
                            }
                            if (i23 > i3) {
                                r15 = 0;
                            } else {
                                r15 = r12;
                            }
                            i22 = i23;
                            j76Var3 = j76Var3;
                            z13 = z2;
                            r17 = r15;
                        }
                    }
                    WeakReference weakReference2 = this.M0;
                    if (weakReference2 != null && weakReference2.get() != null) {
                        xciVar.f(xciVar.k(this.M), xciVar.k((j76) this.M0.get()), 0, 5);
                        this.M0 = null;
                    }
                    WeakReference weakReference3 = this.L0;
                    if (weakReference3 != null && weakReference3.get() != null) {
                        j76 j76Var5 = j76Var;
                        try {
                            j76Var = j76Var5;
                            xciVar.f(xciVar.k((j76) this.L0.get()), xciVar.k(j76Var5), 0, 5);
                            this.L0 = null;
                        } catch (Exception e2) {
                            e = e2;
                            j76Var = j76Var5;
                            r16 = 1;
                            e.printStackTrace();
                            System.out.println("EXCEPTION : " + e);
                            r14 = r16;
                        }
                    }
                    WeakReference weakReference4 = this.N0;
                    if (weakReference4 != null && weakReference4.get() != null) {
                        xciVar.f(xciVar.k(this.L), xciVar.k((j76) this.N0.get()), 0, 5);
                        this.N0 = null;
                    }
                    xciVar.p();
                    r14 = 1;
                } catch (Exception e3) {
                    e = e3;
                    z2 = z13;
                }
            } catch (Exception e4) {
                e = e4;
                z2 = z13;
                r16 = r17;
            }
            if (r14 != 0) {
                zArr[2] = false;
                zD0 = d0(64);
                V(xciVar, zD0);
                size = this.u0.size();
                z5 = false;
                i5 = 0;
                while (i5 < size) {
                    w86Var = (w86) this.u0.get(i5);
                    w86Var.V(xciVar, zD0);
                    boolean z16 = zD0;
                    int i26 = size;
                    if (w86Var.h == -1 || w86Var.i != -1) {
                        z5 = true;
                    }
                    i5++;
                    zD0 = z16;
                    size = i26;
                    z5 = z5;
                }
                z3 = z5;
            } else {
                V(xciVar, zD1);
                while (i2 < size2) {
                    ((w86) this.u0.get(i2)).V(xciVar, zD1);
                }
                z3 = false;
            }
            if (z2 && i23 < 8 && zArr[2]) {
                iMax3 = 0;
                iMax4 = 0;
                while (i4 < size2) {
                    w86 w86Var12 = (w86) this.u0.get(i4);
                    iMax4 = Math.max(iMax4, w86Var12.s() + w86Var12.a0);
                    iMax3 = Math.max(iMax3, w86Var12.m() + w86Var12.b0);
                }
                iMax5 = Math.max(this.d0, iMax4);
                iMax6 = Math.max(this.e0, iMax3);
                v86Var3 = v86.WRAP_CONTENT;
                z3 = z3;
                if (v86Var6 == v86Var3) {
                    z3 = z3;
                    if (s() < iMax5) {
                        T(iMax5);
                        this.U[0] = v86Var3;
                        z3 = true;
                        z14 = true;
                    }
                }
                if (v86Var5 == v86Var3 && m() < iMax6) {
                    O(iMax6);
                    this.U[1] = v86Var3;
                    z3 = true;
                    z14 = true;
                }
            }
            iMax = Math.max(this.d0, s());
            z4 = z3;
            if (iMax > s()) {
                T(iMax);
                this.U[0] = v86.FIXED;
                z4 = true;
                z14 = true;
            }
            iMax2 = Math.max(this.e0, m());
            if (iMax2 > m()) {
                O(iMax2);
                r8 = 1;
                this.U[1] = v86.FIXED;
                r11 = 1;
                z14 = true;
            } else {
                r8 = 1;
                r11 = z4;
            }
            if (z14) {
                v86Var = this.U[0];
                v86Var2 = v86.WRAP_CONTENT;
                r11 = r11;
                r11 = r11;
                if (v86Var == v86Var2 && i > 0) {
                    r11 = r11;
                    if (s() > i) {
                        this.I0 = r8;
                        this.U[0] = v86.FIXED;
                        T(i);
                        ?? r18 = r8;
                        z14 = r18 == true ? 1 : 0;
                        r11 = r18;
                    }
                }
                if (this.U[r8] == v86Var2 || iMax8 <= 0 || m() <= iMax8) {
                    i3 = 8;
                    r12 = r11;
                } else {
                    this.J0 = r8;
                    this.U[r8] = v86.FIXED;
                    O(iMax8);
                    i3 = 8;
                    r12 = 1;
                    z14 = true;
                }
            } else {
                i3 = 8;
                r12 = r11;
            }
            if (i23 > i3) {
                r15 = 0;
            } else {
                r15 = r12;
            }
            i22 = i23;
            j76Var3 = j76Var3;
            z13 = z2;
            r17 = r15;
        }
        this.u0 = arrayList2;
        if (z14) {
            v86[] v86VarArr4 = this.U;
            v86VarArr4[0] = v86Var6;
            v86VarArr4[1] = v86Var5;
        }
        H(xciVar.m);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void b0(int i, int i2, int i3, int i4, int i5, int i6, int i7) {
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        e83 e83Var;
        int i13;
        boolean Z;
        int i14;
        int i15;
        ArrayList arrayList;
        int i16;
        e83 e83Var2;
        int i17;
        e83 e83Var3;
        int i18;
        int i19;
        y0g y0gVar;
        fg20 fg20Var;
        boolean z;
        int i20;
        int i21;
        int i22;
        boolean z2;
        boolean z3;
        this.B0 = i6;
        this.C0 = i7;
        rt60 rt60Var = this.v0;
        x86 x86Var = (x86) rt60Var.d;
        ArrayList arrayList2 = (ArrayList) rt60Var.b;
        e83 e83Var4 = this.y0;
        c78 c78Var = this.w0;
        int size = this.u0.size();
        int iS = s();
        int iM = m();
        boolean zH = oo3.H(i, 128);
        int i23 = (zH || oo3.H(i, 64)) ? 1 : 0;
        if (i23 != 0) {
            int i24 = 0;
            while (true) {
                if (i24 < size) {
                    i9 = 0;
                    w86 w86Var = (w86) this.u0.get(i24);
                    i10 = 1;
                    v86[] v86VarArr = w86Var.U;
                    int i25 = i23;
                    v86 v86Var = v86VarArr[0];
                    i8 = size;
                    v86 v86Var2 = v86.MATCH_CONSTRAINT;
                    boolean z4 = (v86Var == v86Var2) && (v86VarArr[1] == v86Var2) && w86Var.Y > 0.0f;
                    if ((w86Var.z() && z4) || ((w86Var.A() && z4) || (w86Var instanceof po20) || w86Var.z() || w86Var.A())) {
                        i11 = 0;
                    } else {
                        i24++;
                        i23 = i25;
                        size = i8;
                    }
                } else {
                    i8 = size;
                    i9 = 0;
                    i10 = 1;
                    i11 = i23;
                }
            }
        } else {
            i8 = size;
            i9 = 0;
            i10 = 1;
            i11 = i23;
        }
        int i26 = i11 & (((i2 == 1073741824 && i4 == 1073741824) || zH) ? i10 : i9);
        if (i26 != 0) {
            int iMin = Math.min(this.D[i9], i3);
            int iMin2 = Math.min(this.D[i10], i5);
            if (i2 != 1073741824 || s() == iMin) {
                z = i10;
            } else {
                T(iMin);
                boolean z5 = i10;
                c78Var.b = z5;
                z = z5;
            }
            if (i4 == 1073741824 && m() != iMin2) {
                O(iMin2);
                c78Var.b = z;
            }
            if (i2 == 1073741824 && i4 == 1073741824) {
                ArrayList<t230> arrayList3 = (ArrayList) c78Var.f;
                x86 x86Var2 = (x86) c78Var.d;
                if (c78Var.b || c78Var.c) {
                    for (w86 w86Var2 : x86Var2.u0) {
                        w86Var2.j();
                        w86Var2.a = i9;
                        w86Var2.d.n();
                        w86Var2.e.m();
                        i26 = i26;
                        i9 = 0;
                    }
                    i12 = i26;
                    x86Var2.j();
                    i22 = 0;
                    x86Var2.a = false;
                    x86Var2.d.n();
                    x86Var2.e.m();
                    c78Var.c = false;
                } else {
                    i12 = i26;
                    i22 = i9;
                }
                c78Var.b((x86) c78Var.e);
                x86Var2.a0 = i22;
                x86Var2.b0 = i22;
                v86 v86VarL = x86Var2.l(i22);
                v86 v86VarL2 = x86Var2.l(1);
                if (c78Var.b) {
                    c78Var.c();
                }
                int iT = x86Var2.t();
                int iU = x86Var2.u();
                e83Var = e83Var4;
                x86Var2.d.h.d(iT);
                x86Var2.e.h.d(iU);
                c78Var.w();
                v86 v86Var3 = v86.WRAP_CONTENT;
                if (v86VarL == v86Var3 || v86VarL2 == v86Var3) {
                    if (zH) {
                        Iterator it = arrayList3.iterator();
                        while (it.hasNext()) {
                            if (!((t230) it.next()).k()) {
                                zH = false;
                                break;
                            }
                        }
                    }
                    if (zH && v86VarL == v86.WRAP_CONTENT) {
                        x86Var2.P(v86.FIXED);
                        x86Var2.T(c78Var.d(x86Var2, 0));
                        x86Var2.d.e.d(x86Var2.s());
                    }
                    if (zH && v86VarL2 == v86.WRAP_CONTENT) {
                        x86Var2.R(v86.FIXED);
                        x86Var2.O(c78Var.d(x86Var2, 1));
                        x86Var2.e.e.d(x86Var2.m());
                    }
                } else {
                    iT = iT;
                }
                v86 v86Var4 = x86Var2.U[0];
                v86 v86Var5 = v86.FIXED;
                if (v86Var4 == v86Var5 || v86Var4 == v86.MATCH_PARENT) {
                    int iS2 = x86Var2.s() + iT;
                    x86Var2.d.i.d(iS2);
                    x86Var2.d.e.d(iS2 - iT);
                    c78Var.w();
                    v86 v86Var6 = x86Var2.U[1];
                    if (v86Var6 == v86Var5 || v86Var6 == v86.MATCH_PARENT) {
                        int iM2 = x86Var2.m() + iU;
                        x86Var2.e.i.d(iM2);
                        x86Var2.e.e.d(iM2 - iU);
                    }
                    c78Var.w();
                    z2 = true;
                } else {
                    z2 = false;
                }
                for (t230 t230Var : arrayList3) {
                    if (t230Var.b != x86Var2 || t230Var.g) {
                        t230Var.e();
                    }
                }
                Iterator it2 = arrayList3.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        z3 = true;
                        break;
                    }
                    t230 t230Var2 = (t230) it2.next();
                    if (z2 || t230Var2.b != x86Var2) {
                        if (!t230Var2.h.j || ((!t230Var2.i.j && !(t230Var2 instanceof mdf)) || (!t230Var2.e.j && !(t230Var2 instanceof cd4) && !(t230Var2 instanceof mdf)))) {
                            z3 = false;
                            break;
                        }
                    }
                }
                x86Var2.P(v86VarL);
                x86Var2.R(v86VarL2);
                Z = z3;
                i21 = Pow2.MAX_POW2;
                i13 = 2;
            } else {
                i12 = i26;
                e83Var = e83Var4;
                x86 x86Var3 = (x86) c78Var.d;
                if (c78Var.b) {
                    for (w86 w86Var3 : x86Var3.u0) {
                        w86Var3.j();
                        w86Var3.a = false;
                        y0g y0gVar2 = w86Var3.d;
                        y0gVar2.e.j = false;
                        y0gVar2.g = false;
                        y0gVar2.n();
                        fg20 fg20Var2 = w86Var3.e;
                        fg20Var2.e.j = false;
                        fg20Var2.g = false;
                        fg20Var2.m();
                    }
                    i20 = 0;
                    x86Var3.j();
                    x86Var3.a = false;
                    y0g y0gVar3 = x86Var3.d;
                    y0gVar3.e.j = false;
                    y0gVar3.g = false;
                    y0gVar3.n();
                    fg20 fg20Var3 = x86Var3.e;
                    fg20Var3.e.j = false;
                    fg20Var3.g = false;
                    fg20Var3.m();
                    c78Var.c();
                } else {
                    i20 = 0;
                }
                c78Var.b((x86) c78Var.e);
                x86Var3.a0 = i20;
                x86Var3.b0 = i20;
                x86Var3.d.h.d(i20);
                x86Var3.e.h.d(i20);
                i21 = Pow2.MAX_POW2;
                if (i2 == 1073741824) {
                    Z = Z(i20, zH);
                    i13 = 1;
                } else {
                    i13 = 0;
                    Z = true;
                }
                if (i4 == 1073741824) {
                    Z &= Z(1, zH);
                    i13++;
                }
            }
            if (Z) {
                U(i2 == i21, i4 == i21);
            }
        } else {
            i12 = i26;
            e83Var = e83Var4;
            i13 = 0;
            Z = false;
        }
        if (Z && i13 == 2) {
            return;
        }
        int i27 = this.H0;
        if (i8 > 0) {
            boolean zD0 = d0(64);
            e83 e83Var5 = this.y0;
            int i28 = 0;
            for (int size2 = this.u0.size(); i28 < size2; size2 = i19) {
                w86 w86Var4 = (w86) this.u0.get(i28);
                if ((w86Var4 instanceof ldf) || (w86Var4 instanceof o13) || w86Var4.G || (zD0 && (y0gVar = w86Var4.d) != null && (fg20Var = w86Var4.e) != null && y0gVar.e.j && fg20Var.e.j)) {
                    i19 = size2;
                } else {
                    v86 v86VarL3 = w86Var4.l(0);
                    v86 v86VarL4 = w86Var4.l(1);
                    v86 v86Var7 = v86.MATCH_CONSTRAINT;
                    i19 = size2;
                    boolean z6 = v86VarL3 == v86Var7 && w86Var4.s != 1 && v86VarL4 == v86Var7 && w86Var4.t != 1;
                    if (!z6 && d0(1) && !(w86Var4 instanceof po20)) {
                        if (v86VarL3 == v86Var7 && w86Var4.s == 0 && v86VarL4 != v86Var7 && !w86Var4.z()) {
                            z6 = true;
                        }
                        if (v86VarL4 == v86Var7 && w86Var4.t == 0 && v86VarL3 != v86Var7 && !w86Var4.z()) {
                            z6 = true;
                        }
                        if ((v86VarL3 == v86Var7 || v86VarL4 == v86Var7) && w86Var4.Y > 0.0f) {
                            z6 = true;
                        }
                    }
                    if (!z6) {
                        rt60Var.v(0, e83Var5, w86Var4);
                    }
                    i28++;
                }
                i28++;
            }
            i14 = 0;
            e83Var5.a();
        } else {
            i14 = 0;
        }
        rt60Var.O(this);
        int size3 = arrayList2.size();
        if (i8 > 0) {
            rt60Var.L(this, i14, iS, iM);
        }
        if (size3 > 0) {
            v86[] v86VarArr2 = this.U;
            v86 v86Var8 = v86VarArr2[i14];
            v86 v86Var9 = v86.WRAP_CONTENT;
            int i29 = v86Var8 == v86Var9 ? 1 : i14;
            int i30 = v86VarArr2[1] == v86Var9 ? 1 : i14;
            int iMax = Math.max(s(), x86Var.d0);
            int iMax2 = Math.max(m(), x86Var.e0);
            int iMax3 = iMax;
            int i31 = i14;
            int i32 = i31;
            while (i31 < size3) {
                w86 w86Var5 = (w86) arrayList2.get(i31);
                if (w86Var5 instanceof po20) {
                    int iS3 = w86Var5.s();
                    int iM3 = w86Var5.m();
                    i17 = i30;
                    e83Var3 = e83Var;
                    int i33 = i32 | (rt60Var.v(1, e83Var3, w86Var5) ? 1 : 0);
                    int iS4 = w86Var5.s();
                    int iM4 = w86Var5.m();
                    if (iS4 != iS3) {
                        w86Var5.T(iS4);
                        if (i29 != 0 && w86Var5.t() + w86Var5.W > iMax3) {
                            iMax3 = Math.max(iMax3, w86Var5.k(i76.RIGHT).e() + w86Var5.t() + w86Var5.W);
                        }
                        i18 = 1;
                    } else {
                        i18 = i33;
                    }
                    if (iM4 != iM3) {
                        w86Var5.O(iM4);
                        if (i17 != 0 && w86Var5.u() + w86Var5.X > iMax2) {
                            iMax2 = Math.max(iMax2, w86Var5.k(i76.BOTTOM).e() + w86Var5.u() + w86Var5.X);
                        }
                        i18 = 1;
                    }
                    i32 = (((po20) w86Var5).A0 ? 1 : 0) | i18;
                } else {
                    i17 = i30;
                    e83Var3 = e83Var;
                }
                i31++;
                e83Var = e83Var3;
                i30 = i17;
            }
            int i34 = i30;
            int i35 = 0;
            while (true) {
                e83 e83Var6 = e83Var;
                if (i35 >= 2) {
                    break;
                }
                int i36 = i32;
                int i37 = 0;
                while (i37 < size3) {
                    w86 w86Var6 = (w86) arrayList2.get(i37);
                    if ((!(w86Var6 instanceof knf) || (w86Var6 instanceof po20)) && !(w86Var6 instanceof ldf)) {
                        i15 = size3;
                        if (w86Var6.i0 != 8 && ((i12 == 0 || !w86Var6.d.e.j || !w86Var6.e.e.j) && !(w86Var6 instanceof po20))) {
                            int iS5 = w86Var6.s();
                            int iM5 = w86Var6.m();
                            arrayList = arrayList2;
                            int i38 = w86Var6.c0;
                            i16 = i37;
                            int i39 = (rt60Var.v(i35 == 1 ? 2 : 1, e83Var6, w86Var6) ? 1 : 0) | i36;
                            int iS6 = w86Var6.s();
                            e83Var2 = e83Var6;
                            int iM6 = w86Var6.m();
                            if (iS6 != iS5) {
                                w86Var6.T(iS6);
                                if (i29 != 0 && w86Var6.t() + w86Var6.W > iMax3) {
                                    iMax3 = Math.max(iMax3, w86Var6.k(i76.RIGHT).e() + w86Var6.t() + w86Var6.W);
                                }
                                i39 = 1;
                            }
                            if (iM6 != iM5) {
                                w86Var6.O(iM6);
                                if (i34 != 0 && w86Var6.u() + w86Var6.X > iMax2) {
                                    iMax2 = Math.max(iMax2, w86Var6.k(i76.BOTTOM).e() + w86Var6.u() + w86Var6.X);
                                }
                                i39 = 1;
                            }
                            i36 = (!w86Var6.F || i38 == w86Var6.c0) ? i39 : 1;
                        }
                        i37 = i16 + 1;
                        size3 = i15;
                        arrayList2 = arrayList;
                        e83Var6 = e83Var2;
                    } else {
                        i15 = size3;
                    }
                    e83Var2 = e83Var6;
                    arrayList = arrayList2;
                    i16 = i37;
                    i37 = i16 + 1;
                    size3 = i15;
                    arrayList2 = arrayList;
                    e83Var6 = e83Var2;
                }
                int i40 = size3;
                e83Var = e83Var6;
                ArrayList arrayList4 = arrayList2;
                if (i36 == 0) {
                    break;
                }
                i35++;
                rt60Var.L(this, i35, iS, iM);
                size3 = i40;
                arrayList2 = arrayList4;
                i32 = 0;
            }
        }
        this.H0 = i27;
        xci.q = d0(512);
    }

    public final boolean d0(int i) {
        return (this.H0 & i) == i;
    }

    @Override // defpackage.w86
    public final void p(StringBuilder sb) {
        sb.append(this.k + ":{\n");
        StringBuilder sb2 = new StringBuilder("  actualWidth:");
        sb2.append(this.W);
        sb.append(sb2.toString());
        sb.append("\n");
        sb.append("  actualHeight:" + this.X);
        sb.append("\n");
        Iterator it = this.u0.iterator();
        while (it.hasNext()) {
            ((w86) it.next()).p(sb);
            sb.append(",\n");
        }
        sb.append("}");
    }
}
