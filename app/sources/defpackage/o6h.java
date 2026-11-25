package defpackage;

import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class o6h {
    public static final evd a;
    public static final evd[] b;
    public static final fzq c;
    public static final p6h d;

    static {
        evd evdVar = new evd("org.jspecify.nullness");
        evd evdVar2 = new evd("org.jspecify.annotations");
        a = evdVar2;
        evd evdVar3 = new evd("io.reactivex.rxjava3.annotations");
        evd evdVar4 = new evd("org.checkerframework.checker.nullness.compatqual");
        String str = evdVar3.a.a;
        b = new evd[]{new evd(d6e.m(str, ".Nullable")), new evd(d6e.m(str, ".NonNull"))};
        evd evdVar5 = new evd("org.jetbrains.annotations");
        p6h p6hVar = p6h.d;
        Pair pair = new Pair(evdVar5, p6hVar);
        Pair pair2 = new Pair(new evd("kotlin.annotations.jvm"), p6hVar);
        Pair pair3 = new Pair(new evd("androidx.annotation"), p6hVar);
        Pair pair4 = new Pair(new evd("android.support.annotation"), p6hVar);
        Pair pair5 = new Pair(new evd("android.annotation"), p6hVar);
        Pair pair6 = new Pair(new evd("com.android.annotations"), p6hVar);
        Pair pair7 = new Pair(new evd("org.eclipse.jdt.annotation"), p6hVar);
        Pair pair8 = new Pair(new evd("org.checkerframework.checker.nullness.qual"), p6hVar);
        Pair pair9 = new Pair(evdVar4, p6hVar);
        Pair pair10 = new Pair(new evd("javax.annotation"), p6hVar);
        Pair pair11 = new Pair(new evd("edu.umd.cs.findbugs.annotations"), p6hVar);
        Pair pair12 = new Pair(new evd("io.reactivex.annotations"), p6hVar);
        evd evdVar6 = new evd("androidx.annotation.RecentlyNullable");
        z5t z5tVar = z5t.WARN;
        Pair pair13 = new Pair(evdVar6, new p6h(z5tVar, 4));
        Pair pair14 = new Pair(new evd("androidx.annotation.RecentlyNonNull"), new p6h(z5tVar, 4));
        Pair pair15 = new Pair(new evd("lombok"), p6hVar);
        dnh dnhVar = new dnh(2, 1, 0);
        z5t z5tVar2 = z5t.STRICT;
        c = new fzq(sjk.e(pair, pair2, pair3, pair4, pair5, pair6, pair7, pair8, pair9, pair10, pair11, pair12, pair13, pair14, pair15, new Pair(evdVar, new p6h(z5tVar, dnhVar, z5tVar2)), new Pair(evdVar2, new p6h(z5tVar, new dnh(2, 1, 0), z5tVar2)), new Pair(evdVar3, new p6h(z5tVar, new dnh(1, 8, 0), z5tVar2)), new Pair(new evd("jakarta.annotation"), new p6h(z5tVar, new dnh(2, 4, 0), z5tVar2)), new Pair(bbh.l, new p6h(z5tVar, new dnh(2, 5, 0), z5tVar2)), new Pair(bbh.m, new p6h(z5tVar, new dnh(2, 5, 0), z5tVar2)), new Pair(new evd("io.vertx.codegen.annotations"), new p6h(z5tVar, new dnh(2, 5, 0), z5tVar2))));
        d = new p6h(z5tVar, 4);
    }
}
