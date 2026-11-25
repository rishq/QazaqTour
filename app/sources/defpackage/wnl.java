package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class wnl implements Iterator, efh {
    public int b = -1;
    public boolean c;
    public final /* synthetic */ zez d;

    public wnl(zez zezVar) {
        this.d = zezVar;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.b + 1 < ((yvw) this.d.f).d();
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            ea20.f();
            return null;
        }
        this.c = true;
        yvw yvwVar = (yvw) this.d.f;
        int i = this.b + 1;
        this.b = i;
        return (enl) yvwVar.e(i);
    }

    @Override // java.util.Iterator
    public final void remove() {
        if (!this.c) {
            k530.f("You must call next() before you can remove an element");
            return;
        }
        yvw yvwVar = (yvw) this.d.f;
        ((enl) yvwVar.e(this.b)).d = null;
        int i = this.b;
        Object[] objArr = yvwVar.d;
        Object obj = objArr[i];
        Object obj2 = ut3.b;
        if (obj != obj2) {
            objArr[i] = obj2;
            yvwVar.b = true;
        }
        this.b = i - 1;
        this.c = false;
    }
}
