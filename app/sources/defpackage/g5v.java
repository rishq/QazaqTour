package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class g5v implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ fqw c;
    public final /* synthetic */ float d;

    public /* synthetic */ g5v(fqw fqwVar, float f, byte b) {
        this.b = b;
        this.c = fqwVar;
        this.d = f;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        hb1 hb1Var = (hb1) obj;
        switch (this.b) {
            case 0:
                this.c.h(-(((Number) hb1Var.e()).floatValue() * this.d));
                break;
            case 1:
                this.c.h(-(((Number) hb1Var.e()).floatValue() * this.d));
                break;
            case 2:
                this.c.h(((Number) hb1Var.e()).floatValue() * this.d);
                break;
            default:
                this.c.h(((Number) hb1Var.e()).floatValue() * this.d);
                break;
        }
        return Unit.a;
    }
}
