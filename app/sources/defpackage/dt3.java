package defpackage;

import android.net.Uri;
import androidx.media3.datasource.DataSourceException;
import androidx.media3.datasource.cache.Cache$CacheException;
import java.io.InterruptedIOException;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class dt3 implements d98 {
    public final tbw b;
    public final d98 c;
    public final kfy d;
    public final d98 e;
    public final boolean f = false;
    public final boolean g;
    public final boolean h;
    public Uri i;
    public j98 j;
    public j98 k;
    public d98 l;
    public long m;
    public long n;
    public long o;
    public ubw p;
    public boolean q;
    public boolean r;
    public long s;

    public dt3(tbw tbwVar, d98 d98Var, d98 d98Var2, bt3 bt3Var, pt3 pt3Var, int i) {
        this.b = tbwVar;
        this.c = d98Var2;
        this.g = (i & 2) != 0;
        this.h = false;
        if (d98Var != null) {
            this.e = d98Var;
            this.d = bt3Var != null ? new kfy(d98Var, bt3Var) : null;
        } else {
            this.e = odq.b;
            this.d = null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a() {
        tbw tbwVar = this.b;
        d98 d98Var = this.l;
        if (d98Var == null) {
            return;
        }
        try {
            d98Var.close();
        } finally {
            this.k = null;
            this.l = null;
            ubw ubwVar = this.p;
            if (ubwVar != null) {
                tbwVar.i(ubwVar);
                this.p = null;
            }
        }
    }

    public final void b(j98 j98Var, boolean z) throws InterruptedIOException {
        ubw ubwVarL;
        long j;
        j98 j98VarA;
        d98 d98Var;
        String str = j98Var.h;
        String str2 = va20.a;
        if (this.r) {
            ubwVarL = null;
        } else {
            boolean z2 = this.f;
            tbw tbwVar = this.b;
            long j2 = this.n;
            if (z2) {
                try {
                    long j3 = this.o;
                    synchronized (tbwVar) {
                        ln1.F(!tbwVar.i);
                        tbwVar.c();
                        while (true) {
                            ubwVarL = tbwVar.l(j2, j3, str);
                            if (ubwVarL != null) {
                                break;
                            } else {
                                tbwVar.wait();
                            }
                        }
                    }
                } catch (InterruptedException unused) {
                    Thread.currentThread().interrupt();
                    throw new InterruptedIOException();
                }
            } else {
                ubwVarL = tbwVar.l(j2, this.o, str);
            }
        }
        if (ubwVarL == null) {
            d98Var = this.e;
            i98 i98VarA = j98Var.a();
            i98VarA.f = this.n;
            i98VarA.g = this.o;
            j98VarA = i98VarA.a();
            j = -1;
        } else if (ubwVarL.e) {
            Uri uriFromFile = Uri.fromFile(ubwVarL.f);
            long j4 = ubwVarL.c;
            long j5 = this.n - j4;
            long jMin = ubwVarL.d - j5;
            j = -1;
            long j6 = this.o;
            if (j6 != -1) {
                jMin = Math.min(jMin, j6);
            }
            i98 i98VarA2 = j98Var.a();
            i98VarA2.a = uriFromFile;
            i98VarA2.b = j4;
            i98VarA2.f = j5;
            i98VarA2.g = jMin;
            j98VarA = i98VarA2.a();
            d98Var = this.c;
        } else {
            j = -1;
            long jMin2 = ubwVarL.d;
            long j7 = this.o;
            if (jMin2 == -1) {
                jMin2 = j7;
            } else if (j7 != -1) {
                jMin2 = Math.min(jMin2, j7);
            }
            i98 i98VarA3 = j98Var.a();
            i98VarA3.f = this.n;
            i98VarA3.g = jMin2;
            j98VarA = i98VarA3.a();
            d98Var = this.d;
            if (d98Var == null) {
                d98Var = this.e;
                this.b.i(ubwVarL);
                ubwVarL = null;
            }
        }
        this.s = (this.r || d98Var != this.e) ? Long.MAX_VALUE : this.n + 102400;
        if (z) {
            ln1.F(this.l == this.e);
            if (d98Var == this.e) {
                return;
            }
            try {
                a();
            } catch (Throwable th) {
                if (!ubwVarL.e) {
                    this.b.i(ubwVarL);
                }
                throw th;
            }
        }
        if (ubwVarL != null && !ubwVarL.e) {
            this.p = ubwVarL;
        }
        this.l = d98Var;
        this.k = j98VarA;
        this.m = 0L;
        long jE = d98Var.e(j98VarA);
        zk60 zk60Var = new zk60((byte) 17);
        if (j98VarA.g == j && jE != j) {
            this.o = jE;
            zk60Var.d(Long.valueOf(this.n + jE), "exo_len");
        }
        if (!(this.l == this.c)) {
            Uri uri = d98Var.getUri();
            this.i = uri;
            Uri uri2 = j98Var.a.equals(uri) ? null : this.i;
            if (uri2 == null) {
                ((ArrayList) zk60Var.d).add("exo_redir");
                ((HashMap) zk60Var.c).remove("exo_redir");
            } else {
                zk60Var.d(uri2.toString(), "exo_redir");
            }
        }
        if (this.l == this.d) {
            this.b.b(str, zk60Var);
        }
    }

    @Override // defpackage.d98
    public final void close() {
        this.j = null;
        this.i = null;
        this.n = 0L;
        try {
            a();
        } catch (Throwable th) {
            if (this.l == this.c || (th instanceof Cache$CacheException)) {
                this.q = true;
            }
            throw th;
        }
    }

    @Override // defpackage.d98
    public final long e(j98 j98Var) {
        long j;
        tbw tbwVar = this.b;
        try {
            String string = j98Var.h;
            if (string == null) {
                string = j98Var.a.toString();
            }
            long j2 = j98Var.f;
            long j3 = j98Var.g;
            i98 i98VarA = j98Var.a();
            i98VarA.h = string;
            j98 j98VarA = i98VarA.a();
            this.j = j98VarA;
            Uri uri = j98VarA.a;
            byte[] bArr = (byte[]) tbwVar.f(string).b.get("exo_redir");
            Uri uri2 = null;
            String str = bArr != null ? new String(bArr, StandardCharsets.UTF_8) : null;
            if (str != null) {
                uri2 = Uri.parse(str);
            }
            if (uri2 != null) {
                uri = uri2;
            }
            this.i = uri;
            this.n = j2;
            long jA = -1;
            boolean z = (this.g && this.q) || (this.h && j3 == -1);
            this.r = z;
            if (z) {
                this.o = -1L;
                j = -1;
            } else {
                j = -1;
                jA = wg6.a(tbwVar.f(string));
                this.o = jA;
                if (jA != -1) {
                    jA -= j2;
                    this.o = jA;
                    if (jA < 0) {
                        throw new DataSourceException(2008);
                    }
                }
            }
            if (j3 != j) {
                jA = jA == j ? j3 : Math.min(jA, j3);
                this.o = jA;
            }
            if (jA > 0 || jA == j) {
                b(j98VarA, false);
            }
            return j3 != j ? j3 : this.o;
        } catch (Throwable th) {
            if (this.l == this.c || (th instanceof Cache$CacheException)) {
                this.q = true;
            }
            throw th;
        }
    }

    @Override // defpackage.d98
    public final Uri getUri() {
        return this.i;
    }

    @Override // defpackage.d98
    public final Map h() {
        return !(this.l == this.c) ? this.e.h() : Collections.EMPTY_MAP;
    }

    @Override // defpackage.d98
    public final void n(nl8 nl8Var) {
        nl8Var.getClass();
        this.c.n(nl8Var);
        this.e.n(nl8Var);
    }

    @Override // defpackage.s88
    public final int read(byte[] bArr, int i, int i2) {
        int i3;
        long j;
        d98 d98Var = this.c;
        if (i2 == 0) {
            return 0;
        }
        if (this.o == 0) {
            return -1;
        }
        j98 j98Var = this.j;
        j98Var.getClass();
        j98 j98Var2 = this.k;
        j98Var2.getClass();
        try {
            if (this.n >= this.s) {
                b(j98Var, true);
            }
            d98 d98Var2 = this.l;
            d98Var2.getClass();
            int i4 = d98Var2.read(bArr, i, i2);
            d98 d98Var3 = this.l;
            if (i4 != -1) {
                long j2 = i4;
                this.n += j2;
                this.m += j2;
                long j3 = this.o;
                if (j3 == -1) {
                    return i4;
                }
                this.o = j3 - j2;
                return i4;
            }
            if (!(d98Var3 == d98Var)) {
                j = -1;
                long j4 = j98Var2.g;
                if (j4 != -1) {
                    i3 = i4;
                    if (this.m < j4) {
                    }
                } else {
                    i3 = i4;
                }
                String str = j98Var.h;
                String str2 = va20.a;
                this.o = 0L;
                if (!(d98Var3 == this.d)) {
                    return i3;
                }
                zk60 zk60Var = new zk60((byte) 17);
                zk60Var.d(Long.valueOf(this.n), "exo_len");
                this.b.b(str, zk60Var);
                return i3;
            }
            i3 = i4;
            j = -1;
            long j5 = this.o;
            if (j5 <= 0 && j5 != j) {
                return i3;
            }
            a();
            b(j98Var, false);
            return read(bArr, i, i2);
        } catch (Throwable th) {
            if (this.l == d98Var || (th instanceof Cache$CacheException)) {
                this.q = true;
            }
            throw th;
        }
    }
}
