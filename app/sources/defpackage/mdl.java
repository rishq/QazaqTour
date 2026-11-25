package defpackage;

import ch.qos.logback.classic.Level;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class mdl implements ycd {
    public final /* synthetic */ byte b;
    public final /* synthetic */ nf c;

    public /* synthetic */ mdl(nf nfVar, byte b) {
        this.b = b;
        this.c = nfVar;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x005c  */
    /* JADX WARN: Code duplicated, block: B:9:0x001e  */
    @Override // defpackage.ycd
    public final Object collect(add addVar, Continuation continuation) {
        kdl kdlVar;
        s5m s5mVar;
        byte b = this.b;
        nf nfVar = this.c;
        switch (b) {
            case 0:
                if (continuation instanceof kdl) {
                    kdlVar = (kdl) continuation;
                    int i = kdlVar.i;
                    if ((i & Level.ALL_INT) != 0) {
                        kdlVar.i = i - Level.ALL_INT;
                    } else {
                        kdlVar = new kdl(this, continuation);
                    }
                } else {
                    kdlVar = new kdl(this, continuation);
                }
                Object obj = kdlVar.h;
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                int i2 = kdlVar.i;
                if (i2 == 0) {
                    hzg.W(obj);
                    m1j m1jVar = new m1j(addVar, (byte) 27);
                    kdlVar.i = 1;
                    if (nfVar.collect(m1jVar, kdlVar) == vo6Var) {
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
                if (continuation instanceof s5m) {
                    s5mVar = (s5m) continuation;
                    int i3 = s5mVar.i;
                    if ((i3 & Level.ALL_INT) != 0) {
                        s5mVar.i = i3 - Level.ALL_INT;
                    } else {
                        s5mVar = new s5m(this, continuation);
                    }
                } else {
                    s5mVar = new s5m(this, continuation);
                }
                Object obj2 = s5mVar.h;
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                int i4 = s5mVar.i;
                if (i4 == 0) {
                    hzg.W(obj2);
                    mnl mnlVar = new mnl(addVar, (byte) 7);
                    s5mVar.i = 1;
                    if (nfVar.collect(mnlVar, s5mVar) == vo6Var2) {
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
