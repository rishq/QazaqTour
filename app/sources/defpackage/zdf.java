package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class zdf {
    public final long a;
    public final String b;
    public final String c;
    public final kcf d;

    public zdf(long j, String str, String str2, kcf kcfVar) {
        this.a = j;
        this.b = str;
        this.c = str2;
        this.d = kcfVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zdf)) {
            return false;
        }
        zdf zdfVar = (zdf) obj;
        return u9f.a(this.a, zdfVar.a) && this.b.equals(zdfVar.b) && this.c.equals(zdfVar.c) && this.d.equals(zdfVar.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + fbu.a(fbu.a(Long.hashCode(this.a) * 31, 31, this.b), 31, this.c);
    }

    public final String toString() {
        String strB = u9f.b(this.a);
        String strB2 = d6e.B("BaseGuidePhotoUrl(value=", this.c, ")");
        StringBuilder sbW = rr4.w("FeatureGuide(id=", strB, ", title=", this.b, ", basePhotoUrl=");
        sbW.append(strB2);
        sbW.append(", themeColors=");
        sbW.append(this.d);
        sbW.append(")");
        return sbW.toString();
    }
}
