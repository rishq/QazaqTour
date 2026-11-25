package defpackage;

import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class dl20 extends bl20 implements hxa {
    public final qxa c;
    public final m4w d;
    public final e1s e;

    public dl20(p8b p8bVar, int i) {
        p8bVar = (i & 1) != 0 ? null : p8bVar;
        int i2 = (i & 2) != 0 ? 0 : 1;
        this.c = p8bVar;
        m4w m4wVarC = cn1.c(i2, 0, null, 6);
        this.d = m4wVarC;
        this.e = oo3.r(m4wVarC);
    }

    @Override // defpackage.hxa
    public final void K2(Function0 function0) {
        function0.getClass();
        Object objInvoke = function0.invoke();
        qxa qxaVar = this.c;
        if (qxaVar != null) {
            ((p8b) qxaVar).b(objInvoke);
        }
        ln1.f0(a930.G(this), null, null, new qs00((Object) this, objInvoke, (Continuation) null, (byte) 29), 3);
    }

    public dl20() {
        this(null, 3);
    }
}
