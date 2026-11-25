package defpackage;

import ch.qos.logback.classic.Level;
import java.util.ArrayList;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class x9y {
    public final may a;
    public final l9y b;
    public final s7s c;
    public final zt9 d;
    public final ofy e;
    public y1x f;

    public x9y(may mayVar, l9y l9yVar, s7s s7sVar, zt9 zt9Var, ofy ofyVar) {
        mayVar.getClass();
        s7sVar.getClass();
        ofyVar.getClass();
        this.a = mayVar;
        this.b = l9yVar;
        this.c = s7sVar;
        this.d = zt9Var;
        this.e = ofyVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(v30 v30Var, vie vieVar, vie vieVar2, String str, yk6 yk6Var) {
        r9y r9yVar;
        if (yk6Var instanceof r9y) {
            r9yVar = (r9y) yk6Var;
            int i = r9yVar.k;
            if ((i & Level.ALL_INT) != 0) {
                r9yVar.k = i - Level.ALL_INT;
            } else {
                r9yVar = new r9y(this, yk6Var);
            }
        } else {
            r9yVar = new r9y(this, yk6Var);
        }
        Object objC = r9yVar.i;
        Object obj = vo6.COROUTINE_SUSPENDED;
        int i2 = r9yVar.k;
        if (i2 == 0) {
            hzg.W(objC);
            r9yVar.h = str;
            r9yVar.k = 1;
            objC = this.a.c(v30Var, vieVar, vieVar2, r9yVar);
            if (objC != obj) {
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
        str = r9yVar.h;
        hzg.W(objC);
        cay cayVar = (cay) objC;
        if (cayVar != null) {
            if (cayVar instanceof aay) {
                return new o9y((aay) cayVar);
            }
            if (cayVar instanceof bay) {
                r9yVar.h = null;
                r9yVar.k = 2;
                Object objD = d((bay) cayVar, str, r9yVar);
                return objD == obj ? obj : objD;
            }
        }
        k530.a();
        return null;
    }

    public final void b(long j) {
        l9y l9yVar = this.b;
        if (l9yVar.a().contains(Long.valueOf(j))) {
            tfj.i(this.e.a(), "TakeMeThereRouteSessionCoordinator", d6e.j(j, "take me there map ", " recorded against, keeping it"), null, 12);
            l9yVar.b(nuv.e(Long.valueOf(j), l9yVar.a()));
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object c(long j, yk6 yk6Var) {
        t9y t9yVar;
        if (yk6Var instanceof t9y) {
            t9yVar = (t9y) yk6Var;
            int i = t9yVar.k;
            if ((i & Level.ALL_INT) != 0) {
                t9yVar.k = i - Level.ALL_INT;
            } else {
                t9yVar = new t9y(this, yk6Var);
            }
        } else {
            t9yVar = new t9y(this, yk6Var);
        }
        Object obj = t9yVar.i;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = t9yVar.k;
        l9y l9yVar = this.b;
        if (i2 == 0) {
            hzg.W(obj);
            if (l9yVar.a().contains(new Long(j))) {
                t9yVar.h = j;
                t9yVar.k = 1;
                if (this.a.a(j, t9yVar) == vo6Var) {
                    return vo6Var;
                }
            }
            return Unit.a;
        }
        if (i2 != 1) {
            k530.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        j = t9yVar.h;
        hzg.W(obj);
        l9yVar.b(nuv.e(Long.valueOf(j), l9yVar.a()));
        return Unit.a;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object d(bay bayVar, String str, yk6 yk6Var) {
        w9y w9yVar;
        if (yk6Var instanceof w9y) {
            w9yVar = (w9y) yk6Var;
            int i = w9yVar.k;
            if ((i & Level.ALL_INT) != 0) {
                w9yVar.k = i - Level.ALL_INT;
            } else {
                w9yVar = new w9y(this, yk6Var);
            }
        } else {
            w9yVar = new w9y(this, yk6Var);
        }
        w9y w9yVar2 = w9yVar;
        Object objE = w9yVar2.i;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = w9yVar2.k;
        if (i2 == 0) {
            hzg.W(objE);
            ArrayList arrayList = bayVar.a;
            cuq cuqVar = bayVar.e;
            double d = bayVar.b;
            double d2 = bayVar.c;
            double d3 = bayVar.d;
            w9yVar2.h = bayVar;
            w9yVar2.k = 1;
            objE = this.a.e(arrayList, str, cuqVar, d, d2, d3, w9yVar2);
            if (objE == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            bayVar = w9yVar2.h;
            hzg.W(objE);
        }
        f40 f40Var = (f40) objE;
        if (f40Var == null) {
            return new o9y(z9y.a);
        }
        long j = f40Var.a;
        l9y l9yVar = this.b;
        l9yVar.b(nuv.g(Long.valueOf(j), l9yVar.a()));
        return new p9y(f40Var.a, bayVar.b, bayVar.c);
    }
}
