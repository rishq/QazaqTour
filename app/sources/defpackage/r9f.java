package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class r9f {
    public final List a;
    public final kcf b;
    public final String c;
    public final List d;
    public final boolean e;
    public final String f;

    public r9f(List list, kcf kcfVar, String str, List list2, boolean z, String str2) {
        this.a = list;
        this.b = kcfVar;
        this.c = str;
        this.d = list2;
        this.e = z;
        this.f = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r9f)) {
            return false;
        }
        r9f r9fVar = (r9f) obj;
        return this.a.equals(r9fVar.a) && this.b.equals(r9fVar.b) && this.c.equals(r9fVar.c) && this.d.equals(r9fVar.d) && this.e == r9fVar.e && this.f.equals(r9fVar.f);
    }

    public final int hashCode() {
        return this.f.hashCode() + jg3.b(fbu.b(fbu.a((this.b.hashCode() + (this.a.hashCode() * 31)) * 31, 31, this.c), 31, this.d), 31, this.e);
    }

    public final String toString() {
        String strK = nw4.K(this.c);
        StringBuilder sb = new StringBuilder("GuideContents(sections=");
        sb.append(this.a);
        sb.append(", themeInfo=");
        sb.append(this.b);
        sb.append(", coverImageUrl=");
        yjx.w(sb, strK, ", trails=", this.d, ", isMetric=");
        sb.append(this.e);
        sb.append(", shareUrl=");
        sb.append(this.f);
        sb.append(")");
        return sb.toString();
    }
}
