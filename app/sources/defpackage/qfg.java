package defpackage;

import java.util.Iterator;
import java.util.ListIterator;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class qfg extends sfg {
    public final transient int d;
    public final transient int e;
    public final /* synthetic */ sfg f;

    public qfg(sfg sfgVar, int i, int i2) {
        this.f = sfgVar;
        this.d = i;
        this.e = i2;
    }

    @Override // defpackage.sfg, java.util.List
    /* JADX INFO: renamed from: C */
    public final sfg subList(int i, int i2) {
        ln1.D(i, i2, this.e);
        int i3 = this.d;
        return this.f.subList(i + i3, i2 + i3);
    }

    @Override // java.util.List
    public final Object get(int i) {
        ln1.z(i, this.e);
        return this.f.get(i + this.d);
    }

    @Override // defpackage.sfg, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        return listIterator(0);
    }

    @Override // defpackage.jfg
    public final Object[] k() {
        return this.f.k();
    }

    @Override // defpackage.jfg
    public final int l() {
        return this.f.n() + this.d + this.e;
    }

    @Override // defpackage.sfg, java.util.List
    public final ListIterator listIterator() {
        return listIterator(0);
    }

    @Override // defpackage.jfg
    public final int n() {
        return this.f.n() + this.d;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.e;
    }

    @Override // defpackage.sfg, defpackage.jfg
    public Object writeReplace() {
        return super.writeReplace();
    }

    @Override // defpackage.sfg, java.util.List
    public final /* bridge */ /* synthetic */ ListIterator listIterator(int i) {
        return listIterator(i);
    }
}
