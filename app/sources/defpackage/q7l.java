package defpackage;

import android.graphics.DashPathEffect;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class q7l implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ long c;
    public final /* synthetic */ float d;

    public /* synthetic */ q7l(long j, float f) {
        this.b = (byte) 4;
        this.d = f;
        this.c = j;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = this.b;
        long j = this.c;
        byte b2 = 2;
        float f = this.d;
        switch (b) {
            case 0:
                jt3 jt3Var = (jt3) obj;
                jt3Var.getClass();
                return jt3Var.a(new q7l(j, f, b2));
            case 1:
                jt3 jt3Var2 = (jt3) obj;
                jt3Var2.getClass();
                return jt3Var2.a(new q7l(j, f, (byte) 3));
            case 2:
                yr9 yr9Var = (yr9) obj;
                yr9Var.getClass();
                yr9.O0(yr9Var, this.c, (((long) Float.floatToRawIntBits(0.0f)) & 4294967295L) | (((long) Float.floatToRawIntBits(0.0f)) << 32), (((long) Float.floatToRawIntBits(0.0f)) & 4294967295L) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (yr9Var.e() >> 32)))) << 32), this.d, 0, null, 496);
                return Unit.a;
            case 3:
                yr9 yr9Var2 = (yr9) obj;
                yr9Var2.getClass();
                yr9.O0(yr9Var2, this.c, (((long) Float.floatToRawIntBits(0.0f)) & 4294967295L) | (((long) Float.floatToRawIntBits(0.0f)) << 32), (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (yr9Var2.e() >> 32)))) << 32) | (4294967295L & ((long) Float.floatToRawIntBits(0.0f))), this.d, 0, new w71(new DashPathEffect(new float[]{10.0f, 10.0f}, 0.0f)), 464);
                return Unit.a;
            case 4:
                yr9 yr9Var3 = (yr9) obj;
                yr9Var3.getClass();
                long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(f)) << 32) | (((long) Float.floatToRawIntBits(0.0f)) & 4294967295L);
                float fIntBitsToFloat = Float.intBitsToFloat((int) (yr9Var3.e() & 4294967295L));
                long jFloatToRawIntBits2 = Float.floatToRawIntBits(f);
                yr9.O0(yr9Var3, this.c, jFloatToRawIntBits, (4294967295L & ((long) Float.floatToRawIntBits(fIntBitsToFloat))) | (jFloatToRawIntBits2 << 32), yr9Var3.x0(zi4.g), 0, new w71(new DashPathEffect(new float[]{yr9Var3.x0(zi4.h), yr9Var3.x0(zi4.i)}, 0.0f)), 464);
                return Unit.a;
            case 5:
                jt3 jt3Var3 = (jt3) obj;
                jt3Var3.getClass();
                return jt3Var3.a(new q7l(j, f, (byte) 6));
            default:
                yr9 yr9Var4 = (yr9) obj;
                yr9Var4.getClass();
                yr9.O0(yr9Var4, this.c, (((long) Float.floatToRawIntBits(0.0f)) << 32) | (((long) Float.floatToRawIntBits(0.0f)) & 4294967295L), (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (yr9Var4.e() >> 32)))) << 32) | (4294967295L & ((long) Float.floatToRawIntBits(0.0f))), 0.0f, 0, new w71(new DashPathEffect(new float[]{f, f}, 0.0f)), 472);
                return Unit.a;
        }
    }

    public /* synthetic */ q7l(long j, float f, byte b) {
        this.b = b;
        this.c = j;
        this.d = f;
    }
}
