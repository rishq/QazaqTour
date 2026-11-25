package defpackage;

import android.content.Context;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.alltrails.alltrails.ui.contentlist.ContentListFragment;
import com.alltrails.shared.tooltips.domain.Tooltip;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class sc6 implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ ContentListFragment c;

    public /* synthetic */ sc6(ContentListFragment contentListFragment, byte b) {
        this.b = b;
        this.c = contentListFragment;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        pk5 pk5Var = qk5.a;
        ContentListFragment contentListFragment = this.c;
        byte b2 = 2;
        rk5 rk5Var = (rk5) obj;
        int iIntValue = ((Integer) obj2).intValue();
        switch (b) {
            case 0:
                pw5 pw5Var = ContentListFragment.i1;
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                    boolean zJ = wceVar.j(contentListFragment);
                    Object objO0 = wceVar.o0();
                    byte b3 = 3;
                    if (zJ || objO0 == pk5Var) {
                        objO0 = new rc6(contentListFragment, b3);
                        wceVar.R0(objO0);
                    }
                    rj3.a(eo1.F(l7l.b, (Function1) objO0), wceVar, 0);
                    b39.b(sao.z((Context) wceVar.n(AndroidCompositionLocals_androidKt.b)), false, null, szr.K(861414758, wceVar, new sc6(contentListFragment, b3)), wceVar, 3072, 6);
                } else {
                    wceVar.w0();
                }
                break;
            case 1:
                pw5 pw5Var2 = ContentListFragment.i1;
                wce wceVar2 = (wce) rk5Var;
                if (wceVar2.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                    b39.b(sao.z((Context) wceVar2.n(AndroidCompositionLocals_androidKt.b)), false, null, szr.K(532992819, wceVar2, new sc6(contentListFragment, b2)), wceVar2, 3072, 6);
                } else {
                    wceVar2.w0();
                }
                break;
            case 2:
                pw5 pw5Var3 = ContentListFragment.i1;
                wce wceVar3 = (wce) rk5Var;
                if (!wceVar3.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                    wceVar3.w0();
                } else if (((lg6) ut3.d0(contentListFragment.g0().U, wceVar3, 0).getValue()).j) {
                    wceVar3.F0(-104884686);
                    zti.x(wceVar3, 0);
                    wceVar3.w(false);
                } else {
                    wceVar3.F0(-104826065);
                    wceVar3.w(false);
                }
                break;
            default:
                pw5 pw5Var4 = ContentListFragment.i1;
                wce wceVar4 = (wce) rk5Var;
                if (wceVar4.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                    i5z i5zVar = (i5z) ut3.d0(contentListFragment.f0().p, wceVar4, 0).getValue();
                    if (i5zVar == null) {
                        wceVar4.F0(-22402613);
                        wceVar4.w(false);
                    } else {
                        wceVar4.F0(-22402612);
                        if ((contentListFragment.e0() instanceof fzi) && Intrinsics.f(i5zVar.a, Tooltip.RouteUpload.INSTANCE)) {
                            wceVar4.F0(-1905908102);
                            boolean zJ2 = wceVar4.j(contentListFragment);
                            Object objO1 = wceVar4.o0();
                            if (zJ2 || objO1 == pk5Var) {
                                objO1 = new tu4(contentListFragment, (byte) 9);
                                wceVar4.R0(objO1);
                            }
                            Function0 function0 = (Function0) objO1;
                            boolean zJ3 = wceVar4.j(contentListFragment);
                            Object objO2 = wceVar4.o0();
                            if (zJ3 || objO2 == pk5Var) {
                                objO2 = new tu4(contentListFragment, (byte) 11);
                                wceVar4.R0(objO2);
                            }
                            swi.q(function0, (Function0) objO2, wceVar4, 0);
                            wceVar4.w(false);
                        } else {
                            wceVar4.F0(-1905618841);
                            wceVar4.w(false);
                        }
                        wceVar4.w(false);
                    }
                } else {
                    wceVar4.w0();
                }
                break;
        }
        return Unit.a;
    }
}
