package defpackage;

import java.nio.charset.Charset;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class v050 extends l240 implements RandomAccess, k150 {
    public final List c;

    static {
        new v050();
    }

    public v050(int i) {
        ArrayList arrayList = new ArrayList(i);
        super(true);
        this.c = arrayList;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ void add(int i, Object obj) {
        d();
        this.c.add(i, (String) obj);
        ((AbstractList) this).modCount++;
    }

    @Override // defpackage.l240, java.util.AbstractList, java.util.List
    public final boolean addAll(int i, Collection collection) {
        d();
        if (collection instanceof k150) {
            collection = ((k150) collection).h();
        }
        boolean zAddAll = this.c.addAll(i, collection);
        ((AbstractList) this).modCount++;
        return zAddAll;
    }

    @Override // defpackage.k150
    public final k150 c() {
        return this.b ? new jn50(this) : this;
    }

    @Override // defpackage.l240, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        d();
        this.c.clear();
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public final String get(int i) {
        String str;
        List list = this.c;
        Object obj = list.get(i);
        if (obj instanceof String) {
            return (String) obj;
        }
        if (!(obj instanceof re40)) {
            byte[] bArr = (byte[]) obj;
            String str2 = new String(bArr, ly40.a);
            kmu kmuVar = sr50.a;
            int length = bArr.length;
            kmuVar.getClass();
            if (kmu.n(length, bArr)) {
                list.set(i, str2);
            }
            return str2;
        }
        re40 re40Var = (re40) obj;
        Charset charset = ly40.a;
        if (re40Var.k() == 0) {
            str = "";
        } else {
            rc40 rc40Var = (rc40) re40Var;
            str = new String(rc40Var.d, 0, rc40Var.k(), charset);
        }
        rc40 rc40Var2 = (rc40) re40Var;
        byte[] bArr2 = rc40Var2.d;
        int iK = rc40Var2.k();
        sr50.a.getClass();
        if (kmu.n(iK, bArr2)) {
            list.set(i, str);
        }
        return str;
    }

    @Override // defpackage.k150
    public final void f0(re40 re40Var) {
        d();
        this.c.add(re40Var);
        ((AbstractList) this).modCount++;
    }

    @Override // defpackage.k150
    public final Object g(int i) {
        return this.c.get(i);
    }

    @Override // defpackage.k150
    public final List h() {
        return Collections.unmodifiableList(this.c);
    }

    @Override // defpackage.ay40
    public final ay40 m(int i) {
        List list = this.c;
        if (i < list.size()) {
            qfu.e();
            return null;
        }
        ArrayList arrayList = new ArrayList(i);
        arrayList.addAll(list);
        return new v050(arrayList);
    }

    @Override // defpackage.l240, java.util.AbstractList, java.util.List
    public final Object remove(int i) {
        d();
        Object objRemove = this.c.remove(i);
        ((AbstractList) this).modCount++;
        if (objRemove instanceof String) {
            return (String) objRemove;
        }
        if (!(objRemove instanceof re40)) {
            return new String((byte[]) objRemove, ly40.a);
        }
        re40 re40Var = (re40) objRemove;
        Charset charset = ly40.a;
        if (re40Var.k() == 0) {
            return "";
        }
        rc40 rc40Var = (rc40) re40Var;
        return new String(rc40Var.d, 0, rc40Var.k(), charset);
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i, Object obj) {
        d();
        Object obj2 = this.c.set(i, (String) obj);
        if (obj2 instanceof String) {
            return (String) obj2;
        }
        if (!(obj2 instanceof re40)) {
            return new String((byte[]) obj2, ly40.a);
        }
        re40 re40Var = (re40) obj2;
        Charset charset = ly40.a;
        if (re40Var.k() == 0) {
            return "";
        }
        rc40 rc40Var = (rc40) re40Var;
        return new String(rc40Var.d, 0, rc40Var.k(), charset);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.c.size();
    }

    public v050(ArrayList arrayList) {
        super(true);
        this.c = arrayList;
    }

    public v050() {
        super(false);
        this.c = Collections.EMPTY_LIST;
    }

    @Override // defpackage.l240, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        return addAll(this.c.size(), collection);
    }
}
