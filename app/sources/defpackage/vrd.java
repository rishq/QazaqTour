package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class vrd implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ pl40 c;

    public /* synthetic */ vrd(pl40 pl40Var, byte b) {
        this.b = b;
        this.c = pl40Var;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = this.b;
        pl40 pl40Var = this.c;
        switch (b) {
            case 0:
                sra sraVar = (sra) obj;
                sraVar.getClass();
                gh5 gh5Var = new gh5(true, 799810920, new uu1(pl40Var, (byte) 26));
                a29 a29Var = a29.C;
                aaa aaaVar = aaa.b;
                aaaVar.getClass();
                sraVar.a(tos.a.b(ksd.class), a29Var, new csd(aaaVar, (byte) 0), gh5Var);
                return Unit.a;
            default:
                ((hw6) obj).getClass();
                return ((fx7) pl40Var.c).a(y4z.ForYou, null);
        }
    }
}
