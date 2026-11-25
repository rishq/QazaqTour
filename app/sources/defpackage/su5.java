package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class su5 implements wu5 {
    public final bpy a;
    public final bpy b;

    public su5(bpy bpyVar, bpy bpyVar2) {
        this.a = bpyVar;
        this.b = bpyVar2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof su5)) {
            return false;
        }
        su5 su5Var = (su5) obj;
        return this.a.equals(su5Var.a) && this.b.equals(su5Var.b);
    }

    @Override // defpackage.wu5
    public final cpy getText() {
        return this.b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b.a) + (Integer.hashCode(this.a.a) * 31);
    }

    public final String toString() {
        return "Blocked(popupAction=" + this.a + ", text=" + this.b + ")";
    }
}
