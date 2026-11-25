package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class wbo implements v9g {
    public final mpd b;

    public wbo(mpd mpdVar) {
        this.b = mpdVar;
    }

    @Override // defpackage.v9g
    public final String generateSpanId() {
        String strGenerateSpanId = ((v9g) this.b.c).generateSpanId();
        strGenerateSpanId.getClass();
        return ta20.W(ta20.Q(strGenerateSpanId));
    }

    @Override // defpackage.v9g
    public final String generateTraceId() {
        String strGenerateTraceId = ((v9g) this.b.c).generateTraceId();
        strGenerateTraceId.getClass();
        return ta20.W(ta20.Q(strGenerateTraceId));
    }
}
