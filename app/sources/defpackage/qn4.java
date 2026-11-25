package defpackage;

import ch.qos.logback.core.CoreConstants;
import java.lang.reflect.Constructor;
import java.lang.reflect.GenericDeclaration;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class qn4 implements ceh, ym4, klh {
    public static final pn4 c = new pn4(null);
    public static final Map d;
    public final Class b;

    static {
        List listJ = iz4.j(Function0.class, Function1.class, Function2.class, y3e.class, a4e.class, c4e.class, d4e.class, e4e.class, f4e.class, g4e.class, j3e.class, k3e.class, l3e.class, m3e.class, n3e.class, o3e.class, p3e.class, q3e.class, r3e.class, s3e.class, u3e.class, v3e.class, w3e.class);
        ArrayList arrayList = new ArrayList(jz4.q(10, listJ));
        int i = 0;
        for (Object obj : listJ) {
            int i2 = i + 1;
            if (i < 0) {
                iz4.p();
                throw null;
            }
            arrayList.add(new Pair((Class) obj, Integer.valueOf(i)));
            i = i2;
        }
        d = sjk.l(arrayList);
    }

    public qn4(Class cls) {
        cls.getClass();
        this.b = cls;
    }

    public static void d() {
        throw new rmh();
    }

    @Override // defpackage.ceh
    public final String A() {
        String strB;
        c.getClass();
        Class cls = this.b;
        cls.getClass();
        String strConcat = null;
        if (cls.isAnonymousClass()) {
            return null;
        }
        if (!cls.isLocalClass()) {
            if (!cls.isArray()) {
                String strB2 = pn4.b(cls.getName());
                return strB2 == null ? cls.getSimpleName() : strB2;
            }
            Class<?> componentType = cls.getComponentType();
            if (componentType.isPrimitive() && (strB = pn4.b(componentType.getName())) != null) {
                strConcat = strB.concat("Array");
            }
            return strConcat == null ? "Array" : strConcat;
        }
        String simpleName = cls.getSimpleName();
        Method enclosingMethod = cls.getEnclosingMethod();
        if (enclosingMethod != null) {
            return StringsKt.j0(simpleName, enclosingMethod.getName() + CoreConstants.DOLLAR, simpleName);
        }
        Constructor<?> enclosingConstructor = cls.getEnclosingConstructor();
        if (enclosingConstructor == null) {
            return StringsKt.i0(CoreConstants.DOLLAR, simpleName, simpleName);
        }
        return StringsKt.j0(simpleName, enclosingConstructor.getName() + CoreConstants.DOLLAR, simpleName);
    }

    @Override // defpackage.ceh
    public final List c() {
        d();
        throw null;
    }

    @Override // defpackage.ceh
    public final Collection e() {
        d();
        throw null;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof qn4) && vbh.F(this).equals(vbh.F((ceh) obj));
    }

    @Override // defpackage.klh
    public final GenericDeclaration findJavaDeclaration() {
        return this.b;
    }

    @Override // defpackage.ceh
    public final boolean g() {
        d();
        throw null;
    }

    @Override // defpackage.zdh
    public final List getAnnotations() {
        d();
        throw null;
    }

    @Override // defpackage.ceh, defpackage.lgh
    public final List getTypeParameters() {
        d();
        throw null;
    }

    @Override // defpackage.ceh
    public final Collection h() {
        d();
        throw null;
    }

    @Override // defpackage.ceh
    public final int hashCode() {
        return vbh.F(this).hashCode();
    }

    @Override // defpackage.ceh
    public final List i() {
        d();
        throw null;
    }

    @Override // defpackage.ceh
    public final Object j() {
        d();
        throw null;
    }

    @Override // defpackage.ceh
    public final boolean l() {
        d();
        throw null;
    }

    @Override // defpackage.ceh
    public final boolean m() {
        d();
        throw null;
    }

    @Override // defpackage.ceh
    public final boolean q(Object obj) {
        c.getClass();
        Class clsF = this.b;
        clsF.getClass();
        Map map = d;
        map.getClass();
        Integer num = (Integer) map.get(clsF);
        if (num != null) {
            return p310.f(num.intValue(), obj);
        }
        if (clsF.isPrimitive()) {
            clsF = vbh.F(tos.a.b(clsF));
        }
        return clsF.isInstance(obj);
    }

    @Override // defpackage.ceh
    public final Collection r() {
        d();
        throw null;
    }

    @Override // defpackage.ym4
    public final Class s() {
        return this.b;
    }

    @Override // defpackage.ceh
    public final String t() {
        String strA;
        c.getClass();
        Class cls = this.b;
        cls.getClass();
        String strConcat = null;
        if (cls.isAnonymousClass() || cls.isLocalClass()) {
            return null;
        }
        if (!cls.isArray()) {
            String strA2 = pn4.a(cls.getName());
            return strA2 == null ? cls.getCanonicalName() : strA2;
        }
        Class<?> componentType = cls.getComponentType();
        if (componentType.isPrimitive() && (strA = pn4.a(componentType.getName())) != null) {
            strConcat = strA.concat("Array");
        }
        return strConcat == null ? "kotlin.Array" : strConcat;
    }

    public final String toString() {
        return this.b.toString() + " (Kotlin reflection is not available)";
    }

    @Override // defpackage.ceh
    public final boolean z() {
        d();
        throw null;
    }
}
