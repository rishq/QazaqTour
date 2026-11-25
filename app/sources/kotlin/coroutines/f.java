package kotlin.coroutines;

import defpackage.oh5;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class f {
    public static Object a(CoroutineContext.Element element, Object obj, Function2 function2) {
        function2.getClass();
        return function2.invoke(obj, element);
    }

    public static CoroutineContext.Element b(CoroutineContext.Element element, g gVar) {
        gVar.getClass();
        if (Intrinsics.f(element.getKey(), gVar)) {
            return element;
        }
        return null;
    }

    public static CoroutineContext c(CoroutineContext.Element element, g gVar) {
        gVar.getClass();
        return Intrinsics.f(element.getKey(), gVar) ? h.b : element;
    }

    public static CoroutineContext d(CoroutineContext.Element element, CoroutineContext coroutineContext) {
        coroutineContext.getClass();
        return coroutineContext == h.b ? element : (CoroutineContext) coroutineContext.fold(element, new oh5((byte) 10));
    }
}
