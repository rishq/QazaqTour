package defpackage;

import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes6.dex */
public final class ztk implements Function0 {
    public final /* synthetic */ byte b;
    public final cuk c;
    public final s4 d;
    public final cf1 e;

    public /* synthetic */ ztk(cuk cukVar, s4 s4Var, cf1 cf1Var, byte b) {
        this.b = b;
        this.c = cukVar;
        this.d = s4Var;
        this.e = cf1Var;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        List listM0;
        byte b = this.b;
        cf1 cf1Var = this.e;
        s4 s4Var = this.d;
        cuk cukVar = this.c;
        switch (b) {
            case 0:
                iu iuVar = cukVar.a;
                b1 b1VarA = cukVar.a((eh8) iuVar.c);
                listM0 = b1VarA != null ? CollectionsKt.M0(((b79) iuVar.a).e.o(b1VarA, s4Var, cf1Var)) : null;
                return listM0 == null ? y9a.b : listM0;
            default:
                iu iuVar2 = cukVar.a;
                b1 b1VarA2 = cukVar.a((eh8) iuVar2.c);
                listM0 = b1VarA2 != null ? ((b79) iuVar2.a).e.p(b1VarA2, s4Var, cf1Var) : null;
                return listM0 == null ? y9a.b : listM0;
        }
    }
}
