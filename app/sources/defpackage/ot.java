package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class ot extends qt {
    public final long c;
    public final String d;
    public final long e;
    public final boolean f;
    public boolean g;

    public ot(long j, long j2, String str, boolean z, boolean z2) {
        super(str, z2);
        this.c = j;
        this.d = str;
        this.e = j2;
        this.f = z;
        this.g = z2;
    }

    @Override // defpackage.qt
    public final boolean a() {
        return this.g;
    }

    @Override // defpackage.qt
    public final void b(boolean z) {
        this.g = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ot)) {
            return false;
        }
        ot otVar = (ot) obj;
        return this.c == otVar.c && this.d.equals(otVar.d) && this.e == otVar.e && this.f == otVar.f && this.g == otVar.g;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.g) + jg3.b(u.b(fbu.a(Long.hashCode(this.c) * 31, 31, this.d), 31, this.e), 31, this.f);
    }

    public final String toString() {
        boolean z = this.g;
        StringBuilder sbS = rr4.s(this.c, "PhotoItemRemote(remoteId=", ", url=", this.d);
        u.B(this.e, ", createdDate=", ", allowDelete=", sbS);
        return rr4.m(", isHighlight=", ")", sbS, this.f, z);
    }
}
