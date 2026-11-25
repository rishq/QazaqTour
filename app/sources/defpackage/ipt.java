package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class ipt implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ float c;
    public final /* synthetic */ float d;

    public /* synthetic */ ipt(float f, float f2, byte b) {
        this.b = b;
        this.c = f;
        this.d = f2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = this.b;
        float f = this.d;
        float f2 = this.c;
        switch (b) {
            case 0:
                jt3 jt3Var = (jt3) obj;
                jt3Var.getClass();
                return jt3Var.c(new dbc(z71.a(), f2, new els(), f));
            default:
                rdt rdtVar = (rdt) obj;
                rdtVar.getClass();
                rdtVar.r(12.0f * f2 * f);
                rdtVar.B(rdtVar.t.b() * 60.0f * f2 * f);
                return Unit.a;
        }
    }
}
