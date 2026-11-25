package defpackage;

import ch.qos.logback.core.CoreConstants;
import java.lang.annotation.Annotation;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class gg1 implements InvocationHandler {
    public final Class a;
    public final Map b;
    public final v2y c;
    public final v2y d;
    public final List e;

    public gg1(Class cls, Map map, v2y v2yVar, v2y v2yVar2, List list) {
        this.a = cls;
        this.b = map;
        this.c = v2yVar;
        this.d = v2yVar2;
        this.e = list;
    }

    @Override // java.lang.reflect.InvocationHandler
    public final Object invoke(Object obj, Method method, Object[] objArr) throws IllegalAccessException, InvocationTargetException {
        boolean zF;
        String name = method.getName();
        Class cls = this.a;
        if (name != null) {
            int iHashCode = name.hashCode();
            if (iHashCode != -1776922004) {
                if (iHashCode != 147696667) {
                    if (iHashCode == 1444986633 && name.equals("annotationType")) {
                        return cls;
                    }
                } else if (name.equals("hashCode")) {
                    return Integer.valueOf(((Number) this.d.getValue()).intValue());
                }
            } else if (name.equals("toString")) {
                return (String) this.c.getValue();
            }
        }
        boolean zF2 = Intrinsics.f(name, "equals");
        Map map = this.b;
        boolean z = false;
        if (!zF2 || objArr == null || objArr.length != 1) {
            if (map.containsKey(name)) {
                return map.get(name);
            }
            StringBuilder sb = new StringBuilder("Method is not supported: ");
            sb.append(method);
            sb.append(" (args: ");
            if (objArr == null) {
                objArr = new Object[0];
            }
            sb.append(w52.X(objArr));
            sb.append(CoreConstants.RIGHT_PARENTHESIS_CHAR);
            throw new zo6(sb.toString());
        }
        Object objM = w52.M(objArr);
        Annotation annotation = objM instanceof Annotation ? (Annotation) objM : null;
        if (Intrinsics.f(annotation != null ? vbh.E(vbh.A(annotation)) : null, cls)) {
            List<Method> list = this.e;
            if ((list instanceof Collection) && list.isEmpty()) {
                z = true;
            } else {
                for (Method method2 : list) {
                    Object obj2 = map.get(method2.getName());
                    Object objInvoke = method2.invoke(objM, null);
                    if (obj2 instanceof boolean[]) {
                        objInvoke.getClass();
                        zF = Arrays.equals((boolean[]) obj2, (boolean[]) objInvoke);
                    } else if (obj2 instanceof char[]) {
                        objInvoke.getClass();
                        zF = Arrays.equals((char[]) obj2, (char[]) objInvoke);
                    } else if (obj2 instanceof byte[]) {
                        objInvoke.getClass();
                        zF = Arrays.equals((byte[]) obj2, (byte[]) objInvoke);
                    } else if (obj2 instanceof short[]) {
                        objInvoke.getClass();
                        zF = Arrays.equals((short[]) obj2, (short[]) objInvoke);
                    } else if (obj2 instanceof int[]) {
                        objInvoke.getClass();
                        zF = Arrays.equals((int[]) obj2, (int[]) objInvoke);
                    } else if (obj2 instanceof float[]) {
                        objInvoke.getClass();
                        zF = Arrays.equals((float[]) obj2, (float[]) objInvoke);
                    } else if (obj2 instanceof long[]) {
                        objInvoke.getClass();
                        zF = Arrays.equals((long[]) obj2, (long[]) objInvoke);
                    } else if (obj2 instanceof double[]) {
                        objInvoke.getClass();
                        zF = Arrays.equals((double[]) obj2, (double[]) objInvoke);
                    } else if (obj2 instanceof Object[]) {
                        objInvoke.getClass();
                        zF = Arrays.equals((Object[]) obj2, (Object[]) objInvoke);
                    } else {
                        zF = Intrinsics.f(obj2, objInvoke);
                    }
                    if (!zF) {
                    }
                }
                z = true;
            }
        }
        return Boolean.valueOf(z);
    }
}
