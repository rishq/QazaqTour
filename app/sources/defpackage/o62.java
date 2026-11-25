package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class o62 extends n7l implements suh {
    public float p;
    public boolean q;

    @Override // defpackage.suh
    public final int A0(ckj ckjVar, znk znkVar, int i) {
        return i != Integer.MAX_VALUE ? Math.round(i / this.p) : znkVar.B(i);
    }

    @Override // defpackage.suh
    public final int G(ckj ckjVar, znk znkVar, int i) {
        return i != Integer.MAX_VALUE ? Math.round(i / this.p) : znkVar.c(i);
    }

    @Override // defpackage.suh
    public final int O(ckj ckjVar, znk znkVar, int i) {
        return i != Integer.MAX_VALUE ? Math.round(i * this.p) : znkVar.G(i);
    }

    /* JADX WARN: Code duplicated, block: B:52:0x00bf  */
    @Override // defpackage.suh
    public final nok c(ook ookVar, znk znkVar, long j) {
        long jC1;
        if (this.q) {
            jC1 = c1(j, true);
            if (uug.a(jC1, 0L)) {
                jC1 = d1(j, true);
                if (uug.a(jC1, 0L)) {
                    jC1 = e1(j, true);
                    if (uug.a(jC1, 0L)) {
                        jC1 = f1(j, true);
                        if (uug.a(jC1, 0L)) {
                            jC1 = c1(j, false);
                            if (uug.a(jC1, 0L)) {
                                jC1 = d1(j, false);
                                if (uug.a(jC1, 0L)) {
                                    jC1 = e1(j, false);
                                    if (uug.a(jC1, 0L)) {
                                        jC1 = f1(j, false);
                                        if (uug.a(jC1, 0L)) {
                                            jC1 = 0;
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        } else {
            jC1 = d1(j, true);
            if (uug.a(jC1, 0L)) {
                jC1 = c1(j, true);
                if (uug.a(jC1, 0L)) {
                    jC1 = f1(j, true);
                    if (uug.a(jC1, 0L)) {
                        jC1 = e1(j, true);
                        if (uug.a(jC1, 0L)) {
                            jC1 = d1(j, false);
                            if (uug.a(jC1, 0L)) {
                                jC1 = c1(j, false);
                                if (uug.a(jC1, 0L)) {
                                    jC1 = f1(j, false);
                                    if (uug.a(jC1, 0L)) {
                                        jC1 = e1(j, false);
                                        if (uug.a(jC1, 0L)) {
                                            jC1 = 0;
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        if (!uug.a(jC1, 0L)) {
            int i = (int) (jC1 >> 32);
            int i2 = (int) (4294967295L & jC1);
            if (!((i >= 0) & (i2 >= 0))) {
                img.a("width and height must be >= 0");
            }
            j = e96.h(i, i, i2, i2);
        }
        jdq jdqVarS = znkVar.S(j);
        return ook.w0(ookVar, jdqVarS.b, jdqVarS.c, new n62(jdqVarS, (byte) 0));
    }

    public final long c1(long j, boolean z) {
        int iRound;
        int iG = b96.g(j);
        if (iG == Integer.MAX_VALUE || (iRound = Math.round(iG * this.p)) <= 0) {
            return 0L;
        }
        if (!z || jq6.I(iRound, iG, j)) {
            return (((long) iRound) << 32) | (((long) iG) & 4294967295L);
        }
        return 0L;
    }

    public final long d1(long j, boolean z) {
        int iRound;
        int iH = b96.h(j);
        if (iH == Integer.MAX_VALUE || (iRound = Math.round(iH / this.p)) <= 0) {
            return 0L;
        }
        if (!z || jq6.I(iH, iRound, j)) {
            return (((long) iH) << 32) | (((long) iRound) & 4294967295L);
        }
        return 0L;
    }

    public final long e1(long j, boolean z) {
        int i = b96.i(j);
        int iRound = Math.round(i * this.p);
        if (iRound <= 0) {
            return 0L;
        }
        if (!z || jq6.I(iRound, i, j)) {
            return (((long) iRound) << 32) | (((long) i) & 4294967295L);
        }
        return 0L;
    }

    public final long f1(long j, boolean z) {
        int iJ = b96.j(j);
        int iRound = Math.round(iJ / this.p);
        if (iRound <= 0) {
            return 0L;
        }
        if (!z || jq6.I(iJ, iRound, j)) {
            return (((long) iJ) << 32) | (((long) iRound) & 4294967295L);
        }
        return 0L;
    }

    @Override // defpackage.suh
    public final int g(ckj ckjVar, znk znkVar, int i) {
        return i != Integer.MAX_VALUE ? Math.round(i * this.p) : znkVar.M(i);
    }
}
