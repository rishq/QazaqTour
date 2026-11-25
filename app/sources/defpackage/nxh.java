package defpackage;

import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes6.dex */
public final class nxh implements Function1 {
    public final /* synthetic */ byte b;
    public final oxh c;

    public /* synthetic */ nxh(oxh oxhVar, byte b) {
        this.b = b;
        this.c = oxhVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = this.b;
        oxh oxhVar = this.c;
        ckl cklVar = (ckl) obj;
        switch (b) {
            case 0:
                cklVar.getClass();
                return oxhVar.N(cklVar);
            default:
                cklVar.getClass();
                return oxhVar.O(cklVar);
        }
    }
}
