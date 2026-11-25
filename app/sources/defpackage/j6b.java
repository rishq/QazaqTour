package defpackage;

import ch.qos.logback.classic.Level;
import java.util.Arrays;
import java.util.Set;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class j6b implements hgc {
    public final io6 a;
    public final bic b;
    public final swy c;
    public final g1s d;

    public j6b(to6 to6Var, v9 v9Var, io6 io6Var, bic bicVar, swy swyVar) {
        to6Var.getClass();
        io6Var.getClass();
        bicVar.getClass();
        swyVar.getClass();
        this.a = io6Var;
        this.b = bicVar;
        this.c = swyVar;
        this.d = oo3.U(ued.a(v9Var.a(), new z5b(2, null, (byte) 0)), to6Var, new t4x(0L, Long.MAX_VALUE), Unit.a);
    }

    @Override // defpackage.hgc
    public final ycd a(ggc ggcVar) {
        ggcVar.getClass();
        a6b a6bVar = new a6b((byte) 1);
        return p45.G(j740.v(new nfd(this.d, this.c.d(ggcVar), new fo7(a6bVar, this, ggcVar, null, (byte) 2))), this.a);
    }

    @Override // defpackage.hgc
    public final Object b(ggc ggcVar, Continuation continuation) {
        return e(ggcVar, continuation);
    }

    @Override // defpackage.hgc
    public final Object c(ggc ggcVar, Continuation continuation) {
        ab0 ab0Var = this.b.b;
        Object objK0 = ln1.K0(ab0Var.c, new e0((Object) ab0Var, (Object) ggcVar, (Continuation) null, (byte) 22), continuation);
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        if (objK0 != vo6Var) {
            objK0 = Unit.a;
        }
        if (objK0 != vo6Var) {
            objK0 = Unit.a;
        }
        return objK0 == vo6Var ? objK0 : Unit.a;
    }

    @Override // defpackage.hgc
    public final Object d(Set set, yk6 yk6Var) {
        return ln1.K0(this.a, new zc6(set, this, null), yk6Var);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object e(ggc ggcVar, Continuation continuation) {
        g6b g6bVar;
        if (continuation instanceof g6b) {
            g6bVar = (g6b) continuation;
            int i = g6bVar.k;
            if ((i & Level.ALL_INT) != 0) {
                g6bVar.k = i - Level.ALL_INT;
            } else {
                g6bVar = new g6b(this, continuation);
            }
        } else {
            g6bVar = new g6b(this, continuation);
        }
        Object objB = g6bVar.i;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = g6bVar.k;
        boolean z = true;
        if (i2 == 0) {
            hzg.W(objB);
            g6bVar.h = ggcVar;
            g6bVar.k = 1;
            objB = this.c.b(ggcVar, g6bVar);
            if (objB != vo6Var) {
            }
        }
        if (i2 != 1) {
            if (i2 == 2) {
                hzg.W(objB);
                return objB;
            }
            k530.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ggcVar = g6bVar.h;
        hzg.W(objB);
        mf8 mf8Var = (mf8) objB;
        int i3 = mf8Var == null ? -1 : y5b.a[mf8Var.ordinal()];
        if (i3 != 1) {
            if (i3 != 2) {
                g6bVar.h = null;
                g6bVar.k = 2;
                Object objD = this.b.d(ggcVar, g6bVar);
                return objD == vo6Var ? vo6Var : objD;
            }
            z = false;
        }
        return Boolean.valueOf(z);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object f(x3b x3bVar, yk6 yk6Var) {
        h6b h6bVar;
        if (yk6Var instanceof h6b) {
            h6bVar = (h6b) yk6Var;
            int i = h6bVar.k;
            if ((i & Level.ALL_INT) != 0) {
                h6bVar.k = i - Level.ALL_INT;
            } else {
                h6bVar = new h6b(this, yk6Var);
            }
        } else {
            h6bVar = new h6b(this, yk6Var);
        }
        Object objE = h6bVar.i;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = h6bVar.k;
        if (i2 == 0) {
            hzg.W(objE);
            h6bVar.h = x3bVar;
            h6bVar.k = 1;
            objE = this.c.e(x3bVar, h6bVar);
            if (objE != vo6Var) {
            }
        }
        if (i2 != 1) {
            if (i2 == 2) {
                hzg.W(objE);
                return objE;
            }
            k530.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        x3bVar = h6bVar.h;
        hzg.W(objE);
        cd20 cd20Var = (cd20) objE;
        if (cd20Var != null) {
            return cd20Var;
        }
        h6bVar.h = null;
        h6bVar.k = 2;
        Object objC = this.b.c(x3bVar, h6bVar);
        return objC == vo6Var ? vo6Var : objC;
    }

    public final ycd g(x3b x3bVar) {
        x3bVar.getClass();
        a6b a6bVar = new a6b((byte) 0);
        return p45.G(j740.v(new nfd(this.d, this.c.a(x3bVar), new fo7(a6bVar, this, x3bVar, null, (byte) 1))), this.a);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object h(isp ispVar, yk6 yk6Var) {
        i6b i6bVar;
        if (yk6Var instanceof i6b) {
            i6bVar = (i6b) yk6Var;
            int i = i6bVar.k;
            if ((i & Level.ALL_INT) != 0) {
                i6bVar.k = i - Level.ALL_INT;
            } else {
                i6bVar = new i6b(this, yk6Var);
            }
        } else {
            i6bVar = new i6b(this, yk6Var);
        }
        Object objC = i6bVar.i;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = i6bVar.k;
        if (i2 == 0) {
            hzg.W(objC);
            i6bVar.h = ispVar;
            i6bVar.k = 1;
            objC = this.c.c(ispVar, i6bVar);
            if (objC != vo6Var) {
            }
        }
        if (i2 != 1) {
            if (i2 == 2) {
                hzg.W(objC);
                return objC;
            }
            k530.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ispVar = i6bVar.h;
        hzg.W(objC);
        ptp ptpVar = (ptp) objC;
        if (ptpVar != null) {
            return ptpVar;
        }
        i6bVar.h = null;
        i6bVar.k = 2;
        Object objE = this.b.e(ispVar, i6bVar);
        return objE == vo6Var ? vo6Var : objE;
    }

    public final Object i(x3b x3bVar, Continuation continuation) {
        Object objF = this.b.f(x3bVar, continuation);
        return objF == vo6.COROUTINE_SUSPENDED ? objF : Unit.a;
    }

    public final Object j(fnv fnvVar, yk6 yk6Var) {
        ab0 ab0Var = this.b.b;
        Object objK0 = ln1.K0(ab0Var.c, new fu((Object) ab0Var, (Object) fnvVar, (Continuation) null, (byte) 1), yk6Var);
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        if (objK0 != vo6Var) {
            objK0 = Unit.a;
        }
        if (objK0 != vo6Var) {
            objK0 = Unit.a;
        }
        return objK0 == vo6Var ? objK0 : Unit.a;
    }

    public final Object k(ggc[] ggcVarArr, Function0 function0, Function0 function1, yk6 yk6Var) {
        Object objK0 = ln1.K0(this.a, new ed1((ggc[]) Arrays.copyOf(ggcVarArr, ggcVarArr.length), this, new um2(function1, function0, (byte) 4), null, (byte) 6), yk6Var);
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        if (objK0 != vo6Var) {
            objK0 = Unit.a;
        }
        return objK0 == vo6Var ? objK0 : Unit.a;
    }
}
