package defpackage;

import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes6.dex */
public final class r49 implements Function0 {
    public final /* synthetic */ byte b;
    public final t49 c;

    public /* synthetic */ r49(t49 t49Var, byte b) {
        this.b = b;
        this.c = t49Var;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.b;
        t49 t49Var = this.c;
        switch (b) {
            case 0:
                return xa20.d(t49Var.I());
            case 1:
                return t49Var.E(true);
            case 2:
                return fos.H(t49Var) ? t49Var.E(false) : t49Var.a();
            default:
                return fos.Q(t49Var, t49Var.H());
        }
    }
}
