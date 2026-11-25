package defpackage;

import ch.qos.logback.classic.Level;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class wti implements ycd {
    public final /* synthetic */ byte b;
    public final /* synthetic */ ced c;

    public /* synthetic */ wti(ced cedVar, byte b) {
        this.b = b;
        this.c = cedVar;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x005d  */
    /* JADX WARN: Code duplicated, block: B:9:0x001e  */
    @Override // defpackage.ycd
    public final Object collect(add addVar, Continuation continuation) {
        uti utiVar;
        ehk ehkVar;
        byte b = this.b;
        ced cedVar = this.c;
        switch (b) {
            case 0:
                if (continuation instanceof uti) {
                    utiVar = (uti) continuation;
                    int i = utiVar.i;
                    if ((i & Level.ALL_INT) != 0) {
                        utiVar.i = i - Level.ALL_INT;
                    } else {
                        utiVar = new uti(this, continuation);
                    }
                } else {
                    utiVar = new uti(this, continuation);
                }
                Object obj = utiVar.h;
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                int i2 = utiVar.i;
                if (i2 == 0) {
                    hzg.W(obj);
                    g96 g96Var = new g96(addVar, (byte) 8);
                    utiVar.i = 1;
                    if (cedVar.collect(g96Var, utiVar) == vo6Var) {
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
                if (continuation instanceof ehk) {
                    ehkVar = (ehk) continuation;
                    int i3 = ehkVar.i;
                    if ((i3 & Level.ALL_INT) != 0) {
                        ehkVar.i = i3 - Level.ALL_INT;
                    } else {
                        ehkVar = new ehk(this, continuation);
                    }
                } else {
                    ehkVar = new ehk(this, continuation);
                }
                Object obj2 = ehkVar.h;
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                int i4 = ehkVar.i;
                if (i4 == 0) {
                    hzg.W(obj2);
                    g96 g96Var2 = new g96(addVar, (byte) 16);
                    ehkVar.i = 1;
                    if (cedVar.collect(g96Var2, ehkVar) == vo6Var2) {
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
