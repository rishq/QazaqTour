package defpackage;

import ch.qos.logback.classic.Level;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class f22 implements ycd {
    public final /* synthetic */ byte b;
    public final /* synthetic */ dgd c;
    public final /* synthetic */ vhi d;

    public /* synthetic */ f22(dgd dgdVar, vhi vhiVar, byte b) {
        this.b = b;
        this.c = dgdVar;
        this.d = vhiVar;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x005e  */
    /* JADX WARN: Code duplicated, block: B:41:0x009b  */
    /* JADX WARN: Code duplicated, block: B:9:0x0020  */
    @Override // defpackage.ycd
    public final Object collect(add addVar, Continuation continuation) {
        c22 c22Var;
        g22 g22Var;
        i22 i22Var;
        byte b = this.b;
        vhi vhiVar = this.d;
        dgd dgdVar = this.c;
        byte b2 = 1;
        switch (b) {
            case 0:
                if (continuation instanceof c22) {
                    c22Var = (c22) continuation;
                    int i = c22Var.i;
                    if ((i & Level.ALL_INT) != 0) {
                        c22Var.i = i - Level.ALL_INT;
                    } else {
                        c22Var = new c22(this, continuation);
                    }
                } else {
                    c22Var = new c22(this, continuation);
                }
                Object obj = c22Var.h;
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                int i2 = c22Var.i;
                if (i2 == 0) {
                    hzg.W(obj);
                    e22 e22Var = new e22(addVar, vhiVar, (byte) 0);
                    c22Var.i = 1;
                    if (dgdVar.collect(e22Var, c22Var) == vo6Var) {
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
                if (continuation instanceof g22) {
                    g22Var = (g22) continuation;
                    int i3 = g22Var.i;
                    if ((i3 & Level.ALL_INT) != 0) {
                        g22Var.i = i3 - Level.ALL_INT;
                    } else {
                        g22Var = new g22(this, continuation);
                    }
                } else {
                    g22Var = new g22(this, continuation);
                }
                Object obj2 = g22Var.h;
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                int i4 = g22Var.i;
                if (i4 == 0) {
                    hzg.W(obj2);
                    e22 e22Var2 = new e22(addVar, vhiVar, b2);
                    g22Var.i = 1;
                    if (dgdVar.collect(e22Var2, g22Var) == vo6Var2) {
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
                if (continuation instanceof i22) {
                    i22Var = (i22) continuation;
                    int i5 = i22Var.i;
                    if ((i5 & Level.ALL_INT) != 0) {
                        i22Var.i = i5 - Level.ALL_INT;
                    } else {
                        i22Var = new i22(this, continuation);
                    }
                } else {
                    i22Var = new i22(this, continuation);
                }
                Object obj3 = i22Var.h;
                vo6 vo6Var3 = vo6.COROUTINE_SUSPENDED;
                int i6 = i22Var.i;
                if (i6 == 0) {
                    hzg.W(obj3);
                    e22 e22Var3 = new e22(addVar, vhiVar, (byte) 2);
                    i22Var.i = 1;
                    if (dgdVar.collect(e22Var3, i22Var) == vo6Var3) {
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
