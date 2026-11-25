package defpackage;

import com.alltrails.alltrails.ui.ads.InterstitialAdActivity;
import com.alltrails.infra.plus.upsell.domain.UpsellTrigger;
import com.google.android.gms.ads.admanager.AdManagerAdView;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class myg implements add {
    public final /* synthetic */ InterstitialAdActivity b;

    public myg(InterstitialAdActivity interstitialAdActivity) {
        this.b = interstitialAdActivity;
    }

    @Override // defpackage.add
    public final Object emit(Object obj, Continuation continuation) {
        tyg tygVar = (tyg) obj;
        InterstitialAdActivity interstitialAdActivity = this.b;
        hi hiVar = interstitialAdActivity.s;
        if (hiVar == null) {
            Intrinsics.l("binding");
            throw null;
        }
        qbt responseInfo = ((AdManagerAdView) hiVar.c).getResponseInfo();
        hi hiVar2 = interstitialAdActivity.s;
        if (hiVar2 == null) {
            Intrinsics.l("binding");
            throw null;
        }
        String adUnitId = ((AdManagerAdView) hiVar2.c).getAdUnitId();
        String strG = b0f.g(responseInfo);
        Long lM = b0f.m(responseInfo);
        po poVar = new po(lM, adUnitId, strG);
        if (tygVar != null) {
            if (tygVar instanceof ryg) {
                hi hiVar3 = interstitialAdActivity.s;
                if (hiVar3 == null) {
                    Intrinsics.l("binding");
                    throw null;
                }
                AdManagerAdView adManagerAdView = (AdManagerAdView) hiVar3.c;
                adManagerAdView.b(((ryg) tygVar).a);
                adManagerAdView.setAdListener(new lyg(interstitialAdActivity, poVar, (byte) 0));
            } else if (tygVar instanceof syg) {
                vyg vygVarH = interstitialAdActivity.H();
                ftg ftgVar = vygVarH.e;
                gd0 gd0VarB6 = vygVarH.B6();
                gd0VarB6.getClass();
                ((hz0) ftgVar.c).b(new i0t(adUnitId, strG, lM, gd0VarB6));
                interstitialAdActivity.finish();
                baw bawVar = interstitialAdActivity.t;
                if (bawVar == null) {
                    Intrinsics.l("showUpsellUseCase");
                    throw null;
                }
                ((car) bawVar).c(interstitialAdActivity, UpsellTrigger.Generic.InterstitialAdUpsellCta, null);
            }
            return Unit.a;
        }
        k530.a();
        return null;
    }
}
