package defpackage;

import com.alltrails.navigator.liveshare.ui.LiveShareIntroScreen;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class msi implements Function2 {
    public final /* synthetic */ byte b = 0;
    public final /* synthetic */ LiveShareIntroScreen c;

    public /* synthetic */ msi(LiveShareIntroScreen liveShareIntroScreen) {
        this.c = liveShareIntroScreen;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        LiveShareIntroScreen liveShareIntroScreen = this.c;
        rk5 rk5Var = (rk5) obj;
        Integer num = (Integer) obj2;
        switch (b) {
            case 0:
                int iIntValue = num.intValue();
                wce wceVar = (wce) rk5Var;
                if (!wceVar.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                    wceVar.w0();
                } else {
                    if (liveShareIntroScreen.u == null) {
                        Intrinsics.l("getFeaturePremiumBadge");
                        throw null;
                    }
                    zee zeeVar = zee.b;
                    i1r i1rVarZ = chj.Z(zee.c);
                    Function0 function0 = liveShareIntroScreen.t;
                    boolean zJ = wceVar.j(liveShareIntroScreen);
                    Object objO0 = wceVar.o0();
                    if (zJ || objO0 == qk5.a) {
                        objO0 = new rog(liveShareIntroScreen, (byte) 22);
                        wceVar.R0(objO0);
                    }
                    tsi.d(i1rVarZ, function0, (Function0) objO0, wceVar, 0);
                }
                return Unit.a;
            default:
                num.getClass();
                liveShareIntroScreen.d0(rk5Var, p45.i0(1));
                return Unit.a;
        }
    }

    public /* synthetic */ msi(LiveShareIntroScreen liveShareIntroScreen, int i) {
        this.c = liveShareIntroScreen;
    }
}
