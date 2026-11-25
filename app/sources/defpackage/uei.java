package defpackage;

import androidx.compose.runtime.snapshots.SnapshotStateList;
import java.util.AbstractList;
import java.util.ListIterator;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class uei implements ListIterator, efh {
    public int c;
    public int e;
    public final Object f;
    public final /* synthetic */ byte b = 1;
    public int d = -1;

    public uei(SnapshotStateList snapshotStateList, int i) {
        this.f = snapshotStateList;
        this.c = i - 1;
        this.e = cn3.X(snapshotStateList);
    }

    public void a() {
        if (((AbstractList) ((vei) this.f)).modCount == this.e) {
            return;
        }
        b31.c();
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        byte b = this.b;
        Object obj2 = this.f;
        switch (b) {
            case 0:
                a();
                vei veiVar = (vei) obj2;
                int i = this.c;
                this.c = i + 1;
                veiVar.add(i, obj);
                this.d = -1;
                this.e = ((AbstractList) veiVar).modCount;
                break;
            default:
                b();
                SnapshotStateList snapshotStateList = (SnapshotStateList) obj2;
                snapshotStateList.add(this.c + 1, obj);
                this.d = -1;
                this.c++;
                this.e = cn3.X(snapshotStateList);
                break;
        }
    }

    public void b() {
        if (cn3.X((SnapshotStateList) this.f) == this.e) {
            return;
        }
        b31.c();
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final boolean hasNext() {
        byte b = this.b;
        Object obj = this.f;
        switch (b) {
            case 0:
                return this.c < ((vei) obj).c;
            default:
                return this.c < ((SnapshotStateList) obj).size() - 1;
        }
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        switch (this.b) {
            case 0:
                return this.c > 0;
            default:
                return this.c >= 0;
        }
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        byte b = this.b;
        Object obj = this.f;
        switch (b) {
            case 0:
                a();
                int i = this.c;
                vei veiVar = (vei) obj;
                if (i >= veiVar.c) {
                    ea20.f();
                    return null;
                }
                this.c = i + 1;
                this.d = i;
                return veiVar.b[i];
            default:
                b();
                int i2 = this.c + 1;
                this.d = i2;
                SnapshotStateList snapshotStateList = (SnapshotStateList) obj;
                cn3.x0(i2, snapshotStateList.size());
                Object obj2 = snapshotStateList.get(i2);
                this.c = i2;
                return obj2;
        }
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        switch (this.b) {
            case 0:
                return this.c;
            default:
                return this.c + 1;
        }
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        byte b = this.b;
        Object obj = this.f;
        switch (b) {
            case 0:
                a();
                int i = this.c;
                if (i <= 0) {
                    ea20.f();
                    return null;
                }
                int i2 = i - 1;
                this.c = i2;
                this.d = i2;
                return ((vei) obj).b[i2];
            default:
                b();
                SnapshotStateList snapshotStateList = (SnapshotStateList) obj;
                cn3.x0(this.c, snapshotStateList.size());
                int i3 = this.c;
                this.d = i3;
                Object obj2 = snapshotStateList.get(i3);
                this.c--;
                return obj2;
        }
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        switch (this.b) {
            case 0:
                return this.c - 1;
            default:
                return this.c;
        }
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final void remove() {
        byte b = this.b;
        Object obj = this.f;
        switch (b) {
            case 0:
                vei veiVar = (vei) obj;
                a();
                int i = this.d;
                if (i == -1) {
                    k530.f("Call next() or previous() before removing element from the iterator.");
                } else {
                    veiVar.f(i);
                    this.c = this.d;
                    this.d = -1;
                    this.e = ((AbstractList) veiVar).modCount;
                }
                break;
            default:
                b();
                SnapshotStateList snapshotStateList = (SnapshotStateList) obj;
                snapshotStateList.remove(this.d);
                this.c--;
                this.d = -1;
                this.e = cn3.X(snapshotStateList);
                break;
        }
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        byte b = this.b;
        Object obj2 = this.f;
        switch (b) {
            case 0:
                a();
                int i = this.d;
                if (i == -1) {
                    k530.f("Call next() or previous() before replacing element from the iterator.");
                } else {
                    ((vei) obj2).set(i, obj);
                }
                break;
            default:
                SnapshotStateList snapshotStateList = (SnapshotStateList) obj2;
                b();
                int i2 = this.d;
                if (i2 < 0) {
                    k530.f("Cannot call set before the first call to next() or previous() or immediately after a call to add() or remove()");
                } else {
                    snapshotStateList.set(i2, obj);
                    this.e = cn3.X(snapshotStateList);
                }
                break;
        }
    }

    public uei(vei veiVar, int i) {
        this.f = veiVar;
        this.c = i;
        this.e = ((AbstractList) veiVar).modCount;
    }
}
