package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class xap {
    public final long a;
    public final cpy b;
    public final int c;
    public final ntk d;
    public final qap e;
    public final i1r f;
    public final boolean g;

    public xap(long j, cpy cpyVar, int i, ntk ntkVar, qap qapVar, i1r i1rVar, boolean z) {
        ntkVar.getClass();
        qapVar.getClass();
        i1rVar.getClass();
        this.a = j;
        this.b = cpyVar;
        this.c = i;
        this.d = ntkVar;
        this.e = qapVar;
        this.f = i1rVar;
        this.g = z;
    }

    public static xap a(xap xapVar, qap qapVar, i1r i1rVar, boolean z, int i) {
        long j = xapVar.a;
        cpy cpyVar = xapVar.b;
        int i2 = xapVar.c;
        ntk ntkVar = xapVar.d;
        if ((i & 16) != 0) {
            qapVar = xapVar.e;
        }
        qap qapVar2 = qapVar;
        if ((i & 32) != 0) {
            i1rVar = xapVar.f;
        }
        i1r i1rVar2 = i1rVar;
        if ((i & 64) != 0) {
            z = xapVar.g;
        }
        xapVar.getClass();
        ntkVar.getClass();
        qapVar2.getClass();
        i1rVar2.getClass();
        return new xap(j, cpyVar, i2, ntkVar, qapVar2, i1rVar2, z);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xap)) {
            return false;
        }
        xap xapVar = (xap) obj;
        return q6p.b(this.a, xapVar.a) && this.b.equals(xapVar.b) && this.c == xapVar.c && Intrinsics.f(this.d, xapVar.d) && this.e == xapVar.e && this.f == xapVar.f && this.g == xapVar.g;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.g) + ((this.f.hashCode() + ((this.e.hashCode() + jg3.a(this.d.a, d6e.a(this.c, rr4.b(this.b, Long.hashCode(this.a) * 31, 31), 31), 31)) * 31)) * 31);
    }

    public final String toString() {
        String strD = q6p.d(this.a);
        StringBuilder sb = new StringBuilder("ParkDownloadEducationViewState(parkId=");
        sb.append(strD);
        sb.append(", parkName=");
        sb.append(this.b);
        sb.append(", trailCount=");
        sb.append(this.c);
        sb.append(", downloadSizeMb=");
        sb.append(this.d);
        sb.append(", dialog=");
        sb.append(this.e);
        sb.append(", premiumBadge=");
        sb.append(this.f);
        sb.append(", shouldIncludeLandmarkData=");
        return u.m(")", sb, this.g);
    }
}
