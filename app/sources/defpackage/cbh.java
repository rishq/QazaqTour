package defpackage;

import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public abstract class cbh {
    public static final evd a;
    public static final evd b;
    public static final evd c;
    public static final evd d;
    public static final evd e;
    public static final evd f;
    public static final evd g;
    public static final evd h;
    public static final evd i;
    public static final Set j;
    public static final Set k;
    public static final Set l;
    public static final Set m;
    public static final Set n;
    public static final Set o;
    public static final Map p;
    public static final evd q;

    static {
        evd evdVar = new evd("org.jspecify.nullness.Nullable");
        evd evdVar2 = new evd("org.jspecify.nullness.NullMarked");
        a = evdVar2;
        evd evdVar3 = new evd("org.jspecify.nullness.NullnessUnspecified");
        evd evdVar4 = new evd("org.jspecify.annotations.NonNull");
        evd evdVar5 = new evd("org.jspecify.annotations.Nullable");
        evd evdVar6 = new evd("org.jspecify.annotations.NullMarked");
        b = evdVar6;
        evd evdVar7 = new evd("org.jspecify.annotations.NullnessUnspecified");
        evd evdVar8 = new evd("org.jspecify.annotations.NullUnmarked");
        c = evdVar8;
        d = new evd("javax.annotation.meta.TypeQualifier");
        e = new evd("javax.annotation.meta.TypeQualifierNickname");
        f = new evd("javax.annotation.meta.TypeQualifierDefault");
        evd evdVar9 = new evd("javax.annotation.Nonnull");
        g = evdVar9;
        evd evdVar10 = new evd("javax.annotation.Nullable");
        evd evdVar11 = new evd("javax.annotation.CheckForNull");
        h = new evd("javax.annotation.ParametersAreNonnullByDefault");
        i = new evd("javax.annotation.ParametersAreNullableByDefault");
        j = w52.a0(new evd[]{evdVar9, evdVar11});
        Set setA0 = w52.a0(new evd[]{bbh.h, evdVar4, new evd("android.annotation.NonNull"), new evd("androidx.annotation.NonNull"), new evd("androidx.annotation.RecentlyNonNull"), new evd("android.support.annotation.NonNull"), new evd("com.android.annotations.NonNull"), new evd("org.checkerframework.checker.nullness.compatqual.NonNullDecl"), new evd("org.checkerframework.checker.nullness.qual.NonNull"), new evd("edu.umd.cs.findbugs.annotations.NonNull"), new evd("io.reactivex.annotations.NonNull"), new evd("io.reactivex.rxjava3.annotations.NonNull"), new evd("org.eclipse.jdt.annotation.NonNull"), new evd("lombok.NonNull"), new evd("jakarta.annotation.Nonnull")});
        k = setA0;
        Set setA1 = w52.a0(new evd[]{bbh.i, evdVar, evdVar5, evdVar10, evdVar11, new evd("android.annotation.Nullable"), new evd("androidx.annotation.Nullable"), new evd("androidx.annotation.RecentlyNullable"), new evd("android.support.annotation.Nullable"), new evd("com.android.annotations.Nullable"), new evd("org.checkerframework.checker.nullness.compatqual.NullableDecl"), new evd("org.checkerframework.checker.nullness.qual.Nullable"), new evd("edu.umd.cs.findbugs.annotations.Nullable"), new evd("edu.umd.cs.findbugs.annotations.PossiblyNull"), new evd("edu.umd.cs.findbugs.annotations.CheckForNull"), new evd("io.reactivex.annotations.Nullable"), new evd("io.reactivex.rxjava3.annotations.Nullable"), new evd("org.eclipse.jdt.annotation.Nullable"), new evd("jakarta.annotation.Nullable"), new evd("io.vertx.codegen.annotations.Nullable")});
        l = setA1;
        m = w52.a0(new evd[]{evdVar3, evdVar7});
        nuv.g(evdVar8, nuv.g(evdVar6, nuv.g(evdVar2, nuv.g(evdVar9, nuv.h(nuv.h(new LinkedHashSet(), setA0), setA1)))));
        n = w52.a0(new evd[]{bbh.k, bbh.n, bbh.l, bbh.m});
        o = w52.a0(new evd[]{bbh.j, bbh.o});
        p = sjk.e(new Pair(bbh.c, j2x.t), new Pair(bbh.d, j2x.w), new Pair(bbh.e, j2x.m), new Pair(bbh.f, j2x.x));
        q = new evd("kotlin.annotations.jvm.UnderMigration");
    }

    public static final Set a() {
        return j;
    }

    public static final Set b() {
        return m;
    }

    public static final evd c() {
        return g;
    }

    public static final evd d() {
        return d;
    }

    public static final evd e() {
        return f;
    }

    public static final evd f() {
        return e;
    }

    public static final Set g() {
        return k;
    }

    public static final Set h() {
        return l;
    }

    public static final evd i() {
        return q;
    }
}
