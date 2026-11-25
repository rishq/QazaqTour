package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class lw9 implements Function0 {
    public final /* synthetic */ ke20 b;
    public final /* synthetic */ float c;
    public final /* synthetic */ hb1 d;
    public final /* synthetic */ to6 e;
    public final /* synthetic */ hqw f;
    public final /* synthetic */ uhl g;

    public /* synthetic */ lw9(ke20 ke20Var, float f, hb1 hb1Var, to6 to6Var, hqw hqwVar, uhl uhlVar) {
        this.b = ke20Var;
        this.c = f;
        this.d = hb1Var;
        this.e = to6Var;
        this.f = hqwVar;
        this.g = uhlVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        boolean z = ge20.e(this.b.a.i(p2j.D(Float.MAX_VALUE, Float.MAX_VALUE))) > this.c;
        hb1 hb1Var = this.d;
        boolean z2 = ((Number) hb1Var.e()).floatValue() > ((float) this.f.g()) * 0.4f;
        if (z || z2) {
            ((Function0) this.g.getValue()).invoke();
        } else {
            ln1.f0(this.e, null, null, new mw9(hb1Var, null, (byte) 0), 3);
        }
        return Unit.a;
    }
}
