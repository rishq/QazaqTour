package defpackage;

import com.qazaqtour.outdoor.lens.ui.OutdoorLensActivity;
import com.qazaqtour.shared.tooltips.domain.Tooltip;
import io.embrace.android.embracesdk.internal.config.instrumented.schema.NetworkCaptureConfig;
import io.netty.handler.codec.http.HttpConstants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.text.StringsKt;
import kotlin.text.h;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class hrm extends v4e implements Function0 {
    public final /* synthetic */ byte b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ hrm(int i, Object obj, Class cls, String str, String str2, int i2, byte b) {
        super(i, obj, cls, str, str2, i2);
        this.b = b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v14, types: [utn] */
    /* JADX WARN: Type inference failed for: r5v15, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v16, types: [stn] */
    /* JADX WARN: Type inference failed for: r5v19 */
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        cym cymVar;
        Integer num;
        Map map;
        cym cymVar2;
        Integer num2;
        cym cymVar3;
        Object value;
        Object objA;
        fun funVar;
        eun eunVar;
        stn stnVar;
        Object value2;
        Object objA2;
        Object value3;
        long jG;
        byte b = this.b;
        int iIntValue = 1000;
        byte b2 = HttpConstants.CR;
        byte b3 = 1;
        byte b4 = 29;
        byte b5 = 0;
        Continuation continuation = null;
        switch (b) {
            case 0:
                gyi gyiVar = (gyi) this.receiver;
                gyiVar.n.l(null);
                ln1.f0(a930.G(gyiVar), null, null, new tqg(gyiVar, continuation, (byte) 6), 3);
                gyiVar.G6();
                return Unit.a;
            case 1:
                nwm nwmVar = (nwm) this.receiver;
                mys mysVar = nwmVar.b;
                if (mysVar != null && (cymVar = mysVar.f) != null && (num = cymVar.a) != null) {
                    iIntValue = num.intValue();
                }
                return Integer.valueOf(Math.min(iIntValue, nwmVar.c.getRequestLimitPerDomain()));
            case 2:
                nwm nwmVar2 = (nwm) this.receiver;
                mys mysVar2 = nwmVar2.b;
                NetworkCaptureConfig networkCaptureConfig = nwmVar2.c;
                if (mysVar2 == null || (cymVar3 = mysVar2.f) == null || (map = cymVar3.b) == null) {
                    Map<String, String> limitsByDomain = networkCaptureConfig.getLimitsByDomain();
                    LinkedHashMap linkedHashMap = new LinkedHashMap(rjk.a(limitsByDomain.size()));
                    Iterator it = limitsByDomain.entrySet().iterator();
                    while (it.hasNext()) {
                        Map.Entry entry = (Map.Entry) it.next();
                        linkedHashMap.put(entry.getKey(), Integer.valueOf(Integer.parseInt((String) entry.getValue())));
                    }
                    map = linkedHashMap;
                }
                mys mysVar3 = nwmVar2.b;
                if (mysVar3 != null && (cymVar2 = mysVar3.f) != null && (num2 = cymVar2.a) != null) {
                    iIntValue = num2.intValue();
                }
                int iMin = Math.min(iIntValue, networkCaptureConfig.getRequestLimitPerDomain());
                LinkedHashMap linkedHashMap2 = new LinkedHashMap(rjk.a(map.size()));
                for (Map.Entry entry2 : map.entrySet()) {
                    linkedHashMap2.put(entry2.getKey(), Integer.valueOf(Math.min(((Number) entry2.getValue()).intValue(), iMin)));
                }
                return linkedHashMap2;
            case 3:
                dl20 dl20Var = ((dcn) this.receiver).c;
                dl20Var.getClass();
                qxa qxaVar = dl20Var.c;
                bcn bcnVar = bcn.a;
                if (qxaVar != null) {
                    ((p8b) qxaVar).b(bcnVar);
                }
                ln1.f0(a930.G(dl20Var), null, null, new qs00(dl20Var, bcnVar, continuation, b4), 3);
                return Unit.a;
            case 4:
                e6x e6xVar = ((jrn) this.receiver).e;
                mrn mrnVar = (mrn) e6xVar.getValue();
                if (mrnVar != null) {
                    if (!(mrnVar instanceof lrn)) {
                        if (mrnVar instanceof krn) {
                            e6xVar.m(null, lrn.a);
                        }
                    }
                    return Unit.a;
                }
                k530.a();
                return null;
            case 5:
                htn htnVar = (htn) this.receiver;
                e6x e6xVar2 = htnVar.w;
                do {
                    value = e6xVar2.getValue();
                    objA = (ztn) value;
                    if (objA instanceof ytn) {
                        ytn ytnVar = (ytn) objA;
                        List<??> list = ytnVar.c;
                        ArrayList arrayList = new ArrayList(jz4.q(10, list));
                        for (?? r5 : list) {
                            if ((r5 instanceof stn) && (eunVar = (funVar = (r5 = (stn) r5).a).e) != null) {
                                if (eunVar instanceof cun) {
                                    ln1.f0(a930.G(htnVar), null, null, new ysn(htnVar, continuation, b5), 3);
                                    stnVar = new stn(fun.a(funVar, new bun(null), false, 47));
                                } else if (eunVar instanceof bun) {
                                    stnVar = new stn(fun.a(funVar, cun.a, false, 47));
                                }
                                r5 = stnVar;
                            }
                            arrayList.add(r5);
                        }
                        objA = ytn.a(ytnVar, arrayList, null, false, false, false, 1019);
                    }
                } while (!e6xVar2.k(value, objA));
                return Unit.a;
            case 6:
                htn htnVar2 = (htn) this.receiver;
                htnVar2.getClass();
                ln1.f0(a930.G(htnVar2), null, null, new zz0(htnVar2, rsn.PREVIOUS, continuation, b2), 3);
                return Unit.a;
            case 7:
                htn htnVar3 = (htn) this.receiver;
                htnVar3.getClass();
                ln1.f0(a930.G(htnVar3), null, null, new zz0(htnVar3, rsn.NEXT, continuation, b2), 3);
                return Unit.a;
            case 8:
                htn htnVar4 = (htn) this.receiver;
                htnVar4.getClass();
                ln1.f0(a930.G(htnVar4), null, null, new ctn(htnVar4, continuation, b5), 3);
                e6x e6xVar3 = htnVar4.w;
                do {
                    value2 = e6xVar3.getValue();
                    objA2 = (ztn) value2;
                    if (objA2 instanceof ytn) {
                        ytn ytnVar2 = (ytn) objA2;
                        List<Object> list2 = ytnVar2.c;
                        ArrayList arrayList2 = new ArrayList(jz4.q(10, list2));
                        for (Object obj : list2) {
                            if (obj instanceof ptn) {
                                obj = mtn.a;
                            }
                            arrayList2.add(obj);
                        }
                        objA2 = ytn.a(ytnVar2, arrayList2, null, false, false, false, 1019);
                    }
                } while (!e6xVar3.k(value2, objA2));
                return Unit.a;
            case 9:
                htn htnVar5 = (htn) this.receiver;
                htnVar5.getClass();
                ln1.f0(a930.G(htnVar5), null, null, new ctn(htnVar5, continuation, b3), 3);
                return Unit.a;
            case 10:
                htn htnVar6 = (htn) this.receiver;
                htnVar6.getClass();
                ln1.f0(a930.G(htnVar6), null, null, new usn(htnVar6, continuation, b3), 3);
                return Unit.a;
            case 11:
                ((emn) this.receiver).t.b(Tooltip.ObservationsCamera.INSTANCE);
                return Unit.a;
            case 12:
                emn emnVar = (emn) this.receiver;
                emnVar.q.a.b(new w((byte) 29));
                ln1.f0(a930.G(emnVar), null, null, new zln(emnVar, continuation, b5), 3);
                return Unit.a;
            case 13:
                emn emnVar2 = (emn) this.receiver;
                emnVar2.q.a.b(new uln((byte) 0));
                pqn pqnVar = (pqn) emnVar2.n.c;
                pqnVar.a.setValue(pqnVar, pqn.c[0], Boolean.FALSE);
                e6x e6xVar4 = emnVar2.o.a;
                do {
                    value3 = e6xVar4.getValue();
                } while (!e6xVar4.k(value3, new u9w(0, v9w.b)));
                return Unit.a;
            case 14:
                emn emnVar3 = (emn) this.receiver;
                xln xlnVar = ((fmn) emnVar3.C.getValue()).e;
                if (xlnVar != null) {
                    if (xlnVar instanceof vln) {
                        emnVar3.C6();
                    } else {
                        if (!(xlnVar instanceof wln)) {
                            k530.a();
                            return null;
                        }
                        emnVar3.B6();
                    }
                }
                return Unit.a;
            case 15:
                emn emnVar4 = (emn) this.receiver;
                xln xlnVar2 = ((fmn) emnVar4.C.getValue()).e;
                if (xlnVar2 != null) {
                    if (xlnVar2 instanceof vln) {
                        emnVar4.C6();
                    } else {
                        if (!(xlnVar2 instanceof wln)) {
                            k530.a();
                            return null;
                        }
                        emnVar4.q.k();
                        emnVar4.B6();
                    }
                }
                return Unit.a;
            case 16:
                emn emnVar5 = (emn) this.receiver;
                xln xlnVar3 = ((fmn) emnVar5.C.getValue()).e;
                if (xlnVar3 != null) {
                    if (!(xlnVar3 instanceof vln) && !(xlnVar3 instanceof wln)) {
                        k530.a();
                        return null;
                    }
                    emnVar5.q.k();
                    ln1.f0(a930.G(emnVar5), null, null, new zln(emnVar5, continuation, (byte) 9), 3);
                }
                return Unit.a;
            case 17:
                wpn wpnVar = (wpn) this.receiver;
                wpnVar.getClass();
                ln1.f0(a930.G(wpnVar), null, null, new npn(wpnVar, continuation, b5), 3);
                return Unit.a;
            case 18:
                wpn wpnVar2 = (wpn) this.receiver;
                wpnVar2.getClass();
                ln1.f0(a930.G(wpnVar2), null, null, new kpn(wpnVar2, continuation, b3), 3);
                return Unit.a;
            case 19:
                wpn wpnVar3 = (wpn) this.receiver;
                wpnVar3.getClass();
                ln1.f0(a930.G(wpnVar3), null, null, new npn(wpnVar3, continuation, b3), 3);
                return Unit.a;
            case 20:
                wpn wpnVar4 = (wpn) this.receiver;
                wpnVar4.getClass();
                ln1.f0(a930.G(wpnVar4), null, null, new kpn(wpnVar4, continuation, (byte) 2), 3);
                return Unit.a;
            case 21:
                ((t9g) this.receiver).getClass();
                u9g u9gVar = u9g.c;
                StringBuilder sb = new StringBuilder(16);
                do {
                    jG = u9gVar.a.g();
                } while (jG == 0);
                k610 k610Var = l610.c;
                sb.append(StringsKt.X(h.a(jG), 16, '0'));
                return sb.toString();
            case 22:
                OutdoorLensActivity outdoorLensActivity = (OutdoorLensActivity) this.receiver;
                int i = OutdoorLensActivity.t;
                outdoorLensActivity.u();
                return Unit.a;
            case 23:
                OutdoorLensActivity outdoorLensActivity2 = (OutdoorLensActivity) this.receiver;
                int i2 = OutdoorLensActivity.t;
                outdoorLensActivity2.u();
                return Unit.a;
            case 24:
                geo geoVar = (geo) this.receiver;
                geoVar.getClass();
                ln1.f0(a930.G(geoVar), null, null, new q1d(geoVar, continuation, b4), 3);
                return Unit.a;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                geo geoVar2 = (geo) ((ldo) this.receiver);
                geoVar2.getClass();
                ln1.f0(a930.G(geoVar2), null, null, new wdj(geoVar2, continuation, b4), 3);
                return Unit.a;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                ((aoz) this.receiver).a.invoke(qqz.a);
                return Unit.a;
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                ((eto) this.receiver).c.L(new vso(false, wso.d));
                return Unit.a;
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                ((eto) this.receiver).c.L(new vso(false, wso.d));
                return Unit.a;
            default:
                ((b9) this.receiver).h.g();
                return Unit.a;
        }
    }
}
