package defpackage;

import java.util.HashMap;
import java.util.HashSet;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class j2x {
    public static final evd A;
    public static final evd B;
    public static final evd C;
    public static final evd D;
    public static final evd E;
    public static final evd F;
    public static final evd G;
    public static final evd H;
    public static final evd I;
    public static final evd J;
    public static final evd K;
    public static final evd L;
    public static final evd M;
    public static final evd N;
    public static final evd O;
    public static final evd P;
    public static final fvd Q;
    public static final jn4 R;
    public static final jn4 S;
    public static final jn4 T;
    public static final jn4 U;
    public static final jn4 V;
    public static final evd W;
    public static final evd X;
    public static final evd Y;
    public static final evd Z;
    public static final evd a0;
    public static final evd b0;
    public static final evd c0;
    public static final fvd d;
    public static final HashSet d0;
    public static final fvd e;
    public static final HashSet e0;
    public static final fvd f;
    public static final HashMap f0;
    public static final fvd g;
    public static final HashMap g0;
    public static final fvd h;
    public static final fvd i;
    public static final fvd j;
    public static final evd k;
    public static final evd l;
    public static final evd m;
    public static final evd n;
    public static final evd o;
    public static final evd p;
    public static final evd q;
    public static final evd r;
    public static final evd s;
    public static final evd t;
    public static final evd u;
    public static final evd v;
    public static final evd w;
    public static final evd x;
    public static final evd y;
    public static final evd z;
    public static final fvd a = d("Any").a;
    public static final fvd b = d("Nothing").a;
    public static final fvd c = d("Cloneable").a;

    static {
        d("Suppress");
        d = d("Unit").a;
        e = d("CharSequence").a;
        f = d("String").a;
        g = d("Array").a;
        h = d("Boolean").a;
        d("Char");
        d("Byte");
        d("Short");
        d("Int");
        d("Long");
        d("Float");
        d("Double");
        i = d("Number").a;
        j = d("Enum").a;
        d("Function");
        k = d("Throwable");
        l = d("Comparable");
        e("IntRange");
        e("LongRange");
        e("CharRange");
        e("IntProgression");
        e("LongProgression");
        e("CharProgression");
        m = d("Deprecated");
        d("DeprecatedSinceKotlin");
        n = d("DeprecationLevel");
        o = d("ReplaceWith");
        p = d("ExtensionFunctionType");
        q = d("ContextFunctionTypeParams");
        evd evdVarD = d("ParameterName");
        r = evdVarD;
        oie.L(evdVarD);
        s = d("Annotation");
        evd evdVarA = a("Target");
        t = evdVarA;
        oie.L(evdVarA);
        u = a("AnnotationTarget");
        v = a("AnnotationRetention");
        evd evdVarA2 = a("Retention");
        w = evdVarA2;
        oie.L(evdVarA2);
        oie.L(a("Repeatable"));
        x = a("MustBeDocumented");
        y = d("UnsafeVariance");
        d("PublishedApi");
        k2x.o.a(ckl.e("AccessibleLateinitPropertyLiteral"));
        evd evdVar = new evd("kotlin.internal.PlatformDependent");
        z = evdVar;
        oie.L(evdVar);
        d("IntroducedAt");
        A = b("Iterator");
        B = b("Iterable");
        C = b("Collection");
        D = b("List");
        E = b("ListIterator");
        F = b("Set");
        evd evdVarB = b("Map");
        G = evdVarB;
        H = evdVarB.a(ckl.e("Entry"));
        I = b("MutableIterator");
        J = b("MutableIterable");
        K = b("MutableCollection");
        L = b("MutableList");
        M = b("MutableListIterator");
        N = b("MutableSet");
        evd evdVarB2 = b("MutableMap");
        O = evdVarB2;
        P = evdVarB2.a(ckl.e("MutableEntry"));
        Q = f("KClass");
        f("KType");
        f("KCallable");
        f("KProperty0");
        f("KProperty1");
        f("KProperty2");
        f("KMutableProperty0");
        f("KMutableProperty1");
        f("KMutableProperty2");
        fvd fvdVarF = f("KProperty");
        f("KMutableProperty");
        R = oie.L(fvdVarF.i());
        f("KDeclarationContainer");
        f("findAssociatedObject");
        evd evdVarD2 = d("UByte");
        evd evdVarD3 = d("UShort");
        evd evdVarD4 = d("UInt");
        evd evdVarD5 = d("ULong");
        S = oie.L(evdVarD2);
        T = oie.L(evdVarD3);
        U = oie.L(evdVarD4);
        V = oie.L(evdVarD5);
        W = d("UByteArray");
        X = d("UShortArray");
        Y = d("UIntArray");
        Z = d("ULongArray");
        c("AtomicInt");
        c("AtomicLong");
        c("AtomicBoolean");
        c("AtomicReference");
        a0 = c("AtomicIntArray");
        b0 = c("AtomicLongArray");
        c0 = c("AtomicArray");
        int length = l5r.values().length;
        HashSet hashSet = new HashSet(length < 3 ? 3 : (length / 3) + length + 1);
        for (l5r l5rVar : l5r.values()) {
            hashSet.add(l5rVar.getTypeName());
        }
        d0 = hashSet;
        int length2 = l5r.values().length;
        HashSet hashSet2 = new HashSet(length2 < 3 ? 3 : (length2 / 3) + length2 + 1);
        for (l5r l5rVar2 : l5r.values()) {
            hashSet2.add(l5rVar2.getArrayTypeName());
        }
        e0 = hashSet2;
        int length3 = l5r.values().length;
        HashMap map = new HashMap(length3 < 3 ? 3 : (length3 / 3) + length3 + 1);
        for (l5r l5rVar3 : l5r.values()) {
            String strB = l5rVar3.getTypeName().b();
            strB.getClass();
            map.put(d(strB).a, l5rVar3);
        }
        f0 = map;
        int length4 = l5r.values().length;
        HashMap map2 = new HashMap(length4 >= 3 ? (length4 / 3) + length4 + 1 : 3);
        for (l5r l5rVar4 : l5r.values()) {
            String strB2 = l5rVar4.getArrayTypeName().b();
            strB2.getClass();
            map2.put(d(strB2).a, l5rVar4);
        }
        g0 = map2;
    }

    public static evd a(String str) {
        return k2x.l.a(ckl.e(str));
    }

    public static evd b(String str) {
        return k2x.m.a(ckl.e(str));
    }

    public static evd c(String str) {
        return k2x.p.a(ckl.e(str));
    }

    public static evd d(String str) {
        return k2x.k.a(ckl.e(str));
    }

    public static void e(String str) {
        k2x.n.a(ckl.e(str));
    }

    public static final fvd f(String str) {
        return k2x.i.a(ckl.e(str)).a;
    }
}
