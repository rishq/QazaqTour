package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class rv1 implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ long c;
    public final /* synthetic */ float d;
    public final /* synthetic */ float e;
    public final /* synthetic */ float f;
    public final /* synthetic */ float g;

    public /* synthetic */ rv1(long j, float f, float f2, float f3, float f4, byte b) {
        this.b = b;
        this.c = j;
        this.d = f;
        this.e = f2;
        this.f = f3;
        this.g = f4;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.b) {
            case 0:
                yr9 yr9Var = (yr9) obj;
                yr9Var.getClass();
                yr9.O0(yr9Var, this.c, (((long) Float.floatToRawIntBits(this.e)) & 4294967295L) | (Float.floatToRawIntBits(this.d) << 32), (4294967295L & ((long) Float.floatToRawIntBits(this.g))) | (Float.floatToRawIntBits(this.f) << 32), yr9Var.x0(4.0f), 1, null, 480);
                return Unit.a;
            default:
                jt3 jt3Var = (jt3) obj;
                jt3Var.getClass();
                return jt3Var.a(new rv1(this.c, this.d, this.e, this.f, this.g, (byte) 0));
        }
    }
}
