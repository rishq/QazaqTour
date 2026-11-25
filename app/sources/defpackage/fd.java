package defpackage;

import android.location.Location;
import com.qazaqtour.qazaqtour.R;
import com.mapbox.maps.MapView;
import io.netty.handler.codec.http.HttpConstants;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class fd extends lwx implements y3e {
    public final /* synthetic */ byte h;
    public /* synthetic */ Object i;
    public /* synthetic */ Object j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fd() {
        super(3, null);
        this.h = (byte) 25;
    }

    @Override // defpackage.y3e
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        byte b = 3;
        switch (this.h) {
            case 0:
                fd fdVar = new fd((int) b, (Continuation) obj3, (byte) 0);
                fdVar.i = (ad) obj;
                fdVar.j = (ad) obj2;
                return fdVar.invokeSuspend(Unit.a);
            case 1:
                fd fdVar2 = new fd((int) b, (Continuation) obj3, (byte) 1);
                fdVar2.i = (lxm) obj;
                fdVar2.j = (h03) obj2;
                return fdVar2.invokeSuspend(Unit.a);
            case 2:
                fd fdVar3 = new fd((int) b, (Continuation) obj3, (byte) 2);
                fdVar3.i = (x80) obj;
                fdVar3.j = (x80) obj2;
                return fdVar3.invokeSuspend(Unit.a);
            case 3:
                fd fdVar4 = new fd(b, (Continuation) obj3, b);
                fdVar4.i = (rs1) obj;
                fdVar4.j = (b2f) obj2;
                return fdVar4.invokeSuspend(Unit.a);
            case 4:
                fd fdVar5 = new fd(this.j, (Continuation) obj3, (byte) 4);
                fdVar5.i = (List) obj;
                return fdVar5.invokeSuspend(Unit.a);
            case 5:
                fd fdVar6 = new fd((int) b, (Continuation) obj3, (byte) 5);
                fdVar6.i = (List) obj;
                fdVar6.j = (vie) obj2;
                return fdVar6.invokeSuspend(Unit.a);
            case 6:
                fd fdVar7 = new fd((int) b, (Continuation) obj3, (byte) 6);
                fdVar7.i = (List) obj;
                fdVar7.j = (q0u) obj2;
                return fdVar7.invokeSuspend(Unit.a);
            case 7:
                fd fdVar8 = new fd((int) b, (Continuation) obj3, (byte) 7);
                fdVar8.i = (ioh) obj;
                fdVar8.j = (Set) obj2;
                return fdVar8.invokeSuspend(Unit.a);
            case 8:
                fd fdVar9 = new fd((int) b, (Continuation) obj3, (byte) 8);
                fdVar9.i = (tfg) obj;
                fdVar9.j = (obe) obj2;
                return fdVar9.invokeSuspend(Unit.a);
            case 9:
                fd fdVar10 = new fd((int) b, (Continuation) obj3, (byte) 9);
                fdVar10.i = (lxm) obj;
                fdVar10.j = (lxm) obj2;
                return fdVar10.invokeSuspend(Unit.a);
            case 10:
                fd fdVar11 = new fd((int) b, (Continuation) obj3, (byte) 10);
                fdVar11.i = (p1a) obj;
                fdVar11.j = (p1a) obj2;
                return fdVar11.invokeSuspend(Unit.a);
            case 11:
                fd fdVar12 = new fd((int) b, (Continuation) obj3, (byte) 11);
                fdVar12.i = (jsp) obj;
                fdVar12.j = (List) obj2;
                return fdVar12.invokeSuspend(Unit.a);
            case 12:
                fd fdVar13 = new fd(this.j, (Continuation) obj3, (byte) 12);
                fdVar13.i = (MapView) obj2;
                return fdVar13.invokeSuspend(Unit.a);
            case 13:
                fd fdVar14 = new fd(b, (Continuation) obj3, HttpConstants.CR);
                fdVar14.i = (e7w) obj;
                fdVar14.j = (wr20) obj2;
                return fdVar14.invokeSuspend(Unit.a);
            case 14:
                fd fdVar15 = new fd((int) b, (Continuation) obj3, (byte) 14);
                fdVar15.i = (vrb) obj;
                fdVar15.j = (Map) obj2;
                return fdVar15.invokeSuspend(Unit.a);
            case 15:
                fd fdVar16 = new fd((int) b, (Continuation) obj3, (byte) 15);
                fdVar16.i = (ftb) obj;
                fdVar16.j = (List) obj2;
                return fdVar16.invokeSuspend(Unit.a);
            case 16:
                fd fdVar17 = new fd((int) b, (Continuation) obj3, (byte) 16);
                fdVar17.i = (puq) obj;
                fdVar17.j = (fuq) obj2;
                return fdVar17.invokeSuspend(Unit.a);
            case 17:
                fd fdVar18 = new fd((int) b, (Continuation) obj3, (byte) 17);
                fdVar18.i = (qmb) obj;
                fdVar18.j = (tdb) obj2;
                return fdVar18.invokeSuspend(Unit.a);
            case 18:
                fd fdVar19 = new fd((int) b, (Continuation) obj3, (byte) 18);
                fdVar19.i = (dke) obj;
                fdVar19.j = (rie) obj2;
                return fdVar19.invokeSuspend(Unit.a);
            case 19:
                fd fdVar20 = new fd((int) b, (Continuation) obj3, (byte) 19);
                fdVar20.i = (nkf) obj;
                fdVar20.j = (cxz) obj2;
                return fdVar20.invokeSuspend(Unit.a);
            case 20:
                fd fdVar21 = new fd(this.j, (Continuation) obj3, (byte) 20);
                fdVar21.i = (List) obj2;
                return fdVar21.invokeSuspend(Unit.a);
            case 21:
                Object obj4 = ((gct) obj).b;
                fd fdVar22 = new fd((int) b, (Continuation) obj3, (byte) 21);
                fdVar22.i = obj4;
                fdVar22.j = (List) obj2;
                return fdVar22.invokeSuspend(Unit.a);
            case 22:
                Object obj5 = ((gct) obj).b;
                fd fdVar23 = new fd((int) b, (Continuation) obj3, (byte) 22);
                fdVar23.i = obj5;
                fdVar23.j = (nsw) obj2;
                return fdVar23.invokeSuspend(Unit.a);
            case 23:
                fd fdVar24 = new fd((int) b, (Continuation) obj3, (byte) 23);
                fdVar24.i = (Pair) obj;
                fdVar24.j = (nli) obj2;
                return fdVar24.invokeSuspend(Unit.a);
            case 24:
                fd fdVar25 = new fd(this.j, (Continuation) obj3, (byte) 24);
                fdVar25.i = (MapView) obj2;
                return fdVar25.invokeSuspend(Unit.a);
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                fd fdVar26 = new fd((int) b, (Continuation) obj3, (byte) 25);
                fdVar26.i = (i43) obj;
                fdVar26.j = (Map) obj2;
                return fdVar26.invokeSuspend(Unit.a);
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                fd fdVar27 = new fd((int) b, (Continuation) obj3, (byte) 26);
                fdVar27.i = (Map) obj;
                fdVar27.j = (t1d) obj2;
                return fdVar27.invokeSuspend(Unit.a);
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                fd fdVar28 = new fd((int) b, (Continuation) obj3, (byte) 27);
                fdVar28.i = (hel) obj;
                fdVar28.j = (Set) obj2;
                return fdVar28.invokeSuspend(Unit.a);
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                fd fdVar29 = new fd((int) b, (Continuation) obj3, (byte) 28);
                fdVar29.i = (Location) obj;
                fdVar29.j = (fql) obj2;
                return fdVar29.invokeSuspend(Unit.a);
            default:
                fd fdVar30 = new fd((int) b, (Continuation) obj3, (byte) 29);
                fdVar30.i = (kee) obj;
                fdVar30.j = (Pair) obj2;
                return fdVar30.invokeSuspend(Unit.a);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v21 */
    /* JADX WARN: Type inference failed for: r4v22 */
    /* JADX WARN: Type inference failed for: r4v24, types: [y9a] */
    /* JADX WARN: Type inference failed for: r4v25, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r4v36 */
    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        k9p k9pVar;
        Object value;
        zi ziVar;
        fj fjVar;
        gz1 gz1Var = null;
        ?? arrayList = 0;
        gz1Var = null;
        switch (this.h) {
            case 0:
                ad adVar = (ad) this.i;
                ad adVar2 = (ad) this.j;
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                return new dd(adVar, adVar2);
            case 1:
                lxm lxmVar = (lxm) this.i;
                h03 h03Var = (h03) this.j;
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                return new Pair(lxmVar, h03Var);
            case 2:
                x80 x80Var = (x80) this.i;
                x80 x80Var2 = (x80) this.j;
                vo6 vo6Var3 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                if (x80Var2 == null) {
                    return new x80();
                }
                n3l n3lVar = x80Var2.a;
                if (n3lVar == null) {
                    n3lVar = x80Var.a;
                }
                return new x80(n3lVar, x80Var2.b);
            case 3:
                rs1 rs1Var = (rs1) this.i;
                b2f b2fVar = (b2f) this.j;
                vo6 vo6Var4 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                return (b2fVar != null && 1.0d - (b2fVar.a / b2fVar.b) >= 0.1d) ? rs1.WeakGps : rs1Var;
            case 4:
                List list = (List) this.i;
                vo6 vo6Var5 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                ky1 ky1Var = (ky1) this.j;
                List list2 = (List) ky1Var.z.getValue();
                if (list2 != null) {
                    if (list2.size() != 1) {
                        list2 = null;
                    }
                    if (list2 != null) {
                        gz1Var = (gz1) CollectionsKt.U(list2);
                    }
                }
                ArrayList arrayList2 = new ArrayList(jz4.q(10, list));
                for (Iterator it = r1.iterator(); it.hasNext(); it = it) {
                    bxs bxsVar = (bxs) it.next();
                    cz1 cz1Var = ky1Var.d;
                    cz1Var.getClass();
                    bxsVar.getClass();
                    dz1 dz1Var = bxsVar.a;
                    long j = dz1Var.a;
                    apy apyVarF = dpy.f(dz1Var.c);
                    boolean zBooleanValue = ((Boolean) cz1Var.e.getValue()).booleanValue();
                    axs axsVar = bxsVar.c;
                    uoy uoyVarB = cz1Var.b(axsVar.a, zBooleanValue);
                    mx8 mx8Var = mx8.a;
                    arrayList2.add(new sv1(j, apyVarF, uoyVarB, gz1Var == null ? tv1.Static : gz1.a(gz1Var.a, dz1Var.a) ? tv1.Active : tv1.Inactive, dz1Var.d, axsVar.a, axsVar.c));
                    ky1Var = ky1Var;
                }
                return isg.c0(arrayList2);
            case 5:
                List list3 = (List) this.i;
                vie vieVar = (vie) this.j;
                vo6 vo6Var6 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                ArrayList arrayList3 = new ArrayList();
                for (Object obj2 : list3) {
                    if (((bxs) obj2).a.b.b(vieVar) < 0.16093d) {
                        arrayList3.add(obj2);
                    }
                }
                return arrayList3;
            case 6:
                List list4 = (List) this.i;
                q0u q0uVar = (q0u) this.j;
                vo6 vo6Var7 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                if (q0uVar == null) {
                    list4 = null;
                }
                if (list4 == null) {
                    return null;
                }
                ArrayList arrayList4 = new ArrayList();
                Iterator it2 = list4.iterator();
                while (it2.hasNext()) {
                    oz4.w(arrayList4, x2j.j0((cci) it2.next()));
                }
                return wgj.V(arrayList4);
            case 7:
                ioh iohVar = (ioh) this.i;
                Set set = (Set) this.j;
                vo6 vo6Var8 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                return set.contains(qlo.LandBoundariesOverlay) ? new uor(iohVar.e) : uor.c;
            case 8:
                tfg tfgVar = (tfg) this.i;
                obe obeVar = (obe) this.j;
                vo6 vo6Var9 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                return new pce(obeVar, tfgVar, 0, 0, false, 56);
            case 9:
                lxm lxmVar2 = (lxm) this.i;
                lxm lxmVar3 = (lxm) this.j;
                vo6 vo6Var10 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                return lxmVar3 == null ? lxmVar2 : lxmVar3;
            case 10:
                p1a p1aVar = (p1a) this.i;
                p1a p1aVar2 = (p1a) this.j;
                vo6 vo6Var11 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                return p1aVar2 == null ? p1aVar : p1aVar2;
            case 11:
                jsp jspVar = (jsp) this.i;
                List list5 = (List) this.j;
                vo6 vo6Var12 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                return new Pair(jspVar, list5);
            case 12:
                MapView mapView = (MapView) this.i;
                vo6 vo6Var13 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                ((ybb) this.j).invoke(mapView);
                return Unit.a;
            case 13:
                e7w e7wVar = (e7w) this.i;
                wr20 wr20Var = (wr20) this.j;
                vo6 vo6Var14 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                ur20 ur20Var = wr20Var instanceof ur20 ? (ur20) wr20Var : null;
                if (e7wVar != e7w.WaypointCategoryPicker || ur20Var == null) {
                    return nu20.a;
                }
                or20 or20Var = ur20Var.a;
                tr20 tr20Var = ur20Var.b;
                return new ou20(tr20Var.a, tr20Var.g, or20Var);
            case 14:
                vrb vrbVar = (vrb) this.i;
                Map map = (Map) this.j;
                vo6 vo6Var15 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                if (vrbVar == null || (k9pVar = (k9p) map.get(new q6p(vrbVar.a))) == null) {
                    return null;
                }
                return f9j.F(k9pVar);
            case 15:
                ftb ftbVar = (ftb) this.i;
                List list6 = (List) this.j;
                vo6 vo6Var16 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                etb etbVar = ftbVar instanceof etb ? (etb) ftbVar : null;
                if (etbVar != null) {
                    arrayList = new ArrayList();
                    for (Object obj3 : list6) {
                        if (etbVar.a().contains(new v30(((l6i) obj3).a.c.b))) {
                            arrayList.add(obj3);
                        }
                    }
                }
                if (arrayList == 0) {
                    arrayList = y9a.b;
                }
                return isg.c0((Collection) arrayList);
            case 16:
                puq puqVar = (puq) this.i;
                fuq fuqVar = (fuq) this.j;
                vo6 vo6Var17 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                return new puq(puqVar.a, puqVar.b, null, fuqVar, 4);
            case 17:
                qmb qmbVar = (qmb) this.i;
                tdb tdbVar = (tdb) this.j;
                vo6 vo6Var18 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                if (qmbVar instanceof pmb) {
                    return new clb((pmb) qmbVar);
                }
                return tdbVar instanceof sdb ? new alb((sdb) tdbVar) : blb.a;
            case 18:
                dke dkeVar = (dke) this.i;
                rie rieVar = (rie) this.j;
                vo6 vo6Var19 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                return s7f.s.c(dkeVar, rieVar) ? eke.a(rieVar) : dkeVar;
            case 19:
                nkf nkfVar = (nkf) this.i;
                cxz cxzVar = (cxz) this.j;
                vo6 vo6Var20 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                int i = tkf.a[nkfVar.ordinal()];
                if (i == 1) {
                    return cxzVar;
                }
                if (i == 2) {
                    return new dxz(new bpy(R.string.reviews_search_filter_list_title));
                }
                if (i == 3) {
                    return exz.a;
                }
                k530.a();
                return null;
            case 20:
                List list7 = (List) this.i;
                vo6 vo6Var21 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                ArrayList arrayList5 = new ArrayList();
                for (Object obj4 : list7) {
                    if (((e120) obj4).c == x120.Recording) {
                        arrayList5.add(obj4);
                    }
                }
                ArrayList arrayList6 = new ArrayList(jz4.q(10, arrayList5));
                Iterator it3 = arrayList5.iterator();
                while (it3.hasNext()) {
                    arrayList6.add(new r30(((e120) it3.next()).a));
                }
                tfg tfgVarC0 = isg.c0(arrayList6);
                e6x e6xVar = ((rgg) this.j).k;
                do {
                    value = e6xVar.getValue();
                    ziVar = (zi) value;
                    fjVar = ziVar.c;
                } while (!e6xVar.k(value, zi.a(ziVar, null, null, fjVar != null ? z0v.O(fjVar, tfgVarC0, ziVar.e) : null, tfgVarC0, null, null, 51)));
                return Unit.a;
            case 21:
                Object obj5 = this.i;
                List list8 = (List) this.j;
                vo6 vo6Var22 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                return new Pair(new gct(obj5), list8);
            case 22:
                Object obj6 = this.i;
                nsw nswVar = (nsw) this.j;
                vo6 vo6Var23 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                return new Pair(new gct(obj6), nswVar);
            case 23:
                Pair pair = (Pair) this.i;
                nli nliVar = (nli) this.j;
                vo6 vo6Var24 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                gct gctVar = (gct) pair.b;
                Object obj7 = gctVar.b;
                return new tz00(gctVar, (nsw) pair.c, nliVar);
            case 24:
                MapView mapView2 = (MapView) this.i;
                vo6 vo6Var25 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                mapView2.setMaximumFps(((mek) this.j).d.g);
                return Unit.a;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                i43 i43Var = (i43) this.i;
                Map map2 = (Map) this.j;
                vo6 vo6Var26 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                return new Pair(i43Var, map2.get(i43Var.getLayerUid()));
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                Map map3 = (Map) this.i;
                t1d t1dVar = (t1d) this.j;
                vo6 vo6Var27 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                return new Pair(map3, t1dVar);
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                hel helVar = (hel) this.i;
                Set set2 = (Set) this.j;
                vo6 vo6Var28 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                boolean z = helVar instanceof gel;
                gel gelVar = z ? (gel) helVar : null;
                fel felVar = gelVar != null ? gelVar.d : null;
                bel belVar = felVar instanceof bel ? (bel) felVar : null;
                if (!z || belVar == null) {
                    return helVar;
                }
                tfg tfgVar2 = belVar.a;
                List list9 = tfgVar2.b;
                if (list9.isEmpty()) {
                    return helVar;
                }
                int iA = rjk.a(jz4.q(10, tfgVar2));
                if (iA < 16) {
                    iA = 16;
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap(iA);
                Iterator it4 = list9.iterator();
                while (it4.hasNext()) {
                    long j2 = ((udl) it4.next()).a;
                    linkedHashMap.put(new v30(j2), Boolean.valueOf(set2.contains(new Long(j2))));
                }
                return gel.a((gel) helVar, null, linkedHashMap, null, false, 111);
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                Location location = (Location) this.i;
                fql fqlVar = (fql) this.j;
                vo6 vo6Var29 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                return new Pair(fqlVar, location);
            default:
                kee keeVar = (kee) this.i;
                Pair pair2 = (Pair) this.j;
                vo6 vo6Var30 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                return new fql(keeVar, (b40) pair2.b, (rj00) pair2.c);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ fd(int i, Continuation continuation, byte b) {
        super(i, continuation);
        this.h = b;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ fd(Object obj, Continuation continuation, byte b) {
        super(3, continuation);
        this.h = b;
        this.j = obj;
    }
}
