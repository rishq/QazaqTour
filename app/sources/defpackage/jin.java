package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class jin extends g83 {
    public final mzn b;
    public final Iterator c;
    public volatile boolean d;
    public boolean e;
    public boolean f;
    public boolean g;

    public jin(mzn mznVar, Iterator it) {
        this.b = mznVar;
        this.c = it;
    }

    @Override // defpackage.rcw
    public final void clear() {
        this.f = true;
    }

    @Override // defpackage.cj9
    public final void dispose() {
        this.d = true;
    }

    @Override // defpackage.cj9
    public final boolean isDisposed() {
        return this.d;
    }

    @Override // defpackage.rcw
    public final boolean isEmpty() {
        return this.f;
    }

    @Override // defpackage.rcw
    public final Object poll() {
        if (this.f) {
            return null;
        }
        boolean z = this.g;
        Iterator it = this.c;
        if (!z) {
            this.g = true;
        } else if (!it.hasNext()) {
            this.f = true;
            return null;
        }
        Object next = it.next();
        cn1.d0(next, "The iterator returned a null value");
        return next;
    }

    @Override // defpackage.hur
    public final int requestFusion(int i) {
        this.e = true;
        return 1;
    }
}
