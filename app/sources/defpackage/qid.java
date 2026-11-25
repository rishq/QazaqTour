package defpackage;

import io.reactivex.exceptions.CompositeException;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class qid extends AtomicLong implements vid, bix {
    public final xhx b;
    public bix c;
    public Object d;
    public long e;
    public final e42 f;

    public qid(xhx xhxVar, e42 e42Var) {
        this.b = xhxVar;
        this.f = e42Var;
    }

    @Override // defpackage.xhx
    public final void a() {
        this.b.a();
    }

    @Override // defpackage.bix
    public final void cancel() {
        this.c.cancel();
    }

    @Override // defpackage.xhx
    public final void e(bix bixVar) {
        if (zjx.validate(this.c, bixVar)) {
            this.c = bixVar;
            this.b.e(this);
        }
    }

    @Override // defpackage.xhx
    public final void g(Object obj) {
        this.e++;
        this.b.g(obj);
    }

    @Override // defpackage.xhx
    public final void onError(Throwable th) {
        xhx xhxVar = this.b;
        try {
            this.f.apply(th);
            Boolean bool = Boolean.FALSE;
            long j = this.e;
            if (j != 0) {
                isg.T(this, j);
            }
            while (true) {
                long j2 = get();
                if ((j2 & Long.MIN_VALUE) != 0) {
                    return;
                }
                if ((j2 & Long.MAX_VALUE) != 0) {
                    lazySet(-9223372036854775807L);
                    xhxVar.g(bool);
                    xhxVar.a();
                    return;
                } else {
                    this.d = bool;
                    if (compareAndSet(0L, Long.MIN_VALUE)) {
                        return;
                    } else {
                        this.d = null;
                    }
                }
            }
        } catch (Throwable th2) {
            hvo.K(th2);
            xhxVar.onError(new CompositeException(th, th2));
        }
    }

    @Override // defpackage.bix
    public final void request(long j) {
        long j2;
        if (zjx.validate(j)) {
            do {
                j2 = get();
                if ((j2 & Long.MIN_VALUE) != 0) {
                    if (compareAndSet(Long.MIN_VALUE, -9223372036854775807L)) {
                        Object obj = this.d;
                        xhx xhxVar = this.b;
                        xhxVar.g(obj);
                        xhxVar.a();
                        return;
                    }
                    return;
                }
            } while (!compareAndSet(j2, isg.p(j2, j)));
            this.c.request(j);
        }
    }
}
