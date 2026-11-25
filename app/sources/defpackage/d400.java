package defpackage;

import ch.qos.logback.classic.Level;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class d400 implements ycd {
    public final /* synthetic */ ycd[] b;
    public final /* synthetic */ n500 c;
    public final /* synthetic */ long d;
    public final /* synthetic */ t60 e;

    public d400(ycd[] ycdVarArr, n500 n500Var, long j, t60 t60Var) {
        this.b = ycdVarArr;
        this.c = n500Var;
        this.d = j;
        this.e = t60Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // defpackage.ycd
    public final Object collect(add addVar, Continuation continuation) {
        b400 b400Var;
        if (continuation instanceof b400) {
            b400Var = (b400) continuation;
            int i = b400Var.i;
            if ((i & Level.ALL_INT) != 0) {
                b400Var.i = i - Level.ALL_INT;
            } else {
                b400Var = new b400(this, continuation);
            }
        } else {
            b400Var = new b400(this, continuation);
        }
        Object obj = b400Var.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = b400Var.i;
        if (i2 == 0) {
            hzg.W(obj);
            ycd[] ycdVarArr = this.b;
            bnz bnzVar = new bnz(ycdVarArr, (byte) 1);
            c400 c400Var = new c400(null, this.c, this.d, this.e);
            b400Var.i = 1;
            if (ln1.H(addVar, c400Var, b400Var, bnzVar, ycdVarArr) == vo6Var) {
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
