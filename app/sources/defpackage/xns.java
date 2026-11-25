package defpackage;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Member;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class xns extends tns {
    public final Object a;

    public xns(Object obj) {
        obj.getClass();
        this.a = obj;
    }

    @Override // defpackage.tns
    public final Member c() throws IllegalAccessException, InvocationTargetException {
        Object obj = this.a;
        obj.getClass();
        p9b p9bVar = u84.t;
        Method method = null;
        if (p9bVar == null) {
            Class<?> cls = obj.getClass();
            byte b = 16;
            try {
                p9bVar = new p9b(cls.getMethod("getType", null), cls.getMethod("getAccessor", null), b);
            } catch (NoSuchMethodException unused) {
                p9bVar = new p9b(method, method, b);
            }
            u84.t = p9bVar;
        }
        Method method2 = (Method) p9bVar.d;
        if (method2 != null) {
            Object objInvoke = method2.invoke(obj, null);
            objInvoke.getClass();
            method = (Method) objInvoke;
        }
        if (method != null) {
            return method;
        }
        throw new NoSuchMethodError("Can't find `getAccessor` method");
    }

    public final yns j() throws IllegalAccessException, InvocationTargetException {
        Object obj = this.a;
        obj.getClass();
        p9b p9bVar = u84.t;
        Class cls = null;
        if (p9bVar == null) {
            Class<?> cls2 = obj.getClass();
            byte b = 16;
            try {
                p9bVar = new p9b(cls2.getMethod("getType", null), cls2.getMethod("getAccessor", null), b);
            } catch (NoSuchMethodException unused) {
                p9bVar = new p9b(cls, cls, b);
            }
            u84.t = p9bVar;
        }
        Method method = (Method) p9bVar.c;
        if (method != null) {
            Object objInvoke = method.invoke(obj, null);
            objInvoke.getClass();
            cls = (Class) objInvoke;
        }
        if (cls != null) {
            return new nns(cls);
        }
        throw new NoSuchMethodError("Can't find `getType` method");
    }
}
