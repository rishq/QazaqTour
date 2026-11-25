package defpackage;

import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class xn4 {
    public static final xn4 c = new xn4();
    public final HashMap a = new HashMap();
    public final HashMap b = new HashMap();

    public static void b(HashMap map, wn4 wn4Var, j7i j7iVar, Class cls) {
        j7i j7iVar2 = (j7i) map.get(wn4Var);
        if (j7iVar2 == null || j7iVar == j7iVar2) {
            if (j7iVar2 == null) {
                map.put(wn4Var, j7iVar);
                return;
            }
            return;
        }
        throw new IllegalArgumentException("Method " + wn4Var.b.getName() + " in " + cls.getName() + " already declared with different @OnLifecycleEvent value: previous value " + j7iVar2 + ", new value " + j7iVar);
    }

    public final vn4 a(Class cls, Method[] methodArr) {
        int i;
        Class superclass = cls.getSuperclass();
        HashMap map = new HashMap();
        HashMap map2 = this.a;
        if (superclass != null) {
            vn4 vn4VarA = (vn4) map2.get(superclass);
            if (vn4VarA == null) {
                vn4VarA = a(superclass, null);
            }
            map.putAll(vn4VarA.b);
        }
        for (Class<?> cls2 : cls.getInterfaces()) {
            vn4 vn4VarA2 = (vn4) map2.get(cls2);
            if (vn4VarA2 == null) {
                vn4VarA2 = a(cls2, null);
            }
            for (Map.Entry entry : vn4VarA2.b.entrySet()) {
                b(map, (wn4) entry.getKey(), (j7i) entry.getValue(), cls);
            }
        }
        if (methodArr == null) {
            try {
                methodArr = cls.getDeclaredMethods();
            } catch (NoClassDefFoundError e) {
                bwm.q("The observer class has some methods that use newer APIs which are not available in the current OS version. Lifecycles cannot access even other methods so you should make sure that your observer classes only access framework classes that are available in your min API level OR use lifecycle:compiler annotation processor.", e);
                return null;
            }
        }
        boolean z = false;
        for (Method method : methodArr) {
            h5o h5oVar = (h5o) method.getAnnotation(h5o.class);
            if (h5oVar != null) {
                Class<?>[] parameterTypes = method.getParameterTypes();
                if (parameterTypes.length <= 0) {
                    i = 0;
                } else {
                    if (!l8i.class.isAssignableFrom(parameterTypes[0])) {
                        k530.l("invalid parameter type. Must be one and instanceof LifecycleOwner");
                        return null;
                    }
                    i = 1;
                }
                j7i j7iVarValue = h5oVar.value();
                if (parameterTypes.length > 1) {
                    if (!j7i.class.isAssignableFrom(parameterTypes[1])) {
                        k530.l("invalid parameter type. second arg must be an event");
                        return null;
                    }
                    if (j7iVarValue != j7i.ON_ANY) {
                        k530.l("Second arg is supported only for ON_ANY value");
                        return null;
                    }
                    i = 2;
                }
                if (parameterTypes.length > 2) {
                    k530.l("cannot have more than 2 params");
                    return null;
                }
                b(map, new wn4(method, i), j7iVarValue, cls);
                z = true;
            }
        }
        vn4 vn4Var = new vn4(map);
        map2.put(cls, vn4Var);
        this.b.put(cls, Boolean.valueOf(z));
        return vn4Var;
    }
}
