package defpackage;

import com.qazaqtour.qazaqtour.R;
import com.qazaqtour.infra.plus.upsell.domain.UpsellTrigger;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public abstract class yk10 {
    public static final ql10 a() {
        bpy bpyVar = new bpy(R.string.spotlight_upsell_plus_benefits_title);
        mnx mnxVar = mnx.INSTANCE;
        mx8 mx8Var = mx8.a;
        return new ql10(new pl10(isg.H(new ol10(ix8.y, new bpy(R.string.feature_value_prop_title_trail_conditions)), new ol10(dx8.n, new bpy(R.string.feature_value_prop_title_wrong_turn_alerts)), new ol10(ex8.z, new bpy(R.string.feature_value_prop_title_trail_preview_three_d)))), mnxVar, bpyVar);
    }

    public static final bk10 b(nnx nnxVar) {
        if (Intrinsics.f(nnxVar, lnx.INSTANCE)) {
            return zj10.h;
        }
        if (Intrinsics.f(nnxVar, mnx.INSTANCE)) {
            return ak10.h;
        }
        k530.a();
        return null;
    }

    public static final xk10 c(bge bgeVar, UpsellTrigger upsellTrigger) {
        bgeVar.getClass();
        upsellTrigger.getClass();
        if (Intrinsics.f(bgeVar, lee.b) || Intrinsics.f(bgeVar, pfe.b)) {
            return ak10.h;
        }
        if (Intrinsics.f(bgeVar, wee.b)) {
            return ck10.e;
        }
        if (Intrinsics.f(bgeVar, tee.b)) {
            return upsellTrigger == UpsellTrigger.Feature.Paywall.TrailDetailsBackpackingBannerCta ? zj10.h : xj10.e;
        }
        if (Intrinsics.f(bgeVar, efe.b)) {
            return hk10.e;
        }
        if (Intrinsics.f(bgeVar, zfe.b) || Intrinsics.f(bgeVar, qfe.b) || Intrinsics.f(bgeVar, yee.b) || Intrinsics.f(bgeVar, kfe.b)) {
            return jk10.e;
        }
        if (Intrinsics.f(bgeVar, cfe.b)) {
            return fk10.e;
        }
        if (Intrinsics.f(bgeVar, qee.b)) {
            return uj10.e;
        }
        if (Intrinsics.f(bgeVar, afe.b) || Intrinsics.f(bgeVar, nee.b) || Intrinsics.f(bgeVar, ffe.b) || Intrinsics.f(bgeVar, rfe.b)) {
            return gk10.e;
        }
        if (Intrinsics.f(bgeVar, ife.b) || Intrinsics.f(bgeVar, xee.b)) {
            return ik10.e;
        }
        if (Intrinsics.f(bgeVar, tfe.b)) {
            return rk10.e;
        }
        if (Intrinsics.f(bgeVar, vee.b)) {
            return yj10.e;
        }
        if (Intrinsics.f(bgeVar, oee.b)) {
            return tj10.e;
        }
        if (Intrinsics.f(bgeVar, ree.b)) {
            return wj10.e;
        }
        if (Intrinsics.f(bgeVar, zee.b)) {
            return dk10.e;
        }
        if (Intrinsics.f(bgeVar, lfe.b)) {
            return nk10.e;
        }
        if (Intrinsics.f(bgeVar, mfe.b)) {
            return ok10.e;
        }
        if (Intrinsics.f(bgeVar, uee.b)) {
            return vj10.e;
        }
        if (Intrinsics.f(bgeVar, dfe.b)) {
            return vj10.e;
        }
        if (Intrinsics.f(bgeVar, nfe.b)) {
            return pk10.e;
        }
        if (Intrinsics.f(bgeVar, ofe.b)) {
            return qk10.e;
        }
        if (Intrinsics.f(bgeVar, ufe.b)) {
            return sk10.e;
        }
        if (Intrinsics.f(bgeVar, age.b)) {
            return wk10.e;
        }
        if (Intrinsics.f(bgeVar, xfe.b)) {
            return uk10.e;
        }
        if (Intrinsics.f(bgeVar, mee.b)) {
            return sj10.e;
        }
        if (Intrinsics.f(bgeVar, hfe.b)) {
            return lk10.e;
        }
        if (Intrinsics.f(bgeVar, wfe.b)) {
            return tk10.e;
        }
        if (Intrinsics.f(bgeVar, bfe.b)) {
            return ek10.e;
        }
        if (Intrinsics.f(bgeVar, jfe.b)) {
            return mk10.e;
        }
        if (Intrinsics.f(bgeVar, yfe.b)) {
            return vk10.e;
        }
        if (Intrinsics.f(bgeVar, gfe.b)) {
            return kk10.e;
        }
        k530.a();
        return null;
    }

    public static final xk10 d(UpsellTrigger upsellTrigger, nnx nnxVar) {
        xk10 xk10VarC;
        xk10 xk10VarC2;
        upsellTrigger.getClass();
        nnxVar.getClass();
        if ((upsellTrigger instanceof UpsellTrigger.Generic) || (upsellTrigger instanceof UpsellTrigger.GenericWithParams) || Intrinsics.f(upsellTrigger, UpsellTrigger.Unknown.INSTANCE)) {
            return b(nnxVar);
        }
        if (upsellTrigger instanceof UpsellTrigger.Feature) {
            return c(((UpsellTrigger.Feature) upsellTrigger).getB(), upsellTrigger);
        }
        if (upsellTrigger instanceof UpsellTrigger.Behavioral) {
            bge featureDisplayed = ((UpsellTrigger.Behavioral) upsellTrigger).getFeatureDisplayed();
            return (featureDisplayed == null || (xk10VarC2 = c(featureDisplayed, upsellTrigger)) == null) ? b(nnxVar) : xk10VarC2;
        }
        if (!(upsellTrigger instanceof UpsellTrigger.BehavioralWithParams)) {
            k530.a();
            return null;
        }
        UpsellTrigger.Behavioral behavioral = ((UpsellTrigger.BehavioralWithParams.PostNavCachedOfflineMap) ((UpsellTrigger.BehavioralWithParams) upsellTrigger)).c;
        bge featureDisplayed2 = behavioral.getFeatureDisplayed();
        return (featureDisplayed2 == null || (xk10VarC = c(featureDisplayed2, behavioral)) == null) ? b(nnxVar) : xk10VarC;
    }
}
