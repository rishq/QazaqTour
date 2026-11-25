package defpackage;

import android.view.Choreographer;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class ca1 implements Choreographer.FrameCallback {
    public final /* synthetic */ d74 b;
    public final /* synthetic */ Function1 c;

    public ca1(d74 d74Var, da1 da1Var, Function1 function1) {
        this.b = d74Var;
        this.c = function1;
    }

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j) {
        Object fctVar;
        Function1 function1 = this.c;
        try {
            ect ectVar = gct.c;
            fctVar = function1.invoke(Long.valueOf(j));
        } catch (Throwable th) {
            ect ectVar2 = gct.c;
            fctVar = new fct(th);
        }
        this.b.resumeWith(fctVar);
    }
}
