package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class mcv {
    public final long a;
    public final ufx b;
    public final cpy c;
    public final hdv d;
    public final cpy e;
    public final tfg f;
    public final boolean g;
    public final boolean h;
    public final gcv i;

    public mcv(long j, ufx ufxVar, cpy cpyVar, hdv hdvVar, cpy cpyVar2, tfg tfgVar, boolean z, boolean z2, gcv gcvVar) {
        gcvVar.getClass();
        this.a = j;
        this.b = ufxVar;
        this.c = cpyVar;
        this.d = hdvVar;
        this.e = cpyVar2;
        this.f = tfgVar;
        this.g = z;
        this.h = z2;
        this.i = gcvVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof mcv)) {
            return false;
        }
        mcv mcvVar = (mcv) obj;
        return this.a == mcvVar.a && this.b.equals(mcvVar.b) && this.c.equals(mcvVar.c) && this.d.equals(mcvVar.d) && Intrinsics.f(this.e, mcvVar.e) && this.f.equals(mcvVar.f) && this.g == mcvVar.g && this.h == mcvVar.h && this.i == mcvVar.i;
    }

    public final int hashCode() {
        int iHashCode = (this.d.hashCode() + rr4.b(this.c, h18.c(this.b, Long.hashCode(this.a) * 31, 31), 31)) * 31;
        cpy cpyVar = this.e;
        return this.i.hashCode() + jg3.b(jg3.b(fbu.b((iHashCode + (cpyVar == null ? 0 : cpyVar.hashCode())) * 31, 31, this.f.b), 31, this.g), 31, this.h);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SegmentListItemViewState(id=");
        sb.append(this.a);
        sb.append(", color=");
        sb.append(this.b);
        sb.append(", title=");
        sb.append(this.c);
        sb.append(", stats=");
        sb.append(this.d);
        sb.append(", description=");
        sb.append(this.e);
        sb.append(", alerts=");
        sb.append(this.f);
        hza.k(", isSelected=", ", descriptionIsAiGenerated=", sb, this.g, this.h);
        sb.append(", linkState=");
        sb.append(this.i);
        sb.append(")");
        return sb.toString();
    }
}
