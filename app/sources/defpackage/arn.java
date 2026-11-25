package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class arn {
    public final ofy a;

    public arn(ofy ofyVar) {
        ofyVar.getClass();
        this.a = ofyVar;
    }

    public final void a(boolean z) {
        ofy ofyVar = this.a;
        tfj.i(ofyVar.a(), "ObservationPerformanceLogger", d6e.p("Shutter end. isOnline: ", z), null, 12);
        ofyVar.c(zqn.ShutterFlow);
    }
}
