package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class x35 implements y35 {
    public final String a;

    public x35(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof x35) && cq10.m392equalsimpl0(this.a, ((x35) obj).a);
    }

    public final int hashCode() {
        return cq10.m393hashCodeimpl(this.a);
    }

    public final String toString() {
        return d6e.B("Previous(url=", cq10.m394toStringimpl(this.a), ")");
    }
}
