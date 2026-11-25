package defpackage;

import com.alltrails.alltrails.ui.trail.TrailDetailsFragment;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class cuz implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ TrailDetailsFragment c;

    public /* synthetic */ cuz(TrailDetailsFragment trailDetailsFragment, byte b) {
        this.b = b;
        this.c = trailDetailsFragment;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = this.b;
        TrailDetailsFragment trailDetailsFragment = this.c;
        switch (b) {
            case 0:
                t60 t60Var = (t60) obj;
                t60Var.getClass();
                wtz wtzVar = TrailDetailsFragment.A2;
                ((blv) trailDetailsFragment.F1.getValue()).B6(new r30(t60Var.f.d), new v30(trailDetailsFragment.v0()));
                break;
            default:
                t60 t60Var2 = (t60) obj;
                t60Var2.getClass();
                wtz wtzVar2 = TrailDetailsFragment.A2;
                vjv vjvVar = (vjv) trailDetailsFragment.G1.getValue();
                y60 y60Var = t60Var2.f;
                vjv.E6(vjvVar, new r30(y60Var.d), new v30(y60Var.b), 4);
                break;
        }
        return Unit.a;
    }
}
