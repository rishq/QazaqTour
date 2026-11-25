package defpackage;

import java.lang.annotation.Annotation;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public abstract class n7j {
    public static final bor a;

    static {
        Object fctVar;
        try {
            ect ectVar = gct.c;
            ClassLoader classLoader = iqu.class.getClassLoader();
            classLoader.getClass();
            Method method = classLoader.loadClass("androidx.compose.ui.platform.AndroidCompositionLocals_androidKt").getMethod("getLocalSavedStateRegistryOwner", null);
            Annotation[] annotations = method.getAnnotations();
            annotations.getClass();
            int length = annotations.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    Object objInvoke = method.invoke(null, null);
                    if (objInvoke instanceof bor) {
                        fctVar = (bor) objInvoke;
                        break;
                    }
                } else if (!(annotations[i] instanceof v39)) {
                    i++;
                }
                fctVar = null;
                break;
            }
        } catch (Throwable th) {
            ect ectVar2 = gct.c;
            fctVar = new fct(th);
        }
        ect ectVar3 = gct.c;
        bor bx9Var = (bor) (fctVar instanceof fct ? null : fctVar);
        if (bx9Var == null) {
            bx9Var = new bx9(new v5j((byte) 2), (byte) 1);
        }
        a = bx9Var;
    }

    public static final bor a() {
        return a;
    }
}
