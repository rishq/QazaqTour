package defpackage;

import ch.qos.logback.classic.Level;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.internal.AbortFlowException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class oed implements ycd {
    public final /* synthetic */ byte b;
    public final /* synthetic */ ycd c;
    public final /* synthetic */ Function2 d;

    public /* synthetic */ oed(ycd ycdVar, Function2 function2, byte b) {
        this.b = b;
        this.c = ycdVar;
        this.d = function2;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0040  */
    /* JADX WARN: Code duplicated, block: B:37:0x0079  */
    /* JADX WARN: Code duplicated, block: B:40:0x0083  */
    @Override // defpackage.ycd
    public final Object collect(add addVar, Continuation continuation) {
        ned nedVar;
        qed qedVar;
        AbortFlowException e;
        byte b = this.b;
        Function2 function2 = this.d;
        ycd ycdVar = this.c;
        switch (b) {
            case 0:
                if (continuation instanceof ned) {
                    nedVar = (ned) continuation;
                    int i = nedVar.i;
                    if ((i & Level.ALL_INT) != 0) {
                        nedVar.i = i - Level.ALL_INT;
                    } else {
                        nedVar = new ned(this, continuation);
                    }
                } else {
                    nedVar = new ned(this, continuation);
                }
                Object obj = nedVar.h;
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                int i2 = nedVar.i;
                if (i2 != 0) {
                    if (i2 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    qedVar = nedVar.k;
                    try {
                        hzg.W(obj);
                    } catch (AbortFlowException e2) {
                        e = e2;
                        if (e.b == qedVar) {
                            throw e;
                        }
                        cn3.K(nedVar.getContext());
                    }
                    break;
                } else {
                    hzg.W(obj);
                    qed qedVar2 = new qed(addVar, function2);
                    try {
                        nedVar.k = qedVar2;
                        nedVar.i = 1;
                        if (ycdVar.collect(qedVar2, nedVar) == vo6Var) {
                            return vo6Var;
                        }
                    } catch (AbortFlowException e3) {
                        qedVar = qedVar2;
                        e = e3;
                        if (e.b == qedVar) {
                            throw e;
                        }
                        cn3.K(nedVar.getContext());
                    }
                }
                return Unit.a;
            case 1:
                Object objCollect = ycdVar.collect(new qed(addVar, function2, (byte) 1), continuation);
                return objCollect == vo6.COROUTINE_SUSPENDED ? objCollect : Unit.a;
            default:
                Object objCollect2 = ycdVar.collect(new qed(addVar, function2, (byte) 2), continuation);
                return objCollect2 == vo6.COROUTINE_SUSPENDED ? objCollect2 : Unit.a;
        }
    }
}
