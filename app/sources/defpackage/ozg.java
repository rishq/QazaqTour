package defpackage;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.h;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public class ozg {
    /* JADX WARN: Multi-variable type inference failed */
    public static Continuation a(Function2 function2, Object obj, Continuation continuation) {
        function2.getClass();
        continuation.getClass();
        if (function2 instanceof x23) {
            return ((x23) function2).create(obj, continuation);
        }
        CoroutineContext context = continuation.getContext();
        return context == h.b ? new kzg(function2, obj, continuation) : new lzg(continuation, context, function2, obj);
    }

    public static Continuation b(Continuation continuation) {
        Continuation<Object> continuationIntercepted;
        continuation.getClass();
        yk6 yk6Var = continuation instanceof yk6 ? (yk6) continuation : null;
        return (yk6Var == null || (continuationIntercepted = yk6Var.intercepted()) == null) ? continuation : continuationIntercepted;
    }

    public static Object c(Function2 function2, Object obj, Continuation continuation) {
        function2.getClass();
        CoroutineContext context = continuation.getContext();
        Object mzgVar = context == h.b ? new mzg(continuation) : new nzg(continuation, context);
        p310.e(2, function2);
        return function2.invoke(obj, mzgVar);
    }
}
