package defpackage;

import com.alltrails.alltrails.ui.map.layermenu.MapLayerMenuSheetFragment;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class b3b implements Function2 {
    public final /* synthetic */ byte b = 1;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object i;
    public final /* synthetic */ Object j;

    public /* synthetic */ b3b(cpy cpyVar, boolean z, ufx ufxVar, yiy yiyVar, els elsVar, boolean z2, Function1 function1, Function2 function2) {
        this.e = cpyVar;
        this.c = z;
        this.f = ufxVar;
        this.g = yiyVar;
        this.h = elsVar;
        this.d = z2;
        this.i = function1;
        this.j = function2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        Object obj3 = this.j;
        Object obj4 = this.i;
        Object obj5 = this.h;
        Object obj6 = this.g;
        Object obj7 = this.f;
        Object obj8 = this.e;
        byte b2 = 1;
        switch (b) {
            case 0:
                cpy cpyVar = (cpy) obj8;
                ufx ufxVar = (ufx) obj7;
                yiy yiyVar = (yiy) obj6;
                els elsVar = (els) obj5;
                Function1 function1 = (Function1) obj4;
                Function2 function2 = (Function2) obj3;
                rk5 rk5Var = (rk5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                    gjk.g.I0(cpyVar, this.c, ufxVar, yiyVar, ((i3b) elsVar.b).a, this.d, function1, function2, wceVar, 100663296);
                } else {
                    wceVar.w0();
                }
                break;
            default:
                MapLayerMenuSheetFragment mapLayerMenuSheetFragment = (MapLayerMenuSheetFragment) obj8;
                Function0 function0 = (Function0) obj7;
                Function0 function3 = (Function0) obj6;
                uhl uhlVar = (uhl) obj5;
                w5x w5xVar = (w5x) obj4;
                w5x w5xVar2 = (w5x) obj3;
                rk5 rk5Var2 = (rk5) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                wce wceVar2 = (wce) rk5Var2;
                if (wceVar2.t0(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    mapLayerMenuSheetFragment.U(mapLayerMenuSheetFragment.X().D, wceVar2, 0);
                    mapLayerMenuSheetFragment.T(((f7k) mapLayerMenuSheetFragment.f.getValue()).i, wceVar2, 0);
                    g4k g4kVarX = mapLayerMenuSheetFragment.X();
                    h4k h4kVar = (h4k) uhlVar.getValue();
                    i1r i1rVar = (i1r) w5xVar.getValue();
                    u1o u1oVar = (u1o) w5xVar2.getValue();
                    boolean zJ = wceVar2.j(mapLayerMenuSheetFragment);
                    Object objO0 = wceVar2.o0();
                    Object obj9 = qk5.a;
                    if (zJ || objO0 == obj9) {
                        objO0 = new u2k(mapLayerMenuSheetFragment, (byte) 1);
                        wceVar2.R0(objO0);
                    }
                    Set set = g4k.K;
                    h4k h4kVar2 = h4k.w;
                    e9j.g(72, wceVar2, g4kVarX, h4kVar, null, u1oVar, i1rVar, function0, function3, (Function1) objO0, this.c, this.d);
                    boolean z = ((h4k) uhlVar.getValue()).n == null || !((h4k) uhlVar.getValue()).f;
                    boolean zJ2 = wceVar2.j(mapLayerMenuSheetFragment);
                    Object objO1 = wceVar2.o0();
                    if (zJ2 || objO1 == obj9) {
                        objO1 = new s2k(mapLayerMenuSheetFragment, b2);
                        wceVar2.R0(objO1);
                    }
                    yg8.b(0, 0, wceVar2, (Function0) objO1, z);
                } else {
                    wceVar2.w0();
                }
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ b3b(MapLayerMenuSheetFragment mapLayerMenuSheetFragment, boolean z, boolean z2, Function0 function0, Function0 function1, uhl uhlVar, uhl uhlVar2, uhl uhlVar3) {
        this.e = mapLayerMenuSheetFragment;
        this.c = z;
        this.d = z2;
        this.f = function0;
        this.g = function1;
        this.h = uhlVar;
        this.i = uhlVar2;
        this.j = uhlVar3;
    }
}
