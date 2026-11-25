package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class z3 extends u5 {
    public final /* synthetic */ b4 c;

    public z3(b4 b4Var) {
        this.c = b4Var;
    }

    @Override // defpackage.x1, java.util.Collection
    public final boolean contains(Object obj) {
        return this.c.containsKey(obj);
    }

    @Override // defpackage.x1
    public final int d() {
        return this.c.c();
    }

    @Override // defpackage.u5, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        return new y3(((x2q) this.c.a()).iterator(), (byte) 0);
    }
}
