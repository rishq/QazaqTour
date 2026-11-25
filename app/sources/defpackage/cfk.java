package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class cfk implements Function0 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ ihn c;

    public /* synthetic */ cfk(ihn ihnVar, byte b) {
        this.b = b;
        this.c = ihnVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.b;
        ihn ihnVar = this.c;
        switch (b) {
            case 0:
                Unit unit = Unit.a;
                ihnVar.c(unit);
                ihnVar.a();
                return unit;
            default:
                ihnVar.a();
                return Unit.a;
        }
    }
}
