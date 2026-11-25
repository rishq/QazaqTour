package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class rdp {
    public final long a;
    public final qdp b;
    public final String c;

    public rdp(long j, qdp qdpVar, String str) {
        qdpVar.getClass();
        this.a = j;
        this.b = qdpVar;
        this.c = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof rdp)) {
            return false;
        }
        rdp rdpVar = (rdp) obj;
        return this.a == rdpVar.a && Intrinsics.f(this.b, rdpVar.b) && this.c.equals(rdpVar.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + ((this.b.hashCode() + (Long.hashCode(this.a) * 31)) * 31);
    }

    public final String toString() {
        String strJ = d6e.j(this.a, "ImageId(value=", ")");
        String strB = d6e.B("Cursor(value=", this.c, ")");
        StringBuilder sb = new StringBuilder("ParkGalleryPhoto(imageId=");
        sb.append(strJ);
        sb.append(", topSightTitle=");
        sb.append(this.b);
        sb.append(", cursor=");
        return u.p(sb, strB, ")");
    }
}
