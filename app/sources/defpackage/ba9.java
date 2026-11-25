package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class ba9 implements ea9 {
    public final iy5 a;
    public final boolean b;
    public final boolean c;
    public final boolean d;
    public final boolean e;
    public final i1r f;
    public final boolean g;
    public final boolean h;
    public final boolean i;

    public ba9(iy5 iy5Var, boolean z, boolean z2, boolean z3, boolean z4, i1r i1rVar, boolean z5, boolean z6, boolean z7) {
        iy5Var.getClass();
        i1rVar.getClass();
        this.a = iy5Var;
        this.b = z;
        this.c = z2;
        this.d = z3;
        this.e = z4;
        this.f = i1rVar;
        this.g = z5;
        this.h = z6;
        this.i = z7;
    }

    public static ba9 b(ba9 ba9Var, boolean z, boolean z2, boolean z3, boolean z4, int i) {
        iy5 iy5Var = ba9Var.a;
        boolean z5 = ba9Var.b;
        boolean z6 = ba9Var.c;
        if ((i & 8) != 0) {
            z = ba9Var.d;
        }
        boolean z7 = z;
        boolean z8 = (i & 16) != 0 ? ba9Var.e : true;
        i1r i1rVar = ba9Var.f;
        if ((i & 64) != 0) {
            z2 = ba9Var.g;
        }
        boolean z9 = z2;
        if ((i & 128) != 0) {
            z3 = ba9Var.h;
        }
        boolean z10 = z3;
        if ((i & 256) != 0) {
            z4 = ba9Var.i;
        }
        ba9Var.getClass();
        iy5Var.getClass();
        i1rVar.getClass();
        return new ba9(iy5Var, z5, z6, z7, z8, i1rVar, z9, z10, z4);
    }

    @Override // defpackage.ea9
    public final iy5 a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ba9)) {
            return false;
        }
        ba9 ba9Var = (ba9) obj;
        return this.a == ba9Var.a && this.b == ba9Var.b && this.c == ba9Var.c && this.d == ba9Var.d && this.e == ba9Var.e && this.f == ba9Var.f && this.g == ba9Var.g && this.h == ba9Var.h && this.i == ba9Var.i;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.i) + jg3.b(jg3.b((this.f.hashCode() + jg3.b(jg3.b(jg3.b(jg3.b(this.a.hashCode() * 31, 31, this.b), 31, this.c), 31, this.d), 31, this.e)) * 31, 31, this.g), 31, this.h);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Connected(connectableDevice=");
        sb.append(this.a);
        sb.append(", canUploadActivities=");
        sb.append(this.b);
        sb.append(", canSendCourses=");
        cy3.r(", autoSendDownloads=", ", hasAccess=", sb, this.c, this.d);
        sb.append(this.e);
        sb.append(", premiumBadge=");
        sb.append(this.f);
        sb.append(", showDisconnectDialog=");
        cy3.r(", showAutoSendInfoDialog=", ", isPermissionUpdating=", sb, this.g, this.h);
        return u.m(")", sb, this.i);
    }
}
