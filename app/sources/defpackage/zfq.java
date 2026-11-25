package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class zfq implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ mgq c;

    public /* synthetic */ zfq(mgq mgqVar, byte b) {
        this.b = b;
        this.c = mgqVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = this.b;
        mgq mgqVar = this.c;
        switch (b) {
            case 0:
                String str = (String) obj;
                str.getClass();
                tfj.k(mgqVar.e.a(), "PlayBillingClientManager", str, null, null, null, 28);
                for (xrr xrrVar : mgqVar.h) {
                    xrrVar.getClass();
                    zrr zrrVar = xrrVar.a;
                    ofy ofyVar = zrrVar.e.a;
                    tfj.b(ofyVar.a(), "PurchasesManagerImpl", "onStoreOpenFailed - ".concat(str), null, 12);
                    tfj.b(ofyVar.a(), "PurchasesManagerImpl", "purchase_store_open_failed", luv.b(pfj.a), 4);
                    vrr vrrVar = zrrVar.h;
                    if (vrrVar != null) {
                        vrrVar.r(new rqr(str));
                    }
                    zrrVar.b();
                }
                break;
            case 1:
                String str2 = (String) obj;
                str2.getClass();
                tfj.b(mgqVar.e.a(), "PlayBillingClientManager", str2, null, 12);
                break;
            case 2:
                String str3 = (String) obj;
                str3.getClass();
                tfj.b(mgqVar.e.a(), "PlayBillingClientManager", str3, null, 12);
                break;
            case 3:
                String str4 = (String) obj;
                str4.getClass();
                tfj.k(mgqVar.e.a(), "PlayBillingClientManager", str4, null, null, null, 28);
                break;
            case 4:
                String str5 = (String) obj;
                str5.getClass();
                tfj.b(mgqVar.e.a(), "PlayBillingClientManager", str5, null, 12);
                break;
            case 5:
                String str6 = (String) obj;
                str6.getClass();
                tfj.b(mgqVar.e.a(), "PlayBillingClientManager", str6, null, 12);
                break;
            default:
                String str7 = (String) obj;
                str7.getClass();
                tfj.k(mgqVar.e.a(), "PlayBillingClientManager", str7, null, null, null, 28);
                break;
        }
        return Unit.a;
    }
}
