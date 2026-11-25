package defpackage;

import android.os.Looper;
import android.os.SystemClock;
import android.util.SparseArray;
import androidx.media3.common.PlaybackException;
import androidx.media3.exoplayer.ExoPlaybackException;
import io.netty.handler.codec.http.HttpConstants;
import java.io.IOException;
import java.util.List;
import java.util.concurrent.CopyOnWriteArraySet;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class cl8 implements xhq, erk, lt9 {
    public final h3y b;
    public final suy c;
    public final tuy d;
    public final k3l e;
    public final SparseArray f;
    public q7c g;
    public zhq h;
    public n3y i;
    public boolean j;

    public cl8(h3y h3yVar) {
        h3yVar.getClass();
        this.b = h3yVar;
        this.g = new q7c(va20.x().getThread());
        suy suyVar = new suy();
        this.c = suyVar;
        this.d = new tuy();
        this.e = new k3l(suyVar);
        this.f = new SparseArray();
    }

    @Override // defpackage.xhq
    public final void A(boolean z) {
        fz0 fz0VarO = o();
        O(fz0VarO, 3, new nk8(fz0VarO, z, (byte) 1));
    }

    @Override // defpackage.xhq
    public final void B(f2l f2lVar) {
        fz0 fz0VarO = o();
        O(fz0VarO, 28, new e30((Object) fz0VarO, (Object) f2lVar, (byte) 14));
    }

    @Override // defpackage.xhq
    public final void C(final int i, final boolean z) {
        final fz0 fz0VarO = o();
        O(fz0VarO, 5, new vpi() { // from class: sk8
            @Override // defpackage.vpi
            public final void invoke(Object obj) {
                ((gz0) obj).N(fz0VarO, z, i);
            }
        });
    }

    @Override // defpackage.xhq
    public final void D(final float f) {
        final fz0 fz0VarN = N();
        O(fz0VarN, 22, new vpi() { // from class: qk8
            @Override // defpackage.vpi
            public final void invoke(Object obj) {
                ((gz0) obj).I(fz0VarN, f);
            }
        });
    }

    @Override // defpackage.xhq
    public final void E(e07 e07Var) {
        O(o(), 27, new xk8((byte) 7));
    }

    @Override // defpackage.xhq
    public final void F(lfz lfzVar) {
        fz0 fz0VarO = o();
        O(fz0VarO, 2, new e30((Object) fz0VarO, (Object) lfzVar, (byte) 20));
    }

    @Override // defpackage.xhq
    public final void G(pqk pqkVar) {
        O(o(), 14, new xk8((byte) 8));
    }

    @Override // defpackage.xhq
    public final void H(int i) {
        fz0 fz0VarO = o();
        O(fz0VarO, 8, new pk8(fz0VarO, i, (byte) 4));
    }

    @Override // defpackage.xhq
    public final void I(int i, boolean z) {
        O(o(), -1, new oa6((byte) 24));
    }

    @Override // defpackage.xhq
    public final void J(khq khqVar) {
        fz0 fz0VarO = o();
        O(fz0VarO, 12, new e30((Object) fz0VarO, (Object) khqVar, (byte) 19));
    }

    @Override // defpackage.xhq
    public final void K(vhq vhqVar) {
        O(o(), 13, new oa6((byte) 23));
    }

    @Override // defpackage.xhq
    public final void L(PlaybackException playbackException) {
        ark arkVar;
        O((!(playbackException instanceof ExoPlaybackException) || (arkVar = ((ExoPlaybackException) playbackException).i) == null) ? o() : r(arkVar), 10, new oa6((byte) 25));
    }

    @Override // defpackage.xhq
    public final void M(boolean z) {
        fz0 fz0VarO = o();
        O(fz0VarO, 7, new nk8(fz0VarO, z, (byte) 3));
    }

    public final fz0 N() {
        return r((ark) this.e.h);
    }

    public final void O(fz0 fz0Var, int i, vpi vpiVar) {
        this.f.put(i, fz0Var);
        this.g.f(i, vpiVar);
    }

    public final void P(m2b m2bVar, Looper looper) {
        ln1.F(this.h == null || ((sfg) this.e.d).isEmpty());
        m2bVar.getClass();
        this.h = m2bVar;
        this.i = this.b.a(looper, null);
        q7c q7cVar = this.g;
        e30 e30Var = new e30((Object) this, (Object) m2bVar, (byte) 12);
        h3y h3yVar = this.b;
        ln1.F(h3yVar != null);
        this.g = new q7c((CopyOnWriteArraySet) q7cVar.f, looper, looper.getThread(), h3yVar, e30Var, q7cVar.b);
    }

    @Override // defpackage.erk
    public final void a(int i, ark arkVar, jqk jqkVar) {
        fz0 fz0VarU = u(i, arkVar);
        O(fz0VarU, 1005, new wk8(fz0VarU, jqkVar, (byte) 1));
    }

    @Override // defpackage.xhq
    public final void b(pi20 pi20Var) {
        fz0 fz0VarN = N();
        O(fz0VarN, 25, new e30((Object) fz0VarN, (Object) pi20Var, (byte) 17));
    }

    @Override // defpackage.xhq
    public final void c(int i) {
        fz0 fz0VarO = o();
        O(fz0VarO, 6, new pk8(fz0VarO, i, (byte) 1));
    }

    @Override // defpackage.erk
    public final void d(int i, ark arkVar, yzi yziVar, jqk jqkVar, IOException iOException, boolean z) {
        fz0 fz0VarU = u(i, arkVar);
        O(fz0VarU, 1003, new v90(fz0VarU, yziVar, jqkVar, iOException, z));
    }

    @Override // defpackage.erk
    public final void e(int i, ark arkVar, yzi yziVar, jqk jqkVar, int i2) {
        O(u(i, arkVar), 1000, new oa6((byte) 29));
    }

    @Override // defpackage.xhq
    public final void f(int i) {
        fz0 fz0VarN = N();
        O(fz0VarN, 21, new pk8(fz0VarN, i, (byte) 6));
    }

    @Override // defpackage.xhq
    public final void g(int i) {
        fz0 fz0VarO = o();
        O(fz0VarO, 4, new pk8(fz0VarO, i, (byte) 3));
    }

    @Override // defpackage.erk
    public final void h(int i, ark arkVar, jqk jqkVar) {
        fz0 fz0VarU = u(i, arkVar);
        O(fz0VarU, 1004, new wk8(fz0VarU, jqkVar, (byte) 0));
    }

    @Override // defpackage.xhq
    public final void i(boolean z) {
        fz0 fz0VarO = o();
        O(fz0VarO, 9, new nk8(fz0VarO, z, (byte) 4));
    }

    @Override // defpackage.erk
    public final void j(int i, ark arkVar, yzi yziVar, jqk jqkVar) {
        O(u(i, arkVar), 1002, new xk8((byte) 3));
    }

    @Override // defpackage.xhq
    public final void k(int i, yhq yhqVar, yhq yhqVar2) {
        if (i == 1) {
            this.j = false;
        }
        zhq zhqVar = this.h;
        zhqVar.getClass();
        k3l k3lVar = this.e;
        k3lVar.f = k3l.h(zhqVar, (sfg) k3lVar.d, (ark) k3lVar.g, (suy) k3lVar.c);
        fz0 fz0VarO = o();
        O(fz0VarO, 11, new vk8(i, fz0VarO, yhqVar, yhqVar2));
    }

    @Override // defpackage.xhq
    public final void l(int i) {
        zhq zhqVar = this.h;
        zhqVar.getClass();
        k3l k3lVar = this.e;
        k3lVar.f = k3l.h(zhqVar, (sfg) k3lVar.d, (ark) k3lVar.g, (suy) k3lVar.c);
        k3lVar.L(((m2b) zhqVar).l());
        fz0 fz0VarO = o();
        O(fz0VarO, 0, new nk8(fz0VarO, i));
    }

    @Override // defpackage.erk
    public final void m(int i, ark arkVar, yzi yziVar, jqk jqkVar) {
        O(u(i, arkVar), 1001, new xk8((byte) 4));
    }

    public final fz0 o() {
        return r((ark) this.e.f);
    }

    @Override // defpackage.xhq
    public final void p(boolean z) {
        fz0 fz0VarN = N();
        O(fz0VarN, 23, new nk8(fz0VarN, z, (byte) 0));
    }

    @Override // defpackage.xhq
    public final void q(List list) {
        O(o(), 27, new oa6((byte) 26));
    }

    public final fz0 r(ark arkVar) {
        this.h.getClass();
        avy avyVar = arkVar == null ? null : (avy) ((hqs) this.e.e).get(arkVar);
        if (arkVar != null && avyVar != null) {
            return s(avyVar, avyVar.g(arkVar.a, this.c).c, arkVar);
        }
        int iH = ((m2b) this.h).h();
        avy avyVarL = ((m2b) this.h).l();
        if (iH >= avyVarL.o()) {
            avyVarL = avy.a;
        }
        return s(avyVarL, iH, null);
    }

    public final fz0 s(avy avyVar, int i, ark arkVar) {
        ark arkVar2 = avyVar.p() ? null : arkVar;
        this.b.getClass();
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        boolean z = avyVar.equals(((m2b) this.h).l()) && i == ((m2b) this.h).h();
        long jC0 = 0;
        if (arkVar2 == null || !arkVar2.c()) {
            if (z) {
                m2b m2bVar = (m2b) this.h;
                m2bVar.X();
                jC0 = m2bVar.e(m2bVar.n0);
            } else if (!avyVar.p()) {
                jC0 = va20.c0(avyVar.m(i, this.d, 0L).k);
            }
        } else if (z && ((m2b) this.h).f() == arkVar2.b && ((m2b) this.h).g() == arkVar2.c) {
            jC0 = ((m2b) this.h).j();
        }
        long j = jC0;
        ark arkVar3 = (ark) this.e.f;
        avy avyVarL = ((m2b) this.h).l();
        int iH = ((m2b) this.h).h();
        long j2 = ((m2b) this.h).j();
        m2b m2bVar2 = (m2b) this.h;
        m2bVar2.X();
        return new fz0(jElapsedRealtime, avyVar, i, arkVar2, j, avyVarL, iH, arkVar3, j2, va20.c0(m2bVar2.n0.r));
    }

    public final fz0 u(int i, ark arkVar) {
        this.h.getClass();
        if (arkVar != null) {
            return ((avy) ((hqs) this.e.e).get(arkVar)) != null ? r(arkVar) : s(avy.a, i, arkVar);
        }
        avy avyVarL = ((m2b) this.h).l();
        if (i >= avyVarL.o()) {
            avyVarL = avy.a;
        }
        return s(avyVarL, i, null);
    }

    @Override // defpackage.xhq
    public final void v(hqk hqkVar, int i) {
        fz0 fz0VarO = o();
        O(fz0VarO, 1, new pk8(fz0VarO, hqkVar, i));
    }

    @Override // defpackage.xhq
    public final void w(PlaybackException playbackException) {
        ark arkVar;
        fz0 fz0VarO = (!(playbackException instanceof ExoPlaybackException) || (arkVar = ((ExoPlaybackException) playbackException).i) == null) ? o() : r(arkVar);
        O(fz0VarO, 10, new e30((Object) fz0VarO, (Object) playbackException, (byte) 15));
    }

    @Override // defpackage.xhq
    public final void x(int i, int i2) {
        fz0 fz0VarN = N();
        O(fz0VarN, 24, new by3(i, i2, fz0VarN));
    }

    @Override // defpackage.xhq
    public final void y(pc2 pc2Var) {
        fz0 fz0VarN = N();
        O(fz0VarN, 20, new e30((Object) fz0VarN, (Object) pc2Var, HttpConstants.CR));
    }

    @Override // defpackage.xhq
    public final void z(yez yezVar) {
        O(o(), 19, new xk8((byte) 5));
    }

    @Override // defpackage.xhq
    public final void n() {
    }

    @Override // defpackage.xhq
    public final void t(m2b m2bVar, whq whqVar) {
    }
}
