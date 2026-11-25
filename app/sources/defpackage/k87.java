package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class k87 implements n87 {
    public final bpy a;
    public final bpy b;
    public final bpy c;

    public k87(bpy bpyVar) {
        this.a = bpyVar;
        this.b = bpyVar;
        this.c = bpyVar;
        zfx.a.getClass();
        mx8 mx8Var = mx8.a;
    }

    @Override // defpackage.n87
    public final cpy a() {
        return this.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof k87) && this.a.equals(((k87) obj).a);
    }

    @Override // defpackage.n87
    public final x8g getIcon() {
        return dx8.t;
    }

    @Override // defpackage.n87
    public final cpy getText() {
        return this.b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.a.a);
    }

    public final String toString() {
        return "CustomizeRoute(editRouteText=" + this.a + ")";
    }
}
