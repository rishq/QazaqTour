package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class n62 implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ jdq c;

    public /* synthetic */ n62(jdq jdqVar, byte b) {
        this.b = b;
        this.c = jdqVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = this.b;
        jdq jdqVar = this.c;
        idq idqVar = (idq) obj;
        switch (b) {
            case 0:
                idqVar.r(jdqVar, 0, 0, 0.0f);
                break;
            case 1:
                idqVar.h(jdqVar, 0, 0, 0.0f);
                break;
            case 2:
                idqVar.r(jdqVar, 0, 0, 0.0f);
                break;
            case 3:
                if (idqVar.d() == huh.Ltr || idqVar.f() == 0) {
                    idqVar.g(jdqVar);
                    jdqVar.i0(mug.d(0L, jdqVar.f), 0.0f, null);
                } else {
                    long jF = ((long) (idqVar.f() - jdqVar.b)) << 32;
                    idqVar.g(jdqVar);
                    jdqVar.i0(mug.d(jF, jdqVar.f), 0.0f, null);
                }
                break;
            case 4:
                idqVar.r(jdqVar, 0, 0, 0.0f);
                break;
            case 5:
                idqVar.h(jdqVar, 0, 0, 0.0f);
                break;
            default:
                idqVar.r(jdqVar, 0, 0, 0.0f);
                break;
        }
        return Unit.a;
    }
}
