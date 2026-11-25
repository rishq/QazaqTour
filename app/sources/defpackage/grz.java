package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class grz implements irz {
    public final long a;

    public grz(long j) {
        this.a = j;
    }

    @Override // defpackage.irz
    public final long a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof grz) && v30.b(this.a, ((grz) obj).a);
    }

    public final int hashCode() {
        return Long.hashCode(this.a);
    }

    public final String toString() {
        return d6e.B("ChildToParentCtaClick(trailCanonicalId=", v30.d(this.a), ")");
    }
}
