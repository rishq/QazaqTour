package defpackage;

import com.alltrails.alltrails.R;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class kqf implements y3e {
    public final /* synthetic */ byte b;
    public final /* synthetic */ b4e c;
    public final /* synthetic */ b4e d;
    public final /* synthetic */ b4e e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object i;
    public final /* synthetic */ Object j;

    public /* synthetic */ kqf(r2k r2kVar, Function1 function1, Function1 function2, Function0 function0, Function0 function3, Function0 function4, Function1 function5, ith ithVar) {
        this.b = (byte) 1;
        this.f = r2kVar;
        this.c = function1;
        this.d = function2;
        this.g = function0;
        this.h = function3;
        this.i = function4;
        this.e = function5;
        this.j = ithVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.y3e
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        wce wceVar;
        Function0 function0;
        byte b = this.b;
        l7l l7lVar = l7l.b;
        Continuation continuation = null;
        pk5 pk5Var = qk5.a;
        Object obj4 = this.j;
        Object obj5 = this.i;
        Object obj6 = this.h;
        b4e b4eVar = this.e;
        Object obj7 = this.g;
        b4e b4eVar2 = this.d;
        b4e b4eVar3 = this.c;
        Object obj8 = this.f;
        final byte b2 = 1;
        boolean z = false;
        objArr = 0;
        Object[] objArr = 0;
        switch (b) {
            case 0:
                gqf gqfVar = (gqf) obj8;
                i1r i1rVar = (i1r) obj7;
                Function1 function1 = (Function1) b4eVar3;
                Function1 function2 = (Function1) b4eVar2;
                Function1 function3 = (Function1) b4eVar;
                String str = (String) obj6;
                hqw hqwVar = (hqw) obj5;
                uhl uhlVar = (uhl) obj4;
                rk5 rk5Var = (rk5) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                ((agd) obj).getClass();
                wce wceVar2 = (wce) rk5Var;
                if (wceVar2.t0(iIntValue & 1, (iIntValue & 17) != 16)) {
                    boolean zH = wceVar2.h(function1) | wceVar2.h(gqfVar) | wceVar2.h(function2);
                    Object objO0 = wceVar2.o0();
                    if (zH || objO0 == pk5Var) {
                        objO0 = new gd8((Object) function1, (Object) gqfVar, (Object) function2, (byte) 19);
                        wceVar2.R0(objO0);
                    }
                    Function1 function4 = (Function1) objO0;
                    Object objO1 = wceVar2.o0();
                    if (objO1 == pk5Var) {
                        objO1 = new g32(hqwVar, (byte) 16);
                        wceVar2.R0(objO1);
                    }
                    k4q.k(gqfVar, i1rVar, function4, eo1.F(l7lVar, (Function1) objO1), wceVar2, 3072);
                    if (((Boolean) uhlVar.getValue()).booleanValue()) {
                        wceVar = wceVar2;
                        wceVar.F0(-1720843289);
                        wceVar.w(false);
                    } else {
                        wceVar2.F0(-1720938428);
                        vlf.u.I(new apy("•"), null, null, null, null, 0, 0, null, null, null, wceVar2, 0, 0, 1022);
                        wceVar = wceVar2;
                        wceVar.w(false);
                    }
                    egc egcVar = egc.p;
                    bpy bpyVar = new bpy(R.string.gallery_trail_details);
                    boolean zH2 = wceVar.h(function3) | wceVar.h(gqfVar) | wceVar.h(function2) | wceVar.h(str);
                    Object objO2 = wceVar.o0();
                    if (zH2 || objO2 == pk5Var) {
                        f32 f32Var = new f32(function3, gqfVar, function2, str, (byte) 11);
                        wceVar.R0(f32Var);
                        objO2 = f32Var;
                    }
                    egcVar.t(bpyVar, null, null, null, (Function0) objO2, 0, 0, wceVar, 0, 110);
                } else {
                    wceVar2.w0();
                }
                return Unit.a;
            case 1:
                final r2k r2kVar = (r2k) obj8;
                final Function1 function5 = (Function1) b4eVar3;
                final Function1 function6 = (Function1) b4eVar2;
                Function0 function7 = (Function0) obj7;
                Function0 function8 = (Function0) obj6;
                Function0 function9 = (Function0) obj5;
                Function1 function10 = (Function1) b4eVar;
                ith ithVar = (ith) obj4;
                rk5 rk5Var2 = (rk5) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                ((exh) obj).getClass();
                wce wceVar3 = (wce) rk5Var2;
                if (wceVar3.t0(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                    if (r2kVar instanceof z33) {
                        wceVar3.F0(558120653);
                        boolean zH3 = wceVar3.h(function5) | wceVar3.j(r2kVar);
                        Object objO3 = wceVar3.o0();
                        if (zH3 || objO3 == pk5Var) {
                            final byte b3 = z ? (byte) 1 : (byte) 0;
                            objO3 = new Function0() { // from class: o2k
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    switch (b3) {
                                        case 0:
                                            function5.invoke(((z33) r2kVar).c);
                                            break;
                                        default:
                                            function5.invoke(r2kVar);
                                            break;
                                    }
                                    return Unit.a;
                                }
                            };
                            wceVar3.R0(objO3);
                        }
                        function0 = (Function0) objO3;
                        wceVar3.w(false);
                    } else if (r2kVar instanceof w23) {
                        wceVar3.F0(558292858);
                        boolean zH4 = wceVar3.h(function6) | wceVar3.j(r2kVar);
                        Object objO4 = wceVar3.o0();
                        if (zH4 || objO4 == pk5Var) {
                            objO4 = new Function0() { // from class: o2k
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    switch (b2) {
                                        case 0:
                                            function6.invoke(((z33) r2kVar).c);
                                            break;
                                        default:
                                            function6.invoke(r2kVar);
                                            break;
                                    }
                                    return Unit.a;
                                }
                            };
                            wceVar3.R0(objO4);
                        }
                        function0 = (Function0) objO4;
                        wceVar3.w(false);
                    } else if (r2kVar == h7c.PhotosAlongTheTrail || r2kVar == h7c.WayPoints || r2kVar == h7c.YourWaypoints || r2kVar == h7c.CommunityWaypoints || r2kVar == h7c.CommunityWaypointsOvernightSpots || r2kVar == h7c.CommunityWaypointsWaterSources || r2kVar == h7c.CommunityWaypointsLandmarks || r2kVar == h7c.SurfaceType || r2kVar == h7c.NearbyTrails || r2kVar == h7c.Poi || r2kVar == h7c.LastSavedRoute || r2kVar == h7c.GroundReports) {
                        wceVar3.F0(559142847);
                        Object objO5 = wceVar3.o0();
                        if (objO5 == pk5Var) {
                            objO5 = new v5j((byte) 18);
                            wceVar3.R0(objO5);
                        }
                        function0 = (Function0) objO5;
                        wceVar3.w(false);
                    } else if (r2kVar instanceof a7c) {
                        wceVar3.F0(559288671);
                        boolean zH5 = wceVar3.h(function7);
                        Object objO6 = wceVar3.o0();
                        if (zH5 || objO6 == pk5Var) {
                            objO6 = new hua(function7, (byte) 28);
                            wceVar3.R0(objO6);
                        }
                        function0 = (Function0) objO6;
                        wceVar3.w(false);
                    } else {
                        if (!(r2kVar instanceof a7c)) {
                            throw yjx.p(wceVar3, 1126381315, false);
                        }
                        wceVar3.F0(559441408);
                        Object objO7 = wceVar3.o0();
                        if (objO7 == pk5Var) {
                            objO7 = new v5j((byte) 19);
                            wceVar3.R0(objO7);
                        }
                        function0 = (Function0) objO7;
                        wceVar3.w(false);
                    }
                    Function0 function11 = function0;
                    Function0 function12 = r2kVar instanceof a7c ? function8 : function9;
                    boolean zJ = wceVar3.j(r2kVar) | wceVar3.h(function7) | wceVar3.h(function10);
                    Object objO8 = wceVar3.o0();
                    if (zJ || objO8 == pk5Var) {
                        objO8 = new ijd(r2kVar, function7, function10, (byte) 11);
                        wceVar3.R0(objO8);
                    }
                    hj30.y(ithVar, null, function11, (Function0) objO8, function12, wceVar3, 0, 2);
                } else {
                    wceVar3.w0();
                }
                return Unit.a;
            case 2:
                Function1 function13 = (Function1) b4eVar3;
                jaq jaqVar = (jaq) obj8;
                fbq fbqVar = (fbq) obj7;
                qbx qbxVar = (qbx) obj6;
                Function0 function14 = (Function0) obj5;
                uhl uhlVar2 = (uhl) obj4;
                Function1 function15 = (Function1) b4eVar2;
                Function1 function16 = (Function1) b4eVar;
                ek3 ek3Var = (ek3) obj;
                rk5 rk5Var3 = (rk5) obj2;
                int iIntValue3 = ((Integer) obj3).intValue();
                ek3Var.getClass();
                if ((iIntValue3 & 6) == 0) {
                    iIntValue3 |= ((wce) rk5Var3).h(ek3Var) ? 4 : 2;
                }
                wce wceVar4 = (wce) rk5Var3;
                if (wceVar4.t0(iIntValue3 & 1, (iIntValue3 & 19) != 18)) {
                    boolean zH6 = wceVar4.h(function13) | wceVar4.h(jaqVar);
                    Object objO9 = wceVar4.o0();
                    if (zH6 || objO9 == pk5Var) {
                        objO9 = new ijd(function13, jaqVar, uhlVar2, (byte) 26);
                        wceVar4.R0(objO9);
                    }
                    saq.b(fbqVar.a, qbxVar, function14, jaqVar.g ? (Function0) objO9 : null, ek3Var.a(l7lVar, jy9.d), wceVar4, 0);
                    saq.a(jaqVar.c, jaqVar.d, ek3Var.a(l7lVar, jy9.j), szr.K(711826202, wceVar4, new d5p((Object) jaqVar, (Object) fbqVar, (Object) function15, (Object) function16, (byte) 20)), wceVar4, 3072);
                } else {
                    wceVar4.w0();
                }
                return Unit.a;
            case 3:
                e020 e020Var = (e020) obj8;
                Function0 function17 = (Function0) obj7;
                Function0 function18 = (Function0) b4eVar3;
                Function0 function19 = (Function0) b4eVar2;
                Function0 function20 = (Function0) b4eVar;
                Function0 function21 = (Function0) obj6;
                c6x c6xVar = (c6x) obj5;
                Function0 function22 = (Function0) obj4;
                rk5 rk5Var4 = (rk5) obj2;
                int iIntValue4 = ((Integer) obj3).intValue();
                ((exh) obj).getClass();
                wce wceVar5 = (wce) rk5Var4;
                if (wceVar5.t0(iIntValue4 & 1, (iIntValue4 & 17) != 16)) {
                    fz10.e(e020Var.b, e020Var.c, e020Var.g, function17, function18, function19, function20, function21, c6xVar, function22, null, null, wceVar5, 0, 3072);
                } else {
                    wceVar5.w0();
                }
                return Unit.a;
            default:
                w820 w820Var = (w820) obj8;
                Function1 function23 = (Function1) b4eVar3;
                Function1 function24 = (Function1) b4eVar2;
                Function2 function25 = (Function2) obj7;
                Function1 function26 = (Function1) b4eVar;
                Function0 function27 = (Function0) obj6;
                Function0 function28 = (Function0) obj5;
                uhl uhlVar3 = (uhl) obj4;
                s6w s6wVar = (s6w) obj;
                rk5 rk5Var5 = (rk5) obj2;
                int iIntValue5 = ((Integer) obj3).intValue();
                s6wVar.getClass();
                if ((iIntValue5 & 6) == 0) {
                    iIntValue5 |= (iIntValue5 & 8) == 0 ? ((wce) rk5Var5).h(s6wVar) : ((wce) rk5Var5).j(s6wVar) ? 4 : 2;
                }
                wce wceVar6 = (wce) rk5Var5;
                if (wceVar6.t0(iIntValue5 & 1, (iIntValue5 & 19) != 18)) {
                    f7w f7wVarF = s6wVar.f();
                    byte b4 = 8;
                    if ((iIntValue5 & 14) == 4 || ((iIntValue5 & 8) != 0 && wceVar6.j(s6wVar))) {
                        objArr = 1;
                    }
                    Object objO10 = wceVar6.o0();
                    if (objArr != 0 || objO10 == pk5Var) {
                        objO10 = new qh10(s6wVar, uhlVar3, continuation, b4);
                        wceVar6.R0(objO10);
                    }
                    isg.k(wceVar6, f7wVarF, (Function2) objO10);
                    rgr.f(w820Var, function23, function24, function25, function26, function27, function28, null, 0, wceVar6, 0, 384);
                } else {
                    wceVar6.w0();
                }
                return Unit.a;
        }
    }

    public /* synthetic */ kqf(w820 w820Var, Function1 function1, Function1 function2, Function2 function3, Function1 function4, Function0 function0, Function0 function5, uhl uhlVar) {
        this.b = (byte) 4;
        this.f = w820Var;
        this.c = function1;
        this.d = function2;
        this.g = function3;
        this.e = function4;
        this.h = function0;
        this.i = function5;
        this.j = uhlVar;
    }

    public /* synthetic */ kqf(Object obj, Object obj2, b4e b4eVar, b4e b4eVar2, b4e b4eVar3, Object obj3, Object obj4, Object obj5, byte b) {
        this.b = b;
        this.f = obj;
        this.g = obj2;
        this.c = b4eVar;
        this.d = b4eVar2;
        this.e = b4eVar3;
        this.h = obj3;
        this.i = obj4;
        this.j = obj5;
    }

    public /* synthetic */ kqf(Function1 function1, jaq jaqVar, fbq fbqVar, qbx qbxVar, Function0 function0, uhl uhlVar, Function1 function2, Function1 function3) {
        this.b = (byte) 2;
        this.c = function1;
        this.f = jaqVar;
        this.g = fbqVar;
        this.h = qbxVar;
        this.i = function0;
        this.j = uhlVar;
        this.d = function2;
        this.e = function3;
    }
}
