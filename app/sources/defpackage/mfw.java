package defpackage;

import android.net.Uri;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class mfw extends avy {
    public static final Object o = new Object();
    public final long b;
    public final long c;
    public final long d = -9223372036854775807L;
    public final long e;
    public final long f;
    public final long g;
    public final long h;
    public final boolean i;
    public final boolean j;
    public final boolean k;
    public final Object l;
    public final hqk m;
    public final dqk n;

    static {
        s5d s5dVar = new s5d((byte) 1);
        new pv5();
        List list = Collections.EMPTY_LIST;
        ofg ofgVar = sfg.c;
        cqs cqsVar = cqs.f;
        cqk cqkVar = new cqk();
        fqk fqkVar = fqk.a;
        Uri uri = Uri.EMPTY;
        if (uri != null) {
            new eqk(uri, null, null, list, cqsVar, -9223372036854775807L);
        }
        new bqk(s5dVar);
        new dqk(cqkVar);
        pqk pqkVar = pqk.C;
    }

    public mfw(long j, long j2, long j3, long j4, long j5, long j6, boolean z, boolean z2, boolean z3, cv5 cv5Var, hqk hqkVar, dqk dqkVar) {
        this.b = j;
        this.c = j2;
        this.e = j3;
        this.f = j4;
        this.g = j5;
        this.h = j6;
        this.i = z;
        this.j = z2;
        this.k = z3;
        this.l = cv5Var;
        hqkVar.getClass();
        this.m = hqkVar;
        this.n = dqkVar;
    }

    @Override // defpackage.avy
    public final int b(Object obj) {
        return o != obj ? -1 : 0;
    }

    @Override // defpackage.avy
    public final suy f(int i, suy suyVar, boolean z) {
        ln1.z(i, 1);
        Object obj = z ? o : null;
        long j = -this.g;
        so soVar = so.c;
        suyVar.h(null, obj, 0, this.e, j, false);
        return suyVar;
    }

    @Override // defpackage.avy
    public final int h() {
        return 1;
    }

    @Override // defpackage.avy
    public final Object l(int i) {
        ln1.z(i, 1);
        return o;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x002c A[PHI: r1
  0x002c: PHI (r1v2 long) = (r1v1 long), (r1v1 long), (r1v1 long), (r1v5 long) binds: [B:3:0x000c, B:5:0x0010, B:7:0x0016, B:12:0x0029] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // defpackage.avy
    public final tuy m(int i, tuy tuyVar, long j) {
        long j2;
        ln1.z(i, 1);
        long j3 = this.h;
        boolean z = this.j;
        if (!z || this.k || j == 0) {
            j2 = j3;
        } else {
            long j4 = this.f;
            if (j4 != -9223372036854775807L) {
                j3 += j;
                if (j3 <= j4) {
                    j2 = j3;
                }
            }
            j2 = -9223372036854775807L;
        }
        Object obj = tuy.p;
        tuyVar.b(this.m, this.l, this.b, this.c, this.d, this.i, z, this.n, j2, this.f, this.g);
        return tuyVar;
    }

    @Override // defpackage.avy
    public final int o() {
        return 1;
    }
}
