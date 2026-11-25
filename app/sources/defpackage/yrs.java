package defpackage;

import com.qazaqtour.qazaqtour.R;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.FormatStyle;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import kotlin.collections.a;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class yrs implements cj10 {
    public final an10 a;
    public final h1e b;

    public yrs(an10 an10Var, h1e h1eVar) {
        h1eVar.getClass();
        this.a = an10Var;
        this.b = h1eVar;
    }

    @Override // defpackage.cj10
    public final Object a(sp10 sp10Var, y20 y20Var, v9l v9lVar) {
        sp10 sp10VarA0 = s2j.a0(sp10Var, new xrs(y20Var, (byte) 1));
        if (sp10VarA0 instanceof qp10) {
            qp10 qp10Var = (qp10) sp10VarA0;
            qp10Var.c.getClass();
            return qp10.c(qp10Var, null, d3j.x(y20Var, true), null, 5);
        }
        if (sp10VarA0 instanceof rp10) {
            return sp10VarA0;
        }
        k530.a();
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:40:0x0273  */
    /* JADX WARN: Code duplicated, block: B:4:0x000c  */
    @Override // defpackage.cj10
    public final Object b(List list, y20 y20Var, yk6 yk6Var) {
        boolean z;
        boolean z2;
        Object obj;
        xl10 xl10Var;
        Collection collectionA;
        boolean z3;
        xl10 xl10Var2;
        an10 an10Var = this.a;
        boolean z4 = an10Var instanceof zm10;
        if (z4) {
            z = false;
        } else {
            if (!(an10Var instanceof ym10)) {
                k530.a();
                return null;
            }
            if (list.size() > 1) {
                z = true;
            } else {
                z = false;
            }
        }
        rkx rkxVarA = an10Var.a();
        if (!(y20Var instanceof e20) || rkxVarA == null) {
            return op10.b;
        }
        if (z4) {
            e20 e20Var = (e20) y20Var;
            apy apyVar = new apy(mri.J(e20Var, true));
            y20.Companion.getClass();
            mm10 mm10VarT = rzi.T(b20.c(e20Var.a()));
            uoy uoyVarE = dpy.e(R.string.rei_discount_upsell_peak_title, apyVar);
            m10 m10Var = e20Var.b;
            obj = null;
            apy apyVar2 = new apy(m10Var.b.c);
            z2 = false;
            n20 n20Var = e20Var.c;
            um10 um10Var = new um10(uoyVarE, mm10VarT, new rm10(dpy.g(R.string.rei_discount_upsell_peak_upgrade_subtitle, apyVar2, new apy(n20Var.c), apyVar)), dl10.a, 40);
            ul10 ul10Var = new ul10(dpy.e(R.string.rei_discount_upsell_member_discount_tag, apyVar));
            nnx nnxVarC = b20.c(e20Var.a);
            nnxVarC.getClass();
            if (nnxVarC.equals(lnx.INSTANCE)) {
                xl10Var2 = new xl10(iz4.j(eic.RouteAssistant, eic.AdvancedMapLayers, eic.CustomRoutes, eic.UnlimitedDownloads));
            } else {
                if (!nnxVarC.equals(mnx.INSTANCE)) {
                    k530.a();
                    return null;
                }
                xl10Var2 = new xl10(iz4.j(eic.MapDownload, eic.TrailFlyover, eic.WrongTurnAlerts, eic.LiveShare));
            }
            collectionA = iz4.j(um10Var, ul10Var, xl10Var2, new fm10(dpy.g(R.string.rei_discount_upsell_member_discount_pricing, new apy(n20Var.c), new apy(m10Var.b.c)), dpy.e(R.string.rei_discount_upsell_percent_off, apyVar)), yk10.a(), iyi.o());
        } else {
            z2 = false;
            obj = null;
            if (!(an10Var instanceof ym10)) {
                k530.a();
                return null;
            }
            e20 e20Var2 = (e20) y20Var;
            String str = e20Var2.a;
            vei veiVarB = a.b();
            if (z) {
                veiVarB.add(new um10(new bpy(R.string.rei_discount_upsell_dual_tier_title), (pm10) null, new rm10(new bpy(R.string.rei_discount_upsell_dual_tier_subtitle)), dl10.b, 42));
                veiVarB.add(gsv.s(8, str, list, new sfs(1, this.b, h1e.class, "getPricingText", "getPricingText(Lcom/qazaqtour/infra/purchases/domain/subscription/QazaqTourSubscription$TrialOffer;)Lcom/qazaqtour/denali/core/resourceful/TextUnresolved;", 0, (byte) 7)));
            } else {
                veiVarB.add(new tl10(sl10.Start));
                uoy uoyVar = new uoy(R.string.rei_discount_upsell_peak_title, (cpy[]) Arrays.copyOf(new cpy[]{new apy(mri.J(e20Var2, true))}, 1));
                apy apyVar3 = new apy(e20Var2.c.c);
                ZonedDateTime zonedDateTime = rkxVarA.a;
                zonedDateTime.getClass();
                String str2 = zonedDateTime.format(DateTimeFormatter.ofLocalizedDate(FormatStyle.MEDIUM));
                str2.getClass();
                rm10 rm10Var = new rm10(new voy(R.string.rei_discount_upsell_peak_subtitle, (cpy[]) Arrays.copyOf(new cpy[]{apyVar3, new apy(str2), new apy(e20Var2.b.b.c)}, 3)));
                y20.Companion.getClass();
                veiVarB.add(new qm10(uoyVar, new nm10(chj.Z(b20.c(str))), rm10Var, 8));
            }
            y20.Companion.getClass();
            nnx nnxVarC2 = b20.c(e20Var2.a());
            nnxVarC2.getClass();
            if (nnxVarC2.equals(lnx.INSTANCE)) {
                xl10Var = new xl10(iz4.j(eic.RouteAssistant, eic.AdvancedMapLayers, eic.CustomRoutes, eic.UnlimitedDownloads));
            } else {
                if (!nnxVarC2.equals(mnx.INSTANCE)) {
                    k530.a();
                    return null;
                }
                xl10Var = new xl10(iz4.j(eic.MapDownload, eic.TrailFlyover, eic.WrongTurnAlerts, eic.LiveShare));
            }
            veiVarB.add(xl10Var);
            collectionA = a.a(veiVarB);
        }
        tfg tfgVarC0 = isg.c0(collectionA);
        cm10 cm10VarX = d3j.x(y20Var, z);
        if (!z4) {
            if (!(an10Var instanceof ym10)) {
                k530.a();
                return obj;
            }
            z3 = z ? z2 : true;
        }
        return new qp10(tfgVarC0, cm10VarX, new np10(0.0f, 55, z3));
    }
}
