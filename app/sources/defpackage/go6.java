package defpackage;

import io.netty.handler.codec.http.HttpConstants;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.e;
import kotlin.coroutines.h;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public abstract class go6 {
    public static final CoroutineContext a(CoroutineContext coroutineContext, CoroutineContext coroutineContext2, boolean z) {
        Boolean bool = Boolean.FALSE;
        byte b = 11;
        boolean zBooleanValue = ((Boolean) coroutineContext.fold(bool, new oh5(b))).booleanValue();
        boolean zBooleanValue2 = ((Boolean) coroutineContext2.fold(bool, new oh5(b))).booleanValue();
        if (!zBooleanValue && !zBooleanValue2) {
            return coroutineContext.plus(coroutineContext2);
        }
        els elsVar = new els();
        elsVar.b = coroutineContext2;
        h hVar = h.b;
        CoroutineContext coroutineContext3 = (CoroutineContext) coroutineContext.fold(hVar, new oh5((byte) 12));
        if (zBooleanValue2) {
            elsVar.b = ((CoroutineContext) elsVar.b).fold(hVar, new oh5(HttpConstants.CR));
        }
        return coroutineContext3.plus((CoroutineContext) elsVar.b);
    }

    public static final CoroutineContext b(to6 to6Var, CoroutineContext coroutineContext) {
        CoroutineContext coroutineContextA = a(to6Var.getCoroutineContext(), coroutineContext, true);
        jq8 jq8Var = pi9.b;
        return (coroutineContextA == jq8Var || coroutineContextA.get(e.m1) != null) ? coroutineContextA : coroutineContextA.plus(jq8Var);
    }

    public static final oa10 c(Continuation continuation, CoroutineContext coroutineContext, Object obj) {
        oa10 oa10Var = null;
        if ((continuation instanceof wo6) && coroutineContext.get(pa10.b) != null) {
            wo6 callerFrame = (wo6) continuation;
            while (!(callerFrame instanceof ki9) && (callerFrame = callerFrame.getCallerFrame()) != null) {
                if (callerFrame instanceof oa10) {
                    oa10Var = (oa10) callerFrame;
                    break;
                }
            }
            if (oa10Var != null) {
                oa10Var.k0(coroutineContext, obj);
            }
        }
        return oa10Var;
    }
}
