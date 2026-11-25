package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ikf {
    public final int a;
    public final int b;
    public final int c;

    public ikf(int i, int i2) {
        this.a = i;
        this.b = i2;
        int i3 = i - 1;
        this.c = (i3 < 0 ? 0 : i3) * i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ikf)) {
            return false;
        }
        ikf ikfVar = (ikf) obj;
        return this.a == ikfVar.a && this.b == ikfVar.b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + (Integer.hashCode(this.a) * 31);
    }

    public final String toString() {
        return fbu.e(this.a, this.b, "HeaderStatsLayoutState(lineCount=", ", itemHeightPx=", ")");
    }
}
