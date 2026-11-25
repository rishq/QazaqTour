package defpackage;

import ch.qos.logback.classic.Level;
import com.alltrails.alltrails.ui.map.MapPageContext;
import com.alltrails.alltrails.ui.map.mapviewcontrols.bottomsheet.mapoptions.MapOptionsArgs;
import com.alltrails.alltrails.ui.map.mapviewcontrols.bottomsheet.mapoptions.d;
import com.alltrails.infra.plus.upsell.domain.UpsellTrigger;
import com.alltrails.model.MapIdentifier;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class g4k extends bl20 implements a2k, z1k, a6x {
    public static final Set K = luv.b(qlo.ActiveWildfireOverlay);
    public final ise A;
    public final iib B;
    public final sm3 C;
    public final eh4 D;
    public final c6x E;
    public final boolean F;
    public final List G;
    public qlo H;
    public bba I;
    public final ycd J;
    public final /* synthetic */ b6x c;
    public final MapOptionsArgs d;
    public final j4k e;
    public final z1k f;
    public final s0o g;
    public final d h;
    public final x1h i;
    public final zt9 j;
    public final ecf k;
    public final ybp l;
    public final g830 m;
    public final ofy n;
    public final kpe o;
    public final ene p;
    public final ljo q;
    public final ume r;
    public final fse s;
    public final xim t;
    public final g2k u;
    public final k3l v;
    public final zct w;
    public final ijc x;
    public final grf y;
    public final xcj z;

    /* JADX WARN: Code duplicated, block: B:17:0x00be  */
    public g4k(MapOptionsArgs mapOptionsArgs, j4k j4kVar, z1k z1kVar, s0o s0oVar, d dVar, x1h x1hVar, zt9 zt9Var, ecf ecfVar, ybp ybpVar, g830 g830Var, ofy ofyVar, kpe kpeVar, ene eneVar, ljo ljoVar, kx50 kx50Var, ume umeVar, fse fseVar, xim ximVar, g2k g2kVar, k3l k3lVar, zct zctVar, ijc ijcVar, grf grfVar, xcj xcjVar, ise iseVar, iib iibVar) {
        boolean z;
        ycd gv6Var;
        z1kVar.getClass();
        s0oVar.getClass();
        ybpVar.getClass();
        g830Var.getClass();
        ofyVar.getClass();
        kpeVar.getClass();
        eneVar.getClass();
        zctVar.getClass();
        this.c = new b6x(h4k.w);
        this.d = mapOptionsArgs;
        this.e = j4kVar;
        this.f = z1kVar;
        this.g = s0oVar;
        this.h = dVar;
        this.i = x1hVar;
        this.j = zt9Var;
        this.k = ecfVar;
        this.l = ybpVar;
        this.m = g830Var;
        this.n = ofyVar;
        this.o = kpeVar;
        this.p = eneVar;
        this.q = ljoVar;
        this.r = umeVar;
        this.s = fseVar;
        this.t = ximVar;
        this.u = g2kVar;
        this.v = k3lVar;
        this.w = zctVar;
        this.x = ijcVar;
        this.y = grfVar;
        this.z = xcjVar;
        this.A = iseVar;
        this.B = iibVar;
        Continuation continuation = null;
        sm3 sm3VarI = ut3.I(-2, null, null, 6);
        this.C = sm3VarI;
        this.D = j740.S(sm3VarI);
        this.E = zctVar.offlineRetryStateFlow(a930.G(this));
        MapOptionsArgs.MapTypeArgs mapTypeArgs = mapOptionsArgs.e;
        MapIdentifier mapIdentifier = mapTypeArgs.b;
        byte b = 0;
        if (mapIdentifier == null) {
            z = false;
        } else {
            Long trailRemoteId = mapIdentifier.getTrailRemoteId();
            if ((trailRemoteId != null ? trailRemoteId.longValue() : 0L) == 0) {
                Long mapRemoteId = mapIdentifier.getMapRemoteId();
                if ((mapRemoteId != null ? mapRemoteId.longValue() : 0L) == 0) {
                    z = false;
                }
            }
            z = true;
        }
        this.F = z;
        this.G = iz4.k((z || !mapOptionsArgs.d.d.contains(qlo.PoiOverlay)) ? null : h7c.Poi);
        MapIdentifier mapIdentifier2 = mapTypeArgs.b;
        byte b2 = 2;
        if (mapIdentifier2 != null) {
            gv6Var = zt9Var.l(mapIdentifier2, new ji5((byte) 26));
        } else {
            aaa aaaVar = aaa.b;
            aaaVar.getClass();
            gv6Var = new gv6(new bsh(aaaVar, j9p.a, y9a.b, false), (byte) 2);
        }
        this.J = gv6Var;
        ln1.f0(a930.G(this), null, null, new r3k(this, null), 3);
        ln1.f0(a930.G(this), null, null, new s3k(this, continuation, b), 3);
        uq50.O(new ced(kx50Var.l(), new ewj(this, continuation, b2), (byte) 2), a930.G(this));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v1 */
    /* JADX WARN: Type inference failed for: r10v2, types: [java.lang.Long] */
    /* JADX WARN: Type inference failed for: r10v4 */
    /* JADX WARN: Type inference failed for: r12v1, types: [java.lang.Iterable, java.util.ArrayList, java.util.Collection] */
    /* JADX WARN: Type inference failed for: r12v2 */
    /* JADX WARN: Type inference failed for: r12v3, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r12v4, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r12v5, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r3v7, types: [java.lang.Object] */
    public static void H6(g4k g4kVar, r2k r2kVar, int i) {
        qlo overlayType;
        qlo qloVar;
        Boolean bool;
        Continuation continuation;
        kl0 kl0Var;
        boolean z = (i & 2) != 0;
        boolean z2 = (i & 4) != 0 ? z : false;
        z1k z1kVar = g4kVar.f;
        MapOptionsArgs mapOptionsArgs = g4kVar.d;
        h7c.Companion.getClass();
        if (CollectionsKt.O(r2kVar, h7c.f)) {
            return;
        }
        h7c h7cVar = r2kVar instanceof h7c ? (h7c) r2kVar : null;
        if (h7cVar == null || (overlayType = h7cVar.getOverlayType()) == null) {
            w23 w23Var = r2kVar instanceof w23 ? (w23) r2kVar : null;
            overlayType = w23Var != null ? w23Var.getOverlayType() : null;
        }
        ith ithVarN = g4kVar.U4().n(r2kVar);
        Boolean boolValueOf = ithVarN != null ? Boolean.valueOf(ithVarN instanceof fth) : null;
        if (overlayType == null || boolValueOf == null) {
            return;
        }
        if (r2kVar instanceof w23) {
            boolean z3 = z2;
            Boolean bool2 = boolValueOf;
            cl0 cl0Var = cl0.Overlays;
            boolean zBooleanValue = bool2.booleanValue();
            ArrayList arrayListF = g4kVar.U4().f();
            ?? arrayList = new ArrayList(jz4.q(10, arrayListF));
            Iterator it = arrayListF.iterator();
            while (it.hasNext()) {
                arrayList.add(((w23) it.next()).getOverlayType());
            }
            if (z3) {
                if (zBooleanValue) {
                    arrayList = CollectionsKt.o0(overlayType, arrayList);
                } else {
                    arrayList = g4kVar.U4().q != null ? CollectionsKt.t0(arrayList, overlayType) : a.c(overlayType);
                }
            }
            m0c m0cVar = new m0c(g4kVar, overlayType, bool2, z, cl0Var, (byte) 1);
            qloVar = overlayType;
            bool = bool2;
            continuation = null;
            ln1.f0(a930.G(g4kVar), null, null, new unf((Object) m0cVar, (Object) g4kVar, (Object) arrayList, continuation, (byte) 10), 3);
        } else {
            qloVar = overlayType;
            boolean z4 = z;
            bool = boolValueOf;
            continuation = null;
            z1kVar.z5(new q7k(null, null, !bool.booleanValue(), Boolean.valueOf(z4), g4kVar.E6(r2kVar), dz0.b(mapOptionsArgs.i), dz0.c(qloVar), null, null, 775));
        }
        if (qloVar == qlo.HeatmapOverlay) {
            boolean z5 = !bool.booleanValue();
            MapPageContext mapPageContext = mapOptionsArgs.i;
            mapPageContext.getClass();
            switch (cz0.b[mapPageContext.ordinal()]) {
                case 1:
                    kl0Var = kl0.Activity;
                    break;
                case 2:
                    kl0Var = kl0.AddCustomMap;
                    break;
                case 3:
                    kl0Var = kl0.CustomRoute;
                    break;
                case 4:
                    kl0Var = kl0.Explore;
                    break;
                case 5:
                    kl0Var = kl0.Navigator;
                    break;
                case 6:
                    kl0Var = kl0.SavedMap;
                    break;
                case 7:
                    kl0Var = kl0.Trail;
                    break;
                case 8:
                    kl0Var = kl0.UserLists;
                    break;
                case 9:
                    kl0Var = kl0.Unknown;
                    break;
                default:
                    k530.a();
                    return;
            }
            MapIdentifier mapIdentifier = mapOptionsArgs.e.b;
            z1kVar.S1(new e0k(z5, kl0Var, mapIdentifier != null ? mapIdentifier.getTrailRemoteId() : continuation));
        }
    }

    public static cl0 V6(x5f x5fVar) {
        int i = t3k.b[x5fVar.ordinal()];
        if (i == 1) {
            return cl0.Layers;
        }
        if (i == 2) {
            return cl0.Details;
        }
        if (i == 3) {
            return cl0.Unknown;
        }
        k530.a();
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:50:0x00e9  */
    /* JADX WARN: Multi-variable type inference failed */
    public final void B6(String str) {
        al0 al0Var;
        r2k r2kVar;
        cl0 cl0VarS6;
        Long trailRemoteId;
        Long mapRemoteId;
        this.c.I4(new nwh((Object) this, (Object) str, (byte) 28));
        Object obj = null;
        ln1.f0(a930.G(this), null, null, new u3k(this, 0 == true ? 1 : 0, str, (byte) 0), 3);
        i43.Companion.getClass();
        i43 i43VarA = g43.a(str);
        if (i43VarA != null) {
            MapOptionsArgs mapOptionsArgs = this.d;
            MapIdentifier mapIdentifier = mapOptionsArgs.e.b;
            if (i43VarA.isLegacyType()) {
                i43VarA = i43VarA.fromLegacyEquivalent();
            }
            switch (cz0.c[i43VarA.ordinal()]) {
                case 1:
                    al0Var = al0.Alltrailsv2;
                    break;
                case 2:
                    al0Var = al0.Osm;
                    break;
                case 3:
                    al0Var = al0.Ocm;
                    break;
                case 4:
                    al0Var = al0.Road;
                    break;
                case 5:
                    al0Var = al0.Satellite;
                    break;
                case 6:
                    al0Var = al0.Topo;
                    break;
                case 7:
                    al0Var = al0.Terrain;
                    break;
                case 8:
                    al0Var = al0.Worldtopo;
                    break;
                case 9:
                    al0Var = al0.IgnPlan;
                    break;
                case 10:
                    al0Var = al0.IgnScan25;
                    break;
                case 11:
                    al0Var = al0.BritishOs;
                    break;
                default:
                    al0Var = al0.Unknown;
                    break;
            }
            al0 al0Var2 = al0Var;
            Long lL0 = (mapIdentifier == null || (mapRemoteId = mapIdentifier.getMapRemoteId()) == null) ? null : x2j.l0(mapRemoteId.longValue());
            kl0 kl0VarB = dz0.b(mapOptionsArgs.i);
            Long lL1 = (mapIdentifier == null || (trailRemoteId = mapIdentifier.getTrailRemoteId()) == null) ? null : x2j.l0(trailRemoteId.longValue());
            tfg tfgVar = U4().b;
            ArrayList arrayList = new ArrayList();
            Iterator it = tfgVar.b.iterator();
            while (it.hasNext()) {
                oz4.w(arrayList, ((b3k) it.next()).i.b.keySet());
            }
            for (Object obj2 : arrayList) {
                r2k r2kVar2 = (r2k) obj2;
                if ((r2kVar2 instanceof z33) && Intrinsics.f(((z33) r2kVar2).c, str)) {
                    obj = obj2;
                    r2kVar = (r2k) obj;
                    if (r2kVar != null || (cl0VarS6 = E6(r2kVar)) == null) {
                        cl0VarS6 = S6();
                    }
                    this.f.f2(new qpj(al0Var2, cl0VarS6, lL0, kl0VarB, lL1));
                }
            }
            r2kVar = (r2k) obj;
            if (r2kVar != null) {
                cl0VarS6 = S6();
            } else {
                cl0VarS6 = S6();
            }
            this.f.f2(new qpj(al0Var2, cl0VarS6, lL0, kl0VarB, lL1));
        }
        if (U4().l && U4().n == null) {
            P6();
        }
    }

    public final void C6(w23 w23Var, boolean z) {
        Object value;
        if (U4().k(w23Var) == z) {
            return;
        }
        if (z && U4().j(w23Var)) {
            T6(w23Var);
            return;
        }
        b6x b6xVar = this.c;
        b6xVar.getClass();
        e6x e6xVar = b6xVar.c;
        do {
            value = e6xVar.getValue();
            ((h4k) b6xVar.U4()).getClass();
        } while (!e6xVar.k(value, this.e.b(U4(), w23Var, !(U4().q != null), z)));
        D6();
    }

    public final void D6() {
        if (this.d.b) {
            return;
        }
        ln1.f0(a930.G(this), null, null, new v3k(this, (Continuation) null, (Object) this, (byte) 0), 3);
    }

    public final cl0 E6(r2k r2kVar) {
        Object next;
        cl0 cl0VarV6;
        Iterable iterableS0;
        o5f o5fVar = U4().r;
        if (o5fVar != null) {
            r2kVar.getClass();
            Iterator it = o5fVar.a.b.iterator();
            loop0: while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                List<m5f> list = ((n5f) next).b.b;
                if (!list.isEmpty()) {
                    for (m5f m5fVar : list) {
                        m5fVar.getClass();
                        if (m5fVar instanceof j5f) {
                            j5f j5fVar = (j5f) m5fVar;
                            iterableS0 = CollectionsKt.s0(CollectionsKt.s0(j5fVar.a, j5fVar.b), j5fVar.c);
                        } else if (m5fVar instanceof k5f) {
                            iterableS0 = ((k5f) m5fVar).a;
                        } else {
                            if (!(m5fVar instanceof l5f)) {
                                k530.a();
                                return null;
                            }
                            iterableS0 = ((l5f) m5fVar).a;
                        }
                        Iterable iterable = iterableS0;
                        if (!(iterable instanceof Collection) || !((Collection) iterable).isEmpty()) {
                            Iterator it2 = iterable.iterator();
                            while (it2.hasNext()) {
                                if (Intrinsics.f(((p5f) it2.next()).a, r2kVar)) {
                                    break loop0;
                                }
                            }
                        }
                    }
                }
            }
            n5f n5fVar = (n5f) next;
            x5f x5fVar = n5fVar != null ? n5fVar.c : null;
            if (x5fVar != null && (cl0VarV6 = V6(x5fVar)) != null) {
                return cl0VarV6;
            }
        }
        return S6();
    }

    @Override // defpackage.a6x
    /* JADX INFO: renamed from: F6, reason: merged with bridge method [inline-methods] */
    public final h4k U4() {
        return (h4k) this.c.U4();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object G6(yk6 yk6Var) {
        z3k z3kVar;
        if (yk6Var instanceof z3k) {
            z3kVar = (z3k) yk6Var;
            int i = z3kVar.j;
            if ((i & Level.ALL_INT) != 0) {
                z3kVar.j = i - Level.ALL_INT;
            } else {
                z3kVar = new z3k(this, yk6Var);
            }
        } else {
            z3kVar = new z3k(this, yk6Var);
        }
        Object objH = z3kVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = z3kVar.j;
        if (i2 == 0) {
            hzg.W(objH);
            z3kVar.j = 1;
            objH = this.k.h(z3kVar);
            if (objH != vo6Var) {
            }
        }
        if (i2 != 1) {
            if (i2 == 2) {
                hzg.W(objH);
                return objH;
            }
            k530.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        hzg.W(objH);
        if (!((Boolean) objH).booleanValue()) {
            return Boolean.FALSE;
        }
        yif yifVar = this.m.a;
        xee xeeVar = xee.b;
        z3kVar.j = 2;
        Object objB = ((zif) yifVar).b(xeeVar, z3kVar);
        return objB == vo6Var ? vo6Var : objB;
    }

    @Override // defpackage.a6x
    public final void I4(Function1 function1) {
        this.c.I4(function1);
    }

    public final void I6(rg5 rg5Var) {
        int i = t3k.a[rg5Var.ordinal()];
        Continuation continuation = null;
        byte b = 1;
        if (i != 1) {
            if (i == 2) {
                ln1.f0(a930.G(this), null, null, new s3k(this, continuation, b), 3);
                return;
            } else {
                k530.a();
                return;
            }
        }
        e60 e60Var = U4().h;
        if (e60Var != null) {
            ln1.f0(a930.G(this), null, null, new pa1(this, null, e60Var.a.a), 3);
        }
    }

    @Override // defpackage.z1k
    public final void J1(r85 r85Var) {
        this.f.J1(r85Var);
    }

    public final void J6(String str) {
        Object next;
        Object value;
        h4k h4kVarU4;
        yfg yfgVar;
        Object next2;
        str.getClass();
        boolean zIsConnected = this.g.isConnected();
        MapOptionsArgs mapOptionsArgs = this.d;
        Continuation continuation = null;
        if (!zIsConnected) {
            Iterator it = U4().b.b.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (((b3k) next).a != n5y.BaseMap);
            b3k b3kVar = (b3k) next;
            boolean zF = false;
            if (b3kVar != null && (yfgVar = b3kVar.i) != null) {
                Map map = yfgVar.b;
                ArrayList arrayList = new ArrayList(map.size());
                Iterator it2 = map.entrySet().iterator();
                while (it2.hasNext()) {
                    arrayList.add((r2k) ((Map.Entry) it2.next()).getKey());
                }
                Iterator it3 = arrayList.iterator();
                while (true) {
                    if (!it3.hasNext()) {
                        next2 = null;
                        break;
                    }
                    next2 = it3.next();
                    r2k r2kVar = (r2k) next2;
                    if ((r2kVar instanceof z33) && Intrinsics.f(((z33) r2kVar).c, str)) {
                        break;
                    }
                }
                r2k r2kVar2 = (r2k) next2;
                if (r2kVar2 != null) {
                    jba jbaVarC = r2kVar2.toLayerMenuItemViewState(false, false).c();
                    gba gbaVar = jbaVarC instanceof gba ? (gba) jbaVarC : null;
                    zF = Intrinsics.f(gbaVar != null ? gbaVar.a.b : null, pn9.a);
                }
            }
            if (!zF && !mapOptionsArgs.c) {
                b6x b6xVar = this.c;
                b6xVar.getClass();
                e6x e6xVar = b6xVar.c;
                do {
                    value = e6xVar.getValue();
                    ((h4k) b6xVar.U4()).getClass();
                    h4kVarU4 = U4();
                    this.e.getClass();
                } while (!e6xVar.k(value, j4k.d(h4kVarU4, true)));
                return;
            }
        }
        y50.Companion.getClass();
        y50 y50VarB = k50.b(str);
        r1r r1rVarA = y50VarB != null ? n43.a(y50VarB) : null;
        if (mapOptionsArgs.b && !mapOptionsArgs.c) {
            L6(str);
        } else if (r1rVarA != null) {
            ln1.f0(a930.G(this), null, null, new n0j(this, r1rVarA, str, continuation, (byte) 11), 3);
        } else {
            B6(str);
        }
    }

    public final void K6(w23 w23Var) {
        Object value;
        h4k h4kVarU4;
        w23Var.getClass();
        if (!this.g.isConnected()) {
            H6(this, w23Var, 2);
            b6x b6xVar = this.c;
            b6xVar.getClass();
            e6x e6xVar = b6xVar.c;
            do {
                value = e6xVar.getValue();
                ((h4k) b6xVar.U4()).getClass();
                h4kVarU4 = U4();
                this.e.getClass();
            } while (!e6xVar.k(value, j4k.d(h4kVarU4, true)));
            return;
        }
        if (U4().j(w23Var)) {
            H6(this, w23Var, 2);
            T6(w23Var);
            return;
        }
        h4k h4kVarU5 = U4();
        h4kVarU5.getClass();
        byte b = 3;
        Continuation continuation = null;
        if (h4kVarU5.q != null && !h4kVarU5.k(w23Var) && !h4kVarU5.f().isEmpty()) {
            qlo.Companion.getClass();
            if (!qlo.f.contains(w23Var.getOverlayType())) {
                ln1.f0(a930.G(this), null, null, new b4k(this, w23Var, (Continuation) null), 3);
                return;
            }
        }
        H6(this, w23Var, 6);
        ln1.f0(a930.G(this), null, null, new ewj(this, w23Var, continuation, b), 3);
    }

    public final void L6(String str) {
        String strValueOf;
        tfj tfjVarA = this.n.a();
        MapOptionsArgs mapOptionsArgs = this.d;
        Continuation continuation = null;
        tfj.i(tfjVarA, "MapLayerMenuViewModel", "onDownloadClick: layerUid = " + str + ", mapIdentifier = " + mapOptionsArgs.e.b, null, 12);
        MapIdentifier mapIdentifier = mapOptionsArgs.e.b;
        if (mapIdentifier != null) {
            Long mapRemoteId = mapIdentifier.getMapRemoteId();
            if (mapRemoteId == null || (strValueOf = String.valueOf(mapRemoteId.longValue())) == null) {
                strValueOf = "";
            }
            this.f.N2(new b1k(str, strValueOf));
            zt9 zt9Var = this.j;
            zt9Var.getClass();
            ln1.f0(a930.G(this), null, null, new wdj((Object) new w8b(new e2k(new nfd(new wn7(p45.G(cn1.i(((jb6) zt9Var.c).b(mapIdentifier)), (io6) zt9Var.f), (byte) 29), zt9Var.l(mapIdentifier, new ji5((byte) 25)), new fd(3, continuation, (byte) 26)), str, this, mapIdentifier, (byte) 1), (byte) 1), continuation, (byte) 1), 3);
        }
    }

    public final void M6(dba dbaVar) {
        if (!(dbaVar instanceof bba)) {
            if (!(dbaVar instanceof cba)) {
                k530.a();
                return;
            }
            r2k r2kVar = ((cba) dbaVar).a;
            z33 z33Var = r2kVar instanceof z33 ? (z33) r2kVar : null;
            if (z33Var != null) {
                L6(z33Var.c);
                return;
            }
            return;
        }
        bba bbaVar = (bba) dbaVar;
        r2k r2kVar2 = bbaVar.a;
        if (r2kVar2 != h7c.GroundReports) {
            N6(bbaVar);
            return;
        }
        ith ithVarN = U4().n(r2kVar2);
        boolean z = false;
        if (ithVarN != null && (ithVarN instanceof fth)) {
            z = true;
        }
        ln1.f0(a930.G(this), null, null, new e4k(z, this, bbaVar, null), 3);
    }

    @Override // defpackage.z1k
    public final void N2(b1k b1kVar) {
        this.f.N2(b1kVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r17v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r4v0, types: [kotlin.coroutines.Continuation] */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v5 */
    public final void N6(bba bbaVar) {
        Object value;
        h4k h4kVarU4;
        kl0 kl0Var;
        Long trailRemoteId;
        Long lL0;
        cy0 cy0Var;
        Object value2;
        h4k h4kVarU5;
        H6(this, bbaVar.a, 6);
        r2k r2kVar = bbaVar.a;
        ?? ValueOf = 0;
        ValueOf = 0;
        ValueOf = 0;
        h7c h7cVar = r2kVar instanceof h7c ? (h7c) r2kVar : null;
        boolean z = h7cVar != null && h7cVar.isAvailableOffline();
        ith ithVarN = U4().n(r2kVar);
        boolean z2 = ithVarN != null && (ithVarN instanceof fth);
        boolean zIsConnected = this.g.isConnected();
        j4k j4kVar = this.e;
        b6x b6xVar = this.c;
        if (!zIsConnected && !z && !z2) {
            b6xVar.getClass();
            e6x e6xVar = b6xVar.c;
            do {
                value2 = e6xVar.getValue();
                ((h4k) b6xVar.U4()).getClass();
                h4kVarU5 = U4();
                j4kVar.getClass();
            } while (!e6xVar.k(value2, j4k.d(h4kVarU5, true)));
            return;
        }
        b6xVar.getClass();
        e6x e6xVar2 = b6xVar.c;
        do {
            value = e6xVar2.getValue();
            ((h4k) b6xVar.U4()).getClass();
            h4kVarU4 = U4();
            LinkedHashSet linkedHashSet = j4k.c;
        } while (!e6xVar2.k(value, j4kVar.b(h4kVarU4, r2kVar, false, true)));
        h7c h7cVar2 = r2kVar instanceof h7c ? (h7c) r2kVar : null;
        if (h7cVar2 != null && g2k.c.contains(h7cVar2.getOverlayType())) {
            ln1.f0(a930.G(this), null, null, new ka4(U4().u.b.contains(h7cVar2), this, h7cVar2, ValueOf, (byte) 5), 3);
        }
        D6();
        h7c.Companion.getClass();
        if (CollectionsKt.O(r2kVar, h7c.f)) {
            yfg yfgVar = ((b3k) U4().b.b.get(U4().m(r2kVar))).i;
            Set set = h7c.f;
            ArrayList arrayList = new ArrayList();
            for (Object obj : set) {
                ith ithVar = (ith) yfgVar.b.get((h7c) obj);
                if (ithVar != null && (ithVar instanceof fth)) {
                    arrayList.add(obj);
                }
            }
            ArrayList arrayList2 = new ArrayList();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                qlo overlayType = ((h7c) it.next()).getOverlayType();
                overlayType.getClass();
                int i = cz0.a[overlayType.ordinal()];
                if (i == 6) {
                    cy0Var = cy0.Camping;
                } else if (i != 7) {
                    cy0Var = i != 8 ? null : cy0.Landmark;
                } else {
                    cy0Var = cy0.Water;
                }
                if (cy0Var != null) {
                    arrayList2.add(cy0Var);
                }
            }
            ith ithVar2 = (ith) yfgVar.b.get(r2kVar);
            boolean z3 = ithVar2 != null && (ithVar2 instanceof fth);
            MapOptionsArgs mapOptionsArgs = this.d;
            MapPageContext mapPageContext = mapOptionsArgs.i;
            mapPageContext.getClass();
            switch (cz0.b[mapPageContext.ordinal()]) {
                case 1:
                    kl0Var = kl0.Activity;
                    break;
                case 2:
                    kl0Var = kl0.AddCustomMap;
                    break;
                case 3:
                    kl0Var = kl0.CustomRoute;
                    break;
                case 4:
                    kl0Var = kl0.Explore;
                    break;
                case 5:
                    kl0Var = kl0.Navigator;
                    break;
                case 6:
                    kl0Var = kl0.SavedMap;
                    break;
                case 7:
                    kl0Var = kl0.Trail;
                    break;
                case 8:
                    kl0Var = kl0.UserLists;
                    break;
                case 9:
                    kl0Var = kl0.Unknown;
                    break;
                default:
                    k530.a();
                    return;
            }
            kl0 kl0Var2 = kl0Var;
            long size = arrayList2.size();
            MapIdentifier mapIdentifier = mapOptionsArgs.e.b;
            if (mapIdentifier != null && (trailRemoteId = mapIdentifier.getTrailRemoteId()) != null && (lL0 = x2j.l0(trailRemoteId.longValue())) != null) {
                ValueOf = String.valueOf(lL0.longValue());
            }
            this.f.k4(new yb5(z3, kl0Var2, size, arrayList2, ValueOf));
        }
    }

    public final void O6() {
        ln1.f0(a930.G(this), null, null, new s3k(this, null, (byte) 2), 3);
    }

    public final void P6() {
        Continuation continuation = null;
        if (!U4().l) {
            ln1.f0(a930.G(this), null, null, new s3k(this, continuation, (byte) 4), 3);
        } else {
            if (U4().m == f7w.Hidden) {
                return;
            }
            this.c.I4(new qyj((Object) this, (byte) 2));
            ln1.f0(a930.G(this), null, null, new s3k(this, continuation, (byte) 6), 3);
        }
    }

    public final void Q6(w23 w23Var) {
        boolean zK = U4().k(w23Var);
        qlo.Companion.getClass();
        if (qlo.f.contains(w23Var.getOverlayType())) {
            if (zK) {
                C6(w23Var, false);
                return;
            } else {
                ln1.f0(a930.G(this), null, null, new b4k(this, (Continuation) null, w23Var), 3);
                return;
            }
        }
        if (K.contains(w23Var.getOverlayType())) {
            C6(w23Var, !zK);
        } else {
            tfj.h(this.n.a(), "MapLayerMenuViewModel", "Unknown condition option applied for phase 2 overlays experiment", null, null, null, 28);
        }
    }

    public final void R6() {
        kl0 kl0Var;
        qlo overlayType;
        MapPageContext mapPageContext = this.d.i;
        mapPageContext.getClass();
        switch (cz0.b[mapPageContext.ordinal()]) {
            case 1:
                kl0Var = kl0.Activity;
                break;
            case 2:
                kl0Var = kl0.AddCustomMap;
                break;
            case 3:
                kl0Var = kl0.CustomRoute;
                break;
            case 4:
                kl0Var = kl0.Explore;
                break;
            case 5:
                kl0Var = kl0.Navigator;
                break;
            case 6:
                kl0Var = kl0.SavedMap;
                break;
            case 7:
                kl0Var = kl0.Trail;
                break;
            case 8:
                kl0Var = kl0.UserLists;
                break;
            case 9:
                kl0Var = kl0.Unknown;
                break;
            default:
                k530.a();
                return;
        }
        List list = U4().b.b;
        boolean z = false;
        if (!list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                Set setKeySet = ((b3k) it.next()).i.b.keySet();
                if (!(setKeySet instanceof Collection) || !setKeySet.isEmpty()) {
                    Iterator it2 = setKeySet.iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            r2k r2kVar = (r2k) it2.next();
                            q2k q2kVar = r2kVar instanceof q2k ? (q2k) r2kVar : null;
                            if (q2kVar != null && (overlayType = q2kVar.getOverlayType()) != null) {
                                qlo.Companion.getClass();
                                if (qlo.e.contains(overlayType)) {
                                    z = true;
                                }
                            }
                        } else {
                            continue;
                        }
                    }
                }
            }
        }
        z1k z1kVar = this.f;
        if (z) {
            z1kVar.y3(new njz(kl0Var));
        }
        z1kVar.J1(new r85(kl0Var));
    }

    @Override // defpackage.z1k
    public final void S1(e0k e0kVar) {
        this.f.S1(e0kVar);
    }

    public final cl0 S6() {
        int i = t3k.c[U4().t.a.ordinal()];
        if (i == 1) {
            return cl0.BaseMap;
        }
        if (i == 2) {
            return cl0.Overlays;
        }
        if (i == 3) {
            return cl0.Extras;
        }
        k530.a();
        return null;
    }

    public final void T6(w23 w23Var) {
        Object value;
        h4k h4kVarU4;
        nwh nwhVar = new nwh((Object) this, (Object) w23Var, (byte) 27);
        ArrayList arrayListF = U4().f();
        ArrayList arrayList = new ArrayList(jz4.q(10, arrayListF));
        Iterator it = arrayListF.iterator();
        while (it.hasNext()) {
            arrayList.add(((w23) it.next()).getOverlayType());
        }
        ln1.f0(a930.G(this), null, null, new unf((Object) nwhVar, (Object) this, (Object) arrayList, (Continuation) null, (byte) 10), 3);
        b6x b6xVar = this.c;
        b6xVar.getClass();
        e6x e6xVar = b6xVar.c;
        do {
            value = e6xVar.getValue();
            ((h4k) b6xVar.U4()).getClass();
            h4kVarU4 = U4();
            this.e.getClass();
        } while (!e6xVar.k(value, j4k.e(h4kVarU4, true)));
    }

    public final void U6(UpsellTrigger upsellTrigger) {
        ln1.f0(a930.G(this), null, null, new v3k(this, (Continuation) null, (Object) upsellTrigger, (byte) 3), 3);
    }

    @Override // defpackage.z1k
    public final void f2(qpj qpjVar) {
        this.f.f2(qpjVar);
    }

    @Override // defpackage.z1k
    public final void k4(yb5 yb5Var) {
        this.f.k4(yb5Var);
    }

    @Override // defpackage.z1k
    public final void n6(ppj ppjVar) {
        this.f.n6(ppjVar);
    }

    @Override // defpackage.z1k
    public final void s4(w1k w1kVar) {
        this.f.s4(w1kVar);
    }

    @Override // defpackage.z1k
    public final void y3(njz njzVar) {
        this.f.y3(njzVar);
    }

    @Override // defpackage.z1k
    public final void z5(q7k q7kVar) {
        this.f.z5(q7kVar);
    }
}
