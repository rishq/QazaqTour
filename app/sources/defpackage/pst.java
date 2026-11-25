package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class pst implements Function0 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ qst c;
    public final /* synthetic */ Function0 d;

    public /* synthetic */ pst(qst qstVar, Function0 function0, byte b) {
        this.b = b;
        this.c = qstVar;
        this.d = function0;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.b;
        Function0 function0 = this.d;
        qst qstVar = this.c;
        switch (b) {
            case 0:
                qstVar.c.b(vzd.G(qstVar.d), kf0.ServerError, gf0.Retry);
                function0.invoke();
                break;
            case 1:
                qstVar.c.b(vzd.G(qstVar.d), kf0.NoService, gf0.Retry);
                function0.invoke();
                break;
            default:
                qstVar.c.b(vzd.G(qstVar.d), kf0.NoContent, gf0.ExploreTrails);
                function0.invoke();
                break;
        }
        return Unit.a;
    }
}
