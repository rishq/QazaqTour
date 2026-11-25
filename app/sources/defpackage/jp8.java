package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class jp8 {
    public static final /* synthetic */ dgh[] e = {new khl(jp8.class, "layerUidPreference", "getLayerUidPreference()Ljava/lang/String;", 0), new khl(jp8.class, "showV11MigrationDialogPreference", "getShowV11MigrationDialogPreference()Z", 0)};
    public final ozq a;
    public final jc3 b;
    public final v0s c;
    public final v0s d;

    public jp8(ozq ozqVar, jc3 jc3Var) {
        ozqVar.getClass();
        this.a = ozqVar;
        this.b = jc3Var;
        jzq jzqVar = new jzq();
        y50.Companion.getClass();
        String layerUid = y50.h.getLayerUid();
        kzq kzqVar = kzq.Apply;
        this.c = ozqVar.c(jzqVar, layerUid, kzqVar);
        this.d = ozqVar.c(ip8.b, Boolean.FALSE, kzqVar);
    }

    public final y50 a() {
        y50 y50VarA = this.b.a((String) this.c.getValue(this, e[0]));
        if (!y50VarA.isDownloadable()) {
            y50VarA = null;
        }
        if (y50VarA != null) {
            return y50VarA;
        }
        y50.Companion.getClass();
        return y50.h;
    }
}
