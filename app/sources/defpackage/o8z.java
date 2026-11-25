package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class o8z {
    public final c9e a;
    public final float b;
    public final int c;

    public o8z(c9e c9eVar, float f, int i) {
        this.a = c9eVar;
        this.b = f;
        this.c = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o8z)) {
            return false;
        }
        o8z o8zVar = (o8z) obj;
        return this.a.equals(o8zVar.a) && Float.compare(this.b, o8zVar.b) == 0 && this.c == o8zVar.c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.c) + h18.b(this.a.hashCode() * 31, this.b, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TourPhoto(photo=");
        sb.append(this.a);
        sb.append(", distanceToMeters=");
        sb.append(this.b);
        sb.append(", graphStartIndex=");
        return d6e.q(sb, ")", this.c);
    }
}
