package defpackage;

import android.content.Intent;
import androidx.fragment.app.q;
import com.alltrails.alltrails.ui.homepage.hybrid.compose.ExploreFragment;
import com.alltrails.alltrails.ui.map.mapviewcontrols.bottomsheet.mapoptions.MapOptionsArgs;
import com.mapbox.maps.MapView;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.a;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class ybb implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ ExploreFragment c;

    public /* synthetic */ ybb(ExploreFragment exploreFragment, byte b) {
        this.b = b;
        this.c = exploreFragment;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int iMax;
        int iMax2;
        Object value;
        k7w k7wVarB6;
        Object value2;
        k7w k7wVarB7;
        byte b = this.b;
        Object[] objArr = 0;
        ExploreFragment exploreFragment = this.c;
        switch (b) {
            case 0:
                qn10 qn10Var = (qn10) obj;
                dgh[] dghVarArr = ExploreFragment.O;
                qn10Var.getClass();
                q3c q3cVarW = exploreFragment.W();
                irj irjVar = (irj) exploreFragment.X().d.c.getValue();
                vie vieVarU = irjVar.a;
                if (vieVarU == null) {
                    List list = irjVar.b;
                    vieVarU = list != null ? wgj.U(list) : null;
                }
                tfj.i(q3cVarW.F, "ExploreViewModel", "Upsell result " + qn10Var, null, 12);
                if (qn10Var instanceof pn10) {
                    ln1.f0(a930.G(q3cVarW), null, null, new w0c(q3cVarW, (Continuation) null, vieVarU), 3);
                }
                return Unit.a;
            case 1:
                qn10 qn10Var2 = (qn10) obj;
                dgh[] dghVarArr2 = ExploreFragment.O;
                qn10Var2.getClass();
                if (qn10Var2 instanceof pn10) {
                    exploreFragment.W().Q6();
                } else {
                    exploreFragment.W().G6(false);
                }
                return Unit.a;
            case 2:
                y60 y60Var = (y60) obj;
                dgh[] dghVarArr3 = ExploreFragment.O;
                y60Var.getClass();
                q activity = exploreFragment.getActivity();
                z13 z13Var = activity instanceof z13 ? (z13) activity : null;
                if (z13Var != null) {
                    z13Var.G(y60Var);
                }
                return Unit.a;
            case 3:
                ((Long) obj).getClass();
                dgh[] dghVarArr4 = ExploreFragment.O;
                exploreFragment.g0();
                return Unit.a;
            case 4:
                yu5 yu5Var = (yu5) obj;
                dgh[] dghVarArr5 = ExploreFragment.O;
                yu5Var.getClass();
                boolean z = yu5Var.a;
                s5w s5wVar = yu5Var.b;
                boolean z2 = yu5Var.c;
                int i = yu5Var.d;
                ghb ghbVar = (ghb) exploreFragment.v.getValue();
                ghbVar.getClass();
                s5wVar.getClass();
                Map map = s5wVar.e;
                float f = s5wVar.d;
                float f2 = s5wVar.c;
                h7w h7wVar = (h7w) map.get(f7w.MidExpanded);
                float f3 = h7wVar != null ? h7wVar.a : 0.0f;
                ((Number) ghbVar.e.invoke()).intValue();
                int iA = ghbVar.a();
                int iMax3 = (int) Math.max(0.0f, f2 - f);
                h7w h7wVar2 = (h7w) map.get(f7w.Collapsed);
                float f4 = f2 - (h7wVar2 != null ? h7wVar2.a : 0.0f);
                float fAbs = Math.abs(f4 - iMax3);
                if (z) {
                    zfx.b.getClass();
                    iMax = ((int) y29.E) + iA;
                } else {
                    iMax = (int) Math.max(0.0f, f4 - fAbs);
                }
                int i2 = iMax;
                if (z2) {
                    iMax2 = i + i2;
                } else {
                    if (z) {
                        iMax3 += iA;
                    }
                    iMax2 = Math.max(iMax3, i);
                }
                int i3 = iMax2;
                if (f >= f3) {
                    hvb hvbVar = ghbVar.b;
                    b6x b6xVar = hvbVar.c;
                    sx5 sx5Var = hvbVar.e;
                    b6xVar.getClass();
                    e6x e6xVar = b6xVar.c;
                    do {
                        value = e6xVar.getValue();
                        ((k7w) b6xVar.U4()).getClass();
                        k7wVarB6 = hvbVar.U4();
                        sx5Var.getClass();
                        k7wVarB6.getClass();
                    } while (!e6xVar.k(value, k7w.c(k7wVarB6, null, null, 0, i2, 0, false, 111)));
                    b6x b6xVar2 = hvbVar.c;
                    b6xVar2.getClass();
                    e6x e6xVar2 = b6xVar2.c;
                    do {
                        value2 = e6xVar2.getValue();
                        ((k7w) b6xVar2.U4()).getClass();
                        k7wVarB7 = hvbVar.U4();
                        k7wVarB7.getClass();
                    } while (!e6xVar2.k(value2, k7w.c(k7wVarB7, null, null, i3, 0, 0, false, 119)));
                }
                return Unit.a;
            case 5:
                Intent intent = (Intent) obj;
                dgh[] dghVarArr6 = ExploreFragment.O;
                intent.getClass();
                exploreFragment.startActivity(intent);
                return Unit.a;
            case 6:
                eek eekVar = (eek) obj;
                dgh[] dghVarArr7 = ExploreFragment.O;
                eekVar.getClass();
                return exploreFragment.Z().a(eekVar);
            case 7:
                h0k h0kVar = (h0k) obj;
                dgh[] dghVarArr8 = ExploreFragment.O;
                h0kVar.getClass();
                if (!(h0kVar instanceof h0k)) {
                    k530.a();
                    return null;
                }
                q3c q3cVarW2 = exploreFragment.W();
                List list2 = h0kVar.a;
                list2.getClass();
                q3cVarW2.c.v(list2);
                return Unit.a;
            case 8:
                dgh[] dghVarArr9 = ExploreFragment.O;
                exploreFragment.g0();
                return Unit.a;
            case 9:
                ugb ugbVar = (ugb) obj;
                dgh[] dghVarArr10 = ExploreFragment.O;
                ugbVar.getClass();
                e6x e6xVar3 = exploreFragment.F;
                e6xVar3.getClass();
                e6xVar3.m(null, ugbVar);
                return Unit.a;
            case 10:
                dgh[] dghVarArr11 = ExploreFragment.O;
                exploreFragment.W().j.a();
                ogb ogbVarA0 = exploreFragment.a0();
                ogbVarA0.e.c(ogbVarA0.j, false);
                ln1.f0(ogbVarA0.h, null, null, new ngb(ogbVarA0, (MapOptionsArgs.InitialTab) obj, null), 3);
                return Unit.a;
            case 11:
                qlo qloVar = (qlo) obj;
                dgh[] dghVarArr12 = ExploreFragment.O;
                qloVar.getClass();
                exploreFragment.c0().a(a.c(qloVar));
                return Unit.a;
            case 12:
                exploreFragment.k = (nbb) obj;
                return Unit.a;
            case 13:
                bmo bmoVar = (bmo) obj;
                dgh[] dghVarArr13 = ExploreFragment.O;
                bmoVar.getClass();
                ln1.f0(nn1.H(exploreFragment), null, null, new v6b((Object) exploreFragment, (Object) bmoVar, (Continuation) (objArr == true ? 1 : 0), (byte) 9), 3);
                return Unit.a;
            case 14:
                ft00 ft00Var = (ft00) obj;
                dgh[] dghVarArr14 = ExploreFragment.O;
                ft00Var.getClass();
                f000 f000Var = (f000) exploreFragment.U().G;
                q qVarRequireActivity = exploreFragment.requireActivity();
                qVarRequireActivity.getClass();
                f000Var.w(qVarRequireActivity, ft00Var);
                return Unit.a;
            default:
                MapView mapView = (MapView) obj;
                dgh[] dghVarArr15 = ExploreFragment.O;
                mapView.getClass();
                exploreFragment.t.setValue(exploreFragment, ExploreFragment.O[0], mapView);
                return Unit.a;
        }
    }
}
