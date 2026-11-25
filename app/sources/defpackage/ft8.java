package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public class ft8 extends b83 {
    public final mzn b;
    public Object c;

    public ft8(mzn mznVar) {
        this.b = mznVar;
    }

    public final void b(Object obj) {
        int i = get();
        if ((i & 54) != 0) {
            return;
        }
        mzn mznVar = this.b;
        if (i == 8) {
            this.c = obj;
            lazySet(16);
            mznVar.g(null);
        } else {
            lazySet(2);
            mznVar.g(obj);
        }
        if (get() != 4) {
            mznVar.a();
        }
    }

    @Override // defpackage.rcw
    public final void clear() {
        lazySet(32);
        this.c = null;
    }

    @Override // defpackage.cj9
    public void dispose() {
        set(4);
        this.c = null;
    }

    @Override // defpackage.cj9
    public final boolean isDisposed() {
        return get() == 4;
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
        Object obj = this.c;
        this.c = null;
        lazySet(32);
        return obj;
    }

    @Override // defpackage.hur
    public final int requestFusion(int i) {
        lazySet(8);
        return 2;
    }
}
