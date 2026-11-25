package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.h;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public abstract class yj8 {
    public static final vo6 a;

    static {
        ect ectVar = gct.c;
        a = vo6.COROUTINE_SUSPENDED;
    }

    public static final Object a(n030 n030Var, Unit unit) {
        Object objInvoke;
        sah sahVar = (sah) n030Var.b;
        ak8 ak8Var = new ak8(null);
        ak8Var.b = sahVar;
        ak8Var.c = unit;
        ak8Var.d = ak8Var;
        vo6 vo6Var = a;
        ak8Var.e = vo6Var;
        while (true) {
            Object obj = ak8Var.e;
            Continuation continuation = ak8Var.d;
            if (continuation == null) {
                hzg.W(obj);
                return obj;
            }
            ect ectVar = gct.c;
            if (Intrinsics.f(vo6Var, obj)) {
                try {
                    sah sahVar2 = ak8Var.b;
                    Object obj2 = ak8Var.c;
                    if (sahVar2 == null) {
                        sahVar2.getClass();
                        CoroutineContext context = continuation.getContext();
                        Object mzgVar = context == h.b ? new mzg(continuation) : new nzg(continuation, context);
                        p310.e(3, sahVar2);
                        objInvoke = sahVar2.invoke(ak8Var, obj2, mzgVar);
                    } else {
                        p310.e(3, sahVar2);
                        objInvoke = sahVar2.invoke(ak8Var, obj2, continuation);
                    }
                    if (objInvoke != vo6.COROUTINE_SUSPENDED) {
                        continuation.resumeWith(objInvoke);
                    }
                } catch (Throwable th) {
                    ect ectVar2 = gct.c;
                    continuation.resumeWith(new fct(th));
                }
            } else {
                ak8Var.e = vo6Var;
                continuation.resumeWith(obj);
            }
        }
    }
}
