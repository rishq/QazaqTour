package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class abc implements Function1 {
    public final /* synthetic */ byte b = 2;
    public final /* synthetic */ long c;
    public final /* synthetic */ float d;
    public final /* synthetic */ float e;
    public final /* synthetic */ Object f;

    public /* synthetic */ abc(float f, float f2, long j, nwr nwrVar) {
        this.d = f;
        this.e = f2;
        this.c = j;
        this.f = nwrVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = this.b;
        float f = this.e;
        Object obj2 = this.f;
        float f2 = this.d;
        switch (b) {
            case 0:
                yr9 yr9Var = (yr9) obj;
                yr9Var.getClass();
                float fFloatValue = (f / 2.0f) + (((Number) ((hb1) obj2).e()).floatValue() * f2);
                float fIntBitsToFloat = Float.intBitsToFloat((int) (yr9Var.e() & 4294967295L));
                yr9.o0(yr9Var, this.c, 0L, (((long) Float.floatToRawIntBits(fFloatValue)) << 32) | (4294967295L & ((long) Float.floatToRawIntBits(fIntBitsToFloat))), 0.0f, null, null, 122);
                return Unit.a;
            case 1:
                yr9 yr9Var2 = (yr9) obj;
                yr9Var2.getClass();
                eny enyVar = ((ndi) ((pdi) obj2)).a;
                int i = enyVar.b.f;
                for (int i2 = 0; i2 < i; i2++) {
                    float fG = enyVar.g(i2);
                    float fB = enyVar.b.b(i2) + f2;
                    yr9.O0(yr9Var2, this.c, (((long) Float.floatToRawIntBits(0.0f)) << 32) | (((long) Float.floatToRawIntBits(fB)) & 4294967295L), (((long) Float.floatToRawIntBits(fG)) << 32) | (((long) Float.floatToRawIntBits(fB)) & 4294967295L), this.e, 0, null, 496);
                }
                return Unit.a;
            default:
                long j = this.c;
                nwr nwrVar = (nwr) obj2;
                yr9 yr9Var3 = (yr9) obj;
                yr9Var3.getClass();
                float f3 = f2 / f;
                rt60 rt60VarB0 = yr9Var3.B0();
                long jO = rt60VarB0.o();
                rt60VarB0.k().q();
                try {
                    ((s0f) rt60VarB0.b).A(f3, 1.0f, j);
                    yr9.K(yr9Var3, nwrVar, 0L, 0L, 0.0f, null, 126);
                    return Unit.a;
                } finally {
                    u.D(rt60VarB0, jO);
                }
        }
    }

    public /* synthetic */ abc(hb1 hb1Var, float f, float f2, long j) {
        this.f = hb1Var;
        this.d = f;
        this.e = f2;
        this.c = j;
    }

    public /* synthetic */ abc(pdi pdiVar, long j, float f, float f2) {
        this.f = pdiVar;
        this.c = j;
        this.d = f;
        this.e = f2;
    }
}
