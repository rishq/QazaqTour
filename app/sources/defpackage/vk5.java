package defpackage;

import kotlin.Pair;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class vk5 implements g6s {
    public final /* synthetic */ cm5 b;
    public final /* synthetic */ ecl c;

    public vk5(cm5 cm5Var, ecl eclVar) {
        this.b = cm5Var;
        this.c = eclVar;
    }

    @Override // defpackage.g6s
    public final uzg b(f6s f6sVar, Object obj) {
        uzg uzgVarB;
        cm5 cm5Var = this.b;
        cm5 cm5Var2 = cm5Var instanceof g6s ? cm5Var : null;
        if (cm5Var2 == null || (uzgVarB = cm5Var2.b(f6sVar, obj)) == null) {
            uzgVarB = uzg.IGNORED;
        }
        if (uzgVarB != uzg.IGNORED) {
            return uzgVarB;
        }
        ecl eclVar = this.c;
        eclVar.f = CollectionsKt.t0(eclVar.f, new Pair(f6sVar, obj));
        return uzg.SCHEDULED;
    }

    @Override // defpackage.g6s
    public final void a() {
    }

    @Override // defpackage.g6s
    public final void c(Object obj) {
    }
}
