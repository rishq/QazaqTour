package defpackage;

import java.util.Iterator;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class bie implements Iterator, efh {
    public Object b;
    public int c = -2;
    public final /* synthetic */ cie d;

    public bie(cie cieVar) {
        this.d = cieVar;
    }

    public final void a() {
        Object objInvoke;
        int i = this.c;
        cie cieVar = this.d;
        if (i == -2) {
            objInvoke = cieVar.a.invoke();
        } else {
            Function1 function1 = cieVar.b;
            Object obj = this.b;
            obj.getClass();
            objInvoke = function1.invoke(obj);
        }
        this.b = objInvoke;
        this.c = objInvoke == null ? 0 : 1;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.c < 0) {
            a();
        }
        return this.c == 1;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (this.c < 0) {
            a();
        }
        if (this.c == 0) {
            ea20.f();
            return null;
        }
        Object obj = this.b;
        obj.getClass();
        this.c = -1;
        return obj;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
