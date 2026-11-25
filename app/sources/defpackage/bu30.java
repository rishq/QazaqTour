package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class bu30 extends yv30 {
    public final transient yv30 d;

    public bu30(yv30 yv30Var) {
        this.d = yv30Var;
    }

    @Override // defpackage.yv30, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return this.d.contains(obj);
    }

    @Override // java.util.List
    public final Object get(int i) {
        yv30 yv30Var = this.d;
        rp40.d(i, yv30Var.size());
        return yv30Var.get((yv30Var.size() - 1) - i);
    }

    @Override // defpackage.yv30, java.util.List
    public final int indexOf(Object obj) {
        yv30 yv30Var = this.d;
        int iLastIndexOf = yv30Var.lastIndexOf(obj);
        if (iLastIndexOf >= 0) {
            return (yv30Var.size() - 1) - iLastIndexOf;
        }
        return -1;
    }

    @Override // defpackage.yv30, java.util.List
    public final int lastIndexOf(Object obj) {
        yv30 yv30Var = this.d;
        int iIndexOf = yv30Var.indexOf(obj);
        if (iIndexOf >= 0) {
            return (yv30Var.size() - 1) - iIndexOf;
        }
        return -1;
    }

    @Override // defpackage.yv30
    public final yv30 n() {
        return this.d;
    }

    @Override // defpackage.yv30, java.util.List
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public final yv30 subList(int i, int i2) {
        yv30 yv30Var = this.d;
        rp40.f(i, i2, yv30Var.size());
        return yv30Var.subList(yv30Var.size() - i2, yv30Var.size() - i).n();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.d.size();
    }
}
