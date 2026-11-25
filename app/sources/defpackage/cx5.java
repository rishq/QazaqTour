package defpackage;

import ch.qos.logback.classic.Level;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class cx5 implements ycd {
    public final /* synthetic */ byte b;
    public final /* synthetic */ g1s c;
    public final /* synthetic */ dl d;

    public /* synthetic */ cx5(g1s g1sVar, dl dlVar, byte b) {
        this.b = b;
        this.c = g1sVar;
        this.d = dlVar;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0060  */
    /* JADX WARN: Code duplicated, block: B:41:0x009f  */
    /* JADX WARN: Code duplicated, block: B:9:0x0020  */
    @Override // defpackage.ycd
    public final Object collect(add addVar, Continuation continuation) {
        zw5 zw5Var;
        dx5 dx5Var;
        lx5 lx5Var;
        byte b = this.b;
        dl dlVar = this.d;
        g1s g1sVar = this.c;
        switch (b) {
            case 0:
                if (continuation instanceof zw5) {
                    zw5Var = (zw5) continuation;
                    int i = zw5Var.i;
                    if ((i & Level.ALL_INT) != 0) {
                        zw5Var.i = i - Level.ALL_INT;
                    } else {
                        zw5Var = new zw5(this, continuation);
                    }
                } else {
                    zw5Var = new zw5(this, continuation);
                }
                Object obj = zw5Var.h;
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                int i2 = zw5Var.i;
                if (i2 == 0) {
                    hzg.W(obj);
                    bx5 bx5Var = new bx5(addVar, dlVar, (byte) 0);
                    zw5Var.i = 1;
                    if (g1sVar.b.collect(bx5Var, zw5Var) == vo6Var) {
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
                if (continuation instanceof dx5) {
                    dx5Var = (dx5) continuation;
                    int i3 = dx5Var.i;
                    if ((i3 & Level.ALL_INT) != 0) {
                        dx5Var.i = i3 - Level.ALL_INT;
                    } else {
                        dx5Var = new dx5(this, continuation);
                    }
                } else {
                    dx5Var = new dx5(this, continuation);
                }
                Object obj2 = dx5Var.h;
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                int i4 = dx5Var.i;
                if (i4 == 0) {
                    hzg.W(obj2);
                    bx5 bx5Var2 = new bx5(addVar, dlVar, (byte) 1);
                    dx5Var.i = 1;
                    if (g1sVar.b.collect(bx5Var2, dx5Var) == vo6Var2) {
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
                if (continuation instanceof lx5) {
                    lx5Var = (lx5) continuation;
                    int i5 = lx5Var.i;
                    if ((i5 & Level.ALL_INT) != 0) {
                        lx5Var.i = i5 - Level.ALL_INT;
                    } else {
                        lx5Var = new lx5(this, continuation);
                    }
                } else {
                    lx5Var = new lx5(this, continuation);
                }
                Object obj3 = lx5Var.h;
                vo6 vo6Var3 = vo6.COROUTINE_SUSPENDED;
                int i6 = lx5Var.i;
                if (i6 == 0) {
                    hzg.W(obj3);
                    bx5 bx5Var3 = new bx5(addVar, dlVar, (byte) 2);
                    lx5Var.i = 1;
                    if (g1sVar.b.collect(bx5Var3, lx5Var) == vo6Var3) {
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
