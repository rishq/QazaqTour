package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class u0d implements d1d {
    public final boolean a;

    public u0d(boolean z) {
        this.a = z;
    }

    @Override // defpackage.d1d
    public final boolean a() {
        return true;
    }

    @Override // defpackage.d1d
    public final boolean b() {
        return this.a;
    }

    @Override // defpackage.d1d
    public final d1d c(boolean z) {
        return new u0d(z);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof u0d) && this.a == ((u0d) obj).a;
    }

    @Override // defpackage.d1d
    public final String getName() {
        return "Advanced members";
    }

    public final int hashCode() {
        return Boolean.hashCode(this.a);
    }

    public final String toString() {
        return rr4.n("AdvancedMembers(selected=", ")", this.a);
    }
}
