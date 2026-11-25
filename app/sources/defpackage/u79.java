package defpackage;

import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes6.dex */
public final class u79 implements Function0 {
    public final /* synthetic */ byte b;
    public final v79 c;
    public final w79 d;

    public /* synthetic */ u79(v79 v79Var, w79 w79Var, byte b) {
        this.b = b;
        this.c = v79Var;
        this.d = w79Var;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.b;
        w79 w79Var = this.d;
        v79 v79Var = this.c;
        switch (b) {
            case 0:
                return nuv.h(v79Var.a.keySet(), w79Var.o());
            default:
                return nuv.h(v79Var.b.keySet(), w79Var.p());
        }
    }
}
