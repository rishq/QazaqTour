package defpackage;

import ch.qos.logback.core.CoreConstants;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class cfh implements ym4 {
    public static final Regex b = new Regex("<v#(\\d+)>");

    public static void H(ArrayList arrayList, List list, boolean z, boolean z2) {
        if (Intrinsics.f(CollectionsKt.f0(list), DefaultConstructorMarker.class)) {
            list = list.subList(0, list.size() - 1);
        }
        int size = z2 ? list.size() - 1 : list.size();
        arrayList.addAll(list);
        int i = (size + 31) / 32;
        for (int i2 = 0; i2 < i; i2++) {
            Class cls = Integer.TYPE;
            cls.getClass();
            arrayList.add(cls);
        }
        arrayList.add(z ? DefaultConstructorMarker.class : Object.class);
    }

    public static Method V(Class cls, String str, Class[] clsArr, Class cls2, boolean z) {
        Class clsN;
        Method methodV;
        if (z) {
            clsArr[0] = cls;
        }
        Method methodX = X(cls, str, clsArr, cls2);
        if (methodX != null) {
            return methodX;
        }
        Class superclass = cls.getSuperclass();
        if (superclass != null && (methodV = V(superclass, str, clsArr, cls2, z)) != null) {
            return methodV;
        }
        Class<?>[] interfaces = cls.getInterfaces();
        interfaces.getClass();
        for (Class<?> cls3 : interfaces) {
            cls3.getClass();
            Method methodV2 = V(cls3, str, clsArr, cls2, z);
            if (methodV2 != null) {
                return methodV2;
            }
            if (z && (clsN = eo1.N(zms.d(cls3), cls3.getName().concat("$DefaultImpls"))) != null) {
                clsArr[0] = cls3;
                Method methodX2 = X(clsN, str, clsArr, cls2);
                if (methodX2 != null) {
                    return methodX2;
                }
            }
        }
        return null;
    }

    public static Constructor W(List list, Class cls) {
        try {
            Class[] clsArr = (Class[]) list.toArray(new Class[0]);
            return cls.getDeclaredConstructor((Class[]) Arrays.copyOf(clsArr, clsArr.length));
        } catch (NoSuchMethodException unused) {
            return null;
        }
    }

    public static Method X(Class cls, String str, Class[] clsArr, Class cls2) {
        try {
            Method declaredMethod = cls.getDeclaredMethod(str, (Class[]) Arrays.copyOf(clsArr, clsArr.length));
            if (Intrinsics.f(declaredMethod.getReturnType(), cls2)) {
                return declaredMethod;
            }
            Method[] declaredMethods = cls.getDeclaredMethods();
            declaredMethods.getClass();
            for (Method method : declaredMethods) {
                if (Intrinsics.f(method.getName(), str) && Intrinsics.f(method.getReturnType(), cls2) && Arrays.equals(method.getParameterTypes(), clsArr)) {
                    return method;
                }
            }
            return null;
        } catch (NoSuchMethodException unused) {
            return null;
        }
    }

    public final kmh I(int i, String str) {
        str.getClass();
        lkh lkhVarS = S(i);
        if (lkhVarS == null) {
            return null;
        }
        if (lkhVarS.b() == null) {
            return nb2.f(lkhVarS) ? new ulh(this, str, null, lkhVarS, beh.k) : new kmh(this, str, null, lkhVarS, beh.k);
        }
        throw new zo6("Local property " + lkhVarS.a() + " is an extension, which is not yet supported");
    }

    public final Constructor J(String str) {
        str.getClass();
        Class clsS = s();
        ArrayList arrayList = new ArrayList();
        H(arrayList, xa20.m(zms.d(s()), str, false).k(), true, false);
        Unit unit = Unit.a;
        return W(arrayList, clsS);
    }

    public final Method K(String str, String str2, boolean z, boolean z2) {
        str.getClass();
        str2.getClass();
        if (str.equals("<init>")) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        if (z) {
            arrayList.add(s());
        }
        ijc ijcVarM = xa20.m(zms.d(s()), str2, true);
        H(arrayList, ijcVarM.k(), false, z2);
        Class clsT = T();
        String strConcat = str.concat("$default");
        Class[] clsArr = (Class[]) arrayList.toArray(new Class[0]);
        Class clsM = ijcVarM.m();
        clsM.getClass();
        return V(clsT, strConcat, clsArr, clsM, z);
    }

    public final Field L(String str) throws NoSuchFieldException {
        str.getClass();
        Class cls = ((ieh) this).c;
        Field declaredField = cls.getDeclaredField(str);
        if (declaredField != null) {
            return declaredField;
        }
        StringBuilder sb = new StringBuilder("Field ");
        sb.append(str);
        sb.append(" not found in ");
        sb.append(cls);
        sb.append(CoreConstants.COLON_CHAR);
        Field[] declaredFields = cls.getDeclaredFields();
        declaredFields.getClass();
        sb.append(declaredFields.length == 0 ? " no fields found" : "\n".concat(w52.H(declaredFields, "\n", null, null, x4h.n, 30)));
        throw new zo6(sb.toString());
    }

    public final Method M(String str, String str2) {
        Method methodV;
        str.getClass();
        str2.getClass();
        if (str.equals("<init>")) {
            return null;
        }
        ijc ijcVarM = xa20.m(zms.d(s()), str2, true);
        Class[] clsArr = (Class[]) ijcVarM.k().toArray(new Class[0]);
        Class clsM = ijcVarM.m();
        clsM.getClass();
        Method methodV2 = V(T(), str, clsArr, clsM, false);
        if (methodV2 != null) {
            return methodV2;
        }
        if (!T().isInterface() || (methodV = V(Object.class, str, clsArr, clsM, false)) == null) {
            return null;
        }
        return methodV;
    }

    public final lkh N(String str, String str2) {
        str.getClass();
        str2.getClass();
        List listA = ((sfh) ((tfh) this).d.getValue()).a();
        ArrayList arrayList = new ArrayList();
        Iterator it = listA.iterator();
        while (it.hasNext()) {
            oz4.w(arrayList, ((kkh) it.next()).a());
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            lkh lkhVar = (lkh) obj;
            if (Intrinsics.f(lkhVar.a(), str) && Intrinsics.f(wv7.t(lkhVar, this), str2)) {
                arrayList2.add(obj);
            }
        }
        if (arrayList2.isEmpty()) {
            StringBuilder sbW = rr4.w("Property '", str, "' (JVM signature: ", str2, ") not resolved in ");
            sbW.append(this);
            throw new zo6(sbW.toString());
        }
        if (arrayList2.size() <= 1) {
            return (lkh) CollectionsKt.x0(arrayList2);
        }
        StringBuilder sbW2 = rr4.w("Property '", str, "' (JVM signature: ", str2, ") resolved in several methods in ");
        sbW2.append(this);
        throw new zo6(sbW2.toString());
    }

    public Collection O() {
        t9a.Y();
        throw null;
    }

    public Collection P() {
        t9a.Y();
        throw null;
    }

    public Collection Q(ckl cklVar) {
        t9a.Y();
        throw null;
    }

    public ekr R(int i) {
        return null;
    }

    public lkh S(int i) {
        return null;
    }

    public Class T() {
        Class clsE = zms.e(s());
        return clsE == null ? s() : clsE;
    }

    public Collection U(ckl cklVar) {
        t9a.Y();
        throw null;
    }
}
