package defpackage;

import android.content.res.Resources;
import android.os.Bundle;
import com.qazaqtour.qazaqtour.ui.trail.TrailDetailsFragment;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class iuz extends r5 {
    public final /* synthetic */ byte d;
    public final /* synthetic */ TrailDetailsFragment e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ iuz(TrailDetailsFragment trailDetailsFragment, TrailDetailsFragment trailDetailsFragment2, byte b) {
        super(trailDetailsFragment, null);
        this.d = b;
        this.e = trailDetailsFragment2;
    }

    @Override // defpackage.r5
    public final bl20 e(String str, Class cls, spu spuVar) {
        byte b = this.d;
        TrailDetailsFragment trailDetailsFragment = this.e;
        switch (b) {
            case 0:
                fx7 fx7Var = trailDetailsFragment.I1;
                if (fx7Var == null) {
                    Intrinsics.l("tooltipViewModelFactory");
                    throw null;
                }
                y4z y4zVar = y4z.TrailDetail;
                Bundle arguments = trailDetailsFragment.getArguments();
                return fx7Var.a(y4zVar, arguments != null ? arguments.getString("TOOLTIP_ID") : null);
            default:
                vz7 vz7Var = trailDetailsFragment.g2;
                if (vz7Var == null) {
                    Intrinsics.l("reviewsFilterSheetViewModelFactory");
                    throw null;
                }
                long jV0 = trailDetailsFragment.v0();
                sb60 sb60Var = trailDetailsFragment.V1;
                fv5 fv5Var = new fv5();
                kx7 kx7Var = vz7Var.a;
                p28 p28Var = kx7Var.b;
                return new ist(jV0, sb60Var, sb60Var, fv5Var, (xst) p28Var.tb.get(), new ecf((Resources) ((wz7) kx7Var.d).a.J2.get()), (io6) p28Var.M2.get());
        }
    }
}
