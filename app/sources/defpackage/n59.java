package defpackage;

import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes6.dex */
public final class n59 implements Function0 {
    public final /* synthetic */ byte b;
    public final p59 c;

    public /* synthetic */ n59(p59 p59Var, byte b) {
        this.b = b;
        this.c = p59Var;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.b;
        p59 p59Var = this.c;
        switch (b) {
            case 0:
                return new o59(p59Var);
            default:
                return vzd.s(p59Var, p59Var.J(), null);
        }
    }
}
