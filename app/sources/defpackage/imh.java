package defpackage;

import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes6.dex */
public final class imh implements Function0 {
    public final /* synthetic */ byte b;
    public final kmh c;

    public /* synthetic */ imh(kmh kmhVar, byte b) {
        this.b = b;
        this.c = kmhVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.b;
        kmh kmhVar = this.c;
        switch (b) {
            case 0:
                return new jmh(kmhVar);
            default:
                return vzd.s(kmhVar, kmhVar.E(), null);
        }
    }
}
