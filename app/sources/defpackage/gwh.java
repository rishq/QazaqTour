package defpackage;

import androidx.compose.foundation.lazy.layout.a;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class gwh extends a {
    public static final hpg d = new hpg(8);
    public final uwh a = new uwh(this);
    public final pl1 b = new pl1((byte) 4);
    public boolean c;

    public gwh(Function1 function1) {
        function1.invoke(this);
    }

    public static /* synthetic */ void g(gwh gwhVar, int i, cpg cpgVar, gh5 gh5Var, int i2) {
        if ((i2 & 2) != 0) {
            cpgVar = null;
        }
        gwhVar.f(i, cpgVar, null, x4h.r, gh5Var);
    }

    @Override // androidx.compose.foundation.lazy.layout.a
    public final pl1 b() {
        return this.b;
    }

    public final void d(Object obj, Function1 function1, Object obj2, gh5 gh5Var) {
        byte b = 15;
        this.b.a(1, new fwh(obj != null ? new vz(obj, b) : null, new de(function1, (byte) 14), new vz(obj2, b), new gh5(true, -291643851, new pq(gh5Var, (byte) 1))));
        this.c = true;
    }

    public final void f(int i, Function1 function1, Function2 function2, Function1 function3, gh5 gh5Var) {
        this.b.a(i, new fwh(function1, function2 == null ? d : function2, function3, gh5Var));
        if (function2 != null) {
            this.c = true;
        }
    }
}
