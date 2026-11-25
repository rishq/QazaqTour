package defpackage;

import kotlin.collections.a;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class a8a implements evw {
    public final Function0 a;
    public final Function0 b;
    public final String c;
    public final nmg d;

    public a8a(Function0 function0, Function0 function1, String str, sq8 sq8Var) {
        function0.getClass();
        function1.getClass();
        str.getClass();
        sq8Var.getClass();
        this.a = function0;
        this.b = function1;
        this.c = str;
        this.d = sq8Var;
    }

    @Override // defpackage.evw
    public final void a(w0s w0sVar, qi6 qi6Var) {
        qi6Var.getClass();
        w0sVar.s("emb.process_identifier", this.c);
        zrv zrvVar = (zrv) this.a.invoke();
        if (zrvVar != null) {
            asv asvVarA = zrvVar.a();
            w0sVar.s("emb.session_part_id", asvVarA.b);
            w0sVar.s("emb.user_session_id", asvVarA.a);
        }
        String str = (String) this.b.invoke();
        if (str != null) {
            w0sVar.s("user.id", str);
        }
    }

    @Override // defpackage.evw
    public final void c(a1s a1sVar) {
        this.d.a(a.c(a1sVar));
    }

    @Override // defpackage.evw
    public final boolean l() {
        return true;
    }

    @Override // defpackage.evw
    public final boolean x() {
        return true;
    }

    @Override // defpackage.evw
    public final void b(w0s w0sVar) {
    }
}
