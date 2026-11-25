package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class j8o extends i52 {
    public final ch1 b;
    public final int c;

    public j8o(ch1 ch1Var, int i) {
        this.b = ch1Var;
        this.c = i;
    }

    @Override // defpackage.i52
    public final int d() {
        return 1;
    }

    @Override // defpackage.i52
    public final void f(int i, Object obj) {
        throw new IllegalStateException();
    }

    @Override // defpackage.i52
    public final Object get(int i) {
        if (i == this.c) {
            return this.b;
        }
        return null;
    }

    @Override // defpackage.i52, java.lang.Iterable
    public final Iterator iterator() {
        return new ulv(this, (byte) 2);
    }

    public final int k() {
        return this.c;
    }

    public final Object l() {
        return this.b;
    }
}
