package defpackage;

import java.util.Collection;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class ygd extends a83 {
    public final /* synthetic */ byte g;
    public final Object h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ygd(xhx xhxVar, Object obj, byte b) {
        super(xhxVar);
        this.g = b;
        this.h = obj;
    }

    @Override // defpackage.a83, defpackage.xhx
    public void a() {
        switch (this.g) {
            case 0:
                if (!this.e) {
                    this.e = true;
                    ((Collection) this.h).clear();
                    this.b.a();
                }
                break;
            default:
                super.a();
                break;
        }
    }

    @Override // defpackage.a83, defpackage.rcw
    public void clear() {
        switch (this.g) {
            case 0:
                ((Collection) this.h).clear();
                super.clear();
                break;
            default:
                super.clear();
                break;
        }
    }

    @Override // defpackage.xhx
    public final void g(Object obj) {
        byte b = this.g;
        Object obj2 = this.h;
        xhx xhxVar = this.b;
        switch (b) {
            case 0:
                if (!this.e) {
                    if (this.f != 0) {
                        xhxVar.g(null);
                    } else {
                        try {
                            cn1.d0(obj, "The keySelector returned a null key");
                            if (!((Collection) obj2).add(obj)) {
                                this.c.request(1L);
                            } else {
                                xhxVar.g(obj);
                            }
                        } catch (Throwable th) {
                            b(th);
                            return;
                        }
                    }
                    break;
                }
                break;
            default:
                if (!this.e) {
                    if (this.f != 0) {
                        xhxVar.g(null);
                    } else {
                        try {
                            Object objApply = ((x3e) obj2).apply(obj);
                            cn1.d0(objApply, "The mapper function returned a null value.");
                            xhxVar.g(objApply);
                        } catch (Throwable th2) {
                            b(th2);
                        }
                    }
                    break;
                }
                break;
        }
    }

    @Override // defpackage.a83, defpackage.xhx
    public void onError(Throwable th) {
        switch (this.g) {
            case 0:
                if (!this.e) {
                    this.e = true;
                    ((Collection) this.h).clear();
                    this.b.onError(th);
                } else {
                    eo1.E(th);
                }
                break;
            default:
                super.onError(th);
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
        while (true) {
            objPoll = this.d.poll();
            if (objPoll != null && !((Collection) obj).add(objPoll)) {
                if (this.f == 2) {
                    this.c.request(1L);
                }
            }
        }
        return objPoll;
    }
}
