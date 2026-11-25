package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.os.Trace;
import android.util.Log;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class c78 {
    public final /* synthetic */ byte a;
    public boolean b;
    public boolean c;
    public final Object d;
    public final Object e;
    public final Object f;
    public Object g;
    public final Object h;
    public Object i;

    public c78(a3d a3dVar) {
        Boolean boolValueOf;
        this.a = (byte) 0;
        Object obj = new Object();
        this.f = obj;
        this.g = new hey();
        this.b = false;
        this.c = false;
        this.h = new hey();
        a3dVar.a();
        Context context = a3dVar.a;
        this.e = a3dVar;
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.google.firebase.crashlytics", 0);
        this.d = sharedPreferences;
        if (sharedPreferences.contains("firebase_crashlytics_collection_enabled")) {
            this.c = false;
            boolValueOf = Boolean.valueOf(sharedPreferences.getBoolean("firebase_crashlytics_collection_enabled", true));
        } else {
            boolValueOf = null;
        }
        this.i = boolValueOf == null ? o(context) : boolValueOf;
        synchronized (obj) {
            try {
                if (p()) {
                    ((hey) this.g).d(null);
                    this.b = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    public static boolean f(bvh bvhVar, b96 b96Var) {
        boolean zZ0;
        bvh bvhVar2 = bvhVar.i;
        fvh fvhVar = bvhVar.H;
        if (bvhVar2 == null) {
            return false;
        }
        if (b96Var == null) {
            jkj jkjVar = fvhVar.q;
            b96 b96VarV0 = jkjVar != null ? jkjVar.v0() : null;
            if (b96VarV0 == null || bvhVar.i == null) {
                zZ0 = false;
            } else {
                jkj jkjVar2 = fvhVar.q;
                jkjVar2.getClass();
                zZ0 = jkjVar2.Z0(b96VarV0.a);
            }
        } else if (bvhVar2 != null) {
            jkj jkjVar3 = fvhVar.q;
            jkjVar3.getClass();
            zZ0 = jkjVar3.Z0(b96Var.a);
        } else {
            zZ0 = false;
        }
        bvh bvhVarW = bvhVar.w();
        if (zZ0 && bvhVarW != null) {
            if (bvhVarW.i == null) {
                bvh.X(bvhVarW, false, 3);
                return zZ0;
            }
            if (bvhVar.t() == zuh.InMeasureBlock) {
                bvh.V(bvhVarW, false, 3);
                return zZ0;
            }
            if (bvhVar.t() == zuh.InLayoutBlock) {
                bvhVarW.U(false);
            }
        }
        return zZ0;
    }

    public static boolean g(bvh bvhVar, b96 b96Var) {
        boolean zQ = b96Var != null ? bvhVar.Q(b96Var) : bvh.R(bvhVar);
        bvh bvhVarW = bvhVar.w();
        if (zQ && bvhVarW != null) {
            if (bvhVar.s() == zuh.InMeasureBlock) {
                bvh.X(bvhVarW, false, 3);
                return zQ;
            }
            if (bvhVar.s() == zuh.InLayoutBlock) {
                bvhVarW.W(false);
            }
        }
        return zQ;
    }

    public static boolean m(bvh bvhVar) {
        jkj jkjVar;
        fz fzVarA;
        if (bvhVar.H.e) {
            return (bvhVar.t() == zuh.NotUsed && ((jkjVar = bvhVar.H.q) == null || (fzVarA = jkjVar.a()) == null || !fzVarA.f())) ? false : true;
        }
        return false;
    }

    public static boolean n(bvh bvhVar) {
        if (!bvhVar.r()) {
            return false;
        }
        do {
            if (bvhVar.s() == zuh.NotUsed && !bvhVar.H.p.a().f()) {
                bvh bvhVarW = bvhVar.w();
                if ((bvhVarW != null ? bvhVarW.H.d : null) != xuh.Measuring) {
                    return false;
                }
            }
            bvhVar = bvhVar.w();
            if (bvhVar == null) {
                return false;
            }
        } while (!bvhVar.J());
        return true;
    }

    public static boolean q(bvh bvhVar) {
        jkj jkjVar;
        fz fzVarA;
        fvh fvhVar = bvhVar.H;
        return bvhVar.J() || fvhVar.p.T0() || n(bvhVar) || Intrinsics.f(bvhVar.K(), Boolean.TRUE) || m(bvhVar) || fvhVar.p.a().f() || !((jkjVar = fvhVar.q) == null || (fzVarA = jkjVar.a()) == null || !fzVarA.f());
    }

    public void A(bvh bvhVar, boolean z) {
        b96 b96Var;
        if (bvhVar.R) {
            return;
        }
        if (bvhVar == ((bvh) this.d)) {
            b96Var = (b96) this.i;
            b96Var.getClass();
        } else {
            b96Var = null;
        }
        if (z) {
            f(bvhVar, b96Var);
        } else {
            g(bvhVar, b96Var);
        }
    }

    public boolean B(bvh bvhVar, boolean z) {
        int i = fok.a[bvhVar.H.d.ordinal()];
        if (i != 1 && i != 2) {
            if (i == 3 || i == 4) {
                ((cil) this.h).c(new eok(bvhVar, false, z));
            } else {
                if (i != 5) {
                    k530.a();
                    return false;
                }
                if (!bvhVar.r() || z) {
                    bvhVar.H.p.V0();
                    if (!bvhVar.R && (bvhVar.J() || n(bvhVar))) {
                        bvh bvhVarW = bvhVar.w();
                        if (bvhVarW == null || !bvhVarW.r()) {
                            ((rt60) this.e).a(bvhVar, szg.Measurement);
                        }
                        if (!this.c) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    public void C(long j) {
        bvh bvhVar = (bvh) this.d;
        b96 b96Var = (b96) this.i;
        if (b96Var == null ? false : b96.b(b96Var.a, j)) {
            return;
        }
        if (this.b) {
            gmg.a("updateRootConstraints called while measuring");
        }
        this.i = new b96(j);
        bvh bvhVar2 = bvhVar.i;
        fvh fvhVar = bvhVar.H;
        if (bvhVar2 != null) {
            fvhVar.e = true;
        }
        fvhVar.p.V0();
        ((rt60) this.e).a(bvhVar, bvhVar.i != null ? szg.LookaheadMeasurement : szg.Measurement);
    }

    public void a(u39 u39Var, int i, ArrayList arrayList, qdu qduVar) {
        t230 t230Var = u39Var.d;
        qdu qduVar2 = t230Var.c;
        u39 u39Var2 = t230Var.i;
        u39 u39Var3 = t230Var.h;
        if (qduVar2 == null) {
            x86 x86Var = (x86) this.d;
            if (t230Var == x86Var.d || t230Var == x86Var.e) {
                return;
            }
            if (qduVar == null) {
                qduVar = new qdu(t230Var);
                arrayList.add(qduVar);
            }
            t230Var.c = qduVar;
            qduVar.a(t230Var);
            for (q39 q39Var : u39Var3.k) {
                if (q39Var instanceof u39) {
                    a((u39) q39Var, i, arrayList, qduVar);
                }
            }
            for (q39 q39Var2 : u39Var2.k) {
                if (q39Var2 instanceof u39) {
                    a((u39) q39Var2, i, arrayList, qduVar);
                }
            }
            if (i == 1 && (t230Var instanceof fg20)) {
                for (q39 q39Var3 : ((fg20) t230Var).k.k) {
                    if (q39Var3 instanceof u39) {
                        a((u39) q39Var3, i, arrayList, qduVar);
                    }
                }
            }
            Iterator it = u39Var3.l.iterator();
            while (it.hasNext()) {
                a((u39) it.next(), i, arrayList, qduVar);
            }
            Iterator it2 = u39Var2.l.iterator();
            while (it2.hasNext()) {
                a((u39) it2.next(), i, arrayList, qduVar);
            }
            if (i == 1 && (t230Var instanceof fg20)) {
                Iterator it3 = ((fg20) t230Var).k.l.iterator();
                while (it3.hasNext()) {
                    a((u39) it3.next(), i, arrayList, qduVar);
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x01b0 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:104:0x01b6  */
    /* JADX WARN: Code duplicated, block: B:132:0x028d A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:134:0x0291 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:135:0x0293  */
    /* JADX WARN: Code duplicated, block: B:147:0x02fb  */
    /* JADX WARN: Code duplicated, block: B:150:0x030d  */
    /* JADX WARN: Code duplicated, block: B:66:0x00ca A[PHI: r1 r21
  0x00ca: PHI (r1v17 v86) = (r1v15 v86), (r1v89 v86) binds: [B:71:0x00d8, B:64:0x00c7] A[DONT_GENERATE, DONT_INLINE]
  0x00ca: PHI (r21v1 v86) = (r21v0 v86), (r21v3 v86) binds: [B:71:0x00d8, B:64:0x00c7] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:67:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:75:0x00e0 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:78:0x00e6  */
    public void b(x86 x86Var) {
        char c;
        int iS;
        int iM;
        v86 v86Var;
        v86 v86Var2;
        v86 v86Var3;
        v86 v86Var4;
        v86 v86Var5;
        v86 v86Var6;
        v86 v86Var7;
        v86 v86Var8;
        int i;
        v86 v86Var9;
        Iterator it = x86Var.u0.iterator();
        while (it.hasNext()) {
            w86 w86Var = (w86) it.next();
            v86[] v86VarArr = w86Var.U;
            j76[] j76VarArr = w86Var.R;
            j76 j76Var = w86Var.M;
            j76 j76Var2 = w86Var.K;
            j76 j76Var3 = w86Var.L;
            j76 j76Var4 = w86Var.J;
            v86 v86Var10 = v86VarArr[0];
            v86 v86Var11 = v86VarArr[1];
            if (w86Var.i0 == 8) {
                w86Var.a = true;
            } else {
                float f = w86Var.x;
                if (f < 1.0f && v86Var10 == v86.MATCH_CONSTRAINT) {
                    w86Var.s = 2;
                }
                float f2 = w86Var.A;
                if (f2 < 1.0f) {
                    c = 0;
                    if (v86Var11 == v86.MATCH_CONSTRAINT) {
                        w86Var.t = 2;
                    }
                } else {
                    c = 0;
                }
                if (w86Var.Y > 0.0f) {
                    v86 v86Var12 = v86.MATCH_CONSTRAINT;
                    if (v86Var10 == v86Var12 && (v86Var11 == v86.WRAP_CONTENT || v86Var11 == v86.FIXED)) {
                        w86Var.s = 3;
                    } else if (v86Var11 == v86Var12 && (v86Var10 == v86.WRAP_CONTENT || v86Var10 == v86.FIXED)) {
                        w86Var.t = 3;
                    } else if (v86Var10 == v86Var12 && v86Var11 == v86Var12) {
                        if (w86Var.s == 0) {
                            w86Var.s = 3;
                        }
                        if (w86Var.t == 0) {
                            w86Var.t = 3;
                        }
                    }
                }
                v86 v86Var13 = v86.MATCH_CONSTRAINT;
                if (v86Var10 == v86Var13 && w86Var.s == 1 && (j76Var4.f == null || j76Var3.f == null)) {
                    v86Var10 = v86.WRAP_CONTENT;
                }
                if (v86Var11 == v86Var13 && w86Var.t == 1 && (j76Var2.f == null || j76Var.f == null)) {
                    v86Var11 = v86.WRAP_CONTENT;
                }
                y0g y0gVar = w86Var.d;
                y0gVar.d = v86Var10;
                int i2 = w86Var.s;
                y0gVar.a = i2;
                fg20 fg20Var = w86Var.e;
                fg20Var.d = v86Var11;
                int i3 = w86Var.t;
                fg20Var.a = i3;
                v86 v86Var14 = v86.MATCH_PARENT;
                Iterator it2 = it;
                if (v86Var10 == v86Var14 || v86Var10 == (v86Var9 = v86.FIXED)) {
                    if (v86Var11 != v86Var14 && v86Var11 != (v86Var = v86.FIXED)) {
                        v86Var2 = v86Var;
                        v86Var3 = v86.WRAP_CONTENT;
                        if (v86Var11 == v86Var3) {
                            v86Var4 = v86Var3;
                            v86Var5 = v86Var2;
                            if (v86Var10 == v86Var13 || !(v86Var11 == v86Var4 || v86Var11 == v86Var5)) {
                                v86Var6 = v86Var11;
                                v86Var7 = v86Var5;
                            } else if (i2 == 3) {
                                if (v86Var11 == v86Var4) {
                                    s(w86Var, v86Var4, 0, v86Var4, 0);
                                }
                                int iM2 = w86Var.m();
                                s(w86Var, v86Var5, (int) ((iM2 * w86Var.Y) + 0.5f), v86Var5, iM2);
                                w86Var.d.e.d(w86Var.s());
                                w86Var.e.e.d(w86Var.m());
                                w86Var.a = true;
                            } else if (i2 == 1) {
                                s(w86Var, v86Var4, 0, v86Var11, 0);
                                w86Var.d.e.m = w86Var.s();
                            } else if (i2 == 2) {
                                v86 v86Var15 = x86Var.U[c];
                                if (v86Var15 == v86Var5 || v86Var15 == v86Var14) {
                                    s(w86Var, v86Var5, (int) ((f * x86Var.s()) + 0.5f), v86Var11, w86Var.m());
                                    w86Var.d.e.d(w86Var.s());
                                    w86Var.e.e.d(w86Var.m());
                                    w86Var.a = true;
                                } else {
                                    v86Var6 = v86Var11;
                                    v86Var7 = v86Var5;
                                }
                            } else {
                                v86Var6 = v86Var11;
                                v86Var7 = v86Var5;
                                if (j76VarArr[c].f == null || j76VarArr[1].f == null) {
                                    s(w86Var, v86Var4, 0, v86Var6, 0);
                                    w86Var.d.e.d(w86Var.s());
                                    w86Var.e.e.d(w86Var.m());
                                    w86Var.a = true;
                                }
                            }
                            if (v86Var6 == v86Var13 || !(v86Var10 == v86Var4 || v86Var10 == v86Var7)) {
                                v86Var8 = v86Var4;
                            } else if (i3 == 3) {
                                if (v86Var10 == v86Var4) {
                                    s(w86Var, v86Var4, 0, v86Var4, 0);
                                }
                                int iS2 = w86Var.s();
                                float f3 = w86Var.Y;
                                if (w86Var.Z == -1) {
                                    f3 = 1.0f / f3;
                                }
                                s(w86Var, v86Var7, iS2, v86Var7, (int) ((iS2 * f3) + 0.5f));
                                w86Var.d.e.d(w86Var.s());
                                w86Var.e.e.d(w86Var.m());
                                w86Var.a = true;
                            } else if (i3 == 1) {
                                s(w86Var, v86Var10, 0, v86Var4, 0);
                                w86Var.e.e.m = w86Var.m();
                            } else {
                                v86Var8 = v86Var4;
                                v86 v86Var16 = v86Var10;
                                if (i3 == 2) {
                                    v86 v86Var17 = x86Var.U[1];
                                    if (v86Var17 == v86Var7 || v86Var17 == v86Var14) {
                                        s(w86Var, v86Var16, w86Var.s(), v86Var7, (int) ((f2 * x86Var.m()) + 0.5f));
                                        w86Var.d.e.d(w86Var.s());
                                        w86Var.e.e.d(w86Var.m());
                                        w86Var.a = true;
                                    } else {
                                        v86Var10 = v86Var16;
                                    }
                                } else {
                                    v86Var10 = v86Var16;
                                    if (j76VarArr[2].f == null || j76VarArr[3].f == null) {
                                        s(w86Var, v86Var8, 0, v86Var6, 0);
                                        w86Var.d.e.d(w86Var.s());
                                        w86Var.e.e.d(w86Var.m());
                                        w86Var.a = true;
                                    } else {
                                        i = 1;
                                        if (v86Var10 == v86Var13 && v86Var6 == v86Var13) {
                                            if (i2 != i || i3 == i) {
                                                v86 v86Var18 = v86Var8;
                                                s(w86Var, v86Var18, 0, v86Var18, 0);
                                                w86Var.d.e.m = w86Var.s();
                                                w86Var.e.e.m = w86Var.m();
                                            } else if (i3 == 2 && i2 == 2) {
                                                v86[] v86VarArr2 = x86Var.U;
                                                if (v86VarArr2[c] == v86Var7 && v86VarArr2[i] == v86Var7) {
                                                    s(w86Var, v86Var7, (int) ((f * x86Var.s()) + 0.5f), v86Var7, (int) ((f2 * x86Var.m()) + 0.5f));
                                                    w86Var.d.e.d(w86Var.s());
                                                    w86Var.e.e.d(w86Var.m());
                                                    w86Var.a = true;
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                            i = 1;
                            if (v86Var10 == v86Var13) {
                                if (i2 != i) {
                                    v86 v86Var19 = v86Var8;
                                    s(w86Var, v86Var19, 0, v86Var19, 0);
                                    w86Var.d.e.m = w86Var.s();
                                    w86Var.e.e.m = w86Var.m();
                                } else {
                                    v86 v86Var110 = v86Var8;
                                    s(w86Var, v86Var110, 0, v86Var110, 0);
                                    w86Var.d.e.m = w86Var.s();
                                    w86Var.e.e.m = w86Var.m();
                                }
                            }
                        }
                    }
                    iS = w86Var.s();
                    if (v86Var10 == v86Var14) {
                        iS = (x86Var.s() - j76Var4.g) - j76Var3.g;
                        v86Var10 = v86.FIXED;
                    }
                    iM = w86Var.m();
                    if (v86Var11 == v86Var14) {
                        iM = (x86Var.m() - j76Var2.g) - j76Var.g;
                        v86Var11 = v86.FIXED;
                    }
                    s(w86Var, v86Var10, iS, v86Var11, iM);
                    w86Var.d.e.d(w86Var.s());
                    w86Var.e.e.d(w86Var.m());
                    w86Var.a = true;
                } else {
                    v86Var2 = v86Var9;
                    v86Var3 = v86.WRAP_CONTENT;
                    if (v86Var10 == v86Var3) {
                        if (v86Var11 != v86Var14) {
                            v86Var2 = v86Var;
                            v86Var3 = v86.WRAP_CONTENT;
                            if (v86Var11 == v86Var3) {
                                v86Var4 = v86Var3;
                                v86Var5 = v86Var2;
                                if (v86Var10 == v86Var13) {
                                    v86Var6 = v86Var11;
                                    v86Var7 = v86Var5;
                                    if (v86Var6 == v86Var13) {
                                        v86Var8 = v86Var4;
                                        i = 1;
                                        if (v86Var10 == v86Var13) {
                                            if (i2 != i) {
                                                v86 v86Var111 = v86Var8;
                                                s(w86Var, v86Var111, 0, v86Var111, 0);
                                                w86Var.d.e.m = w86Var.s();
                                                w86Var.e.e.m = w86Var.m();
                                            } else {
                                                v86 v86Var112 = v86Var8;
                                                s(w86Var, v86Var112, 0, v86Var112, 0);
                                                w86Var.d.e.m = w86Var.s();
                                                w86Var.e.e.m = w86Var.m();
                                            }
                                        }
                                    } else {
                                        v86Var8 = v86Var4;
                                        i = 1;
                                        if (v86Var10 == v86Var13) {
                                            if (i2 != i) {
                                                v86 v86Var113 = v86Var8;
                                                s(w86Var, v86Var113, 0, v86Var113, 0);
                                                w86Var.d.e.m = w86Var.s();
                                                w86Var.e.e.m = w86Var.m();
                                            } else {
                                                v86 v86Var114 = v86Var8;
                                                s(w86Var, v86Var114, 0, v86Var114, 0);
                                                w86Var.d.e.m = w86Var.s();
                                                w86Var.e.e.m = w86Var.m();
                                            }
                                        }
                                    }
                                } else {
                                    v86Var6 = v86Var11;
                                    v86Var7 = v86Var5;
                                    if (v86Var6 == v86Var13) {
                                        v86Var8 = v86Var4;
                                        i = 1;
                                        if (v86Var10 == v86Var13) {
                                            if (i2 != i) {
                                                v86 v86Var115 = v86Var8;
                                                s(w86Var, v86Var115, 0, v86Var115, 0);
                                                w86Var.d.e.m = w86Var.s();
                                                w86Var.e.e.m = w86Var.m();
                                            } else {
                                                v86 v86Var116 = v86Var8;
                                                s(w86Var, v86Var116, 0, v86Var116, 0);
                                                w86Var.d.e.m = w86Var.s();
                                                w86Var.e.e.m = w86Var.m();
                                            }
                                        }
                                    } else {
                                        v86Var8 = v86Var4;
                                        i = 1;
                                        if (v86Var10 == v86Var13) {
                                            if (i2 != i) {
                                                v86 v86Var117 = v86Var8;
                                                s(w86Var, v86Var117, 0, v86Var117, 0);
                                                w86Var.d.e.m = w86Var.s();
                                                w86Var.e.e.m = w86Var.m();
                                            } else {
                                                v86 v86Var118 = v86Var8;
                                                s(w86Var, v86Var118, 0, v86Var118, 0);
                                                w86Var.d.e.m = w86Var.s();
                                                w86Var.e.e.m = w86Var.m();
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        iS = w86Var.s();
                        if (v86Var10 == v86Var14) {
                            iS = (x86Var.s() - j76Var4.g) - j76Var3.g;
                            v86Var10 = v86.FIXED;
                        }
                        iM = w86Var.m();
                        if (v86Var11 == v86Var14) {
                            iM = (x86Var.m() - j76Var2.g) - j76Var.g;
                            v86Var11 = v86.FIXED;
                        }
                        s(w86Var, v86Var10, iS, v86Var11, iM);
                        w86Var.d.e.d(w86Var.s());
                        w86Var.e.e.d(w86Var.m());
                        w86Var.a = true;
                    } else {
                        v86Var4 = v86Var3;
                        v86Var5 = v86Var2;
                        if (v86Var10 == v86Var13) {
                            v86Var6 = v86Var11;
                            v86Var7 = v86Var5;
                            if (v86Var6 == v86Var13) {
                                v86Var8 = v86Var4;
                                i = 1;
                                if (v86Var10 == v86Var13) {
                                    if (i2 != i) {
                                        v86 v86Var119 = v86Var8;
                                        s(w86Var, v86Var119, 0, v86Var119, 0);
                                        w86Var.d.e.m = w86Var.s();
                                        w86Var.e.e.m = w86Var.m();
                                    } else {
                                        v86 v86Var1110 = v86Var8;
                                        s(w86Var, v86Var1110, 0, v86Var1110, 0);
                                        w86Var.d.e.m = w86Var.s();
                                        w86Var.e.e.m = w86Var.m();
                                    }
                                }
                            } else {
                                v86Var8 = v86Var4;
                                i = 1;
                                if (v86Var10 == v86Var13) {
                                    if (i2 != i) {
                                        v86 v86Var1111 = v86Var8;
                                        s(w86Var, v86Var1111, 0, v86Var1111, 0);
                                        w86Var.d.e.m = w86Var.s();
                                        w86Var.e.e.m = w86Var.m();
                                    } else {
                                        v86 v86Var1112 = v86Var8;
                                        s(w86Var, v86Var1112, 0, v86Var1112, 0);
                                        w86Var.d.e.m = w86Var.s();
                                        w86Var.e.e.m = w86Var.m();
                                    }
                                }
                            }
                        } else {
                            v86Var6 = v86Var11;
                            v86Var7 = v86Var5;
                            if (v86Var6 == v86Var13) {
                                v86Var8 = v86Var4;
                                i = 1;
                                if (v86Var10 == v86Var13) {
                                    if (i2 != i) {
                                        v86 v86Var1113 = v86Var8;
                                        s(w86Var, v86Var1113, 0, v86Var1113, 0);
                                        w86Var.d.e.m = w86Var.s();
                                        w86Var.e.e.m = w86Var.m();
                                    } else {
                                        v86 v86Var1114 = v86Var8;
                                        s(w86Var, v86Var1114, 0, v86Var1114, 0);
                                        w86Var.d.e.m = w86Var.s();
                                        w86Var.e.e.m = w86Var.m();
                                    }
                                }
                            } else {
                                v86Var8 = v86Var4;
                                i = 1;
                                if (v86Var10 == v86Var13) {
                                    if (i2 != i) {
                                        v86 v86Var1115 = v86Var8;
                                        s(w86Var, v86Var1115, 0, v86Var1115, 0);
                                        w86Var.d.e.m = w86Var.s();
                                        w86Var.e.e.m = w86Var.m();
                                    } else {
                                        v86 v86Var1116 = v86Var8;
                                        s(w86Var, v86Var1116, 0, v86Var1116, 0);
                                        w86Var.d.e.m = w86Var.s();
                                        w86Var.e.e.m = w86Var.m();
                                    }
                                }
                            }
                        }
                    }
                }
                it = it2;
            }
        }
    }

    public void c() {
        x86 x86Var = (x86) this.d;
        ArrayList arrayList = (ArrayList) this.i;
        ArrayList<t230> arrayList2 = (ArrayList) this.f;
        arrayList2.clear();
        x86 x86Var2 = (x86) this.e;
        x86Var2.d.f();
        x86Var2.e.f();
        arrayList2.add(x86Var2.d);
        arrayList2.add(x86Var2.e);
        HashSet hashSet = null;
        for (w86 w86Var : x86Var2.u0) {
            if (w86Var instanceof ldf) {
                arrayList2.add(new mdf((ldf) w86Var));
            } else {
                if (w86Var.z()) {
                    if (w86Var.b == null) {
                        w86Var.b = new cd4(w86Var, 0);
                    }
                    if (hashSet == null) {
                        hashSet = new HashSet();
                    }
                    hashSet.add(w86Var.b);
                } else {
                    arrayList2.add(w86Var.d);
                }
                if (w86Var.A()) {
                    if (w86Var.c == null) {
                        w86Var.c = new cd4(w86Var, 1);
                    }
                    if (hashSet == null) {
                        hashSet = new HashSet();
                    }
                    hashSet.add(w86Var.c);
                } else {
                    arrayList2.add(w86Var.e);
                }
                if (w86Var instanceof knf) {
                    arrayList2.add(new jnf(w86Var));
                }
            }
        }
        if (hashSet != null) {
            arrayList2.addAll(hashSet);
        }
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            ((t230) it.next()).f();
        }
        for (t230 t230Var : arrayList2) {
            if (t230Var.b != x86Var2) {
                t230Var.d();
            }
        }
        arrayList.clear();
        j(x86Var.d, 0, arrayList);
        j(x86Var.e, 1, arrayList);
        this.b = false;
    }

    public int d(x86 x86Var, int i) {
        ArrayList arrayList = (ArrayList) this.i;
        int size = arrayList.size();
        long jMax = 0;
        for (int i2 = 0; i2 < size; i2++) {
            jMax = Math.max(jMax, ((qdu) arrayList.get(i2)).b(x86Var, i));
        }
        return (int) jMax;
    }

    public void e(boolean z) {
        fzq fzqVar = (fzq) this.f;
        cil cilVar = (cil) fzqVar.c;
        if (z) {
            bvh bvhVar = (bvh) this.d;
            if (bvhVar.Q > 0) {
                cilVar.i();
                cilVar.c(bvhVar);
                bvhVar.P = true;
            }
        }
        if (cilVar.d != 0) {
            Trace.beginSection("Compose:onPositionedCallbacks");
            try {
                fzqVar.h();
                Unit unit = Unit.a;
            } finally {
                Trace.endSection();
            }
        }
    }

    public void h() {
        cil cilVar = (cil) this.h;
        int i = cilVar.d;
        if (i != 0) {
            Object[] objArr = cilVar.b;
            for (int i2 = 0; i2 < i; i2++) {
                eok eokVar = (eok) objArr[i2];
                if (eokVar.a.I()) {
                    boolean z = eokVar.b;
                    bvh bvhVar = eokVar.a;
                    boolean z2 = eokVar.c;
                    if (z) {
                        bvh.V(bvhVar, z2, 2);
                    } else {
                        bvh.X(bvhVar, z2, 2);
                    }
                }
            }
            cilVar.i();
        }
    }

    public void i(bvh bvhVar) {
        cil cilVarA = bvhVar.A();
        Object[] objArr = cilVarA.b;
        int i = cilVarA.d;
        for (int i2 = 0; i2 < i; i2++) {
            bvh bvhVar2 = (bvh) objArr[i2];
            if (Intrinsics.f(bvhVar2.K(), Boolean.TRUE) && !bvhVar2.R) {
                if (((rt60) this.e).h(bvhVar2)) {
                    bvhVar2.L();
                }
                i(bvhVar2);
            }
        }
    }

    public void j(t230 t230Var, int i, ArrayList arrayList) {
        u39 u39Var = t230Var.h;
        u39 u39Var2 = t230Var.i;
        for (q39 q39Var : u39Var.k) {
            if (q39Var instanceof u39) {
                a((u39) q39Var, i, arrayList, null);
            } else if (q39Var instanceof t230) {
                a(((t230) q39Var).h, i, arrayList, null);
            }
        }
        for (q39 q39Var2 : u39Var2.k) {
            if (q39Var2 instanceof u39) {
                a((u39) q39Var2, i, arrayList, null);
            } else if (q39Var2 instanceof t230) {
                a(((t230) q39Var2).i, i, arrayList, null);
            }
        }
        if (i == 1) {
            for (q39 q39Var3 : ((fg20) t230Var).k.k) {
                if (q39Var3 instanceof u39) {
                    a((u39) q39Var3, i, arrayList, null);
                }
            }
        }
    }

    public void k(bvh bvhVar, boolean z) {
        if (!this.b) {
            gmg.b("forceMeasureTheSubtree should be executed during the measureAndLayout pass");
        }
        if (z ? bvhVar.H.e : bvhVar.r()) {
            gmg.a("node not yet measured");
        }
        l(bvhVar, z);
    }

    public void l(bvh bvhVar, boolean z) {
        jkj jkjVar;
        fz fzVarA;
        cil cilVarA = bvhVar.A();
        Object[] objArr = cilVarA.b;
        int i = cilVarA.d;
        for (int i2 = 0; i2 < i; i2++) {
            bvh bvhVar2 = (bvh) objArr[i2];
            if ((!z && (bvhVar2.s() == zuh.InMeasureBlock || bvhVar2.H.p.a().f())) || (z && (bvhVar2.t() == zuh.InMeasureBlock || ((jkjVar = bvhVar2.H.q) != null && (fzVarA = jkjVar.a()) != null && fzVarA.f())))) {
                boolean zK = j740.K(bvhVar2);
                fvh fvhVar = bvhVar2.H;
                if (zK && !z) {
                    if (fvhVar.e && ((rt60) this.e).h(bvhVar2)) {
                        y(bvhVar2, true);
                    } else {
                        k(bvhVar2, true);
                    }
                }
                if (z ? fvhVar.e : bvhVar2.r()) {
                    y(bvhVar2, z);
                }
                if (!(z ? fvhVar.e : bvhVar2.r())) {
                    l(bvhVar2, z);
                }
            }
        }
        if (z ? bvhVar.H.e : bvhVar.r()) {
            y(bvhVar, z);
        }
    }

    public Boolean o(Context context) {
        Boolean boolValueOf;
        ApplicationInfo applicationInfo;
        Bundle bundle;
        try {
            PackageManager packageManager = context.getPackageManager();
            boolValueOf = (packageManager == null || (applicationInfo = packageManager.getApplicationInfo(context.getPackageName(), 128)) == null || (bundle = applicationInfo.metaData) == null || !bundle.containsKey("firebase_crashlytics_collection_enabled")) ? null : Boolean.valueOf(applicationInfo.metaData.getBoolean("firebase_crashlytics_collection_enabled"));
        } catch (PackageManager.NameNotFoundException e) {
            Log.e("FirebaseCrashlytics", "Could not read data collection permission from manifest", e);
        }
        if (boolValueOf == null) {
            this.c = false;
            return null;
        }
        this.c = true;
        return Boolean.valueOf(Boolean.TRUE.equals(boolValueOf));
    }

    public synchronized boolean p() {
        boolean zH;
        Boolean bool = (Boolean) this.i;
        if (bool != null) {
            zH = bool.booleanValue();
        } else {
            try {
                zH = ((a3d) this.e).h();
            } catch (IllegalStateException unused) {
                zH = false;
            }
        }
        r(zH);
        return zH;
    }

    public void r(boolean z) {
        String str;
        String str2 = z ? "ENABLED" : "DISABLED";
        if (((Boolean) this.i) == null) {
            str = "global Firebase setting";
        } else {
            str = this.c ? "firebase_crashlytics_collection_enabled manifest flag" : "API";
        }
        String strK = u.k("Crashlytics automatic data collection ", str2, " by ", str, ".");
        if (Log.isLoggable("FirebaseCrashlytics", 3)) {
            Log.d("FirebaseCrashlytics", strK, null);
        }
    }

    public void s(w86 w86Var, v86 v86Var, int i, v86 v86Var2, int i2) {
        d83 d83Var = (d83) this.h;
        d83Var.a = v86Var;
        d83Var.b = v86Var2;
        d83Var.c = i;
        d83Var.d = i2;
        ((e83) this.g).b(w86Var, d83Var);
        w86Var.T(d83Var.e);
        w86Var.O(d83Var.f);
        w86Var.F = d83Var.h;
        w86Var.K(d83Var.g);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v1 */
    /* JADX WARN: Type inference failed for: r12v11 */
    /* JADX WARN: Type inference failed for: r12v12 */
    /* JADX WARN: Type inference failed for: r12v13 */
    /* JADX WARN: Type inference failed for: r12v2, types: [n7l] */
    /* JADX WARN: Type inference failed for: r12v3, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r12v4 */
    /* JADX WARN: Type inference failed for: r12v5 */
    /* JADX WARN: Type inference failed for: r12v6 */
    /* JADX WARN: Type inference failed for: r12v7 */
    /* JADX WARN: Type inference failed for: r12v8 */
    /* JADX WARN: Type inference failed for: r12v9, types: [n7l] */
    /* JADX WARN: Type inference failed for: r13v0 */
    /* JADX WARN: Type inference failed for: r13v1 */
    /* JADX WARN: Type inference failed for: r13v10 */
    /* JADX WARN: Type inference failed for: r13v11 */
    /* JADX WARN: Type inference failed for: r13v12 */
    /* JADX WARN: Type inference failed for: r13v2 */
    /* JADX WARN: Type inference failed for: r13v3 */
    /* JADX WARN: Type inference failed for: r13v4, types: [cil] */
    /* JADX WARN: Type inference failed for: r13v6 */
    /* JADX WARN: Type inference failed for: r13v7, types: [cil] */
    /* JADX WARN: Type inference failed for: r13v8 */
    /* JADX WARN: Type inference failed for: r13v9 */
    /* JADX WARN: Type inference failed for: r14v4 */
    public boolean t(u31 u31Var) {
        boolean z;
        ?? T0;
        boolean z2;
        bvh bvhVar;
        boolean z3;
        boolean zY;
        rt60 rt60Var = (rt60) this.e;
        un8 un8Var = (un8) rt60Var.b;
        bvh bvhVar2 = (bvh) this.d;
        if (!bvhVar2.I()) {
            gmg.a("performMeasureAndLayout called with unattached root");
        }
        if (!bvhVar2.J()) {
            gmg.a("performMeasureAndLayout called with unplaced root");
        }
        if (this.b) {
            gmg.a("performMeasureAndLayout called during measure layout");
        }
        int i = 0;
        if (((b96) this.i) != null) {
            this.b = true;
            this.c = true;
            try {
                if (rt60Var.t()) {
                    z = false;
                    while (true) {
                        un8 un8Var2 = (un8) rt60Var.d;
                        qsw qswVar = (qsw) un8Var2.c;
                        un8 un8Var3 = (un8) rt60Var.c;
                        qsw qswVar2 = (qsw) un8Var3.c;
                        if (!((qsw) un8Var.c).isEmpty()) {
                            bvhVar = (bvh) ((qsw) un8Var.c).first();
                            un8Var.M(bvhVar);
                            z3 = bvhVar.i != null;
                            z2 = false;
                        } else if (!qswVar2.isEmpty()) {
                            bvhVar = (bvh) qswVar2.first();
                            un8Var3.M(bvhVar);
                            z3 = bvhVar.i != null;
                            z2 = true;
                        } else {
                            if (qswVar.isEmpty()) {
                                break;
                            }
                            bvh bvhVar3 = (bvh) qswVar.first();
                            un8Var2.M(bvhVar3);
                            z2 = true;
                            bvhVar = bvhVar3;
                            z3 = false;
                        }
                        if (z2) {
                            zY = x(bvhVar, z3);
                        } else {
                            zY = y(bvhVar, z3);
                            if (bvhVar.H.f) {
                                rt60Var.a(bvhVar, szg.LookaheadPlacement);
                            }
                            if (bvhVar.q()) {
                                rt60Var.a(bvhVar, szg.Placement);
                            }
                        }
                        if (bvhVar == bvhVar2 && zY) {
                            z = true;
                        }
                    }
                    if (u31Var != null) {
                        u31Var.invoke();
                    }
                } else {
                    z = false;
                }
                this.b = false;
                this.c = false;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    this.b = false;
                    this.c = false;
                    throw th2;
                }
            }
        } else {
            z = false;
        }
        cil cilVar = (cil) this.g;
        Object[] objArr = cilVar.b;
        int i2 = cilVar.d;
        int i3 = 0;
        while (i3 < i2) {
            xs2 xs2Var = ((bvh) objArr[i3]).G;
            smg smgVar = (smg) xs2Var.d;
            boolean zG = y4n.g(4194304);
            n7l n7lVar = smgVar.T;
            if (zG || (n7lVar = n7lVar.f) != null) {
                rdt rdtVar = w4n.O;
                n7l n7lVarK1 = smgVar.k1(zG);
                while (n7lVarK1 != null && (n7lVarK1.e & 4194304) != 0) {
                    if ((n7lVarK1.d & 4194304) != 0) {
                        ?? r12 = n7lVarK1;
                        ?? cilVar2 = 0;
                        while (r12 != 0) {
                            if (r12 instanceof euh) {
                                ((euh) r12).a0((smg) xs2Var.d);
                            } else {
                                if ((r12.d & 4194304) != 0 && (r12 instanceof du8)) {
                                    n7l n7lVar2 = ((du8) r12).q;
                                    int i4 = i;
                                    T0 = r12;
                                    cilVar2 = cilVar2;
                                    while (n7lVar2 != null) {
                                        if ((n7lVar2.d & 4194304) != 0) {
                                            i4++;
                                            cilVar2 = cilVar2;
                                            if (i4 == 1) {
                                                T0 = n7lVar2;
                                            } else {
                                                if (cilVar2 == 0) {
                                                    cilVar2 = new cil(new n7l[16]);
                                                }
                                                if (T0 != 0) {
                                                    cilVar2.c(T0);
                                                    T0 = 0;
                                                }
                                                cilVar2.c(n7lVar2);
                                            }
                                        }
                                        n7lVar2 = n7lVar2.g;
                                        T0 = T0;
                                        cilVar2 = cilVar2;
                                    }
                                    if (i4 == 1) {
                                    }
                                }
                                i = 0;
                                r12 = T0;
                                cilVar2 = cilVar2;
                            }
                            T0 = ln1.t0(cilVar2);
                            i = 0;
                            r12 = T0;
                            cilVar2 = cilVar2;
                        }
                    }
                    if (n7lVarK1 == n7lVar) {
                        break;
                    }
                    n7lVarK1 = n7lVarK1.g;
                    i = 0;
                }
            }
            i3++;
            i = 0;
        }
        cilVar.i();
        return z;
    }

    public String toString() {
        switch (this.a) {
            case 2:
                Map map = (Map) this.i;
                Long l = (Long) this.h;
                Long l2 = (Long) this.g;
                Long l3 = (Long) this.f;
                Long l4 = (Long) this.e;
                ArrayList arrayList = new ArrayList();
                if (this.b) {
                    arrayList.add("isRegularFile");
                }
                if (this.c) {
                    arrayList.add("isDirectory");
                }
                if (l4 != null) {
                    arrayList.add("byteCount=" + l4);
                }
                if (l3 != null) {
                    arrayList.add("createdAt=" + l3);
                }
                if (l2 != null) {
                    arrayList.add("lastModifiedAt=" + l2);
                }
                if (l != null) {
                    arrayList.add("lastAccessedAt=" + l);
                }
                if (!map.isEmpty()) {
                    arrayList.add("extras=" + map);
                }
                return CollectionsKt.b0(arrayList, ", ", "FileMetadata(", ")", null, 56);
            default:
                return super.toString();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v2, types: [n7l] */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v5, types: [n7l] */
    /* JADX WARN: Type inference failed for: r7v6, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v7 */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r7v9 */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v3, types: [cil] */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX WARN: Type inference failed for: r8v6, types: [cil] */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Type inference failed for: r8v9 */
    /* JADX WARN: Type inference failed for: r9v6 */
    public void u(bvh bvhVar, long j) {
        bvh bvhVar2 = (bvh) this.d;
        boolean z = bvhVar.R;
        fvh fvhVar = bvhVar.H;
        if (z) {
            return;
        }
        if (bvhVar == bvhVar2) {
            gmg.a("measureAndLayout called on root");
        }
        if (!bvhVar2.I()) {
            gmg.a("performMeasureAndLayout called with unattached root");
        }
        if (!bvhVar2.J()) {
            gmg.a("performMeasureAndLayout called with unplaced root");
        }
        if (this.b) {
            gmg.a("performMeasureAndLayout called during measure layout");
        }
        if (((b96) this.i) != null) {
            this.b = true;
            this.c = false;
            try {
                rt60 rt60Var = (rt60) this.e;
                ((un8) rt60Var.b).M(bvhVar);
                ((un8) rt60Var.c).M(bvhVar);
                ((un8) rt60Var.d).M(bvhVar);
                if (f(bvhVar, new b96(j)) || fvhVar.f) {
                    if (Intrinsics.f(bvhVar.K(), Boolean.TRUE)) {
                        bvhVar.L();
                    }
                }
                i(bvhVar);
                g(bvhVar, new b96(j));
                if (bvhVar.q() && bvhVar.J()) {
                    if (bvhVar.D == zuh.NotUsed) {
                        bvhVar.g();
                    }
                    fvhVar.p.e1();
                    fzq fzqVar = (fzq) this.f;
                    if (bvhVar.Q > 0) {
                        ((cil) fzqVar.c).c(bvhVar);
                        bvhVar.P = true;
                    }
                }
                h();
                this.b = false;
                this.c = false;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    this.b = false;
                    this.c = false;
                    throw th2;
                }
            }
        }
        cil cilVar = (cil) this.g;
        Object[] objArr = cilVar.b;
        int i = cilVar.d;
        for (int i2 = 0; i2 < i; i2++) {
            xs2 xs2Var = ((bvh) objArr[i2]).G;
            smg smgVar = (smg) xs2Var.d;
            boolean zG = y4n.g(4194304);
            n7l n7lVar = smgVar.T;
            if (zG || (n7lVar = n7lVar.f) != null) {
                rdt rdtVar = w4n.O;
                for (n7l n7lVarK1 = smgVar.k1(zG); n7lVarK1 != null && (n7lVarK1.e & 4194304) != 0; n7lVarK1 = n7lVarK1.g) {
                    if ((n7lVarK1.d & 4194304) != 0) {
                        ?? T0 = n7lVarK1;
                        ?? cilVar2 = 0;
                        while (T0 != 0) {
                            if (T0 instanceof euh) {
                                ((euh) T0).a0((smg) xs2Var.d);
                            } else if ((T0.d & 4194304) != 0 && (T0 instanceof du8)) {
                                n7l n7lVar2 = ((du8) T0).q;
                                int i3 = 0;
                                T0 = T0;
                                cilVar2 = cilVar2;
                                while (n7lVar2 != null) {
                                    if ((n7lVar2.d & 4194304) != 0) {
                                        i3++;
                                        cilVar2 = cilVar2;
                                        if (i3 == 1) {
                                            T0 = n7lVar2;
                                        } else {
                                            if (cilVar2 == 0) {
                                                cilVar2 = new cil(new n7l[16]);
                                            }
                                            if (T0 != 0) {
                                                cilVar2.c(T0);
                                                T0 = 0;
                                            }
                                            cilVar2.c(n7lVar2);
                                        }
                                    }
                                    n7lVar2 = n7lVar2.g;
                                    T0 = T0;
                                    cilVar2 = cilVar2;
                                }
                                if (i3 == 1) {
                                }
                            }
                            T0 = ln1.t0(cilVar2);
                        }
                    }
                    if (n7lVarK1 == n7lVar) {
                        break;
                    }
                }
            }
        }
        cilVar.i();
    }

    public void v() {
        bvh bvhVar = (bvh) this.d;
        rt60 rt60Var = (rt60) this.e;
        if (rt60Var.t()) {
            if (!bvhVar.I()) {
                gmg.a("performMeasureAndLayout called with unattached root");
            }
            if (!bvhVar.J()) {
                gmg.a("performMeasureAndLayout called with unplaced root");
            }
            if (this.b) {
                gmg.a("performMeasureAndLayout called during measure layout");
            }
            if (((b96) this.i) != null) {
                this.b = true;
                this.c = false;
                try {
                    if ((((qsw) ((un8) rt60Var.d).c).isEmpty() || ((qsw) ((un8) rt60Var.b).c).isEmpty()) ? false : true) {
                        if (bvhVar.i != null) {
                            A(bvhVar, true);
                        } else {
                            z(bvhVar);
                        }
                    }
                    A(bvhVar, false);
                    this.b = false;
                    this.c = false;
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        this.b = false;
                        this.c = false;
                        throw th2;
                    }
                }
            }
        }
    }

    public void w() {
        c78 c78Var;
        r73 r73Var;
        for (w86 w86Var : ((x86) this.d).u0) {
            if (!w86Var.a) {
                v86[] v86VarArr = w86Var.U;
                boolean z = false;
                v86 v86Var = v86VarArr[0];
                v86 v86Var2 = v86VarArr[1];
                int i = w86Var.s;
                int i2 = w86Var.t;
                v86 v86Var3 = v86.WRAP_CONTENT;
                boolean z2 = v86Var == v86Var3 || (v86Var == v86.MATCH_CONSTRAINT && i == 1);
                if (v86Var2 == v86Var3 || (v86Var2 == v86.MATCH_CONSTRAINT && i2 == 1)) {
                    z = true;
                }
                hg9 hg9Var = w86Var.d.e;
                boolean z3 = hg9Var.j;
                hg9 hg9Var2 = w86Var.e.e;
                boolean z4 = hg9Var2.j;
                if (z3 && z4) {
                    v86 v86Var4 = v86.FIXED;
                    c78Var = this;
                    c78Var.s(w86Var, v86Var4, hg9Var.g, v86Var4, hg9Var2.g);
                    w86Var.a = true;
                } else if (z3 && z) {
                    c78Var = this;
                    c78Var.s(w86Var, v86.FIXED, hg9Var.g, v86Var3, hg9Var2.g);
                    v86 v86Var5 = v86.MATCH_CONSTRAINT;
                    fg20 fg20Var = w86Var.e;
                    if (v86Var2 == v86Var5) {
                        fg20Var.e.m = w86Var.m();
                    } else {
                        fg20Var.e.d(w86Var.m());
                        w86Var.a = true;
                    }
                } else {
                    c78Var = this;
                    if (z4 && z2) {
                        c78Var.s(w86Var, v86Var3, hg9Var.g, v86.FIXED, hg9Var2.g);
                        v86 v86Var6 = v86.MATCH_CONSTRAINT;
                        y0g y0gVar = w86Var.d;
                        if (v86Var == v86Var6) {
                            y0gVar.e.m = w86Var.s();
                        } else {
                            y0gVar.e.d(w86Var.s());
                            w86Var.a = true;
                        }
                    }
                }
                if (w86Var.a && (r73Var = w86Var.e.l) != null) {
                    r73Var.d(w86Var.c0);
                }
                this = c78Var;
            }
        }
    }

    public boolean x(bvh bvhVar, boolean z) {
        b96 b96Var;
        bvh bvhVarW;
        bvh bvhVar2 = (bvh) this.d;
        boolean z2 = bvhVar.R;
        fvh fvhVar = bvhVar.H;
        boolean zF = false;
        if (!z2 && q(bvhVar)) {
            if (bvhVar == bvhVar2) {
                b96Var = (b96) this.i;
                b96Var.getClass();
            } else {
                b96Var = null;
            }
            if (z) {
                zF = fvhVar.e ? f(bvhVar, b96Var) : false;
                if ((zF || fvhVar.f) && Intrinsics.f(bvhVar.K(), Boolean.TRUE)) {
                    bvhVar.L();
                }
            } else {
                boolean zG = bvhVar.r() ? g(bvhVar, b96Var) : false;
                if (bvhVar.q() && (bvhVar == bvhVar2 || ((bvhVarW = bvhVar.w()) != null && bvhVarW.J() && fvhVar.p.T0()))) {
                    zuh zuhVar = bvhVar.D;
                    if (bvhVar == bvhVar2) {
                        if (zuhVar == zuh.NotUsed) {
                            bvhVar.g();
                        }
                        bvh bvhVarW2 = bvhVar.w();
                        (bvhVarW2 != null ? ((smg) bvhVarW2.G.d).m : ((a41) evh.a(bvhVar)).getPlacementScope()).r(fvhVar.p, 0, 0, 0.0f);
                    } else {
                        if (zuhVar == zuh.NotUsed) {
                            bvhVar.g();
                        }
                        fvhVar.p.e1();
                    }
                    fzq fzqVar = (fzq) this.f;
                    if (bvhVar.Q > 0) {
                        ((cil) fzqVar.c).c(bvhVar);
                        bvhVar.P = true;
                    }
                }
                zF = zG;
            }
            h();
        }
        return zF;
    }

    public boolean y(bvh bvhVar, boolean z) {
        b96 b96Var;
        boolean zG = false;
        if (!bvhVar.R && q(bvhVar)) {
            if (bvhVar == ((bvh) this.d)) {
                b96Var = (b96) this.i;
                b96Var.getClass();
            } else {
                b96Var = null;
            }
            if (z) {
                if (bvhVar.H.e) {
                    zG = f(bvhVar, b96Var);
                }
            } else if (bvhVar.r()) {
                zG = g(bvhVar, b96Var);
            }
            h();
        }
        return zG;
    }

    public void z(bvh bvhVar) {
        cil cilVarA = bvhVar.A();
        Object[] objArr = cilVarA.b;
        int i = cilVarA.d;
        for (int i2 = 0; i2 < i; i2++) {
            bvh bvhVar2 = (bvh) objArr[i2];
            if (bvhVar2.s() == zuh.InMeasureBlock || bvhVar2.H.p.a().f()) {
                if (j740.K(bvhVar2)) {
                    A(bvhVar2, true);
                } else {
                    z(bvhVar2);
                }
            }
        }
    }

    public c78(bvh bvhVar) {
        this.a = (byte) 3;
        this.d = bvhVar;
        this.e = new rt60((byte) 18);
        this.f = new fzq((byte) 16);
        this.g = new cil(new bvh[16]);
        this.h = new cil(new eok[16]);
    }

    public c78(x86 x86Var) {
        this.a = (byte) 1;
        this.b = true;
        this.c = true;
        this.f = new ArrayList();
        new ArrayList();
        this.g = null;
        this.h = new d83();
        this.i = new ArrayList();
        this.d = x86Var;
        this.e = x86Var;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public c78(boolean z, boolean z2, oqp oqpVar, Long l, Long l2, Long l3, Long l4) {
        this.a = (byte) 2;
        aaa aaaVar = aaa.b;
        aaaVar.getClass();
        this(z, z2, oqpVar, l, l2, l3, l4, aaaVar);
    }

    public c78(boolean z, boolean z2, oqp oqpVar, Long l, Long l2, Long l3, Long l4, Map map) {
        this.a = (byte) 2;
        map.getClass();
        this.b = z;
        this.c = z2;
        this.d = oqpVar;
        this.e = l;
        this.f = l2;
        this.g = l3;
        this.h = l4;
        this.i = sjk.m(map);
    }
}
