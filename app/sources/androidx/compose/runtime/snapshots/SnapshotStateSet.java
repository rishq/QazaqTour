package androidx.compose.runtime.snapshots;

import android.os.Parcel;
import android.os.Parcelable;
import defpackage.c3q;
import defpackage.cqw;
import defpackage.d3q;
import defpackage.k530;
import defpackage.k6x;
import defpackage.keh;
import defpackage.n6x;
import defpackage.pfh;
import defpackage.r6x;
import defpackage.s6x;
import defpackage.vbh;
import defpackage.wpw;
import java.util.Collection;
import java.util.Iterator;
import java.util.RandomAccess;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010#\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u00022\u00020\u00032\b\u0012\u0004\u0012\u00028\u00000\u00042\u00060\u0005j\u0002`\u0006¨\u0006\u0007"}, d2 = {"Landroidx/compose/runtime/snapshots/SnapshotStateSet;", "T", "Landroid/os/Parcelable;", "Lk6x;", "", "Ljava/util/RandomAccess;", "Lkotlin/collections/RandomAccess;", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SnapshotStateSet<T> implements Parcelable, k6x, Set<T>, RandomAccess, pfh {
    public static final Parcelable.Creator<SnapshotStateSet<Object>> CREATOR = new a();
    public s6x b;

    public SnapshotStateSet() {
        c3q c3qVar = c3q.f;
        s6x s6xVar = new s6x(cqw.h().g(), c3qVar);
        if (cqw.b.f() != null) {
            s6xVar.b = new s6x(1L, c3qVar);
        }
        this.b = s6xVar;
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean add(Object obj) {
        int i;
        c3q c3qVar;
        wpw wpwVarH;
        boolean zT;
        do {
            synchronized (keh.f) {
                s6x s6xVar = (s6x) cqw.f(this.b);
                i = s6xVar.d;
                c3qVar = s6xVar.c;
                Unit unit = Unit.a;
            }
            c3qVar.getClass();
            c3q c3qVarF = c3qVar.f(obj);
            if (c3qVarF.equals(c3qVar)) {
                return false;
            }
            s6x s6xVar2 = this.b;
            synchronized (cqw.c) {
                wpwVarH = cqw.h();
                zT = keh.t((s6x) cqw.w(s6xVar2, this, wpwVarH), i, c3qVarF);
            }
            cqw.l(wpwVarH, this);
        } while (!zT);
        return true;
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean addAll(Collection collection) {
        int i;
        c3q c3qVar;
        wpw wpwVarH;
        boolean zT;
        do {
            synchronized (keh.f) {
                s6x s6xVar = (s6x) cqw.f(this.b);
                i = s6xVar.d;
                c3qVar = s6xVar.c;
                Unit unit = Unit.a;
            }
            c3qVar.getClass();
            d3q d3qVar = new d3q(c3qVar);
            d3qVar.addAll(collection);
            c3q c3qVarF = d3qVar.f();
            if (c3qVarF.equals(c3qVar)) {
                return false;
            }
            s6x s6xVar2 = this.b;
            synchronized (cqw.c) {
                wpwVarH = cqw.h();
                zT = keh.t((s6x) cqw.w(s6xVar2, this, wpwVarH), i, c3qVarF);
            }
            cqw.l(wpwVarH, this);
        } while (!zT);
        return true;
    }

    @Override // java.util.Set, java.util.Collection
    public final void clear() {
        wpw wpwVarH;
        s6x s6xVar = this.b;
        synchronized (cqw.c) {
            wpwVarH = cqw.h();
            s6x s6xVar2 = (s6x) cqw.w(s6xVar, this, wpwVarH);
            synchronized (keh.f) {
                s6xVar2.c = c3q.f;
                s6xVar2.d++;
            }
        }
        cqw.l(wpwVarH, this);
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean contains(Object obj) {
        return keh.a0(this).c.contains(obj);
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean containsAll(Collection collection) {
        return keh.a0(this).c.containsAll(collection);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean isEmpty() {
        return keh.a0(this).c.isEmpty();
    }

    @Override // java.util.Set, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return new r6x(this, ((s6x) cqw.s(this.b, this)).c.iterator());
    }

    @Override // defpackage.k6x
    public final void k(n6x n6xVar) {
        n6xVar.b = this.b;
        this.b = (s6x) n6xVar;
    }

    @Override // defpackage.k6x
    public final n6x l() {
        return this.b;
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean remove(Object obj) {
        int i;
        c3q c3qVar;
        wpw wpwVarH;
        boolean zT;
        do {
            synchronized (keh.f) {
                s6x s6xVar = (s6x) cqw.f(this.b);
                i = s6xVar.d;
                c3qVar = s6xVar.c;
                Unit unit = Unit.a;
            }
            c3qVar.getClass();
            c3q c3qVarK = c3qVar.k(obj);
            if (c3qVarK.equals(c3qVar)) {
                return false;
            }
            s6x s6xVar2 = this.b;
            synchronized (cqw.c) {
                wpwVarH = cqw.h();
                zT = keh.t((s6x) cqw.w(s6xVar2, this, wpwVarH), i, c3qVarK);
            }
            cqw.l(wpwVarH, this);
        } while (!zT);
        return true;
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean removeAll(Collection collection) {
        int i;
        c3q c3qVar;
        wpw wpwVarH;
        boolean zT;
        do {
            synchronized (keh.f) {
                s6x s6xVar = (s6x) cqw.f(this.b);
                i = s6xVar.d;
                c3qVar = s6xVar.c;
                Unit unit = Unit.a;
            }
            c3qVar.getClass();
            d3q d3qVar = new d3q(c3qVar);
            d3qVar.removeAll(collection);
            c3q c3qVarF = d3qVar.f();
            if (c3qVarF.equals(c3qVar)) {
                return false;
            }
            s6x s6xVar2 = this.b;
            synchronized (cqw.c) {
                wpwVarH = cqw.h();
                zT = keh.t((s6x) cqw.w(s6xVar2, this, wpwVarH), i, c3qVarF);
            }
            cqw.l(wpwVarH, this);
        } while (!zT);
        return true;
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean retainAll(Collection collection) {
        int i;
        c3q c3qVar;
        boolean zRetainAll;
        wpw wpwVarH;
        boolean zT;
        do {
            synchronized (keh.f) {
                s6x s6xVar = (s6x) cqw.f(this.b);
                i = s6xVar.d;
                c3qVar = s6xVar.c;
                Unit unit = Unit.a;
            }
            if (c3qVar == null) {
                k530.f("No set to mutate");
                return false;
            }
            d3q d3qVar = new d3q(c3qVar);
            zRetainAll = d3qVar.retainAll(CollectionsKt.Q0(collection));
            c3q c3qVarF = d3qVar.f();
            if (c3qVarF.equals(c3qVar)) {
                break;
            }
            s6x s6xVar2 = this.b;
            synchronized (cqw.c) {
                wpwVarH = cqw.h();
                zT = keh.t((s6x) cqw.w(s6xVar2, this, wpwVarH), i, c3qVarF);
            }
            cqw.l(wpwVarH, this);
        } while (!zT);
        return zRetainAll;
    }

    @Override // java.util.Set, java.util.Collection
    public final int size() {
        return keh.a0(this).c.size();
    }

    @Override // java.util.Set, java.util.Collection
    public final Object[] toArray() {
        return vbh.f0(this);
    }

    public final String toString() {
        return "SnapshotStateSet(value=" + ((s6x) cqw.f(this.b)).c + ")@" + hashCode();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        c3q c3qVar = keh.a0(this).c;
        parcel.writeInt(size());
        Iterator it = c3qVar.iterator();
        if (it.hasNext()) {
            parcel.writeValue(it.next());
        }
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000\u0013\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000*\u0001\u0000\b\n\u0018\u00002\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00020\u0001¨\u0006\u0004"}, d2 = {"androidx/compose/runtime/snapshots/SnapshotStateSet$a", "Landroid/os/Parcelable$ClassLoaderCreator;", "Landroidx/compose/runtime/snapshots/SnapshotStateSet;", "", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a implements Parcelable.ClassLoaderCreator<SnapshotStateSet<Object>> {
        public static SnapshotStateSet a(Parcel parcel, ClassLoader classLoader) {
            SnapshotStateSet snapshotStateSet = new SnapshotStateSet();
            if (classLoader == null) {
                classLoader = SnapshotStateSet.class.getClassLoader();
            }
            int i = parcel.readInt();
            for (int i2 = 0; i2 < i; i2++) {
                snapshotStateSet.add(parcel.readValue(classLoader));
            }
            return snapshotStateSet;
        }

        @Override // android.os.Parcelable.Creator
        public final Object createFromParcel(Parcel parcel) {
            return a(parcel, null);
        }

        @Override // android.os.Parcelable.Creator
        public final Object[] newArray(int i) {
            return new SnapshotStateSet[i];
        }

        @Override // android.os.Parcelable.ClassLoaderCreator
        public final /* bridge */ /* synthetic */ SnapshotStateSet<Object> createFromParcel(Parcel parcel, ClassLoader classLoader) {
            return a(parcel, classLoader);
        }
    }

    @Override // java.util.Set, java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        return vbh.g0(this, objArr);
    }
}
