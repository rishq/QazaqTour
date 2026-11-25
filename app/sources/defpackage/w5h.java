package defpackage;

import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes6.dex */
public final class w5h implements Function0 {
    public final /* synthetic */ byte b;
    public final cfh c;

    public /* synthetic */ w5h(cfh cfhVar, byte b) {
        this.b = b;
        this.c = cfhVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.b;
        cfh cfhVar = this.c;
        switch (b) {
            case 0:
                cfhVar.getClass();
                return cvt.t((ieh) cfhVar);
            case 1:
                return y9l.a(cfhVar.s());
            default:
                cfhVar.getClass();
                return cvt.t((ieh) cfhVar);
        }
    }
}
