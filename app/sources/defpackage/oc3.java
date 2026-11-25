package defpackage;

import ch.qos.logback.classic.Level;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.h;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class oc3 implements wh8 {
    public final ndg a;
    public final dbo b;
    public final siv c;
    public final n1b d;

    public oc3(ndg ndgVar, dbo dboVar, siv sivVar, n1b n1bVar) {
        this.a = ndgVar;
        this.b = dboVar;
        this.c = sivVar;
        this.d = n1bVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // defpackage.wh8
    public final Object a(Continuation continuation) throws Throwable {
        nc3 nc3Var;
        siv sivVar;
        Throwable th;
        Object obj;
        if (continuation instanceof nc3) {
            nc3Var = (nc3) continuation;
            int i = nc3Var.l;
            if ((i & Level.ALL_INT) != 0) {
                nc3Var.l = i - Level.ALL_INT;
            } else {
                nc3Var = new nc3(this, (yk6) continuation);
            }
        } else {
            nc3Var = new nc3(this, (yk6) continuation);
        }
        Object obj2 = nc3Var.j;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = nc3Var.l;
        Continuation continuation2 = null;
        try {
            if (i2 == 0) {
                hzg.W(obj2);
                nc3Var.h = this;
                sivVar = this.c;
                nc3Var.i = sivVar;
                nc3Var.l = 1;
                if (sivVar.d(nc3Var) != vo6Var) {
                }
                return vo6Var;
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                obj = (oiv) nc3Var.h;
                try {
                    hzg.W(obj2);
                    th8 th8Var = (th8) obj2;
                    ((riv) obj).h();
                    return th8Var;
                } catch (Throwable th2) {
                    th = th2;
                    ((riv) obj).h();
                    throw th;
                }
            }
            siv sivVar2 = nc3Var.i;
            oc3 oc3Var = (oc3) nc3Var.h;
            hzg.W(obj2);
            sivVar = sivVar2;
            this = oc3Var;
            de1 de1Var = new de1(this, (byte) 3);
            nc3Var.h = sivVar;
            nc3Var.i = null;
            nc3Var.l = 2;
            Object objK0 = ln1.K0(h.b, new ya0((Object) de1Var, continuation2, (byte) 5), nc3Var);
            if (objK0 != vo6Var) {
                siv sivVar3 = sivVar;
                obj2 = objK0;
                obj = sivVar3;
                th8 th8Var2 = (th8) obj2;
                ((riv) obj).h();
                return th8Var2;
            }
            return vo6Var;
        } catch (Throwable th3) {
            siv sivVar4 = sivVar;
            th = th3;
            obj = sivVar4;
            ((riv) obj).h();
            throw th;
        }
    }
}
