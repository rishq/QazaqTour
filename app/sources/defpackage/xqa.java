package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class xqa {
    public final long a;
    public final long b;
    public final long c;

    public xqa(long j, long j2, long j3) {
        this.a = j;
        this.b = j2;
        this.c = j3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xqa)) {
            return false;
        }
        xqa xqaVar = (xqa) obj;
        return this.a == xqaVar.a && this.b == xqaVar.b && this.c == xqaVar.c;
    }

    public final int hashCode() {
        return Long.hashCode(this.c) + u.b(Long.hashCode(this.a) * 31, 31, this.b);
    }

    public final String toString() {
        StringBuilder sbP = fbu.p(this.a, "EntityParkGalleryPhoto(_rowId=", ", canonicalParkId=");
        sbP.append(this.b);
        return hza.c(this.c, ", canonicalPhotoId=", ")", sbP);
    }
}
