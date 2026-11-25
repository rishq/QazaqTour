package defpackage;

import com.qazaqtour.qazaqtour.R;
import com.qazaqtour.shared.tooltips.domain.Tooltip;
import io.netty.handler.codec.http.HttpConstants;
import kotlin.Unit;
import kotlin.collections.a;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class d97 implements y3e {
    public final /* synthetic */ byte b = 0;
    public final /* synthetic */ Object c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object i;

    public /* synthetic */ d97(bb9 bb9Var, Function0 function0, Function0 function1, Function0 function2, boolean z, Function0 function3, uhl uhlVar) {
        this.g = bb9Var;
        this.c = function0;
        this.e = function1;
        this.f = function2;
        this.d = z;
        this.h = function3;
        this.i = uhlVar;
    }

    @Override // defpackage.y3e
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        byte b = this.b;
        boolean z = this.d;
        l7l l7lVar = l7l.b;
        pk5 pk5Var = qk5.a;
        Object obj4 = this.i;
        Object obj5 = this.h;
        Object obj6 = this.f;
        Object obj7 = this.e;
        Object obj8 = this.c;
        Object obj9 = this.g;
        switch (b) {
            case 0:
                bb9 bb9Var = (bb9) obj9;
                Function0 function0 = (Function0) obj8;
                Function0 function1 = (Function0) obj7;
                Function0 function2 = (Function0) obj6;
                Function0 function3 = (Function0) obj5;
                uhl uhlVar = (uhl) obj4;
                rk5 rk5Var = (rk5) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                ((y05) obj).getClass();
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(iIntValue & 1, (iIntValue & 17) != 16)) {
                    boolean z2 = bb9Var.b;
                    boolean z3 = bb9Var.a;
                    Object objO0 = wceVar.o0();
                    if (objO0 == pk5Var) {
                        objO0 = new e97(uhlVar, (byte) 1);
                        wceVar.R0(objO0);
                    }
                    p9q.e((Function0) ((dfh) objO0), function0, function1, z3, z2, wceVar, 6);
                    String strD0 = uq50.d0(wceVar, R.string.export_route_menu);
                    boolean zH = wceVar.h(function2);
                    Object objO1 = wceVar.o0();
                    if (zH || objO1 == pk5Var) {
                        objO1 = new kw1(function2, uhlVar, (byte) 3);
                        wceVar.R0(objO1);
                    }
                    Function0 function4 = (Function0) objO1;
                    boolean zH2 = wceVar.h(strD0);
                    Object objO2 = wceVar.o0();
                    if (zH2 || objO2 == pk5Var) {
                        objO2 = new uk(strD0, (byte) 12);
                        wceVar.R0(objO2);
                    }
                    k71.b(function4, yhv.c(l7lVar, false, (Function1) objO2), false, null, null, sm30.b, wceVar, 196608, 28);
                    if (z) {
                        wceVar.F0(1066383044);
                        String strD1 = uq50.d0(wceVar, R.string.hike_together_invite_friends);
                        boolean zH3 = wceVar.h(function3);
                        Object objO3 = wceVar.o0();
                        if (zH3 || objO3 == pk5Var) {
                            objO3 = new kw1(function3, uhlVar, (byte) 4);
                            wceVar.R0(objO3);
                        }
                        Function0 function5 = (Function0) objO3;
                        boolean zH4 = wceVar.h(strD1);
                        Object objO4 = wceVar.o0();
                        if (zH4 || objO4 == pk5Var) {
                            objO4 = new uk(strD1, HttpConstants.CR);
                            wceVar.R0(objO4);
                        }
                        k71.b(function5, yhv.c(l7lVar, false, (Function1) objO4), false, null, null, sm30.c, wceVar, 196608, 28);
                        wceVar.w(false);
                    } else {
                        wceVar.F0(1066928892);
                        wceVar.w(false);
                    }
                } else {
                    wceVar.w0();
                }
                break;
            case 1:
                nqu nquVar = (nqu) obj9;
                imi imiVar = (imi) obj5;
                Function0 function6 = (Function0) obj8;
                Function0 function7 = (Function0) obj7;
                ncr ncrVar = (ncr) obj4;
                Function0 function8 = (Function0) obj6;
                rk5 rk5Var2 = (rk5) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                vlf vlfVar = vlf.j;
                ((jdu) obj).getClass();
                wce wceVar2 = (wce) rk5Var2;
                if (wceVar2.t0(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                    nqu nquVar2 = nqu.Lists;
                    o7l o7lVarC = l7l.b;
                    if (nquVar == nquVar2) {
                        wceVar2.F0(-1515731587);
                        mx8 mx8Var = mx8.a;
                        gx8 gx8Var = gx8.l;
                        String strD2 = uq50.d0(wceVar2, R.string.saved_create_new_list);
                        String strD3 = uq50.d0(wceVar2, R.string.saved_create_new_list);
                        a8g a8gVar = a8g.SMALL;
                        zfx.b.getClass();
                        o7l o7lVarJ0 = ut3.J0(o7lVarC, 0.0f, 0.0f, y29.D, 0.0f, 11);
                        boolean zJ = wceVar2.j(imiVar) | wceVar2.h(function6);
                        Object objO5 = wceVar2.o0();
                        if (zJ || objO5 == pk5Var) {
                            objO5 = new ngr(imiVar, function6, (byte) 21);
                            wceVar2.R0(objO5);
                        }
                        vlfVar.x(gx8Var, strD2, strD3, o7lVarJ0, false, a8gVar, null, null, (Function0) objO5, wceVar2, 196608, 208);
                        wceVar2.w(false);
                    } else {
                        wceVar2.F0(-1515169929);
                        wceVar2.w(false);
                    }
                    if (z && (nquVar == nquVar2 || nquVar == nqu.SavedTabDownloads)) {
                        wceVar2.F0(-1514973854);
                        mx8 mx8Var2 = mx8.a;
                        ex8 ex8Var = ex8.s;
                        String strD4 = uq50.d0(wceVar2, R.string.saved_search_hint);
                        String strD5 = uq50.d0(wceVar2, R.string.saved_search_hint);
                        a8g a8gVar2 = a8g.SMALL;
                        zfx.b.getClass();
                        vlfVar.x(ex8Var, strD4, strD5, ut3.J0(o7lVarC, 0.0f, 0.0f, y29.D, 0.0f, 11), false, a8gVar2, null, null, function7, wceVar2, 196608, 208);
                        wceVar2.w(false);
                    } else {
                        wceVar2.F0(-1514540009);
                        wceVar2.w(false);
                    }
                    if (!((Boolean) wceVar2.n(jog.a)).booleanValue()) {
                        o7lVarC = c4z.c(o7lVarC, a.c(Tooltip.Saved.ProfileMoved.INSTANCE), new f4z(), null, false, 12);
                    }
                    szi.j(ncrVar, function8, o7lVarC, null, wceVar2, 0);
                } else {
                    wceVar2.w0();
                }
                break;
            default:
                p2v p2vVar = (p2v) obj9;
                vmd vmdVar = (vmd) obj8;
                i2v i2vVar = (i2v) obj7;
                p2v p2vVar2 = (p2v) obj6;
                n2v n2vVar = (n2v) obj5;
                uhl uhlVar2 = (uhl) obj4;
                jdu jduVar = (jdu) obj;
                rk5 rk5Var3 = (rk5) obj2;
                int iIntValue3 = ((Integer) obj3).intValue();
                jduVar.getClass();
                if ((iIntValue3 & 6) == 0) {
                    iIntValue3 |= ((wce) rk5Var3).h(jduVar) ? 4 : 2;
                }
                wce wceVar3 = (wce) rk5Var3;
                if (wceVar3.t0(iIntValue3 & 1, (iIntValue3 & 19) != 18)) {
                    int i = iIntValue3;
                    a0t a0tVar = a0t.p;
                    Object objO6 = wceVar3.o0();
                    if (objO6 == pk5Var) {
                        objO6 = new gru((byte) 14);
                        wceVar3.R0(objO6);
                    }
                    a0tVar.I(yhv.c(l7lVar, false, (Function1) objO6), wceVar3, 48);
                    o2v o2vVar = new o2v(p2vVar.b, p2vVar.a, (kmd) wceVar3.n(lm5.i), vmdVar);
                    boolean zH5 = wceVar3.h(i2vVar);
                    Object objO7 = wceVar3.o0();
                    if (zH5 || objO7 == pk5Var) {
                        objO7 = new suu(i2vVar, uhlVar2, (byte) 7);
                        wceVar3.R0(objO7);
                    }
                    Function1 function9 = (Function1) objO7;
                    Object objO8 = wceVar3.o0();
                    if (objO8 == pk5Var) {
                        objO8 = new gru((byte) 15);
                        wceVar3.R0(objO8);
                    }
                    a0tVar.J(jduVar, o2vVar, i2vVar, function9, yhv.c(l7lVar, false, (Function1) objO8), wceVar3, (i & 14) | 196608);
                    e0t e0tVar = e0t.r;
                    boolean zBooleanValue = ((Boolean) uhlVar2.getValue()).booleanValue();
                    Object objO9 = wceVar3.o0();
                    if (objO9 == pk5Var) {
                        objO9 = new gru((byte) 16);
                        wceVar3.R0(objO9);
                    }
                    e0tVar.f(p2vVar2, zBooleanValue, i2vVar, n2vVar, this.d, yhv.c(l7lVar, true, (Function1) objO9), wceVar3, 1572864);
                } else {
                    wceVar3.w0();
                }
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ d97(nqu nquVar, imi imiVar, Function0 function0, boolean z, Function0 function1, ncr ncrVar, Function0 function2) {
        this.g = nquVar;
        this.h = imiVar;
        this.c = function0;
        this.d = z;
        this.e = function1;
        this.i = ncrVar;
        this.f = function2;
    }

    public /* synthetic */ d97(p2v p2vVar, vmd vmdVar, i2v i2vVar, p2v p2vVar2, n2v n2vVar, boolean z, uhl uhlVar) {
        this.g = p2vVar;
        this.c = vmdVar;
        this.e = i2vVar;
        this.f = p2vVar2;
        this.h = n2vVar;
        this.d = z;
        this.i = uhlVar;
    }
}
