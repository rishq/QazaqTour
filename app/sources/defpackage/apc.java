package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class apc extends tpc {
    public final long b;
    public final String c;
    public final String d;

    public apc(long j, String str, String str2) {
        super(j);
        this.b = j;
        this.c = str;
        this.d = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof apc)) {
            return false;
        }
        apc apcVar = (apc) obj;
        return this.b == apcVar.b && this.c.equals(apcVar.c) && this.d.equals(apcVar.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + fbu.a(Long.hashCode(this.b) * 31, 31, this.c);
    }

    public final String toString() {
        return u.q(rr4.s(this.b, "ContentAdditionTitleModel(id=", ", title=", this.c), ", subtitle=", this.d, ")");
    }
}
