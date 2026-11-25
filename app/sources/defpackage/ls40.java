package defpackage;

import android.net.Uri;
import com.mapbox.common.HttpHeaders;
import io.ktor.sse.ServerSentEventKt;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class ls40 extends ds40 implements qe60 {
    public static final AtomicInteger p = new AtomicInteger(0);
    public String e;
    public final lr40 f;
    public boolean g;
    public final edj h;
    public final s5d i;
    public ByteBuffer j;
    public boolean k;
    public final Object l;
    public final String m;
    public final int n;
    public boolean o;

    public ls40(gt40 gt40Var, lr40 lr40Var) {
        super(gt40Var);
        this.f = lr40Var;
        this.h = new edj((byte) 8);
        this.i = new s5d();
        this.l = new Object();
        String strE = gt40Var.E();
        this.m = (String) (strE == null ? dz50.b : new vz50(strE)).b();
        this.n = gt40Var.d();
        p.incrementAndGet();
    }

    @Override // defpackage.qe60
    public final void a(qu50 qu50Var, s160 s160Var, boolean z) {
        if (qu50Var instanceof e860) {
            ((ArrayList) this.h.c).add((e860) qu50Var);
        }
    }

    @Override // defpackage.ds40
    public final void j() {
        this.g = true;
    }

    @Override // defpackage.ds40
    public final boolean p(String str) {
        this.e = str;
        String strConcat = "cache:".concat(String.valueOf(sp50.a(str, "MD5")));
        int i = 0;
        try {
            n4g n4gVar = new n4g((byte) 1);
            String str2 = this.c;
            lr40 lr40Var = this.f;
            e860 e860Var = new e860(str2, lr40Var.d, lr40Var.e, true, n4gVar);
            e860Var.b(this);
            uy50 wr40Var = e860Var;
            if (this.f.i) {
                wr40Var = new wr40(this.b, e860Var, this.m, this.n);
            }
            wr40Var.t(new s160(Uri.parse(str), 0L, -1L));
            gt40 gt40Var = (gt40) this.d.get();
            if (gt40Var != null) {
                gt40Var.N(strConcat, this);
            }
            g470.A.getClass();
            long jCurrentTimeMillis = System.currentTimeMillis();
            qa40 qa40Var = xa40.C;
            qb40 qb40Var = qb40.d;
            long jLongValue = ((Long) qb40Var.c.a(qa40Var)).longValue();
            long jLongValue2 = ((Long) qb40Var.c.a(xa40.B)).longValue();
            this.j = ByteBuffer.allocate(this.f.c);
            int i2 = 8192;
            byte[] bArr = new byte[8192];
            long j = jCurrentTimeMillis;
            while (true) {
                int iS = wr40Var.s(bArr, i, Math.min(this.j.remaining(), i2));
                if (iS == -1) {
                    this.o = true;
                    sp50.b.post(new tl30(this, str, strConcat, (int) this.i.c(this.j)));
                    return true;
                }
                synchronized (this.l) {
                    try {
                        if (!this.g) {
                            this.j.put(bArr, 0, iS);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                if (this.j.remaining() <= 0) {
                    s();
                    return true;
                }
                if (this.g) {
                    throw new IOException("Precache abort at " + this.j.limit() + " bytes");
                }
                long jCurrentTimeMillis2 = System.currentTimeMillis();
                if (jCurrentTimeMillis2 - j >= jLongValue) {
                    s();
                    j = jCurrentTimeMillis2;
                }
                if (jCurrentTimeMillis2 - jCurrentTimeMillis > 1000 * jLongValue2) {
                    throw new IOException("Timeout exceeded. Limit: " + jLongValue2 + " sec");
                }
                jCurrentTimeMillis = jCurrentTimeMillis;
                i2 = 8192;
                i = 0;
            }
        } catch (Exception e) {
            String strO = d6e.o(e.getClass().getCanonicalName(), ServerSentEventKt.COLON, e.getMessage());
            zvz.W("Failed to preload url " + str + " Exception: " + strO);
            k(str, strConcat, "error", strO);
            return false;
        }
    }

    @Override // defpackage.ds40, defpackage.dxs
    public final void release() {
        p.decrementAndGet();
    }

    public final void s() {
        edj edjVar = this.h;
        Iterator it = ((ArrayList) edjVar.c).iterator();
        while (it.hasNext()) {
            for (Map.Entry entry : ((e860) it.next()).c().entrySet()) {
                try {
                    if (HttpHeaders.CONTENT_LENGTH.equalsIgnoreCase((String) entry.getKey())) {
                        edjVar.b = Math.max(edjVar.b, Long.parseLong((String) ((List) entry.getValue()).get(0)));
                    }
                } catch (RuntimeException unused) {
                }
            }
            it.remove();
        }
        int i = (int) edjVar.b;
        int iC = (int) this.i.c(this.j);
        int iPosition = this.j.position();
        int iRound = Math.round((iPosition / i) * iC);
        int i2 = ts40.v.get();
        int i3 = ts40.w.get();
        String str = this.e;
        sp50.b.post(new cs40(this, str, "cache:".concat(String.valueOf(sp50.a(str, "MD5"))), iPosition, i, iRound, iC, iRound > 0, i2, i3));
    }

    @Override // defpackage.qe60
    public final void h(s160 s160Var, boolean z) {
    }

    @Override // defpackage.qe60
    public final void b(s160 s160Var, boolean z, int i) {
    }
}
