package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class ir implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ jdq c;
    public final /* synthetic */ int d;

    public /* synthetic */ ir(jdq jdqVar, int i, byte b) {
        this.b = b;
        this.c = jdqVar;
        this.d = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = this.b;
        int i = this.d;
        jdq jdqVar = this.c;
        idq idqVar = (idq) obj;
        switch (b) {
            case 0:
                idqVar.getClass();
                idqVar.h(jdqVar, 0, i - jdqVar.c, 0.0f);
                break;
            case 1:
                idqVar.getClass();
                idqVar.h(jdqVar, i, -i, 0.0f);
                break;
            case 2:
                idqVar.getClass();
                int i2 = -i;
                idqVar.h(jdqVar, i2, i2, 0.0f);
                break;
            case 3:
                idqVar.getClass();
                idqVar.r(jdqVar, i, 0, 0.0f);
                break;
            case 4:
                idqVar.getClass();
                idqVar.r(jdqVar, i, 0, 0.0f);
                break;
            case 5:
                idqVar.getClass();
                idqVar.h(jdqVar, 0, i - jdqVar.c, 0.0f);
                break;
            case 6:
                idqVar.h(jdqVar, 0, -i, 0.0f);
                break;
            case 7:
                idqVar.getClass();
                idqVar.r(jdqVar, 0, i, 0.0f);
                break;
            default:
                idqVar.getClass();
                idqVar.r(jdqVar, i, 0, 0.0f);
                break;
        }
        return Unit.a;
    }
}
