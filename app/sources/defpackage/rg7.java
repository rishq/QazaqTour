package defpackage;

import ch.qos.logback.classic.Level;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class rg7 implements ycd {
    public final /* synthetic */ byte b;
    public final /* synthetic */ ycd c;
    public final /* synthetic */ rj7 d;

    public /* synthetic */ rg7(ycd ycdVar, rj7 rj7Var, byte b) {
        this.b = b;
        this.c = ycdVar;
        this.d = rj7Var;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x005d  */
    /* JADX WARN: Code duplicated, block: B:9:0x0020  */
    @Override // defpackage.ycd
    public final Object collect(add addVar, Continuation continuation) {
        og7 og7Var;
        tg7 tg7Var;
        byte b = this.b;
        rj7 rj7Var = this.d;
        ycd ycdVar = this.c;
        byte b2 = 1;
        switch (b) {
            case 0:
                if (continuation instanceof og7) {
                    og7Var = (og7) continuation;
                    int i = og7Var.i;
                    if ((i & Level.ALL_INT) != 0) {
                        og7Var.i = i - Level.ALL_INT;
                    } else {
                        og7Var = new og7(this, continuation);
                    }
                } else {
                    og7Var = new og7(this, continuation);
                }
                Object obj = og7Var.h;
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                int i2 = og7Var.i;
                if (i2 == 0) {
                    hzg.W(obj);
                    qg7 qg7Var = new qg7(addVar, rj7Var, (byte) 0);
                    og7Var.i = 1;
                    if (ycdVar.collect(qg7Var, og7Var) == vo6Var) {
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
                if (continuation instanceof tg7) {
                    tg7Var = (tg7) continuation;
                    int i3 = tg7Var.i;
                    if ((i3 & Level.ALL_INT) != 0) {
                        tg7Var.i = i3 - Level.ALL_INT;
                    } else {
                        tg7Var = new tg7(this, continuation);
                    }
                } else {
                    tg7Var = new tg7(this, continuation);
                }
                Object obj2 = tg7Var.h;
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                int i4 = tg7Var.i;
                if (i4 == 0) {
                    hzg.W(obj2);
                    qg7 qg7Var2 = new qg7(addVar, rj7Var, b2);
                    tg7Var.i = 1;
                    if (ycdVar.collect(qg7Var2, tg7Var) == vo6Var2) {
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
