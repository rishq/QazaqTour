package defpackage;

import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class wmw implements Iterator {
    public static final wmw c = new wmw(0);
    public final /* synthetic */ byte b;

    public wmw(ucx ucxVar, Iterator it) {
        this.b = (byte) 1;
        if (it.hasNext()) {
            ((Map.Entry) it.next()).getKey().getClass();
            rbc.f();
            throw null;
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.b) {
        }
        return false;
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.b) {
            case 0:
                throw new NoSuchElementException();
            case 1:
                throw new NoSuchElementException();
            default:
                throw new NoSuchElementException();
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.b) {
            case 0:
                throw new IllegalStateException();
            case 1:
                throw new UnsupportedOperationException();
            default:
                throw new UnsupportedOperationException();
        }
    }

    public /* synthetic */ wmw(byte b) {
        this.b = b;
    }
}
