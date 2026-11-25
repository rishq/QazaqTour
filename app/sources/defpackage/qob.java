package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class qob implements sob {
    public final int b;
    public final int c;

    public qob(int i, int i2) {
        this.b = i;
        this.c = i2;
    }

    public static qob a(int i, int i2) {
        return new qob(i, i2);
    }

    public final int b() {
        return this.c;
    }

    public final int c() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qob)) {
            return false;
        }
        qob qobVar = (qob) obj;
        return this.b == qobVar.b && this.c == qobVar.c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.c) + (Integer.hashCode(this.b) * 31);
    }

    public final String toString() {
        return fbu.e(this.b, this.c, "AreaPx(widthPx=", ", heightPx=", ")");
    }
}
