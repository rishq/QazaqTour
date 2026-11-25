package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class qjf {
    public final bpy a;
    public final bpy b;

    public qjf(bpy bpyVar, bpy bpyVar2) {
        this.a = bpyVar;
        this.b = bpyVar2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qjf)) {
            return false;
        }
        qjf qjfVar = (qjf) obj;
        return this.a.equals(qjfVar.a) && this.b.equals(qjfVar.b);
    }

    public final int hashCode() {
        return Integer.hashCode(this.b.a) + d6e.a(this.a.a, bx8.D.hashCode() * 31, 31);
    }

    public final String toString() {
        return "ToolbarIcon(iconSource=" + bx8.D + ", onClickLabel=" + this.a + ", contentDescription=" + this.b + ")";
    }
}
