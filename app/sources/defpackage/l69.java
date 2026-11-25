package defpackage;

import kotlin.jvm.functions.Function0;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes6.dex */
public final class l69 implements Function0 {
    public final /* synthetic */ byte b;
    public final p69 c;
    public final zkh d;

    public /* synthetic */ l69(p69 p69Var, zkh zkhVar, byte b) {
        this.b = b;
        this.c = p69Var;
        this.d = zkhVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.b;
        zkh zkhVar = this.d;
        p69 p69Var = this.c;
        switch (b) {
            case 0:
                fo4 fo4VarO = p69Var.a.o();
                zkhVar.getClass();
                x9l x9lVarJ = zkhVar.j(j2x.C);
                if (x9lVarJ != null) {
                    return StringsKt.n0(fo4VarO.b(x9lVarJ, p69Var), "Collection");
                }
                zkh.a(35);
                throw null;
            default:
                return StringsKt.n0(p69Var.a.o().b(zkhVar.k("Array"), p69Var), "Array");
        }
    }
}
