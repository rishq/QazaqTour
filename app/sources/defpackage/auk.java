package defpackage;

import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes6.dex */
public final class auk implements Function0 {
    public final cuk b;
    public final boolean c;
    public final emr d;

    public auk(cuk cukVar, boolean z, emr emrVar) {
        this.b = cukVar;
        this.c = z;
        this.d = emrVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        List listM0;
        cuk cukVar = this.b;
        iu iuVar = cukVar.a;
        b1 b1VarA = cukVar.a((eh8) iuVar.c);
        if (b1VarA != null) {
            b79 b79Var = (b79) iuVar.a;
            boolean z = this.c;
            emr emrVar = this.d;
            listM0 = z ? CollectionsKt.M0(b79Var.e.l(b1VarA, emrVar)) : CollectionsKt.M0(b79Var.e.k(b1VarA, emrVar));
        } else {
            listM0 = null;
        }
        return listM0 == null ? y9a.b : listM0;
    }
}
