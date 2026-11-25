package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class n2y {
    public final g1y a;
    public final String b;
    public final boolean c;

    public n2y(g1y g1yVar, String str, boolean z) {
        this.a = g1yVar;
        this.b = str;
        this.c = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n2y)) {
            return false;
        }
        n2y n2yVar = (n2y) obj;
        return this.a == n2yVar.a && this.b.equals(n2yVar.b) && this.c == n2yVar.c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.c) + fbu.a(this.a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TaskToggle(group=");
        sb.append(this.a);
        sb.append(", label=");
        sb.append(this.b);
        sb.append(", checked=");
        return u.m(")", sb, this.c);
    }
}
