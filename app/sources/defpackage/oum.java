package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class oum {
    public final y60 a;
    public final s60 b;
    public final double c;

    public oum(y60 y60Var, s60 s60Var, double d) {
        this.a = y60Var;
        this.b = s60Var;
        this.c = d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof oum)) {
            return false;
        }
        oum oumVar = (oum) obj;
        return this.a.equals(oumVar.a) && this.b.equals(oumVar.b) && Double.compare(this.c, oumVar.c) == 0;
    }

    public final int hashCode() {
        return Double.hashCode(this.c) + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        String str = this.c + " kilometers";
        StringBuilder sb = new StringBuilder("NearbySuggestion(identity=");
        sb.append(this.a);
        sb.append(", basicInfo=");
        sb.append(this.b);
        sb.append(", distanceInKm=");
        return u.p(sb, str, ")");
    }
}
