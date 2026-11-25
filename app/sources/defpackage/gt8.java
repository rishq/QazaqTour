package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class gt8 extends c83 {
    public final xhx b;
    public Object c;

    public gt8(xhx xhxVar) {
        this.b = xhxVar;
    }

    public final void b(Object obj) {
        int i = get();
        do {
            xhx xhxVar = this.b;
            if (i == 8) {
                this.c = obj;
                lazySet(16);
                xhxVar.g(obj);
                if (get() != 4) {
                    xhxVar.a();
                    return;
                }
                return;
            }
            if ((i & (-3)) != 0) {
                return;
            }
            if (i == 2) {
                lazySet(3);
                xhxVar.g(obj);
                if (get() != 4) {
                    xhxVar.a();
                    return;
                }
                return;
            }
            this.c = obj;
            if (compareAndSet(0, 1)) {
                return;
            } else {
                i = get();
            }
        } while (i != 4);
        this.c = null;
    }

    @Override // defpackage.rcw
    public final void clear() {
        lazySet(32);
        this.c = null;
    }

    @Override // defpackage.rcw
    public final boolean isEmpty() {
        return get() != 16;
    }

    public void onSuccess(Object obj) {
        b(obj);
    }

    @Override // defpackage.rcw
    public final Object poll() {
        if (get() != 16) {
            return null;
        }
        lazySet(32);
        Object obj = this.c;
        this.c = null;
        return obj;
    }

    @Override // defpackage.bix
    public final void request(long j) {
        Object obj;
        if (zjx.validate(j)) {
            do {
                int i = get();
                if ((i & (-2)) != 0) {
                    return;
                }
                if (i == 1) {
                    if (!compareAndSet(1, 3) || (obj = this.c) == null) {
                        return;
                    }
                    this.c = null;
                    xhx xhxVar = this.b;
                    xhxVar.g(obj);
                    if (get() != 4) {
                        xhxVar.a();
                        return;
                    }
                    return;
                }
            } while (!compareAndSet(0, 2));
        }
    }

    @Override // defpackage.hur
    public final int requestFusion(int i) {
        lazySet(8);
        return 2;
    }
}
