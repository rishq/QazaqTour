package defpackage;

import androidx.compose.runtime.snapshots.SnapshotStateSet;
import java.util.Iterator;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class r6x implements Iterator, efh {
    public final SnapshotStateSet b;
    public final Iterator c;
    public Object d;
    public Object e;
    public int f;

    public r6x(SnapshotStateSet snapshotStateSet, Iterator it) {
        this.b = snapshotStateSet;
        this.c = it;
        this.f = ((s6x) cqw.f(snapshotStateSet.b)).d;
        this.d = this.e;
        this.e = it.hasNext() ? it.next() : null;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.e != null;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (((s6x) cqw.f(this.b.b)).d != this.f) {
            b31.c();
            return null;
        }
        this.d = this.e;
        Iterator it = this.c;
        this.e = it.hasNext() ? it.next() : null;
        Object obj = this.d;
        if (obj != null) {
            return obj;
        }
        ea20.q();
        return null;
    }

    @Override // java.util.Iterator
    public final void remove() {
        SnapshotStateSet snapshotStateSet = this.b;
        if (((s6x) cqw.f(snapshotStateSet.b)).d != this.f) {
            b31.c();
            return;
        }
        Object obj = this.d;
        if (obj == null) {
            ea20.q();
            return;
        }
        snapshotStateSet.remove(obj);
        this.d = null;
        Unit unit = Unit.a;
        this.f = ((s6x) cqw.f(snapshotStateSet.b)).d;
    }
}
