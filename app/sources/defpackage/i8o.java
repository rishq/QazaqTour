package defpackage;

import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class i8o extends unh implements Function1 {
    public final /* synthetic */ gnd h;
    public final /* synthetic */ gnd i;
    public final /* synthetic */ gnd j;
    public final /* synthetic */ byte k;
    public final /* synthetic */ cc1 l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public i8o(gnd gndVar, gnd gndVar2, gnd gndVar3, int i, cc1 cc1Var) {
        super(1);
        this.h = gndVar;
        this.i = gndVar2;
        this.j = gndVar3;
        this.k = i;
        this.l = cc1Var;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        da3 da3Var = (da3) obj;
        gnd gndVar = this.i;
        if (this.h != ((omd) ((a41) ln1.z0(gndVar)).getFocusOwner()).g()) {
            return Boolean.TRUE;
        }
        boolean zQ = r2j.Q(gndVar, this.j, this.k, this.l);
        Boolean boolValueOf = Boolean.valueOf(zQ);
        if (zQ || !da3Var.a()) {
            return boolValueOf;
        }
        return null;
    }
}
