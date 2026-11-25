package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class m80 {
    public final i80 a;
    public final l80 b;

    public m80(i80 i80Var, l80 l80Var) {
        this.a = i80Var;
        this.b = l80Var;
    }

    public static m80 a(m80 m80Var, l80 l80Var) {
        i80 i80Var = m80Var.a;
        m80Var.getClass();
        return new m80(i80Var, l80Var);
    }

    public final i80 b() {
        return this.a;
    }

    public final l80 c() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m80)) {
            return false;
        }
        m80 m80Var = (m80) obj;
        return this.a.equals(m80Var.a) && this.b.equals(m80Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "TrailStats(activityStats=" + this.a + ", geoStats=" + this.b + ")";
    }
}
