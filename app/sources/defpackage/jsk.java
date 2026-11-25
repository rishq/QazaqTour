package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class jsk implements Function0 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ foj c;

    public /* synthetic */ jsk(foj fojVar, byte b) {
        this.b = b;
        this.c = fojVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.b) {
            case 0:
                this.c.a(new mrh(), null);
                break;
            case 1:
                this.c.a(new crh(true), null);
                break;
            default:
                this.c.a(new crh(false), null);
                break;
        }
        return Unit.a;
    }
}
