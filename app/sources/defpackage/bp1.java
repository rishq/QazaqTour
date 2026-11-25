package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class bp1 {
    public static final /* synthetic */ dgh[] b = {new khl(bp1.class, "isFirstAppSession", "isFirstAppSession()Z", 0)};
    public final v0s a;

    public bp1(ozq ozqVar) {
        ozqVar.getClass();
        this.a = ozqVar.c(ap1.b, Boolean.TRUE, kzq.Apply);
    }

    public final boolean a() {
        return ((Boolean) this.a.getValue(this, b[0])).booleanValue();
    }

    public final void b() {
        this.a.setValue(this, b[0], Boolean.FALSE);
    }
}
