package defpackage;

import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class nl60 extends AbstractList {
    public static final ml60 d = ml60.b(nl60.class);
    public final ArrayList b;
    public final ll60 c;

    public nl60(ArrayList arrayList, ll60 ll60Var) {
        this.b = arrayList;
        this.c = ll60Var;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i) {
        ArrayList arrayList = this.b;
        if (arrayList.size() > i) {
            return arrayList.get(i);
        }
        ll60 ll60Var = this.c;
        if (ll60Var.hasNext()) {
            arrayList.add(ll60Var.next());
            return get(i);
        }
        ea20.f();
        return null;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        return new ua2(this, (byte) 1);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        ml60 ml60Var = d;
        ml60Var.a("potentially expensive size() call");
        ml60Var.a("blowup running");
        while (true) {
            ll60 ll60Var = this.c;
            boolean zHasNext = ll60Var.hasNext();
            ArrayList arrayList = this.b;
            if (!zHasNext) {
                return arrayList.size();
            }
            arrayList.add(ll60Var.next());
        }
    }
}
