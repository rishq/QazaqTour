package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class hz implements ewq {
    @Override // defpackage.ewq
    public final long b(qug qugVar, long j, huh huhVar, long j2) {
        ka3 ka3Var = jy9.c;
        long jA = ka3Var.a(0L, (((long) qugVar.g()) << 32) | (((long) qugVar.b()) & 4294967295L), huhVar);
        long jA2 = ka3Var.a(0L, j2, huhVar);
        long j3 = (((long) (-((int) (jA2 >> 32)))) << 32) | (((long) (-((int) (jA2 & 4294967295L)))) & 4294967295L);
        huh huhVar2 = huh.Ltr;
        return mug.d(mug.d(mug.d(qugVar.f(), jA), j3), ((long) 0) << 32);
    }
}
