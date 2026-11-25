package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class zil {
    public final bpy a;
    public final bpy b;
    public final bpy c;
    public final x8g d;

    public zil(bpy bpyVar, bpy bpyVar2, bpy bpyVar3, x8g x8gVar) {
        this.a = bpyVar;
        this.b = bpyVar2;
        this.c = bpyVar3;
        this.d = x8gVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zil)) {
            return false;
        }
        zil zilVar = (zil) obj;
        return this.a.equals(zilVar.a) && this.b.equals(zilVar.b) && this.c.equals(zilVar.c) && this.d.equals(zilVar.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + d6e.a(this.c.a, d6e.a(this.b.a, Integer.hashCode(this.a.a) * 31, 31), 31);
    }

    public final String toString() {
        return "RequestWarmUpDialog(title=" + this.a + ", subtitle=" + this.b + ", primaryButton=" + this.c + ", icon=" + this.d + ")";
    }
}
