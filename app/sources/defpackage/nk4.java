package defpackage;

import ch.qos.logback.core.net.SyslogConstants;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class nk4 implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ long c;
    public final /* synthetic */ float d;
    public final /* synthetic */ long e;

    public /* synthetic */ nk4(float f, long j, long j2, byte b) {
        this.b = b;
        this.d = f;
        this.c = j;
        this.e = j2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = this.b;
        long j = this.e;
        long j2 = this.c;
        char c = ' ';
        long j3 = 4294967295L;
        float f = this.d;
        switch (b) {
            case 0:
                yr9 yr9Var = (yr9) obj;
                yr9Var.getClass();
                float fX0 = yr9Var.x0(f);
                int iIntBitsToFloat = ((int) (Float.intBitsToFloat((int) (yr9Var.e() >> 32)) / fX0)) + 1;
                int iIntBitsToFloat2 = ((int) (Float.intBitsToFloat((int) (yr9Var.e() & 4294967295L)) / fX0)) + 1;
                int i = 0;
                while (i < iIntBitsToFloat2) {
                    int i2 = 0;
                    while (i2 < iIntBitsToFloat) {
                        char c2 = c;
                        long j4 = j3;
                        yr9 yr9Var2 = yr9Var;
                        float f2 = fX0;
                        yr9.o0(yr9Var2, (i + i2) % 2 == 0 ? j2 : j, (((long) Float.floatToRawIntBits(i2 * fX0)) << c2) | (((long) Float.floatToRawIntBits(i * fX0)) & j4), (((long) Float.floatToRawIntBits(f2)) << c2) | (((long) Float.floatToRawIntBits(f2)) & j4), 0.0f, null, null, SyslogConstants.LOG_CLOCK);
                        i2++;
                        yr9Var = yr9Var2;
                        fX0 = f2;
                        c = c2;
                        j3 = j4;
                    }
                    i++;
                    c = c;
                }
                break;
            case 1:
                yr9 yr9Var3 = (yr9) obj;
                yr9Var3.getClass();
                float fIntBitsToFloat = Float.intBitsToFloat((int) (yr9Var3.e() & 4294967295L)) * 0.075f;
                float f3 = fIntBitsToFloat / 2.0f;
                yr9.J0(yr9Var3, this.c, (Float.intBitsToFloat((int) (yr9Var3.e() & 4294967295L)) / 2.0f) - f3, 0L, 0.0f, new tdx(fIntBitsToFloat, 0.0f, 2, 0, null, 26), 108);
                yr9.g0(yr9Var3, this.e, 270.0f, f * 360.0f, (((long) Float.floatToRawIntBits(f3)) << 32) | (((long) Float.floatToRawIntBits(f3)) & 4294967295L), (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (yr9Var3.e() >> 32)) - fIntBitsToFloat)) << 32) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (yr9Var3.e() & 4294967295L)) - fIntBitsToFloat)) & 4294967295L), 0.0f, new tdx(fIntBitsToFloat, 0.0f, 2, 0, null, 26), 832);
                break;
            case 2:
                yr9 yr9Var4 = (yr9) obj;
                yr9Var4.getClass();
                if (f < 1.0f) {
                    long j5 = this.c;
                    if (f > 0.0f && f < 1.0f) {
                        yr9.o0(yr9Var4, j5, 0L, (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (yr9Var4.e() >> 32)) * f)) << 32) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (yr9Var4.e() & 4294967295L)))) & 4294967295L), 0.0f, null, null, 122);
                        yr9.o0(yr9Var4, this.e, (((long) Float.floatToRawIntBits(0.0f)) & 4294967295L) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (yr9Var4.e() >> 32)) * f)) << 32), (((long) Float.floatToRawIntBits((1.0f - f) * Float.intBitsToFloat((int) (yr9Var4.e() >> 32)))) << 32) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (yr9Var4.e() & 4294967295L)))) & 4294967295L), 0.0f, null, null, SyslogConstants.LOG_CLOCK);
                    } else if (f == 0.0f) {
                        yr9.o0(yr9Var4, j5, 0L, yr9Var4.e(), 0.0f, null, null, 122);
                    }
                }
                break;
            case 3:
                yr9 yr9Var5 = (yr9) obj;
                float fIntBitsToFloat2 = Float.intBitsToFloat((int) (yr9Var5.e() & 4294967295L));
                mgr.e(yr9Var5, 1.0f, j2, fIntBitsToFloat2);
                mgr.e(yr9Var5, f, j, fIntBitsToFloat2);
                break;
            default:
                yr9 yr9Var6 = (yr9) obj;
                yr9Var6.getClass();
                float fX1 = yr9Var6.x0(k220.d);
                yr9.J0(yr9Var6, this.c, (bhw.d(yr9Var6.e()) - fX1) / 2.0f, 0L, 0.0f, new tdx(fX1, 0.0f, 0, 0, null, 30), 108);
                if (f > 0.0f) {
                    float f4 = fX1 / 2.0f;
                    long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(f4)) << 32) | (((long) Float.floatToRawIntBits(f4)) & 4294967295L);
                    float fIntBitsToFloat3 = Float.intBitsToFloat((int) (yr9Var6.e() >> 32)) - fX1;
                    float fIntBitsToFloat4 = Float.intBitsToFloat((int) (yr9Var6.e() & 4294967295L)) - fX1;
                    yr9.g0(yr9Var6, this.e, -90.0f, f * 360.0f, jFloatToRawIntBits, (Float.floatToRawIntBits(fIntBitsToFloat3) << 32) | (Float.floatToRawIntBits(fIntBitsToFloat4) & 4294967295L), 0.0f, new tdx(fX1, 0.0f, 0, 0, null, 30), 832);
                }
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ nk4(long j, float f, long j2, byte b) {
        this.b = b;
        this.c = j;
        this.d = f;
        this.e = j2;
    }
}
