package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class foj extends yj {
    public final zj a;

    public foj(zj zjVar) {
        this.a = zjVar;
    }

    @Override // defpackage.yj
    public final void a(Object obj, pxm pxmVar) {
        ek ekVar = this.a.a;
        if (ekVar != null) {
            ekVar.a(obj, pxmVar);
        } else {
            k530.f("Launcher has not been initialized");
        }
    }
}
