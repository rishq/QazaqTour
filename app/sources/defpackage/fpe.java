package defpackage;

import com.alltrails.alltrails.R;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.a;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class fpe {
    public final g1s a;
    public final g1s b;

    public fpe(x66 x66Var, ez6 ez6Var, to6 to6Var) {
        to6Var.getClass();
        ycd ycdVarA = x66Var.a.a(ggc.MemberDealsInFeatureBenefits);
        Boolean bool = Boolean.FALSE;
        c56 c56Var = i5w.a;
        this.a = oo3.U(ycdVarA, to6Var, c56Var, bool);
        this.b = oo3.U(ez6Var.a.a(ggc.PlantLensToPlus), to6Var, c56Var, bool);
    }

    public final List a(nnx nnxVar) {
        c6x c6xVar = this.b.b;
        nnxVar.getClass();
        if (!nnxVar.equals(mnx.INSTANCE)) {
            if (!nnxVar.equals(lnx.INSTANCE)) {
                k530.a();
                return null;
            }
            uoy uoyVarE = dpy.e(R.string.subscription_retention_feature_list_header, bti.S(nnxVar));
            vei veiVarB = a.b();
            veiVarB.add(eic.CustomRoutes);
            if (!((Boolean) c6xVar.getValue()).booleanValue()) {
                veiVarB.add(eic.PlantLens);
            }
            veiVarB.add(eic.CommunityHeatmaps);
            veiVarB.add(eic.MapDownload);
            return a.c(new nhc(uoyVarE, a.a(veiVarB)));
        }
        vei veiVarB2 = a.b();
        veiVarB2.add(new nhc(new bpy(R.string.feature_value_prop_section_offline_adventure), iz4.j(eic.MapDownload, eic.ParkDownload, eic.Wearables, eic.PrintMaps)));
        if (((Boolean) this.a.b.getValue()).booleanValue()) {
            veiVarB2.add(new nhc(new bpy(R.string.feature_value_prop_section_member_benefits), iz4.j(eic.MemberDeals, eic.AdFree)));
        }
        bpy bpyVar = new bpy(R.string.feature_value_prop_section_confidence_on_trail);
        vei veiVarB3 = a.b();
        veiVarB3.add(eic.AdvancedConditions);
        veiVarB3.add(eic.LiveShare);
        veiVarB3.add(eic.WrongTurnAlerts);
        if (((Boolean) c6xVar.getValue()).booleanValue()) {
            veiVarB3.add(eic.PlantLens);
        }
        Unit unit = Unit.a;
        veiVarB2.add(new nhc(bpyVar, a.a(veiVarB3)));
        veiVarB2.add(new nhc(new bpy(R.string.feature_value_prop_section_immersive_trail_previews), iz4.j(eic.TrailFlyover, eic.PhotoTour, eic.ThreeDMap)));
        return a.a(veiVarB2);
    }
}
