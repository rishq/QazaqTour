package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class yiw implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ pr4 c;
    public final /* synthetic */ int d;
    public final /* synthetic */ float e;
    public final /* synthetic */ Function1 f;
    public final /* synthetic */ Function0 g;

    public /* synthetic */ yiw(pr4 pr4Var, int i, float f, Function1 function1, Function0 function0, byte b) {
        this.b = b;
        this.c = pr4Var;
        this.d = i;
        this.e = f;
        this.f = function1;
        this.g = function0;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i;
        switch (this.b) {
            case 0:
                float fFloatValue = ((Float) obj).floatValue();
                pr4 pr4Var = this.c;
                float fC = ixr.c(fFloatValue, ((Number) pr4Var.f()).floatValue(), ((Number) pr4Var.l()).floatValue());
                int i2 = this.d;
                boolean z = false;
                if (i2 > 0 && (i = i2 + 1) >= 0) {
                    float fAbs = fC;
                    float f = fAbs;
                    int i3 = 0;
                    while (true) {
                        float fV = p45.V(((Number) pr4Var.f()).floatValue(), ((Number) pr4Var.l()).floatValue(), i3 / i);
                        float f2 = fV - fC;
                        if (Math.abs(f2) <= fAbs) {
                            fAbs = Math.abs(f2);
                            f = fV;
                        }
                        if (i3 != i) {
                            i3++;
                        } else {
                            fC = f;
                        }
                    }
                }
                if (fC != this.e) {
                    this.f.invoke(Float.valueOf(fC));
                    Function0 function0 = this.g;
                    if (function0 != null) {
                        function0.invoke();
                    }
                    z = true;
                }
                return Boolean.valueOf(z);
            default:
                miv mivVar = (miv) obj;
                mivVar.getClass();
                yiw yiwVar = new yiw(this.c, this.d, this.e, this.f, this.g, (byte) 0);
                dgh[] dghVarArr = jiv.a;
                mivVar.d(vhv.i, new j7(null, yiwVar));
                return Unit.a;
        }
    }
}
