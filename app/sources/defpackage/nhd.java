package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class nhd extends a83 implements xo5 {
    public final nyq g;

    public nhd(xhx xhxVar, nyq nyqVar) {
        super(xhxVar);
        this.g = nyqVar;
    }

    @Override // defpackage.xhx
    public final void g(Object obj) {
        if (l(obj)) {
            return;
        }
        this.c.request(1L);
    }

    @Override // defpackage.xo5
    public final boolean l(Object obj) {
        if (this.e) {
            return false;
        }
        int i = this.f;
        xhx xhxVar = this.b;
        if (i != 0) {
            xhxVar.g(null);
            return true;
        }
        try {
            boolean zTest = this.g.test(obj);
            if (zTest) {
                xhxVar.g(obj);
            }
            return zTest;
        } catch (Throwable th) {
            b(th);
            return true;
        }
    }

    @Override // defpackage.rcw
    public final Object poll() {
        iur iurVar = this.d;
        while (true) {
            Object objPoll = iurVar.poll();
            if (objPoll == null) {
                return null;
            }
            if (this.g.test(objPoll)) {
                return objPoll;
            }
            if (this.f == 2) {
                iurVar.request(1L);
            }
        }
    }
}
