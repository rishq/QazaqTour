package defpackage;

import java.util.ArrayDeque;
import java.util.Collection;
import java.util.Iterator;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class tgn extends AtomicBoolean implements mzn, cj9 {
    public final mzn b;
    public final byte c;
    public final byte d;
    public final Callable e;
    public cj9 f;
    public final ArrayDeque g = new ArrayDeque();
    public long h;

    /* JADX WARN: Multi-variable type inference failed */
    public tgn(mzn mznVar, int i, int i2, Callable callable) {
        this.b = mznVar;
        this.c = i;
        this.d = i2;
        this.e = callable;
    }

    @Override // defpackage.mzn, defpackage.oe5, defpackage.hnk
    public final void a() {
        while (true) {
            ArrayDeque arrayDeque = this.g;
            boolean zIsEmpty = arrayDeque.isEmpty();
            mzn mznVar = this.b;
            if (zIsEmpty) {
                mznVar.a();
                return;
            }
            mznVar.g(arrayDeque.poll());
        }
    }

    @Override // defpackage.mzn, defpackage.oe5, defpackage.hnk, defpackage.hfw
    public final void c(cj9 cj9Var) {
        if (jj9.validate(this.f, cj9Var)) {
            this.f = cj9Var;
            this.b.c(this);
        }
    }

    @Override // defpackage.cj9
    public final void dispose() {
        this.f.dispose();
    }

    @Override // defpackage.mzn
    public final void g(Object obj) {
        long j = this.h;
        this.h = 1 + j;
        long j2 = j % ((long) this.d);
        mzn mznVar = this.b;
        ArrayDeque arrayDeque = this.g;
        if (j2 == 0) {
            try {
                Object objCall = this.e.call();
                cn1.d0(objCall, "The bufferSupplier returned a null collection. Null values are generally not allowed in 2.x operators and sources.");
                arrayDeque.offer((Collection) objCall);
            } catch (Throwable th) {
                arrayDeque.clear();
                this.f.dispose();
                mznVar.onError(th);
                return;
            }
        }
        Iterator it = arrayDeque.iterator();
        while (it.hasNext()) {
            Collection collection = (Collection) it.next();
            collection.add(obj);
            if (this.c <= collection.size()) {
                it.remove();
                mznVar.g(collection);
            }
        }
    }

    @Override // defpackage.cj9
    public final boolean isDisposed() {
        return this.f.isDisposed();
    }

    @Override // defpackage.mzn, defpackage.oe5, defpackage.hnk, defpackage.hfw
    public final void onError(Throwable th) {
        this.g.clear();
        this.b.onError(th);
    }
}
