package defpackage;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public abstract class to00 implements Iterator {
    public final /* synthetic */ byte b;
    public final Iterator c;

    public to00(Iterator it, byte b) {
        this.b = b;
        switch (b) {
            case 1:
                it.getClass();
                this.c = it;
                break;
            default:
                it.getClass();
                this.c = it;
                break;
        }
    }

    public Object a(Object obj) {
        return ((Map.Entry) obj).getValue();
    }

    public /* synthetic */ Object b(Object obj) {
        return ((Map.Entry) obj).getValue();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.b) {
            case 0:
                break;
        }
        return this.c.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.b) {
            case 0:
                return a(this.c.next());
            default:
                return b(this.c.next());
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.b) {
            case 0:
                this.c.remove();
                break;
            default:
                this.c.remove();
                break;
        }
    }
}
