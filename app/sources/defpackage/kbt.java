package defpackage;

import ch.qos.logback.core.CoreConstants;
import java.io.Closeable;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class kbt implements Closeable {
    public final n6t b;
    public final aor c;
    public final String d;
    public final int e;
    public final iif f;
    public final vkf g;
    public final pbt h;
    public final kbt i;
    public final kbt j;
    public final kbt k;
    public final long l;
    public final long m;
    public final oza n;
    public at3 o;

    public kbt(n6t n6tVar, aor aorVar, String str, int i, iif iifVar, vkf vkfVar, pbt pbtVar, kbt kbtVar, kbt kbtVar2, kbt kbtVar3, long j, long j2, oza ozaVar) {
        n6tVar.getClass();
        aorVar.getClass();
        str.getClass();
        this.b = n6tVar;
        this.c = aorVar;
        this.d = str;
        this.e = i;
        this.f = iifVar;
        this.g = vkfVar;
        this.h = pbtVar;
        this.i = kbtVar;
        this.j = kbtVar2;
        this.k = kbtVar3;
        this.l = j;
        this.m = j2;
        this.n = ozaVar;
    }

    public final at3 a() {
        at3 at3Var = this.o;
        if (at3Var != null) {
            return at3Var;
        }
        at3 at3Var2 = at3.n;
        at3 at3VarS = isg.S(this.g);
        this.o = at3VarS;
        return at3VarS;
    }

    public final boolean b() {
        int i = this.e;
        return 200 <= i && i < 300;
    }

    public final jbt c() {
        jbt jbtVar = new jbt();
        jbtVar.a = this.b;
        jbtVar.b = this.c;
        jbtVar.c = this.e;
        jbtVar.d = this.d;
        jbtVar.e = this.f;
        jbtVar.f = this.g.l();
        jbtVar.g = this.h;
        jbtVar.h = this.i;
        jbtVar.i = this.j;
        jbtVar.j = this.k;
        jbtVar.k = this.l;
        jbtVar.l = this.m;
        jbtVar.m = this.n;
        return jbtVar;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        pbt pbtVar = this.h;
        if (pbtVar != null) {
            pbtVar.close();
        } else {
            k530.f("response is not eligible for a body and must not be closed");
        }
    }

    public final String toString() {
        return "Response{protocol=" + this.c + ", code=" + this.e + ", message=" + this.d + ", url=" + this.b.a + CoreConstants.CURLY_RIGHT;
    }
}
