package defpackage;

import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class fj7 implements Function0 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ w5x c;
    public final /* synthetic */ float d;

    public /* synthetic */ fj7(byte b, float f, w5x w5xVar) {
        this.b = b;
        this.c = w5xVar;
        this.d = f;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        float f;
        byte b = this.b;
        float f2 = this.d;
        w5x w5xVar = this.c;
        switch (b) {
            case 0:
                if (((nv20) w5xVar.getValue()).c || ((nv20) w5xVar.getValue()).b) {
                    zfx.b.getClass();
                    f = y29.G;
                } else {
                    f = y29.I + f2;
                }
                return new fp9(f);
            default:
                return Float.valueOf(((Number) w5xVar.getValue()).floatValue() * f2);
        }
    }
}
