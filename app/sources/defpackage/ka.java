package defpackage;

import ch.qos.logback.classic.Level;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class ka {
    public final j6b a;
    public final rk2 b;
    public final tb60 c;
    public final eor d;
    public final io6 e;

    public ka(j6b j6bVar, rk2 rk2Var, tb60 tb60Var, dor dorVar, io6 io6Var) {
        j6bVar.getClass();
        dorVar.getClass();
        io6Var.getClass();
        this.a = j6bVar;
        this.b = rk2Var;
        this.c = tb60Var;
        this.d = dorVar;
        this.e = io6Var;
    }

    public final void a(to6 to6Var) {
        to6Var.getClass();
        u9 u9Var = (u9) this.d.get();
        hvo hvoVarH = this.c.H();
        if (hvoVarH instanceof x9) {
            u9Var.getClass();
            ln1.f0(to6Var, this.e, null, new ia(this, to6Var, u9Var, null, (byte) 0), 2);
            return;
        }
        if (hvoVarH instanceof w9) {
            u9Var.a(true);
        } else {
            if (hvoVarH.equals(y9.l)) {
                return;
            }
            k530.a();
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(u9 u9Var, yk6 yk6Var) {
        ja jaVar;
        Object objA;
        if (yk6Var instanceof ja) {
            jaVar = (ja) yk6Var;
            int i = jaVar.k;
            if ((i & Level.ALL_INT) != 0) {
                jaVar.k = i - Level.ALL_INT;
            } else {
                jaVar = new ja(this, yk6Var);
            }
        } else {
            jaVar = new ja(this, yk6Var);
        }
        Object obj = jaVar.i;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = jaVar.k;
        if (i2 == 0) {
            hzg.W(obj);
            if (((Boolean) u9Var.a.getValue(u9Var, u9.b[0])).booleanValue()) {
                y.a("PerformOneTimeIdentityTokenExchange", "Identity token exchange already complete");
            } else {
                jaVar.h = u9Var;
                jaVar.k = 1;
                objA = this.b.a(jaVar);
                if (objA == vo6Var) {
                    return vo6Var;
                }
            }
            return Unit.a;
        }
        if (i2 != 1) {
            k530.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        u9Var = jaVar.h;
        hzg.W(obj);
        objA = ((gct) obj).b;
        Throwable thB = gct.b(objA);
        if (thB == null) {
            u9Var.a(true);
            y.a("PerformOneTimeIdentityTokenExchange", "Identity token exchange complete");
        } else {
            y.b("PerformOneTimeIdentityTokenExchange", "Issue encountered while exchanging token", thB);
        }
        return Unit.a;
    }
}
