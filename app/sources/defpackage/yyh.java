package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class yyh implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ m4f c;
    public final /* synthetic */ zyh d;

    public /* synthetic */ yyh(m4f m4fVar, zyh zyhVar, byte b) {
        this.b = b;
        this.c = m4fVar;
        this.d = zyhVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = this.b;
        zyh zyhVar = this.d;
        m4f m4fVar = this.c;
        hb1 hb1Var = (hb1) obj;
        switch (b) {
            case 0:
                m4fVar.f(((Number) hb1Var.e()).floatValue());
                zyhVar.c.invoke();
                break;
            default:
                m4fVar.f(((Number) hb1Var.e()).floatValue());
                zyhVar.c.invoke();
                break;
        }
        return Unit.a;
    }
}
