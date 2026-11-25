package defpackage;

import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes6.dex */
public final class l59 implements Function0 {
    public final /* synthetic */ byte b;
    public final m59 c;

    public /* synthetic */ l59(m59 m59Var, byte b) {
        this.b = b;
        this.c = m59Var;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.b;
        m59 m59Var = this.c;
        switch (b) {
            case 0:
                rkr setter = m59Var.K().I().getSetter();
                return setter == null ? c0f.u(m59Var.K().I(), ofj.d) : setter;
            default:
                return v5g.C(m59Var, false);
        }
    }
}
