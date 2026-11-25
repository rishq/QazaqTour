package defpackage;

import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes6.dex */
public final class yk5 implements Function1 {
    public final /* synthetic */ byte b;
    public final evd c;

    public /* synthetic */ yk5(evd evdVar, byte b) {
        this.b = b;
        this.c = evdVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = this.b;
        evd evdVar = this.c;
        switch (b) {
            case 0:
                zg1 zg1Var = (zg1) obj;
                zg1Var.getClass();
                return zg1Var.B0(evdVar);
            default:
                evd evdVar2 = (evd) obj;
                evdVar2.getClass();
                return Boolean.valueOf(!evdVar2.a.c() && evdVar2.b().equals(evdVar));
        }
    }
}
