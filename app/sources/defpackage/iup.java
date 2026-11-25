package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class iup implements tsw {
    public final ym3 b;
    public final fm3 c;
    public pbv d;
    public int e;
    public boolean f;
    public long g;

    public iup(ym3 ym3Var) {
        this.b = ym3Var;
        fm3 buffer = ym3Var.getBuffer();
        this.c = buffer;
        pbv pbvVar = buffer.b;
        this.d = pbvVar;
        this.e = pbvVar != null ? pbvVar.b : -1;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.f = true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x001e, code lost:
    
        if (r3 == r5.b) goto L15;
     */
    @Override // defpackage.tsw
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final long read(defpackage.fm3 r9, long r10) {
        /*
            r8 = this;
            r9.getClass()
            r0 = 0
            int r2 = (r10 > r0 ? 1 : (r10 == r0 ? 0 : -1))
            if (r2 < 0) goto L65
            boolean r3 = r8.f
            if (r3 != 0) goto L5f
            pbv r3 = r8.d
            fm3 r4 = r8.c
            if (r3 == 0) goto L27
            pbv r5 = r4.b
            if (r3 != r5) goto L21
            int r3 = r8.e
            r5.getClass()
            int r5 = r5.b
            if (r3 != r5) goto L21
            goto L27
        L21:
            java.lang.String r8 = "Peek source is invalid because upstream source was used"
            defpackage.k530.f(r8)
            return r0
        L27:
            if (r2 != 0) goto L2a
            return r0
        L2a:
            long r0 = r8.g
            r2 = 1
            long r0 = r0 + r2
            ym3 r2 = r8.b
            boolean r0 = r2.request(r0)
            if (r0 != 0) goto L3a
            r8 = -1
            return r8
        L3a:
            pbv r0 = r8.d
            if (r0 != 0) goto L48
            pbv r0 = r4.b
            if (r0 == 0) goto L48
            r8.d = r0
            int r0 = r0.b
            r8.e = r0
        L48:
            long r0 = r4.c
            long r2 = r8.g
            long r0 = r0 - r2
            long r6 = java.lang.Math.min(r10, r0)
            fm3 r2 = r8.c
            long r4 = r8.g
            r3 = r9
            r2.e(r3, r4, r6)
            long r9 = r8.g
            long r9 = r9 + r6
            r8.g = r9
            return r6
        L5f:
            java.lang.String r8 = "closed"
            defpackage.k530.f(r8)
            return r0
        L65:
            java.lang.String r8 = "byteCount < 0: "
            java.lang.String r8 = defpackage.d6e.i(r10, r8)
            defpackage.wg3.l(r8)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.iup.read(fm3, long):long");
    }

    @Override // defpackage.tsw
    public final evy timeout() {
        return this.b.timeout();
    }
}
