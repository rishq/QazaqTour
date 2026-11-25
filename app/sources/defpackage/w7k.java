package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class w7k {
    public final String a;

    public final boolean equals(Object obj) {
        if (obj instanceof w7k) {
            return this.a.equals(((w7k) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return d6e.B("MapPageContextKey(value=", this.a, ")");
    }
}
