package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class wgo implements ewq {
    public final long b;

    public wgo(long j) {
        this.b = j;
    }

    @Override // defpackage.ewq
    public final long b(qug qugVar, long j, huh huhVar, long j2) {
        qugVar.getClass();
        huhVar.getClass();
        long j3 = this.b;
        return (((long) ((((int) (j3 >> 32)) - ((int) (j2 >> 32))) / 2)) << 32) | (((long) (((int) (j3 & 4294967295L)) - ((int) (j2 & 4294967295L)))) & 4294967295L);
    }
}
