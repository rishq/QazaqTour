package defpackage;

import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class gl4 implements Function1 {
    public final /* synthetic */ byte b = 1;
    public final /* synthetic */ int c;
    public final /* synthetic */ jdq d;
    public final /* synthetic */ int e;
    public final /* synthetic */ Object f;

    public /* synthetic */ gl4(guh guhVar, int i, jdq jdqVar, int i2) {
        this.f = guhVar;
        this.c = i;
        this.d = jdqVar;
        this.e = i2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = this.b;
        int i = this.e;
        jdq jdqVar = this.d;
        int i2 = this.c;
        Object obj2 = this.f;
        switch (b) {
            case 0:
                List list = (List) obj2;
                idq idqVar = (idq) obj;
                idqVar.getClass();
                if (list.size() == 2) {
                    znk znkVar = (znk) list.get(0);
                    if (!((i2 >= 0) & (i >= 0))) {
                        img.a("width and height must be >= 0");
                    }
                    idqVar.h(znkVar.S(e96.h(i2, i2, i, i)), 0, 0, 0.0f);
                }
                idqVar.h(jdqVar, 0, 0, 0.0f);
                break;
            default:
                guh guhVar = (guh) obj2;
                idq idqVar2 = (idq) obj;
                idqVar2.getClass();
                guh guhVarC = idqVar2.c();
                if (guhVarC != null) {
                    long jV = guhVarC.V(0L);
                    int iV = (int) (guhVar.V(0L) >> 32);
                    float fIntBitsToFloat = Float.intBitsToFloat(iV);
                    zis zisVarA = szr.t(guhVar).A(guhVar, true);
                    float f = (zisVarA.c - zisVarA.a) + fIntBitsToFloat;
                    float fIntBitsToFloat2 = Float.intBitsToFloat(iV);
                    float f2 = i2;
                    float f3 = fIntBitsToFloat2 - f2;
                    int i3 = jdqVar.b;
                    float f4 = (f - i3) + f2;
                    int i4 = (-i3) / 2;
                    int i5 = (int) (jV >> 32);
                    float f5 = i4;
                    if (Float.intBitsToFloat(i5) + f5 < f3) {
                        i4 = -i2;
                    } else if (Float.intBitsToFloat(i5) + f5 > f4) {
                        i4 = (-jdqVar.b) + i2;
                    }
                    idqVar2.h(jdqVar, i4, (-jdqVar.c) - i, 0.0f);
                }
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ gl4(List list, int i, int i2, jdq jdqVar) {
        this.f = list;
        this.c = i;
        this.e = i2;
        this.d = jdqVar;
    }
}
