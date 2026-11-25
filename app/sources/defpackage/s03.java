package defpackage;

import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class s03 implements Function0 {
    public final /* synthetic */ byte b = 1;
    public final /* synthetic */ float c;
    public final /* synthetic */ uhl d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ s03(j39 j39Var, float f, uhl uhlVar, uhl uhlVar2) {
        this.e = j39Var;
        this.c = f;
        this.d = uhlVar;
        this.f = uhlVar2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.b;
        Object obj = this.f;
        uhl uhlVar = this.d;
        float f = this.c;
        Object obj2 = this.e;
        switch (b) {
            case 0:
                tfg tfgVar = (tfg) obj2;
                Float f2 = (Float) obj;
                bhw bhwVar = (bhw) uhlVar.getValue();
                if (bhwVar != null) {
                    return Float.valueOf(Math.max((Float.intBitsToFloat((int) (bhwVar.a >> 32)) - (f * iz4.i(tfgVar))) / tfgVar.b.size(), f2 != null ? f2.floatValue() : 0.0f));
                }
                return null;
            default:
                j39 j39Var = (j39) obj2;
                return new mug(((long) Math.min(0, (int) ((j39Var.x0(y29.A) + ((((Number) uhlVar.getValue()).floatValue() - ((Number) ((uhl) obj).getValue()).floatValue()) - j39Var.x0(f))) * (-1.0f)))) & 4294967295L);
        }
    }

    public /* synthetic */ s03(uhl uhlVar, float f, tfg tfgVar, Float f2) {
        this.d = uhlVar;
        this.c = f;
        this.e = tfgVar;
        this.f = f2;
    }
}
