package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class mhd extends y73 {
    public final /* synthetic */ byte g;
    public final Object h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ mhd(xo5 xo5Var, Object obj, byte b) {
        super(xo5Var);
        this.g = b;
        this.h = obj;
    }

    @Override // defpackage.xhx
    public final void g(Object obj) {
        switch (this.g) {
            case 0:
                if (!l(obj)) {
                    this.c.request(1L);
                }
                break;
            default:
                if (!this.e) {
                    int i = this.f;
                    xo5 xo5Var = this.b;
                    if (i != 0) {
                        xo5Var.g(null);
                    } else {
                        try {
                            Object objApply = ((x3e) this.h).apply(obj);
                            cn1.d0(objApply, "The mapper function returned a null value.");
                            xo5Var.g(objApply);
                        } catch (Throwable th) {
                            b(th);
                        }
                    }
                    break;
                }
                break;
        }
    }

    @Override // defpackage.xo5
    public final boolean l(Object obj) {
        byte b = this.g;
        xo5 xo5Var = this.b;
        Object obj2 = this.h;
        switch (b) {
            case 0:
                if (!this.e) {
                    if (this.f != 0) {
                        return xo5Var.l(null);
                    }
                    try {
                        if (((nyq) obj2).test(obj) && xo5Var.l(obj)) {
                            return true;
                        }
                    } catch (Throwable th) {
                        b(th);
                        return true;
                    }
                }
                return false;
            default:
                if (this.e) {
                    return false;
                }
                try {
                    Object objApply = ((x3e) obj2).apply(obj);
                    cn1.d0(objApply, "The mapper function returned a null value.");
                    return xo5Var.l(objApply);
                } catch (Throwable th2) {
                    b(th2);
                    return true;
                }
        }
    }

    @Override // defpackage.rcw
    public final Object poll() {
        byte b = this.g;
        Object obj = this.h;
        switch (b) {
            case 0:
                iur iurVar = this.d;
                nyq nyqVar = (nyq) obj;
                while (true) {
                    Object objPoll = iurVar.poll();
                    if (objPoll == null) {
                        return null;
                    }
                    if (nyqVar.test(objPoll)) {
                        return objPoll;
                    }
                    if (this.f == 2) {
                        iurVar.request(1L);
                    }
                }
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
    }
}
