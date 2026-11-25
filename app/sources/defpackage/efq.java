package defpackage;

import java.lang.reflect.Method;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class efq {
    public static final efq a = new efq();
    public static final Method b;
    public static final Method c;

    static {
        Method method;
        Method method2;
        Method[] methods = Throwable.class.getMethods();
        methods.getClass();
        int length = methods.length;
        int i = 0;
        while (true) {
            method = null;
            if (i >= length) {
                method2 = null;
                break;
            }
            method2 = methods[i];
            if (Intrinsics.f(method2.getName(), "addSuppressed")) {
                Class<?>[] parameterTypes = method2.getParameterTypes();
                parameterTypes.getClass();
                if (Intrinsics.f(w52.N(parameterTypes), Throwable.class)) {
                    break;
                }
            }
            i++;
        }
        b = method2;
        for (Method method3 : methods) {
            if (Intrinsics.f(method3.getName(), "getSuppressed")) {
                method = method3;
                break;
            }
        }
        c = method;
    }
}
