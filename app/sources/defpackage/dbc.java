package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class dbc implements Function1 {
    public final /* synthetic */ byte b = 0;
    public final /* synthetic */ float c;
    public final /* synthetic */ float d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ dbc(float f, float f2, fqw fqwVar, uhl uhlVar) {
        this.c = f;
        this.d = f2;
        this.e = fqwVar;
        this.f = uhlVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = this.b;
        float f = this.d;
        Object obj2 = this.f;
        float f2 = this.c;
        Object obj3 = this.e;
        switch (b) {
            case 0:
                float fC = ixr.c(Float.intBitsToFloat((int) (((z1o) obj).a >> 32)) - (f2 / 2.0f), 0.0f, f);
                float f3 = fbc.a;
                ((fqw) obj3).h(fC);
                ((Function1) ((uhl) obj2).getValue()).invoke(Float.valueOf(fC));
                return Unit.a;
            default:
                v71 v71Var = (v71) obj3;
                els elsVar = (els) obj2;
                dvh dvhVar = (dvh) obj;
                dvhVar.getClass();
                if (!Intrinsics.b(f2, (Float) elsVar.b)) {
                    v71Var.j();
                    float f4 = (1.0f - f) * f2;
                    o41.d(v71Var, new jeo(cn1.e((((long) Float.floatToRawIntBits(f2 - f4)) << 32) | (((long) Float.floatToRawIntBits(0.0f)) & 4294967295L), (((long) Float.floatToRawIntBits(f4)) << 32) | (((long) Float.floatToRawIntBits(f2)) & 4294967295L))));
                    elsVar.b = Float.valueOf(f2);
                }
                rt60 rt60Var = dvhVar.b.c;
                long jO = rt60Var.o();
                rt60Var.k().q();
                try {
                    ((s0f) rt60Var.b).i(v71Var, 0);
                    dvhVar.a();
                    return Unit.a;
                } finally {
                    u.D(rt60Var, jO);
                }
        }
    }

    public /* synthetic */ dbc(v71 v71Var, float f, els elsVar, float f2) {
        this.e = v71Var;
        this.c = f;
        this.f = elsVar;
        this.d = f2;
    }
}
