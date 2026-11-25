package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class r2o extends pbt {
    public final usk b;
    public final long c;

    public r2o(usk uskVar, long j) {
        this.b = uskVar;
        this.c = j;
    }

    @Override // defpackage.pbt
    public final long contentLength() {
        return this.c;
    }

    @Override // defpackage.pbt
    public final usk contentType() {
        return this.b;
    }
}
