package defpackage;

import ch.qos.logback.classic.Level;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class h96 implements ycd {
    public final /* synthetic */ byte b;
    public final /* synthetic */ e6x c;

    public /* synthetic */ h96(e6x e6xVar, byte b) {
        this.b = b;
        this.c = e6xVar;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x005d  */
    /* JADX WARN: Code duplicated, block: B:9:0x001e  */
    @Override // defpackage.ycd
    public final Object collect(add addVar, Continuation continuation) {
        iwj iwjVar;
        gek gekVar;
        byte b = this.b;
        e6x e6xVar = this.c;
        switch (b) {
            case 0:
                Object objCollect = e6xVar.collect(new g96(addVar, (byte) 0), continuation);
                return objCollect == vo6.COROUTINE_SUSPENDED ? objCollect : Unit.a;
            case 1:
                if (continuation instanceof iwj) {
                    iwjVar = (iwj) continuation;
                    int i = iwjVar.i;
                    if ((i & Level.ALL_INT) != 0) {
                        iwjVar.i = i - Level.ALL_INT;
                    } else {
                        iwjVar = new iwj(this, continuation);
                    }
                } else {
                    iwjVar = new iwj(this, continuation);
                }
                Object obj = iwjVar.h;
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                int i2 = iwjVar.i;
                if (i2 == 0) {
                    hzg.W(obj);
                    g96 g96Var = new g96(addVar, (byte) 10);
                    iwjVar.i = 1;
                    if (e6xVar.collect(g96Var, iwjVar) == vo6Var) {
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
                if (continuation instanceof gek) {
                    gekVar = (gek) continuation;
                    int i3 = gekVar.i;
                    if ((i3 & Level.ALL_INT) != 0) {
                        gekVar.i = i3 - Level.ALL_INT;
                    } else {
                        gekVar = new gek(this, continuation);
                    }
                } else {
                    gekVar = new gek(this, continuation);
                }
                Object obj2 = gekVar.h;
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                int i4 = gekVar.i;
                if (i4 == 0) {
                    hzg.W(obj2);
                    g96 g96Var2 = new g96(addVar, (byte) 14);
                    gekVar.i = 1;
                    if (e6xVar.collect(g96Var2, gekVar) == vo6Var2) {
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
