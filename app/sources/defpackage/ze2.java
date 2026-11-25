package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ze2 extends nf2 {
    public final cpy b;

    public ze2(cpy cpyVar) {
        this.b = cpyVar;
    }

    public final cpy a() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ze2) && this.b.equals(((ze2) obj).b);
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    public final String toString() {
        return sh5.q("LoadResetPasswordSuccessFailure(error=", this.b, ")");
    }
}
