package defpackage;

import ch.qos.logback.classic.Level;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public abstract class m2 implements ycd {
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // defpackage.ycd
    public final Object collect(add addVar, Continuation continuation) throws Throwable {
        l2 l2Var;
        xfu xfuVar;
        if (continuation instanceof l2) {
            l2Var = (l2) continuation;
            int i = l2Var.k;
            if ((i & Level.ALL_INT) != 0) {
                l2Var.k = i - Level.ALL_INT;
            } else {
                l2Var = new l2(this, continuation);
            }
        } else {
            l2Var = new l2(this, continuation);
        }
        Object obj = l2Var.i;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = l2Var.k;
        if (i2 != 0) {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            xfuVar = l2Var.h;
            try {
                hzg.W(obj);
                xfuVar.releaseIntercepted();
                return Unit.a;
            } catch (Throwable th) {
                th = th;
                xfuVar.releaseIntercepted();
                throw th;
            }
        }
        hzg.W(obj);
        xfu xfuVar2 = new xfu(addVar, l2Var.getContext());
        try {
            l2Var.h = xfuVar2;
            l2Var.k = 1;
            if (f(xfuVar2, l2Var) == vo6Var) {
                return vo6Var;
            }
            xfuVar = xfuVar2;
            xfuVar.releaseIntercepted();
            return Unit.a;
        } catch (Throwable th2) {
            th = th2;
            xfuVar = xfuVar2;
            xfuVar.releaseIntercepted();
            throw th;
        }
    }

    public abstract Object f(xfu xfuVar, l2 l2Var);
}
