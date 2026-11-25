package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class hj3 {
    public final ofy a;

    public hj3(ofy ofyVar) {
        ofyVar.getClass();
        this.a = ofyVar;
    }

    public final gj3 a(String str) {
        try {
            return sm30.v(str);
        } catch (Exception e) {
            tfj.k(this.a.a(), "BoundsFactory", "Error parsing park or distance away bounds from JSON", e, null, null, 24);
            return null;
        }
    }
}
