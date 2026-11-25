package defpackage;

import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.h;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class olv extends plv implements Iterator, Continuation, efh {
    public byte b;
    public Object c;
    public Iterator d;
    public Continuation e;

    @Override // defpackage.plv
    public final vo6 a(Object obj, Continuation continuation) {
        this.c = obj;
        this.b = (byte) 3;
        this.e = continuation;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        continuation.getClass();
        return vo6Var;
    }

    @Override // defpackage.plv
    public final Object b(Iterator it, uk20 uk20Var) {
        if (!it.hasNext()) {
            return Unit.a;
        }
        this.d = it;
        this.b = (byte) 2;
        this.e = uk20Var;
        return vo6.COROUTINE_SUSPENDED;
    }

    public final RuntimeException c() {
        byte b = this.b;
        if (b == 4) {
            return new NoSuchElementException();
        }
        if (b == 5) {
            return new IllegalStateException("Iterator has failed.");
        }
        return new IllegalStateException("Unexpected state of the iterator: " + ((int) this.b));
    }

    @Override // kotlin.coroutines.Continuation
    public final CoroutineContext getContext() {
        return h.b;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        while (true) {
            byte b = this.b;
            if (b != 0) {
                if (b != 1) {
                    if (b == 2 || b == 3) {
                        return true;
                    }
                    if (b == 4) {
                        return false;
                    }
                    throw c();
                }
                Iterator it = this.d;
                it.getClass();
                if (it.hasNext()) {
                    this.b = (byte) 2;
                    return true;
                }
                this.d = null;
            }
            this.b = (byte) 5;
            Continuation continuation = this.e;
            continuation.getClass();
            this.e = null;
            Unit unit = Unit.a;
            ect ectVar = gct.c;
            continuation.resumeWith(unit);
        }
    }

    @Override // java.util.Iterator
    public final Object next() {
        byte b = this.b;
        if (b == 0 || b == 1) {
            if (hasNext()) {
                return next();
            }
            ea20.f();
            return null;
        }
        if (b == 2) {
            this.b = (byte) 1;
            Iterator it = this.d;
            it.getClass();
            return it.next();
        }
        if (b != 3) {
            throw c();
        }
        this.b = (byte) 0;
        Object obj = this.c;
        this.c = null;
        return obj;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // kotlin.coroutines.Continuation
    public final void resumeWith(Object obj) {
        hzg.W(obj);
        this.b = (byte) 4;
    }
}
