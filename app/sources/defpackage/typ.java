package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class typ implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ dzp c;
    public final /* synthetic */ ea1 d;

    public /* synthetic */ typ(dzp dzpVar, ea1 ea1Var, byte b) {
        this.b = b;
        this.c = dzpVar;
        this.d = ea1Var;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = this.b;
        ea1 ea1Var = this.d;
        dzp dzpVar = this.c;
        String str = (String) obj;
        str.getClass();
        switch (b) {
            case 0:
                ayz ayzVar = ayz.BookingSheet;
                ayzVar.getClass();
                qd4 qd4Var = dzpVar.f;
                long j = dzpVar.h;
                qd4Var.getClass();
                qd4Var.a.b(new byz(ayzVar, j));
                ea1Var.a(str);
                break;
            default:
                ayz ayzVar2 = ayz.PermitInfoTab;
                ayzVar2.getClass();
                qd4 qd4Var2 = dzpVar.f;
                long j2 = dzpVar.h;
                qd4Var2.getClass();
                qd4Var2.a.b(new byz(ayzVar2, j2));
                ea1Var.a(str);
                break;
        }
        return Unit.a;
    }
}
