package androidx.fragment.app;

import defpackage.d6e;
import defpackage.obw;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class r {
    public static final obw a = new obw(0);

    public static Class b(ClassLoader classLoader, String str) throws ClassNotFoundException {
        obw obwVar = a;
        obw obwVar2 = (obw) obwVar.get(classLoader);
        if (obwVar2 == null) {
            obwVar2 = new obw(0);
            obwVar.put(classLoader, obwVar2);
        }
        Class cls = (Class) obwVar2.get(str);
        if (cls != null) {
            return cls;
        }
        Class<?> cls2 = Class.forName(str, false, classLoader);
        obwVar2.put(str, cls2);
        return cls2;
    }

    public static Class c(ClassLoader classLoader, String str) {
        try {
            return b(classLoader, str);
        } catch (ClassCastException e) {
            throw new Fragment.InstantiationException(d6e.B("Unable to instantiate fragment ", str, ": make sure class is a valid subclass of Fragment"), e);
        } catch (ClassNotFoundException e2) {
            throw new Fragment.InstantiationException(d6e.B("Unable to instantiate fragment ", str, ": make sure class name exists"), e2);
        }
    }

    public abstract Fragment a(String str);
}
