package defpackage;

import com.qazaqtour.qazaqtour.R;
import java.time.Duration;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.FormatStyle;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class qmx {
    public static final vgc b;
    public static final vgc c;
    public final j1e a;

    static {
        mx8 mx8Var = zfx.a;
        k29 k29Var = k29.d;
        Integer numValueOf = Integer.valueOf(R.string.mod_upsell_feature_list_download);
        b = new vgc(iz4.j(numValueOf, Integer.valueOf(R.string.mod_upsell_feature_list_plan), Integer.valueOf(R.string.mod_upsell_feature_list_flyovers), Integer.valueOf(R.string.mod_upsell_feature_list_alerts)), k29Var);
        c = new vgc(iz4.j(Integer.valueOf(R.string.mod_upsell_feature_list_build), Integer.valueOf(R.string.upsell_feature_list_plant_lens), Integer.valueOf(R.string.mod_upsell_feature_list_explore), numValueOf), i29.d);
    }

    public qmx(j1e j1eVar) {
        j1eVar.getClass();
        this.a = j1eVar;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x001b  */
    /* JADX WARN: Code duplicated, block: B:48:0x0109  */
    public static x0 a(rkx rkxVar, rkx rkxVar2) {
        boolean z;
        voy voyVarG;
        if (Intrinsics.f(rkxVar.c, pkx.INSTANCE)) {
            z = true;
        } else {
            qkx qkxVar = rkxVar.c;
            if ((qkxVar instanceof kkx) && ((kkx) qkxVar).a) {
                z = true;
            } else {
                z = false;
            }
        }
        String strK = rkxVar2 != null ? mri.K(rkxVar2) : null;
        if (rkxVar2 != null && rkxVar2.k && strK != null) {
            ZonedDateTime zonedDateTime = rkxVar2.a;
            zonedDateTime.getClass();
            int i = z ? R.string.manage_subscription_banner_upcoming_promo_plan : R.string.manage_subscription_banner_upcoming_promo_renewal;
            apy apyVar = new apy(strK);
            String str = zonedDateTime.format(DateTimeFormatter.ofLocalizedDate(FormatStyle.MEDIUM));
            str.getClass();
            return new fx(dpy.g(i, apyVar, new apy(str)));
        }
        if (z) {
            Duration durationBetween = Duration.between(ZonedDateTime.now(), rkxVar.a);
            long jC = gmk.c(durationBetween.toHours() / 24.0d);
            if (jC > 2) {
                return new hx(jC, jC - 2);
            }
            return jC > 0 ? new gx(jC, R.plurals.manage_subscription_banner_trial_days) : new gx(durationBetween.toHours(), R.plurals.manage_subscription_banner_trial_hours);
        }
        if (rkxVar.k) {
            hkx hkxVar = rkxVar.d;
            a20 a20Var = hkxVar.d;
            String str2 = hkxVar.b;
            int i2 = a20Var instanceof t10 ? R.string.manage_subscription_banner_promo_monthly : R.string.manage_subscription_banner_promo;
            Double d = hkxVar.f;
            if (d != null) {
                double dDoubleValue = d.doubleValue();
                String strK2 = mri.K(rkxVar);
                if (strK2 != null) {
                    apy apyVar2 = new apy(strK2);
                    apy apyVar3 = new apy(mri.I(dDoubleValue, str2));
                    apy apyVar4 = new apy(mri.I(hkxVar.a, str2));
                    ZonedDateTime zonedDateTime2 = rkxVar.i;
                    zonedDateTime2.getClass();
                    String str3 = zonedDateTime2.format(DateTimeFormatter.ofLocalizedDate(FormatStyle.MEDIUM));
                    str3.getClass();
                    voyVarG = dpy.g(i2, apyVar2, apyVar3, apyVar4, new apy(str3));
                } else {
                    voyVarG = null;
                }
            } else {
                voyVarG = null;
            }
            if (voyVarG != null) {
                return new fx(voyVarG);
            }
        }
        return null;
    }

    public static xdq b(jeq jeqVar, nnx nnxVar) {
        Integer num;
        int i;
        int i2;
        Integer num2;
        Integer num3;
        Integer numValueOf;
        Integer numValueOf2 = Integer.valueOf(R.string.manage_subscription_switch_to_plus_helper);
        boolean zEquals = jeqVar.equals(eeq.a);
        int i3 = R.string.manage_subscription_switch_to_peak;
        if (zEquals) {
            Integer numValueOf3 = Integer.valueOf(R.string.manage_subscription_compare_plans_a11y_click_label);
            if (Intrinsics.f(nnxVar, lnx.INSTANCE)) {
                numValueOf = Integer.valueOf(R.string.manage_subscription_switch_to_plus);
            } else {
                if (!Intrinsics.f(nnxVar, mnx.INSTANCE)) {
                    k530.a();
                    return null;
                }
                numValueOf2 = Integer.valueOf(R.string.manage_subscription_either_plan_cancellation_helper);
                numValueOf = Integer.valueOf(R.string.manage_subscription_switch_to_peak);
            }
            num3 = numValueOf3;
            num = numValueOf2;
            num2 = numValueOf;
            i = R.string.manage_subscription_resume_subscription;
            i2 = R.string.manage_subscription_resume_subscription_a11y_click_label;
        } else {
            if (jeqVar.equals(geq.a)) {
                Integer numValueOf4 = Integer.valueOf(R.string.manage_subscription_stay_with_peak_helper);
                i = R.string.manage_subscription_stay_with_peak;
                num = numValueOf4;
            } else if (jeqVar.equals(heq.a) || jeqVar.equals(ieq.a)) {
                if (Intrinsics.f(nnxVar, lnx.INSTANCE)) {
                    i3 = R.string.manage_subscription_switch_to_plus;
                } else {
                    if (!Intrinsics.f(nnxVar, mnx.INSTANCE)) {
                        k530.a();
                        return null;
                    }
                    numValueOf2 = Integer.valueOf(R.string.manage_subscription_switch_to_peak_helper);
                }
                num = numValueOf2;
                i = i3;
            } else {
                if (!jeqVar.equals(feq.a)) {
                    k530.a();
                    return null;
                }
                i2 = R.string.manage_subscription_resubscribe_a11y_click_label;
                num2 = null;
                num3 = null;
                num = null;
                i = R.string.manage_subscription_resubscribe;
            }
            num2 = null;
            num3 = null;
            i2 = R.string.manage_subscription_compare_plans_a11y_click_label;
        }
        return new xdq(i, i2, num2, num3, num);
    }

    public static wdq c(rkx rkxVar, cpy cpyVar) {
        jeq jeqVar;
        oa3 oa3Var;
        cpy voyVar;
        vgc vgcVar;
        qkx qkxVar = rkxVar.c;
        ZonedDateTime zonedDateTime = rkxVar.a;
        qkxVar.getClass();
        boolean zEquals = qkxVar.equals(pkx.INSTANCE);
        eeq eeqVar = eeq.a;
        heq heqVar = heq.a;
        ieq ieqVar = ieq.a;
        feq feqVar = feq.a;
        geq geqVar = geq.a;
        if (zEquals) {
            jeqVar = ieqVar;
        } else if (qkxVar.equals(okx.INSTANCE)) {
            jeqVar = heqVar;
        } else if (qkxVar instanceof kkx) {
            jeqVar = eeqVar;
        } else if (qkxVar.equals(nkx.INSTANCE)) {
            jeqVar = geqVar;
        } else {
            if (!qkxVar.equals(mkx.INSTANCE)) {
                k530.a();
                return null;
            }
            jeqVar = feqVar;
        }
        nnx nnxVar = rkxVar.b;
        if (jeqVar.equals(eeqVar)) {
            zonedDateTime.getClass();
            String str = zonedDateTime.format(DateTimeFormatter.ofLocalizedDate(FormatStyle.MEDIUM));
            str.getClass();
            oa3Var = new oa3(R.string.manage_subscription_expires_date, str, true);
        } else if (jeqVar.equals(geqVar)) {
            zonedDateTime.getClass();
            String str2 = zonedDateTime.format(DateTimeFormatter.ofLocalizedDate(FormatStyle.MEDIUM));
            str2.getClass();
            oa3Var = new oa3(R.string.manage_subscription_begins_date, str2, false);
        } else if (jeqVar.equals(heqVar)) {
            zonedDateTime.getClass();
            String str3 = zonedDateTime.format(DateTimeFormatter.ofLocalizedDate(FormatStyle.MEDIUM));
            str3.getClass();
            oa3Var = new oa3(R.string.manage_subscription_renews_date, str3, false);
        } else if (jeqVar.equals(ieqVar)) {
            zonedDateTime.getClass();
            String str4 = zonedDateTime.format(DateTimeFormatter.ofLocalizedDate(FormatStyle.MEDIUM));
            str4.getClass();
            oa3Var = new oa3(R.string.manage_subscription_bills_date, str4, false);
        } else {
            if (!jeqVar.equals(feqVar)) {
                k530.a();
                return null;
            }
            zonedDateTime.getClass();
            String str5 = zonedDateTime.format(DateTimeFormatter.ofLocalizedDate(FormatStyle.MEDIUM));
            str5.getClass();
            oa3Var = new oa3(R.string.manage_subscription_expired_date, str5, false);
        }
        oa3 oa3Var2 = oa3Var;
        if (cpyVar == null) {
            hkx hkxVar = rkxVar.d;
            double d = hkxVar.a;
            String str6 = hkxVar.b;
            a20 a20Var = hkxVar.d;
            str6.getClass();
            a20Var.getClass();
            voyVar = a20Var instanceof t10 ? new voy(R.string.mod_upsell_monthly_pricing_standard_offer, new apy(mri.I(d, str6))) : new voy(R.string.mod_upsell_default_pricing_standard_offer, new apy(mri.I(d, str6)), new apy(mri.G(d, str6)));
        } else {
            voyVar = cpyVar;
        }
        i1r i1rVarZ = chj.Z(nnxVar);
        boolean z = !jeqVar.equals(geqVar);
        xdq xdqVarB = b(jeqVar, nnxVar);
        if (Intrinsics.f(nnxVar, lnx.INSTANCE)) {
            vgcVar = c;
        } else {
            if (!Intrinsics.f(nnxVar, mnx.INSTANCE)) {
                k530.a();
                return null;
            }
            vgcVar = b;
        }
        return new wdq(nnxVar, jeqVar, i1rVarZ, oa3Var2, voyVar, z, new ydq(xdqVarB, vgcVar), rkxVar.e, jeqVar.equals(feqVar) ? null : h(rkxVar.h));
    }

    public static ae9 d(smx smxVar, jk4 jk4Var) {
        Integer numValueOf;
        smxVar.getClass();
        boolean z = jk4Var instanceof ijx;
        int i = R.string.help_downgrade_peak_to_plus_url;
        if (z) {
            if (!((ijx) jk4Var).b) {
                i = R.string.help_renew_subscription_url;
            }
            numValueOf = Integer.valueOf(i);
        } else if (jk4Var.equals(ejx.b)) {
            numValueOf = Integer.valueOf(R.string.help_turn_off_auto_renew_url);
        } else if (jk4Var.equals(ljx.b)) {
            numValueOf = Integer.valueOf(R.string.help_upgrading_plus_to_peak_url);
        } else {
            numValueOf = jk4Var.equals(gjx.b) ? Integer.valueOf(R.string.help_downgrade_peak_to_plus_url) : null;
        }
        if (numValueOf != null) {
            int iIntValue = numValueOf.intValue();
            int i2 = pmx.a[smxVar.ordinal()];
            if (i2 == 1) {
                ae9 ae9Var = wd9.a;
                return new ae9(R.string.manage_subscription_cross_platform_title_ios, R.string.manage_subscription_cross_platform_description_ios, R.string.manage_subscription_cross_platform_cta, Integer.valueOf(R.string.manage_subscription_cross_platform_dismiss), new sd9(iIntValue, false));
            }
            if (i2 == 2) {
                return wd9.a;
            }
        }
        return null;
    }

    public static omx e(omx omxVar, jk4 jk4Var) {
        omxVar.getClass();
        return omx.c(omxVar, null, null, false, new xqr(null, jk4Var), true, false, null, false, null, 487);
    }

    public static omx f(omx omxVar) {
        omxVar.getClass();
        return omx.c(omxVar, null, xd9.a, false, null, false, false, null, false, null, 485);
    }

    public static omx g(omx omxVar, boolean z) {
        omxVar.getClass();
        ceq ceqVar = omxVar.b;
        beq beqVar = ceqVar instanceof beq ? (beq) ceqVar : null;
        return omx.c(omxVar, new aeq(beqVar != null ? beqVar.a : null), null, false, null, false, z, null, false, null, 478);
    }

    public static bpy h(smx smxVar) {
        int i;
        int i2 = pmx.a[smxVar.ordinal()];
        if (i2 == 1) {
            i = R.string.manage_subscription_platform_apple;
        } else if (i2 == 2) {
            i = R.string.manage_subscription_platform_recurly;
        } else {
            if (i2 != 3) {
                k530.a();
                return null;
            }
            i = R.string.manage_subscription_platform_google;
        }
        return new bpy(i);
    }

    public static omx i(omx omxVar, boolean z) {
        omxVar.getClass();
        return omx.c(omxVar, null, null, z, null, false, false, null, false, null, 491);
    }
}
