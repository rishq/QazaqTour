package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ha00 {
    public static final ha00 e = new ha00(0, "", "", 0.0f);
    public final long a;
    public final String b;
    public final String c;
    public final float d;

    public ha00(long j, String str, String str2, float f) {
        this.a = j;
        this.b = str;
        this.c = str2;
        this.d = f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ha00)) {
            return false;
        }
        ha00 ha00Var = (ha00) obj;
        return uhj.w(this.a, ha00Var.a) && this.b.equals(ha00Var.b) && this.c.equals(ha00Var.c) && Float.compare(this.d, ha00Var.d) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.d) + fbu.a(fbu.a(Long.hashCode(this.a) * 31, 31, this.b), 31, this.c);
    }

    public final String toString() {
        StringBuilder sbW = rr4.w("TrailInfo(id=", String.valueOf(this.a), ", name=", this.b, ", slug=");
        sbW.append(this.c);
        sbW.append(", lengthInMeters=");
        sbW.append(this.d);
        sbW.append(")");
        return sbW.toString();
    }
}
