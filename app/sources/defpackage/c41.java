package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class c41 {
    public final int a;
    public final long b;
    public final int c;
    public final int d;
    public final int e;
    public final Object f;

    public c41(int i, ufd ufdVar, long j, int i2, int i3, int i4) {
        this.a = i;
        this.f = ufdVar;
        this.b = j;
        this.c = i2;
        this.d = i3;
        this.e = i4;
    }

    public int a() {
        return this.a;
    }

    public int b() {
        return this.d;
    }

    public int c() {
        return this.c;
    }

    public civ d() {
        return (civ) this.f;
    }

    public int e() {
        return this.e;
    }

    public long f() {
        return this.b;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x003d  */
    public ofd g(qop qopVar, boolean z, int i, int i2, int i3, int i4) {
        ofd ofdVar;
        znk znkVar;
        gug gugVar;
        jdq jdqVar;
        if (qopVar.c) {
            ufd ufdVar = (ufd) this.f;
            int i5 = tfd.a[ufdVar.a.ordinal()];
            boolean z2 = true;
            if (i5 == 1 || i5 == 2) {
                ofdVar = null;
            } else {
                if (i5 != 3 && i5 != 4) {
                    k530.a();
                    return null;
                }
                if (z) {
                    znkVar = ufdVar.b;
                    gugVar = ufdVar.f;
                    jdqVar = ufdVar.c;
                } else {
                    znkVar = (i < -1 || i2 < 0) ? null : ufdVar.d;
                    gugVar = ufdVar.g;
                    jdqVar = ufdVar.e;
                }
                if (znkVar == null) {
                    ofdVar = null;
                } else {
                    gugVar.getClass();
                    ofdVar = new ofd(znkVar, jdqVar, gugVar.a);
                }
            }
            if (ofdVar != null) {
                if (i < 0 || (i4 != 0 && (i3 - ((int) (ofdVar.c >> 32)) < 0 || i4 >= this.a))) {
                    z2 = false;
                }
                ofdVar.d = z2;
                return ofdVar;
            }
        }
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x005e, code lost:
    
        if ((((int) (r26 >> 32)) - ((int) (r8 >> 32))) < 0) goto L24;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public defpackage.qop h(boolean r24, int r25, long r26, defpackage.gug r28, int r29, int r30, int r31, boolean r32, boolean r33) {
        /*
            Method dump skipped, instruction units count: 258
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.c41.h(boolean, int, long, gug, int, int, int, boolean, boolean):qop");
    }

    public c41(civ civVar, int i, int i2, int i3, int i4, long j) {
        this.f = civVar;
        this.a = i;
        this.c = i2;
        this.d = i3;
        this.e = i4;
        this.b = j;
    }
}
