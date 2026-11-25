package defpackage;

import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class xrh implements fj9 {
    public final /* synthetic */ n530 a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ uhl c;

    public xrh(n530 n530Var, boolean z, uhl uhlVar) {
        this.a = n530Var;
        this.b = z;
        this.c = uhlVar;
    }

    @Override // defpackage.fj9
    public final void dispose() {
        n530 n530Var = this.a;
        if (n530Var != null) {
            n530Var.a(this.b);
        }
        ((Function1) this.c.getValue()).invoke(Boolean.FALSE);
    }
}
