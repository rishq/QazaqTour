package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class i000 implements v100 {
    public final boolean a;
    public final float b;

    /* JADX WARN: Multi-variable type inference failed */
    public i000(int i, float f) {
        this.a = i;
        this.b = f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i000)) {
            return false;
        }
        i000 i000Var = (i000) obj;
        return this.a == i000Var.a && fp9.b(this.b, i000Var.b);
    }

    public final int hashCode() {
        return Float.hashCode(this.b) + (Integer.hashCode(this.a ? 1 : 0) * 31);
    }

    public final String toString() {
        return "Ad(index=" + (this.a ? 1 : 0) + ", bottomPadding=" + fp9.c(this.b) + ")";
    }

    public i000(int i) {
        this(i, 0.0f);
    }
}
