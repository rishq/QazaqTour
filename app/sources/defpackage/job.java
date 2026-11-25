package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class job implements tob {
    public final boolean b;

    public /* synthetic */ job(boolean z) {
        this.b = z;
    }

    public static final /* synthetic */ job a(boolean z) {
        return new job(z);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof job) {
            return this.b == ((job) obj).b;
        }
        return false;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b);
    }

    public final String toString() {
        return rr4.n("PrivateProperty(value=", ")", this.b);
    }
}
