package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class i36 implements ofu, mil {
    public final ofu b;
    public final mil c;
    public CoroutineContext d;
    public Throwable e;
    public final h36 f;

    public i36(ofu ofuVar) {
        oil oilVarF = uq50.f();
        ofuVar.getClass();
        this.b = ofuVar;
        this.c = oilVarF;
        this.f = new h36(this);
    }

    @Override // defpackage.ofu
    public final boolean X0() {
        return this.b.X0();
    }

    @Override // defpackage.mil
    public final Object a(Continuation continuation) {
        return this.c.a(continuation);
    }

    @Override // defpackage.mil
    public final boolean b() {
        return this.c.b();
    }

    @Override // defpackage.mil
    public final void c(Object obj) {
        this.c.c(null);
    }

    @Override // java.lang.AutoCloseable
    public final void close() throws Exception {
        h36 h36Var = this.f;
        if (h36Var != null) {
            h36Var.h(-1);
        }
        this.b.close();
    }

    public final void e(StringBuilder sb) {
        Iterable iterableC;
        int i;
        h36 h36Var = this.f;
        if (this.d == null && this.e == null) {
            sb.append("\t\tStatus: Free connection");
            sb.append('\n');
        } else {
            sb.append("\t\tStatus: Acquired connection");
            sb.append('\n');
            CoroutineContext coroutineContext = this.d;
            if (coroutineContext != null) {
                sb.append("\t\tCoroutine: " + coroutineContext);
                sb.append('\n');
            }
            Throwable th = this.e;
            if (th != null) {
                sb.append("\t\tAcquired:");
                sb.append('\n');
                String strB = lza.b(th);
                strB.getClass();
                yci yciVar = new yci(strB);
                if (yciVar.hasNext()) {
                    Object next = yciVar.next();
                    if (yciVar.hasNext()) {
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(next);
                        while (yciVar.hasNext()) {
                            arrayList.add(yciVar.next());
                        }
                        iterableC = arrayList;
                    } else {
                        iterableC = a.c(next);
                    }
                } else {
                    iterableC = y9a.b;
                }
                Iterator it = CollectionsKt.Q(1, iterableC).iterator();
                while (it.hasNext()) {
                    sb.append("\t\t" + ((String) it.next()));
                    sb.append('\n');
                }
            }
        }
        if (h36Var != null) {
            StringBuilder sb2 = new StringBuilder("\t\tPrepared Statement Cache Size: ");
            synchronized (h36Var.c) {
                i = h36Var.d;
            }
            sb2.append(i);
            sb.append(sb2.toString());
            sb.append('\n');
        }
    }

    @Override // defpackage.ofu
    public final ufu i1(String str) {
        str.getClass();
        h36 h36Var = this.f;
        if (h36Var == null) {
            return this.b.i1(str);
        }
        Object objC = h36Var.c(str);
        objC.getClass();
        return new pb3((ufu) objC, (byte) 1);
    }

    public final String toString() {
        return this.b.toString();
    }

    @Override // defpackage.mil
    public final boolean tryLock() {
        return this.c.tryLock();
    }
}
