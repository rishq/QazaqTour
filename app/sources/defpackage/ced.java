package defpackage;

import ch.qos.logback.classic.Level;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class ced implements ycd {
    public final /* synthetic */ byte b;
    public final /* synthetic */ ycd c;
    public final /* synthetic */ Function2 d;

    public ced(ycd ycdVar, Function2 function2) {
        this.b = (byte) 0;
        this.d = function2;
        this.c = ycdVar;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0045  */
    /* JADX WARN: Code duplicated, block: B:53:? A[RETURN, SYNTHETIC] */
    @Override // defpackage.ycd
    public final Object collect(add addVar, Continuation continuation) throws Throwable {
        bed bedVar;
        xfu xfuVar;
        Throwable th;
        int i;
        byte b = this.b;
        byte b2 = 2;
        Function2 function2 = this.d;
        ycd ycdVar = this.c;
        switch (b) {
            case 0:
                if (continuation instanceof bed) {
                    bedVar = (bed) continuation;
                    int i2 = bedVar.i;
                    if ((i2 & Level.ALL_INT) != 0) {
                        bedVar.i = i2 - Level.ALL_INT;
                    } else {
                        bedVar = new bed(this, continuation);
                    }
                } else {
                    bedVar = new bed(this, continuation);
                }
                Object obj = bedVar.h;
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                int i3 = bedVar.i;
                if (i3 == 0) {
                    hzg.W(obj);
                    xfu xfuVar2 = new xfu(addVar, bedVar.getContext());
                    try {
                        bedVar.k = addVar;
                        bedVar.l = xfuVar2;
                        i = 0;
                        bedVar.m = 0;
                        bedVar.i = 1;
                        if (function2.invoke(xfuVar2, bedVar) == vo6Var) {
                            return vo6Var;
                        }
                        xfuVar = xfuVar2;
                        xfuVar.releaseIntercepted();
                        bedVar.k = null;
                        bedVar.l = null;
                        bedVar.m = i;
                        bedVar.i = 2;
                        if (ycdVar.collect(addVar, bedVar) == vo6Var) {
                            return vo6Var;
                        }
                    } catch (Throwable th2) {
                        xfuVar = xfuVar2;
                        th = th2;
                        xfuVar.releaseIntercepted();
                        throw th;
                    }
                } else if (i3 == 1) {
                    int i4 = bedVar.m;
                    xfuVar = bedVar.l;
                    add addVar2 = bedVar.k;
                    try {
                        hzg.W(obj);
                        i = i4;
                        addVar = addVar2;
                        xfuVar.releaseIntercepted();
                        bedVar.k = null;
                        bedVar.l = null;
                        bedVar.m = i;
                        bedVar.i = 2;
                        if (ycdVar.collect(addVar, bedVar) == vo6Var) {
                            return vo6Var;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        xfuVar.releaseIntercepted();
                        throw th;
                    }
                } else {
                    if (i3 != 2) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 1:
                Object objCollect = ycdVar.collect(new dd1(new zks(), addVar, function2, b2), continuation);
                return objCollect == vo6.COROUTINE_SUSPENDED ? objCollect : Unit.a;
            default:
                Object objCollect2 = ycdVar.collect(new s23(addVar, function2, (byte) 5), continuation);
                return objCollect2 == vo6.COROUTINE_SUSPENDED ? objCollect2 : Unit.a;
        }
    }

    public /* synthetic */ ced(ycd ycdVar, Function2 function2, byte b) {
        this.b = b;
        this.c = ycdVar;
        this.d = function2;
    }
}
