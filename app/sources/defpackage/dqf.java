package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class dqf {
    public final long a;
    public final String b;
    public final String c;
    public final float d;

    public dqf(long j, String str, String str2, float f) {
        this.a = j;
        this.b = str;
        this.c = str2;
        this.d = f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dqf)) {
            return false;
        }
        dqf dqfVar = (dqf) obj;
        return this.a == dqfVar.a && this.b.equals(dqfVar.b) && this.c.equals(dqfVar.c) && Float.compare(this.d, dqfVar.d) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.d) + fbu.a(fbu.a(Long.hashCode(this.a) * 31, 31, this.b), 31, this.c);
    }

    public final String toString() {
        StringBuilder sbS = rr4.s(this.a, "TrailInfo(id=", ", name=", this.b);
        sbS.append(", slug=");
        sbS.append(this.c);
        sbS.append(", lengthInMeters=");
        sbS.append(this.d);
        sbS.append(")");
        return sbS.toString();
    }
}
