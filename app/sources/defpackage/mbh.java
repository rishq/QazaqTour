package defpackage;

import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes6.dex */
public final class mbh implements Function1 {
    public final /* synthetic */ byte b;
    public final ckl c;

    public /* synthetic */ mbh(ckl cklVar, byte b) {
        this.b = b;
        this.c = cklVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = this.b;
        ckl cklVar = this.c;
        kuk kukVar = (kuk) obj;
        switch (b) {
            case 0:
                kukVar.getClass();
                return kukVar.b(cklVar, y3n.FROM_BUILTINS);
            default:
                kukVar.getClass();
                return kukVar.d(cklVar, y3n.WHEN_GET_SUPER_MEMBERS);
        }
    }
}
