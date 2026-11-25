package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class ssg implements usg {
    public final /* synthetic */ byte a = 2;
    public String b;
    public String c;

    public ssg(vi4 vi4Var, String str, Object[] objArr) {
        vi4Var.getClass();
        this.b = vi4Var.m();
        this.c = String.format(str, objArr);
    }

    @Override // defpackage.usg
    public osg toInstant() {
        throw new qsg(this.b + " when parsing an Instant from \"" + fos.T(64, this.c) + '\"');
    }

    public String toString() {
        switch (this.a) {
            case 2:
                return "<" + this.b + ">: " + this.c;
            default:
                return super.toString();
        }
    }

    public ssg(d7n d7nVar) {
        this.b = d7nVar.a;
        this.c = d7nVar.b;
    }

    public /* synthetic */ ssg() {
    }

    public ssg(String str, String str2) {
        this.b = str;
        this.c = str2;
    }
}
