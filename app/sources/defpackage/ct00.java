package defpackage;

import android.app.Activity;
import android.content.Intent;
import android.os.Parcelable;
import com.alltrails.alltrails.ui.explore.TrailDetailsActivity;
import com.alltrails.cmty.saving.ui.SaveToListItem;
import com.alltrails.feature.trip.assistant.ui.TripAssistantActivity;
import com.alltrails.infra.plus.upsell.domain.UpsellTrigger;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ct00 implements add {
    public final /* synthetic */ TripAssistantActivity b;

    public ct00(TripAssistantActivity tripAssistantActivity) {
        this.b = tripAssistantActivity;
    }

    @Override // defpackage.add
    public final Object emit(Object obj, Continuation continuation) {
        ow00 ow00Var = (ow00) obj;
        boolean zF = Intrinsics.f(ow00Var, iw00.a);
        TripAssistantActivity tripAssistantActivity = this.b;
        if (zF) {
            uwl uwlVar = tripAssistantActivity.e;
            if (uwlVar == null) {
                Intrinsics.l("navigator");
                throw null;
            }
            uwlVar.a.add(av00.a);
        } else if (Intrinsics.f(ow00Var, kw00.a)) {
            uwl uwlVar2 = tripAssistantActivity.e;
            if (uwlVar2 == null) {
                Intrinsics.l("navigator");
                throw null;
            }
            uwlVar2.c();
        } else if (Intrinsics.f(ow00Var, gw00.a)) {
            uwl uwlVar3 = tripAssistantActivity.e;
            if (uwlVar3 == null) {
                Intrinsics.l("navigator");
                throw null;
            }
            uwlVar3.a.add(yu00.a);
        } else if (Intrinsics.f(ow00Var, nw00.a)) {
            baw bawVar = tripAssistantActivity.g;
            if (bawVar == null) {
                Intrinsics.l("showUpsellUseCase");
                throw null;
            }
            ((car) bawVar).c(tripAssistantActivity, UpsellTrigger.Feature.Paywall.TripAssistantCreateCta, null);
        } else if (ow00Var instanceof jw00) {
            bv00 bv00Var = tripAssistantActivity.d;
            if (bv00Var == null) {
                Intrinsics.l("tripAssistantNavigation");
                throw null;
            }
            long j = ((jw00) ow00Var).a;
            Activity activity = bv00Var.a;
            Intent intent = new Intent(activity, (Class<?>) TrailDetailsActivity.class);
            intent.putExtra("TRAIL_REMOTE_ID", j);
            intent.putExtra("TRAIL_ACTION", (Parcelable) null);
            intent.putExtra("SHOW_CLOSE_NAV_ID", false);
            intent.putExtra("TOOLTIP_ID", (String) null);
            activity.startActivity(intent);
        } else if (ow00Var instanceof lw00) {
            long j2 = ((lw00) ow00Var).a;
            int i = TripAssistantActivity.k;
            jiu jiuVar = tripAssistantActivity.f;
            if (jiuVar == null) {
                Intrinsics.l("saveToListItemClickHandler");
                throw null;
            }
            jiuVar.a(new SaveToListItem(j2, x120.Trail, 0L, 12), vbh.B(tripAssistantActivity.getLifecycle()));
        } else if (ow00Var instanceof mw00) {
            mw00 mw00Var = (mw00) ow00Var;
            String str = mw00Var.a;
            String str2 = mw00Var.b;
            int i2 = TripAssistantActivity.k;
            String websiteHost = ri1.a.c().getWebsiteHost();
            if (StringsKt.T(websiteHost)) {
                websiteHost = "alltrails.com";
            }
            d0f.V0(tripAssistantActivity, null, str2, u.k("https://", websiteHost, "/trip-assistant?taskId=", str, "&utm_campaign=mobile-android"), null, new gl00((byte) 6), new wi00((byte) 11), 18);
        } else {
            if (!(ow00Var instanceof hw00)) {
                k530.a();
                return null;
            }
            bv00 bv00Var2 = tripAssistantActivity.d;
            if (bv00Var2 == null) {
                Intrinsics.l("tripAssistantNavigation");
                throw null;
            }
            hw00 hw00Var = (hw00) ow00Var;
            bv00Var2.b.a(hw00Var.a, hw00Var.b);
        }
        return Unit.a;
    }
}
