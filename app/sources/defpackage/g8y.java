package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class g8y {
    public final boolean a;
    public final int b;
    public final int c;

    public g8y(boolean z, int i, int i2) {
        this.a = z;
        this.b = i;
        this.c = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g8y)) {
            return false;
        }
        g8y g8yVar = (g8y) obj;
        return this.a == g8yVar.a && this.b == g8yVar.b && this.c == g8yVar.c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.c) + d6e.a(this.b, Boolean.hashCode(this.a) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TagalongSnackbarViewState(isVisible=");
        sb.append(this.a);
        sb.append(", drawableResId=");
        sb.append(this.b);
        sb.append(", stringResId=");
        return d6e.q(sb, ")", this.c);
    }
}
