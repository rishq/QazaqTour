package defpackage;

import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes6.dex */
public final class qfh implements Function0 {
    public final /* synthetic */ byte b;
    public final tfh c;

    public /* synthetic */ qfh(tfh tfhVar, byte b) {
        this.b = b;
        this.c = tfhVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.b;
        tfh tfhVar = this.c;
        switch (b) {
            case 0:
                return new sfh(tfhVar);
            default:
                return cn3.F(tfhVar.c);
        }
    }
}
