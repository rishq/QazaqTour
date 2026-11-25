package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class vrn implements asn {
    public final Throwable a;

    public vrn(Throwable th) {
        this.a = th;
    }

    @Override // defpackage.asn
    public final boolean a() {
        return false;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof vrn) && this.a.equals(((vrn) obj).a);
    }

    @Override // defpackage.asn
    public final Throwable getThrowable() {
        return this.a;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return yjx.i("GenericError(throwable=", ")", this.a);
    }
}
