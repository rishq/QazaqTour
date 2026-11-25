package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class jn9 extends on9 {
    public final float a;
    public final long b;

    public jn9(long j, float f) {
        this.a = f;
        this.b = j;
    }

    public final float a() {
        return this.a;
    }

    public final long b() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof jn9)) {
            return false;
        }
        jn9 jn9Var = (jn9) obj;
        return Float.compare(this.a, jn9Var.a) == 0 && this.b == jn9Var.b;
    }

    public final int hashCode() {
        return Long.hashCode(this.b) + (Float.hashCode(this.a) * 31);
    }

    public final String toString() {
        return "InProgress(completedFraction=" + this.a + ", completedResourceSize=" + this.b + ")";
    }
}
