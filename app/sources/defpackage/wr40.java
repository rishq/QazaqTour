package defpackage;

import android.content.Context;
import android.net.Uri;
import android.os.SystemClock;
import com.google.android.gms.internal.ads.zzazt;
import com.google.android.gms.internal.ads.zzazw;
import java.io.IOException;
import java.io.InputStream;
import java.util.Collections;
import java.util.Map;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class wr40 implements uy50 {
    public final Context b;
    public final e860 c;
    public final String d;
    public final int e;
    public final boolean f;
    public InputStream g;
    public boolean h;
    public Uri i;
    public volatile zzazw j;
    public boolean k = false;
    public boolean l = false;
    public s160 m;

    public wr40(Context context, e860 e860Var, String str, int i) {
        this.b = context;
        this.c = e860Var;
        this.d = str;
        this.e = i;
        new AtomicLong(-1L);
        this.f = ((Boolean) qb40.d.c.a(xa40.P1)).booleanValue();
    }

    public final boolean a() {
        if (!this.f) {
            return false;
        }
        qa40 qa40Var = xa40.l4;
        qb40 qb40Var = qb40.d;
        if (!((Boolean) qb40Var.c.a(qa40Var)).booleanValue() || this.k) {
            return ((Boolean) qb40Var.c.a(xa40.m4)).booleanValue() && !this.l;
        }
        return true;
    }

    @Override // defpackage.uy50
    public final /* synthetic */ Map c() {
        return Collections.EMPTY_MAP;
    }

    @Override // defpackage.uy50
    public final Uri i() {
        return this.i;
    }

    @Override // defpackage.uy50
    public final void k() throws IOException {
        if (!this.h) {
            k530.n("Attempt to close an already closed CacheDataSource.");
            return;
        }
        this.h = false;
        this.i = null;
        InputStream inputStream = this.g;
        if (inputStream == null) {
            this.c.k();
        } else {
            kf60.w(inputStream);
            this.g = null;
        }
    }

    @Override // defpackage.qt60
    public final int s(byte[] bArr, int i, int i2) throws IOException {
        if (this.h) {
            InputStream inputStream = this.g;
            return inputStream != null ? inputStream.read(bArr, i, i2) : this.c.s(bArr, i, i2);
        }
        k530.n("Attempt to read closed CacheDataSource.");
        return 0;
    }

    @Override // defpackage.uy50
    public final long t(s160 s160Var) throws IOException {
        if (this.h) {
            k530.n("Attempt to open an already open CacheDataSource.");
            return 0L;
        }
        this.h = true;
        Uri uri = s160Var.a;
        this.i = uri;
        this.m = s160Var;
        this.j = zzazw.Z(uri);
        qa40 qa40Var = xa40.i4;
        qb40 qb40Var = qb40.d;
        boolean zBooleanValue = ((Boolean) qb40Var.c.a(qa40Var)).booleanValue();
        zzazw zzazwVar = this.j;
        zzazt zzaztVarE = null;
        if (!zBooleanValue) {
            if (zzazwVar != null) {
                this.j.i = s160Var.c;
                zzazw zzazwVar2 = this.j;
                String str = this.d;
                zzazwVar2.j = str != null ? str : "";
                this.j.k = this.e;
                zzaztVarE = g470.A.i.E(this.j);
            }
            if (zzaztVarE != null && zzaztVarE.e0()) {
                this.k = zzaztVarE.p0();
                this.l = zzaztVarE.n0();
                if (!a()) {
                    this.g = zzaztVarE.Z();
                    return -1L;
                }
            }
        } else if (zzazwVar != null) {
            this.j.i = s160Var.c;
            zzazw zzazwVar3 = this.j;
            String str2 = this.d;
            zzazwVar3.j = str2 != null ? str2 : "";
            this.j.k = this.e;
            long jLongValue = (this.j.h ? (Long) qb40Var.c.a(xa40.k4) : (Long) qb40Var.c.a(xa40.j4)).longValue();
            g470.A.getClass();
            SystemClock.elapsedRealtime();
            e840 e840VarG = usu.g(this.b, this.j);
            try {
                try {
                    try {
                        g840 g840Var = (g840) e840VarG.b.get(jLongValue, TimeUnit.MILLISECONDS);
                        boolean z = g840Var.b;
                        this.k = g840Var.c;
                        this.l = g840Var.e;
                        if (!a()) {
                            this.g = g840Var.a;
                        }
                    } catch (ExecutionException | TimeoutException unused) {
                        e840VarG.cancel(false);
                    }
                } catch (InterruptedException unused2) {
                    e840VarG.cancel(false);
                    Thread.currentThread().interrupt();
                }
            } catch (Throwable unused3) {
            }
            g470.A.getClass();
            SystemClock.elapsedRealtime();
            throw null;
        }
        if (this.j != null) {
            Map map = s160Var.b;
            long j = s160Var.c;
            long j2 = s160Var.d;
            byte b = s160Var.e;
            Uri uri2 = Uri.parse(this.j.b);
            if (uri2 == null) {
                k530.f("The uri must be set.");
                return 0L;
            }
            this.m = new s160(uri2, map, j, j2, b);
        }
        return this.c.t(this.m);
    }

    @Override // defpackage.uy50
    public final void b(qe60 qe60Var) {
    }
}
