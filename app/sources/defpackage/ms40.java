package defpackage;

import android.net.Uri;
import io.ktor.sse.ServerSentEventKt;
import io.netty.handler.codec.http.HttpConstants;
import java.io.IOException;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class ms40 extends ds40 implements ir40 {
    public ts40 e;
    public String f;
    public boolean g;
    public boolean h;
    public zr40 i;
    public long j;
    public long k;

    public static final String s(String str) {
        return "cache:".concat(String.valueOf(sp50.a(str, "MD5")));
    }

    public static String t(String str, Exception exc) {
        return u.k(str, "/", exc.getClass().getCanonicalName(), ServerSentEventKt.COLON, exc.getMessage());
    }

    @Override // defpackage.ir40
    public final void I() {
        zvz.W("Precache onRenderedFirstFrame");
    }

    @Override // defpackage.ir40
    public final void c(IOException iOException) {
        zvz.X("Precache exception", iOException);
        g470.A.g.g("VideoStreamExoPlayerCache.onException", iOException);
    }

    @Override // defpackage.ir40
    public final void f(long j, boolean z) {
        gt40 gt40Var = (gt40) this.d.get();
        if (gt40Var != null) {
            qp40.f.execute(new pr40(gt40Var, z, j, (byte) 1));
        }
    }

    @Override // defpackage.ir40
    public final void g(String str, Exception exc) {
        zvz.X("Precache error", exc);
        g470.A.g.g("VideoStreamExoPlayerCache.onError", exc);
    }

    @Override // defpackage.ds40
    public final void j() {
        synchronized (this) {
            this.g = true;
            notify();
            release();
        }
        String str = this.f;
        if (str != null) {
            k(this.f, s(str), "externalAbort", "Programmatic precache abort.");
        }
    }

    @Override // defpackage.ds40
    public final void l(int i) {
        ps40 ps40Var = this.e.c;
        synchronized (ps40Var) {
            ps40Var.d = ((long) i) * 1000;
        }
    }

    @Override // defpackage.ds40
    public final void m(int i) {
        ps40 ps40Var = this.e.c;
        synchronized (ps40Var) {
            ps40Var.e = ((long) i) * 1000;
        }
    }

    @Override // defpackage.ds40
    public final void n(int i) {
        ps40 ps40Var = this.e.c;
        synchronized (ps40Var) {
            ps40Var.c = ((long) i) * 1000;
        }
    }

    @Override // defpackage.ds40
    public final void o(int i) {
        ps40 ps40Var = this.e.c;
        synchronized (ps40Var) {
            ps40Var.b = ((long) i) * 1000;
        }
    }

    @Override // defpackage.ds40
    public final boolean p(String str) {
        return q(str, new String[]{str});
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.ds40
    public final boolean q(String str, String[] strArr) throws Throwable {
        boolean z;
        long j;
        long j2;
        ms40 ms40Var = this;
        String str2 = str;
        ms40Var.f = str2;
        String strS = s(str2);
        boolean z2 = false;
        try {
            Uri[] uriArr = new Uri[strArr.length];
            for (int i = 0; i < strArr.length; i++) {
                uriArr[i] = Uri.parse(strArr[i]);
            }
            ts40 ts40Var = ms40Var.e;
            ts40Var.getClass();
            ts40Var.p(uriArr, ByteBuffer.allocate(0), false);
            gt40 gt40Var = (gt40) ms40Var.d.get();
            if (gt40Var != null) {
                gt40Var.N(strS, ms40Var);
            }
            g470.A.getClass();
            long jCurrentTimeMillis = System.currentTimeMillis();
            qa40 qa40Var = xa40.C;
            qb40 qb40Var = qb40.d;
            long jLongValue = ((Long) qb40Var.c.a(qa40Var)).longValue();
            long jLongValue2 = ((Long) qb40Var.c.a(xa40.B)).longValue() * 1000;
            long jIntValue = ((Integer) qb40Var.c.a(xa40.s)).intValue();
            boolean zBooleanValue = ((Boolean) qb40Var.c.a(xa40.P1)).booleanValue();
            long j3 = -1;
            ms40Var = ms40Var;
            while (true) {
                synchronized (this) {
                    try {
                        if (System.currentTimeMillis() - jCurrentTimeMillis > jLongValue2) {
                            throw new IOException("Timeout reached. Limit: " + jLongValue2 + " ms");
                        }
                        if (ms40Var.g) {
                            throw new IOException("Abort requested before buffering finished. ");
                        }
                        if (ms40Var.h) {
                            return true;
                        }
                        bu60 bu60Var = ms40Var.e.h;
                        if (!(bu60Var != null ? true : z2)) {
                            throw new IOException("ExoPlayer was released during preloading.");
                        }
                        long jW1 = bu60Var.W1();
                        if (jW1 > 0) {
                            long jV1 = ms40Var.e.h.V1();
                            if (jV1 != j3) {
                                boolean z3 = jV1 > 0 ? true : z2;
                                if (zBooleanValue) {
                                    try {
                                        ts40 ts40Var2 = ms40Var.e;
                                        j2 = (ts40Var2.t == null || !ts40Var2.t.p) ? ts40Var2.l : 0L;
                                    } catch (Throwable th) {
                                        th = th;
                                        z = false;
                                    }
                                } else {
                                    j2 = -1;
                                }
                                long jT = zBooleanValue ? ms40Var.e.t() : -1L;
                                long jO = zBooleanValue ? ms40Var.e.o() : -1L;
                                try {
                                    int i2 = ts40.v.get();
                                    int i3 = ts40.w.get();
                                    ap30 ap30Var = sp50.b;
                                    long j4 = j2;
                                    j = jV1;
                                    long j5 = jT;
                                    z = false;
                                    try {
                                        bs40 bs40Var = new bs40(ms40Var, str2, strS, j, jW1, j4, j5, jO, z3, i2, i3);
                                        ap30 ap30Var2 = ap30Var;
                                        ap30Var2.post(bs40Var);
                                        j3 = j;
                                        ms40Var = ap30Var2;
                                    } catch (Throwable th2) {
                                        th = th2;
                                        ms40Var = this;
                                        str2 = str;
                                        throw th;
                                    }
                                } catch (Throwable th3) {
                                    th = th3;
                                    z = false;
                                    ms40Var = this;
                                    str2 = str;
                                    throw th;
                                }
                            } else {
                                z = z2;
                                jW1 = jW1;
                                j = jV1;
                                ms40Var = ms40Var;
                            }
                            if (j >= jW1) {
                                sp50.b.post(new tl30(this, str, strS, jW1));
                                return true;
                            }
                            try {
                                ms40 ms40Var2 = this;
                                str2 = str;
                                if (ms40Var2.e.l >= jIntValue && j > 0) {
                                    return true;
                                }
                                ms40Var = ms40Var2;
                            } catch (Throwable th4) {
                                th = th4;
                            }
                        } else {
                            z = z2;
                            jLongValue2 = jLongValue2;
                            jIntValue = jIntValue;
                            ms40Var = ms40Var;
                        }
                        try {
                            ms40Var.wait(jLongValue);
                        } catch (InterruptedException unused) {
                            throw new IOException("Wait interrupted.");
                        }
                    } catch (Throwable th5) {
                        th = th5;
                        z = z2;
                    }
                }
                try {
                    throw th;
                } catch (Exception e) {
                    e = e;
                    zvz.W("Failed to preload url " + str2 + " Exception: " + e.getMessage());
                    g470.A.g.g("VideoStreamExoPlayerCache.preload", e);
                    ms40Var.release();
                    ms40Var.k(str2, strS, "error", t("error", e));
                    return z;
                }
                jLongValue = jLongValue;
                jIntValue = jIntValue;
                z2 = z;
                jLongValue2 = jLongValue2;
                ms40Var = ms40Var;
            }
        } catch (Exception e2) {
            e = e2;
            z = z2;
        }
    }

    @Override // defpackage.ds40
    public final boolean r(String str, String[] strArr, zr40 zr40Var) {
        this.f = str;
        this.i = zr40Var;
        String strS = s(str);
        try {
            Uri[] uriArr = new Uri[strArr.length];
            for (int i = 0; i < strArr.length; i++) {
                uriArr[i] = Uri.parse(strArr[i]);
            }
            ts40 ts40Var = this.e;
            ts40Var.getClass();
            ts40Var.p(uriArr, ByteBuffer.allocate(0), false);
            gt40 gt40Var = (gt40) this.d.get();
            if (gt40Var != null) {
                gt40Var.N(strS, this);
            }
            g470.A.getClass();
            this.j = System.currentTimeMillis();
            this.k = -1L;
            m170.l.postDelayed(new o340(this, HttpConstants.CR), 0L);
            return true;
        } catch (Exception e) {
            zvz.W("Failed to preload url " + str + " Exception: " + e.getMessage());
            g470.A.g.g("VideoStreamExoPlayerCache.preload", e);
            release();
            k(str, strS, "error", t("error", e));
            return false;
        }
    }

    @Override // defpackage.ds40, defpackage.dxs
    public final void release() {
        ts40 ts40Var = this.e;
        if (ts40Var != null) {
            ts40Var.k = null;
            bu60 bu60Var = ts40Var.h;
            if (bu60Var != null) {
                bu60Var.e.h();
                bu60Var.d.W1(ts40Var);
                bu60 bu60Var2 = ts40Var.h;
                bu60Var2.e.h();
                bu60Var2.d.V1();
                ts40Var.h = null;
                ts40.w.decrementAndGet();
            }
        }
    }

    @Override // defpackage.ir40
    public final void e(int i) {
    }

    @Override // defpackage.ir40
    public final void d(int i, int i2) {
    }
}
