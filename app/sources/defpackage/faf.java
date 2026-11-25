package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class faf implements gaf {
    public final long a;
    public final r9f b;
    public final boolean c;

    public faf(long j, r9f r9fVar, boolean z) {
        this.a = j;
        this.b = r9fVar;
        this.c = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof faf)) {
            return false;
        }
        faf fafVar = (faf) obj;
        return this.a == fafVar.a && this.b.equals(fafVar.b) && this.c == fafVar.c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.c) + ((this.b.hashCode() + (Long.hashCode(this.a) * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Ready(id=");
        sb.append(this.a);
        sb.append(", guideContents=");
        sb.append(this.b);
        return coi.m(sb, ", isContentInRequestedLanguage=", this.c, ")");
    }
}
