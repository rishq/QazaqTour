package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class mwp {
    public final wyr a;
    public final wyr b;

    public mwp(wyr wyrVar, wyr wyrVar2) {
        this.a = wyrVar;
        this.b = wyrVar2;
    }

    public final wyr a() {
        return this.a;
    }

    public final wyr b() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof mwp)) {
            return false;
        }
        mwp mwpVar = (mwp) obj;
        return this.a.equals(mwpVar.a) && this.b.equals(mwpVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "PermissionDialogContent(primaryRationaleDialogContent=" + this.a + ", rejectedRationaleDialogContent=" + this.b + ")";
    }
}
