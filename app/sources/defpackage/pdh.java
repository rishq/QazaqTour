package defpackage;

import java.util.Map;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public abstract class pdh {
    public static final evd a;
    public static final Map b;
    public static final Map c;

    static {
        c2x.a.a(ckl.e("jvm"));
        evd evdVar = new evd("kotlin.jvm.JvmName");
        oie.L(evdVar);
        evdVar.a.g().b().getClass();
        oie.L(new evd("kotlin.jvm.JvmExposeBoxed"));
        a = new evd("kotlin.jvm.internal.BoxingConstructorMarker");
        evd evdVar2 = new evd("kotlin.jvm.JvmMultifileClass");
        oie.L(evdVar2);
        evdVar2.a.g().b().getClass();
        new evd("kotlin.jvm.JvmPackageName").a.g().b().getClass();
        oie.L(new evd("kotlin.jvm.JvmDefault"));
        evd evdVar3 = new evd("kotlin.jvm.JvmDefaultWithoutCompatibility");
        evd evdVar4 = new evd("kotlin.jvm.JvmDefaultWithCompatibility");
        oie.L(evdVar3);
        oie.L(evdVar4);
        oie.L(new evd("kotlin.jvm.JvmOverloads"));
        new evd("kotlin.jvm.JvmStatic");
        new evd("kotlin.jvm.JvmSuppressWildcards");
        new evd("kotlin.jvm.JvmWildcard");
        new evd("kotlin.jvm.JvmSerializableLambda");
        oie.L(new evd("kotlin.jvm.JvmSynthetic"));
        oie.L(new evd("kotlin.jvm.JvmRecord"));
        oie.L(new evd("kotlin.jvm.Synchronized"));
        oie.L(new evd("kotlin.jvm.Throws"));
        oie.L(new evd("kotlin.jvm.Strictfp"));
        oie.L(new evd("kotlin.jvm.Volatile"));
        oie.L(new evd("kotlin.jvm.Transient"));
        jn4 jn4VarL = oie.L(new evd("java.util.concurrent.atomic.AtomicBoolean"));
        jn4 jn4VarL2 = oie.L(new evd("java.util.concurrent.atomic.AtomicInteger"));
        jn4 jn4VarL3 = oie.L(new evd("java.util.concurrent.atomic.AtomicLong"));
        oie.L(new evd("java.util.concurrent.atomic.AtomicReference"));
        Pair pair = new Pair(c2x.p, jn4VarL);
        jn4 jn4Var = c2x.q;
        Pair pair2 = new Pair(jn4Var, jn4VarL2);
        jn4 jn4Var2 = c2x.r;
        b = sjk.e(pair, pair2, new Pair(jn4Var2, jn4VarL3));
        oie.L(new evd("java.util.concurrent.atomic.AtomicReferenceArray"));
        c = sjk.e(new Pair(jn4Var, oie.L(new evd("java.util.concurrent.atomic.AtomicIntegerArray"))), new Pair(jn4Var2, oie.L(new evd("java.util.concurrent.atomic.AtomicLongArray"))));
    }
}
