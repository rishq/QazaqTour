package defpackage;

import ch.qos.logback.classic.Level;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class uof implements ycd {
    public final /* synthetic */ byte b;
    public final /* synthetic */ dbe c;

    public /* synthetic */ uof(dbe dbeVar, byte b) {
        this.b = b;
        this.c = dbeVar;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x005c  */
    /* JADX WARN: Code duplicated, block: B:9:0x001e  */
    @Override // defpackage.ycd
    public final Object collect(add addVar, Continuation continuation) {
        sof sofVar;
        k500 k500Var;
        byte b = this.b;
        dbe dbeVar = this.c;
        switch (b) {
            case 0:
                if (continuation instanceof sof) {
                    sofVar = (sof) continuation;
                    int i = sofVar.i;
                    if ((i & Level.ALL_INT) != 0) {
                        sofVar.i = i - Level.ALL_INT;
                    } else {
                        sofVar = new sof(this, continuation);
                    }
                } else {
                    sofVar = new sof(this, continuation);
                }
                Object obj = sofVar.h;
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                int i2 = sofVar.i;
                if (i2 == 0) {
                    hzg.W(obj);
                    bpd bpdVar = new bpd(addVar, (byte) 23);
                    sofVar.i = 1;
                    if (dbeVar.collect(bpdVar, sofVar) == vo6Var) {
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
                if (continuation instanceof k500) {
                    k500Var = (k500) continuation;
                    int i3 = k500Var.i;
                    if ((i3 & Level.ALL_INT) != 0) {
                        k500Var.i = i3 - Level.ALL_INT;
                    } else {
                        k500Var = new k500(this, continuation);
                    }
                } else {
                    k500Var = new k500(this, continuation);
                }
                Object obj2 = k500Var.h;
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                int i4 = k500Var.i;
                if (i4 == 0) {
                    hzg.W(obj2);
                    m500 m500Var = new m500(addVar, (byte) 0);
                    k500Var.i = 1;
                    if (dbeVar.collect(m500Var, k500Var) == vo6Var2) {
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
