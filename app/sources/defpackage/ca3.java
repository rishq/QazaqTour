package defpackage;

import com.alltrails.alltrails.R;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class ca3 {
    public final fpe a;

    public ca3(fpe fpeVar) {
        fpeVar.getClass();
        this.a = fpeVar;
    }

    public static aa3 c(aa3 aa3Var, boolean z) {
        aa3Var.getClass();
        if (aa3Var instanceof dfc) {
            dfc dfcVar = (dfc) aa3Var;
            gfc gfcVar = dfcVar.f;
            bcc bccVarA = bcc.a(gfcVar.a, z);
            bcc bccVar = gfcVar.b;
            gfc gfcVar2 = new gfc(bccVarA, bccVar != null ? bcc.a(bccVar, z) : null);
            nnx nnxVar = dfcVar.b;
            cpy cpyVar = dfcVar.c;
            cpy cpyVar2 = dfcVar.d;
            List list = dfcVar.e;
            nnxVar.getClass();
            list.getClass();
            return new dfc(nnxVar, cpyVar, cpyVar2, list, gfcVar2);
        }
        if (aa3Var instanceof fec) {
            fec fecVar = (fec) aa3Var;
            gfc gfcVar3 = fecVar.f;
            bcc bccVarA2 = bcc.a(gfcVar3.a, z);
            bcc bccVar2 = gfcVar3.b;
            gfc gfcVar4 = new gfc(bccVarA2, bccVar2 != null ? bcc.a(bccVar2, z) : null);
            nnx nnxVar2 = fecVar.b;
            cpy cpyVar3 = fecVar.c;
            cpy cpyVar4 = fecVar.d;
            List list2 = fecVar.e;
            nnxVar2.getClass();
            list2.getClass();
            return new fec(nnxVar2, cpyVar3, cpyVar4, list2, gfcVar4);
        }
        if (!(aa3Var instanceof jec)) {
            return aa3Var;
        }
        jec jecVar = (jec) aa3Var;
        gfc gfcVar5 = jecVar.g;
        bcc bccVarA3 = bcc.a(gfcVar5.a, z);
        bcc bccVar3 = gfcVar5.b;
        gfc gfcVar6 = new gfc(bccVarA3, bccVar3 != null ? bcc.a(bccVar3, z) : null);
        nnx nnxVar3 = jecVar.b;
        cpy cpyVar5 = jecVar.c;
        cpy cpyVar6 = jecVar.d;
        cpy cpyVar7 = jecVar.e;
        List list3 = jecVar.f;
        cpyVar5.getClass();
        cpyVar6.getClass();
        list3.getClass();
        return new jec(nnxVar3, cpyVar5, cpyVar6, cpyVar7, list3, gfcVar6);
    }

    public final bec a(ffc ffcVar) {
        ffcVar.getClass();
        boolean z = ffcVar instanceof efc;
        qdc qdcVar = hdc.a;
        fpe fpeVar = this.a;
        if (z) {
            efc efcVar = (efc) ffcVar;
            nnx nnxVar = efcVar.a;
            j2t j2tVar = efcVar.c;
            apy apyVar = new apy(ba3.a[j2tVar.a.ordinal()] == 1 ? "30" : "");
            return new aec(new dfc(efcVar.a, dpy.e(R.string.subscription_retention_discount_title, apyVar), dpy.e(efcVar.b ? R.string.subscription_retention_discount_subtitle_plus_trial : R.string.subscription_retention_discount_subtitle_plus, apyVar), fpeVar.a(nnxVar), new gfc(new bcc(dpy.e(R.string.subscription_retention_discount_claim_discount, apyVar), new bpy(R.string.subscription_retention_discount_claim_discount_click_label), new jdc(j2tVar), false), new bcc(dpy.e(R.string.subscription_retention_cancel_button, bti.S(nnxVar)), new bpy(R.string.subscription_retention_cancel_button_click_label), qdcVar, false))));
        }
        boolean z2 = ffcVar instanceof gec;
        kdc kdcVar = kdc.a;
        if (z2) {
            gec gecVar = (gec) ffcVar;
            nnx nnxVar2 = gecVar.a;
            uoy uoyVarE = dpy.e(R.string.subscription_retention_title, bti.S(nnxVar2));
            voy voyVar = new voy(R.string.subscription_retention_subtitle, (cpy[]) Arrays.copyOf(new cpy[]{bti.S(nnxVar2), dpy.f(gecVar.b)}, 2));
            List listA = fpeVar.a(nnxVar2);
            uoy uoyVarE2 = dpy.e(R.string.subscription_retention_cancel_button, bti.S(nnxVar2));
            bpy bpyVar = new bpy(R.string.subscription_retention_cancel_button_click_label);
            if (!gecVar.c) {
                qdcVar = fdc.a;
            }
            return new aec(new fec(nnxVar2, uoyVarE, voyVar, listA, new gfc(new bcc(uoyVarE2, bpyVar, qdcVar, false), new bcc(new bpy(R.string.subscription_retention_dismiss_button), new bpy(R.string.subscription_retention_dismiss_button_click_label), kdcVar, false))));
        }
        if (ffcVar instanceof afc) {
            afc afcVar = (afc) ffcVar;
            nnx nnxVar3 = afcVar.a;
            return new aec(new zec(nnxVar3, dpy.e(R.string.subscription_retention_title, bti.S(nnxVar3)), new voy(R.string.subscription_retention_subtitle, (cpy[]) Arrays.copyOf(new cpy[]{bti.S(nnxVar3), dpy.f(afcVar.b)}, 2)), fpeVar.a(nnxVar3), new gfc(new bcc(dpy.e(R.string.subscription_retention_cancel_button, bti.S(nnxVar3)), new bpy(R.string.subscription_retention_cancel_button_click_label), new gdc(afcVar.c), false), new bcc(new bpy(R.string.subscription_retention_dismiss_button), new bpy(R.string.subscription_retention_dismiss_button_click_label), kdcVar, false))));
        }
        cpy cpyVarI = null;
        if (ffcVar instanceof kec) {
            k7b k7bVar = ((kec) ffcVar).a;
            if (k7bVar != null) {
                if (k7bVar instanceof g7b) {
                    return new aec(b((g7b) k7bVar));
                }
                if (k7bVar instanceof j7b) {
                    return zdc.b;
                }
            }
            k530.a();
            return null;
        }
        if (!(ffcVar instanceof wec)) {
            if (ffcVar instanceof sec) {
                nnx nnxVar4 = ((sec) ffcVar).a;
                return new aec(new rec(nnxVar4, new bpy(R.string.feature_benefits_entry_banner_get_the_most), new bpy(R.string.feature_benefits_peace_of_mind), fpeVar.a(nnxVar4), new gfc(new bcc(new bpy(R.string.feature_benefits_upgrade_to_plus), new bpy(R.string.manage_subscription_resubscribe_a11y_click_label), mdc.a, false))));
            }
            if (ffcVar instanceof oec) {
                nnx nnxVar5 = ((oec) ffcVar).a;
                return new aec(new nec(nnxVar5, new bpy(R.string.feature_benefits_entry_banner_get_the_most), new bpy(R.string.feature_benefits_peace_of_mind), fpeVar.a(nnxVar5)));
            }
            k530.a();
            return null;
        }
        wec wecVar = (wec) ffcVar;
        nnx nnxVar6 = wecVar.a;
        bpy bpyVar2 = new bpy(R.string.feature_benefits_entry_banner_keep_exploring);
        long j = wecVar.b;
        int iA = gmk.a(j / 24.0d);
        if (j <= 720) {
            if (j > 12) {
                cpyVarI = dpy.i(R.plurals.feature_benefits_entry_banner_days, iA, dpy.f(String.valueOf(iA)));
            } else {
                cpyVarI = j > 0 ? dpy.i(R.plurals.feature_benefits_entry_banner_hours, (int) j, dpy.f(String.valueOf(j))) : new bpy(R.string.feature_benefits_entry_banner_less_than_hour);
            }
        }
        return new aec(new vec(nnxVar6, bpyVar2, cpyVarI, new bpy(R.string.feature_benefits_keep_offline_maps), fpeVar.a(wecVar.a), new gfc(new bcc(new bpy(R.string.manage_subscription_resume_subscription), new bpy(R.string.manage_subscription_resume_subscription_a11y_click_label), ndc.a, false), new bcc(new bpy(R.string.manage_subscription_switch_to_peak), new bpy(R.string.manage_subscription_compare_plans_a11y_click_label), pdc.a, false))));
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0035  */
    public final jec b(g7b g7bVar) {
        boolean z;
        g7bVar.getClass();
        b20 b20Var = y20.Companion;
        e20 e20Var = g7bVar.b;
        String str = e20Var.a;
        b20Var.getClass();
        nnx nnxVarC = b20.c(str);
        rkx rkxVar = g7bVar.a;
        nnx nnxVar = rkxVar.b;
        boolean z2 = true;
        apy apyVarF = dpy.f(mri.J(e20Var, true));
        qkx qkxVar = rkxVar.c;
        if (qkxVar != null) {
            if (!(qkxVar instanceof pkx)) {
                if (qkxVar instanceof kkx) {
                    z2 = ((kkx) qkxVar).a;
                } else {
                    z = false;
                }
            }
            z = z2;
        } else {
            z = false;
        }
        xs4 xs4Var = new xs4(nnxVar, apyVarF, nnxVarC, z, zti.B(rkxVar));
        return new jec(nnxVarC, (uoy) xs4Var.d, (uoy) xs4Var.e, (zoy) xs4Var.f, this.a.a(nnxVar), new gfc(new bcc((uoy) xs4Var.g, (bpy) xs4Var.c, new idc(rkxVar.h, e20Var, g7bVar.c, rkxVar.a), false)));
    }
}
