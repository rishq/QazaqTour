package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class b1d implements d1d {
    public final boolean a;

    public b1d(boolean z) {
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
        return new b1d(z);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof b1d) && this.a == ((b1d) obj).a;
    }

    @Override // defpackage.d1d
    public final String getName() {
        return "Explore";
    }

    public final int hashCode() {
        return Boolean.hashCode(this.a);
    }

    public final String toString() {
        return rr4.n("SearchAndExplore(selected=", ")", this.a);
    }
}
