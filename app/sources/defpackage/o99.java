package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class o99 {
    public final String a;

    public o99(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof o99) && cq10.m392equalsimpl0(this.a, ((o99) obj).a);
    }

    public final int hashCode() {
        return cq10.m393hashCodeimpl(this.a);
    }

    public final String toString() {
        return d6e.B("RemoveCollaborator(removeUrl=", cq10.m394toStringimpl(this.a), ")");
    }
}
