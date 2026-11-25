package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class fqf extends gqf {
    public final cpy a;
    public final cpy b;
    public final String c;
    public final String d;
    public final String e;
    public final String f;

    public fqf(cpy cpyVar, cpy cpyVar2, String str, String str2, String str3, String str4) {
        str.getClass();
        str2.getClass();
        this.a = cpyVar;
        this.b = cpyVar2;
        this.c = str;
        this.d = str2;
        this.e = str3;
        this.f = str4;
    }

    @Override // defpackage.gqf
    public final cpy a() {
        return this.a;
    }

    @Override // defpackage.gqf
    public final cpy b() {
        return this.b;
    }

    @Override // defpackage.gqf
    public final String c() {
        return this.e;
    }

    @Override // defpackage.gqf
    public final String d() {
        return this.c;
    }

    @Override // defpackage.gqf
    public final String e() {
        return this.d;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x004d  */
    public final boolean equals(Object obj) {
        boolean zEquals;
        if (this != obj) {
            if (obj instanceof fqf) {
                fqf fqfVar = (fqf) obj;
                if (this.a.equals(fqfVar.a) && this.b.equals(fqfVar.b) && Intrinsics.f(this.c, fqfVar.c) && Intrinsics.f(this.d, fqfVar.d) && this.e.equals(fqfVar.e)) {
                    String str = fqfVar.f;
                    String str2 = this.f;
                    if (str2 == null) {
                        if (str == null) {
                            zEquals = true;
                        } else {
                            zEquals = false;
                        }
                    } else if (str == null) {
                        zEquals = false;
                    } else {
                        zEquals = str2.equals(str);
                    }
                    if (!zEquals) {
                    }
                }
            }
            return false;
        }
        return true;
    }

    @Override // defpackage.gqf
    public final String f() {
        return this.f;
    }

    public final int hashCode() {
        int iA = fbu.a(fbu.a(fbu.a(rr4.b(this.b, this.a.hashCode() * 31, 31), 31, this.c), 31, this.d), 31, this.e);
        String str = this.f;
        return iA + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        String str = this.f;
        String strA = str == null ? "null" : t9e.a(str);
        StringBuilder sb = new StringBuilder("Trail(name=");
        sb.append(this.a);
        sb.append(", nameShortened=");
        sb.append(this.b);
        sb.append(", photoUrl=");
        rr4.B(sb, this.c, ", photoUrlThumbnail=", this.d, ", photoCursor=");
        return rr4.r(sb, this.e, ", sectionAnalytics=", strA, ")");
    }
}
