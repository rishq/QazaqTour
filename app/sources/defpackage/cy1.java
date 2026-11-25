package defpackage;

import ch.qos.logback.classic.Level;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class cy1 implements ycd {
    public final /* synthetic */ byte b;
    public final /* synthetic */ k53 c;
    public final /* synthetic */ ky1 d;

    public /* synthetic */ cy1(k53 k53Var, ky1 ky1Var, byte b) {
        this.b = b;
        this.c = k53Var;
        this.d = ky1Var;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x005d  */
    /* JADX WARN: Code duplicated, block: B:9:0x0020  */
    @Override // defpackage.ycd
    public final Object collect(add addVar, Continuation continuation) {
        zx1 zx1Var;
        dy1 dy1Var;
        byte b = this.b;
        ky1 ky1Var = this.d;
        k53 k53Var = this.c;
        byte b2 = 1;
        switch (b) {
            case 0:
                if (continuation instanceof zx1) {
                    zx1Var = (zx1) continuation;
                    int i = zx1Var.i;
                    if ((i & Level.ALL_INT) != 0) {
                        zx1Var.i = i - Level.ALL_INT;
                    } else {
                        zx1Var = new zx1(this, continuation);
                    }
                } else {
                    zx1Var = new zx1(this, continuation);
                }
                Object obj = zx1Var.h;
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                int i2 = zx1Var.i;
                if (i2 == 0) {
                    hzg.W(obj);
                    by1 by1Var = new by1(addVar, ky1Var, (byte) 0);
                    zx1Var.i = 1;
                    if (k53Var.collect(by1Var, zx1Var) == vo6Var) {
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
                if (continuation instanceof dy1) {
                    dy1Var = (dy1) continuation;
                    int i3 = dy1Var.i;
                    if ((i3 & Level.ALL_INT) != 0) {
                        dy1Var.i = i3 - Level.ALL_INT;
                    } else {
                        dy1Var = new dy1(this, continuation);
                    }
                } else {
                    dy1Var = new dy1(this, continuation);
                }
                Object obj2 = dy1Var.h;
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                int i4 = dy1Var.i;
                if (i4 == 0) {
                    hzg.W(obj2);
                    by1 by1Var2 = new by1(addVar, ky1Var, b2);
                    dy1Var.i = 1;
                    if (k53Var.collect(by1Var2, dy1Var) == vo6Var2) {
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
