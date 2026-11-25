package defpackage;

import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class uiq implements xhq {
    public final Function2 b;
    public final d74 c;
    public final AtomicBoolean d;

    public uiq(Function2 function2, d74 d74Var) {
        function2.getClass();
        this.b = function2;
        this.c = d74Var;
        this.d = new AtomicBoolean(false);
    }

    @Override // defpackage.xhq
    public final void t(m2b m2bVar, whq whqVar) {
        AtomicBoolean atomicBoolean = this.d;
        m2bVar.getClass();
        try {
            if (atomicBoolean.get()) {
                return;
            }
            this.b.invoke(m2bVar, whqVar);
        } catch (Throwable th) {
            atomicBoolean.set(true);
            ect ectVar = gct.c;
            this.c.resumeWith(new fct(th));
        }
    }
}
