package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class rvb implements svb {
    public final boolean b;
    public final boolean c;
    public final boolean d;
    public final boolean e;
    public final boolean f;

    public rvb(boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        this.b = z;
        this.c = z2;
        this.d = z3;
        this.e = z4;
        this.f = z5;
    }

    public static rvb a(rvb rvbVar, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, int i) {
        if ((i & 1) != 0) {
            z = rvbVar.b;
        }
        boolean z6 = z;
        if ((i & 2) != 0) {
            z2 = rvbVar.c;
        }
        boolean z7 = z2;
        if ((i & 4) != 0) {
            z3 = rvbVar.d;
        }
        boolean z8 = z3;
        if ((i & 8) != 0) {
            z4 = rvbVar.e;
        }
        boolean z9 = z4;
        if ((i & 16) != 0) {
            z5 = rvbVar.f;
        }
        return new rvb(z6, z7, z8, z9, z5);
    }

    @Override // defpackage.svb
    public final boolean c() {
        return this.f;
    }

    @Override // defpackage.svb
    public final boolean d() {
        return this.d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof rvb)) {
            return false;
        }
        rvb rvbVar = (rvb) obj;
        return this.b == rvbVar.b && this.c == rvbVar.c && this.d == rvbVar.d && this.e == rvbVar.e && this.f == rvbVar.f;
    }

    @Override // defpackage.svb
    public final boolean f() {
        return this.c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f) + jg3.b(jg3.b(jg3.b(Boolean.hashCode(this.b) * 31, 31, this.c), 31, this.d), 31, this.e);
    }

    @Override // defpackage.svb
    public final boolean j() {
        return this.e;
    }

    @Override // defpackage.svb
    public final boolean k() {
        return this.b;
    }

    public final String toString() {
        StringBuilder sbE = phd.e("Impl(isInDownloadAreaMode=", this.b, ", shouldIncludeLandmarkData=", this.c, ", isInDownloadAreaNameEditMode=");
        cy3.r(", hasSeenEducationalMessage=", ", isDownloadAreaBottomsheetHiddenEventConsumed=", sbE, this.d, this.e);
        return u.m(")", sbE, this.f);
    }
}
