package defpackage;

import android.content.Context;
import android.net.Uri;
import android.os.SystemClock;
import com.google.android.gms.internal.ads.zzazt;
import com.google.android.gms.internal.ads.zzazw;
import java.io.IOException;
import java.io.InputStream;
import java.util.Map;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class qs40 extends qu50 {
    public final Context f;
    public final uy50 g;
    public final String h;
    public final int i;
    public final boolean j;
    public InputStream k;
    public boolean l;
    public Uri m;
    public volatile zzazw n;
    public boolean o;
    public boolean p;
    public boolean q;
    public boolean r;
    public long s;
    public lpi t;
    public final AtomicLong u;
    public final gfz v;

    public qs40(Context context, uy50 uy50Var, String str, int i, qe60 qe60Var, gfz gfzVar) {
        super(false);
        this.f = context;
        this.g = uy50Var;
        this.v = gfzVar;
        this.h = str;
        this.i = i;
        this.o = false;
        this.p = false;
        this.q = false;
        this.r = false;
        this.s = 0L;
        this.u = new AtomicLong(-1L);
        this.t = null;
        this.j = ((Boolean) qb40.d.c.a(xa40.P1)).booleanValue();
        b(qe60Var);
    }

    public final boolean g() {
        if (!this.j) {
            return false;
        }
        qa40 qa40Var = xa40.l4;
        qb40 qb40Var = qb40.d;
        if (!((Boolean) qb40Var.c.a(qa40Var)).booleanValue() || this.q) {
            return ((Boolean) qb40Var.c.a(xa40.m4)).booleanValue() && !this.r;
        }
        return true;
    }

    @Override // defpackage.uy50
    public final Uri i() {
        return this.m;
    }

    @Override // defpackage.uy50
    public final void k() throws IOException {
        if (!this.l) {
            k530.n("Attempt to close an already closed GcacheDataSource.");
            return;
        }
        this.l = false;
        this.m = null;
        boolean z = (this.j && this.k == null) ? false : true;
        InputStream inputStream = this.k;
        if (inputStream != null) {
            kf60.w(inputStream);
            this.k = null;
        } else {
            this.g.k();
        }
        if (z) {
            a();
        }
    }

    @Override // defpackage.qt60
    public final int s(byte[] bArr, int i, int i2) throws IOException {
        if (!this.l) {
            k530.n("Attempt to read closed GcacheDataSource.");
            return 0;
        }
        InputStream inputStream = this.k;
        int iS = inputStream != null ? inputStream.read(bArr, i, i2) : this.g.s(bArr, i, i2);
        if (this.j && this.k == null) {
            return iS;
        }
        y(iS);
        return iS;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x01f9  */
    /* JADX WARN: Code duplicated, block: B:102:0x020b  */
    /* JADX WARN: Code duplicated, block: B:103:0x0212  */
    /* JADX WARN: Code duplicated, block: B:49:0x012b  */
    /* JADX WARN: Code duplicated, block: B:58:0x0155  */
    @Override // defpackage.uy50
    public final long t(s160 s160Var) throws Throwable {
        long j;
        zzazt zzaztVarE;
        boolean z;
        long j2;
        Map map;
        long j3;
        long j4;
        byte b;
        Uri uri;
        boolean z2;
        long jElapsedRealtime;
        ir40 ir40Var;
        StringBuilder sb;
        ir40 ir40Var2;
        s160 s160Var2 = s160Var;
        if (this.l) {
            k530.n("Attempt to open an already open GcacheDataSource.");
            return 0L;
        }
        boolean z3 = true;
        this.l = true;
        this.m = s160Var2.a;
        if (!this.j) {
            f(s160Var);
        }
        this.n = zzazw.Z(s160Var2.a);
        qa40 qa40Var = xa40.i4;
        qb40 qb40Var = qb40.d;
        boolean zBooleanValue = ((Boolean) qb40Var.c.a(qa40Var)).booleanValue();
        zzazw zzazwVar = this.n;
        if (!zBooleanValue) {
            j = 0;
            if (zzazwVar != null) {
                this.n.i = s160Var2.c;
                zzazw zzazwVar2 = this.n;
                String str = this.h;
                zzazwVar2.j = str != null ? str : "";
                this.n.k = this.i;
                zzaztVarE = g470.A.i.E(this.n);
            } else {
                zzaztVarE = null;
            }
            if (zzaztVarE != null && zzaztVarE.e0()) {
                synchronized (zzaztVarE) {
                    z = zzaztVarE.c;
                }
                this.o = z;
                this.q = zzaztVarE.p0();
                this.r = zzaztVarE.n0();
                synchronized (zzaztVarE) {
                    j2 = zzaztVarE.e;
                }
                this.s = j2;
                this.p = true;
                if (!g()) {
                    this.k = zzaztVarE.Z();
                    if (this.j) {
                        f(s160Var);
                    }
                    return -1L;
                }
            }
        } else if (zzazwVar != null) {
            this.n.i = s160Var2.c;
            zzazw zzazwVar3 = this.n;
            String str2 = this.h;
            zzazwVar3.j = str2 != null ? str2 : "";
            this.n.k = this.i;
            long jLongValue = (this.n.h ? (Long) qb40Var.c.a(xa40.k4) : (Long) qb40Var.c.a(xa40.j4)).longValue();
            g470.A.getClass();
            long jElapsedRealtime2 = SystemClock.elapsedRealtime();
            e840 e840VarG = usu.g(this.f, this.n);
            try {
                try {
                    try {
                        j = 0;
                        try {
                            g840 g840Var = (g840) e840VarG.b.get(jLongValue, TimeUnit.MILLISECONDS);
                            try {
                                this.o = g840Var.b;
                                this.q = g840Var.c;
                                this.r = g840Var.e;
                                this.s = g840Var.d;
                                if (!g()) {
                                    this.k = g840Var.a;
                                    if (this.j) {
                                        f(s160Var);
                                    }
                                    long jElapsedRealtime3 = SystemClock.elapsedRealtime() - jElapsedRealtime2;
                                    ir40 ir40Var3 = ((ts40) this.v.c).k;
                                    if (ir40Var3 != null) {
                                        ir40Var3.f(jElapsedRealtime3, true);
                                    }
                                    this.p = true;
                                    zvz.N("Cache connection took " + jElapsedRealtime3 + "ms");
                                    return -1L;
                                }
                                long jElapsedRealtime4 = SystemClock.elapsedRealtime() - jElapsedRealtime2;
                                ir40 ir40Var4 = ((ts40) this.v.c).k;
                                if (ir40Var4 != null) {
                                    ir40Var4.f(jElapsedRealtime4, true);
                                }
                                this.p = true;
                                sb = new StringBuilder("Cache connection took ");
                                sb.append(jElapsedRealtime4);
                            } catch (InterruptedException unused) {
                                z2 = true;
                                e840VarG.cancel(true);
                                Thread.currentThread().interrupt();
                                g470.A.getClass();
                                jElapsedRealtime = SystemClock.elapsedRealtime() - jElapsedRealtime2;
                                ir40Var2 = ((ts40) this.v.c).k;
                                if (ir40Var2 != null) {
                                    ir40Var2.f(jElapsedRealtime, z2);
                                }
                                this.p = z2;
                                sb = new StringBuilder("Cache connection took ");
                                sb.append(jElapsedRealtime);
                            } catch (ExecutionException | TimeoutException unused2) {
                                z2 = true;
                                e840VarG.cancel(true);
                                g470.A.getClass();
                                jElapsedRealtime = SystemClock.elapsedRealtime() - jElapsedRealtime2;
                                ir40Var = ((ts40) this.v.c).k;
                                if (ir40Var != null) {
                                    ir40Var.f(jElapsedRealtime, z2);
                                }
                                this.p = z2;
                                sb = new StringBuilder("Cache connection took ");
                                sb.append(jElapsedRealtime);
                            } catch (Throwable th) {
                                th = th;
                                g470.A.getClass();
                                long jElapsedRealtime5 = SystemClock.elapsedRealtime() - jElapsedRealtime2;
                                ir40 ir40Var5 = ((ts40) this.v.c).k;
                                if (ir40Var5 != null) {
                                    ir40Var5.f(jElapsedRealtime5, z3);
                                }
                                this.p = z3;
                                zvz.N("Cache connection took " + jElapsedRealtime5 + "ms");
                                throw th;
                            }
                        } catch (InterruptedException unused3) {
                            z2 = false;
                            e840VarG.cancel(true);
                            Thread.currentThread().interrupt();
                            g470.A.getClass();
                            jElapsedRealtime = SystemClock.elapsedRealtime() - jElapsedRealtime2;
                            ir40Var2 = ((ts40) this.v.c).k;
                            if (ir40Var2 != null) {
                                ir40Var2.f(jElapsedRealtime, z2);
                            }
                            this.p = z2;
                            sb = new StringBuilder("Cache connection took ");
                            sb.append(jElapsedRealtime);
                            sb.append("ms");
                            zvz.N(sb.toString());
                            this.p = false;
                            if (this.n != null) {
                                map = s160Var2.b;
                                j3 = s160Var2.c;
                                j4 = s160Var2.d;
                                b = s160Var2.e;
                                uri = Uri.parse(this.n.b);
                                if (uri == null) {
                                    k530.f("The uri must be set.");
                                    return j;
                                }
                                s160Var2 = new s160(uri, map, j3, j4, b);
                            }
                            return this.g.t(s160Var2);
                        } catch (ExecutionException | TimeoutException unused4) {
                            z2 = false;
                            e840VarG.cancel(true);
                            g470.A.getClass();
                            jElapsedRealtime = SystemClock.elapsedRealtime() - jElapsedRealtime2;
                            ir40Var = ((ts40) this.v.c).k;
                            if (ir40Var != null) {
                                ir40Var.f(jElapsedRealtime, z2);
                            }
                            this.p = z2;
                            sb = new StringBuilder("Cache connection took ");
                            sb.append(jElapsedRealtime);
                            sb.append("ms");
                            zvz.N(sb.toString());
                            this.p = false;
                            if (this.n != null) {
                                map = s160Var2.b;
                                j3 = s160Var2.c;
                                j4 = s160Var2.d;
                                b = s160Var2.e;
                                uri = Uri.parse(this.n.b);
                                if (uri == null) {
                                    k530.f("The uri must be set.");
                                    return j;
                                }
                                s160Var2 = new s160(uri, map, j3, j4, b);
                            }
                            return this.g.t(s160Var2);
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        z3 = z2;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    z3 = false;
                }
            } catch (InterruptedException unused5) {
                j = 0;
            } catch (ExecutionException | TimeoutException unused6) {
                j = 0;
            }
            sb.append("ms");
            zvz.N(sb.toString());
        } else {
            j = 0;
        }
        this.p = false;
        if (this.n != null) {
            map = s160Var2.b;
            j3 = s160Var2.c;
            j4 = s160Var2.d;
            b = s160Var2.e;
            uri = Uri.parse(this.n.b);
            if (uri == null) {
                k530.f("The uri must be set.");
                return j;
            }
            s160Var2 = new s160(uri, map, j3, j4, b);
        }
        return this.g.t(s160Var2);
    }
}
