package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class dy6 implements ey6 {
    public final Throwable a;

    public dy6(Throwable th) {
        this.a = th;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof dy6) && this.a.equals(((dy6) obj).a);
    }

    @Override // defpackage.ey6
    public final Throwable getThrowable() {
        return this.a;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return yjx.i("NetworkException(throwable=", ")", this.a);
    }
}
