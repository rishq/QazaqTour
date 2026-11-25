package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class yxz implements Function0 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ doz c;
    public final /* synthetic */ p900 d;

    public /* synthetic */ yxz(doz dozVar, p900 p900Var, byte b) {
        this.b = b;
        this.c = dozVar;
        this.d = p900Var;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.b) {
            case 0:
                this.c.a(this.d.e);
                break;
            default:
                this.c.a(this.d.e);
                break;
        }
        return Unit.a;
    }
}
