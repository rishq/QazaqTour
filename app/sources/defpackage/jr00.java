package defpackage;

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class jr00 implements Iterator, efh {
    public final ArrayList b = new ArrayList();
    public Iterator c;

    public jr00(lk20 lk20Var) {
        this.c = lk20Var;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.c.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        Object next = this.c.next();
        View view = (View) next;
        ViewGroup viewGroup = view instanceof ViewGroup ? (ViewGroup) view : null;
        lk20 lk20Var = viewGroup != null ? new lk20(viewGroup) : null;
        ArrayList arrayList = this.b;
        if (lk20Var != null && lk20Var.hasNext()) {
            arrayList.add(this.c);
            this.c = lk20Var;
            return next;
        }
        while (!this.c.hasNext() && !arrayList.isEmpty()) {
            this.c = (Iterator) CollectionsKt.d0(arrayList);
            oz4.C(arrayList);
        }
        return next;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
