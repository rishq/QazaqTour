package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import androidx.fragment.app.q;
import com.qazaqtour.qazaqtour.ui.homepage.c;
import com.qazaqtour.qazaqtour.ui.homepage.hybrid.compose.ExploreFragment;
import com.qazaqtour.qazaqtour.ui.parkdownloadeducation.ParkDownloadEducationActivity;
import com.qazaqtour.qazaqtour.ui.parks.ParkActivity;
import com.qazaqtour.qazaqtour.ui.parks.ParkActivityNavigationBehavior;
import com.qazaqtour.byot.ui.CustomRouteEditorActivity;
import com.qazaqtour.explore.header.ui.ExploreHeaderViewState;
import com.qazaqtour.infra.plus.upsell.domain.UpsellTrigger;
import com.qazaqtour.model.filter.AroundPointFilter;
import com.qazaqtour.model.filter.BoundingBoxFilter;
import com.qazaqtour.model.filter.Filter;
import com.qazaqtour.model.filter.LocationFilter;
import com.qazaqtour.parks.download.ui.education.navigation.ParkDownloadEducationFragment;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.a;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ocb extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public /* synthetic */ Object i;
    public final /* synthetic */ ExploreFragment j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ocb(byte b, ExploreFragment exploreFragment, Continuation continuation) {
        super(2, continuation);
        this.h = b;
        this.j = exploreFragment;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        ExploreFragment exploreFragment = this.j;
        switch (b) {
            case 0:
                ocb ocbVar = new ocb((byte) 0, exploreFragment, continuation);
                ocbVar.i = obj;
                return ocbVar;
            case 1:
                ocb ocbVar2 = new ocb((byte) 1, exploreFragment, continuation);
                ocbVar2.i = obj;
                return ocbVar2;
            case 2:
                ocb ocbVar3 = new ocb((byte) 2, exploreFragment, continuation);
                ocbVar3.i = obj;
                return ocbVar3;
            case 3:
                ocb ocbVar4 = new ocb((byte) 3, exploreFragment, continuation);
                ocbVar4.i = obj;
                return ocbVar4;
            case 4:
                ocb ocbVar5 = new ocb((byte) 4, exploreFragment, continuation);
                ocbVar5.i = obj;
                return ocbVar5;
            case 5:
                ocb ocbVar6 = new ocb((byte) 5, exploreFragment, continuation);
                ocbVar6.i = obj;
                return ocbVar6;
            default:
                ocb ocbVar7 = new ocb((byte) 6, exploreFragment, continuation);
                ocbVar7.i = obj;
                return ocbVar7;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Continuation continuation = (Continuation) obj2;
        switch (this.h) {
            case 0:
                break;
            case 1:
                break;
            case 2:
                break;
            case 3:
                break;
            case 4:
                break;
            case 5:
                break;
        }
        return ((ocb) create(obj, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v1, types: [kotlin.coroutines.Continuation] */
    /* JADX WARN: Type inference failed for: r14v19 */
    /* JADX WARN: Type inference failed for: r14v2, types: [java.util.List] */
    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        Context context;
        uih uihVar;
        f7w f7wVar;
        Object value;
        ExploreHeaderViewState exploreHeaderViewStateU4;
        byte b = this.h;
        byte b2 = 2;
        ExploreFragment exploreFragment = this.j;
        Continuation continuation = null;
        Object obj2 = this.i;
        switch (b) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                hbd hbdVar = (hbd) obj2;
                if (hbdVar != null) {
                    if (hbdVar instanceof gbd) {
                        Object value2 = ((xvh) exploreFragment.U().L).getValue();
                        value2.getClass();
                        q qVarRequireActivity = exploreFragment.requireActivity();
                        qVarRequireActivity.getClass();
                        ((car) ((baw) value2)).c(qVarRequireActivity, UpsellTrigger.Feature.Paywall.Map3DCta, null);
                        exploreFragment.X().B6();
                    } else if (hbdVar instanceof ebd) {
                        dgh[] dghVarArr = ExploreFragment.O;
                        exploreFragment.X().J4(((ebd) hbdVar).a);
                        exploreFragment.X().B6();
                    } else if (!(hbdVar instanceof fbd)) {
                        k530.a();
                        return null;
                    }
                }
                return Unit.a;
            case 1:
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                if (((gyf) obj2) instanceof cyf) {
                    dgh[] dghVarArr2 = ExploreFragment.O;
                    pub pubVarE0 = exploreFragment.e0();
                    q3c q3cVar = pubVarE0.a;
                    if (!((Boolean) q3cVar.B2.b.getValue()).booleanValue()) {
                        pubVarE0.b(f7w.Collapsed, false);
                        q3cVar.V6();
                    }
                }
                return Unit.a;
            case 2:
                vo6 vo6Var3 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                hho hhoVar = (hho) obj2;
                dgh[] dghVarArr3 = ExploreFragment.O;
                qkb qkbVarC0 = exploreFragment.c0();
                qkbVarC0.getClass();
                hhoVar.getClass();
                if (hhoVar instanceof gho) {
                    gho ghoVar = (gho) hhoVar;
                    ((car) qkbVarC0.c).c((Activity) qkbVarC0.g.invoke(), ghoVar.a, (yj) qkbVarC0.d.get(ghoVar.b));
                } else if (hhoVar instanceof eho) {
                    qkbVarC0.a(((eho) hhoVar).a);
                } else {
                    if (!(hhoVar instanceof fho)) {
                        k530.a();
                        return null;
                    }
                    List listC = a.c(((fho) hhoVar).a);
                    listC.getClass();
                    ln1.f0((to6) qkbVarC0.f.invoke(), qkbVarC0.e, null, new mf9(qkbVarC0, listC, continuation, (byte) 7), 2);
                }
                return Unit.a;
            case 3:
                vo6 vo6Var4 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                long j = ((ulq) obj2).a;
                dgh[] dghVarArr4 = ExploreFragment.O;
                q3c q3cVarW = exploreFragment.W();
                i43 i43Var = ((l4k) exploreFragment.X().h.e.getValue()).a;
                List listB = exploreFragment.c0().b();
                gf30 gf30Var = ((irj) exploreFragment.Z().a.d.c.getValue()).c;
                Double d = new Double(gf30Var != null ? gf30Var.a : 0.0d);
                long size = exploreFragment.W().U4().b.size();
                i43Var.getClass();
                ln1.f0(a930.G(q3cVarW), null, null, new c1c(q3cVarW, j, i43Var, listB, d, size, null), 3);
                return Unit.a;
            case 4:
                vo6 vo6Var5 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                k230 k230Var = (k230) obj2;
                if (k230Var != null) {
                    if (k230Var instanceof j230) {
                        Context context2 = exploreFragment.getContext();
                        if (context2 != null) {
                            dgh[] dghVarArr5 = ExploreFragment.O;
                            q3c q3cVarW2 = exploreFragment.W();
                            q3cVarW2.d.I4(new ohb(q3cVarW2, b2));
                            int i = ParkActivity.L;
                            exploreFragment.startActivity(com.qazaqtour.qazaqtour.ui.parks.a.a(context2, ((j230) k230Var).a, null, null, 12));
                        }
                    } else if ((k230Var instanceof i230) && (context = exploreFragment.getContext()) != null) {
                        dgh[] dghVarArr6 = ExploreFragment.O;
                        q3c q3cVarW3 = exploreFragment.W();
                        q3cVarW3.d.I4(new ohb(q3cVarW3, b2));
                        int i2 = ParkActivity.L;
                        exploreFragment.startActivity(com.qazaqtour.qazaqtour.ui.parks.a.a(context, ((i230) k230Var).a, null, ParkActivityNavigationBehavior.WelcomeToParkAutoDownload.b, 4));
                    }
                }
                return Unit.a;
            case 5:
                vo6 vo6Var6 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                k0c k0cVar = (k0c) obj2;
                dgh[] dghVarArr7 = ExploreFragment.O;
                if (k0cVar != null) {
                    ?? r14 = 0;
                    if (k0cVar instanceof rzb) {
                        bhb bhbVar = (bhb) exploreFragment.C.getValue();
                        rzb rzbVar = (rzb) k0cVar;
                        acb acbVar = bhbVar.j;
                        tfb tfbVar = bhbVar.c;
                        uad uadVar = bhbVar.b;
                        q3c q3cVar2 = bhbVar.a;
                        vhb vhbVar = bhbVar.d;
                        if (rzbVar instanceof pzb) {
                            upj upjVar = ((pzb) rzbVar).a;
                            tfbVar.getClass();
                            if (((gtj) tfbVar.a.f.c.getValue()).e) {
                                ln1.f0((to6) tfbVar.g.invoke(), tfbVar.f, null, new v6b((Object) tfbVar, (Object) upjVar, (Continuation) r14, (byte) 12), 2);
                            }
                        } else if (rzbVar instanceof qzb) {
                            xfb xfbVar = ((qzb) rzbVar).a;
                            tfbVar.getClass();
                            uad uadVar2 = tfbVar.a;
                            if (((gtj) uadVar2.f.c.getValue()).e) {
                                if (xfbVar instanceof wfb) {
                                    uadVar2.J4(new n7d(j740.Z(null), null));
                                    uadVar2.J4(new g8d(11.0d));
                                } else if (xfbVar instanceof ufb) {
                                    ufb ufbVar = (ufb) xfbVar;
                                    rie geoBounds = rbw.toGeoBounds(ufbVar.a);
                                    uadVar2.J4(new m7d(iz4.j(geoBounds.a, geoBounds.b, geoBounds.c, geoBounds.d)));
                                    if (ufbVar.b) {
                                        uadVar2.J4(new y7d(x7d.BoundsReset));
                                    }
                                } else {
                                    if (!(xfbVar instanceof vfb)) {
                                        k530.a();
                                        return null;
                                    }
                                    tfbVar.b.x2 = ((vfb) xfbVar).a;
                                }
                            }
                        } else if (rzbVar instanceof zzb) {
                            joq joqVar = ((zzb) rzbVar).a;
                            vhbVar.getClass();
                            xak xakVar = vhbVar.b;
                            xakVar.a.g(new nak(false));
                            xakVar.a.g(new qak(h98.PoiMarkers.getDatasourceSuffix(), joqVar.i, joqVar.n, joqVar.l, joqVar.k, ((l4k) vhbVar.a.h.e.getValue()).a, (List) vhbVar.c.invoke(), true));
                        } else if (rzbVar instanceof nzb) {
                            nzb nzbVar = (nzb) rzbVar;
                            joq joqVar2 = nzbVar.a;
                            boolean z = nzbVar.b;
                            vhbVar.getClass();
                            vhbVar.b.a.g(new pak(h98.PoiMarkers.getDatasourceSuffix(), joqVar2.i, joqVar2.l, ((l4k) vhbVar.a.h.e.getValue()).a, (List) vhbVar.c.invoke(), z));
                        } else if (rzbVar instanceof yzb) {
                            ijp ijpVar = ((yzb) rzbVar).a;
                            vhbVar.getClass();
                            xak xakVar2 = vhbVar.b;
                            xakVar2.a.g(new nak(false));
                            xakVar2.a.g(new oak(ijpVar.i(), ijpVar.c(), h98.ParkMarkers.getDatasourceSuffix(), ijpVar.h()));
                        } else if (rzbVar instanceof lzb) {
                            boolean z2 = ((lzb) rzbVar).a;
                            sie sieVarA = bhbVar.a();
                            if (sieVarA != null) {
                                q3cVar2.getClass();
                                q3cVar2.v.a(uh0.ExitedPoiFocusView);
                                if (z2) {
                                    if (q3cVar2.l2 != null) {
                                        q3cVar2.C6();
                                    } else {
                                        ((dab) q3cVar2.k).i(sieVarA.a, sieVarA.b, false, false, null, null);
                                    }
                                }
                                q3cVar2.E6();
                            }
                        } else if (rzbVar instanceof kzb) {
                            boolean z3 = ((kzb) rzbVar).a;
                            sie sieVarA2 = bhbVar.a();
                            if (sieVarA2 != null) {
                                if (z3) {
                                    q3cVar2.i2 = true;
                                    if (q3cVar2.l2 != null) {
                                        q3cVar2.C6();
                                    } else {
                                        ((dab) q3cVar2.k).i(sieVarA2.a, sieVarA2.b, false, false, null, null);
                                    }
                                }
                                q3cVar2.E6();
                            }
                        } else if (rzbVar instanceof jzb) {
                            boolean z4 = ((jzb) rzbVar).a;
                            sie sieVarA3 = bhbVar.a();
                            if (sieVarA3 != null) {
                                q3cVar2.getClass();
                                tbb tbbVar = q3cVar2.k;
                                if (z4) {
                                    rie rieVar = sieVarA3.a;
                                    LocationFilter location = ((dab) tbbVar).d().getLocation();
                                    AroundPointFilter centerPoint = location != null ? location.getCenterPoint() : null;
                                    vie vieVar = rieVar.b;
                                    double d2 = vieVar.b;
                                    double d3 = vieVar.c;
                                    vie vieVar2 = rieVar.a;
                                    double d4 = vieVar2.b;
                                    double d5 = vieVar2.c;
                                    vie vieVar3 = rieVar.d;
                                    double d6 = vieVar3.b;
                                    double d7 = vieVar3.c;
                                    vie vieVar4 = rieVar.c;
                                    tbb.a(tbbVar, new Filter(null, null, false, new LocationFilter(null, new BoundingBoxFilter(d2, d3, vieVar4.b, vieVar4.c, Double.valueOf(d4), Double.valueOf(d5), Double.valueOf(d6), Double.valueOf(d7), null, sieVarA3.b, false, false, 3328, null), null, centerPoint, null, false, 53, null), null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, false, 33554423, null), 6);
                                }
                            }
                        } else if (rzbVar instanceof wzb) {
                            wzb wzbVar = (wzb) rzbVar;
                            xak xakVar3 = bhbVar.e;
                            xakVar3.a.g(new nak(false));
                            xakVar3.a.g(new qak(h98.PoiMarkers.getDatasourceSuffix(), wzbVar.a, wzbVar.b, wzbVar.c, wzbVar.d, (i43) bhbVar.i.invoke(), (List) acbVar.invoke(), false));
                        } else if (rzbVar instanceof ozb) {
                            ozb ozbVar = (ozb) rzbVar;
                            irj irjVar = (irj) uadVar.d.c.getValue();
                            vie vieVar5 = irjVar.a;
                            Double dValueOf = vieVar5 != null ? Double.valueOf(vieVar5.b) : null;
                            vie vieVar6 = irjVar.a;
                            Double dValueOf2 = vieVar6 != null ? Double.valueOf(vieVar6.c) : null;
                            bhbVar.g.b(new zhb((Boolean) bhbVar.k.invoke(), dValueOf != null ? dValueOf.doubleValue() : 0.0d, dValueOf2 != null ? dValueOf2.doubleValue() : 0.0d, ozbVar.e, ozbVar.d, Long.valueOf(ozbVar.b), ozbVar.a, ozbVar.c, j62.V((List) acbVar.invoke()), ((Number) bhbVar.h.invoke()).doubleValue()));
                        } else if (rzbVar.equals(mzb.a)) {
                            uadVar.J4(z6d.a);
                        } else {
                            if (!(rzbVar instanceof j0c)) {
                                k530.a();
                                return null;
                            }
                            uadVar.J4(new n7d(((j0c) rzbVar).a, null));
                        }
                    } else if (k0cVar instanceof d0c) {
                        oub oubVar = (oub) exploreFragment.E.getValue();
                        d0c d0cVar = (d0c) k0cVar;
                        oubVar.getClass();
                        if (d0cVar.equals(i0c.a)) {
                            pub pubVar = oubVar.f;
                            c cVar = pubVar.c;
                            boolean z5 = !cVar.D6();
                            b6x b6xVar = cVar.d;
                            b6xVar.getClass();
                            e6x e6xVar = b6xVar.c;
                            do {
                                value = e6xVar.getValue();
                                ((ExploreHeaderViewState) b6xVar.U4()).getClass();
                                ga6 ga6Var = cVar.f;
                                exploreHeaderViewStateU4 = cVar.U4();
                                ga6Var.getClass();
                                exploreHeaderViewStateU4.getClass();
                            } while (!e6xVar.k(value, ExploreHeaderViewState.c(exploreHeaderViewStateU4, null, false, 0, false, z5, 0.0f, false, null, 239)));
                            if (!((Boolean) oubVar.h.invoke()).booleanValue()) {
                                pubVar.a(!oubVar.a.Y1);
                            }
                        } else if (d0cVar instanceof c0c) {
                            c0c c0cVar = (c0c) d0cVar;
                            hvb hvbVar = oubVar.b;
                            if (c0cVar.equals(a0c.a)) {
                                f7wVar = f7w.Collapsed;
                            } else {
                                if (!c0cVar.equals(b0c.a)) {
                                    k530.a();
                                    return null;
                                }
                                f7wVar = f7w.MidExpanded;
                            }
                            f7w f7wVar2 = ((s5w) hvbVar.n.b.getValue()).f;
                            if (!oubVar.c.D6()) {
                                hvbVar.E6(f7wVar);
                            }
                        } else if (d0cVar.equals(g0c.a)) {
                            oubVar.i.invoke();
                        } else if (d0cVar.equals(xzb.a)) {
                            ln1.f0((to6) oubVar.g.invoke(), null, null, new jn5((Object) oubVar, (Continuation) r14, (byte) 17), 3);
                        } else {
                            if (!(d0cVar instanceof h0c)) {
                                k530.a();
                                return null;
                            }
                            m230 m230Var = oubVar.e;
                            long j2 = ((h0c) d0cVar).a;
                            m230Var.getClass();
                            m230Var.f = new s30(j2);
                            ln1.f0(a930.G(m230Var), null, null, new wc1(m230Var, j2, r14, (byte) 21), 3);
                        }
                    } else if (k0cVar instanceof vzb) {
                        wib wibVar = (wib) exploreFragment.D.getValue();
                        vzb vzbVar = (vzb) k0cVar;
                        acb acbVar2 = wibVar.e;
                        baw bawVar = wibVar.a;
                        acb acbVar3 = wibVar.f;
                        ybb ybbVar = wibVar.g;
                        if (vzbVar instanceof tzb) {
                            long j3 = ((tzb) vzbVar).a;
                            int i3 = ParkActivity.L;
                            ybbVar.invoke(com.qazaqtour.qazaqtour.ui.parks.a.a((Context) acbVar3.invoke(), j3, null, null, 12));
                        } else if (vzbVar instanceof uzb) {
                            uzb uzbVar = (uzb) vzbVar;
                            vrb vrbVar = uzbVar.a;
                            yo0 yo0Var = uzbVar.b;
                            int i4 = ParkDownloadEducationActivity.u;
                            Context context3 = (Context) acbVar3.invoke();
                            yo0Var.getClass();
                            trb trbVar = vrbVar.o;
                            Long lValueOf = (trbVar == null || (uihVar = trbVar.a) == null) ? null : Long.valueOf((long) uihVar.c().a);
                            long j4 = vrbVar.a;
                            String str = vrbVar.c;
                            if (str == null) {
                                str = vrbVar.b;
                            }
                            ParkDownloadEducationFragment.ParkDownloadEducationInfo parkDownloadEducationInfo = new ParkDownloadEducationFragment.ParkDownloadEducationInfo(j4, str, trbVar != null ? trbVar.c : null, lValueOf, yo0Var);
                            Intent intent = new Intent(context3, (Class<?>) ParkDownloadEducationActivity.class);
                            intent.putExtra("ParkDownloadEducationActivity.ParkDownloadEducationInfoKey", parkDownloadEducationInfo);
                            ybbVar.invoke(intent);
                        } else if (vzbVar instanceof szb) {
                            vie vieVar7 = ((szb) vzbVar).a;
                            int i5 = CustomRouteEditorActivity.z;
                            ybbVar.invoke(vs5.i((Context) acbVar3.invoke(), mg0.ExploreMap, wibVar.b, new bc7(vieVar7 != null ? a.c(vieVar7) : 0, new gf30(((Number) wibVar.h.invoke()).doubleValue())), 16));
                        } else if (vzbVar.equals(f0c.a)) {
                            ((car) bawVar).c((Activity) acbVar2.invoke(), UpsellTrigger.Feature.Paywall.CustomRouteEditorExploreCta, wibVar.c);
                        } else {
                            if (!vzbVar.equals(e0c.a)) {
                                k530.a();
                                return null;
                            }
                            ((car) bawVar).c((Activity) acbVar2.invoke(), UpsellTrigger.Feature.Paywall.AreaMapDownload, wibVar.d);
                        }
                    }
                    return Unit.a;
                }
                k530.a();
                return null;
            default:
                vo6 vo6Var7 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                boolean zBooleanValue = ((Boolean) obj2).booleanValue();
                dgh[] dghVarArr8 = ExploreFragment.O;
                if (((gtj) exploreFragment.X().f.c.getValue()).e) {
                    exploreFragment.e0().a(zBooleanValue);
                }
                return Unit.a;
        }
    }
}
