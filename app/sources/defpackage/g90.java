package defpackage;

import ch.qos.logback.core.net.SyslogConstants;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class g90 implements Function1 {
    public final /* synthetic */ byte b = 2;
    public final /* synthetic */ long c;
    public final /* synthetic */ float d;
    public final /* synthetic */ long e;
    public final /* synthetic */ float f;

    public /* synthetic */ g90(float f, long j, float f2, long j2) {
        this.d = f;
        this.c = j;
        this.f = f2;
        this.e = j2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = this.b;
        float f = this.f;
        float f2 = this.d;
        switch (b) {
            case 0:
                yr9 yr9Var = (yr9) obj;
                yr9Var.getClass();
                float fIntBitsToFloat = Float.intBitsToFloat((int) (yr9Var.e() & 4294967295L)) / 2.0f;
                float f3 = this.d;
                float f4 = f3 / 2.0f;
                yr9.J0(yr9Var, this.c, fIntBitsToFloat - f4, 0L, 0.0f, new tdx(f3, 0.0f, 2, 0, null, 26), 108);
                long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(f4)) << 32) | (((long) Float.floatToRawIntBits(f4)) & 4294967295L);
                float fIntBitsToFloat2 = Float.intBitsToFloat((int) (yr9Var.e() >> 32)) - f3;
                float fIntBitsToFloat3 = Float.intBitsToFloat((int) (yr9Var.e() & 4294967295L)) - f3;
                long jFloatToRawIntBits2 = Float.floatToRawIntBits(fIntBitsToFloat2);
                long jFloatToRawIntBits3 = 4294967295L & ((long) Float.floatToRawIntBits(fIntBitsToFloat3));
                yr9.g0(yr9Var, this.e, 270.0f, f * 360.0f, jFloatToRawIntBits, jFloatToRawIntBits3 | (jFloatToRawIntBits2 << 32), 0.0f, new tdx(f3, 0.0f, 2, 0, null, 26), 832);
                break;
            case 1:
                yr9 yr9Var2 = (yr9) obj;
                yr9Var2.getClass();
                yr9.g0(yr9Var2, this.c, 135.0f, 270.0f, 0L, yr9Var2.e(), 0.0f, new tdx(yr9Var2.x0(f2), 0.0f, 1, 0, null, 26), 848);
                yr9.g0(yr9Var2, this.e, 135.0f, this.f, 0L, yr9Var2.e(), 0.0f, new tdx(yr9Var2.x0(f2), 0.0f, 1, 0, null, 26), 848);
                break;
            default:
                yr9 yr9Var3 = (yr9) obj;
                yr9Var3.getClass();
                float fX0 = yr9Var3.x0(f2);
                float fIntBitsToFloat4 = Float.intBitsToFloat((int) (yr9Var3.e() & 4294967295L));
                if (fX0 > fIntBitsToFloat4) {
                    fX0 = fIntBitsToFloat4;
                }
                if (fX0 > 0.0f) {
                    float fIntBitsToFloat5 = Float.intBitsToFloat((int) (yr9Var3.e() & 4294967295L)) - fX0;
                    yr9.K(yr9Var3, ofj.N(new Pair[]{new Pair(Float.valueOf(0.0f), new vz4(this.c)), new Pair(Float.valueOf(ixr.c(yr9Var3.x0(f) / fX0, 0.0f, 1.0f)), new vz4(this.e))}, fIntBitsToFloat5, Float.intBitsToFloat((int) (yr9Var3.e() & 4294967295L)), 8), (((long) Float.floatToRawIntBits(0.0f)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat5)) & 4294967295L), (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (yr9Var3.e() >> 32)))) << 32) | (((long) Float.floatToRawIntBits(fX0)) & 4294967295L), 0.0f, null, SyslogConstants.LOG_CLOCK);
                }
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ g90(long j, float f, float f2, long j2) {
        this.c = j;
        this.d = f;
        this.f = f2;
        this.e = j2;
    }

    public /* synthetic */ g90(long j, float f, long j2, float f2) {
        this.c = j;
        this.d = f;
        this.e = j2;
        this.f = f2;
    }
}
