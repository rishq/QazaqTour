package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class e8a implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ f8a c;

    public /* synthetic */ e8a(f8a f8aVar, byte b) {
        this.b = b;
        this.c = f8aVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = this.b;
        f8a f8aVar = this.c;
        v7a v7aVar = (v7a) obj;
        switch (b) {
            case 0:
                v7aVar.getClass();
                v7aVar.q("is_connection_present", f8aVar.c.toString());
                v7aVar.q("is_airplane_mode", f8aVar.d.toString());
                break;
            default:
                v7aVar.getClass();
                ws10 ws10Var = ((s9) f8aVar.g).a.k;
                ws10Var.getClass();
                if (ws10Var.t()) {
                    v7aVar.q("UserId", String.valueOf(ws10Var.p()));
                    v7aVar.q("UserIsPro", String.valueOf(!ws10Var.s()));
                }
                Unit unit = Unit.a;
                break;
        }
        return Unit.a;
    }
}
