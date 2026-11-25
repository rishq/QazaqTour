package defpackage;

import android.net.Uri;
import io.netty.handler.codec.http.HttpHeaders;
import java.io.InterruptedIOException;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class qir implements x1j {
    public final Uri b;
    public final a8x c;
    public final pl40 d;
    public final tir e;
    public final wo5 f;
    public volatile boolean h;
    public long j;
    public jbz l;
    public boolean m;
    public final /* synthetic */ tir n;
    public final s5d g = new s5d();
    public boolean i = true;
    public final long a = yzi.c.getAndIncrement();
    public j98 k = c(0, null);

    public qir(tir tirVar, Uri uri, d98 d98Var, pl40 pl40Var, tir tirVar2, wo5 wo5Var) {
        this.n = tirVar;
        this.b = uri;
        this.c = new a8x(d98Var);
        this.d = pl40Var;
        this.e = tirVar2;
        this.f = wo5Var;
    }

    @Override // defpackage.x1j
    public final void a() {
        d98 j9gVar;
        c7c c7cVar;
        int i;
        int iA = 0;
        String str = null;
        while (iA == 0 && !this.h) {
            try {
                long j = this.g.b;
                j98 j98VarC = c(j, str);
                this.k = j98VarC;
                long jE = this.c.e(j98VarC);
                if (this.h) {
                    if (iA != 1 && this.d.l() != -1) {
                        this.g.b = this.d.l();
                    }
                    k4q.C(this.c);
                    return;
                }
                List list = (List) this.c.b.h().get(HttpHeaders.Names.ETAG);
                str = (list == null || list.isEmpty()) ? null : (String) list.get(0);
                if (jE != -1) {
                    jE += j;
                    tir tirVar = this.n;
                    tirVar.r.post(new nir(tirVar, (byte) 0));
                }
                long j2 = jE;
                this.n.t = l9g.d(this.c.b.h());
                a8x a8xVar = this.c;
                l9g l9gVar = this.n.t;
                if (l9gVar == null || (i = l9gVar.f) == -1) {
                    j9gVar = a8xVar;
                } else {
                    j9gVar = new j9g(a8xVar, i, this);
                    jbz jbzVarC = this.n.C(new sir(0, true));
                    this.l = jbzVarC;
                    jbzVarC.d(tir.V);
                }
                this.d.n(j9gVar, this.b, this.c.b.h(), j, j2, this.e);
                if (this.n.t != null && (c7cVar = (c7c) this.d.d) != null) {
                    c7c c7cVarD = c7cVar.d();
                    if (c7cVarD instanceof icl) {
                        ((icl) c7cVarD).s = true;
                    }
                }
                if (this.i) {
                    pl40 pl40Var = this.d;
                    long j3 = this.j;
                    c7c c7cVar2 = (c7c) pl40Var.d;
                    c7cVar2.getClass();
                    c7cVar2.c(j, j3);
                    this.i = false;
                }
                while (iA == 0 && !this.h) {
                    try {
                        wo5 wo5Var = this.f;
                        synchronized (wo5Var) {
                            while (!wo5Var.b) {
                                try {
                                    wo5Var.a.getClass();
                                    wo5Var.wait();
                                } catch (Throwable th) {
                                    throw th;
                                }
                            }
                        }
                        pl40 pl40Var2 = this.d;
                        s5d s5dVar = this.g;
                        c7c c7cVar3 = (c7c) pl40Var2.d;
                        c7cVar3.getClass();
                        ym8 ym8Var = (ym8) pl40Var2.e;
                        ym8Var.getClass();
                        iA = c7cVar3.a(ym8Var, s5dVar);
                        long jL = this.d.l();
                        if (jL > this.n.j + j) {
                            wo5 wo5Var2 = this.f;
                            synchronized (wo5Var2) {
                                wo5Var2.b = false;
                            }
                            tir tirVar2 = this.n;
                            tirVar2.r.post(tirVar2.q);
                            j = jL;
                        }
                    } catch (InterruptedException unused) {
                        throw new InterruptedIOException();
                    }
                }
                if (iA == 1) {
                    iA = 0;
                } else if (this.d.l() != -1) {
                    this.g.b = this.d.l();
                }
                k4q.C(this.c);
            } catch (Throwable th2) {
                if (iA != 1 && this.d.l() != -1) {
                    this.g.b = this.d.l();
                }
                k4q.C(this.c);
                throw th2;
            }
        }
    }

    @Override // defpackage.x1j
    public final void b() {
        this.h = true;
    }

    public final j98 c(long j, String str) {
        Map mapD = tir.U;
        if (str != null && !str.startsWith("W/")) {
            pl1 pl1Var = new pl1(4);
            pl1Var.h(mapD.entrySet());
            pl1Var.g(HttpHeaders.Names.IF_RANGE, str);
            mapD = pl1Var.d(false);
        }
        Map map = Collections.EMPTY_MAP;
        Uri uri = this.b;
        ln1.B(uri, "The uri must be set.");
        return new j98(uri, 0L, 1, null, mapD, j, -1L, null, 6);
    }
}
