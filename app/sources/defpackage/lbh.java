package defpackage;

import java.util.List;
import kotlin.collections.a;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes6.dex */
public final class lbh implements Function0 {
    public final /* synthetic */ byte b;
    public final qbh c;

    public /* synthetic */ lbh(qbh qbhVar, byte b) {
        this.b = b;
        this.c = qbhVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.b;
        qbh qbhVar = this.c;
        switch (b) {
            case 0:
                List listC = a.c(wg1.a(qbhVar.b.d(), "This member is not fully supported by Kotlin compiler, so it may be absent or have different signature in next major version", "", "WARNING"));
                listC.getClass();
                return listC.isEmpty() ? ofj.d : new bh1(listC, (byte) 0);
            default:
                return qbhVar.b.d().e();
        }
    }
}
