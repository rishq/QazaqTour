package defpackage;

import android.graphics.Color;
import android.net.Uri;
import ch.qos.logback.classic.Level;
import com.alltrails.alltrails.ui.explore.a;
import com.alltrails.infra.parks.downloads.worker.ParkDownloadContentWorker;
import com.alltrails.outdoor.lens.ui.OutdoorLensActivity;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class sxn extends v4e implements Function1 {
    public final /* synthetic */ byte b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ sxn(int i, Object obj, Class cls, String str, String str2, int i2, byte b) {
        super(i, obj, cls, str, str2, i2);
        this.b = b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Map mapA;
        auw auwVarA;
        auw auwVarA2;
        Object fctVar;
        Object[] objArr = 0;
        byte b = 2;
        byte b2 = 1;
        byte b3 = 3;
        Object[] objArr2 = 0;
        Object[] objArr3 = 0;
        Object[] objArr4 = 0;
        Object[] objArr5 = 0;
        Object[] objArr6 = 0;
        Object[] objArr7 = 0;
        Object[] objArr8 = 0;
        Object[] objArr9 = 0;
        Object[] objArr10 = 0;
        Object[] objArr11 = 0;
        switch (this.b) {
            case 0:
                v13 v13Var = (v13) obj;
                v13Var.getClass();
                ((myn) this.receiver).B6(v13Var);
                return Unit.a;
            case 1:
                ua4 ua4Var = (ua4) obj;
                ua4Var.getClass();
                ((w1z) this.receiver).a(ua4Var);
                return Unit.a;
            case 2:
                ua4 ua4Var2 = (ua4) obj;
                ua4Var2.getClass();
                ((w1z) this.receiver).a(ua4Var2);
                return Unit.a;
            case 3:
                ua4 ua4Var3 = (ua4) obj;
                ua4Var3.getClass();
                ((w1z) this.receiver).a(ua4Var3);
                return Unit.a;
            case 4:
                Function0 function0 = (Function0) obj;
                function0.getClass();
                xi6 xi6Var = (xi6) this.receiver;
                xi6Var.getClass();
                int i = wi6.a[xi6Var.a.ordinal()];
                if (i == 1) {
                    pxm pxmVar = new pxm();
                    pxmVar.b = myh.b(new aj(function0, (byte) 15));
                    return pxmVar;
                }
                if (i == 2) {
                    return new dgn(function0);
                }
                k530.a();
                return null;
            case 5:
                String str = (String) obj;
                str.getClass();
                p27 p27Var = (p27) this.receiver;
                p27Var.getClass();
                o27 o27Var = p27Var.l;
                z7a z7aVar = o27Var != null ? o27Var.a : null;
                s7a s7aVar = (s7a) ((ConcurrentHashMap) p27Var.c.c).get(str);
                if (!Intrinsics.f(z7aVar, s7aVar)) {
                    if (o27Var != null) {
                        mapA = p27.a(o27Var);
                    } else {
                        mapA = aaa.b;
                        mapA.getClass();
                    }
                    if (s7aVar != null && (auwVarA2 = s7aVar.a()) != null && z7aVar != null) {
                        z7aVar.i(auwVarA2, vdi.d, mapA);
                        if (s7aVar.r(l4a.c)) {
                            z7aVar.i(auwVarA2, vdi.f, mapA);
                        }
                    }
                    if (z7aVar != null && (auwVarA = z7aVar.a()) != null && s7aVar != null) {
                        s7aVar.i(auwVarA, vdi.c, mapA);
                    }
                }
                return Unit.a;
            case 6:
                String str2 = (String) obj;
                str2.getClass();
                d9o d9oVar = (d9o) this.receiver;
                d9oVar.getClass();
                sxn sxnVar = d9oVar.j;
                if (sxnVar != null) {
                    sxnVar.invoke(str2);
                }
                return Unit.a;
            case 7:
                long jLongValue = ((Number) obj).longValue();
                p27 p27Var2 = (p27) ((n27) this.receiver);
                if (!p27Var2.k) {
                    synchronized (p27Var2.j) {
                        try {
                            if (!p27Var2.k) {
                                if (p27Var2.l == null) {
                                    synchronized (p27Var2.j) {
                                        try {
                                            if (p27Var2.l == null) {
                                                p27Var2.l = p27Var2.d(jLongValue);
                                            }
                                            Unit unit = Unit.a;
                                        } catch (Throwable th) {
                                            throw th;
                                        }
                                    }
                                }
                                p27Var2.k = p27Var2.l != null;
                            }
                            Unit unit2 = Unit.a;
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                }
                return Unit.a;
            case 8:
                wnq wnqVar = (wnq) obj;
                wnqVar.getClass();
                OutdoorLensActivity outdoorLensActivity = (OutdoorLensActivity) ((hph) this.receiver);
                outdoorLensActivity.getClass();
                xvh xvhVar = outdoorLensActivity.g;
                if (wnqVar instanceof vnq) {
                    Object value = xvhVar.getValue();
                    value.getClass();
                    long j = ((vnq) wnqVar).a;
                    OutdoorLensActivity outdoorLensActivity2 = ((gph) value).a;
                    v2y v2yVar = gn.a;
                    outdoorLensActivity2.startActivityForResult(a.b(outdoorLensActivity2, j, 12), Level.TRACE_INT);
                } else if (wnqVar instanceof tnq) {
                    Object value2 = xvhVar.getValue();
                    value2.getClass();
                    String string = ((tnq) wnqVar).a.toString();
                    string.getClass();
                    OutdoorLensActivity outdoorLensActivity3 = ((gph) value2).a;
                    try {
                        ect ectVar = gct.c;
                        fctVar = Uri.parse(string);
                    } catch (Throwable th3) {
                        ect ectVar2 = gct.c;
                        fctVar = new fct(th3);
                    }
                    if (gct.b(fctVar) == null) {
                        gn.o(outdoorLensActivity3, (Uri) fctVar);
                    }
                    break;
                } else if (wnqVar instanceof snq) {
                    ln1.f0(vbh.B(outdoorLensActivity.getLifecycle()), null, null, new gdo(outdoorLensActivity, ((snq) wnqVar).a, null), 3);
                } else {
                    if (!(wnqVar instanceof unq)) {
                        k530.a();
                        return null;
                    }
                    Object value3 = xvhVar.getValue();
                    value3.getClass();
                }
                return Unit.a;
            case 9:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                e6x e6xVar = ((geo) ((ldo) this.receiver)).d;
                while (true) {
                    Object value4 = e6xVar.getValue();
                    boolean z = zBooleanValue;
                    if (e6xVar.k(value4, heo.a((heo) value4, null, null, false, zBooleanValue, false, 23))) {
                        return Unit.a;
                    }
                    zBooleanValue = z;
                }
                break;
            case 10:
                pdo pdoVar = (pdo) obj;
                pdoVar.getClass();
                geo geoVar = (geo) this.receiver;
                geoVar.getClass();
                if (!pdoVar.equals(((heo) geoVar.d.getValue()).a)) {
                    tfj.i(geoVar.c.a(), "OutdoorLensViewModel", "Switching to " + pdoVar, null, 12);
                    ln1.f0(a930.G(geoVar), null, null, new ibd(geoVar, pdoVar, null, (byte) 20), 3);
                }
                return Unit.a;
            case 11:
                wux wuxVar = (wux) obj;
                wuxVar.getClass();
                ipo ipoVar = (ipo) this.receiver;
                phm phmVar = ipoVar.v;
                ArrayList<uux> arrayList = wuxVar.a;
                List list = wuxVar.b;
                ArrayList arrayList2 = new ArrayList(jz4.q(10, arrayList));
                for (uux uuxVar : arrayList) {
                    vux vuxVar = uuxVar.c;
                    arrayList2.add(new ugy(vuxVar.a, uuxVar.a, uuxVar.b, vuxVar.c));
                }
                e6x e6xVar2 = ipoVar.T;
                List<tux> list2 = list;
                ArrayList arrayList3 = new ArrayList(jz4.q(10, list2));
                for (tux tuxVar : list2) {
                    apy apyVarF = dpy.f(tuxVar.a.b);
                    long jB = uq50.b(Color.parseColor(tuxVar.a.c));
                    float f = tuxVar.b;
                    phmVar.getClass();
                    arrayList3.add(new qux(apyVarF, jB, new pux(f, phm.F(f)), phmVar.D(tuxVar.c)));
                }
                xgy xgyVar = new xgy(arrayList2, new rux(isg.c0(arrayList3), true));
                e6xVar2.getClass();
                e6xVar2.m(null, xgyVar);
                eio eioVar = ipoVar.m;
                eioVar.getClass();
                eioVar.c.m(null, arrayList2);
                ArrayList arrayList4 = new ArrayList(jz4.q(10, list2));
                Iterator it = list2.iterator();
                while (it.hasNext()) {
                    vux vuxVar2 = ((tux) it.next()).a;
                    arrayList4.add(new hc20(vuxVar2.b, vuxVar2.c));
                }
                ipoVar.B6(kotlin.collections.a.c(new xho(CollectionsKt.M0(CollectionsKt.P0(arrayList4)), qlo.SurfaceTypeOverlay)));
                return Unit.a;
            case 12:
                d6p d6pVar = (d6p) obj;
                d6pVar.getClass();
                k6p k6pVar = (k6p) this.receiver;
                k6pVar.getClass();
                to6 to6Var = k6pVar.c;
                if (d6pVar instanceof a6p) {
                    ln1.f0(to6Var, null, null, new i6p(k6pVar, d6pVar, objArr11 == true ? 1 : 0, objArr == true ? 1 : 0), 3);
                } else if (d6pVar instanceof c6p) {
                    iaj.d0(k6pVar.k, new php(10106838L, "Yosemite National Park", new es3(0.0d), 0L));
                    Unit unit3 = Unit.a;
                } else if (d6pVar instanceof t5p) {
                    ln1.f0(to6Var, null, null, new i6p(k6pVar, d6pVar, objArr10 == true ? 1 : 0, b2), 3);
                } else if (d6pVar instanceof v5p) {
                    ln1.f0(to6Var, null, null, new i6p(k6pVar, d6pVar, objArr9 == true ? 1 : 0, b), 3);
                } else if (d6pVar instanceof x5p) {
                    ln1.f0(a930.G(k6pVar), null, null, new i6p(k6pVar, d6pVar, objArr8 == true ? 1 : 0, b3), 3);
                } else if (d6pVar instanceof y5p) {
                    ln1.f0(a930.G(k6pVar), null, null, new i6p(k6pVar, d6pVar, objArr7 == true ? 1 : 0, (byte) 4), 3);
                } else if (d6pVar instanceof b6p) {
                    ln1.f0(to6Var, pi9.c, null, new i6p(k6pVar, d6pVar, objArr6 == true ? 1 : 0, (byte) 5), 2);
                    ln1.f0(to6Var, null, null, new i6p(k6pVar, d6pVar, objArr5 == true ? 1 : 0, (byte) 6), 3);
                } else if (d6pVar.equals(u5p.a)) {
                    ln1.f0(to6Var, null, null, new bio((Object) k6pVar, (Continuation) (objArr4 == true ? 1 : 0), b), 3);
                } else if (d6pVar instanceof z5p) {
                    ln1.f0(to6Var, null, null, new xko((Object) k6pVar, d6pVar, (Continuation) (objArr3 == true ? 1 : 0), (byte) 8), 3);
                } else {
                    if (!(d6pVar instanceof w5p)) {
                        k530.a();
                        return null;
                    }
                    ln1.f0(to6Var, null, null, new i6p(k6pVar, d6pVar, objArr2 == true ? 1 : 0, (byte) 7), 3);
                }
                return Unit.a;
            case 13:
                ibp ibpVar = (ibp) obj;
                ibpVar.getClass();
                ((ParkDownloadContentWorker) this.receiver).g(ibpVar);
                return Unit.a;
            case 14:
                gqf gqfVar = (gqf) obj;
                gqfVar.getClass();
                ((z9e) this.receiver).B6(gqfVar);
                return Unit.a;
            case 15:
                String str3 = (String) obj;
                str3.getClass();
                ((e4p) this.receiver).v(str3);
                return Unit.a;
            case 16:
                String str4 = (String) obj;
                str4.getClass();
                ((e4p) this.receiver).H4(str4);
                return Unit.a;
            case 17:
                meq meqVar = (meq) obj;
                meqVar.getClass();
                ((e4p) this.receiver).n2(meqVar);
                return Unit.a;
            case 18:
                ((e4p) this.receiver).c6(((v30) obj).a);
                return Unit.a;
            case 19:
                ((e4p) this.receiver).i(((v30) obj).a);
                return Unit.a;
            case 20:
                return ((qha) this.receiver).c((Continuation) obj);
            case 21:
                return ((qha) this.receiver).b((Continuation) obj);
            case 22:
                gqf gqfVar2 = (gqf) obj;
                gqfVar2.getClass();
                ((z9e) this.receiver).B6(gqfVar2);
                return Unit.a;
            case 23:
                String str5 = (String) obj;
                str5.getClass();
                return (pll) ((Map) this.receiver).get(str5);
            case 24:
                x20 x20Var = (x20) obj;
                x20Var.getClass();
                return ((j1e) this.receiver).a(x20Var);
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                x20 x20Var2 = (x20) obj;
                x20Var2.getClass();
                return ((j1e) this.receiver).a(x20Var2);
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                vyr vyrVar = (vyr) obj;
                vyrVar.getClass();
                ((lwp) this.receiver).getClass();
                return lwp.c(vyrVar);
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                vyr vyrVar2 = (vyr) obj;
                vyrVar2.getClass();
                ((lwp) this.receiver).getClass();
                return lwp.c(vyrVar2);
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                uyr uyrVar = (uyr) obj;
                uyrVar.getClass();
                ((xwp) this.receiver).getClass();
                return xwp.a(uyrVar);
            default:
                uyr uyrVar2 = (uyr) obj;
                uyrVar2.getClass();
                ((xwp) this.receiver).getClass();
                return xwp.a(uyrVar2);
        }
    }
}
