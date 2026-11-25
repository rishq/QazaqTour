package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class ru2 extends sut {
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final long f;

    public ru2(String str, String str2, String str3, String str4, long j) {
        if (str == null) {
            k530.j("Null rolloutId");
            throw null;
        }
        this.b = str;
        if (str2 == null) {
            k530.j("Null parameterKey");
            throw null;
        }
        this.c = str2;
        this.d = str3;
        if (str4 == null) {
            k530.j("Null variantId");
            throw null;
        }
        this.e = str4;
        this.f = j;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof sut)) {
            return false;
        }
        ru2 ru2Var = (ru2) ((sut) obj);
        return this.b.equals(ru2Var.b) && this.c.equals(ru2Var.c) && this.d.equals(ru2Var.d) && this.e.equals(ru2Var.e) && this.f == ru2Var.f;
    }

    public final int hashCode() {
        int iHashCode = (((((((this.b.hashCode() ^ 1000003) * 1000003) ^ this.c.hashCode()) * 1000003) ^ this.d.hashCode()) * 1000003) ^ this.e.hashCode()) * 1000003;
        long j = this.f;
        return ((int) ((j >>> 32) ^ j)) ^ iHashCode;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RolloutAssignment{rolloutId=");
        sb.append(this.b);
        sb.append(", parameterKey=");
        sb.append(this.c);
        sb.append(", parameterValue=");
        sb.append(this.d);
        sb.append(", variantId=");
        sb.append(this.e);
        sb.append(", templateVersion=");
        return d6e.r(sb, "}", this.f);
    }
}
