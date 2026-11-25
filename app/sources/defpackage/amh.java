package defpackage;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class amh implements Function0 {
    public final /* synthetic */ byte b = 1;
    public final bmh c;
    public final cfh d;

    public amh(cfh cfhVar, bmh bmhVar) {
        this.d = cfhVar;
        this.c = bmhVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.b;
        cfh cfhVar = this.d;
        bmh bmhVar = this.c;
        switch (b) {
            case 0:
                ieh iehVar = cfhVar instanceof ieh ? (ieh) cfhVar : null;
                a410 a410VarD = iehVar != null ? ((geh) iehVar.d.getValue()).d() : null;
                a410 a410Var = a410.d;
                return l3j.C(bmhVar.k.c, a410VarD, bmhVar, zms.d(cfhVar.s()));
            default:
                nkh nkhVar = bmhVar.k.h;
                if (nkhVar != null) {
                    return wv7.Q(nkhVar, zms.d(cfhVar.s()), bmhVar.L(), new zlh(bmhVar, (byte) 1), 4);
                }
                Intrinsics.l("returnType");
                throw null;
        }
    }

    public amh(bmh bmhVar, cfh cfhVar) {
        this.c = bmhVar;
        this.d = cfhVar;
    }
}
