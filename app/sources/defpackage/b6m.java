package defpackage;

import ch.qos.logback.classic.Level;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class b6m implements ycd {
    public final /* synthetic */ byte b;
    public final /* synthetic */ hh4 c;

    public /* synthetic */ b6m(hh4 hh4Var, byte b) {
        this.b = b;
        this.c = hh4Var;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x005d  */
    /* JADX WARN: Code duplicated, block: B:9:0x001e  */
    @Override // defpackage.ycd
    public final Object collect(add addVar, Continuation continuation) {
        z5m z5mVar;
        dnq dnqVar;
        byte b = this.b;
        hh4 hh4Var = this.c;
        switch (b) {
            case 0:
                if (continuation instanceof z5m) {
                    z5mVar = (z5m) continuation;
                    int i = z5mVar.i;
                    if ((i & Level.ALL_INT) != 0) {
                        z5mVar.i = i - Level.ALL_INT;
                    } else {
                        z5mVar = new z5m(this, continuation);
                    }
                } else {
                    z5mVar = new z5m(this, continuation);
                }
                Object obj = z5mVar.h;
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                int i2 = z5mVar.i;
                if (i2 == 0) {
                    hzg.W(obj);
                    mnl mnlVar = new mnl(addVar, (byte) 9);
                    z5mVar.i = 1;
                    if (hh4Var.collect(mnlVar, z5mVar) == vo6Var) {
                        return vo6Var;
                    }
                } else {
                    if (i2 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            default:
                if (continuation instanceof dnq) {
                    dnqVar = (dnq) continuation;
                    int i3 = dnqVar.i;
                    if ((i3 & Level.ALL_INT) != 0) {
                        dnqVar.i = i3 - Level.ALL_INT;
                    } else {
                        dnqVar = new dnq(this, continuation);
                    }
                } else {
                    dnqVar = new dnq(this, continuation);
                }
                Object obj2 = dnqVar.h;
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                int i4 = dnqVar.i;
                if (i4 == 0) {
                    hzg.W(obj2);
                    qoo qooVar = new qoo(addVar, (byte) 18);
                    dnqVar.i = 1;
                    if (hh4Var.collect(qooVar, dnqVar) == vo6Var2) {
                        return vo6Var2;
                    }
                } else {
                    if (i4 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj2);
                }
                return Unit.a;
        }
    }
}
