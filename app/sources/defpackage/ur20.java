package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ur20 implements wr20 {
    public final or20 a;
    public final tr20 b;
    public final String c;
    public final boolean d;
    public final boolean e;
    public final boolean f;

    public ur20(or20 or20Var, tr20 tr20Var) {
        or20Var.getClass();
        this.a = or20Var;
        this.b = tr20Var;
        this.c = String.valueOf(tr20Var.f);
        boolean z = false;
        boolean z2 = tr20Var.b.length() > 40;
        this.d = z2;
        boolean z3 = tr20Var.d != null;
        this.e = z3;
        if (!z2 && z3) {
            z = true;
        }
        this.f = z;
    }

    public static ur20 a(ur20 ur20Var, tr20 tr20Var) {
        or20 or20Var = ur20Var.a;
        or20Var.getClass();
        return new ur20(or20Var, tr20Var);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ur20)) {
            return false;
        }
        ur20 ur20Var = (ur20) obj;
        return this.a == ur20Var.a && this.b.equals(ur20Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "Editing(editorMode=" + this.a + ", waypoint=" + this.b + ")";
    }
}
