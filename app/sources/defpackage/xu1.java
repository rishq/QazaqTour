package defpackage;

import com.alltrails.ar.finder.ui.ArFinderPermissionFragment;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class xu1 implements Function2 {
    public final /* synthetic */ byte b = 0;
    public final /* synthetic */ ArFinderPermissionFragment c;

    public /* synthetic */ xu1(ArFinderPermissionFragment arFinderPermissionFragment) {
        this.c = arFinderPermissionFragment;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        rk5 rk5Var = (rk5) obj;
        Integer num = (Integer) obj2;
        switch (this.b) {
            case 0:
                int iIntValue = num.intValue();
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                    ArFinderPermissionFragment arFinderPermissionFragment = this.c;
                    cv1 cv1Var = (cv1) arFinderPermissionFragment.b.getValue();
                    boolean zJ = wceVar.j(arFinderPermissionFragment);
                    Object objO0 = wceVar.o0();
                    if (zJ || objO0 == qk5.a) {
                        objO0 = new ha(0, arFinderPermissionFragment, ArFinderPermissionFragment.class, "onDenyClick", "onDenyClick()V", 0, (byte) 17);
                        wceVar.R0(objO0);
                    }
                    cd2.c(cv1Var, (Function0) ((dfh) objO0), wceVar, 8);
                } else {
                    wceVar.w0();
                }
                break;
            default:
                num.getClass();
                this.c.Content(rk5Var, p45.i0(1));
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ xu1(ArFinderPermissionFragment arFinderPermissionFragment, int i) {
        this.c = arFinderPermissionFragment;
    }
}
