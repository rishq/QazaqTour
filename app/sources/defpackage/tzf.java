package defpackage;

import android.view.View;
import android.widget.ImageView;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.a;
import androidx.fragment.app.q;
import androidx.fragment.app.y;
import com.alltrails.alltrails.R;
import com.alltrails.alltrails.community.localfeed.search.ui.LocalFeedSearchFragment;
import com.alltrails.alltrails.ui.map.util.MapDisplayFragment;
import com.alltrails.alltrails.ui.map.util.mapcontrols.MapControlsFragment;
import com.alltrails.alltrails.ui.util.LocationPromptFragment;
import com.alltrails.alltrails.util.debugdrawer.loglevel.LogLevelPickerFragment;
import com.mapbox.maps.CameraOptions;
import com.mapbox.maps.CoordinateBounds;
import com.mapbox.maps.MapView;
import com.mapbox.maps.MapboxLogger;
import io.netty.handler.codec.http.HttpConstants;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class tzf extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public /* synthetic */ Object i;
    public final /* synthetic */ Object j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ tzf(Object obj, Object obj2, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.i = obj;
        this.j = obj2;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        Object obj2 = this.j;
        switch (b) {
            case 0:
                return new tzf((vzf) this.i, (y3v) obj2, continuation, (byte) 0);
            case 1:
                return new tzf((q3y) this.i, (String) obj2, continuation, (byte) 1);
            case 2:
                return new tzf((tfg) this.i, (Long) obj2, continuation, (byte) 2);
            case 3:
                tzf tzfVar = new tzf(obj2, continuation, (byte) 3);
                tzfVar.i = obj;
                return tzfVar;
            case 4:
                return new tzf((uhg) this.i, (h56) obj2, continuation, (byte) 4);
            case 5:
                return new tzf((p2h) this.i, (b40) obj2, continuation, (byte) 5);
            case 6:
                return new tzf((w5x) this.i, (xfy) obj2, continuation, (byte) 6);
            case 7:
                tzf tzfVar2 = new tzf(obj2, continuation, (byte) 7);
                tzfVar2.i = obj;
                return tzfVar2;
            case 8:
                return new tzf((jk8) this.i, (uhl) obj2, continuation, (byte) 8);
            case 9:
                return new tzf((wfi) this.i, (List) obj2, continuation, (byte) 9);
            case 10:
                tzf tzfVar3 = new tzf(obj2, continuation, (byte) 10);
                tzfVar3.i = obj;
                return tzfVar3;
            case 11:
                tzf tzfVar4 = new tzf(obj2, continuation, (byte) 11);
                tzfVar4.i = obj;
                return tzfVar4;
            case 12:
                tzf tzfVar5 = new tzf(obj2, continuation, (byte) 12);
                tzfVar5.i = obj;
                return tzfVar5;
            case 13:
                return new tzf((l8i) this.i, (i60) obj2, continuation, HttpConstants.CR);
            case 14:
                return new tzf((h0k) this.i, (uad) obj2, continuation, (byte) 14);
            case 15:
                tzf tzfVar6 = new tzf(obj2, continuation, (byte) 15);
                tzfVar6.i = obj;
                return tzfVar6;
            case 16:
                return new tzf((eni) this.i, (ngv) obj2, continuation, (byte) 16);
            case 17:
                return new tzf((nvi) this.i, (gvi) obj2, continuation, (byte) 17);
            case 18:
                tzf tzfVar7 = new tzf(obj2, continuation, (byte) 18);
                tzfVar7.i = obj;
                return tzfVar7;
            case 19:
                return new tzf((kxi) this.i, (jri) obj2, continuation, (byte) 19);
            case 20:
                tzf tzfVar8 = new tzf(continuation, (Fragment) obj2, (byte) 20);
                tzfVar8.i = obj;
                return tzfVar8;
            case 21:
                return new tzf((LocationPromptFragment) this.i, (List) obj2, continuation, (byte) 21);
            case 22:
                tzf tzfVar9 = new tzf(continuation, (Fragment) obj2, (byte) 22);
                tzfVar9.i = obj;
                return tzfVar9;
            case 23:
                tzf tzfVar10 = new tzf(obj2, continuation, (byte) 23);
                tzfVar10.i = obj;
                return tzfVar10;
            case 24:
                return new tzf((qd9) this.i, (Function1) obj2, continuation, (byte) 24);
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                return new tzf((yb2) this.i, (hpj) obj2, continuation, (byte) 25);
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                tzf tzfVar11 = new tzf(continuation, (Fragment) obj2, (byte) 26);
                tzfVar11.i = obj;
                return tzfVar11;
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                tzf tzfVar12 = new tzf(continuation, (Fragment) obj2, (byte) 27);
                tzfVar12.i = obj;
                return tzfVar12;
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                return new tzf((gxj) this.i, (fio) obj2, continuation, (byte) 28);
            default:
                return new tzf((gxj) this.i, (qoj) obj2, continuation, (byte) 29);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.h) {
            case 0:
                return ((tzf) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 1:
                return ((tzf) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 2:
                return ((tzf) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 3:
                return ((tzf) create((zel) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 4:
                return ((tzf) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 5:
                return ((tzf) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 6:
                return ((tzf) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 7:
                return ((tzf) create((tu1) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 8:
                return ((tzf) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 9:
                return ((tzf) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 10:
                return ((tzf) create((wm9) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 11:
                return ((tzf) create((bii) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 12:
                return ((tzf) create((tfg) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 13:
                return ((tzf) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 14:
                return ((tzf) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 15:
                return ((tzf) create((Set) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 16:
                return ((tzf) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 17:
                return ((tzf) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 18:
                return ((tzf) create((jri) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 19:
                return ((tzf) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 20:
                return ((tzf) create(obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 21:
                return ((tzf) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 22:
                return ((tzf) create(obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 23:
                return ((tzf) create((pm9) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 24:
                return ((tzf) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                return ((tzf) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                return ((tzf) create(obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                return ((tzf) create(obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                return ((tzf) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            default:
                return ((tzf) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
        }
    }

    /* JADX WARN: Code duplicated, block: B:159:0x04b4  */
    /* JADX WARN: Code duplicated, block: B:215:0x05b7  */
    /* JADX WARN: Code duplicated, block: B:220:0x05c8  */
    /* JADX WARN: Code duplicated, block: B:75:0x023c  */
    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        Object value;
        qa8 qa8Var;
        ypa ypaVar;
        lqq lqqVarA;
        Object value2;
        Object xgiVar;
        Object value3;
        tfg tfgVarH;
        y supportFragmentManager;
        float f;
        byte b = this.h;
        byte b2 = 7;
        boolean z = false;
        z = false;
        z = false;
        z = false;
        byte b3 = 1;
        Object b5sVar = null;
        Object obj2 = this.j;
        switch (b) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                y3v y3vVar = (y3v) obj2;
                h3v h3vVar = (h3v) ((vzf) this.i).e;
                h3vVar.getClass();
                y3vVar.getClass();
                return new de5(new qoi(h3vVar, y3vVar, (byte) 23), (byte) 1).e();
            case 1:
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                return Boolean.valueOf(((l91) ((eza) ((q3y) this.i).b)).f((String) obj2));
            case 2:
                vo6 vo6Var3 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                tfg tfgVar = (tfg) this.i;
                Long l = (Long) obj2;
                ArrayList arrayList = new ArrayList(jz4.q(10, tfgVar));
                int i = 0;
                for (Object obj3 : tfgVar.b) {
                    int i2 = i + 1;
                    if (i < 0) {
                        iz4.p();
                        throw null;
                    }
                    b40 b40Var = (b40) obj3;
                    arrayList.add(new y2u(i, z0v.B(b40Var), ouq.ROUTE_LINE, l != null && b40Var.getRemoteId() == l.longValue()));
                    i = i2;
                }
                ArrayList arrayList2 = new ArrayList();
                for (Object obj4 : arrayList) {
                    if (!((y2u) obj4).b.b.isEmpty()) {
                        arrayList2.add(obj4);
                    }
                }
                return new zel(isg.c0(arrayList2), ouq.RECORDED_ROUTE_LINE, true);
            case 3:
                zel zelVar = (zel) this.i;
                vo6 vo6Var4 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                e6x e6xVar = ((rgg) obj2).k;
                do {
                    value = e6xVar.getValue();
                } while (!e6xVar.k(value, zi.a((zi) value, null, null, null, null, null, zelVar, 31)));
                return Unit.a;
            case 4:
                vo6 vo6Var5 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                uhg uhgVar = (uhg) this.i;
                h56 h56Var = (h56) obj2;
                if (uhgVar.b.k.r(h56Var.a)) {
                    ((v78) uhgVar.c).W(h56Var.a, h56Var.b);
                }
                return Unit.a;
            case 5:
                vo6 vo6Var6 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                p2h p2hVar = (p2h) this.i;
                b40 b40Var2 = (b40) obj2;
                if (!((List) khg.x0(p2hVar.c.a, true, false, new ub8(b40Var2.getTrailId(), b2))).isEmpty() && (qa8Var = (qa8) CollectionsKt.firstOrNull(p2hVar.b.K(b40Var2.getTrailId()))) != null) {
                    Long l2 = qa8Var.f;
                    long remoteId = b40Var2.getRemoteId();
                    if (l2 != null && l2.longValue() == remoteId) {
                        z = true;
                    }
                }
                return Boolean.valueOf(z);
            case 6:
                vo6 vo6Var7 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                vie vieVar = (vie) ((w5x) this.i).getValue();
                if (vieVar != null) {
                    ((xfy) obj2).c(vieVar);
                }
                return Unit.a;
            case 7:
                tu1 tu1Var = (tu1) this.i;
                vo6 vo6Var8 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                nv5 nv5Var = ((wph) obj2).d;
                tu1Var.getClass();
                List<su1> list = tu1Var.a;
                if (list == null) {
                    return y9a.b;
                }
                ArrayList arrayList3 = new ArrayList();
                for (su1 su1Var : list) {
                    Long l3 = su1Var.a;
                    if (l3 != null) {
                        long jLongValue = l3.longValue();
                        Double d = su1Var.d;
                        if (d != null) {
                            double dDoubleValue = d.doubleValue();
                            Double d2 = su1Var.e;
                            if (d2 != null) {
                                double dDoubleValue2 = d2.doubleValue();
                                Double d3 = su1Var.c;
                                if (d3 != null) {
                                    double dDoubleValue3 = d3.doubleValue();
                                    String str = su1Var.b;
                                    if (str == null) {
                                        ypaVar = null;
                                    } else {
                                        String str2 = su1Var.f;
                                        if (str2 != null) {
                                            lqq.Companion.getClass();
                                            lqqVarA = kqq.a(str2);
                                            if (lqqVarA == null) {
                                                lqqVarA = lqq.Other;
                                            }
                                        } else {
                                            lqqVarA = lqq.Other;
                                        }
                                        String strName = lqqVarA.name();
                                        String str3 = su1Var.g;
                                        qph qphVar = new qph(dDoubleValue, dDoubleValue2, dDoubleValue3);
                                        Double d4 = su1Var.h;
                                        ypaVar = new ypa(0L, jLongValue, str, strName, str3, qphVar, Double.valueOf(d4 != null ? d4.doubleValue() : 0.0d), false, null, null);
                                    }
                                } else {
                                    ypaVar = null;
                                }
                            } else {
                                ypaVar = null;
                            }
                        } else {
                            ypaVar = null;
                        }
                    } else {
                        ypaVar = null;
                    }
                    if (ypaVar != null) {
                        arrayList3.add(ypaVar);
                    }
                }
                return arrayList3;
            case 8:
                vo6 vo6Var9 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                Fragment fragment = (Fragment) ((uhl) obj2).getValue();
                if (fragment != null) {
                    boolean zA = ((jk8) this.i).a();
                    k7i k7iVar = zA ? k7i.RESUMED : k7i.STARTED;
                    y parentFragmentManager = fragment.getParentFragmentManager();
                    parentFragmentManager.getClass();
                    a aVar = new a(parentFragmentManager);
                    aVar.p(fragment, k7iVar);
                    if (!parentFragmentManager.T()) {
                        aVar.i();
                    } else {
                        if (aVar.g) {
                            k530.f("This transaction is already being added to the back stack");
                            return null;
                        }
                        aVar.h = false;
                        aVar.r.A(aVar, true);
                    }
                    View view = fragment.getView();
                    if (view != null) {
                        view.setImportantForAccessibility(zA ? 0 : 4);
                    }
                }
                return Unit.a;
            case 9:
                vo6 vo6Var10 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                mgl mglVar = ((wfi) this.i).p;
                List list2 = (List) obj2;
                list2.getClass();
                mglVar.k(new rfi(list2));
                return Unit.a;
            case 10:
                wm9 wm9Var = (wm9) this.i;
                vo6 vo6Var11 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                e6x e6xVar2 = ((lgi) obj2).c;
                do {
                    value2 = e6xVar2.getValue();
                } while (!e6xVar2.k(value2, wm9Var));
                return Unit.a;
            case 11:
                bii biiVar = (bii) this.i;
                vo6 vo6Var12 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                List<chi> list3 = biiVar.a;
                ArrayList arrayList4 = new ArrayList();
                for (chi chiVar : list3) {
                    jhi jhiVar = khi.Companion;
                    String str4 = chiVar.a;
                    String str5 = chiVar.c;
                    String str6 = chiVar.b;
                    jhiVar.getClass();
                    str4.getClass();
                    khi khiVar = (khi) khi.c.get(str4);
                    int i3 = khiVar == null ? -1 : xhi.a[khiVar.ordinal()];
                    if (i3 == -1) {
                        xgiVar = null;
                    } else if (i3 == 1) {
                        ihi ihiVar = chiVar.e;
                        List list4 = ihiVar != null ? ihiVar.a : null;
                        if (list4 == null) {
                            list4 = y9a.b;
                        }
                        xgiVar = new xgi(str6, str5, list4);
                    } else {
                        if (i3 != 2) {
                            k530.a();
                            return null;
                        }
                        String str7 = chiVar.d;
                        if (str7 == null) {
                            xgiVar = null;
                        } else {
                            if (StringsKt.T(str7)) {
                                str7 = null;
                            }
                            if (str7 != null) {
                                xgiVar = new ygi(str6, str5, str7);
                            } else {
                                xgiVar = null;
                            }
                        }
                    }
                    if (xgiVar != null) {
                        arrayList4.add(xgiVar);
                    }
                }
                return new qhi(arrayList4);
            case 12:
                tfg tfgVar2 = (tfg) this.i;
                vo6 vo6Var13 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                tfg tfgVarC0 = isg.c0(zlv.r(zlv.p(vlv.c(zlv.o(vlv.c(zlv.p(CollectionsKt.J(tfgVar2), new y5i((byte) 5)), new qhv(b2)), new y5i((byte) 6)), new qhv(b2)), new y5i(b2))));
                e6x e6xVar3 = ((tki) obj2).o;
                do {
                    value3 = e6xVar3.getValue();
                } while (!e6xVar3.k(value3, new jki(new puq(tfgVarC0, false, null, null, 14))));
                return Unit.a;
            case 13:
                vo6 vo6Var14 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                ((l8i) this.i).getLifecycle().a((xyb) ((i60) obj2).k);
                return Unit.a;
            case 14:
                vo6 vo6Var15 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                h0k h0kVar = (h0k) this.i;
                if (h0kVar instanceof h0k) {
                    ((uad) obj2).J4(new u7d(h0kVar.a));
                    return Unit.a;
                }
                k530.a();
                return null;
            case 15:
                Set set = (Set) this.i;
                vo6 vo6Var16 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                e6x e6xVar4 = ((imi) obj2).o;
                if (e6xVar4.getValue() != null) {
                    b5s b5sVar2 = (b5s) e6xVar4.getValue();
                    if (b5sVar2 != null) {
                        b5s b5sVar3 = (b5s) e6xVar4.getValue();
                        if (b5sVar3 != null) {
                            tfg tfgVar3 = b5sVar3.b;
                            ArrayList arrayList5 = new ArrayList(jz4.q(10, tfgVar3));
                            for (yhz yhzVar : tfgVar3.b) {
                                arrayList5.add(yhz.a(yhzVar, null, set.contains(new Long(yhzVar.a)), null, false, 32639));
                            }
                            tfgVarH = isg.c0(arrayList5);
                        } else {
                            tfgVarH = isg.H(new yhz[0]);
                        }
                        b5sVar = new b5s(tfgVarH, b5sVar2.a);
                    }
                    e6xVar4.l(b5sVar);
                }
                return Unit.a;
            case 16:
                vo6 vo6Var17 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                eni eniVar = (eni) this.i;
                eniVar.j.g(new j5o(eniVar.e.k.p(), (ngv) obj2, eniVar.d.a));
                return Unit.a;
            case 17:
                vo6 vo6Var18 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                kvi kviVar = (kvi) CollectionsKt.firstOrNull(((nvi) this.i).getSessions());
                if (kviVar != null) {
                    return ((gvi) obj2).n(mri.Y(kviVar));
                }
                return null;
            case 18:
                jri jriVar = (jri) this.i;
                vo6 vo6Var19 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                ((rwi) obj2).B6(new rvi(jriVar));
                return Unit.a;
            case 19:
                vo6 vo6Var20 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                return ((kxi) this.i).d.n((jri) obj2);
            case 20:
                LocalFeedSearchFragment localFeedSearchFragment = (LocalFeedSearchFragment) obj2;
                g7 g7Var = localFeedSearchFragment.g;
                Object obj5 = this.i;
                vo6 vo6Var21 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                d5j d5jVar = (d5j) obj5;
                if (d5jVar != null) {
                    if (d5jVar instanceof b5j) {
                        fv5 fv5Var = LocalFeedSearchFragment.k;
                        c55 c55Var = (c55) g7Var.getValue();
                        String str8 = ((b5j) d5jVar).a;
                        str8.getClass();
                        c55Var.c.b(new v45(str8));
                    } else if (d5jVar instanceof c5j) {
                        fv5 fv5Var2 = LocalFeedSearchFragment.k;
                        ((c55) g7Var.getValue()).c.b(u45.a);
                    }
                    q activity = localFeedSearchFragment.getActivity();
                    if (activity != null && (supportFragmentManager = activity.getSupportFragmentManager()) != null) {
                        supportFragmentManager.X();
                    }
                    return Unit.a;
                }
                k530.a();
                return null;
            case 21:
                vo6 vo6Var22 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                LocationPromptFragment locationPromptFragment = (LocationPromptFragment) this.i;
                List list5 = (List) obj2;
                list5.getClass();
                jt jtVar = locationPromptFragment.B;
                if (jtVar == null) {
                    Intrinsics.l("adapter");
                    throw null;
                }
                jtVar.c = list5;
                jtVar.notifyDataSetChanged();
                return Unit.a;
            case 22:
                Object obj6 = this.i;
                vo6 vo6Var23 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                ((d610) obj6).a((LogLevelPickerFragment) obj2);
                return Unit.a;
            case 23:
                pm9 pm9Var = (pm9) this.i;
                vo6 vo6Var24 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                vn9 vn9Var = pm9Var.b;
                if (vn9Var == null) {
                    f = 0.0f;
                } else if (vn9Var instanceof pn9) {
                    f = 1.0f;
                } else if (vn9Var instanceof rn9) {
                    f = ((rn9) vn9Var).a;
                } else {
                    f = 0.0f;
                }
                ((anj) obj2).d.I4(new bbc(f, pm9Var, b3));
                return Unit.a;
            case 24:
                vo6 vo6Var25 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                qd9 qd9Var = (qd9) this.i;
                Function1 function1 = (Function1) obj2;
                Fragment fragmentF = qd9Var.c().F(qd9Var.a());
                b5sVar = fragmentF instanceof DialogFragment ? (DialogFragment) fragmentF : null;
                if (b5sVar != null) {
                    function1.invoke(b5sVar);
                }
                return Unit.a;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                uhl uhlVar = ((hpj) obj2).c;
                vo6 vo6Var26 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                yb2 yb2Var = (yb2) this.i;
                if (yb2Var != null) {
                    ((nqw) uhlVar).setValue(new mpj(yb2Var.a().b.getUserTelemetryRequestState(), yb2Var.a().c.getUserConsent()));
                    MapboxLogger.logD("MapboxAttributionScope", "AttributionComposePlugin(" + yb2Var.hashCode() + ") Load initial user consent state: " + ((mpj) ((nqw) uhlVar).getValue()) + ' ');
                }
                return Unit.a;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                Object obj7 = this.i;
                vo6 vo6Var27 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                huj hujVar = (huj) obj7;
                boolean z2 = hujVar.f;
                boolean z3 = hujVar.b;
                boolean z4 = hujVar.g;
                MapControlsFragment mapControlsFragment = (MapControlsFragment) obj2;
                if (z2) {
                    mapControlsFragment.getBinding().c.setVisibility(doy.c(!z4));
                    mapControlsFragment.getBinding().i.setVisibility(doy.c(z4));
                } else {
                    mapControlsFragment.getBinding().c.setVisibility(8);
                    mapControlsFragment.getBinding().i.setVisibility(8);
                }
                mapControlsFragment.setUpSplitButton();
                if (hujVar.d || mapControlsFragment.getSplitButtonMode() == fuj.NAVIGATOR_OVERFLOW) {
                    mapControlsFragment.setMapOptionsAppearance(true);
                } else {
                    mapControlsFragment.getBinding().f.setVisibility(8);
                    mapControlsFragment.setMapOptionsAppearance(false);
                }
                mapControlsFragment.getBinding().b.setVisibility(doy.c(hujVar.a));
                mapControlsFragment.bind3d2dToggle(hujVar.e);
                mapControlsFragment.getBinding().d.setScaleType(ImageView.ScaleType.CENTER);
                mapControlsFragment.getBinding().d.setRotation(hujVar.h);
                if (z3 && mapControlsFragment.getBinding().d.getVisibility() != 0) {
                    mapControlsFragment.getBinding().d.g(true);
                } else if (!z3 && mapControlsFragment.getBinding().d.getVisibility() == 0) {
                    mapControlsFragment.getBinding().d.e(true);
                }
                return Unit.a;
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                MapDisplayFragment mapDisplayFragment = (MapDisplayFragment) obj2;
                Object obj8 = this.i;
                vo6 vo6Var28 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                hxj hxjVar = (hxj) obj8;
                hxjVar.getClass();
                boolean z5 = hxjVar.c.compareTo(n4k.STARTED) >= 0;
                boolean z6 = hxjVar.i;
                CoordinateBounds coordinateBounds = hxjVar.e;
                CameraOptions cameraOptions = hxjVar.d;
                if (z5) {
                    y.a(MapDisplayFragment.TAG, "Map is ready, calling processCameraChanges");
                    y.a(MapDisplayFragment.TAG, "state.cameraOptions: " + cameraOptions);
                    y.a(MapDisplayFragment.TAG, "state.cameraBounds: " + coordinateBounds);
                    y.a(MapDisplayFragment.TAG, "state.isLocationEnabled: " + z6);
                    MapView mapView = mapDisplayFragment.mapView;
                    if (mapView != null) {
                        d9k plugin = mapView.getPlugin("MAPBOX_LOCATION_COMPONENT_PLUGIN_ID");
                        plugin.getClass();
                        ((b9j) plugin).l(z6);
                    }
                    Integer num = hxjVar.j;
                    int iIntValue = num != null ? num.intValue() : R.drawable.ic_puck_and_cone;
                    Integer num2 = mapDisplayFragment.lastAppliedPuckDrawable;
                    if (num2 == null || iIntValue != num2.intValue()) {
                        mapDisplayFragment.configureLocationComponentPlugin(iIntValue);
                        mapDisplayFragment.lastAppliedPuckDrawable = new Integer(iIntValue);
                    }
                    mapDisplayFragment.isBoundsChangeUserInitiated = hxjVar.h;
                    if (mapDisplayFragment.isBoundsChangeUserInitiated) {
                        y.a(MapDisplayFragment.TAG, "Not updating map camera because cameraOrientationState is Manual");
                    } else {
                        mapDisplayFragment.processCameraChanges(cameraOptions, coordinateBounds);
                    }
                }
                return Unit.a;
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                vo6 vo6Var29 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                ((gxj) this.i).M6((fio) obj2);
                return Unit.a;
            default:
                vo6 vo6Var30 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                ((gxj) this.i).M6((qoj) obj2);
                return Unit.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ tzf(Object obj, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.j = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ tzf(Continuation continuation, Fragment fragment, byte b) {
        super(2, continuation);
        this.h = b;
        this.j = fragment;
    }
}
