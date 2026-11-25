package defpackage;

import android.os.Handler;
import androidx.compose.runtime.b;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class pvh implements sj5 {
    public final bvh b;
    public wl5 c;
    public jhx d;
    public int e;
    public int f;
    public final nhl g;
    public final nhl h;
    public final jvh i;
    public final gvh j;
    public final nhl k;
    public final ihx l;
    public final nhl m;
    public final cil n;
    public int o;
    public int p;
    public final String q;

    public pvh(bvh bvhVar, jhx jhxVar) {
        this.b = bvhVar;
        this.d = jhxVar;
        long[] jArr = juu.a;
        this.g = new nhl();
        this.h = new nhl();
        this.i = new jvh(this);
        this.j = new gvh(this);
        this.k = new nhl();
        this.l = new ihx();
        this.m = new nhl();
        this.n = new cil(new Object[16]);
        this.q = "Asking for intrinsic measurements of SubcomposeLayout layouts is not supported. This includes components that are built on top of SubcomposeLayout, such as lazy lists, BoxWithConstraints, TabRow, etc. To mitigate this:\n- if intrinsic measurements are used to achieve 'match parent' sizing, consider replacing the parent of the component with a custom layout which controls the order in which children are measured, making intrinsic measurement not needed\n- adding a size modifier to the component, in order to fast return the queried intrinsic measurement.";
    }

    public static void c(hvh hvhVar) {
        asp aspVar = hvhVar.f;
        if (aspVar != null) {
            aspVar.c();
            hvhVar.f = null;
            cm5 cm5Var = hvhVar.c;
            if (cm5Var != null) {
                cm5Var.dispose();
            }
            hvhVar.c = null;
        }
    }

    @Override // defpackage.sj5
    public final void a() {
        j(true);
    }

    public final void b(hvh hvhVar, boolean z) {
        asp aspVar = hvhVar.f;
        if (aspVar != null) {
            wpw wpwVarV = eo1.v();
            Function1 function1E = wpwVarV != null ? wpwVarV.e() : null;
            wpw wpwVarC = eo1.C(wpwVarV);
            try {
                bvh bvhVar = this.b;
                bvhVar.r = true;
                if (z) {
                    while (!aspVar.f()) {
                        try {
                            aspVar.j(new ktg((byte) 12));
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
                aspVar.a();
                hvhVar.f = null;
                Unit unit = Unit.a;
                bvhVar.r = false;
                eo1.H(wpwVarV, wpwVarC, function1E);
            } catch (Throwable th2) {
                eo1.H(wpwVarV, wpwVarC, function1E);
                throw th2;
            }
        }
    }

    public final chx d(Object obj) {
        return !this.b.I() ? new nvh() : new ovh(this, obj);
    }

    @Override // defpackage.sj5
    public final void e() {
        j(false);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x004d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:17:0x004f A[LOOP:0: B:5:0x0014->B:17:0x004f, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:21:0x0052 A[EDGE_INSN: B:21:0x0052->B:18:0x0052 BREAK  A[LOOP:0: B:5:0x0014->B:17:0x004f], SYNTHETIC] */
    @Override // defpackage.sj5
    public final void f() {
        cm5 cm5Var;
        bvh bvhVar = this.b;
        bvhVar.r = true;
        nhl nhlVar = this.g;
        Object[] objArr = nhlVar.c;
        long[] jArr = nhlVar.a;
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
                        if ((255 & j) < 128 && (cm5Var = ((hvh) objArr[(i << 3) + i3]).c) != null) {
                            cm5Var.dispose();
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
        bvhVar.S();
        Unit unit = Unit.a;
        bvhVar.r = false;
        nhlVar.a();
        this.h.a();
        this.p = 0;
        this.o = 0;
        this.k.a();
        i();
    }

    public final void g(int i) {
        boolean z;
        boolean z2 = false;
        this.o = 0;
        List listP = this.b.p();
        ail ailVar = (ail) listP;
        int i2 = (ailVar.b.d - this.p) - 1;
        if (i <= i2) {
            this.l.clear();
            if (i <= i2) {
                int i3 = i;
                while (true) {
                    Object objG = this.g.g((bvh) ailVar.get(i3));
                    objG.getClass();
                    this.l.b.a(((hvh) objG).a);
                    if (i3 == i2) {
                        break;
                    } else {
                        i3++;
                    }
                }
            }
            this.d.d(this.l);
            wpw wpwVarV = eo1.v();
            Function1 function1E = wpwVarV != null ? wpwVarV.e() : null;
            wpw wpwVarC = eo1.C(wpwVarV);
            z = false;
            while (i2 >= i) {
                try {
                    bvh bvhVar = (bvh) ((ail) listP).get(i2);
                    Object objG2 = this.g.g(bvhVar);
                    objG2.getClass();
                    hvh hvhVar = (hvh) objG2;
                    Object obj = hvhVar.a;
                    if (this.l.b.d(obj)) {
                        this.o++;
                        if (((Boolean) ((nqw) hvhVar.g).getValue()).booleanValue()) {
                            lok lokVar = bvhVar.H.p;
                            zuh zuhVar = zuh.NotUsed;
                            lokVar.h1(zuhVar);
                            jkj jkjVar = bvhVar.H.q;
                            if (jkjVar != null) {
                                jkjVar.c1(zuhVar);
                            }
                            m(hvhVar, false);
                            if (hvhVar.h) {
                                z = true;
                            }
                        }
                    } else {
                        bvh bvhVar2 = this.b;
                        bvhVar2.r = true;
                        this.g.j(bvhVar);
                        cm5 cm5Var = hvhVar.c;
                        if (cm5Var != null) {
                            cm5Var.dispose();
                        }
                        this.b.T(i2, 1);
                        Unit unit = Unit.a;
                        bvhVar2.r = false;
                    }
                    this.h.j(obj);
                    i2--;
                } catch (Throwable th) {
                    eo1.H(wpwVarV, wpwVarC, function1E);
                    throw th;
                }
            }
            Unit unit2 = Unit.a;
            eo1.H(wpwVarV, wpwVarC, function1E);
        } else {
            z = false;
        }
        if (z) {
            synchronized (cqw.c) {
                ohl ohlVar = cqw.j.h;
                if (ohlVar != null && ohlVar.h()) {
                    z2 = true;
                }
            }
            if (z2) {
                cqw.c();
            }
        }
        i();
    }

    public final void h(Object obj) {
        i();
        bvh bvhVar = (bvh) this.k.j(obj);
        bvh bvhVar2 = this.b;
        if (bvhVar != null) {
            if (this.p <= 0) {
                gmg.b("No pre-composed items to dispose");
            }
            int iK = ((ail) bvhVar2.p()).b.k(bvhVar);
            if (iK < ((ail) bvhVar2.p()).b.d - this.p) {
                gmg.b("Item is not in pre-composed item range");
            }
            this.o++;
            this.p--;
            hvh hvhVar = (hvh) this.g.g(bvhVar);
            if (hvhVar != null) {
                c(hvhVar);
            }
            int i = (((ail) bvhVar2.p()).b.d - this.p) - this.o;
            k(iK, i);
            g(i);
        }
        if (this.n.j(obj)) {
            bvh.X(bvhVar2, true, 6);
        }
    }

    public final void i() {
        int i = ((ail) this.b.p()).b.d;
        nhl nhlVar = this.g;
        if (nhlVar.e != i) {
            gmg.a("Inconsistency between the count of nodes tracked by the state (" + nhlVar.e + ") and the children count on the SubcomposeLayout (" + i + "). Are you trying to use the state of the disposed SubcomposeLayout?");
        }
        if ((i - this.o) - this.p < 0) {
            StringBuilder sbO = fbu.o(i, "Incorrect state. Total children ", ". Reusable children ");
            sbO.append(this.o);
            sbO.append(". Precomposed children ");
            sbO.append(this.p);
            gmg.a(sbO.toString());
        }
        nhl nhlVar2 = this.k;
        if (nhlVar2.e == this.p) {
            return;
        }
        gmg.a("Incorrect state. Precomposed children " + this.p + ". Map size " + nhlVar2.e);
    }

    public final void j(boolean z) {
        this.p = 0;
        this.k.a();
        List listP = this.b.p();
        int i = ((ail) listP).b.d;
        if (this.o != i) {
            this.o = i;
            wpw wpwVarV = eo1.v();
            Function1 function1E = wpwVarV != null ? wpwVarV.e() : null;
            wpw wpwVarC = eo1.C(wpwVarV);
            for (int i2 = 0; i2 < i; i2++) {
                try {
                    bvh bvhVar = (bvh) ((ail) listP).get(i2);
                    hvh hvhVar = (hvh) this.g.g(bvhVar);
                    if (hvhVar != null && ((Boolean) ((nqw) hvhVar.g).getValue()).booleanValue()) {
                        lok lokVar = bvhVar.H.p;
                        zuh zuhVar = zuh.NotUsed;
                        lokVar.h1(zuhVar);
                        jkj jkjVar = bvhVar.H.q;
                        if (jkjVar != null) {
                            jkjVar.c1(zuhVar);
                        }
                        m(hvhVar, z);
                        hvhVar.a = jq6.d;
                    }
                } catch (Throwable th) {
                    eo1.H(wpwVarV, wpwVarC, function1E);
                    throw th;
                }
            }
            Unit unit = Unit.a;
            eo1.H(wpwVarV, wpwVarC, function1E);
            this.h.a();
        }
        i();
    }

    public final void k(int i, int i2) {
        bvh bvhVar = this.b;
        bvhVar.r = true;
        bvhVar.M(i, i2, 1);
        Unit unit = Unit.a;
        bvhVar.r = false;
    }

    public final void l(Object obj, Function2 function2, boolean z) {
        bvh bvhVar = this.b;
        if (bvhVar.I()) {
            i();
            if (this.h.c(obj)) {
                return;
            }
            this.m.j(obj);
            nhl nhlVar = this.k;
            Object objG = nhlVar.g(obj);
            if (objG == null) {
                objG = o(obj);
                if (objG != null) {
                    k(((ail) bvhVar.p()).b.k(objG), ((ail) bvhVar.p()).b.d);
                    this.p++;
                } else {
                    int i = ((ail) bvhVar.p()).b.d;
                    bvh bvhVar2 = new bvh(2);
                    bvhVar.r = true;
                    bvhVar.C(i, bvhVar2);
                    Unit unit = Unit.a;
                    bvhVar.r = false;
                    this.p++;
                    objG = bvhVar2;
                }
                nhlVar.l(obj, objG);
            }
            n((bvh) objG, obj, z, function2);
        }
    }

    public final void m(hvh hvhVar, boolean z) {
        cm5 cm5Var;
        if (z || !hvhVar.h) {
            hvhVar.g = b.d(Boolean.FALSE, vlf.t);
        } else {
            ((nqw) hvhVar.g).setValue(Boolean.FALSE);
        }
        if (hvhVar.f != null) {
            c(hvhVar);
            return;
        }
        if (z) {
            cm5 cm5Var2 = hvhVar.c;
            if (cm5Var2 != null) {
                cm5Var2.o();
                return;
            }
            return;
        }
        uco ucoVarM9getOutOfFrameExecutor = ((a41) evh.a(this.b)).m9getOutOfFrameExecutor();
        if (ucoVarM9getOutOfFrameExecutor == null) {
            if (hvhVar.h || (cm5Var = hvhVar.c) == null) {
                return;
            }
            cm5Var.o();
            return;
        }
        ca6 ca6Var = new ca6(hvhVar, (byte) 25);
        a41 a41Var = (a41) ucoVarM9getOutOfFrameExecutor;
        x42 x42Var = a41Var.j;
        boolean zIsEmpty = x42Var.isEmpty();
        x42Var.addLast(ca6Var);
        if (zIsEmpty) {
            Handler handler = a41Var.getHandler();
            if (handler != null) {
                handler.postAtFrontOfQueue(a41Var.k);
            } else {
                k530.l("schedule is called when outOfFrameExecutor is not available (view is detached)");
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:57:0x0094 A[Catch: all -> 0x008f, TryCatch #1 {all -> 0x008f, blocks: (B:44:0x0078, B:48:0x0085, B:59:0x009d, B:61:0x00af, B:64:0x00c3, B:66:0x00c7, B:72:0x00fc, B:67:0x00d4, B:68:0x00df, B:70:0x00e3, B:71:0x00f9, B:62:0x00b2, B:57:0x0094, B:58:0x0099, B:75:0x0108, B:76:0x0112), top: B:81:0x0078 }] */
    /* JADX WARN: Code duplicated, block: B:58:0x0099 A[Catch: all -> 0x008f, TryCatch #1 {all -> 0x008f, blocks: (B:44:0x0078, B:48:0x0085, B:59:0x009d, B:61:0x00af, B:64:0x00c3, B:66:0x00c7, B:72:0x00fc, B:67:0x00d4, B:68:0x00df, B:70:0x00e3, B:71:0x00f9, B:62:0x00b2, B:57:0x0094, B:58:0x0099, B:75:0x0108, B:76:0x0112), top: B:81:0x0078 }] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void n(bvh bvhVar, Object obj, boolean z, Function2 function2) {
        boolean z2;
        nhl nhlVar = this.g;
        Object objG = nhlVar.g(bvhVar);
        Object obj2 = objG;
        if (objG == null) {
            gh5 gh5Var = si5.a;
            hvh hvhVar = new hvh();
            hvhVar.a = obj;
            hvhVar.b = gh5Var;
            hvhVar.c = null;
            hvhVar.g = b.d(Boolean.TRUE, vlf.t);
            nhlVar.l(bvhVar, hvhVar);
            obj2 = hvhVar;
        }
        hvh hvhVar2 = (hvh) obj2;
        boolean z3 = hvhVar2.b != function2;
        if (hvhVar2.f != null) {
            if (z3) {
                c(hvhVar2);
            } else if (z) {
                return;
            } else {
                b(hvhVar2, true);
            }
        }
        cm5 cm5Var = hvhVar2.c;
        if (cm5Var != null) {
            synchronized (cm5Var.e) {
                z2 = cm5Var.o.e > 0;
            }
        } else {
            z2 = true;
        }
        if (z3 || z2 || hvhVar2.d) {
            hvhVar2.b = function2;
            if (hvhVar2.f != null) {
                gmg.a("new subcompose call while paused composition is still active");
            }
            wpw wpwVarV = eo1.v();
            Function1 function1E = wpwVarV != null ? wpwVarV.e() : null;
            wpw wpwVarC = eo1.C(wpwVarV);
            try {
                bvh bvhVar2 = this.b;
                bvhVar2.r = true;
                cm5 cm5VarB = hvhVar2.c;
                wl5 wl5Var = this.c;
                if (wl5Var == null) {
                    gmg.c("parent composition reference not set");
                    throw new KotlinNothingValueException();
                }
                byte b = 3;
                if (cm5VarB != null) {
                    if (cm5VarB.x == 3) {
                        if (z) {
                            cm5VarB = mri.A(bvhVar, wl5Var);
                        } else {
                            cm5VarB = mri.B(bvhVar, wl5Var);
                        }
                    }
                } else if (z) {
                    cm5VarB = mri.A(bvhVar, wl5Var);
                } else {
                    cm5VarB = mri.B(bvhVar, wl5Var);
                }
                hvhVar2.c = cm5VarB;
                Function2 gh5Var2 = hvhVar2.b;
                if (((a41) evh.a(this.b)).m9getOutOfFrameExecutor() != null) {
                    hvhVar2.h = false;
                } else {
                    hvhVar2.h = true;
                    gh5Var2 = new gh5(true, 1524156494, new w41(hvhVar2, gh5Var2, b));
                }
                if (z) {
                    if (hvhVar2.e) {
                        cm5VarB.l();
                        cm5VarB.s();
                        hvhVar2.f = cm5VarB.n(true, gh5Var2);
                    } else {
                        hvhVar2.f = cm5VarB.n(cm5VarB.l(), gh5Var2);
                    }
                } else if (hvhVar2.e) {
                    cm5VarB.l();
                    cm5VarB.s();
                    wce wceVar = cm5VarB.w;
                    wceVar.K0();
                    cm5VarB.y = gh5Var2;
                    cm5VarB.b.a(cm5VarB, gh5Var2);
                    wceVar.G();
                } else {
                    cm5VarB.A(gh5Var2);
                }
                hvhVar2.e = false;
                Unit unit = Unit.a;
                bvhVar2.r = false;
                eo1.H(wpwVarV, wpwVarC, function1E);
                hvhVar2.d = false;
            } catch (Throwable th) {
                eo1.H(wpwVarV, wpwVarC, function1E);
                throw th;
            }
        }
    }

    public final bvh o(Object obj) {
        nhl nhlVar;
        int i;
        if (this.o == 0) {
            return null;
        }
        ail ailVar = (ail) this.b.p();
        int i2 = ailVar.b.d - this.p;
        int i3 = i2 - this.o;
        int i4 = i2 - 1;
        int i5 = i4;
        while (true) {
            nhlVar = this.g;
            if (i5 < i3) {
                i = -1;
                break;
            }
            Object objG = nhlVar.g((bvh) ailVar.get(i5));
            objG.getClass();
            if (Intrinsics.f(((hvh) objG).a, obj)) {
                i = i5;
                break;
            }
            i5--;
        }
        if (i == -1) {
            while (true) {
                if (i4 < i3) {
                    i5 = i4;
                    break;
                }
                Object objG2 = nhlVar.g((bvh) ailVar.get(i4));
                objG2.getClass();
                hvh hvhVar = (hvh) objG2;
                Object obj2 = hvhVar.a;
                if (obj2 == jq6.d || this.d.e(obj, obj2)) {
                    hvhVar.a = obj;
                    i5 = i4;
                    i = i5;
                    break;
                }
                i4--;
            }
        }
        if (i == -1) {
            return null;
        }
        if (i5 != i3) {
            k(i5, i3);
        }
        this.o--;
        bvh bvhVar = (bvh) ailVar.get(i3);
        Object objG3 = nhlVar.g(bvhVar);
        objG3.getClass();
        hvh hvhVar2 = (hvh) objG3;
        hvhVar2.g = b.d(Boolean.TRUE, vlf.t);
        hvhVar2.e = true;
        hvhVar2.d = true;
        return bvhVar;
    }
}
