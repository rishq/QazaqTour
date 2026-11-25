package defpackage;

import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes6.dex */
public final class q59 implements Function0 {
    public final /* synthetic */ byte b;
    public final s59 c;

    public /* synthetic */ q59(s59 s59Var, byte b) {
        this.b = b;
        this.c = s59Var;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.b;
        s59 s59Var = this.c;
        switch (b) {
            case 0:
                return new r59(s59Var);
            default:
                return s59Var.J();
        }
    }
}
