package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class cef {
    public final String a;
    public final bef b;
    public final boolean c;
    public final int d;
    public final int e;

    public cef(String str, bef befVar, boolean z, int i, int i2) {
        this.a = str;
        this.b = befVar;
        this.c = z;
        this.d = i;
        this.e = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cef)) {
            return false;
        }
        cef cefVar = (cef) obj;
        return this.a.equals(cefVar.a) && this.b.equals(cefVar.b) && this.c == cefVar.c && this.d == cefVar.d && this.e == cefVar.e;
    }

    public final int hashCode() {
        return Integer.hashCode(this.e) + d6e.a(this.d, jg3.b((this.b.hashCode() + (this.a.hashCode() * 31)) * 31, 31, this.c), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("LocationWithGuides(displayName=");
        sb.append(this.a);
        sb.append(", locationAttributes=");
        sb.append(this.b);
        sb.append(", isDefaultLocation=");
        sb.append(this.c);
        sb.append(", resultCount=");
        sb.append(this.d);
        sb.append(", guideCount=");
        return d6e.q(sb, ")", this.e);
    }
}
