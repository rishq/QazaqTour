package defpackage;

import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class boz {
    public final /* synthetic */ Function1 a;

    public boz(Function1 function1) {
        this.a = function1;
    }

    public final void a(int i, ba00 ba00Var) {
        ba00Var.getClass();
        boolean z = ba00Var instanceof v900;
        Function1 function1 = this.a;
        if (z) {
            v900 v900Var = (v900) ba00Var;
            function1.invoke(new xqz(i, v900Var.b, v900Var.a));
            return;
        }
        if (ba00Var.equals(w900.a)) {
            function1.invoke(new yqz(i));
            return;
        }
        if (ba00Var.equals(y900.a)) {
            function1.invoke(new crz(i));
            return;
        }
        if (ba00Var.equals(x900.a)) {
            function1.invoke(new zqz(i));
            return;
        }
        if (ba00Var.equals(aa00.a)) {
            function1.invoke(brz.a);
        } else if (ba00Var.equals(z900.a)) {
            function1.invoke(new arz(i));
        } else {
            if (ba00Var.equals(u900.a)) {
                return;
            }
            k530.a();
        }
    }

    public final void b() {
        this.a.invoke(drz.a);
    }
}
