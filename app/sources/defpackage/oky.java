package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class oky implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ float c;
    public final /* synthetic */ Object d;

    public /* synthetic */ oky(float f, Object obj, byte b) {
        this.b = b;
        this.c = f;
        this.d = obj;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = this.b;
        Object obj2 = this.d;
        float f = this.c;
        switch (b) {
            case 0:
                uhl uhlVar = (uhl) obj2;
                bhw bhwVar = (bhw) obj;
                float fIntBitsToFloat = Float.intBitsToFloat((int) (bhwVar.a >> 32)) * f;
                float fIntBitsToFloat2 = Float.intBitsToFloat((int) (bhwVar.a & 4294967295L)) * f;
                if (Float.intBitsToFloat((int) (((bhw) uhlVar.getValue()).a >> 32)) != fIntBitsToFloat || Float.intBitsToFloat((int) (((bhw) uhlVar.getValue()).a & 4294967295L)) != fIntBitsToFloat2) {
                    uhlVar.setValue(new bhw((((long) Float.floatToRawIntBits(fIntBitsToFloat2)) & 4294967295L) | (Float.floatToRawIntBits(fIntBitsToFloat) << 32)));
                }
                break;
            default:
                ug3 ug3Var = (ug3) obj2;
                dvh dvhVar = (dvh) obj;
                dvhVar.a();
                m74 m74Var = dvhVar.b;
                if (!fp9.b(f, 0.0f)) {
                    float fB = m74Var.b() * f;
                    float fIntBitsToFloat3 = Float.intBitsToFloat((int) (m74Var.e() & 4294967295L)) - (fB / 2.0f);
                    yr9.G0(dvhVar, ug3Var.b, (((long) Float.floatToRawIntBits(0.0f)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat3)) & 4294967295L), (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (m74Var.e() >> 32)))) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat3)) & 4294967295L), fB, 0.0f, 496);
                }
                break;
        }
        return Unit.a;
    }
}
