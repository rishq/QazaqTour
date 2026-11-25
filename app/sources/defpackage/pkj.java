package defpackage;

import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class pkj extends unh implements Function0 {
    public final /* synthetic */ byte h;
    public final /* synthetic */ rkj i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ pkj(rkj rkjVar, byte b) {
        super(0);
        this.h = b;
        this.i = rkjVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.h;
        rkj rkjVar = this.i;
        switch (b) {
            case 0:
                elj eljVarD = rkjVar.d();
                float fA = 0.0f;
                if (eljVarD != null) {
                    if (rkjVar.g() < 0.0f) {
                        rkjVar.c();
                    } else {
                        dlj dljVarC = rkjVar.c();
                        fA = dljVarC != null ? dljVarC.a(eljVarD) : 1.0f;
                    }
                }
                return Float.valueOf(fA);
            case 1:
                return Float.valueOf((((Boolean) ((nqw) rkjVar.e).getValue()).booleanValue() && rkjVar.e() % 2 == 0) ? -rkjVar.g() : rkjVar.g());
            default:
                return Boolean.valueOf(rkjVar.e() == ((Number) ((nqw) rkjVar.d).getValue()).intValue() && rkjVar.f() == ((Number) rkjVar.n.getValue()).floatValue());
        }
    }
}
