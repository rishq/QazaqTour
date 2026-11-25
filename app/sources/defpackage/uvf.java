package defpackage;

import androidx.media3.common.DrmInitData;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class uvf extends zvf {
    public final int d;
    public final long e;
    public final boolean f;
    public final boolean g;
    public final long h;
    public final boolean i;
    public final int j;
    public final long k;
    public final int l;
    public final long m;
    public final long n;
    public final boolean o;
    public final boolean p;
    public final DrmInitData q;
    public final sfg r;
    public final sfg s;
    public final xfg t;
    public final long u;
    public final tvf v;
    public final sfg w;
    public final rvf x;

    public uvf(int i, String str, List list, long j, boolean z, long j2, boolean z2, int i2, long j3, int i3, long j4, long j5, boolean z3, boolean z4, boolean z5, DrmInitData drmInitData, List list2, List list3, tvf tvfVar, Map map, List list4, rvf rvfVar) {
        long j6;
        super(str, list, z3);
        this.d = i;
        this.h = j2;
        this.g = z;
        this.i = z2;
        this.j = i2;
        this.k = j3;
        this.l = i3;
        this.m = j4;
        this.n = j5;
        this.o = z4;
        this.p = z5;
        this.q = drmInitData;
        this.r = sfg.u(list2);
        this.s = sfg.u(list3);
        this.t = xfg.b(map);
        this.w = sfg.u(list4);
        this.x = rvfVar;
        if (!list3.isEmpty()) {
            pvf pvfVar = (pvf) si3.C(list3);
            j6 = pvfVar.f + pvfVar.d;
            this.u = j6;
        } else if (list2.isEmpty()) {
            this.u = 0L;
            j6 = 0;
        } else {
            rvf rvfVar2 = (rvf) si3.C(list2);
            j6 = rvfVar2.f + rvfVar2.d;
            this.u = j6;
        }
        this.e = j != -9223372036854775807L ? j >= 0 ? Math.min(j6, j) : Math.max(0L, j6 + j) : -9223372036854775807L;
        this.f = j >= 0;
        this.v = tvfVar;
    }
}
