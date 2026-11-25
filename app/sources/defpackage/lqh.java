package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class lqh {
    public static final /* synthetic */ dgh[] c = {new khl(lqh.class, "lastMapTileDownloadTypeOrdinalPreference", "getLastMapTileDownloadTypeOrdinalPreference()I", 0)};
    public final ofy a;
    public final v0s b;

    public lqh(ozq ozqVar, ofy ofyVar) {
        ozqVar.getClass();
        ofyVar.getClass();
        this.a = ofyVar;
        this.b = ozqVar.c(kqh.b, Integer.valueOf(jqh.Unknown.ordinal()), kzq.Apply);
    }

    public final void a(jqh jqhVar) {
        jqhVar.getClass();
        tfj.i(this.a.a(), "LastMapTileDownloadTypePreferencesDelegate", "Setting last download type to " + jqhVar, null, 12);
        this.b.setValue(this, c[0], Integer.valueOf(jqhVar.ordinal()));
    }
}
