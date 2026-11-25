package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class jup implements nzr {
    public final ssw b;
    public final em3 c;
    public obv d;
    public int e;
    public boolean f;
    public long g;

    public jup(ssw sswVar) {
        this.b = sswVar;
        em3 buffer = sswVar.getBuffer();
        this.c = buffer;
        obv obvVar = buffer.b;
        this.d = obvVar;
        this.e = obvVar != null ? obvVar.b : -1;
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        this.f = true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x001e, code lost:
    
        if (r3 == r5.b) goto L15;
     */
    @Override // defpackage.nzr
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final long readAtMostTo(defpackage.em3 r12, long r13) {
        /*
            Method dump skipped, instruction units count: 201
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jup.readAtMostTo(em3, long):long");
    }
}
