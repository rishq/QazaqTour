package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class gc1 extends unh implements Function1 {
    public final /* synthetic */ jdq[] h;
    public final /* synthetic */ hc1 i;
    public final /* synthetic */ int j;
    public final /* synthetic */ int k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gc1(jdq[] jdqVarArr, hc1 hc1Var, int i, int i2) {
        super(1);
        this.h = jdqVarArr;
        this.i = hc1Var;
        this.j = i;
        this.k = i2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        idq idqVar = (idq) obj;
        for (jdq jdqVar : this.h) {
            if (jdqVar != null) {
                long jA = this.i.a.b.a((((long) jdqVar.b) << 32) | (((long) jdqVar.c) & 4294967295L), (((long) this.j) << 32) | (((long) this.k) & 4294967295L), huh.Ltr);
                idqVar.h(jdqVar, (int) (jA >> 32), (int) (jA & 4294967295L), 0.0f);
            }
        }
        return Unit.a;
    }
}
