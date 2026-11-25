package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class w110 {
    public static final /* synthetic */ dgh[] d = {new khl(w110.class, "consumed", "getConsumed()Z", 0), new khl(w110.class, "pendingUpsell", "getPendingUpsell()Z", 0)};
    public final ozq a;
    public final v0s b;
    public final v0s c;

    public w110(ozq ozqVar) {
        ozqVar.getClass();
        this.a = ozqVar;
        Boolean bool = Boolean.FALSE;
        kzq kzqVar = kzq.Apply;
        this.b = ozqVar.c(u110.d, bool, kzqVar);
        this.c = ozqVar.c(v110.d, bool, kzqVar);
    }

    public final void a(boolean z) {
        this.b.setValue(this, d[0], Boolean.valueOf(z));
    }

    public final void b(boolean z) {
        this.c.setValue(this, d[1], Boolean.valueOf(z));
    }
}
