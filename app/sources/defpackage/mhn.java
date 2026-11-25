package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class mhn extends z73 {
    public Object g;
    public boolean h;

    @Override // defpackage.mzn
    public final void g(Object obj) {
        if (this.e) {
            return;
        }
        int i = this.f;
        mzn mznVar = this.b;
        if (i != 0) {
            mznVar.g(obj);
            return;
        }
        try {
            if (this.h) {
                boolean zM = cn1.M(this.g, obj);
                this.g = obj;
                if (zM) {
                    return;
                }
            } else {
                this.h = true;
                this.g = obj;
            }
            mznVar.g(obj);
        } catch (Throwable th) {
            hvo.K(th);
            this.c.dispose();
            onError(th);
        }
    }

    @Override // defpackage.rcw
    public final Object poll() {
        while (true) {
            Object objPoll = this.d.poll();
            if (objPoll == null) {
                return null;
            }
            if (!this.h) {
                this.h = true;
                this.g = objPoll;
                return objPoll;
            }
            if (!cn1.M(this.g, objPoll)) {
                this.g = objPoll;
                return objPoll;
            }
            this.g = objPoll;
        }
    }
}
