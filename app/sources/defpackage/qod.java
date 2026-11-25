package defpackage;

import ch.qos.logback.classic.Level;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class qod implements ycd {
    public final /* synthetic */ g1s b;
    public final /* synthetic */ Function1 c;
    public final /* synthetic */ pn3 d;
    public final /* synthetic */ int e;

    public qod(g1s g1sVar, Function1 function1, pn3 pn3Var, int i) {
        this.b = g1sVar;
        this.c = function1;
        this.d = pn3Var;
        this.e = i;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // defpackage.ycd
    public final Object collect(add addVar, Continuation continuation) {
        nod nodVar;
        if (continuation instanceof nod) {
            nodVar = (nod) continuation;
            int i = nodVar.i;
            if ((i & Level.ALL_INT) != 0) {
                nodVar.i = i - Level.ALL_INT;
            } else {
                nodVar = new nod(this, continuation);
            }
        } else {
            nodVar = new nod(this, continuation);
        }
        Object obj = nodVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = nodVar.i;
        if (i2 == 0) {
            hzg.W(obj);
            pod podVar = new pod(addVar, this.c, this.d, this.e);
            nodVar.i = 1;
            if (this.b.b.collect(podVar, nodVar) == vo6Var) {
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
    }
}
