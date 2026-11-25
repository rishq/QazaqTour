package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class hin extends g83 {
    public final mzn b;
    public final Object[] c;
    public int d;
    public boolean e;
    public volatile boolean f;

    public hin(mzn mznVar, Object[] objArr) {
        this.b = mznVar;
        this.c = objArr;
    }

    @Override // defpackage.rcw
    public final void clear() {
        this.d = this.c.length;
    }

    @Override // defpackage.cj9
    public final void dispose() {
        this.f = true;
    }

    @Override // defpackage.cj9
    public final boolean isDisposed() {
        return this.f;
    }

    @Override // defpackage.rcw
    public final boolean isEmpty() {
        return this.d == this.c.length;
    }

    @Override // defpackage.rcw
    public final Object poll() {
        int i = this.d;
        Object[] objArr = this.c;
        if (i == objArr.length) {
            return null;
        }
        this.d = i + 1;
        Object obj = objArr[i];
        cn1.d0(obj, "The array element is null");
        return obj;
    }

    @Override // defpackage.hur
    public final int requestFusion(int i) {
        this.e = true;
        return 1;
    }
}
