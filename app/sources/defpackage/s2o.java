package defpackage;

import com.google.firebase.perf.network.FirebasePerfOkHttpClient;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Objects;
import okhttp3.OkHttpClient;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class s2o implements wv3 {
    public final e7t b;
    public final Object c;
    public final Object[] d;
    public final OkHttpClient e;
    public final tl6 f;
    public volatile boolean g;
    public xv3 h;
    public Throwable i;
    public boolean j;

    public s2o(e7t e7tVar, Object obj, Object[] objArr, OkHttpClient okHttpClient, tl6 tl6Var) {
        this.b = e7tVar;
        this.c = obj;
        this.d = objArr;
        this.e = okHttpClient;
        this.f = tl6Var;
    }

    @Override // defpackage.wv3
    public final boolean M0() {
        boolean z = true;
        if (this.g) {
            return true;
        }
        synchronized (this) {
            xv3 xv3Var = this.h;
            if (xv3Var == null || !((n1s) xv3Var).q) {
                z = false;
            }
        }
        return z;
    }

    public final xv3 a() {
        m5g m5gVar;
        n5g n5gVarC;
        e7t e7tVar = this.b;
        ut3[] ut3VarArr = e7tVar.k;
        Object[] objArr = this.d;
        int length = objArr.length;
        if (length != ut3VarArr.length) {
            k530.l(d6e.q(fbu.o(length, "Argument count (", ") doesn't match expected count ("), ")", ut3VarArr.length));
            return null;
        }
        v6t v6tVar = new v6t(e7tVar.d, e7tVar.c, e7tVar.e, e7tVar.f, e7tVar.g, e7tVar.h, e7tVar.i, e7tVar.j);
        if (e7tVar.l) {
            length--;
        }
        ArrayList arrayList = new ArrayList(length);
        for (int i = 0; i < length; i++) {
            arrayList.add(objArr[i]);
            ut3VarArr[i].S(v6tVar, objArr[i]);
        }
        m5g m5gVar2 = v6tVar.d;
        if (m5gVar2 != null) {
            n5gVarC = m5gVar2.c();
        } else {
            String str = v6tVar.c;
            n5g n5gVar = v6tVar.b;
            n5gVar.getClass();
            str.getClass();
            try {
                m5gVar = new m5g();
                m5gVar.f(n5gVar, str);
            } catch (IllegalArgumentException unused) {
                m5gVar = null;
            }
            n5gVarC = m5gVar != null ? m5gVar.c() : null;
            if (n5gVarC == null) {
                StringBuilder sb = new StringBuilder("Malformed URL. Base: ");
                sb.append(n5gVar);
                ea20.m(sb, ", Relative: ", v6tVar.c);
                return null;
            }
        }
        t6t p6tVar = v6tVar.k;
        if (p6tVar == null) {
            z930 z930Var = v6tVar.j;
            if (z930Var != null) {
                p6tVar = new iud((ArrayList) z930Var.c, (ArrayList) z930Var.d);
            } else {
                tuc tucVar = v6tVar.i;
                if (tucVar != null) {
                    p6tVar = tucVar.w();
                } else if (v6tVar.h) {
                    p6tVar = t6t.create((usk) null, new byte[0]);
                }
            }
        }
        usk uskVar = v6tVar.g;
        lb1 lb1Var = v6tVar.f;
        if (uskVar != null) {
            if (p6tVar != null) {
                p6tVar = new p6t(p6tVar, uskVar);
            } else {
                lb1Var.d("Content-Type", uskVar.a);
            }
        }
        m6t m6tVar = v6tVar.e;
        m6tVar.a = n5gVarC;
        m6tVar.c = lb1Var.k().l();
        m6tVar.f(v6tVar.a, p6tVar);
        m6tVar.g(x0h.class, new x0h(e7tVar.a, this.c, e7tVar.b, arrayList));
        xv3 xv3VarNewCall = this.e.newCall(m6tVar.b());
        if (xv3VarNewCall != null) {
            return xv3VarNewCall;
        }
        k530.j("Call.Factory returned null.");
        return null;
    }

    public final lbt b() {
        xv3 xv3VarC;
        synchronized (this) {
            if (this.j) {
                throw new IllegalStateException("Already executed.");
            }
            this.j = true;
            xv3VarC = c();
        }
        if (this.g) {
            ((n1s) xv3VarC).cancel();
        }
        return d(FirebasePerfOkHttpClient.execute(xv3VarC));
    }

    public final xv3 c() throws IOException {
        xv3 xv3Var = this.h;
        if (xv3Var != null) {
            return xv3Var;
        }
        Throwable th = this.i;
        if (th != null) {
            if (th instanceof IOException) {
                throw ((IOException) th);
            }
            if (th instanceof RuntimeException) {
                throw ((RuntimeException) th);
            }
            throw ((Error) th);
        }
        try {
            xv3 xv3VarA = a();
            this.h = xv3VarA;
            return xv3VarA;
        } catch (IOException | Error | RuntimeException e) {
            vbh.e0(e);
            this.i = e;
            throw e;
        }
    }

    @Override // defpackage.wv3
    public final void cancel() {
        xv3 xv3Var;
        this.g = true;
        synchronized (this) {
            xv3Var = this.h;
        }
        if (xv3Var != null) {
            ((n1s) xv3Var).cancel();
        }
    }

    @Override // defpackage.wv3
    /* JADX INFO: renamed from: clone, reason: collision with other method in class */
    public final wv3 mo636clone() {
        return new s2o(this.b, this.c, this.d, this.e, this.f);
    }

    public final lbt d(kbt kbtVar) throws IOException {
        pbt pbtVar = kbtVar.h;
        jbt jbtVarC = kbtVar.c();
        jbtVarC.g = new r2o(pbtVar.contentType(), pbtVar.contentLength());
        kbt kbtVarA = jbtVarC.a();
        int i = kbtVarA.e;
        if (i >= 200 && i < 300) {
            if (i == 204 || i == 205) {
                pbtVar.close();
                return lbt.b(null, kbtVarA);
            }
            q2o q2oVar = new q2o(pbtVar);
            try {
                return lbt.b(this.f.Q(q2oVar), kbtVarA);
            } catch (RuntimeException e) {
                IOException iOException = q2oVar.d;
                if (iOException == null) {
                    throw e;
                }
                throw iOException;
            }
        }
        try {
            fm3 fm3Var = new fm3();
            pbtVar.source().D0(fm3Var);
            pbt pbtVarCreate = pbt.create(pbtVar.contentType(), pbtVar.contentLength(), fm3Var);
            Objects.requireNonNull(pbtVarCreate, "body == null");
            if (kbtVarA.b()) {
                throw new IllegalArgumentException("rawResponse should not be successful response");
            }
            lbt lbtVar = new lbt(kbtVarA, null, pbtVarCreate);
            pbtVar.close();
            return lbtVar;
        } catch (Throwable th) {
            pbtVar.close();
            throw th;
        }
    }

    @Override // defpackage.wv3
    public final synchronized n6t e0() {
        try {
        } catch (IOException e) {
            throw new RuntimeException("Unable to create request.", e);
        }
        return ((n1s) c()).c;
    }

    @Override // defpackage.wv3
    public final void n0(iw3 iw3Var) {
        xv3 xv3Var;
        Throwable th;
        synchronized (this) {
            try {
                if (this.j) {
                    throw new IllegalStateException("Already executed.");
                }
                this.j = true;
                xv3Var = this.h;
                th = this.i;
                if (xv3Var == null && th == null) {
                    try {
                        xv3 xv3VarA = a();
                        this.h = xv3VarA;
                        xv3Var = xv3VarA;
                    } catch (Throwable th2) {
                        th = th2;
                        vbh.e0(th);
                        this.i = th;
                    }
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
        if (th != null) {
            iw3Var.u(this, th);
            return;
        }
        if (this.g) {
            ((n1s) xv3Var).cancel();
        }
        FirebasePerfOkHttpClient.enqueue(xv3Var, new z930(this, iw3Var, false, (byte) 15));
    }

    public final Object clone() {
        return new s2o(this.b, this.c, this.d, this.e, this.f);
    }
}
