package defpackage;

import android.os.SystemClock;
import com.google.android.gms.internal.ads.zzhs;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class at60 {
    public static final z270 t = new z270(new Object(), -1);
    public final ci40 a;
    public final z270 b;
    public final long c;
    public final long d;
    public final int e;
    public final zzhs f;
    public final boolean g;
    public final e570 h;
    public final zez i;
    public final List j;
    public final z270 k;
    public final boolean l;
    public final int m;
    public final int n;
    public final ra40 o;
    public volatile long p;
    public volatile long q;
    public volatile long r;
    public volatile long s;

    public at60(ci40 ci40Var, z270 z270Var, long j, long j2, int i, zzhs zzhsVar, boolean z, e570 e570Var, zez zezVar, List list, z270 z270Var2, boolean z2, int i2, int i3, ra40 ra40Var, long j3, long j4, long j5, long j6) {
        this.a = ci40Var;
        this.b = z270Var;
        this.c = j;
        this.d = j2;
        this.e = i;
        this.f = zzhsVar;
        this.g = z;
        this.h = e570Var;
        this.i = zezVar;
        this.j = list;
        this.k = z270Var2;
        this.l = z2;
        this.m = i2;
        this.n = i3;
        this.o = ra40Var;
        this.p = j3;
        this.q = j4;
        this.r = j5;
        this.s = j6;
    }

    public static at60 g(zez zezVar) {
        cg40 cg40Var = ci40.a;
        e570 e570Var = e570.d;
        m160 m160Var = o160.c;
        g260 g260Var = g260.f;
        ra40 ra40Var = ra40.d;
        z270 z270Var = t;
        return new at60(cg40Var, z270Var, -9223372036854775807L, 0L, 1, null, false, e570Var, zezVar, g260Var, z270Var, false, 1, 0, ra40Var, 0L, 0L, 0L, 0L);
    }

    public final at60 a(z270 z270Var) {
        return new at60(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, z270Var, this.l, this.m, this.n, this.o, this.p, this.q, this.r, this.s);
    }

    public final at60 b(z270 z270Var, long j, long j2, long j3, long j4, e570 e570Var, zez zezVar, List list) {
        z270 z270Var2 = this.k;
        boolean z = this.l;
        int i = this.m;
        int i2 = this.n;
        ra40 ra40Var = this.o;
        long j5 = this.p;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        return new at60(this.a, z270Var, j2, j3, this.e, this.f, this.g, e570Var, zezVar, list, z270Var2, z, i, i2, ra40Var, j5, j4, j, jElapsedRealtime);
    }

    public final at60 c(int i, int i2, boolean z) {
        return new at60(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, z, i, i2, this.o, this.p, this.q, this.r, this.s);
    }

    public final at60 d(zzhs zzhsVar) {
        return new at60(this.a, this.b, this.c, this.d, this.e, zzhsVar, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.p, this.q, this.r, this.s);
    }

    public final at60 e(int i) {
        return new at60(this.a, this.b, this.c, this.d, i, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.p, this.q, this.r, this.s);
    }

    public final at60 f(ci40 ci40Var) {
        return new at60(ci40Var, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.p, this.q, this.r, this.s);
    }

    public final boolean h() {
        return this.e == 3 && this.l && this.n == 0;
    }
}
