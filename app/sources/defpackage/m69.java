package defpackage;

import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes6.dex */
public final class m69 implements Function1 {
    public final /* synthetic */ byte b;
    public final p69 c;

    public /* synthetic */ m69(p69 p69Var, byte b) {
        this.b = b;
        this.c = p69Var;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = this.b;
        p69 p69Var = this.c;
        switch (b) {
            case 0:
                c410 c410Var = (c410) obj;
                c410Var.getClass();
                if (c410Var.c()) {
                    return "*";
                }
                vmh vmhVarB = c410Var.b();
                vmhVarB.getClass();
                String strQ = p69Var.Q(vmhVarB);
                if (c410Var.a() == sc20.INVARIANT) {
                    return strQ;
                }
                return c410Var.a() + ' ' + strQ;
            default:
                vmh vmhVar = (vmh) obj;
                vmhVar.getClass();
                return p69Var.Q(vmhVar);
        }
    }
}
