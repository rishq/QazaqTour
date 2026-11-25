package defpackage;

import com.alltrails.alltrails.R;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class sz6 {
    public static final sz6 a = new sz6();

    public static cpy a(y20 y20Var) {
        int i;
        y20Var.getClass();
        if (y20Var instanceof x20) {
            return new bpy(R.string.mod_upsell_primary_button_trial_offer);
        }
        if (!(y20Var instanceof e20)) {
            if (y20Var instanceof u20) {
                y20.Companion.getClass();
                return b(b20.c(y20Var.a()));
            }
            k530.a();
            return null;
        }
        y20.Companion.getClass();
        nnx nnxVarC = b20.c(y20Var.a());
        if (Intrinsics.f(nnxVarC, mnx.INSTANCE)) {
            i = R.string.mod_upsell_primary_button_promo_plus_peak;
        } else {
            if (!Intrinsics.f(nnxVarC, lnx.INSTANCE)) {
                k530.a();
                return null;
            }
            i = R.string.mod_upsell_primary_button_promo_peak;
        }
        return new uoy(i, new apy(mri.J((e20) y20Var, false)));
    }

    public static bpy b(nnx nnxVar) {
        int i;
        nnxVar.getClass();
        if (nnxVar.equals(mnx.INSTANCE)) {
            i = R.string.mod_upsell_primary_button_standard_plus_peak;
        } else {
            if (!nnxVar.equals(lnx.INSTANCE)) {
                k530.a();
                return null;
            }
            i = R.string.mod_upsell_primary_button_standard_peak;
        }
        return new bpy(i);
    }
}
