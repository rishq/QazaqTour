package defpackage;

import android.os.Build;
import android.view.Surface;
import androidx.media3.exoplayer.ExoPlayer;
import java.util.HashSet;
import java.util.Locale;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class q3j implements ei20 {
    public final ExoPlayer a;
    public final to6 b;
    public final long c;
    public final e6x d;
    public final e6x e;
    public o3j f;

    public q3j(ExoPlayer exoPlayer, to6 to6Var, long j) {
        to6Var.getClass();
        this.a = exoPlayer;
        this.b = to6Var;
        this.c = j;
        this.d = al6.O(lhq.LOADING);
        this.e = al6.O(new di20(0, 0));
    }

    @Override // defpackage.ei20
    public final e6x a() {
        return this.d;
    }

    @Override // defpackage.ei20
    public final void b(boolean z) {
        m2b m2bVar = (m2b) this.a;
        m2bVar.M(z);
        if (z) {
            m2bVar.C();
            e6x e6xVar = this.d;
            if (e6xVar.getValue() != lhq.LOADED) {
                e6xVar.l(lhq.LOADING);
                ln1.f0(this.b, null, null, new p3j(this, null, (byte) 1), 3);
            }
        }
        if (z) {
            return;
        }
        e();
    }

    @Override // defpackage.ei20
    public final void c() {
        try {
            ((m2b) this.a).M(true);
        } catch (Exception e) {
            y.b("EducationVideoPlayer", "Error resuming playback", e);
        }
    }

    @Override // defpackage.ei20
    public final ExoPlayer d() {
        return this.a;
    }

    @Override // defpackage.ei20
    public final void e() {
        m2b m2bVar = (m2b) this.a;
        m2bVar.M(false);
        m2bVar.F(m2bVar.h(), -9223372036854775807L, false);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0079, code lost:
    
        if (kotlin.Unit.a == r2) goto L31;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object f(defpackage.yk6 r10) {
        /*
            r9 = this;
            java.lang.String r0 = "Error loading video for "
            boolean r1 = r10 instanceof defpackage.n3j
            if (r1 == 0) goto L15
            r1 = r10
            n3j r1 = (defpackage.n3j) r1
            int r2 = r1.j
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L15
            int r2 = r2 - r3
            r1.j = r2
            goto L1a
        L15:
            n3j r1 = new n3j
            r1.<init>(r9, r10)
        L1a:
            java.lang.Object r10 = r1.h
            vo6 r2 = defpackage.vo6.COROUTINE_SUSPENDED
            int r3 = r1.j
            r4 = 0
            r5 = 2
            r6 = 1
            if (r3 == 0) goto L3b
            if (r3 == r6) goto L33
            if (r3 != r5) goto L2d
            defpackage.hzg.W(r10)
            goto L7c
        L2d:
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r9)
            return r4
        L33:
            defpackage.hzg.W(r10)     // Catch: java.lang.Throwable -> L37 java.lang.Exception -> L39
            goto L56
        L37:
            r10 = move-exception
            goto L99
        L39:
            r10 = move-exception
            goto L5c
        L3b:
            defpackage.hzg.W(r10)
            r9.g()
            long r7 = r9.c     // Catch: java.lang.Throwable -> L37 java.lang.Exception -> L39
            p3j r10 = new p3j     // Catch: java.lang.Throwable -> L37 java.lang.Exception -> L39
            r3 = 0
            r10.<init>(r9, r4, r3)     // Catch: java.lang.Throwable -> L37 java.lang.Exception -> L39
            r1.j = r6     // Catch: java.lang.Throwable -> L37 java.lang.Exception -> L39
            long r6 = defpackage.cn1.n0(r7)     // Catch: java.lang.Throwable -> L37 java.lang.Exception -> L39
            java.lang.Object r10 = defpackage.isi.Y(r6, r10, r1)     // Catch: java.lang.Throwable -> L37 java.lang.Exception -> L39
            if (r10 != r2) goto L56
            goto L7b
        L56:
            lhq r10 = (defpackage.lhq) r10     // Catch: java.lang.Throwable -> L37 java.lang.Exception -> L39
        L58:
            r9.g()
            goto L70
        L5c:
            java.lang.String r3 = "EducationVideoPlayer"
            java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L37
            r6.<init>(r0)     // Catch: java.lang.Throwable -> L37
            r6.append(r9)     // Catch: java.lang.Throwable -> L37
            java.lang.String r0 = r6.toString()     // Catch: java.lang.Throwable -> L37
            defpackage.y.b(r3, r0, r10)     // Catch: java.lang.Throwable -> L37
            lhq r10 = defpackage.lhq.ERROR     // Catch: java.lang.Throwable -> L37
            goto L58
        L70:
            r1.j = r5
            e6x r0 = r9.d
            r0.l(r10)
            kotlin.Unit r10 = kotlin.Unit.a
            if (r10 != r2) goto L7c
        L7b:
            return r2
        L7c:
            androidx.media3.exoplayer.ExoPlayer r10 = r9.a
            m2b r10 = (defpackage.m2b) r10
            r10.X()
            pi20 r10 = r10.i0
            di20 r0 = new di20
            int r1 = r10.a
            int r10 = r10.b
            r0.<init>(r1, r10)
            e6x r9 = r9.e
            r9.getClass()
            r9.m(r4, r0)
            kotlin.Unit r9 = kotlin.Unit.a
            return r9
        L99:
            r9.g()
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.q3j.f(yk6):java.lang.Object");
    }

    public final void g() {
        o3j o3jVar = this.f;
        if (o3jVar != null) {
            ((m2b) this.a).D(o3jVar);
        }
        this.f = null;
    }

    @Override // defpackage.ei20
    public final void release() {
        String str;
        boolean zB;
        m2b m2bVar = (m2b) this.a;
        m2bVar.getClass();
        StringBuilder sb = new StringBuilder("Release ");
        sb.append(Integer.toHexString(System.identityHashCode(m2bVar)));
        sb.append(" [AndroidXMedia3/1.11.1] [");
        sb.append(va20.a);
        sb.append("] [");
        HashSet hashSet = iqk.a;
        synchronized (iqk.class) {
            str = iqk.b;
        }
        sb.append(str);
        sb.append("]");
        sm30.y("ExoPlayerImpl", sb.toString());
        m2bVar.X();
        m2bVar.y.l();
        m2bVar.z.b(false);
        m2bVar.A.f(false);
        l2b l2bVar = m2bVar.E;
        if (l2bVar != null && Build.VERSION.SDK_INT >= 34) {
            l2bVar.a();
        }
        vhi vhiVar = m2bVar.D;
        ((n3y) vhiVar.h).f();
        ((m2b) vhiVar.c).D((cex) vhiVar.d);
        v2b v2bVar = m2bVar.l;
        byte b = 7;
        if (v2bVar.H || !v2bVar.j.getThread().isAlive()) {
            zB = true;
        } else {
            v2bVar.H = true;
            wo5 wo5Var = new wo5(0);
            v2bVar.h.c(7, wo5Var).b();
            zB = wo5Var.b(500L);
        }
        if (!zB) {
            m2bVar.m.f(10, new dx9((byte) 10));
        }
        m2bVar.m.e();
        m2bVar.j.f();
        nl8 nl8Var = m2bVar.u;
        cl8 cl8Var = m2bVar.s;
        CopyOnWriteArrayList<c03> copyOnWriteArrayList = (CopyOnWriteArrayList) nl8Var.c.b;
        for (c03 c03Var : copyOnWriteArrayList) {
            if (c03Var.b == cl8Var) {
                c03Var.c = true;
                copyOnWriteArrayList.remove(c03Var);
            }
        }
        ihq ihqVarA = m2bVar.n0;
        if (ihqVarA.p) {
            ihqVarA = ihqVarA.a();
            m2bVar.n0 = ihqVarA;
        }
        ihq ihqVarY = m2b.y(ihqVarA, 1);
        m2bVar.n0 = ihqVarY;
        ihq ihqVarC = ihqVarY.c(ihqVarY.b);
        m2bVar.n0 = ihqVarC;
        ihqVarC.q = ihqVarC.s;
        m2bVar.n0.r = 0L;
        cl8 cl8Var2 = m2bVar.s;
        n3y n3yVar = cl8Var2.i;
        n3yVar.getClass();
        n3yVar.e(new ig5(cl8Var2, b));
        m2bVar.E();
        Surface surface = m2bVar.T;
        if (surface != null) {
            surface.release();
            m2bVar.T = null;
        }
        m2bVar.d0 = e07.c;
        m2bVar.h0 = true;
        if (m2bVar.n0.a.p()) {
            return;
        }
        ihq ihqVar = m2bVar.n0;
        boolean z = ihqVar.a.b(ihqVar.b.a) != -1;
        Locale locale = Locale.US;
        ihq ihqVar2 = m2bVar.n0;
        ln1.E(String.format(locale, "periodUid %s not found in timeline %s with size %d", ihqVar2.b.a, ihqVar2.a.getClass().getName(), Integer.valueOf(m2bVar.n0.a.o())), z);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ q3j(ExoPlayer exoPlayer, to6 to6Var) {
        this(exoPlayer, to6Var, bb20.H0(5000L, cv9.MILLISECONDS));
        vu9 vu9Var = wu9.c;
    }
}
