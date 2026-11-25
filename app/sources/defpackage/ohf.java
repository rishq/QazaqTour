package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class ohf implements ewq {
    public final zy b;
    public final g2o c;
    public long d = 0;

    public ohf(zy zyVar, g2o g2oVar) {
        this.b = zyVar;
        this.c = g2oVar;
    }

    @Override // defpackage.ewq
    public final long b(qug qugVar, long j, huh huhVar, long j2) {
        long jA = this.c.a();
        if ((9223372034707292159L & jA) == 9205357640488583168L) {
            jA = this.d;
        }
        this.d = jA;
        return mug.d(mug.d(qugVar.f(), szr.P(jA)), this.b.a(j2, 0L, huhVar));
    }
}
