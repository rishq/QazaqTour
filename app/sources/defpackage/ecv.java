package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class ecv {
    public final long a;
    public final ufx b;
    public final hdv c;
    public final cpy d;
    public final boolean e;
    public final String f;
    public final tfg g;
    public final boolean h;
    public final gcv i;
    public final apy j;

    public ecv(long j, ufx ufxVar, hdv hdvVar, woy woyVar, boolean z, String str, tfg tfgVar, boolean z2, gcv gcvVar) {
        gcvVar.getClass();
        this.a = j;
        this.b = ufxVar;
        this.c = hdvVar;
        this.d = woyVar;
        this.e = z;
        this.f = str;
        this.g = tfgVar;
        this.h = z2;
        this.i = gcvVar;
        this.j = new apy(str);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ecv)) {
            return false;
        }
        ecv ecvVar = (ecv) obj;
        return q0u.b(this.a, ecvVar.a) && this.b.equals(ecvVar.b) && this.c.equals(ecvVar.c) && Intrinsics.f(this.d, ecvVar.d) && this.e == ecvVar.e && this.f.equals(ecvVar.f) && this.g.equals(ecvVar.g) && this.h == ecvVar.h && this.i == ecvVar.i;
    }

    public final int hashCode() {
        int iHashCode = (this.c.hashCode() + h18.c(this.b, Long.hashCode(this.a) * 31, 31)) * 31;
        cpy cpyVar = this.d;
        return this.i.hashCode() + jg3.b(fbu.b(fbu.a(jg3.b((iHashCode + (cpyVar == null ? 0 : cpyVar.hashCode())) * 31, 31, this.e), 31, this.f), 31, this.g.b), 31, this.h);
    }

    public final String toString() {
        String strC = q0u.c(this.a);
        StringBuilder sb = new StringBuilder("SegmentItemViewState(canonicalId=");
        sb.append(strC);
        sb.append(", color=");
        sb.append(this.b);
        sb.append(", stats=");
        sb.append(this.c);
        sb.append(", description=");
        sb.append(this.d);
        sb.append(", selected=");
        jg3.n(", rawTitle=", this.f, ", alerts=", sb, this.e);
        sb.append(this.g);
        sb.append(", descriptionIsAiGenerated=");
        sb.append(this.h);
        sb.append(", linkState=");
        sb.append(this.i);
        sb.append(")");
        return sb.toString();
    }
}
