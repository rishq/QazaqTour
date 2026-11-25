package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class p9x {
    public final String a;
    public final int b;

    public p9x(String str, int i) {
        this.a = str;
        this.b = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p9x)) {
            return false;
        }
        p9x p9xVar = (p9x) obj;
        return this.a.equals(p9xVar.a) && this.b == p9xVar.b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return jwo.j(this.b, "Header(uniqueId=", this.a, ", index=", ")");
    }
}
