package androidx.compose.runtime.snapshots;

import android.os.Parcel;
import android.os.Parcelable;
import defpackage.a1f;
import defpackage.c5;
import defpackage.cn3;
import defpackage.cqw;
import defpackage.cs;
import defpackage.d5;
import defpackage.fgx;
import defpackage.fyq;
import defpackage.g3q;
import defpackage.g6x;
import defpackage.gfh;
import defpackage.ikw;
import defpackage.k6x;
import defpackage.n6x;
import defpackage.uei;
import defpackage.vbh;
import defpackage.wpw;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u00022\u00020\u00032\b\u0012\u0004\u0012\u00028\u00000\u00042\u00060\u0005j\u0002`\u0006¨\u0006\u0007"}, d2 = {"Landroidx/compose/runtime/snapshots/SnapshotStateList;", "T", "Landroid/os/Parcelable;", "Lk6x;", "", "Ljava/util/RandomAccess;", "Lkotlin/collections/RandomAccess;", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SnapshotStateList<T> implements Parcelable, k6x, List<T>, RandomAccess, gfh {
    public static final Parcelable.Creator<SnapshotStateList<Object>> CREATOR = new a();
    public g6x b;

    public SnapshotStateList(d5 d5Var) {
        wpw wpwVarH = cqw.h();
        g6x g6xVar = new g6x(wpwVarH.g(), d5Var);
        if (!(wpwVarH instanceof a1f)) {
            g6xVar.b = new g6x(1L, d5Var);
        }
        this.b = g6xVar;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean add(Object obj) {
        int iD;
        d5 d5VarC;
        wpw wpwVarH;
        boolean zW;
        do {
            synchronized (cn3.j) {
                g6x g6xVar = this.b;
                g6xVar.getClass();
                g6x g6xVar2 = (g6x) cqw.f(g6xVar);
                iD = g6xVar2.d();
                d5VarC = g6xVar2.c();
                Unit unit = Unit.a;
            }
            d5VarC.getClass();
            d5 d5VarK = d5VarC.k(obj);
            if (d5VarK.equals(d5VarC)) {
                return false;
            }
            g6x g6xVar3 = this.b;
            g6xVar3.getClass();
            synchronized (cqw.c) {
                wpwVarH = cqw.h();
                zW = cn3.w((g6x) cqw.w(g6xVar3, this, wpwVarH), iD, d5VarK, true);
            }
            cqw.l(wpwVarH, this);
        } while (!zW);
        return true;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean addAll(Collection collection) {
        int iD;
        d5 d5VarC;
        wpw wpwVarH;
        boolean zW;
        do {
            synchronized (cn3.j) {
                g6x g6xVar = this.b;
                g6xVar.getClass();
                g6x g6xVar2 = (g6x) cqw.f(g6xVar);
                iD = g6xVar2.d();
                d5VarC = g6xVar2.c();
                Unit unit = Unit.a;
            }
            d5VarC.getClass();
            d5 d5VarL = d5VarC.l(collection);
            if (Intrinsics.f(d5VarL, d5VarC)) {
                return false;
            }
            g6x g6xVar3 = this.b;
            g6xVar3.getClass();
            synchronized (cqw.c) {
                wpwVarH = cqw.h();
                zW = cn3.w((g6x) cqw.w(g6xVar3, this, wpwVarH), iD, d5VarL, true);
            }
            cqw.l(wpwVarH, this);
        } while (!zW);
        return true;
    }

    @Override // java.util.List, java.util.Collection
    public final void clear() {
        wpw wpwVarH;
        g6x g6xVar = this.b;
        g6xVar.getClass();
        synchronized (cqw.c) {
            wpwVarH = cqw.h();
            g6x g6xVar2 = (g6x) cqw.w(g6xVar, this, wpwVarH);
            synchronized (cn3.j) {
                g6xVar2.f(ikw.d);
                g6xVar2.g(g6xVar2.d() + 1);
                g6xVar2.h(g6xVar2.e() + 1);
            }
        }
        cqw.l(wpwVarH, this);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean contains(Object obj) {
        return cn3.W(this).c().contains(obj);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean containsAll(Collection collection) {
        return cn3.W(this).c().containsAll(collection);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // java.util.List
    public final Object get(int i) {
        return cn3.W(this).c().get(i);
    }

    @Override // java.util.List
    public final int indexOf(Object obj) {
        return cn3.W(this).c().indexOf(obj);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean isEmpty() {
        return cn3.W(this).c().isEmpty();
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return listIterator();
    }

    @Override // defpackage.k6x
    public final void k(n6x n6xVar) {
        n6xVar.b = this.b;
        this.b = (g6x) n6xVar;
    }

    @Override // defpackage.k6x
    public final n6x l() {
        return this.b;
    }

    @Override // java.util.List
    public final int lastIndexOf(Object obj) {
        return cn3.W(this).c().lastIndexOf(obj);
    }

    @Override // java.util.List
    public final ListIterator listIterator() {
        return new uei(this, 0);
    }

    public final void p(int i, int i2) {
        int iD;
        d5 d5VarC;
        wpw wpwVarH;
        boolean zW;
        do {
            synchronized (cn3.j) {
                g6x g6xVar = this.b;
                g6xVar.getClass();
                g6x g6xVar2 = (g6x) cqw.f(g6xVar);
                iD = g6xVar2.d();
                d5VarC = g6xVar2.c();
                Unit unit = Unit.a;
            }
            d5VarC.getClass();
            g3q g3qVarN = d5VarC.n();
            g3qVarN.subList(i, i2).clear();
            d5 d5VarK = g3qVarN.k();
            if (Intrinsics.f(d5VarK, d5VarC)) {
                return;
            }
            g6x g6xVar3 = this.b;
            g6xVar3.getClass();
            synchronized (cqw.c) {
                wpwVarH = cqw.h();
                zW = cn3.w((g6x) cqw.w(g6xVar3, this, wpwVarH), iD, d5VarK, true);
            }
            cqw.l(wpwVarH, this);
        } while (!zW);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean remove(Object obj) {
        int iD;
        d5 d5VarC;
        wpw wpwVarH;
        boolean zW;
        do {
            synchronized (cn3.j) {
                g6x g6xVar = this.b;
                g6xVar.getClass();
                g6x g6xVar2 = (g6x) cqw.f(g6xVar);
                iD = g6xVar2.d();
                d5VarC = g6xVar2.c();
                Unit unit = Unit.a;
            }
            d5VarC.getClass();
            int iIndexOf = d5VarC.indexOf(obj);
            d5 d5VarQ = iIndexOf != -1 ? d5VarC.q(iIndexOf) : d5VarC;
            if (d5VarQ.equals(d5VarC)) {
                return false;
            }
            g6x g6xVar3 = this.b;
            g6xVar3.getClass();
            synchronized (cqw.c) {
                wpwVarH = cqw.h();
                zW = cn3.w((g6x) cqw.w(g6xVar3, this, wpwVarH), iD, d5VarQ, true);
            }
            cqw.l(wpwVarH, this);
        } while (!zW);
        return true;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean removeAll(Collection collection) {
        int iD;
        d5 d5VarC;
        wpw wpwVarH;
        boolean zW;
        do {
            synchronized (cn3.j) {
                g6x g6xVar = this.b;
                g6xVar.getClass();
                g6x g6xVar2 = (g6x) cqw.f(g6xVar);
                iD = g6xVar2.d();
                d5VarC = g6xVar2.c();
                Unit unit = Unit.a;
            }
            d5VarC.getClass();
            d5 d5VarP = d5VarC.p(new c5(collection, (byte) 0));
            if (Intrinsics.f(d5VarP, d5VarC)) {
                return false;
            }
            g6x g6xVar3 = this.b;
            g6xVar3.getClass();
            synchronized (cqw.c) {
                wpwVarH = cqw.h();
                zW = cn3.w((g6x) cqw.w(g6xVar3, this, wpwVarH), iD, d5VarP, true);
            }
            cqw.l(wpwVarH, this);
        } while (!zW);
        return true;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean retainAll(Collection collection) {
        return cn3.l0(this, new c5(collection, (byte) 2));
    }

    @Override // java.util.List
    public final Object set(int i, Object obj) {
        int iD;
        d5 d5VarC;
        wpw wpwVarH;
        boolean zW;
        Object obj2 = get(i);
        do {
            synchronized (cn3.j) {
                g6x g6xVar = this.b;
                g6xVar.getClass();
                g6x g6xVar2 = (g6x) cqw.f(g6xVar);
                iD = g6xVar2.d();
                d5VarC = g6xVar2.c();
                Unit unit = Unit.a;
            }
            d5VarC.getClass();
            d5 d5VarR = d5VarC.r(i, obj);
            if (d5VarR.equals(d5VarC)) {
                break;
            }
            g6x g6xVar3 = this.b;
            g6xVar3.getClass();
            synchronized (cqw.c) {
                wpwVarH = cqw.h();
                zW = cn3.w((g6x) cqw.w(g6xVar3, this, wpwVarH), iD, d5VarR, false);
            }
            cqw.l(wpwVarH, this);
        } while (!zW);
        return obj2;
    }

    @Override // java.util.List, java.util.Collection
    public final int size() {
        return cn3.W(this).c().size();
    }

    @Override // java.util.List
    public final List subList(int i, int i2) {
        if (!(i >= 0 && i <= i2 && i2 <= size())) {
            fyq.a("fromIndex or toIndex are out of bounds");
        }
        return new fgx(this, i, i2);
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray() {
        return vbh.f0(this);
    }

    public final String toString() {
        g6x g6xVar = this.b;
        g6xVar.getClass();
        return "SnapshotStateList(value=" + ((g6x) cqw.f(g6xVar)).c() + ")@" + hashCode();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        d5 d5VarC = cn3.W(this).c();
        int size = d5VarC.size();
        parcel.writeInt(size);
        for (int i2 = 0; i2 < size; i2++) {
            parcel.writeValue(d5VarC.get(i2));
        }
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    /* JADX INFO: loaded from: classes2.dex */
    @Metadata(d1 = {"\u0000\u0013\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000*\u0001\u0000\b\n\u0018\u00002\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00020\u0001¨\u0006\u0004"}, d2 = {"androidx/compose/runtime/snapshots/SnapshotStateList$a", "Landroid/os/Parcelable$ClassLoaderCreator;", "Landroidx/compose/runtime/snapshots/SnapshotStateList;", "", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a implements Parcelable.ClassLoaderCreator<SnapshotStateList<Object>> {
        public static SnapshotStateList a(Parcel parcel, ClassLoader classLoader) {
            if (classLoader == null) {
                classLoader = a.class.getClassLoader();
            }
            int i = parcel.readInt();
            if (i == 0) {
                return new SnapshotStateList();
            }
            g3q g3qVarN = ikw.d.n();
            for (int i2 = 0; i2 < i; i2++) {
                g3qVarN.add(parcel.readValue(classLoader));
            }
            return new SnapshotStateList(g3qVarN.k());
        }

        @Override // android.os.Parcelable.Creator
        public final Object createFromParcel(Parcel parcel) {
            return a(parcel, null);
        }

        @Override // android.os.Parcelable.Creator
        public final Object[] newArray(int i) {
            return new SnapshotStateList[i];
        }

        @Override // android.os.Parcelable.ClassLoaderCreator
        public final /* bridge */ /* synthetic */ SnapshotStateList<Object> createFromParcel(Parcel parcel, ClassLoader classLoader) {
            return a(parcel, classLoader);
        }
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        return vbh.g0(this, objArr);
    }

    @Override // java.util.List
    public final ListIterator listIterator(int i) {
        return new uei(this, i);
    }

    public SnapshotStateList() {
        this(ikw.d);
    }

    @Override // java.util.List
    public final void add(int i, Object obj) {
        int iD;
        d5 d5VarC;
        wpw wpwVarH;
        boolean zW;
        do {
            synchronized (cn3.j) {
                g6x g6xVar = this.b;
                g6xVar.getClass();
                g6x g6xVar2 = (g6x) cqw.f(g6xVar);
                iD = g6xVar2.d();
                d5VarC = g6xVar2.c();
                Unit unit = Unit.a;
            }
            d5VarC.getClass();
            d5 d5VarF = d5VarC.f(i, obj);
            if (d5VarF.equals(d5VarC)) {
                return;
            }
            g6x g6xVar3 = this.b;
            g6xVar3.getClass();
            synchronized (cqw.c) {
                wpwVarH = cqw.h();
                zW = cn3.w((g6x) cqw.w(g6xVar3, this, wpwVarH), iD, d5VarF, true);
            }
            cqw.l(wpwVarH, this);
        } while (!zW);
    }

    @Override // java.util.List
    public final boolean addAll(int i, Collection collection) {
        return cn3.l0(this, new cs(i, (Object) collection, (byte) 11));
    }

    @Override // java.util.List
    public final Object remove(int i) {
        int iD;
        d5 d5VarC;
        wpw wpwVarH;
        boolean zW;
        Object obj = get(i);
        do {
            synchronized (cn3.j) {
                g6x g6xVar = this.b;
                g6xVar.getClass();
                g6x g6xVar2 = (g6x) cqw.f(g6xVar);
                iD = g6xVar2.d();
                d5VarC = g6xVar2.c();
                Unit unit = Unit.a;
            }
            d5VarC.getClass();
            d5 d5VarQ = d5VarC.q(i);
            if (d5VarQ.equals(d5VarC)) {
                break;
            }
            g6x g6xVar3 = this.b;
            g6xVar3.getClass();
            synchronized (cqw.c) {
                wpwVarH = cqw.h();
                zW = cn3.w((g6x) cqw.w(g6xVar3, this, wpwVarH), iD, d5VarQ, true);
            }
            cqw.l(wpwVarH, this);
        } while (!zW);
        return obj;
    }
}
