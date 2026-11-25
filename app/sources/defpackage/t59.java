package defpackage;

import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes6.dex */
public final class t59 implements Function0 {
    public final /* synthetic */ byte b;
    public final v59 c;

    public /* synthetic */ t59(v59 v59Var, byte b) {
        this.b = b;
        this.c = v59Var;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.b;
        v59 v59Var = this.c;
        switch (b) {
            case 0:
                return new u59(v59Var);
            default:
                return v59Var.J();
        }
    }
}
