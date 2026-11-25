package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class ehw {
    public static final ehw c = new ehw(6, 4.0f, 4);
    public static final ehw d = new ehw(8, 0.0f, 6);
    public static final ehw e = new ehw(10, 6.0f, 4);
    public final byte a;
    public final float b;

    /* JADX WARN: Multi-variable type inference failed */
    public ehw(int i, float f, int i2) {
        f = (i2 & 2) != 0 ? 5.0f : f;
        this.a = i;
        this.b = f;
        if (f != 0.0f) {
            return;
        }
        wg3.l(u.i("mass=", f, " must be != 0"));
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ehw)) {
            return false;
        }
        ehw ehwVar = (ehw) obj;
        return this.a == ehwVar.a && Float.compare(this.b, ehwVar.b) == 0 && Float.compare(0.2f, 0.2f) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(0.2f) + h18.b(Integer.hashCode(this.a) * 31, this.b, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Size(sizeInDp=");
        sb.append((int) this.a);
        sb.append(", mass=");
        return cy3.g(this.b, ", massVariance=0.2)", sb);
    }
}
