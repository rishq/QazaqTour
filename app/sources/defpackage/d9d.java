package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class d9d implements e9d {
    public final float b;
    public final float c;
    public final float d;
    public final float e;

    public d9d(int i, float f, float f2) {
        this((i & 1) != 0 ? 0.0f : f, (i & 2) != 0 ? 0.0f : f2, 0.0f, 0.0f);
    }

    public static d9d a(d9d d9dVar, float f, float f2, int i) {
        float f3 = d9dVar.b;
        if ((i & 2) != 0) {
            f = d9dVar.c;
        }
        float f4 = d9dVar.d;
        if ((i & 8) != 0) {
            f2 = d9dVar.e;
        }
        d9dVar.getClass();
        return new d9d(f3, f, f4, f2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d9d)) {
            return false;
        }
        d9d d9dVar = (d9d) obj;
        return Float.compare(this.b, d9dVar.b) == 0 && Float.compare(this.c, d9dVar.c) == 0 && Float.compare(this.d, d9dVar.d) == 0 && Float.compare(this.e, d9dVar.e) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.e) + h18.b(h18.b(Float.hashCode(this.b) * 31, this.c, 31), this.d, 31);
    }

    public final String toString() {
        String strU = d3j.U(this.b);
        String strU2 = d3j.U(this.c);
        return rr4.r(rr4.w("Pixels(start=", strU, ", top=", strU2, ", end="), d3j.U(this.d), ", bottom=", d3j.U(this.e), ")");
    }

    public /* synthetic */ d9d(float f, float f2, float f3, float f4, int i) {
        this(f, f2, f3, f4);
    }

    public d9d(float f, float f2, float f3, float f4) {
        this.b = f;
        this.c = f2;
        this.d = f3;
        this.e = f4;
    }
}
