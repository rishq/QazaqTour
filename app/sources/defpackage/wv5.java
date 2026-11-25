package defpackage;

import ch.qos.logback.classic.Level;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class wv5 implements ycd {
    public final /* synthetic */ byte b;
    public final /* synthetic */ g1s c;
    public final /* synthetic */ fw5 d;

    public /* synthetic */ wv5(g1s g1sVar, fw5 fw5Var, byte b) {
        this.b = b;
        this.c = g1sVar;
        this.d = fw5Var;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0060  */
    /* JADX WARN: Code duplicated, block: B:41:0x009f  */
    /* JADX WARN: Code duplicated, block: B:9:0x0020  */
    @Override // defpackage.ycd
    public final Object collect(add addVar, Continuation continuation) {
        tv5 tv5Var;
        xv5 xv5Var;
        dw5 dw5Var;
        byte b = this.b;
        fw5 fw5Var = this.d;
        g1s g1sVar = this.c;
        byte b2 = 1;
        switch (b) {
            case 0:
                if (continuation instanceof tv5) {
                    tv5Var = (tv5) continuation;
                    int i = tv5Var.i;
                    if ((i & Level.ALL_INT) != 0) {
                        tv5Var.i = i - Level.ALL_INT;
                    } else {
                        tv5Var = new tv5(this, continuation);
                    }
                } else {
                    tv5Var = new tv5(this, continuation);
                }
                Object obj = tv5Var.h;
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                int i2 = tv5Var.i;
                if (i2 == 0) {
                    hzg.W(obj);
                    vv5 vv5Var = new vv5(addVar, fw5Var, (byte) 0);
                    tv5Var.i = 1;
                    if (g1sVar.b.collect(vv5Var, tv5Var) == vo6Var) {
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
            case 1:
                if (continuation instanceof xv5) {
                    xv5Var = (xv5) continuation;
                    int i3 = xv5Var.i;
                    if ((i3 & Level.ALL_INT) != 0) {
                        xv5Var.i = i3 - Level.ALL_INT;
                    } else {
                        xv5Var = new xv5(this, continuation);
                    }
                } else {
                    xv5Var = new xv5(this, continuation);
                }
                Object obj2 = xv5Var.h;
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                int i4 = xv5Var.i;
                if (i4 == 0) {
                    hzg.W(obj2);
                    vv5 vv5Var2 = new vv5(addVar, fw5Var, b2);
                    xv5Var.i = 1;
                    if (g1sVar.b.collect(vv5Var2, xv5Var) == vo6Var2) {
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
            default:
                if (continuation instanceof dw5) {
                    dw5Var = (dw5) continuation;
                    int i5 = dw5Var.i;
                    if ((i5 & Level.ALL_INT) != 0) {
                        dw5Var.i = i5 - Level.ALL_INT;
                    } else {
                        dw5Var = new dw5(this, continuation);
                    }
                } else {
                    dw5Var = new dw5(this, continuation);
                }
                Object obj3 = dw5Var.h;
                vo6 vo6Var3 = vo6.COROUTINE_SUSPENDED;
                int i6 = dw5Var.i;
                if (i6 == 0) {
                    hzg.W(obj3);
                    vv5 vv5Var3 = new vv5(addVar, fw5Var, (byte) 2);
                    dw5Var.i = 1;
                    if (g1sVar.b.collect(vv5Var3, dw5Var) == vo6Var3) {
                        return vo6Var3;
                    }
                } else {
                    if (i6 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj3);
                }
                return Unit.a;
        }
    }
}
