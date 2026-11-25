package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class im10 implements xm10 {
    public final bpy a;
    public final tfg b;
    public final km10 c;

    public im10(bpy bpyVar, tfg tfgVar, km10 km10Var) {
        km10Var.getClass();
        this.a = bpyVar;
        this.b = tfgVar;
        this.c = km10Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof im10)) {
            return false;
        }
        im10 im10Var = (im10) obj;
        return this.a.equals(im10Var.a) && this.b.equals(im10Var.b) && this.c == im10Var.c;
    }

    public final int hashCode() {
        return this.c.hashCode() + fbu.b(Integer.hashCode(this.a.a) * 31, 31, this.b.b);
    }

    public final String toString() {
        return "AvatarStack(subtitleText=" + this.a + ", avatarStack=" + this.b + ", size=" + this.c + ")";
    }
}
