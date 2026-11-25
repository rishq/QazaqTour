package defpackage;

import ch.qos.logback.core.CoreConstants;
import java.lang.annotation.Annotation;
import java.lang.annotation.Inherited;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes6.dex */
public final class deh implements Function0 {
    public final /* synthetic */ byte b;
    public final ieh c;

    public /* synthetic */ deh(ieh iehVar, byte b) {
        this.b = b;
        this.c = iehVar;
    }

    /* JADX WARN: Code duplicated, block: B:41:0x0108  */
    /* JADX WARN: Code duplicated, block: B:43:0x0114  */
    /* JADX WARN: Code duplicated, block: B:46:0x0135  */
    /* JADX WARN: Code duplicated, block: B:48:0x013a  */
    /* JADX WARN: Code duplicated, block: B:50:0x0140  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v14, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r13v15, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r13v17, types: [java.util.List] */
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() throws InvocationTargetException {
        x9l x9lVarT;
        ?? arrayList;
        ceh cehVarA;
        Class cls;
        byte b = this.b;
        boolean z = true;
        ieh iehVar = this.c;
        switch (b) {
            case 0:
                return new geh(iehVar);
            case 1:
                Class cls2 = iehVar.c;
                if (!Iterable.class.isAssignableFrom(cls2) && !Map.class.isAssignableFrom(cls2) && !CharSequence.class.isAssignableFrom(cls2) && !Number.class.isAssignableFrom(cls2)) {
                    z = false;
                }
                return Boolean.valueOf(z);
            case 2:
                jn4 jn4VarZ = iehVar.Z();
                Class cls3 = iehVar.c;
                mos mosVar = ((geh) iehVar.d.getValue()).a;
                dgh dghVar = bfh.b[0];
                Object objInvoke = mosVar.invoke();
                objInvoke.getClass();
                neu neuVar = (neu) objInvoke;
                b79 b79Var = neuVar.a;
                z9l z9lVar = b79Var.b;
                if (jn4VarZ.c && cls3.isAnnotationPresent(Metadata.class)) {
                    hn4 hn4Var = b79Var.t;
                    Set set = hn4.c;
                    x9lVarT = hn4Var.a(jn4VarZ, null);
                } else {
                    x9lVarT = vbh.t(z9lVar, jn4VarZ);
                }
                if (x9lVarT != null) {
                    return x9lVarT;
                }
                if (cls3.isSynthetic()) {
                    return ieh.Y(jn4VarZ, neuVar);
                }
                jos josVarF = cn3.F(cls3);
                blh blhVar = josVarF != null ? (blh) josVarF.b.d : null;
                switch (blhVar != null ? heh.a[blhVar.ordinal()] : -1) {
                    case -1:
                    case 6:
                        oa6.h("Unresolved class: ", cls3, " (kind = ", blhVar);
                        return null;
                    case 0:
                    default:
                        k530.a();
                        return null;
                    case 1:
                    case 2:
                    case 3:
                    case 4:
                        return ieh.Y(jn4VarZ, neuVar);
                    case 5:
                        oa6.h("Unknown class: ", cls3, " (kind = ", blhVar);
                        return null;
                }
            case 3:
                Class cls4 = iehVar.c;
                Annotation[] annotations = cls4.getAnnotations();
                if (annotations.length != cls4.getDeclaredAnnotations().length) {
                    ArrayList arrayList2 = new ArrayList();
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    Class superclass = cls4;
                    do {
                        Annotation[] declaredAnnotations = superclass.getDeclaredAnnotations();
                        for (int length = declaredAnnotations.length - 1; -1 < length; length--) {
                            Annotation annotation = declaredAnnotations[length];
                            if (!ieh.e.contains(vbh.E(vbh.A(annotation)).getName())) {
                                if (superclass != cls4) {
                                    evd evdVar = xa20.a;
                                    if (vbh.E(vbh.A(annotation)).getAnnotation(Inherited.class) != null) {
                                        if (xa20.j(vbh.A(annotation))) {
                                            Class<?> componentType = vbh.E(vbh.A(annotation)).getDeclaredMethod("value", null).getReturnType().getComponentType();
                                            componentType.getClass();
                                            if (vbh.E(tos.a.b(componentType)).getAnnotation(Inherited.class) != null) {
                                                evd evdVar2 = xa20.a;
                                                cehVarA = vbh.A(annotation);
                                                if (xa20.j(cehVarA)) {
                                                    Class<?> componentType2 = vbh.E(cehVarA).getDeclaredMethod("value", null).getReturnType().getComponentType();
                                                    componentType2.getClass();
                                                    cehVarA = tos.a.b(componentType2);
                                                }
                                                cls = (Class) linkedHashMap.get(cehVarA);
                                                if (cls == null) {
                                                    linkedHashMap.put(cehVarA, superclass);
                                                }
                                                if (cls != null || cls.equals(superclass)) {
                                                    arrayList2.add(annotation);
                                                }
                                            }
                                        } else {
                                            evd evdVar3 = xa20.a;
                                            cehVarA = vbh.A(annotation);
                                            if (xa20.j(cehVarA)) {
                                                Class<?> componentType3 = vbh.E(cehVarA).getDeclaredMethod("value", null).getReturnType().getComponentType();
                                                componentType3.getClass();
                                                cehVarA = tos.a.b(componentType3);
                                            }
                                            cls = (Class) linkedHashMap.get(cehVarA);
                                            if (cls == null) {
                                                linkedHashMap.put(cehVarA, superclass);
                                            }
                                            if (cls != null) {
                                                arrayList2.add(annotation);
                                            } else {
                                                arrayList2.add(annotation);
                                            }
                                        }
                                    }
                                } else {
                                    evd evdVar4 = xa20.a;
                                    cehVarA = vbh.A(annotation);
                                    if (xa20.j(cehVarA)) {
                                        Class<?> componentType4 = vbh.E(cehVarA).getDeclaredMethod("value", null).getReturnType().getComponentType();
                                        componentType4.getClass();
                                        cehVarA = tos.a.b(componentType4);
                                    }
                                    cls = (Class) linkedHashMap.get(cehVarA);
                                    if (cls == null) {
                                        linkedHashMap.put(cehVarA, superclass);
                                    }
                                    if (cls != null) {
                                        arrayList2.add(annotation);
                                    } else {
                                        arrayList2.add(annotation);
                                    }
                                }
                            }
                        }
                        superclass = superclass.getSuperclass();
                    } while (superclass != null);
                    arrayList = CollectionsKt.v0(arrayList2);
                } else {
                    arrayList = new ArrayList();
                    for (Annotation annotation2 : annotations) {
                        if (!ieh.e.contains(vbh.E(vbh.A(annotation2)).getName())) {
                            arrayList.add(annotation2);
                        }
                    }
                }
                return xa20.t(arrayList);
            case 4:
                Class cls5 = iehVar.c;
                if (cls5.isAnonymousClass()) {
                    return null;
                }
                jn4 jn4VarZ2 = iehVar.Z();
                if (!jn4VarZ2.c) {
                    String strB = jn4VarZ2.f().b();
                    strB.getClass();
                    return strB;
                }
                String simpleName = cls5.getSimpleName();
                Method enclosingMethod = cls5.getEnclosingMethod();
                if (enclosingMethod != null) {
                    return StringsKt.j0(simpleName, enclosingMethod.getName() + CoreConstants.DOLLAR, simpleName);
                }
                Constructor<?> enclosingConstructor = cls5.getEnclosingConstructor();
                if (enclosingConstructor == null) {
                    return StringsKt.i0(CoreConstants.DOLLAR, simpleName, simpleName);
                }
                return StringsKt.j0(simpleName, enclosingConstructor.getName() + CoreConstants.DOLLAR, simpleName);
            default:
                if (iehVar.c.isAnonymousClass()) {
                    return null;
                }
                jn4 jn4VarZ3 = iehVar.Z();
                if (jn4VarZ3.c) {
                    return null;
                }
                return jn4VarZ3.a().a.a;
        }
    }

    public /* synthetic */ deh(ieh iehVar, geh gehVar, byte b) {
        this.b = b;
        this.c = iehVar;
    }
}
