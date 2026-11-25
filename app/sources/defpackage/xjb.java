package defpackage;

import com.qazaqtour.qazaqtour.ui.homepage.hybrid.compose.ExploreFragment;
import com.qazaqtour.qazaqtour.ui.parks.ParkDetailsActivity;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class xjb implements Function0 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ r6p c;
    public final /* synthetic */ x0o d;

    public /* synthetic */ xjb(r6p r6pVar, x0o x0oVar, byte b) {
        this.b = b;
        this.c = r6pVar;
        this.d = x0oVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.b;
        x0o x0oVar = this.d;
        r6p r6pVar = this.c;
        switch (b) {
            case 0:
                long j = ((u0o) x0oVar).a.a;
                z13 z13Var = r6pVar.a;
                int i = ParkDetailsActivity.A;
                z13Var.startActivity(x2j.b0(j, z13Var));
                break;
            default:
                v6p v6pVar = ((u0o) x0oVar).a;
                ExploreFragment exploreFragment = r6pVar.b.c;
                dgh[] dghVarArr = ExploreFragment.O;
                exploreFragment.g0();
                Unit unit = Unit.a;
                break;
        }
        return Unit.a;
    }
}
