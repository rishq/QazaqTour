package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class gy20 {
    public final fy20 a;
    public final dy20 b;
    public final dy20 c;

    public gy20(fy20 fy20Var, dy20 dy20Var, dy20 dy20Var2) {
        this.a = fy20Var;
        this.b = dy20Var;
        this.c = dy20Var2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof gy20)) {
            return false;
        }
        gy20 gy20Var = (gy20) obj;
        return this.a.equals(gy20Var.a) && this.b.equals(gy20Var.b) && this.c.equals(gy20Var.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "WeatherConditions(terrain=" + this.a + ", wind=" + this.b + ", uv=" + this.c + ")";
    }
}
