package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class f7n {
    public final String a;
    public final String b;

    public f7n(String str, String str2) {
        str.getClass();
        this.a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f7n)) {
            return false;
        }
        f7n f7nVar = (f7n) obj;
        return cq10.m392equalsimpl0(this.a, f7nVar.a) && this.b.equals(f7nVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (cq10.m393hashCodeimpl(this.a) * 31);
    }

    public final String toString() {
        return u.k("MarkAsRead(urlSuffix=", cq10.m394toStringimpl(this.a), ", payload=", this.b, ")");
    }
}
