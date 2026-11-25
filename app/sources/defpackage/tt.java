package defpackage;

import android.graphics.DashPathEffect;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class tt implements Function1 {
    public final /* synthetic */ byte b = 0;
    public final /* synthetic */ long c;
    public final /* synthetic */ float d;
    public final /* synthetic */ float e;

    public /* synthetic */ tt(float f, float f2, long j) {
        this.d = f;
        this.e = f2;
        this.c = j;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = this.b;
        float f = this.e;
        switch (b) {
            case 0:
                yr9 yr9Var = (yr9) obj;
                yr9Var.getClass();
                yr9.t0(yr9Var, this.c, 0L, 0L, (((long) Float.floatToRawIntBits(f)) << 32) | (4294967295L & ((long) Float.floatToRawIntBits(f))), new tdx(this.d, 0.0f, 0, 0, new w71(new DashPathEffect(new float[]{10.0f, 10.0f}, 0.0f)), 14), 0.0f, 230);
                break;
            default:
                yr9 yr9Var2 = (yr9) obj;
                yr9Var2.getClass();
                long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(0.0f)) & 4294967295L) | (Float.floatToRawIntBits(this.d) << 32);
                long jFloatToRawIntBits2 = (((long) Float.floatToRawIntBits(f)) << 32) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (yr9Var2.e() & 4294967295L)))) & 4294967295L);
                float fIntBitsToFloat = Float.intBitsToFloat((int) (yr9Var2.e() & 4294967295L)) / 2.0f;
                yr9.t0(yr9Var2, this.c, jFloatToRawIntBits, jFloatToRawIntBits2, (((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat)) & 4294967295L), null, 0.0f, 240);
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ tt(long j, float f, float f2) {
        this.c = j;
        this.d = f;
        this.e = f2;
    }
}
