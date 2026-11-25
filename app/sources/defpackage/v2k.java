package defpackage;

import android.content.Context;
import androidx.fragment.app.q;
import com.alltrails.alltrails.ui.map.MapPageContext;
import com.alltrails.alltrails.ui.map.layermenu.MapLayerMenuSheetFragment;
import com.alltrails.alltrails.ui.map.mapviewcontrols.bottomsheet.mapoptions.j;
import com.alltrails.alltrails.ui.parks.ParkActivity;
import com.alltrails.alltrails.ui.parks.a;
import com.alltrails.alltrails.ui.saved.SavedActivity;
import com.alltrails.model.MapIdentifier;
import io.netty.handler.codec.http.HttpConstants;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class v2k implements add {
    public final /* synthetic */ byte b;
    public final /* synthetic */ MapLayerMenuSheetFragment c;

    public /* synthetic */ v2k(MapLayerMenuSheetFragment mapLayerMenuSheetFragment, byte b) {
        this.b = b;
        this.c = mapLayerMenuSheetFragment;
    }

    /* JADX WARN: Code duplicated, block: B:48:0x0185  */
    /* JADX WARN: Code duplicated, block: B:50:0x018e  */
    /* JADX WARN: Code duplicated, block: B:51:0x0193  */
    @Override // defpackage.add
    public final Object emit(Object obj, Continuation continuation) {
        Object value;
        h4k h4kVarU4;
        Object value2;
        h4k h4kVarU5;
        cf7 cf7Var;
        Object value3;
        Continuation continuation2 = null;
        switch (this.b) {
            case 0:
                npo npoVar = (npo) obj;
                if (npoVar != null) {
                    boolean z = npoVar instanceof mpo;
                    MapLayerMenuSheetFragment mapLayerMenuSheetFragment = this.c;
                    if (z) {
                        g4k g4kVarX = mapLayerMenuSheetFragment.X();
                        qlo qloVar = ((mpo) npoVar).a;
                        qloVar.getClass();
                        w23 w23VarC = g4kVarX.U4().c(qloVar);
                        if (w23VarC != null) {
                            ln1.f0(a930.G(g4kVarX), null, null, new ep5(true, g4kVarX, w23VarC, qloVar, null, (byte) 3), 3);
                        }
                        if (g4kVarX.U4().n == null && g4kVarX.U4().q == null) {
                            g4kVarX.P6();
                        }
                    } else if (npoVar instanceof lpo) {
                        g4k g4kVarX2 = mapLayerMenuSheetFragment.X();
                        qlo qloVar2 = ((lpo) npoVar).a;
                        qloVar2.getClass();
                        w23 w23VarC2 = g4kVarX2.U4().c(qloVar2);
                        if (w23VarC2 != null) {
                            ln1.f0(a930.G(g4kVarX2), null, null, new ep5(false, g4kVarX2, w23VarC2, qloVar2, null, (byte) 3), 3);
                        }
                    }
                    return Unit.a;
                }
                k530.a();
                return null;
            default:
                p3k p3kVar = (p3k) obj;
                MapLayerMenuSheetFragment mapLayerMenuSheetFragment2 = this.c;
                g7 g7Var = mapLayerMenuSheetFragment2.f;
                y.a("MapLayerMenuSheetFragment", "AD, MapLayerMenuUiEvent: " + p3kVar);
                if (p3kVar instanceof j3k) {
                    mapLayerMenuSheetFragment2.V();
                } else if (p3kVar instanceof g3k) {
                    String str = ((g3k) p3kVar).a;
                    if (mapLayerMenuSheetFragment2.Z().c) {
                        m4k m4kVarY = mapLayerMenuSheetFragment2.Y();
                        if (m4kVarY != null) {
                            m4kVarY.l(str);
                            if (mapLayerMenuSheetFragment2.Z().i != MapPageContext.Explore) {
                                mapLayerMenuSheetFragment2.V();
                            }
                        }
                    } else {
                        i43.Companion.getClass();
                        i43 i43VarA = g43.a(str);
                        if (i43VarA != null) {
                            gxj gxjVar = (gxj) mapLayerMenuSheetFragment2.g.getValue();
                            y.a("MapDisplayFragmentViewModel", "setBaseLayerStyle: " + i43VarA);
                            gxjVar.B = i43VarA;
                            e6x e6xVar = gxjVar.I;
                            do {
                                value3 = e6xVar.getValue();
                            } while (!e6xVar.k(value3, hxj.a((hxj) value3, false, i43VarA, null, null, null, null, false, false, null, 2045)));
                        }
                    }
                } else if (p3kVar instanceof k3k) {
                    tfg tfgVar = ((k3k) p3kVar).a;
                    ArrayList arrayList = new ArrayList();
                    for (Object obj2 : tfgVar.b) {
                        if (obj2 instanceof q2k) {
                            arrayList.add(obj2);
                        }
                    }
                    ArrayList arrayList2 = new ArrayList(jz4.q(10, arrayList));
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        arrayList2.add(((q2k) it.next()).getOverlayType());
                    }
                    ArrayList arrayList3 = new ArrayList(arrayList2);
                    qlo.Companion.getClass();
                    if (arrayList3.containsAll(qlo.h)) {
                        arrayList3.remove(qlo.SurfaceTypeOverlay);
                    }
                    ((f7k) g7Var.getValue()).E6(new o6k(arrayList3));
                    g4k g4kVarX3 = mapLayerMenuSheetFragment2.X();
                    ln1.f0(a930.G(g4kVarX3), null, null, new v3k((Object) g4kVarX3, (Object) arrayList3, continuation2, (byte) 2), 3);
                    ((g0k) mapLayerMenuSheetFragment2.e.getValue()).B6(arrayList3);
                } else if (p3kVar instanceof e3k) {
                    String str2 = ((e3k) p3kVar).a;
                    x1h x1hVar = mapLayerMenuSheetFragment2.X().i;
                    s0o s0oVar = x1hVar.a;
                    if (s0oVar.a()) {
                        d6e.C("Begin download for: ", str2, "MapLayerMenuSheetFragment");
                        cf7Var = mapLayerMenuSheetFragment2.q;
                        if (cf7Var != null) {
                            Intrinsics.l("tileLayerSelectorHelper");
                            throw null;
                        }
                        cf7Var.a(str2);
                    } else {
                        czj czjVar = x1hVar.b;
                        if (Intrinsics.f((String) czjVar.b.getValue(czjVar, czj.c[0]), "all") && s0oVar.isConnected()) {
                            d6e.C("Begin download for: ", str2, "MapLayerMenuSheetFragment");
                            cf7Var = mapLayerMenuSheetFragment2.q;
                            if (cf7Var != null) {
                                Intrinsics.l("tileLayerSelectorHelper");
                                throw null;
                            }
                            cf7Var.a(str2);
                        } else {
                            new ftg("LayerMenuWifiOnlyDownloadDialog", mapLayerMenuSheetFragment2, new hpg((byte) 7), new alg((byte) 23), new ojd(new xfi(mapLayerMenuSheetFragment2, str2, (byte) 10), (byte) 27)).q();
                        }
                    }
                } else if (p3kVar instanceof d3k) {
                    d3k d3kVar = (d3k) p3kVar;
                    String str3 = d3kVar.a;
                    d6e.C("AD, Begin delete for: ", str3, "MapLayerMenuSheetFragment");
                    j jVar = (j) mapLayerMenuSheetFragment2.h.getValue();
                    ln1.f0(a930.G(jVar), null, null, new v3k(jVar, new ojr(str3, d3kVar.b, d3kVar.c, d3kVar.d), continuation2, HttpConstants.CR), 3);
                } else if (p3kVar instanceof m3k) {
                    MapIdentifier mapIdentifier = ((m3k) p3kVar).a;
                    l8i viewLifecycleOwner = mapLayerMenuSheetFragment2.getViewLifecycleOwner();
                    viewLifecycleOwner.getClass();
                    ln1.f0(vbh.B(viewLifecycleOwner.getLifecycle()), null, null, new lki((Object) mapLayerMenuSheetFragment2, (Object) mapIdentifier, continuation2, (byte) 29), 3);
                } else if (p3kVar instanceof l3k) {
                    long j = ((l3k) p3kVar).a;
                    int i = ParkActivity.L;
                    Context contextRequireContext = mapLayerMenuSheetFragment2.requireContext();
                    contextRequireContext.getClass();
                    mapLayerMenuSheetFragment2.startActivity(a.a(contextRequireContext, j, null, null, 12));
                    mapLayerMenuSheetFragment2.V();
                } else if (p3kVar instanceof h3k) {
                    g4k g4kVarX4 = mapLayerMenuSheetFragment2.X();
                    b6x b6xVar = g4kVarX4.c;
                    b6xVar.getClass();
                    e6x e6xVar2 = b6xVar.c;
                    do {
                        value2 = e6xVar2.getValue();
                        ((h4k) b6xVar.U4()).getClass();
                        j4k j4kVar = g4kVarX4.e;
                        h4kVarU5 = g4kVarX4.U4();
                        j4kVar.getClass();
                        h4kVarU5.getClass();
                    } while (!e6xVar2.k(value2, h4k.d(h4kVarU5, null, 0, false, true, null, null, null, null, null, false, null, null, false, null, 65519)));
                } else if (p3kVar instanceof i3k) {
                    g4k g4kVarX5 = mapLayerMenuSheetFragment2.X();
                    b6x b6xVar2 = g4kVarX5.c;
                    b6xVar2.getClass();
                    e6x e6xVar3 = b6xVar2.c;
                    do {
                        value = e6xVar3.getValue();
                        ((h4k) b6xVar2.U4()).getClass();
                        j4k j4kVar2 = g4kVarX5.e;
                        h4kVarU4 = g4kVarX5.U4();
                        j4kVar2.getClass();
                        h4kVarU4.getClass();
                    } while (!e6xVar3.k(value, h4k.d(h4kVarU4, null, 0, false, false, null, null, null, null, null, false, null, null, false, null, 65519)));
                } else if (p3kVar instanceof o3k) {
                    baw bawVar = mapLayerMenuSheetFragment2.j;
                    if (bawVar == null) {
                        Intrinsics.l("showUpsell");
                        throw null;
                    }
                    q qVarRequireActivity = mapLayerMenuSheetFragment2.requireActivity();
                    qVarRequireActivity.getClass();
                    ((car) bawVar).c(qVarRequireActivity, ((o3k) p3kVar).a, mapLayerMenuSheetFragment2.k);
                } else if (p3kVar instanceof n3k) {
                    ((f7k) g7Var.getValue()).E6(new p6k(((n3k) p3kVar).a, mapLayerMenuSheetFragment2.Z().i, v6k.LayerMenuInteraction));
                } else {
                    if (!Intrinsics.f(p3kVar, f3k.a)) {
                        k530.a();
                        return null;
                    }
                    int i2 = SavedActivity.y1;
                    Context contextRequireContext2 = mapLayerMenuSheetFragment2.requireContext();
                    contextRequireContext2.getClass();
                    u8h u8hVar = mapLayerMenuSheetFragment2.c;
                    if (u8hVar == null) {
                        Intrinsics.l("json");
                        throw null;
                    }
                    mapLayerMenuSheetFragment2.startActivity(sju.h(contextRequireContext2, u8hVar, new itl(qnl.Areas, null)));
                    mapLayerMenuSheetFragment2.V();
                }
                return Unit.a;
        }
    }
}
