package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class i8a implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Long c;

    public /* synthetic */ i8a(Long l, byte b) {
        this.b = b;
        this.c = l;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = this.b;
        Long l = this.c;
        switch (b) {
            case 0:
                bih bihVar = (bih) obj;
                bihVar.getClass();
                bihVar.d1(l);
                break;
            case 1:
                bih bihVar2 = (bih) obj;
                bihVar2.getClass();
                bihVar2.d1(l);
                break;
            default:
                wq10 wq10Var = (wq10) obj;
                wq10Var.getClass();
                wq10Var.setReiMemberId(l);
                break;
        }
        return Unit.a;
    }
}
