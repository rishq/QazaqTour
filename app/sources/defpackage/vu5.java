package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class vu5 implements wu5 {
    public final bpy a;
    public final bpy b;

    public vu5(bpy bpyVar, bpy bpyVar2) {
        this.a = bpyVar;
        this.b = bpyVar2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vu5)) {
            return false;
        }
        vu5 vu5Var = (vu5) obj;
        return this.a.equals(vu5Var.a) && this.b.equals(vu5Var.b);
    }

    @Override // defpackage.wu5
    public final cpy getText() {
        return this.b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b.a) + (Integer.hashCode(this.a.a) * 31);
    }

    public final String toString() {
        return "Secondary(popupAction=" + this.a + ", text=" + this.b + ")";
    }
}
