package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class nhp implements ohp {
    public final long b;
    public final tfg c;
    public final zcp d;
    public final boolean e;
    public final boolean f;
    public final boolean g;
    public final h9p h;
    public final g2l i;
    public final lxm j;
    public final i1r k;

    public nhp(long j, tfg tfgVar, zcp zcpVar, boolean z, boolean z2, boolean z3, h9p h9pVar, g2l g2lVar, lxm lxmVar, i1r i1rVar) {
        lxmVar.getClass();
        i1rVar.getClass();
        this.b = j;
        this.c = tfgVar;
        this.d = zcpVar;
        this.e = z;
        this.f = z2;
        this.g = z3;
        this.h = h9pVar;
        this.i = g2lVar;
        this.j = lxmVar;
        this.k = i1rVar;
    }

    public static nhp c(nhp nhpVar, long j, tfg tfgVar, zcp zcpVar, boolean z, boolean z2, boolean z3, h9p h9pVar, g2l g2lVar, lxm lxmVar, i1r i1rVar, int i) {
        if ((i & 1) != 0) {
            j = nhpVar.b;
        }
        long j2 = j;
        if ((i & 2) != 0) {
            tfgVar = nhpVar.c;
        }
        tfg tfgVar2 = tfgVar;
        zcp zcpVar2 = (i & 4) != 0 ? nhpVar.d : zcpVar;
        boolean z4 = (i & 8) != 0 ? nhpVar.e : z;
        boolean z5 = (i & 16) != 0 ? nhpVar.f : z2;
        boolean z6 = (i & 32) != 0 ? nhpVar.g : z3;
        h9p h9pVar2 = (i & 64) != 0 ? nhpVar.h : h9pVar;
        g2l g2lVar2 = (i & 128) != 0 ? nhpVar.i : g2lVar;
        lxm lxmVar2 = (i & 256) != 0 ? nhpVar.j : lxmVar;
        i1r i1rVar2 = (i & 512) != 0 ? nhpVar.k : i1rVar;
        nhpVar.getClass();
        tfgVar2.getClass();
        zcpVar2.getClass();
        h9pVar2.getClass();
        g2lVar2.getClass();
        lxmVar2.getClass();
        i1rVar2.getClass();
        return new nhp(j2, tfgVar2, zcpVar2, z4, z5, z6, h9pVar2, g2lVar2, lxmVar2, i1rVar2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof nhp)) {
            return false;
        }
        nhp nhpVar = (nhp) obj;
        return this.b == nhpVar.b && Intrinsics.f(this.c, nhpVar.c) && Intrinsics.f(this.d, nhpVar.d) && this.e == nhpVar.e && this.f == nhpVar.f && this.g == nhpVar.g && Intrinsics.f(this.h, nhpVar.h) && Intrinsics.f(this.i, nhpVar.i) && Intrinsics.f(this.j, nhpVar.j) && this.k == nhpVar.k;
    }

    public final int hashCode() {
        return this.k.hashCode() + ((this.j.hashCode() + ((this.i.hashCode() + ((this.h.hashCode() + jg3.b(jg3.b(jg3.b((this.d.a.hashCode() + fbu.b(Long.hashCode(this.b) * 31, 31, this.c.b)) * 31, 31, this.e), 31, this.f), 31, this.g)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Ready(parkId=");
        sb.append(this.b);
        sb.append(", sections=");
        sb.append(this.c);
        sb.append(", parkDownload=");
        sb.append(this.d);
        sb.append(", isOnline=");
        sb.append(this.e);
        hza.k(", isDownloadEnabled=", ", canAutoDownload=", sb, this.f, this.g);
        sb.append(", dialog=");
        sb.append(this.h);
        sb.append(", metadata=");
        sb.append(this.i);
        sb.append(", networkConstraintTier=");
        sb.append(this.j);
        sb.append(", parkDownloadPremiumBadge=");
        sb.append(this.k);
        sb.append(")");
        return sb.toString();
    }
}
