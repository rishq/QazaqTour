package defpackage;

import java.lang.reflect.Type;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes6.dex */
public final class zlh implements Function0 {
    public final /* synthetic */ byte b;
    public final bmh c;

    public /* synthetic */ zlh(bmh bmhVar, byte b) {
        this.b = b;
        this.c = bmhVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.b;
        bmh bmhVar = this.c;
        switch (b) {
            case 0:
                ikh ikhVar = bmhVar.k;
                nkh nkhVar = ikhVar.d;
                if (nb2.o.p(ikhVar, nb2.a[33])) {
                    return null;
                }
                return nkhVar;
            default:
                Type typeG = l3j.G(bmhVar);
                return typeG == null ? bmhVar.v().getReturnType() : typeG;
        }
    }
}
