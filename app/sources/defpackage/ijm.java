package defpackage;

import android.os.Build;
import android.widget.Toast;
import com.alltrails.alltrails.ui.navigator.a;
import com.alltrails.alltrails.ui.observations.ObservationsActivity;
import com.alltrails.model.MapIdentifier;
import io.netty.handler.codec.http.HttpConstants;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class ijm extends v4e implements Function1 {
    public final /* synthetic */ byte b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ijm(int i, Object obj, Class cls, String str, String str2, int i2, byte b) {
        super(i, obj, cls, str, str2, i2);
        this.b = b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0, types: [kotlin.coroutines.Continuation] */
    /* JADX WARN: Type inference failed for: r6v19 */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) throws Exception {
        Object value;
        Object value2;
        yqm yqmVar;
        ati atiVar;
        zsi zsiVar;
        Object value3;
        qg8 qg8Var;
        Object value4;
        ecn ecnVarU4;
        Object value5;
        int size = 0;
        byte b = 2;
        ur20 ur20Var = 0;
        switch (this.b) {
            case 0:
                ((boq) this.receiver).G6(((Boolean) obj).booleanValue());
                return Unit.a;
            case 1:
                ((boq) this.receiver).c6(((v30) obj).a);
                return Unit.a;
            case 2:
                jlm jlmVar = (jlm) obj;
                jlmVar.getClass();
                ((plm) this.receiver).C6(jlmVar);
                return Unit.a;
            case 3:
                fhm fhmVar = (fhm) obj;
                fhmVar.getClass();
                ((aum) this.receiver).R(fhmVar);
                return Unit.a;
            case 4:
                fhm fhmVar2 = (fhm) obj;
                fhmVar2.getClass();
                ((aum) this.receiver).R(fhmVar2);
                return Unit.a;
            case 5:
                fhm fhmVar3 = (fhm) obj;
                fhmVar3.getClass();
                ((aum) this.receiver).R(fhmVar3);
                return Unit.a;
            case 6:
                long j = ((ulq) obj).a;
                erq erqVar = (erq) this.receiver;
                erqVar.getClass();
                erq.F6(erqVar, j, dqq.b, null, null, op0.NavigatorDrawer, 12);
                return Unit.a;
            case 7:
                fhm fhmVar4 = (fhm) obj;
                fhmVar4.getClass();
                ((aum) this.receiver).R(fhmVar4);
                return Unit.a;
            case 8:
                long j2 = ((ulq) obj).a;
                erq erqVar2 = (erq) this.receiver;
                erqVar2.getClass();
                erq.F6(erqVar2, j2, dqq.b, null, null, op0.NavigatorDrawer, 12);
                return Unit.a;
            case 9:
                fhm fhmVar5 = (fhm) obj;
                fhmVar5.getClass();
                ((aum) this.receiver).R(fhmVar5);
                return Unit.a;
            case 10:
                fhm fhmVar6 = (fhm) obj;
                fhmVar6.getClass();
                ((aum) this.receiver).R(fhmVar6);
                return Unit.a;
            case 11:
                fhm fhmVar7 = (fhm) obj;
                fhmVar7.getClass();
                ((aum) this.receiver).R(fhmVar7);
                return Unit.a;
            case 12:
                fhm fhmVar8 = (fhm) obj;
                fhmVar8.getClass();
                ((aum) this.receiver).R(fhmVar8);
                return Unit.a;
            case 13:
                iim iimVar = (iim) obj;
                iimVar.getClass();
                yom yomVar = (yom) this.receiver;
                yomVar.getClass();
                if (iimVar instanceof dim) {
                    lmm lmmVar = (lmm) yomVar;
                    lmmVar.a.x();
                    lmmVar.b.p3();
                } else if (iimVar.equals(fim.a)) {
                    ((lmm) yomVar).c.U3();
                } else if (iimVar.equals(him.a)) {
                    lmm lmmVar2 = (lmm) yomVar;
                    wr20 wr20Var = lmmVar2.d;
                    ur20 ur20Var2 = wr20Var instanceof ur20 ? (ur20) wr20Var : null;
                    if (ur20Var2 != null) {
                        ((a) lmmVar2.e).q0(ur20Var2.b.a, ur20Var2.a);
                    }
                } else if (iimVar.equals(gim.a)) {
                    lmm lmmVar3 = (lmm) yomVar;
                    wr20 wr20Var2 = lmmVar3.d;
                    ur20Var = wr20Var2 instanceof ur20 ? (ur20) wr20Var2 : 0;
                    if (ur20Var != 0) {
                        ((a) lmmVar3.e).H2(ur20Var.b.a, ur20Var.a);
                    }
                } else if (iimVar.equals(vhm.a)) {
                    ((lmm) yomVar).a.x();
                } else if (iimVar.equals(eim.a)) {
                    ((lmm) yomVar).f.R(o4t.b);
                } else if (iimVar.equals(uhm.a)) {
                    ((lmm) yomVar).f.R(m07.b);
                } else if (iimVar.equals(cim.a)) {
                    ((lmm) yomVar).a.R();
                } else if (iimVar.equals(aim.a) || iimVar.equals(yhm.a)) {
                    lmm lmmVar4 = (lmm) yomVar;
                    ((s6m) lmmVar4.g).f.R(m3u.b);
                    lmmVar4.h.D6(null);
                } else if (iimVar.equals(whm.a)) {
                    ((lmm) yomVar).a.x();
                } else if (!(iimVar instanceof bim)) {
                    k530.a();
                    return null;
                }
                return Unit.a;
            case 14:
                ((vam) this.receiver).f.R(new t53(((Boolean) obj).booleanValue()));
                return Unit.a;
            case 15:
                brm brmVar = (brm) obj;
                brmVar.getClass();
                drm drmVar = (drm) this.receiver;
                w110 w110Var = drmVar.i;
                ozq ozqVar = drmVar.d;
                fzr fzrVar = drmVar.g;
                ip2 ip2Var = drmVar.e;
                if (brmVar.equals(pqm.a)) {
                    ln1.f0(a930.G(drmVar), null, null, new mqm(drmVar, ur20Var, (byte) 4), 3);
                } else if (brmVar instanceof wqm) {
                    ln1.f0(a930.G(drmVar), null, null, new tim(drmVar, brmVar, (Continuation) ur20Var, b), 3);
                } else {
                    if (brmVar.equals(arm.a)) {
                        throw new q2("Killed from debug drawer button!", (byte) 8);
                    }
                    if (brmVar.equals(rqm.a)) {
                        ym ymVar = new ym(bn.Stationary, eq00.Enter);
                        ip2Var.getClass();
                        ip2Var.c(ymVar);
                    } else if (brmVar.equals(sqm.a)) {
                        ym ymVar2 = new ym(bn.Stationary, eq00.Exit);
                        ip2Var.getClass();
                        ip2Var.c(ymVar2);
                    } else {
                        byte b2 = 29;
                        if (brmVar instanceof yqm) {
                            e6x e6xVar = drmVar.j;
                            do {
                                value2 = e6xVar.getValue();
                                yqmVar = (yqm) brmVar;
                            } while (!e6xVar.k(value2, crm.a((crm) value2, null, yqmVar.a, null, null, false, false, 0, 125)));
                            a420 a420Var = drmVar.f;
                            a420Var.k = yqmVar.a;
                            Function1 function1 = a420Var.g;
                            qc2 qc2Var = a420Var.e;
                            if (function1 != null && qc2Var != null) {
                                a420Var.h.startWith(a420Var.b, new zd00(a420Var, function1, b2));
                            }
                        } else if (brmVar.equals(nqm.a)) {
                            ozqVar.d(r7o.d);
                        } else if (brmVar instanceof zqm) {
                            boolean z = ((zqm) brmVar).a;
                            e6x e6xVar2 = fzrVar.h;
                            do {
                                value = e6xVar2.getValue();
                            } while (!e6xVar2.k(value, new zyr(z, ((zyr) value).b)));
                        } else if (brmVar.equals(qqm.a)) {
                            if (Build.VERSION.SDK_INT < 29) {
                                Toast.makeText(fzrVar.f, "Unsupported Android version", 0).show();
                            } else {
                                ln1.f0(fzrVar.c, fzrVar.d, null, new bzr(fzrVar, null), 2);
                            }
                        } else if (brmVar.equals(oqm.a)) {
                            ln1.f0(a930.G(drmVar), null, null, new mqm(drmVar, ur20Var, (byte) 5), 3);
                        } else if (brmVar instanceof xqm) {
                            ozqVar.f(m8j.HighAccuracyDeferredBatchingEnabled, Boolean.valueOf(((xqm) brmVar).a), kzq.Apply);
                        } else if (brmVar instanceof uqm) {
                            ozqVar.f(m8j.HighAccuracyDeferredWindowOverrideEnabled, Boolean.valueOf(((uqm) brmVar).a), kzq.Apply);
                        } else if (brmVar instanceof vqm) {
                            ozqVar.f(m8j.HighAccuracyDeferredWindowOverrideSeconds, Integer.valueOf(((vqm) brmVar).a), kzq.Apply);
                        } else {
                            if (!brmVar.equals(tqm.a)) {
                                k530.a();
                                return null;
                            }
                            w110Var.a(false);
                            w110Var.b(false);
                        }
                    }
                }
                return Unit.a;
            case 16:
                hti htiVar = (hti) obj;
                htiVar.getClass();
                gyi gyiVar = (gyi) this.receiver;
                e6x e6xVar3 = gyiVar.n;
                hz0 hz0Var = gyiVar.l;
                v1l v1lVar = v1l.InApp;
                int i = uxi.a[htiVar.ordinal()];
                if (i == 1) {
                    gti gtiVar = (gti) e6xVar3.getValue();
                    if (gtiVar != null && (atiVar = gtiVar.a) != null) {
                        size = atiVar.b.size();
                    }
                } else {
                    if (i != 2) {
                        k530.a();
                        return null;
                    }
                    gti gtiVar2 = (gti) e6xVar3.getValue();
                    if (gtiVar2 != null && (zsiVar = gtiVar2.b) != null) {
                        size = zsiVar.b.size();
                    }
                }
                isi.S(hz0Var, new asi(htiVar, v1lVar, size));
                return Unit.a;
            case 17:
                fhm fhmVar9 = (fhm) obj;
                fhmVar9.getClass();
                ((aum) this.receiver).R(fhmVar9);
                return Unit.a;
            case 18:
                pzm pzmVar = (pzm) obj;
                pzmVar.getClass();
                k0n k0nVar = (k0n) this.receiver;
                k0nVar.getClass();
                if (pzmVar instanceof hzm) {
                    sg8 sg8Var = k0nVar.g;
                    qg8 qg8Var2 = qg8.Bandwidth;
                    boolean z2 = ((hzm) pzmVar).a;
                    sg8Var.getClass();
                    qg8Var2.getClass();
                    e6x e6xVar4 = sg8Var.a;
                    do {
                        value3 = e6xVar4.getValue();
                        qg8Var = (qg8) value3;
                        if (z2) {
                            qg8Var = qg8Var2;
                        } else if (qg8Var == qg8Var2) {
                            qg8Var = qg8.None;
                        }
                    } while (!e6xVar4.k(value3, qg8Var));
                } else if (pzmVar instanceof mzm) {
                    xf8 xf8Var = k0nVar.e;
                    boolean z3 = ((mzm) pzmVar).a;
                    cg8 cg8Var = xf8Var.a;
                    v0s v0sVar = cg8Var.d;
                    dgh[] dghVarArr = cg8.f;
                    v0sVar.setValue(cg8Var, dghVarArr[2], Boolean.valueOf(z3));
                    if (z3) {
                        cg8Var.b(xf8Var.b);
                        cg8Var.c.setValue(cg8Var, dghVarArr[1], Long.valueOf(xf8Var.c));
                    }
                } else if (pzmVar instanceof nzm) {
                    xf8 xf8Var2 = k0nVar.e;
                    List list = ((nzm) pzmVar).a;
                    xf8Var2.getClass();
                    ArrayList arrayList = xf8Var2.b;
                    arrayList.clear();
                    arrayList.addAll(list);
                    cg8 cg8Var2 = xf8Var2.a;
                    if (cg8Var2.a()) {
                        cg8Var2.b(list);
                    }
                } else if (pzmVar instanceof kzm) {
                    xf8 xf8Var3 = k0nVar.e;
                    long j3 = ((kzm) pzmVar).a;
                    xf8Var3.c = j3;
                    cg8 cg8Var3 = xf8Var3.a;
                    if (cg8Var3.a()) {
                        cg8Var3.c.setValue(cg8Var3, cg8.f[1], Long.valueOf(j3));
                    }
                } else if (pzmVar.equals(ozm.a)) {
                    k0nVar.h.l(k0nVar.e.d);
                    e6x e6xVar5 = k0nVar.i;
                    Boolean bool = Boolean.TRUE;
                    e6xVar5.getClass();
                    e6xVar5.m(null, bool);
                } else if (pzmVar.equals(gzm.a)) {
                    e6x e6xVar6 = k0nVar.i;
                    Boolean bool2 = Boolean.FALSE;
                    e6xVar6.getClass();
                    e6xVar6.m(null, bool2);
                } else if (pzmVar instanceof izm) {
                    k0nVar.d.f(a0n.d, ((izm) pzmVar).a, kzq.Apply);
                } else if (pzmVar instanceof jzm) {
                    ftg ftgVar = k0nVar.f;
                    com.alltrails.greylock.infra.environment.a aVar = ((jzm) pzmVar).a;
                    ftgVar.getClass();
                    aVar.getClass();
                    String apiHost = aVar.getApiHost();
                    ri1.a.getClass();
                    if (!Intrinsics.f(apiHost, ri1.d)) {
                        ln1.f0((to6) ftgVar.h, (io6) ftgVar.g, null, new or(ftgVar, ur20Var, (byte) 7), 2);
                        ((r7s) ((s7s) ftgVar.f)).c().i();
                        ln1.f0((to6) ftgVar.h, null, null, new fl(ftgVar, apiHost, ur20Var, (byte) 10), 3);
                    }
                } else {
                    if (!(pzmVar instanceof lzm)) {
                        k530.a();
                        return null;
                    }
                    ozq ozqVar2 = k0nVar.d;
                    hg8 hg8Var = hg8.b;
                    lxm lxmVar = ((lzm) pzmVar).a;
                    ozqVar2.f(hg8Var, lxmVar != null ? lxmVar.a : "", kzq.Apply);
                }
                return Unit.a;
            case 19:
                Boolean bool3 = (Boolean) obj;
                boolean zBooleanValue = bool3.booleanValue();
                dcn dcnVar = (dcn) this.receiver;
                vzp vzpVar = dcnVar.j;
                vzpVar.a.setValue(vzpVar, vzp.b[0], bool3);
                b6x b6xVar = dcnVar.d;
                b6xVar.getClass();
                e6x e6xVar7 = b6xVar.c;
                do {
                    value4 = e6xVar7.getValue();
                    ((ecn) b6xVar.U4()).getClass();
                    fcn fcnVar = dcnVar.e;
                    ecnVarU4 = dcnVar.U4();
                    fcnVar.getClass();
                    ecnVarU4.getClass();
                } while (!e6xVar7.k(value4, ecn.c(ecnVarU4, null, false, false, false, zBooleanValue, null, 47)));
                return Unit.a;
            case 20:
                yon yonVar = (yon) obj;
                yonVar.getClass();
                jrn jrnVar = (jrn) this.receiver;
                jrnVar.getClass();
                ton tonVarB = yonVar.b();
                if (Intrinsics.f(tonVarB, son.a)) {
                    ln1.f0(a930.G(jrnVar), null, null, new jue(jrnVar, yonVar, (String) null, (Continuation) null), 3);
                } else {
                    if (!(tonVarB instanceof ron)) {
                        k530.a();
                        return null;
                    }
                    jrnVar.e.m(null, new krn(yonVar));
                }
                return Unit.a;
            case 21:
                String str = (String) obj;
                str.getClass();
                jrn jrnVar2 = (jrn) this.receiver;
                jrnVar2.getClass();
                Object value6 = jrnVar2.e.getValue();
                krn krnVar = value6 instanceof krn ? (krn) value6 : null;
                yon yonVar2 = krnVar != null ? krnVar.a : null;
                if (yonVar2 != null) {
                    ln1.f0(a930.G(jrnVar2), null, null, new jue(jrnVar2, yonVar2, str, (Continuation) null), 3);
                }
                return Unit.a;
            case 22:
                htn htnVar = (htn) this.receiver;
                htnVar.getClass();
                ln1.f0(a930.G(htnVar), null, null, new tim(obj, (Object) htnVar, (Continuation) ur20Var, (byte) 21), 3);
                return Unit.a;
            case 23:
                long j4 = ((v30) obj).a;
                htn htnVar2 = (htn) this.receiver;
                htnVar2.getClass();
                ln1.f0(a930.G(htnVar2), null, null, new pa1(htnVar2, j4, null, (byte) 23), 3);
                return Unit.a;
            case 24:
                MapIdentifier mapIdentifier = (MapIdentifier) obj;
                mapIdentifier.getClass();
                ObservationsActivity observationsActivity = (ObservationsActivity) this.receiver;
                int i2 = ObservationsActivity.F;
                ln1.f0(vbh.B(observationsActivity.getLifecycle()), null, null, new jvn(observationsActivity, mapIdentifier, null), 3);
                return Unit.a;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                long j5 = ((v30) obj).a;
                ObservationsActivity observationsActivity2 = (ObservationsActivity) this.receiver;
                int i3 = ObservationsActivity.F;
                observationsActivity2.getClass();
                gn.n(observationsActivity2, j5);
                return Unit.a;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                djl djlVar = (djl) obj;
                djlVar.getClass();
                emn emnVar = (emn) this.receiver;
                emnVar.getClass();
                emnVar.A.z(djlVar);
                if (djlVar instanceof bjl) {
                    bjl bjlVar = (bjl) djlVar;
                    emnVar.r.a(bjlVar.a.a, zwp.Unknown, bjlVar.b);
                } else if (!(djlVar instanceof cjl)) {
                    k530.a();
                    return null;
                }
                return Unit.a;
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                uvp uvpVar = (uvp) obj;
                uvpVar.getClass();
                emn emnVar2 = (emn) this.receiver;
                emnVar2.getClass();
                emnVar2.r.b(uvpVar, zwp.Unknown);
                ln1.f0(a930.G(emnVar2), null, null, new tim(emnVar2, uvpVar, (Continuation) ur20Var, HttpConstants.CR), 3);
                return Unit.a;
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                emn emnVar3 = (emn) this.receiver;
                tfj.h(emnVar3.w.a(), "ObservationCameraViewModel", "Camera can't initialize because of an exception. Throwable: " + ((Exception) obj), null, null, null, 28);
                e6x e6xVar8 = emnVar3.C;
                do {
                    value5 = e6xVar8.getValue();
                } while (!e6xVar8.k(value5, fmn.a((fmn) value5, null, false, null, null, false, false, false, false, null, 4095)));
                return Unit.a;
            default:
                aa9.a(((wpn) this.receiver).k, ((Boolean) obj).booleanValue());
                return Unit.a;
        }
    }
}
