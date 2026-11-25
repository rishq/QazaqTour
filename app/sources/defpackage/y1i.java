package defpackage;

import java.io.UnsupportedEncodingException;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class y1i extends AbstractList implements RandomAccess, c2i {
    public static final qc10 c = new qc10(new y1i());
    public final ArrayList b;

    public y1i(c2i c2iVar) {
        this.b = new ArrayList(c2iVar.size());
        addAll(c2iVar);
    }

    @Override // defpackage.c2i
    public final as3 Y(int i) {
        as3 pqiVar;
        ArrayList arrayList = this.b;
        Object obj = arrayList.get(i);
        if (obj instanceof as3) {
            pqiVar = (as3) obj;
        } else if (obj instanceof String) {
            try {
                pqiVar = new pqi(((String) obj).getBytes("UTF-8"));
            } catch (UnsupportedEncodingException e) {
                rbc.i("UTF-8 not supported?", e);
                return null;
            }
        } else {
            byte[] bArr = (byte[]) obj;
            int length = bArr.length;
            byte[] bArr2 = new byte[length];
            System.arraycopy(bArr, 0, bArr2, 0, length);
            pqiVar = new pqi(bArr2);
        }
        if (pqiVar != obj) {
            arrayList.set(i, pqiVar);
        }
        return pqiVar;
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i, Object obj) {
        this.b.add(i, (String) obj);
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final boolean addAll(int i, Collection collection) {
        if (collection instanceof c2i) {
            collection = ((c2i) collection).e();
        }
        boolean zAddAll = this.b.addAll(i, collection);
        ((AbstractList) this).modCount++;
        return zAddAll;
    }

    @Override // defpackage.c2i
    public final void b0(pqi pqiVar) {
        this.b.add(pqiVar);
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        this.b.clear();
        ((AbstractList) this).modCount++;
    }

    @Override // defpackage.c2i
    public final List e() {
        return Collections.unmodifiableList(this.b);
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i) {
        ArrayList arrayList = this.b;
        Object obj = arrayList.get(i);
        if (obj instanceof String) {
            return (String) obj;
        }
        if (obj instanceof as3) {
            as3 as3Var = (as3) obj;
            String strY = as3Var.y();
            if (as3Var.q()) {
                arrayList.set(i, strY);
            }
            return strY;
        }
        byte[] bArr = (byte[]) obj;
        String strB = ewg.b(bArr);
        if (ewg.a(bArr)) {
            arrayList.set(i, strB);
        }
        return strB;
    }

    @Override // defpackage.c2i
    public final qc10 j() {
        return new qc10(this);
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object remove(int i) {
        Object objRemove = this.b.remove(i);
        ((AbstractList) this).modCount++;
        if (objRemove instanceof String) {
            return (String) objRemove;
        }
        return objRemove instanceof as3 ? ((as3) objRemove).y() : ewg.b((byte[]) objRemove);
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i, Object obj) {
        Object obj2 = this.b.set(i, (String) obj);
        if (obj2 instanceof String) {
            return (String) obj2;
        }
        return obj2 instanceof as3 ? ((as3) obj2).y() : ewg.b((byte[]) obj2);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.b.size();
    }

    public y1i() {
        this.b = new ArrayList();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        return addAll(this.b.size(), collection);
    }
}
