package defpackage;

import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class b6f implements Function0 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ b53 c;

    public /* synthetic */ b6f(b53 b53Var, byte b) {
        this.b = b;
        this.c = b53Var;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        float fFloatValue;
        byte b = this.b;
        b53 b53Var = this.c;
        switch (b) {
            case 0:
                fFloatValue = ((Number) b53Var.c.e()).floatValue();
                break;
            default:
                fFloatValue = ((Number) b53Var.b.e()).floatValue();
                break;
        }
        return Float.valueOf(fFloatValue);
    }
}
