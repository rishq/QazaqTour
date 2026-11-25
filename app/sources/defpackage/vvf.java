package defpackage;

import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import androidx.media3.common.ParserException;
import java.io.IOException;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class vvf extends d53 {
    public final in8 i;
    public final kx50 j;
    public final vs5 k;
    public final nt9 l;
    public final pv5 m;
    public final boolean n;
    public final boolean o;
    public final mn8 p;
    public final long q;
    public dqk r;
    public nl8 s;
    public hqk t;

    static {
        iqk.a("media3.exoplayer.hls");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public vvf(hqk hqkVar, kx50 kx50Var, in8 in8Var, vs5 vs5Var, nt9 nt9Var, pv5 pv5Var, mn8 mn8Var, long j, boolean z, int i) {
        this.t = hqkVar;
        this.r = hqkVar.c;
        this.j = kx50Var;
        this.i = in8Var;
        this.k = vs5Var;
        this.l = nt9Var;
        this.m = pv5Var;
        this.p = mn8Var;
        this.q = j;
        this.n = z;
        this.o = i;
    }

    public static pvf s(List list, long j) {
        pvf pvfVar = null;
        for (int i = 0; i < list.size(); i++) {
            pvf pvfVar2 = (pvf) list.get(i);
            long j2 = pvfVar2.f;
            if (j2 > j || !pvfVar2.m) {
                if (j2 > j) {
                    break;
                }
            } else {
                pvfVar = pvfVar2;
            }
        }
        return pvfVar;
    }

    @Override // defpackage.d53
    public final uqk a(ark arkVar, mq50 mq50Var, long j) {
        kt9 kt9Var = new kt9(this.c.c, 0, arkVar);
        kt9 kt9Var2 = new kt9(this.d.c, 0, arkVar);
        nl8 nl8Var = this.s;
        tiq tiqVar = this.g;
        tiqVar.getClass();
        return new lvf(this.i, this.p, this.j, nl8Var, this.l, kt9Var2, this.m, kt9Var, mq50Var, this.k, this.n, this.o ? 1 : 0, tiqVar);
    }

    @Override // defpackage.d53
    public final synchronized hqk g() {
        return this.t;
    }

    @Override // defpackage.d53
    public final void i() throws IOException {
        mn8 mn8Var = this.p;
        mq50 mq50Var = mn8Var.h;
        if (mq50Var != null) {
            IOException iOException = (IOException) mq50Var.e;
            if (iOException != null) {
                throw iOException;
            }
            w1j w1jVar = (w1j) mq50Var.d;
            if (w1jVar != null) {
                int i = w1jVar.b;
                IOException iOException2 = w1jVar.f;
                if (iOException2 != null && w1jVar.g > i) {
                    throw iOException2;
                }
            }
        }
        ParserException parserException = mn8Var.m;
        if (parserException != null) {
            throw parserException;
        }
        Uri uri = mn8Var.s;
        if (uri != null) {
            mn8Var.k(uri);
        }
    }

    @Override // defpackage.d53
    public final void k(nl8 nl8Var) {
        this.s = nl8Var;
        Looper looperMyLooper = Looper.myLooper();
        looperMyLooper.getClass();
        tiq tiqVar = this.g;
        tiqVar.getClass();
        nt9 nt9Var = this.l;
        nt9Var.a(looperMyLooper, tiqVar);
        nt9Var.prepare();
        kt9 kt9Var = new kt9(this.c.c, 0, null);
        eqk eqkVar = g().b;
        eqkVar.getClass();
        Uri uri = eqkVar.a;
        nl8 nl8Var2 = this.h;
        nl8Var2.getClass();
        Handler handlerQ = va20.q(null);
        mn8 mn8Var = this.p;
        mn8Var.i = handlerQ;
        mn8Var.g = kt9Var;
        mn8Var.j = this;
        mn8Var.k = nl8Var2;
        Map map = Collections.EMPTY_MAP;
        ln1.B(uri, "The uri must be set.");
        hpp hppVar = new hpp(((a98) mn8Var.b.c).a(), new j98(uri, 0L, 1, null, map, 0L, -1L, null, 1), 4, mn8Var.c.e());
        ln1.F(mn8Var.h == null);
        mq50 mq50Var = new mq50("DefaultHlsPlaylistTracker:MultivariantPlaylist");
        mn8Var.h = mq50Var;
        mq50Var.D(hppVar, mn8Var, mn8Var.d.g(hppVar.c));
    }

    @Override // defpackage.d53
    public final void o() {
        mn8 mn8Var = this.p;
        HashMap map = mn8Var.e;
        mn8Var.s = null;
        mn8Var.t = null;
        mn8Var.l = null;
        ivf ivfVar = mn8Var.n;
        if (ivfVar != null) {
            ivfVar.m();
        }
        mn8Var.o = null;
        mn8Var.p = null;
        mn8Var.q = null;
        mn8Var.r = null;
        mn8Var.m = null;
        mn8Var.w = -9223372036854775807L;
        mn8Var.h.z(null);
        mn8Var.h = null;
        Iterator it = map.values().iterator();
        while (it.hasNext()) {
            Iterator it2 = ((ln8) it.next()).b.values().iterator();
            while (it2.hasNext()) {
                ((kn8) it2.next()).d.z(null);
            }
        }
        mn8Var.i.removeCallbacksAndMessages(null);
        mn8Var.i = null;
        mn8Var.k = null;
        map.clear();
        this.l.release();
    }

    @Override // defpackage.d53
    public final synchronized void r(hqk hqkVar) {
        this.t = hqkVar;
    }

    public final void t(uvf uvfVar) {
        long j;
        mfw mfwVar;
        long jQ;
        long j2;
        long jQ2;
        long j3;
        boolean z = uvfVar.p;
        boolean z2 = uvfVar.g;
        sfg sfgVar = uvfVar.r;
        long j4 = uvfVar.u;
        long jQ3 = uvfVar.e;
        int i = uvfVar.d;
        long j5 = uvfVar.h;
        long jC0 = z ? va20.c0(j5) : -9223372036854775807L;
        long j6 = (i == 2 || i == 1) ? jC0 : -9223372036854775807L;
        mn8 mn8Var = this.p;
        mn8Var.l.getClass();
        cv5 cv5Var = new cv5();
        long j7 = 0;
        if (mn8Var.v) {
            tvf tvfVar = uvfVar.v;
            long j8 = tvfVar.c;
            long j9 = tvfVar.d;
            long j10 = j5 - mn8Var.w;
            boolean z3 = uvfVar.o;
            long j11 = z3 ? j10 + j4 : -9223372036854775807L;
            if (uvfVar.p) {
                String str = va20.a;
                long j12 = this.q;
                jQ = va20.Q(j12 == -9223372036854775807L ? System.currentTimeMillis() : SystemClock.elapsedRealtime() + j12) - (j5 + j4);
            } else {
                jQ = 0;
            }
            long j13 = this.r.a;
            if (j13 != -9223372036854775807L) {
                jQ2 = va20.Q(j13);
            } else {
                if (jQ3 != -9223372036854775807L) {
                    j2 = j4 - jQ3;
                } else if (j9 == -9223372036854775807L || uvfVar.n == -9223372036854775807L) {
                    j2 = j8 != -9223372036854775807L ? j8 : 3 * uvfVar.m;
                } else {
                    j2 = j9;
                }
                jQ2 = j2 + jQ;
            }
            long j14 = j4 + jQ;
            long jK = va20.k(jQ2, jQ, j14);
            dqk dqkVar = g().c;
            boolean z4 = dqkVar.d == -3.4028235E38f && dqkVar.e == -3.4028235E38f && j8 == -9223372036854775807L && j9 == -9223372036854775807L;
            cqk cqkVarA = this.r.a();
            cqkVarA.a = va20.c0(jK);
            cqkVarA.d = z4 ? 1.0f : this.r.d;
            cqkVarA.e = z4 ? 1.0f : this.r.e;
            dqk dqkVar2 = new dqk(cqkVarA);
            this.r = dqkVar2;
            if (jQ3 == -9223372036854775807L) {
                jQ3 = j14 - va20.Q(dqkVar2.a);
            }
            if (z2) {
                j7 = jQ3;
            } else {
                pvf pvfVarS = s(uvfVar.s, jQ3);
                if (pvfVarS != null) {
                    j3 = pvfVarS.f;
                } else if (!sfgVar.isEmpty()) {
                    rvf rvfVar = (rvf) sfgVar.get(va20.d(sfgVar, Long.valueOf(jQ3), true));
                    pvf pvfVarS2 = s(rvfVar.n, jQ3);
                    j3 = pvfVarS2 != null ? pvfVarS2.f : rvfVar.f;
                }
                j7 = j3;
            }
            mfwVar = new mfw(j6, jC0, j11, uvfVar.u, j10, j7, true, !z3, i == 2 && uvfVar.f, cv5Var, g(), this.r);
        } else {
            if (jQ3 == -9223372036854775807L || sfgVar.isEmpty()) {
                j = 0;
            } else {
                if (!z2 && jQ3 != j4) {
                    jQ3 = ((rvf) sfgVar.get(va20.d(sfgVar, Long.valueOf(jQ3), true))).f;
                }
                j = jQ3;
            }
            long j15 = uvfVar.u;
            mfwVar = new mfw(j6, jC0, j15, j15, 0L, j, true, false, true, cv5Var, g(), null);
        }
        l(mfwVar);
    }
}
