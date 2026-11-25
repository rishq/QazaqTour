package defpackage;

import androidx.compose.ui.platform.ComposeView;
import com.alltrails.alltrails.ui.settings.AllTrailsSettingsFragment;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class o00 implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ AllTrailsSettingsFragment c;
    public final /* synthetic */ ComposeView d;
    public final /* synthetic */ w5x e;

    public /* synthetic */ o00(AllTrailsSettingsFragment allTrailsSettingsFragment, ComposeView composeView, w5x w5xVar, byte b) {
        this.b = b;
        this.c = allTrailsSettingsFragment;
        this.d = composeView;
        this.e = w5xVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        l7l l7lVar = l7l.b;
        pk5 pk5Var = qk5.a;
        w5x w5xVar = this.e;
        final ComposeView composeView = this.d;
        final AllTrailsSettingsFragment allTrailsSettingsFragment = this.c;
        boolean z = false;
        final byte b2 = 1;
        final byte b3 = 2;
        final byte b4 = 3;
        switch (b) {
            case 0:
                rk5 rk5Var = (rk5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                ss4 ss4Var = AllTrailsSettingsFragment.J1;
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                    boolean zJ = wceVar.j(allTrailsSettingsFragment) | wceVar.j(composeView);
                    Object objO0 = wceVar.o0();
                    if (zJ || objO0 == pk5Var) {
                        final byte b5 = z ? (byte) 1 : (byte) 0;
                        objO0 = new Function0() { // from class: q00
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                byte b6 = b5;
                                ComposeView composeView2 = composeView;
                                AllTrailsSettingsFragment allTrailsSettingsFragment2 = allTrailsSettingsFragment;
                                switch (b6) {
                                    case 0:
                                        ss4 ss4Var2 = AllTrailsSettingsFragment.J1;
                                        allTrailsSettingsFragment2.X(composeView2);
                                        break;
                                    case 1:
                                        ss4 ss4Var3 = AllTrailsSettingsFragment.J1;
                                        allTrailsSettingsFragment2.Y(composeView2);
                                        break;
                                    case 2:
                                        ss4 ss4Var4 = AllTrailsSettingsFragment.J1;
                                        allTrailsSettingsFragment2.X(composeView2);
                                        break;
                                    default:
                                        ss4 ss4Var5 = AllTrailsSettingsFragment.J1;
                                        allTrailsSettingsFragment2.Y(composeView2);
                                        break;
                                }
                                return Unit.a;
                            }
                        };
                        wceVar.R0(objO0);
                    }
                    yg8.b(0, 1, wceVar, (Function0) objO0, false);
                    o7l o7lVarY = o41.Y(phw.d(l7lVar, 1.0f));
                    mx8 mx8Var = zfx.a;
                    eo1.h(o7lVarY, null, py8.d.d(wceVar), 0L, null, 0.0f, szr.K(2084136210, wceVar, new o00(allTrailsSettingsFragment, composeView, w5xVar, b3)), wceVar, 1572864, 58);
                } else {
                    wceVar.w0();
                }
                break;
            case 1:
                rk5 rk5Var2 = (rk5) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                ss4 ss4Var2 = AllTrailsSettingsFragment.J1;
                wce wceVar2 = (wce) rk5Var2;
                if (wceVar2.t0(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    boolean zJ2 = wceVar2.j(allTrailsSettingsFragment) | wceVar2.j(composeView);
                    Object objO1 = wceVar2.o0();
                    if (zJ2 || objO1 == pk5Var) {
                        objO1 = new Function0() { // from class: q00
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                byte b6 = b2;
                                ComposeView composeView2 = composeView;
                                AllTrailsSettingsFragment allTrailsSettingsFragment2 = allTrailsSettingsFragment;
                                switch (b6) {
                                    case 0:
                                        ss4 ss4Var3 = AllTrailsSettingsFragment.J1;
                                        allTrailsSettingsFragment2.X(composeView2);
                                        break;
                                    case 1:
                                        ss4 ss4Var4 = AllTrailsSettingsFragment.J1;
                                        allTrailsSettingsFragment2.Y(composeView2);
                                        break;
                                    case 2:
                                        ss4 ss4Var5 = AllTrailsSettingsFragment.J1;
                                        allTrailsSettingsFragment2.X(composeView2);
                                        break;
                                    default:
                                        ss4 ss4Var6 = AllTrailsSettingsFragment.J1;
                                        allTrailsSettingsFragment2.Y(composeView2);
                                        break;
                                }
                                return Unit.a;
                            }
                        };
                        wceVar2.R0(objO1);
                    }
                    yg8.b(0, 1, wceVar2, (Function0) objO1, false);
                    o7l o7lVarY2 = o41.Y(phw.d(l7lVar, 1.0f));
                    mx8 mx8Var2 = zfx.a;
                    eo1.h(o7lVarY2, null, py8.d.d(wceVar2), 0L, null, 0.0f, szr.K(1712244717, wceVar2, new o00(allTrailsSettingsFragment, composeView, w5xVar, b4)), wceVar2, 1572864, 58);
                } else {
                    wceVar2.w0();
                }
                break;
            case 2:
                rk5 rk5Var3 = (rk5) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                ss4 ss4Var3 = AllTrailsSettingsFragment.J1;
                wce wceVar3 = (wce) rk5Var3;
                if (wceVar3.t0(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                    zm9 zm9Var = (zm9) w5xVar.getValue();
                    boolean zJ3 = wceVar3.j(allTrailsSettingsFragment) | wceVar3.j(composeView);
                    Object objO2 = wceVar3.o0();
                    if (zJ3 || objO2 == pk5Var) {
                        objO2 = new Function0() { // from class: q00
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                byte b6 = b3;
                                ComposeView composeView2 = composeView;
                                AllTrailsSettingsFragment allTrailsSettingsFragment2 = allTrailsSettingsFragment;
                                switch (b6) {
                                    case 0:
                                        ss4 ss4Var4 = AllTrailsSettingsFragment.J1;
                                        allTrailsSettingsFragment2.X(composeView2);
                                        break;
                                    case 1:
                                        ss4 ss4Var5 = AllTrailsSettingsFragment.J1;
                                        allTrailsSettingsFragment2.Y(composeView2);
                                        break;
                                    case 2:
                                        ss4 ss4Var6 = AllTrailsSettingsFragment.J1;
                                        allTrailsSettingsFragment2.X(composeView2);
                                        break;
                                    default:
                                        ss4 ss4Var7 = AllTrailsSettingsFragment.J1;
                                        allTrailsSettingsFragment2.Y(composeView2);
                                        break;
                                }
                                return Unit.a;
                            }
                        };
                        wceVar3.R0(objO2);
                    }
                    Function0 function0 = (Function0) objO2;
                    boolean zJ4 = wceVar3.j(allTrailsSettingsFragment);
                    Object objO3 = wceVar3.o0();
                    if (zJ4 || objO3 == pk5Var) {
                        objO3 = new i00(allTrailsSettingsFragment, (byte) 5);
                        wceVar3.R0(objO3);
                    }
                    Function1 function1 = (Function1) objO3;
                    boolean zJ5 = wceVar3.j(allTrailsSettingsFragment);
                    Object objO4 = wceVar3.o0();
                    if (zJ5 || objO4 == pk5Var) {
                        objO4 = new i00(allTrailsSettingsFragment, (byte) 6);
                        wceVar3.R0(objO4);
                    }
                    nie.h(zm9Var, function0, function1, (Function1) objO4, null, wceVar3, 0);
                } else {
                    wceVar3.w0();
                }
                break;
            default:
                rk5 rk5Var4 = (rk5) obj;
                int iIntValue4 = ((Integer) obj2).intValue();
                ss4 ss4Var4 = AllTrailsSettingsFragment.J1;
                wce wceVar4 = (wce) rk5Var4;
                if (wceVar4.t0(iIntValue4 & 1, (iIntValue4 & 3) != 2)) {
                    e1y e1yVar = (e1y) w5xVar.getValue();
                    boolean zJ6 = wceVar4.j(allTrailsSettingsFragment) | wceVar4.j(composeView);
                    Object objO5 = wceVar4.o0();
                    if (zJ6 || objO5 == pk5Var) {
                        objO5 = new Function0() { // from class: q00
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                byte b6 = b4;
                                ComposeView composeView2 = composeView;
                                AllTrailsSettingsFragment allTrailsSettingsFragment2 = allTrailsSettingsFragment;
                                switch (b6) {
                                    case 0:
                                        ss4 ss4Var5 = AllTrailsSettingsFragment.J1;
                                        allTrailsSettingsFragment2.X(composeView2);
                                        break;
                                    case 1:
                                        ss4 ss4Var6 = AllTrailsSettingsFragment.J1;
                                        allTrailsSettingsFragment2.Y(composeView2);
                                        break;
                                    case 2:
                                        ss4 ss4Var7 = AllTrailsSettingsFragment.J1;
                                        allTrailsSettingsFragment2.X(composeView2);
                                        break;
                                    default:
                                        ss4 ss4Var8 = AllTrailsSettingsFragment.J1;
                                        allTrailsSettingsFragment2.Y(composeView2);
                                        break;
                                }
                                return Unit.a;
                            }
                        };
                        wceVar4.R0(objO5);
                    }
                    Function0 function2 = (Function0) objO5;
                    boolean zJ7 = wceVar4.j(allTrailsSettingsFragment);
                    Object objO6 = wceVar4.o0();
                    if (zJ7 || objO6 == pk5Var) {
                        objO6 = new j00(allTrailsSettingsFragment, (byte) 5);
                        wceVar4.R0(objO6);
                    }
                    x9j.r(e1yVar, function2, (Function0) objO6, null, wceVar4, 0);
                } else {
                    wceVar4.w0();
                }
                break;
        }
        return Unit.a;
    }
}
