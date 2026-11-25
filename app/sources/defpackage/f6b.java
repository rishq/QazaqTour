package defpackage;

import ch.qos.logback.classic.Level;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class f6b implements ycd {
    public final /* synthetic */ byte b;
    public final /* synthetic */ ycd[] c;

    public /* synthetic */ f6b(ycd[] ycdVarArr, byte b) {
        this.b = b;
        this.c = ycdVarArr;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0035  */
    @Override // defpackage.ycd
    public final Object collect(add addVar, Continuation continuation) {
        c6b c6bVar;
        byte b = this.b;
        byte b2 = 1;
        int i = 3;
        ycd[] ycdVarArr = this.c;
        Continuation continuation2 = null;
        switch (b) {
            case 0:
                if (continuation instanceof c6b) {
                    c6bVar = (c6b) continuation;
                    int i2 = c6bVar.i;
                    if ((i2 & Level.ALL_INT) != 0) {
                        c6bVar.i = i2 - Level.ALL_INT;
                    } else {
                        c6bVar = new c6b(this, continuation);
                    }
                } else {
                    c6bVar = new c6b(this, continuation);
                }
                Object obj = c6bVar.h;
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                int i3 = c6bVar.i;
                if (i3 == 0) {
                    hzg.W(obj);
                    byte b3 = 0;
                    d6b d6bVar = new d6b(ycdVarArr, b3);
                    e6b e6bVar = new e6b(i, continuation2, b3);
                    c6bVar.i = 1;
                    if (ln1.H(addVar, e6bVar, c6bVar, d6bVar, ycdVarArr) == vo6Var) {
                        return vo6Var;
                    }
                } else {
                    if (i3 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            default:
                Object objH = ln1.H(addVar, new e6b(i, continuation2, b2), continuation, new v91(ycdVarArr, (byte) 20), ycdVarArr);
                return objH == vo6.COROUTINE_SUSPENDED ? objH : Unit.a;
        }
    }
}
