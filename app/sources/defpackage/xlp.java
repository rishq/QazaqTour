package defpackage;

import com.qazaqtour.qazaqtour.ui.parks.ParkActivityNavigationBehavior;
import com.qazaqtour.qazaqtour.ui.parks.b;
import com.qazaqtour.parks.ui.deeplink.android.ParkScreenDeepLink;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class xlp implements Function0 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ b c;

    public /* synthetic */ xlp(b bVar, byte b) {
        this.b = b;
        this.c = bVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.b;
        b bVar = this.c;
        switch (b) {
            case 0:
                spu spuVar = bVar.d;
                spuVar.getClass();
                return (ParkScreenDeepLink) spuVar.b.h("ParkDeepLink");
            case 1:
                spu spuVar2 = bVar.d;
                spuVar2.getClass();
                ParkActivityNavigationBehavior parkActivityNavigationBehavior = (ParkActivityNavigationBehavior) spuVar2.b.h("ParkNavigationBehavior");
                return parkActivityNavigationBehavior == null ? ParkActivityNavigationBehavior.Default.b : parkActivityNavigationBehavior;
            case 2:
                v93 v93Var = bVar.j.h;
                v93Var.getClass();
                return oo3.U(cn1.i(xc5.b(new vf3(v93Var, (byte) 5))), a930.G(bVar), i5w.a, c4y.a);
            default:
                return Long.valueOf(bVar.C6());
        }
    }
}
