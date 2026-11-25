package defpackage;

import java.lang.annotation.Annotation;
import java.lang.reflect.AnnotatedElement;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.Type;
import java.lang.reflect.WildcardType;
import java.util.ArrayList;
import java.util.Collection;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public abstract class tns extends pns implements c5h, n5h {
    @Override // defpackage.c5h
    public final ans a(evd evdVar) {
        evdVar.getClass();
        Member memberC = c();
        memberC.getClass();
        Annotation[] declaredAnnotations = ((AnnotatedElement) memberC).getDeclaredAnnotations();
        if (declaredAnnotations != null) {
            return b3j.x(declaredAnnotations, evdVar);
        }
        return null;
    }

    public final kns b() {
        Class<?> declaringClass = c().getDeclaringClass();
        declaringClass.getClass();
        return new kns(declaringClass);
    }

    public abstract Member c();

    public final ckl d() {
        String name = c().getName();
        return name != null ? ckl.e(name) : vww.a;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x003d  */
    /* JADX WARN: Code duplicated, block: B:24:0x0060  */
    /* JADX WARN: Code duplicated, block: B:36:0x0085  */
    public final ArrayList e(Type[] typeArr, Annotation[][] annotationArr, boolean z) {
        yns ensVar;
        yns wnsVar;
        boolean z2;
        typeArr.getClass();
        annotationArr.getClass();
        ArrayList arrayList = new ArrayList(typeArr.length);
        ArrayList arrayListD = chg.k.D(c());
        int size = arrayListD != null ? arrayListD.size() - typeArr.length : 0;
        int length = typeArr.length;
        for (int i = 0; i < length; i++) {
            Type type = typeArr[i];
            type.getClass();
            boolean z3 = type instanceof Class;
            if (z3) {
                Class cls = (Class) type;
                if (cls.isPrimitive()) {
                    wnsVar = new wns(cls);
                } else {
                    if (!(type instanceof GenericArrayType) || (z3 && ((Class) type).isArray())) {
                        ensVar = new ens(type);
                    } else {
                        ensVar = type instanceof WildcardType ? new bos((WildcardType) type) : new nns(type);
                    }
                    wnsVar = ensVar;
                }
            } else {
                if (type instanceof GenericArrayType) {
                    ensVar = new ens(type);
                } else {
                    ensVar = new ens(type);
                }
                wnsVar = ensVar;
            }
            String str = null;
            if (arrayListD != null) {
                String str2 = (String) CollectionsKt.W(i + size, arrayListD);
                if (str2 == null) {
                    ktg.c(i, size, d(), wnsVar, this);
                    return null;
                }
                str = str2;
            }
            if (z) {
                z2 = true;
                if (i != typeArr.length - 1) {
                    z2 = false;
                }
            } else {
                z2 = false;
            }
            arrayList.add(new aos(wnsVar, annotationArr[i], str, z2));
        }
        return arrayList;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof tns) && Intrinsics.f(c(), ((tns) obj).c());
    }

    public final dp20 f() {
        int modifiers = c().getModifiers();
        if (Modifier.isPublic(modifiers)) {
            return xo20.c;
        }
        if (Modifier.isPrivate(modifiers)) {
            return uo20.c;
        }
        if (Modifier.isProtected(modifiers)) {
            return Modifier.isStatic(modifiers) ? i7h.c : h7h.c;
        }
        return g7h.c;
    }

    public final boolean g() {
        return Modifier.isAbstract(((Method) c()).getModifiers());
    }

    @Override // defpackage.c5h
    public final Collection getAnnotations() {
        Member memberC = c();
        memberC.getClass();
        Annotation[] declaredAnnotations = ((AnnotatedElement) memberC).getDeclaredAnnotations();
        return declaredAnnotations != null ? b3j.z(declaredAnnotations) : y9a.b;
    }

    public final boolean h() {
        return Modifier.isFinal(c().getModifiers());
    }

    public final int hashCode() {
        return c().hashCode();
    }

    public final boolean i() {
        return Modifier.isStatic(c().getModifiers());
    }

    public final String toString() {
        return getClass().getName() + ": " + c();
    }
}
