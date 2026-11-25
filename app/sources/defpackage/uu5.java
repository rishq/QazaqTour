package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class uu5 implements wu5 {
    public final cpy a;

    public uu5(cpy cpyVar) {
        this.a = cpyVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof uu5) && this.a.equals(((uu5) obj).a);
    }

    @Override // defpackage.wu5
    public final cpy getText() {
        return this.a;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return sh5.q("Primary(text=", this.a, ")");
    }
}
