package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class h810 implements Function0 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ q810 c;
    public final /* synthetic */ String d;

    public /* synthetic */ h810(q810 q810Var, String str, byte b) {
        this.b = b;
        this.c = q810Var;
        this.d = str;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.b;
        String str = this.d;
        q810 q810Var = this.c;
        switch (b) {
            case 0:
                tfj.i(q810Var.a.a(), "UiAlertEventService", d6e.B("UI Alert consumer for trigger(s) ", str, " subscribed"), null, 12);
                break;
            default:
                tfj.i(q810Var.a.a(), "UiAlertEventService", d6e.B("UI Alert consumer for trigger(s) ", str, " disposed"), null, 12);
                break;
        }
        return Unit.a;
    }
}
