package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class aqj extends zpj implements Iterator, efh {
    @Override // java.util.Iterator
    public final Object next() {
        b();
        int i = this.b;
        bqj bqjVar = (bqj) this.e;
        if (i >= bqjVar.g) {
            ea20.f();
            return null;
        }
        this.b = i + 1;
        this.c = i;
        Object obj = bqjVar.b[i];
        c();
        return obj;
    }
}
