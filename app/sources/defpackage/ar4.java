package defpackage;

import androidx.media3.exoplayer.source.ClippingMediaSource$IllegalClippingException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class ar4 extends bvd {
    public final long c;
    public final long d;
    public final long e;
    public final boolean f;

    public ar4(avy avyVar, long j, long j2) throws ClippingMediaSource$IllegalClippingException {
        super(avyVar);
        if (j2 != Long.MIN_VALUE && j2 < j) {
            throw new ClippingMediaSource$IllegalClippingException(j, 2, j2);
        }
        boolean z = false;
        if (avyVar.h() != 1) {
            throw new ClippingMediaSource$IllegalClippingException(0);
        }
        tuy tuyVarM = avyVar.m(0, new tuy(), 0L);
        long jMax = Math.max(0L, j);
        if (!tuyVarM.j && jMax != 0 && !tuyVarM.g) {
            throw new ClippingMediaSource$IllegalClippingException(1);
        }
        long jMax2 = j2 == Long.MIN_VALUE ? tuyVarM.l : Math.max(0L, j2);
        long j3 = tuyVarM.l;
        if (j3 != -9223372036854775807L) {
            jMax2 = jMax2 > j3 ? j3 : jMax2;
            if (jMax > jMax2) {
                jMax = jMax2;
            }
        }
        this.c = jMax;
        this.d = jMax2;
        this.e = jMax2 != -9223372036854775807L ? jMax2 - jMax : -9223372036854775807L;
        if (tuyVarM.h && (jMax2 == -9223372036854775807L || (j3 != -9223372036854775807L && jMax2 == j3))) {
            z = true;
        }
        this.f = z;
    }

    @Override // defpackage.bvd, defpackage.avy
    public final suy f(int i, suy suyVar, boolean z) {
        this.b.f(0, suyVar, z);
        long j = suyVar.e - this.c;
        long j2 = this.e;
        long j3 = j2 != -9223372036854775807L ? j2 - j : -9223372036854775807L;
        Object obj = suyVar.a;
        Object obj2 = suyVar.b;
        so soVar = so.c;
        suyVar.h(obj, obj2, 0, j3, j, suyVar.f);
        return suyVar;
    }

    @Override // defpackage.bvd, defpackage.avy
    public final tuy m(int i, tuy tuyVar, long j) {
        this.b.m(0, tuyVar, 0L);
        long j2 = tuyVar.o;
        long j3 = this.c;
        tuyVar.o = j2 + j3;
        tuyVar.l = this.e;
        tuyVar.h = this.f;
        long j4 = tuyVar.k;
        if (j4 != -9223372036854775807L) {
            long jMax = Math.max(j4, j3);
            tuyVar.k = jMax;
            long j5 = this.d;
            if (j5 != -9223372036854775807L) {
                jMax = Math.min(jMax, j5);
            }
            tuyVar.k = jMax - j3;
        }
        long jC0 = va20.c0(j3);
        long j6 = tuyVar.d;
        if (j6 != -9223372036854775807L) {
            tuyVar.d = j6 + jC0;
        }
        long j7 = tuyVar.e;
        if (j7 != -9223372036854775807L) {
            tuyVar.e = j7 + jC0;
        }
        return tuyVar;
    }
}
