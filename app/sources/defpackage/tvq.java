package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class tvq extends svq {
    public final Object d;

    public tvq(int i) {
        super(i);
        this.d = new Object();
    }

    @Override // defpackage.svq, defpackage.rvq
    public final boolean a(Object obj) {
        boolean zA;
        obj.getClass();
        synchronized (this.d) {
            zA = super.a(obj);
        }
        return zA;
    }

    @Override // defpackage.svq, defpackage.rvq
    public final Object acquire() {
        Object objAcquire;
        synchronized (this.d) {
            objAcquire = super.acquire();
        }
        return objAcquire;
    }
}
