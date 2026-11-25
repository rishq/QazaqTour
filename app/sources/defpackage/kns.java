package defpackage;

import java.lang.annotation.Annotation;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.TypeVariable;
import java.util.ArrayList;
import java.util.Collection;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class kns extends pns implements c5h, f5h {
    public final Class a;

    public kns(Class cls) {
        cls.getClass();
        this.a = cls;
    }

    @Override // defpackage.c5h
    public final ans a(evd evdVar) {
        Annotation[] declaredAnnotations;
        evdVar.getClass();
        Class cls = this.a;
        if (cls == null || (declaredAnnotations = cls.getDeclaredAnnotations()) == null) {
            return null;
        }
        return b3j.x(declaredAnnotations, evdVar);
    }

    public final Class b() {
        return this.a;
    }

    public final Collection c() {
        Field[] declaredFields = this.a.getDeclaredFields();
        declaredFields.getClass();
        return zlv.r(zlv.o(zlv.i(w52.s(declaredFields), hns.b), ins.b));
    }

    public final evd d() {
        return zms.a(this.a).a();
    }

    public final Collection e() {
        Method[] declaredMethods = this.a.getDeclaredMethods();
        declaredMethods.getClass();
        return zlv.r(zlv.o(zlv.h(w52.s(declaredMethods), new c1(this, (byte) 28)), jns.b));
    }

    public final boolean equals(Object obj) {
        if (obj instanceof kns) {
            return Intrinsics.f(this.a, ((kns) obj).a);
        }
        return false;
    }

    public final ckl f() {
        Class cls = this.a;
        if (!cls.isAnonymousClass()) {
            return ckl.e(cls.getSimpleName());
        }
        String name = cls.getName();
        return ckl.e(StringsKt.l0(name, ".", name));
    }

    public final kns g() {
        Class<?> declaringClass = this.a.getDeclaringClass();
        if (declaringClass != null) {
            return new kns(declaringClass);
        }
        return null;
    }

    @Override // defpackage.c5h
    public final Collection getAnnotations() {
        Annotation[] declaredAnnotations;
        Class cls = this.a;
        return (cls == null || (declaredAnnotations = cls.getDeclaredAnnotations()) == null) ? y9a.b : b3j.z(declaredAnnotations);
    }

    @Override // defpackage.b7h
    public final ArrayList getTypeParameters() {
        TypeVariable[] typeParameters = this.a.getTypeParameters();
        typeParameters.getClass();
        ArrayList arrayList = new ArrayList(typeParameters.length);
        for (TypeVariable typeVariable : typeParameters) {
            arrayList.add(new zns(typeVariable));
        }
        return arrayList;
    }

    public final ArrayList h() {
        Class cls = this.a;
        cls.getClass();
        skd skdVar = nw4.t;
        Object[] objArr = null;
        if (skdVar == null) {
            try {
                skdVar = new skd(Class.class.getMethod("isSealed", null), Class.class.getMethod("getPermittedSubclasses", null), Class.class.getMethod("isRecord", null), Class.class.getMethod("getRecordComponents", null), (byte) 19);
            } catch (NoSuchMethodException unused) {
                skdVar = new skd(objArr, objArr, objArr, objArr, (byte) 19);
            }
            nw4.t = skdVar;
        }
        Method method = (Method) skdVar.e;
        objArr = method != null ? (Object[]) method.invoke(cls, null) : null;
        if (objArr == null) {
            objArr = new Object[0];
        }
        ArrayList arrayList = new ArrayList(objArr.length);
        for (Object obj : objArr) {
            arrayList.add(new xns(obj));
        }
        return arrayList;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final boolean i() {
        return this.a.isAnnotation();
    }

    public final boolean j() throws IllegalAccessException, InvocationTargetException {
        Class cls = this.a;
        cls.getClass();
        skd skdVar = nw4.t;
        Boolean bool = null;
        if (skdVar == null) {
            try {
                skdVar = new skd(Class.class.getMethod("isSealed", null), Class.class.getMethod("getPermittedSubclasses", null), Class.class.getMethod("isRecord", null), Class.class.getMethod("getRecordComponents", null), (byte) 19);
            } catch (NoSuchMethodException unused) {
                skdVar = new skd(bool, bool, bool, bool, (byte) 19);
            }
            nw4.t = skdVar;
        }
        Method method = (Method) skdVar.d;
        if (method != null) {
            Object objInvoke = method.invoke(cls, null);
            objInvoke.getClass();
            bool = (Boolean) objInvoke;
        }
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    public final String toString() {
        return kns.class.getName() + ": " + this.a;
    }
}
