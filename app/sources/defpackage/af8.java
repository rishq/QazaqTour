package defpackage;

import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class af8 implements Function0 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ hb1 c;

    public /* synthetic */ af8(hb1 hb1Var, byte b) {
        this.b = b;
        this.c = hb1Var;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.b;
        hb1 hb1Var = this.c;
        switch (b) {
            case 0:
                return Boolean.valueOf(((Number) hb1Var.e()).floatValue() > 0.0f);
            default:
                return Float.valueOf((float) Math.pow(1.0f - ((Number) hb1Var.e()).floatValue(), 2.0d));
        }
    }
}
