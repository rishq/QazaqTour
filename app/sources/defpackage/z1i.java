package defpackage;

import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class z1i extends g5 implements a2i, RandomAccess {
    public final ArrayList c;

    static {
        new z1i(10).b = false;
    }

    public z1i(int i) {
        this(new ArrayList(i));
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i, Object obj) {
        d();
        this.c.add(i, (String) obj);
        ((AbstractList) this).modCount++;
    }

    @Override // defpackage.g5, java.util.AbstractList, java.util.List
    public final boolean addAll(int i, Collection collection) {
        d();
        if (collection instanceof a2i) {
            collection = ((a2i) collection).e();
        }
        boolean zAddAll = this.c.addAll(i, collection);
        ((AbstractList) this).modCount++;
        return zAddAll;
    }

    @Override // defpackage.g5, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        d();
        this.c.clear();
        ((AbstractList) this).modCount++;
    }

    @Override // defpackage.a2i
    public final List e() {
        return Collections.unmodifiableList(this.c);
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i) {
        ArrayList arrayList = this.c;
        Object obj = arrayList.get(i);
        if (obj instanceof String) {
            return (String) obj;
        }
        if (!(obj instanceof wr3)) {
            byte[] bArr = (byte[]) obj;
            String str = new String(bArr, cwg.a);
            if (la20.a.N(bArr, 0, bArr.length)) {
                arrayList.set(i, str);
            }
            return str;
        }
        wr3 wr3Var = (wr3) obj;
        String str2 = wr3Var.size() == 0 ? "" : new String(wr3Var.c, wr3Var.l(), wr3Var.size(), cwg.a);
        int iL = wr3Var.l();
        if (la20.a.N(wr3Var.c, iL, wr3Var.size() + iL)) {
            arrayList.set(i, str2);
        }
        return str2;
    }

    @Override // defpackage.a2i
    public final a2i j() {
        return this.b ? new rc10(this) : this;
    }

    @Override // defpackage.zvg
    public final zvg o(int i) {
        ArrayList arrayList = this.c;
        if (i < arrayList.size()) {
            qfu.e();
            return null;
        }
        ArrayList arrayList2 = new ArrayList(i);
        arrayList2.addAll(arrayList);
        return new z1i(arrayList2);
    }

    @Override // defpackage.a2i
    public final void q0(wr3 wr3Var) {
        d();
        this.c.add(wr3Var);
        ((AbstractList) this).modCount++;
    }

    @Override // defpackage.g5, java.util.AbstractList, java.util.List
    public final Object remove(int i) {
        d();
        Object objRemove = this.c.remove(i);
        ((AbstractList) this).modCount++;
        if (objRemove instanceof String) {
            return (String) objRemove;
        }
        if (!(objRemove instanceof wr3)) {
            return new String((byte[]) objRemove, cwg.a);
        }
        wr3 wr3Var = (wr3) objRemove;
        return wr3Var.size() == 0 ? "" : new String(wr3Var.c, wr3Var.l(), wr3Var.size(), cwg.a);
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i, Object obj) {
        d();
        Object obj2 = this.c.set(i, (String) obj);
        if (obj2 instanceof String) {
            return (String) obj2;
        }
        if (!(obj2 instanceof wr3)) {
            return new String((byte[]) obj2, cwg.a);
        }
        wr3 wr3Var = (wr3) obj2;
        return wr3Var.size() == 0 ? "" : new String(wr3Var.c, wr3Var.l(), wr3Var.size(), cwg.a);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.c.size();
    }

    @Override // defpackage.a2i
    public final Object w(int i) {
        return this.c.get(i);
    }

    public z1i(ArrayList arrayList) {
        this.c = arrayList;
    }

    @Override // defpackage.g5, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        return addAll(this.c.size(), collection);
    }
}
