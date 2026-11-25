package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class aek {
    public final long a;
    public final long b;
    public final gg20 c;

    public aek(long j, long j2, gg20 gg20Var) {
        this.a = j;
        this.b = j2;
        this.c = gg20Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof aek) {
            aek aekVar = (aek) obj;
            if (this.a == aekVar.a && this.b == aekVar.b && this.c.equals(aekVar.c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.c.hashCode() + u.b(Long.hashCode(this.a) * 31, 31, this.b);
    }

    public final String toString() {
        StringBuilder sbW = rr4.w("MapVideo(id=", d6e.j(this.a, "MapVideoId(value=", ")"), ", mapId=", e92.a(this.b), ", video=");
        sbW.append(this.c);
        sbW.append(")");
        return sbW.toString();
    }
}
