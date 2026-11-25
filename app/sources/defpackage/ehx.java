package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class ehx {
    public final jhx a;
    public pvh b;
    public final dhx c = new dhx(this, 2);
    public final dhx d = new dhx(this, 0);
    public final dhx e = new dhx(this, 1);

    public ehx(jhx jhxVar) {
        this.a = jhxVar;
    }

    public final pvh a() {
        pvh pvhVar = this.b;
        if (pvhVar != null) {
            return pvhVar;
        }
        k530.l("SubcomposeLayoutState is not attached to SubcomposeLayout");
        return null;
    }
}
