package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class ivi {
    public final wvh a;
    public final ofy b;

    public ivi(wvh wvhVar, ofy ofyVar) {
        wvhVar.getClass();
        ofyVar.getClass();
        this.a = wvhVar;
        this.b = ofyVar;
    }

    public final void a() {
        tfj.b(this.b.a(), "LiveShareSendMissedData", "Canceling pending live share data retries", null, 12);
        ((y830) this.a.get()).a("LiveShareSendMissedDataWorker");
    }
}
