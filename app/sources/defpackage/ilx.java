package defpackage;

import android.content.Intent;
import com.qazaqtour.feature.subscription.mgmt.ui.SubscriptionManagementActivity;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class ilx implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ SubscriptionManagementActivity c;

    public /* synthetic */ ilx(SubscriptionManagementActivity subscriptionManagementActivity, byte b) {
        this.b = b;
        this.c = subscriptionManagementActivity;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Object objB;
        byte b = this.b;
        SubscriptionManagementActivity subscriptionManagementActivity = this.c;
        byte b2 = 1;
        rk5 rk5Var = (rk5) obj;
        int iIntValue = ((Integer) obj2).intValue();
        switch (b) {
            case 0:
                jlx jlxVar = SubscriptionManagementActivity.d;
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                    bx9 bx9Var = p7j.a;
                    ftg ftgVar = subscriptionManagementActivity.c;
                    if (ftgVar == null) {
                        Intrinsics.l("dependencies");
                        throw null;
                    }
                    isg.b(bx9Var.a((ofy) ftgVar.g), szr.K(-1218489555, wceVar, new ilx(subscriptionManagementActivity, b2)), wceVar, 48);
                } else {
                    wceVar.w0();
                }
                return Unit.a;
            default:
                jlx jlxVar2 = SubscriptionManagementActivity.d;
                wce wceVar2 = (wce) rk5Var;
                if (wceVar2.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                    ss4 ss4Var = ss4.w;
                    ftg ftgVar2 = subscriptionManagementActivity.c;
                    if (ftgVar2 == null) {
                        Intrinsics.l("dependencies");
                        throw null;
                    }
                    Intent intent = subscriptionManagementActivity.getIntent();
                    intent.getClass();
                    t8h t8hVar = u8h.d;
                    try {
                        String stringExtra = intent.getStringExtra("start_destination");
                        if (stringExtra != null) {
                            t8hVar.getClass();
                            objB = t8hVar.b(cn3.V(rgx.Companion.serializer()), stringExtra);
                        } else {
                            objB = null;
                        }
                        break;
                    } catch (Exception unused) {
                    }
                    if (objB == null) {
                        k530.l("Required value was null.");
                        return null;
                    }
                    ss4Var.F(ftgVar2, (rgx) objB, wceVar2, 384);
                } else {
                    wceVar2.w0();
                }
                return Unit.a;
        }
    }
}
