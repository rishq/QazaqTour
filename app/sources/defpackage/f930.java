package defpackage;

import ch.qos.logback.classic.Level;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class f930 implements ycd {
    public final /* synthetic */ byte b;
    public final /* synthetic */ ycd c;
    public final /* synthetic */ ne20 d;

    public /* synthetic */ f930(ycd ycdVar, ne20 ne20Var, byte b) {
        this.b = b;
        this.c = ycdVar;
        this.d = ne20Var;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x005d  */
    /* JADX WARN: Code duplicated, block: B:9:0x0020  */
    @Override // defpackage.ycd
    public final Object collect(add addVar, Continuation continuation) {
        c930 c930Var;
        g930 g930Var;
        byte b = this.b;
        ne20 ne20Var = this.d;
        ycd ycdVar = this.c;
        byte b2 = 1;
        switch (b) {
            case 0:
                if (continuation instanceof c930) {
                    c930Var = (c930) continuation;
                    int i = c930Var.i;
                    if ((i & Level.ALL_INT) != 0) {
                        c930Var.i = i - Level.ALL_INT;
                    } else {
                        c930Var = new c930(this, continuation);
                    }
                } else {
                    c930Var = new c930(this, continuation);
                }
                Object obj = c930Var.h;
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                int i2 = c930Var.i;
                if (i2 == 0) {
                    hzg.W(obj);
                    e930 e930Var = new e930(addVar, ne20Var, (byte) 0);
                    c930Var.i = 1;
                    if (ycdVar.collect(e930Var, c930Var) == vo6Var) {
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
                if (continuation instanceof g930) {
                    g930Var = (g930) continuation;
                    int i3 = g930Var.i;
                    if ((i3 & Level.ALL_INT) != 0) {
                        g930Var.i = i3 - Level.ALL_INT;
                    } else {
                        g930Var = new g930(this, continuation);
                    }
                } else {
                    g930Var = new g930(this, continuation);
                }
                Object obj2 = g930Var.h;
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                int i4 = g930Var.i;
                if (i4 == 0) {
                    hzg.W(obj2);
                    e930 e930Var2 = new e930(addVar, ne20Var, b2);
                    g930Var.i = 1;
                    if (ycdVar.collect(e930Var2, g930Var) == vo6Var2) {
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
