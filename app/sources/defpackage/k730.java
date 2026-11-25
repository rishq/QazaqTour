package defpackage;

import androidx.lifecycle.LifecycleDestroyedException;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class k730 implements f8i {
    public final /* synthetic */ k7i b;
    public final /* synthetic */ m7i c;
    public final /* synthetic */ d74 d;
    public final /* synthetic */ Function0 e;

    public k730(k7i k7iVar, m7i m7iVar, d74 d74Var, Function0 function0) {
        this.b = k7iVar;
        this.c = m7iVar;
        this.d = d74Var;
        this.e = function0;
    }

    @Override // defpackage.f8i
    public final void z4(l8i l8iVar, j7i j7iVar) {
        Object fctVar;
        j7i.Companion.getClass();
        j7i j7iVarC = h7i.c(this.b);
        d74 d74Var = this.d;
        m7i m7iVar = this.c;
        if (j7iVar != j7iVarC) {
            if (j7iVar == j7i.ON_DESTROY) {
                m7iVar.c(this);
                ect ectVar = gct.c;
                d74Var.resumeWith(new fct(new LifecycleDestroyedException()));
                return;
            }
            return;
        }
        m7iVar.c(this);
        Function0 function0 = this.e;
        try {
            ect ectVar2 = gct.c;
            fctVar = function0.invoke();
        } catch (Throwable th) {
            ect ectVar3 = gct.c;
            fctVar = new fct(th);
        }
        d74Var.resumeWith(fctVar);
    }
}
