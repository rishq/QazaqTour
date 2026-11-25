package defpackage;

import com.bumptech.glide.load.engine.GlideException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class koa implements g9c {
    public final zna d;
    public final rvq e;
    public final zna f;
    public final i0f g;
    public final i0f h;
    public final i0f i;
    public loa k;
    public boolean l;
    public boolean m;
    public iat n;
    public c98 o;
    public boolean p;
    public GlideException q;
    public boolean r;
    public moa s;
    public rh8 t;
    public volatile boolean u;
    public final joa b = new joa(new ArrayList(2));
    public final t6x c = new t6x();
    public final AtomicInteger j = new AtomicInteger();

    public koa(i0f i0fVar, i0f i0fVar2, i0f i0fVar3, i0f i0fVar4, zna znaVar, zna znaVar2, ko40 ko40Var) {
        this.g = i0fVar;
        this.h = i0fVar2;
        this.i = i0fVar4;
        this.f = znaVar;
        this.d = znaVar2;
        this.e = ko40Var;
    }

    public final synchronized void a(tfw tfwVar, Executor executor) {
        try {
            this.c.a();
            this.b.c.add(new ioa(tfwVar, executor));
            boolean z = false;
            if (this.p) {
                d(1);
                executor.execute(new a6e(this, tfwVar, z, (byte) 6));
            } else if (this.r) {
                d(1);
                executor.execute(new d660(this, tfwVar, z, (byte) 5));
            } else {
                mcj.G("Cannot add callbacks to a cancelled EngineJob", !this.u);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // defpackage.g9c
    public final t6x b() {
        return this.c;
    }

    public final void c() {
        moa moaVar;
        synchronized (this) {
            try {
                this.c.a();
                mcj.G("Not yet complete!", e());
                int iDecrementAndGet = this.j.decrementAndGet();
                mcj.G("Can't decrement below 0", iDecrementAndGet >= 0);
                if (iDecrementAndGet == 0) {
                    moaVar = this.s;
                    f();
                } else {
                    moaVar = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (moaVar != null) {
            moaVar.b();
        }
    }

    public final synchronized void d(int i) {
        moa moaVar;
        mcj.G("Not yet complete!", e());
        if (this.j.getAndAdd(i) == 0 && (moaVar = this.s) != null) {
            moaVar.a();
        }
    }

    public final boolean e() {
        return this.r || this.p || this.u;
    }

    public final synchronized void f() {
        boolean zB;
        if (this.k == null) {
            throw new IllegalArgumentException();
        }
        this.b.c.clear();
        this.k = null;
        this.s = null;
        this.n = null;
        this.r = false;
        this.u = false;
        this.p = false;
        rh8 rh8Var = this.t;
        dd2 dd2Var = rh8Var.h;
        synchronized (dd2Var) {
            dd2Var.a = true;
            zB = dd2Var.b();
        }
        if (zB) {
            rh8Var.k();
        }
        this.t = null;
        this.q = null;
        this.o = null;
        this.e.a(this);
    }

    public final synchronized void g(tfw tfwVar) {
        try {
            this.c.a();
            this.b.c.remove(new ioa(tfwVar, yqk.m));
            if (this.b.c.isEmpty()) {
                if (!e()) {
                    this.u = true;
                    rh8 rh8Var = this.t;
                    rh8Var.E = true;
                    p78 p78Var = rh8Var.C;
                    if (p78Var != null) {
                        p78Var.cancel();
                    }
                    zna znaVar = this.f;
                    loa loaVar = this.k;
                    synchronized (znaVar) {
                        j0f j0fVar = znaVar.a;
                        j0fVar.getClass();
                        HashMap map = j0fVar.a;
                        if (this == map.get(loaVar)) {
                            map.remove(loaVar);
                        }
                    }
                }
                if (this.p || this.r) {
                    if (this.j.get() == 0) {
                        f();
                    }
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
