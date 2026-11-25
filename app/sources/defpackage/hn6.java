package defpackage;

import com.qazaqtour.qazaqtour.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class hn6 implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;

    public /* synthetic */ hn6(g4k g4kVar, List list, e60 e60Var, bsh bshVar, boolean z, i1r i1rVar) {
        this.b = (byte) 3;
        this.d = g4kVar;
        this.e = list;
        this.f = e60Var;
        this.g = bshVar;
        this.c = z;
        this.h = i1rVar;
    }

    /* JADX WARN: Code duplicated, block: B:53:0x01ea  */
    /* JADX WARN: Type inference failed for: r13v10 */
    /* JADX WARN: Type inference failed for: r13v8 */
    /* JADX WARN: Type inference failed for: r13v9, types: [boolean, byte] */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        pmy pmyVar;
        guh guhVar;
        guh guhVar2;
        Object obj2;
        ?? r13;
        byte b;
        boolean z;
        boolean z2;
        Function0 function0;
        byte b2 = this.b;
        int i = 10;
        int i2 = 2;
        Object obj3 = this.h;
        boolean z3 = this.c;
        Object obj4 = this.g;
        Object obj5 = this.f;
        Object obj6 = this.e;
        Object obj7 = this.d;
        int i3 = 1;
        switch (b2) {
            case 0:
                x5i x5iVar = (x5i) obj7;
                e430 e430Var = (e430) obj6;
                lly llyVar = (lly) obj5;
                vly vlyVar = (vly) obj4;
                e2o e2oVar = (e2o) obj3;
                guh guhVar3 = (guh) obj;
                x5iVar.h = guhVar3;
                fny fnyVarH = x5iVar.h();
                if (fnyVarH != null) {
                    fnyVarH.b = guhVar3;
                }
                if (z3) {
                    if (x5iVar.b() == rhf.Selection) {
                        if (x5iVar.n() && ((i2i) e430Var).c()) {
                            llyVar.s();
                        } else {
                            llyVar.m();
                        }
                        x5iVar.C(ga20.g(llyVar, true));
                        x5iVar.B(ga20.g(llyVar, false));
                        x5iVar.z(tny.c(vlyVar.b));
                    } else if (x5iVar.b() == rhf.Cursor) {
                        x5iVar.z(ga20.g(llyVar, true));
                    }
                    cn3.m0(x5iVar, vlyVar, e2oVar);
                    fny fnyVarH2 = x5iVar.h();
                    if (fnyVarH2 != null && (pmyVar = x5iVar.e) != null && x5iVar.c() && (guhVar = fnyVarH2.b) != null && guhVar.h() && (guhVar2 = fnyVarH2.c) != null) {
                        eny enyVar = fnyVarH2.a;
                        j1 j1Var = new j1(guhVar, (byte) 10);
                        zis zisVarI0 = o41.i0(guhVar);
                        zis zisVarA = guhVar.A(guhVar2, false);
                        if (Intrinsics.f((pmy) pmyVar.a.b.get(), pmyVar)) {
                            pmyVar.b.f(vlyVar, e2oVar, enyVar, j1Var, zisVarI0, zisVarA);
                        }
                    }
                }
                return Unit.a;
            case 1:
                String str = (String) obj6;
                String str2 = (String) obj5;
                String str3 = (String) obj4;
                Function1 function1 = (Function1) obj3;
                miv mivVar = (miv) obj;
                mivVar.getClass();
                jiv.k(mivVar, 2);
                jiv.g(mivVar, (String) obj7);
                if (!z3) {
                    str = str2;
                }
                liv livVar = hiv.b;
                dgh dghVar = jiv.a[0];
                mivVar.d(livVar, str);
                jiv.c(mivVar, str3, new kk4((byte) 1, function1, z3));
                return Unit.a;
            case 2:
                b53 b53Var = (b53) obj6;
                final q5f q5fVar = (q5f) obj5;
                Function2 function2 = (Function2) obj4;
                f6f f6fVar = (f6f) obj3;
                gwh gwhVar = (gwh) obj;
                gwhVar.getClass();
                for (m5f m5fVar : (List) obj7) {
                    if (m5fVar != null) {
                        boolean z4 = m5fVar instanceof j5f;
                        byte b3 = 8;
                        byte b4 = 5;
                        l7l l7lVar = l7l.b;
                        if (z4) {
                            j5f j5fVar = (j5f) m5fVar;
                            y2e y2eVar = new y2e(f6fVar, q5fVar, b4);
                            b53Var.getClass();
                            q5fVar.getClass();
                            gwhVar.d((5 & 1) != 0 ? null : "lists-tab-ctas", new bxe(b3), null, new gh5(true, 1874281111, new ml((o7l) l7lVar, new bpy(R.string.map_layer_menu_tab_title_base), false, (Function0) null)));
                            doj.Q(gwhVar, j5fVar.a, q5fVar, null, null, 24);
                            tfg tfgVar = j5fVar.b;
                            byte b5 = 20;
                            if (z3) {
                                b6f b6fVar = new b6f(b53Var, (byte) 0);
                                doj.Q(gwhVar, tfgVar, q5fVar, ln1.Z(vbh.S(l7lVar, new uu1(b6fVar, (byte) 2)), new w1(b6fVar, b5)), null, 16);
                            } else {
                                if (!tfgVar.b.isEmpty()) {
                                    bxe bxeVar = new bxe((byte) 6);
                                    r13 = 1;
                                    gh5 gh5Var = new gh5(true, -279637372, new pk(j5fVar, b53Var, y2eVar, b5));
                                    b = 5;
                                    gwhVar.d((5 & 1) != 0 ? null : "lists-tab-ctas", bxeVar, null, gh5Var);
                                }
                                doj.M(gwhVar, j5fVar.c, q5fVar);
                                if (function2 != null) {
                                    gwhVar.d((5 & 1) != 0 ? null : "lists-tab-ctas", new bxe(b), null, new gh5(r13, -462172580, new nq(function2, r13)));
                                }
                            }
                            b = 5;
                            r13 = 1;
                            doj.M(gwhVar, j5fVar.c, q5fVar);
                            if (function2 != null) {
                                gwhVar.d((5 & 1) != 0 ? null : "lists-tab-ctas", new bxe(b), null, new gh5(r13, -462172580, new nq(function2, r13)));
                            }
                        } else if (m5fVar instanceof k5f) {
                            k5f k5fVar = (k5f) m5fVar;
                            tfg tfgVar2 = k5fVar.a;
                            q5fVar.getClass();
                            List list = tfgVar2.b;
                            if (list.isEmpty()) {
                                z = false;
                            } else {
                                Iterator it = list.iterator();
                                while (true) {
                                    if (it.hasNext()) {
                                        p5f p5fVar = (p5f) it.next();
                                        r2k r2kVar = p5fVar.a;
                                        q2k q2kVar = r2kVar instanceof q2k ? (q2k) r2kVar : null;
                                        if ((q2kVar != null ? q2kVar.getOverlayType() : null) == qlo.HeatmapOverlay && (p5fVar.b instanceof fth)) {
                                            z = true;
                                        }
                                    } else {
                                        z = false;
                                    }
                                }
                            }
                            bpy bpyVar = new bpy(R.string.map_layer_menu_tab_title_overlays);
                            final byte b6 = 0;
                            o7l o7lVarC = oy2.C(l7lVar, null, new Function0() { // from class: c6f
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    byte b7 = b6;
                                    q5f q5fVar2 = q5fVar;
                                    switch (b7) {
                                        case 0:
                                            ((g4k) q5fVar2.a).R6();
                                            break;
                                        default:
                                            q5fVar2.getClass();
                                            g4k g4kVar = (g4k) q5fVar2.a;
                                            g4kVar.getClass();
                                            ln1.f0(a930.G(g4kVar), null, null, new s3k(g4kVar, null, (byte) 3), 3);
                                            break;
                                    }
                                    return Unit.a;
                                }
                            });
                            boolean z5 = k5fVar.b;
                            if (z5 && z) {
                                z2 = true;
                                final char c = 1 == true ? 1 : 0;
                                function0 = new Function0() { // from class: c6f
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        byte b7 = c;
                                        q5f q5fVar2 = q5fVar;
                                        switch (b7) {
                                            case 0:
                                                ((g4k) q5fVar2.a).R6();
                                                break;
                                            default:
                                                q5fVar2.getClass();
                                                g4k g4kVar = (g4k) q5fVar2.a;
                                                g4kVar.getClass();
                                                ln1.f0(a930.G(g4kVar), null, null, new s3k(g4kVar, null, (byte) 3), 3);
                                                break;
                                        }
                                        return Unit.a;
                                    }
                                };
                            } else {
                                z2 = true;
                                function0 = null;
                            }
                            gwhVar.d((5 & 1) != 0 ? null : "lists-tab-ctas", new bxe(b3), null, new gh5(z2, 1874281111, new ml(o7lVarC, bpyVar, z5, function0)));
                            doj.Q(gwhVar, tfgVar2, q5fVar, null, new rud(1, k5fVar, k5f.class, "checkboxOf", "checkboxOf(Lcom/qazaqtour/infra/ui/compose/map/layer/menu/component/redesign/GridMenuItem;)Lcom/qazaqtour/infra/ui/compose/map/layer/menu/component/redesign/TileCheckbox;", 0, (byte) 20), 8);
                        } else {
                            obj2 = null;
                            if (m5fVar instanceof l5f) {
                                q5fVar.getClass();
                                doj.M(gwhVar, ((l5f) m5fVar).a, q5fVar);
                            }
                        }
                    } else {
                        obj2 = null;
                    }
                    k530.a();
                    return obj2;
                }
                return Unit.a;
            default:
                g4k g4kVar = (g4k) obj7;
                List list2 = (List) obj6;
                e60 e60Var = (e60) obj5;
                bsh bshVar = (bsh) obj4;
                i1r i1rVar = (i1r) obj3;
                j4k j4kVar = g4kVar.e;
                h4k h4kVarU4 = g4kVar.U4();
                k9p k9pVar = bshVar.b;
                List list3 = bshVar.c;
                boolean z6 = g4kVar.F;
                j4kVar.getClass();
                h4kVarU4.getClass();
                list2.getClass();
                list3.getClass();
                tfg tfgVar3 = h4kVarU4.b;
                ArrayList arrayList = new ArrayList(jz4.q(10, tfgVar3));
                for (b3k b3kVarA : tfgVar3.b) {
                    n5y n5yVar = b3kVarA.a;
                    boolean z7 = b3kVarA.b;
                    int i4 = i4k.b[n5yVar.ordinal()];
                    if (i4 == i3) {
                        bqj bqjVar = new bqj();
                        List<z33> list4 = list2;
                        int iA = rjk.a(jz4.q(i, list4));
                        if (iA < 16) {
                            iA = 16;
                        }
                        Map linkedHashMap = new LinkedHashMap(iA);
                        for (z33 z33Var : list4) {
                            linkedHashMap.put(z33Var, z33Var.b);
                        }
                        bqjVar.putAll(linkedHashMap);
                        if (z3) {
                            a7c a7cVar = new a7c(i1rVar);
                            bqjVar.put(a7cVar, a7cVar.toLayerMenuItemViewState(z7, false));
                        }
                        Unit unit = Unit.a;
                        b3kVarA = b3k.a(b3kVarA, new yfg(bqjVar.b()));
                    } else if (i4 == i2) {
                        LinkedHashMap linkedHashMapN = sjk.n(b3kVarA.i);
                        h7c h7cVar = h7c.NearbyTrails;
                        ith ithVar = (ith) linkedHashMapN.get(h7cVar);
                        if (ithVar != null) {
                            linkedHashMapN.put(h7cVar, h7cVar.toLayerMenuItemViewState(z7, ithVar instanceof fth));
                        }
                        h7c h7cVar2 = h7c.Poi;
                        ith ithVar2 = (ith) linkedHashMapN.get(h7cVar2);
                        if (ithVar2 != null) {
                            if (z6) {
                                linkedHashMapN.put(h7cVar2, h7cVar2.toLayerMenuItemViewState(z7, ithVar2 instanceof fth));
                            } else {
                                linkedHashMapN.remove(h7cVar2);
                            }
                        }
                        Unit unit2 = Unit.a;
                        b3kVarA = b3k.a(b3kVarA, new yfg(linkedHashMapN));
                    } else if (i4 != 3) {
                        k530.a();
                        return null;
                    }
                    arrayList.add(b3kVarA);
                    i = 10;
                    i2 = 2;
                    i3 = 1;
                }
                return h4k.d(h4kVarU4, isg.c0(arrayList), 0, false, false, null, e60Var, k9pVar, list3, null, false, null, null, false, null, 56894);
        }
    }

    public /* synthetic */ hn6(byte b, Object obj, Object obj2, Object obj3, Object obj4, Object obj5, boolean z) {
        this.b = b;
        this.d = obj;
        this.c = z;
        this.e = obj2;
        this.f = obj3;
        this.g = obj4;
        this.h = obj5;
    }
}
