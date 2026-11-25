package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class ukv implements Function0 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ blv c;

    public /* synthetic */ ukv(blv blvVar, byte b) {
        this.b = b;
        this.c = blvVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.b) {
            case 0:
                blv.C6(this.c, "auth initiation failed", null, 5);
                break;
            default:
                blv.C6(this.c, "auth token exchange failed", null, 5);
                break;
        }
        return Unit.a;
    }
}
