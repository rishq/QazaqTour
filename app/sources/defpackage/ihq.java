package defpackage;

import android.os.SystemClock;
import androidx.media3.exoplayer.ExoPlaybackException;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class ihq {
    public static final ark u = new ark(new Object());
    public final avy a;
    public final ark b;
    public final long c;
    public final long d;
    public final int e;
    public final ExoPlaybackException f;
    public final boolean g;
    public final hbz h;
    public final zez i;
    public final List j;
    public final ark k;
    public final boolean l;
    public final int m;
    public final int n;
    public final khq o;
    public final boolean p;
    public volatile long q;
    public volatile long r;
    public volatile long s;
    public volatile long t;

    public ihq(avy avyVar, ark arkVar, long j, long j2, int i, ExoPlaybackException exoPlaybackException, boolean z, hbz hbzVar, zez zezVar, List list, ark arkVar2, boolean z2, int i2, int i3, khq khqVar, long j3, long j4, long j5, long j6, boolean z3) {
        this.a = avyVar;
        this.b = arkVar;
        this.c = j;
        this.d = j2;
        this.e = i;
        this.f = exoPlaybackException;
        this.g = z;
        this.h = hbzVar;
        this.i = zezVar;
        this.j = list;
        this.k = arkVar2;
        this.l = z2;
        this.m = i2;
        this.n = i3;
        this.o = khqVar;
        this.q = j3;
        this.r = j4;
        this.s = j5;
        this.t = j6;
        this.p = z3;
    }

    public static ihq k(zez zezVar) {
        ruy ruyVar = avy.a;
        hbz hbzVar = hbz.d;
        ofg ofgVar = sfg.c;
        cqs cqsVar = cqs.f;
        khq khqVar = khq.d;
        ark arkVar = u;
        return new ihq(ruyVar, arkVar, -9223372036854775807L, 0L, 1, null, false, hbzVar, zezVar, cqsVar, arkVar, false, 1, 0, khqVar, 0L, 0L, 0L, 0L, false);
    }

    public final ihq a() {
        return new ihq(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.q, this.r, l(), SystemClock.elapsedRealtime(), this.p);
    }

    public final ihq b(boolean z) {
        return new ihq(this.a, this.b, this.c, this.d, this.e, this.f, z, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.q, this.r, this.s, this.t, this.p);
    }

    public final ihq c(ark arkVar) {
        return new ihq(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, arkVar, this.l, this.m, this.n, this.o, this.q, this.r, this.s, this.t, this.p);
    }

    public final ihq d(ark arkVar, long j, long j2, long j3, long j4, hbz hbzVar, zez zezVar, List list) {
        return new ihq(this.a, arkVar, j2, j3, this.e, this.f, this.g, hbzVar, zezVar, list, this.k, this.l, this.m, this.n, this.o, this.q, j4, j, SystemClock.elapsedRealtime(), this.p);
    }

    public final ihq e(int i, int i2, boolean z) {
        return new ihq(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, z, i, i2, this.o, this.q, this.r, this.s, this.t, this.p);
    }

    public final ihq f(ExoPlaybackException exoPlaybackException) {
        return new ihq(this.a, this.b, this.c, this.d, this.e, exoPlaybackException, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.q, this.r, this.s, this.t, this.p);
    }

    public final ihq g(khq khqVar) {
        return new ihq(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, khqVar, this.q, this.r, this.s, this.t, this.p);
    }

    public final ihq h(int i) {
        return new ihq(this.a, this.b, this.c, this.d, i, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.q, this.r, this.s, this.t, this.p);
    }

    public final ihq i(boolean z) {
        return new ihq(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.q, this.r, this.s, this.t, z);
    }

    public final ihq j(avy avyVar) {
        return new ihq(avyVar, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.q, this.r, this.s, this.t, this.p);
    }

    public final long l() {
        long j;
        long j2;
        if (!m()) {
            return this.s;
        }
        do {
            j = this.t;
            j2 = this.s;
        } while (j != this.t);
        return va20.Q(va20.c0(j2) + ((long) ((SystemClock.elapsedRealtime() - j) * this.o.a)));
    }

    public final boolean m() {
        return this.e == 3 && this.l && this.n == 0;
    }
}
