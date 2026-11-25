package defpackage;

import android.os.Handler;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class g4f extends AbstractList {
    public static final AtomicInteger f = new AtomicInteger();
    public Handler b;
    public final ArrayList d;
    public final String c = String.valueOf(f.incrementAndGet());
    public final ArrayList e = new ArrayList();

    public g4f(e4f... e4fVarArr) {
        List listAsList = Arrays.asList(e4fVarArr);
        listAsList.getClass();
        this.d = new ArrayList(listAsList);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        e4f e4fVar = (e4f) obj;
        e4fVar.getClass();
        return this.d.add(e4fVar);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        this.d.clear();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ boolean contains(Object obj) {
        if (obj == null ? true : obj instanceof e4f) {
            return super.contains((e4f) obj);
        }
        return false;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i) {
        return (e4f) this.d.get(i);
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ int indexOf(Object obj) {
        if (obj == null ? true : obj instanceof e4f) {
            return super.indexOf((e4f) obj);
        }
        return -1;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ int lastIndexOf(Object obj) {
        if (obj == null ? true : obj instanceof e4f) {
            return super.lastIndexOf((e4f) obj);
        }
        return -1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ boolean remove(Object obj) {
        if (obj == null ? true : obj instanceof e4f) {
            return super.remove((e4f) obj);
        }
        return false;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i, Object obj) {
        e4f e4fVar = (e4f) obj;
        e4fVar.getClass();
        return (e4f) this.d.set(i, e4fVar);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.d.size();
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i, Object obj) {
        e4f e4fVar = (e4f) obj;
        e4fVar.getClass();
        this.d.add(i, e4fVar);
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object remove(int i) {
        return (e4f) this.d.remove(i);
    }

    public g4f(Collection collection) {
        this.d = new ArrayList(collection);
    }
}
