package defpackage;

import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes6.dex */
public final class z59 implements Function0 {
    public final /* synthetic */ byte b;
    public final b69 c;

    public /* synthetic */ z59(b69 b69Var, byte b) {
        this.b = b;
        this.c = b69Var;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.b;
        b69 b69Var = this.c;
        switch (b) {
            case 0:
                return b69Var.N(b69Var.c);
            case 1:
                return xa20.d(b69Var.c);
            default:
                return b69Var;
        }
    }
}
