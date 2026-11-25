package defpackage;

import ch.qos.logback.core.CoreConstants;
import java.lang.annotation.Annotation;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicIntegerArray;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicLongArray;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.atomic.AtomicReferenceArray;
import kotlin.text.StringsKt;
import kotlin.text.c;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class v6h {
    public static final String a;
    public static final String b;
    public static final String c;
    public static final String d;
    public static final jn4 e;
    public static final evd f;
    public static final jn4 g;
    public static final HashMap h;
    public static final HashMap i;
    public static final HashMap j;
    public static final HashMap k;
    public static final HashMap l;
    public static final HashMap m;
    public static final LinkedHashSet n;
    public static final List o;

    static {
        StringBuilder sb = new StringBuilder();
        w4e w4eVar = w4e.d;
        sb.append(w4eVar.a);
        sb.append(CoreConstants.DOT);
        sb.append(w4eVar.b);
        a = sb.toString();
        StringBuilder sb2 = new StringBuilder();
        x4e x4eVar = x4e.d;
        sb2.append(x4eVar.a);
        sb2.append(CoreConstants.DOT);
        sb2.append(x4eVar.b);
        b = sb2.toString();
        StringBuilder sb3 = new StringBuilder();
        z4e z4eVar = z4e.d;
        sb3.append(z4eVar.a);
        sb3.append(CoreConstants.DOT);
        sb3.append(z4eVar.b);
        c = sb3.toString();
        StringBuilder sb4 = new StringBuilder();
        y4e y4eVar = y4e.d;
        sb4.append(y4eVar.a);
        sb4.append(CoreConstants.DOT);
        sb4.append(y4eVar.b);
        d = sb4.toString();
        jn4 jn4VarL = oie.L(new evd("kotlin.jvm.functions.FunctionN"));
        e = jn4VarL;
        f = jn4VarL.a();
        g = c2x.x;
        d(Class.class);
        h = new HashMap();
        i = new HashMap();
        j = new HashMap();
        k = new HashMap();
        l = new HashMap();
        m = new HashMap();
        n = new LinkedHashSet();
        jn4 jn4VarL2 = oie.L(j2x.B);
        evd evdVar = j2x.J;
        evd evdVar2 = jn4VarL2.a;
        u6h u6hVar = new u6h(d(Iterable.class), jn4VarL2, new jn4(evdVar2, j740.W(evdVar, evdVar2), false));
        jn4 jn4VarL3 = oie.L(j2x.A);
        evd evdVar3 = j2x.I;
        evd evdVar4 = jn4VarL3.a;
        u6h u6hVar2 = new u6h(d(Iterator.class), jn4VarL3, new jn4(evdVar4, j740.W(evdVar3, evdVar4), false));
        jn4 jn4VarL4 = oie.L(j2x.C);
        evd evdVar5 = j2x.K;
        evd evdVar6 = jn4VarL4.a;
        u6h u6hVar3 = new u6h(d(Collection.class), jn4VarL4, new jn4(evdVar6, j740.W(evdVar5, evdVar6), false));
        jn4 jn4VarL5 = oie.L(j2x.D);
        evd evdVar7 = j2x.L;
        evd evdVar8 = jn4VarL5.a;
        u6h u6hVar4 = new u6h(d(List.class), jn4VarL5, new jn4(evdVar8, j740.W(evdVar7, evdVar8), false));
        jn4 jn4VarL6 = oie.L(j2x.F);
        evd evdVar9 = j2x.N;
        evd evdVar10 = jn4VarL6.a;
        u6h u6hVar5 = new u6h(d(Set.class), jn4VarL6, new jn4(evdVar10, j740.W(evdVar9, evdVar10), false));
        jn4 jn4VarL7 = oie.L(j2x.E);
        evd evdVar11 = j2x.M;
        evd evdVar12 = jn4VarL7.a;
        u6h u6hVar6 = new u6h(d(ListIterator.class), jn4VarL7, new jn4(evdVar12, j740.W(evdVar11, evdVar12), false));
        evd evdVar13 = j2x.G;
        jn4 jn4VarL8 = oie.L(evdVar13);
        evd evdVar14 = j2x.O;
        evd evdVar15 = jn4VarL8.a;
        u6h u6hVar7 = new u6h(d(Map.class), jn4VarL8, new jn4(evdVar15, j740.W(evdVar14, evdVar15), false));
        jn4 jn4VarD = oie.L(evdVar13).d(j2x.H.a.g());
        evd evdVar16 = j2x.P;
        evd evdVar17 = jn4VarD.a;
        List<u6h> listJ = iz4.j(u6hVar, u6hVar2, u6hVar3, u6hVar4, u6hVar5, u6hVar6, u6hVar7, new u6h(d(Map.Entry.class), jn4VarD, new jn4(evdVar17, j740.W(evdVar16, evdVar17), false)));
        o = listJ;
        c(Object.class, j2x.a);
        c(String.class, j2x.f);
        c(CharSequence.class, j2x.e);
        a(d(Throwable.class), oie.L(j2x.k));
        c(Cloneable.class, j2x.c);
        c(Number.class, j2x.i);
        a(d(Comparable.class), oie.L(j2x.l));
        c(Enum.class, j2x.j);
        a(d(Annotation.class), oie.L(j2x.s));
        for (u6h u6hVar8 : listJ) {
            jn4 jn4Var = u6hVar8.a;
            jn4 jn4Var2 = u6hVar8.b;
            jn4 jn4Var3 = u6hVar8.c;
            a(jn4Var, jn4Var2);
            b(jn4Var3.a(), jn4Var);
            l.put(jn4Var3, jn4Var2);
            m.put(jn4Var2, jn4Var3);
            evd evdVarA = jn4Var2.a();
            evd evdVarA2 = jn4Var3.a();
            j.put(jn4Var3.a().a, evdVarA);
            k.put(evdVarA.a, evdVarA2);
        }
        for (vch vchVar : vch.values()) {
            evd wrapperFqName = vchVar.getWrapperFqName();
            wrapperFqName.getClass();
            jn4 jn4VarL9 = oie.L(wrapperFqName);
            l5r primitiveType = vchVar.getPrimitiveType();
            primitiveType.getClass();
            a(jn4VarL9, oie.L(k2x.k.a(primitiveType.getTypeName())));
        }
        for (jn4 jn4Var4 : sc5.a) {
            a(oie.L(new evd("kotlin.jvm.internal." + jn4Var4.f().b() + "CompanionObject")), jn4Var4.d(vww.b));
        }
        for (int i2 = 0; i2 < 23; i2++) {
            a(oie.L(new evd(fbu.f(i2, "kotlin.jvm.functions.Function"))), new jn4(k2x.k, ckl.e("Function" + i2)));
            b(new evd(rr4.q(new StringBuilder(), b, i2)), g);
        }
        for (int i3 = 0; i3 < 22; i3++) {
            b(new evd(rr4.q(new StringBuilder(), d, i3)), g);
        }
        b(new evd("kotlin.concurrent.atomics.AtomicInt"), d(AtomicInteger.class));
        b(new evd("kotlin.concurrent.atomics.AtomicLong"), d(AtomicLong.class));
        b(new evd("kotlin.concurrent.atomics.AtomicBoolean"), d(AtomicBoolean.class));
        b(new evd("kotlin.concurrent.atomics.AtomicReference"), d(AtomicReference.class));
        b(new evd("kotlin.concurrent.atomics.AtomicIntArray"), d(AtomicIntegerArray.class));
        b(new evd("kotlin.concurrent.atomics.AtomicLongArray"), d(AtomicLongArray.class));
        b(new evd("kotlin.concurrent.atomics.AtomicArray"), d(AtomicReferenceArray.class));
        b(j2x.b.i(), d(Void.class));
    }

    public static void a(jn4 jn4Var, jn4 jn4Var2) {
        h.put(jn4Var.a().a, jn4Var2);
        b(jn4Var2.a(), jn4Var);
    }

    public static void b(evd evdVar, jn4 jn4Var) {
        n.add(evdVar);
        i.put(evdVar.a, jn4Var);
    }

    public static void c(Class cls, fvd fvdVar) {
        a(d(cls), oie.L(fvdVar.i()));
    }

    public static jn4 d(Class cls) {
        if (!cls.isPrimitive()) {
            cls.isArray();
        }
        Class<?> declaringClass = cls.getDeclaringClass();
        if (declaringClass != null) {
            return d(declaringClass).d(ckl.e(cls.getSimpleName()));
        }
        String canonicalName = cls.getCanonicalName();
        canonicalName.getClass();
        return oie.L(new evd(canonicalName));
    }

    public static boolean e(fvd fvdVar, String str, boolean z) {
        String str2 = fvdVar.a;
        if (c.t(str2, str, false)) {
            String strSubstring = str2.substring(str.length());
            if (!StringsKt.g0(strSubstring, '0')) {
                Integer intOrNull = StringsKt.toIntOrNull(strSubstring);
                int i2 = z ? 22 : 23;
                if (intOrNull != null && intOrNull.intValue() >= i2) {
                    return true;
                }
            }
        }
        return false;
    }

    public static jn4 f(evd evdVar) {
        evdVar.getClass();
        return (jn4) h.get(evdVar.a);
    }

    public static jn4 g(fvd fvdVar) {
        fvdVar.getClass();
        if (e(fvdVar, a, false) || e(fvdVar, c, true)) {
            return e;
        }
        return (e(fvdVar, b, false) || e(fvdVar, d, true)) ? g : (jn4) i.get(fvdVar);
    }
}
