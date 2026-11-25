package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class xhn extends z73 {
    public final /* synthetic */ byte g;
    public final Object h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ xhn(mzn mznVar, Object obj, byte b) {
        super(mznVar);
        this.g = b;
        this.h = obj;
    }

    @Override // defpackage.mzn
    public final void g(Object obj) {
        byte b = this.g;
        Object obj2 = this.h;
        mzn mznVar = this.b;
        switch (b) {
            case 0:
                if (this.f != 0) {
                    mznVar.g(null);
                } else {
                    try {
                        if (((nyq) obj2).test(obj)) {
                            mznVar.g(obj);
                        }
                    } catch (Throwable th) {
                        hvo.K(th);
                        this.c.dispose();
                        onError(th);
                        return;
                    }
                }
                break;
            default:
                if (!this.e) {
                    if (this.f != 0) {
                        mznVar.g(null);
                    } else {
                        try {
                            Object objApply = ((x3e) obj2).apply(obj);
                            cn1.d0(objApply, "The mapper function returned a null value.");
                            mznVar.g(objApply);
                        } catch (Throwable th2) {
                            hvo.K(th2);
                            this.c.dispose();
                            onError(th2);
                        }
                    }
                    break;
                }
                break;
        }
    }

    @Override // defpackage.rcw
    public final Object poll() {
        Object objPoll;
        byte b = this.g;
        Object obj = this.h;
        switch (b) {
            case 0:
                break;
            default:
                Object objPoll2 = this.d.poll();
                if (objPoll2 == null) {
                    return null;
                }
                Object objApply = ((x3e) obj).apply(objPoll2);
                cn1.d0(objApply, "The mapper function returned a null value.");
                return objApply;
        }
        do {
            objPoll = this.d.poll();
            if (objPoll != null) {
            }
            return objPoll;
        } while (!((nyq) obj).test(objPoll));
        return objPoll;
    }
}
