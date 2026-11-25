package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class m5q implements l5q {
    public final qq20 a;

    public m5q(qq20 qq20Var) {
        this.a = qq20Var;
        qq20Var.name();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof m5q) && this.a == ((m5q) obj).a;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "CueSheetButtonTapped(destination=" + this.a + ")";
    }
}
