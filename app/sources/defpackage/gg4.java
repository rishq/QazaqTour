package defpackage;

import android.content.Context;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.qazaqtour.navigator.ui.changeroute.ChangeRouteFragment;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class gg4 implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ ChangeRouteFragment c;

    public /* synthetic */ gg4(ChangeRouteFragment changeRouteFragment, byte b) {
        this.b = b;
        this.c = changeRouteFragment;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        ChangeRouteFragment changeRouteFragment = this.c;
        byte b2 = 1;
        byte b3 = 2;
        switch (b) {
            case 0:
                rk5 rk5Var = (rk5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                    t5a t5aVar = changeRouteFragment.c;
                    if (t5aVar == null) {
                        Intrinsics.l("embeddedUpsellDependencies");
                        throw null;
                    }
                    c6a.a(t5aVar, null, szr.K(-1978269772, wceVar, new gg4(changeRouteFragment, b2)), wceVar, 384, 2);
                } else {
                    wceVar.w0();
                }
                return Unit.a;
            case 1:
                rk5 rk5Var2 = (rk5) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                wce wceVar2 = (wce) rk5Var2;
                if (wceVar2.t0(1 & iIntValue2, (iIntValue2 & 3) != 2)) {
                    b39.a(sao.z((Context) wceVar2.n(AndroidCompositionLocals_androidKt.b)), false, null, szr.K(-1892175638, wceVar2, new gg4(changeRouteFragment, b3)), wceVar2, 3072, 6);
                } else {
                    wceVar2.w0();
                }
                return Unit.a;
            default:
                rk5 rk5Var3 = (rk5) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                wce wceVar3 = (wce) rk5Var3;
                if (wceVar3.t0(1 & iIntValue3, (iIntValue3 & 3) != 2)) {
                    zg4 zg4Var = (zg4) hvo.u(changeRouteFragment.T().l, wceVar3, 0).getValue();
                    boolean zJ = wceVar3.j(changeRouteFragment);
                    Object objO0 = wceVar3.o0();
                    pk5 pk5Var = qk5.a;
                    if (zJ || objO0 == pk5Var) {
                        objO0 = new fg4(changeRouteFragment, (byte) 2);
                        wceVar3.R0(objO0);
                    }
                    Function0 function0 = (Function0) objO0;
                    Object objO1 = wceVar3.o0();
                    if (objO1 == pk5Var) {
                        objO1 = new gq3((byte) 29);
                        wceVar3.R0(objO1);
                    }
                    Function1 function1 = (Function1) objO1;
                    lg4 lg4VarT = changeRouteFragment.T();
                    boolean zJ2 = wceVar3.j(lg4VarT);
                    Object objO2 = wceVar3.o0();
                    if (zJ2 || objO2 == pk5Var) {
                        objO2 = new jv1(2, lg4VarT, lg4.class, "onTrailMapClicked", "onTrailMapClicked(Lcom/qazaqtour/navigator/ui/activation/SelectionTrailMapItemIdentifier;Lcom/qazaqtour/navigator/ui/activation/SectionHeaderType;)V", 0, (byte) 5);
                        wceVar3.R0(objO2);
                    }
                    Function2 function2 = (Function2) ((dfh) objO2);
                    lg4 lg4VarT2 = changeRouteFragment.T();
                    boolean zJ3 = wceVar3.j(lg4VarT2);
                    Object objO3 = wceVar3.o0();
                    if (zJ3 || objO3 == pk5Var) {
                        objO3 = new z0(1, lg4VarT2, lg4.class, "onListItemClicked", "onListItemClicked(Lcom/qazaqtour/navigator/ui/activation/SelectionListIdentifier;)V", 0, (byte) 27);
                        wceVar3.R0(objO3);
                    }
                    Function1 function3 = (Function1) ((dfh) objO3);
                    lg4 lg4VarT3 = changeRouteFragment.T();
                    boolean zJ4 = wceVar3.j(lg4VarT3);
                    Object objO4 = wceVar3.o0();
                    if (zJ4 || objO4 == pk5Var) {
                        objO4 = new z0(1, lg4VarT3, lg4.class, "onSectionHeaderClicked", "onSectionHeaderClicked(Lcom/qazaqtour/navigator/ui/activation/SectionHeaderType;)V", 0, (byte) 28);
                        wceVar3.R0(objO4);
                    }
                    Function1 function4 = (Function1) ((dfh) objO4);
                    boolean zJ5 = wceVar3.j(changeRouteFragment);
                    Object objO5 = wceVar3.o0();
                    if (zJ5 || objO5 == pk5Var) {
                        objO5 = new fg4(changeRouteFragment, (byte) 3);
                        wceVar3.R0(objO5);
                    }
                    oy2.h(zg4Var, function0, function1, function2, function3, function4, (Function0) objO5, null, wceVar3, 384);
                } else {
                    wceVar3.w0();
                }
                return Unit.a;
        }
    }
}
