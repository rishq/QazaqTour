package defpackage;

import ch.qos.logback.classic.Level;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class fw10 implements ycd {
    public final /* synthetic */ byte b;
    public final /* synthetic */ bps c;
    public final /* synthetic */ jx10 d;

    public /* synthetic */ fw10(bps bpsVar, jx10 jx10Var, byte b) {
        this.b = b;
        this.c = bpsVar;
        this.d = jx10Var;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x005e  */
    /* JADX WARN: Code duplicated, block: B:9:0x0020  */
    @Override // defpackage.ycd
    public final Object collect(add addVar, Continuation continuation) {
        cw10 cw10Var;
        qw10 qw10Var;
        byte b = this.b;
        jx10 jx10Var = this.d;
        bps bpsVar = this.c;
        switch (b) {
            case 0:
                if (continuation instanceof cw10) {
                    cw10Var = (cw10) continuation;
                    int i = cw10Var.i;
                    if ((i & Level.ALL_INT) != 0) {
                        cw10Var.i = i - Level.ALL_INT;
                    } else {
                        cw10Var = new cw10(this, continuation);
                    }
                } else {
                    cw10Var = new cw10(this, continuation);
                }
                Object obj = cw10Var.h;
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                int i2 = cw10Var.i;
                if (i2 == 0) {
                    hzg.W(obj);
                    ew10 ew10Var = new ew10(addVar, jx10Var, (byte) 0);
                    cw10Var.i = 1;
                    if (bpsVar.collect(ew10Var, cw10Var) == vo6Var) {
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
                if (continuation instanceof qw10) {
                    qw10Var = (qw10) continuation;
                    int i3 = qw10Var.i;
                    if ((i3 & Level.ALL_INT) != 0) {
                        qw10Var.i = i3 - Level.ALL_INT;
                    } else {
                        qw10Var = new qw10(this, continuation);
                    }
                } else {
                    qw10Var = new qw10(this, continuation);
                }
                Object obj2 = qw10Var.h;
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                int i4 = qw10Var.i;
                if (i4 == 0) {
                    hzg.W(obj2);
                    ew10 ew10Var2 = new ew10(addVar, jx10Var, (byte) 4);
                    qw10Var.i = 1;
                    if (bpsVar.collect(ew10Var2, qw10Var) == vo6Var2) {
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
