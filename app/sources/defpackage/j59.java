package defpackage;

import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes6.dex */
public final class j59 implements Function0 {
    public final /* synthetic */ byte b;
    public final k59 c;

    public /* synthetic */ j59(k59 k59Var, byte b) {
        this.b = b;
        this.c = k59Var;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.b;
        k59 k59Var = this.c;
        switch (b) {
            case 0:
                hkr getter = k59Var.K().I().getGetter();
                if (getter != null) {
                    return getter;
                }
                hkr hkrVarT = c0f.t(k59Var.K().I(), ofj.d);
                hkrVarT.x0(k59Var.K().I().getType());
                return hkrVarT;
            default:
                return v5g.C(k59Var, true);
        }
    }
}
