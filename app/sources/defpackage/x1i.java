package defpackage;

import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class x1i extends h5 implements b2i, RandomAccess {
    public final List c;

    static {
        new x1i();
    }

    public x1i() {
        super(false);
        this.c = Collections.EMPTY_LIST;
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i, Object obj) {
        d();
        this.c.add(i, (String) obj);
        ((AbstractList) this).modCount++;
    }

    @Override // defpackage.h5, java.util.AbstractList, java.util.List
    public final boolean addAll(int i, Collection collection) {
        d();
        if (collection instanceof b2i) {
            collection = ((b2i) collection).e();
        }
        boolean zAddAll = this.c.addAll(i, collection);
        ((AbstractList) this).modCount++;
        return zAddAll;
    }

    @Override // defpackage.h5, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        d();
        this.c.clear();
        ((AbstractList) this).modCount++;
    }

    @Override // defpackage.b2i
    public final List e() {
        return Collections.unmodifiableList(this.c);
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i) {
        List list = this.c;
        Object obj = list.get(i);
        if (obj instanceof String) {
            return (String) obj;
        }
        if (!(obj instanceof xr3)) {
            byte[] bArr = (byte[]) obj;
            String str = new String(bArr, dwg.a);
            if (ma20.a.h(bArr, 0, bArr.length)) {
                list.set(i, str);
            }
            return str;
        }
        xr3 xr3Var = (xr3) obj;
        String str2 = xr3Var.size() == 0 ? "" : new String(xr3Var.c, xr3Var.l(), xr3Var.size(), dwg.a);
        int iL = xr3Var.l();
        if (ma20.a.h(xr3Var.c, iL, xr3Var.size() + iL)) {
            list.set(i, str2);
        }
        return str2;
    }

    @Override // defpackage.b2i
    public final b2i j() {
        return this.b ? new pc10(this) : this;
    }

    @Override // defpackage.b2i
    public final void l0(xr3 xr3Var) {
        d();
        this.c.add(xr3Var);
        ((AbstractList) this).modCount++;
    }

    @Override // defpackage.awg
    public final awg o(int i) {
        List list = this.c;
        if (i < list.size()) {
            qfu.e();
            return null;
        }
        ArrayList arrayList = new ArrayList(i);
        arrayList.addAll(list);
        return new x1i(arrayList);
    }

    @Override // defpackage.h5, java.util.AbstractList, java.util.List
    public final Object remove(int i) {
        d();
        Object objRemove = this.c.remove(i);
        ((AbstractList) this).modCount++;
        if (objRemove instanceof String) {
            return (String) objRemove;
        }
        if (!(objRemove instanceof xr3)) {
            return new String((byte[]) objRemove, dwg.a);
        }
        xr3 xr3Var = (xr3) objRemove;
        return xr3Var.size() == 0 ? "" : new String(xr3Var.c, xr3Var.l(), xr3Var.size(), dwg.a);
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i, Object obj) {
        d();
        Object obj2 = this.c.set(i, (String) obj);
        if (obj2 instanceof String) {
            return (String) obj2;
        }
        if (!(obj2 instanceof xr3)) {
            return new String((byte[]) obj2, dwg.a);
        }
        xr3 xr3Var = (xr3) obj2;
        return xr3Var.size() == 0 ? "" : new String(xr3Var.c, xr3Var.l(), xr3Var.size(), dwg.a);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.c.size();
    }

    @Override // defpackage.b2i
    public final Object w(int i) {
        return this.c.get(i);
    }

    public x1i(ArrayList arrayList) {
        super(true);
        this.c = arrayList;
    }

    public x1i(int i) {
        this(new ArrayList(i));
    }

    @Override // defpackage.h5, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        return addAll(this.c.size(), collection);
    }
}
