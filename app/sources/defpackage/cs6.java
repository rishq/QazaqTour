package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class cs6 implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ float c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;

    public /* synthetic */ cs6(jdq jdqVar, i5z i5zVar, zis zisVar, float f, uhl uhlVar) {
        this.b = (byte) 1;
        this.e = jdqVar;
        this.f = i5zVar;
        this.g = zisVar;
        this.c = f;
        this.d = uhlVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int iIntBitsToFloat;
        byte b = this.b;
        float f = this.c;
        Object obj2 = this.g;
        Object obj3 = this.d;
        Object obj4 = this.f;
        Object obj5 = this.e;
        switch (b) {
            case 0:
                j39 j39Var = (j39) obj5;
                s6w s6wVar = (s6w) obj4;
                uhl uhlVar = (uhl) obj3;
                hqw hqwVar = (hqw) obj2;
                guh guhVar = (guh) obj;
                guhVar.getClass();
                if (((int) (guhVar.g() & 4294967295L)) > 0 && !((Boolean) uhlVar.getValue()).booleanValue()) {
                    uhlVar.setValue(Boolean.TRUE);
                    int iG = ((int) (4294967295L & guhVar.g())) + ((int) j39Var.x0(f));
                    int iE = (int) s6wVar.e();
                    if (iG > iE) {
                        iG = iE;
                    }
                    hqwVar.h(iG);
                }
                return Unit.a;
            case 1:
                jdq jdqVar = (jdq) obj5;
                zis zisVar = (zis) obj2;
                uhl uhlVar2 = (uhl) obj3;
                idq idqVar = (idq) obj;
                idqVar.getClass();
                g4z g4zVar = ((i5z) obj4).e;
                if (g4zVar != null) {
                    if ((g4zVar instanceof d4z) || (g4zVar instanceof e4z)) {
                        iIntBitsToFloat = ((((int) (zisVar.b - Float.intBitsToFloat((int) (4294967295L & ((z1o) uhlVar2.getValue()).a)))) - jdqVar.c) - ((int) (idqVar.b() * f))) - ((int) (idqVar.b() * g4zVar.a()));
                    } else if (g4zVar instanceof f4z) {
                        iIntBitsToFloat = ((int) (zisVar.d - Float.intBitsToFloat((int) (4294967295L & ((z1o) uhlVar2.getValue()).a)))) + ((int) (idqVar.b() * f)) + ((int) (idqVar.b() * 0.0f));
                    }
                    idqVar.h(jdqVar, 0, iIntBitsToFloat, 0.0f);
                    return Unit.a;
                }
                k530.a();
                return null;
            default:
                tfg tfgVar = (tfg) obj5;
                m0i m0iVar = (m0i) obj;
                m0iVar.getClass();
                ih10 ih10Var = new ih10((byte) 8);
                m0iVar.f(tfgVar.b.size(), new gmu(ih10Var, tfgVar, (byte) 12), new dlp(tfgVar, (byte) 22), new gh5(true, 2039820996, new q020(tfgVar, (Function2) obj4, (Function2) obj3, this.c, tfgVar, (Function2) obj2)));
                return Unit.a;
        }
    }

    public /* synthetic */ cs6(byte b, float f, Object obj, Object obj2, Object obj3, Object obj4) {
        this.b = b;
        this.e = obj;
        this.f = obj2;
        this.d = obj3;
        this.c = f;
        this.g = obj4;
    }
}
