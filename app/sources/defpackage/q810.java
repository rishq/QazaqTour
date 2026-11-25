package defpackage;

import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class q810 {
    public final ofy a;
    public final m4w b = cn1.c(0, 0, null, 7);
    public final e6x c = al6.O(null);

    public q810(ofy ofyVar) {
        this.a = ofyVar;
    }

    public final void a(v810 v810Var, c810 c810Var) {
        v810Var.getClass();
        this.c.m(null, new zs00(v810Var, c810Var));
    }

    public final oh4 b(String str, Function0 function0) {
        byte b = 1;
        Continuation continuation = null;
        ycd[] ycdVarArr = {a930.p(new ik2(new h810(this, str, (byte) 0), new h810(this, str, (byte) 1), continuation, (byte) 4)), new whx(oo3.r(this.b), new ocz(this, continuation, b))};
        int i = ued.a;
        return ued.c(ued.b(w52.r(ycdVarArr)), new kwj(continuation, function0, b));
    }
}
