package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class m7n {
    public final String a;

    public m7n(String str) {
        str.getClass();
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof m7n) && cq10.m392equalsimpl0(this.a, ((m7n) obj).a);
    }

    public final int hashCode() {
        return cq10.m393hashCodeimpl(this.a);
    }

    public final String toString() {
        return d6e.B("ViewConnections(urlSuffix=", cq10.m394toStringimpl(this.a), ")");
    }
}
