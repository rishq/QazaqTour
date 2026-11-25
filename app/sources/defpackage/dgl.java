package defpackage;

import ch.qos.logback.core.CoreConstants;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes6.dex */
public final class dgl implements Function0 {
    public final /* synthetic */ byte b;
    public final egl c;

    public /* synthetic */ dgl(egl eglVar, byte b) {
        this.b = b;
        this.c = eglVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.b;
        egl eglVar = this.c;
        switch (b) {
            case 0:
                jn4 jn4Var = eglVar.c;
                xjh xjhVarB = fp3.b(jn4Var);
                if (xjhVarB != null) {
                    return xjhVarB;
                }
                throw new zo6("Builtin class metadata not found for " + jn4Var + CoreConstants.DOT);
            case 1:
                a410 a410Var = a410.d;
                ArrayList arrayList = ((xjh) eglVar.d.getValue()).c;
                ieh iehVar = eglVar.b;
                return l3j.C(arrayList, null, iehVar, zms.d(vbh.E(iehVar)));
            default:
                ArrayList arrayList2 = ((xjh) eglVar.d.getValue()).d;
                ArrayList arrayList3 = new ArrayList(jz4.q(10, arrayList2));
                Iterator it = arrayList2.iterator();
                while (it.hasNext()) {
                    arrayList3.add(wv7.Q((nkh) it.next(), zms.d(vbh.E(eglVar.b)), (a410) eglVar.e.getValue(), null, 12));
                }
                return arrayList3;
        }
    }
}
