package defpackage;

import com.alltrails.alltrails.ui.observations.ObservationsActivity;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class gvn implements Function0 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ ObservationsActivity c;

    public /* synthetic */ gvn(ObservationsActivity observationsActivity, byte b) {
        this.b = b;
        this.c = observationsActivity;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.b;
        ObservationsActivity observationsActivity = this.c;
        switch (b) {
            case 0:
                wvh wvhVar = observationsActivity.u;
                if (wvhVar != null) {
                    return (baw) wvhVar.get();
                }
                Intrinsics.l("showUpsellLazy");
                throw null;
            case 1:
                int i = ObservationsActivity.F;
                observationsActivity.finish();
                return Unit.a;
            case 2:
                int i2 = ObservationsActivity.F;
                el20 el20Var = observationsActivity.q;
                if (el20Var != null) {
                    return el20Var;
                }
                Intrinsics.l("viewModelFactory");
                throw null;
            case 3:
                int i3 = ObservationsActivity.F;
                el20 el20Var2 = observationsActivity.q;
                if (el20Var2 != null) {
                    return el20Var2;
                }
                Intrinsics.l("viewModelFactory");
                throw null;
            case 4:
                int i4 = ObservationsActivity.F;
                el20 el20Var3 = observationsActivity.q;
                if (el20Var3 != null) {
                    return el20Var3;
                }
                Intrinsics.l("viewModelFactory");
                throw null;
            case 5:
                int i5 = ObservationsActivity.F;
                el20 el20Var4 = observationsActivity.q;
                if (el20Var4 != null) {
                    return el20Var4;
                }
                Intrinsics.l("viewModelFactory");
                throw null;
            default:
                dol dolVar = observationsActivity.D;
                if (dolVar == null) {
                    Intrinsics.l("navController");
                    throw null;
                }
                if (!dolVar.b.C()) {
                    observationsActivity.finish();
                }
                return Unit.a;
        }
    }
}
