package defpackage;

import android.content.Context;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.qazaqtour.feature.trip.assistant.ui.TripAssistantActivity;
import com.qazaqtour.parks.download.alert.UiAlertParkDownloadStartedSnackbarFragment;
import io.ktor.http.URLBuilder;
import io.ktor.http.URLParserKt;
import io.netty.handler.codec.http.HttpConstants;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class xj00 implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;

    public /* synthetic */ xj00(Object obj, byte b) {
        this.b = b;
        this.c = obj;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        Continuation continuation = null;
        Object obj3 = this.c;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                isi.j((yj00) obj3, (rk5) obj, p45.i0(1));
                return Unit.a;
            case 1:
                TripAssistantActivity tripAssistantActivity = (TripAssistantActivity) obj3;
                rk5 rk5Var = (rk5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                int i = TripAssistantActivity.k;
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(1 & iIntValue, (iIntValue & 3) != 2)) {
                    uw00 uw00VarS = tripAssistantActivity.s();
                    boolean zJ = wceVar.j(tripAssistantActivity);
                    Object objO0 = wceVar.o0();
                    if (zJ || objO0 == qk5.a) {
                        objO0 = new j5z(tripAssistantActivity, continuation, (byte) 5);
                        wceVar.R0(objO0);
                    }
                    isg.k(wceVar, uw00VarS, (Function2) objO0);
                    b39.a(sao.z((Context) wceVar.n(AndroidCompositionLocals_androidKt.b)), false, null, szr.K(902097738, wceVar, new kjy(tripAssistantActivity, hvo.u(tripAssistantActivity.s().v, wceVar, 0), HttpConstants.CR)), wceVar, 3072, 6);
                } else {
                    wceVar.w0();
                }
                return Unit.a;
            case 2:
                puq puqVar = (puq) obj3;
                rk5 rk5Var2 = (rk5) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                wce wceVar2 = (wce) rk5Var2;
                if (wceVar2.t0(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    s7j.q(puqVar.a, ouq.ROUTE_LINE, osh.Selected.getId(), false, null, null, wceVar2, 3120, 48);
                } else {
                    wceVar2.w0();
                }
                return Unit.a;
            case 3:
                return URLParserKt.parseQuery$lambda$5((URLBuilder) obj3, (String) obj, (List) obj2);
            case 4:
                eig eigVar = (eig) obj3;
                ue3 ue3Var = (ue3) obj;
                List list = (List) obj2;
                ue3Var.getClass();
                list.getClass();
                ArrayList arrayList = new ArrayList();
                for (Object obj4 : list) {
                    d710 d710VarR = eigVar.r(ue3Var, obj4);
                    if (!(d710VarR instanceof b710)) {
                        if (!(d710VarR instanceof c710)) {
                            k530.a();
                            return null;
                        }
                        arrayList.add(obj4);
                    }
                }
                return arrayList;
            case 5:
                z710 z710Var = (z710) obj3;
                rk5 rk5Var3 = (rk5) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                wce wceVar3 = (wce) rk5Var3;
                if (wceVar3.t0(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                    oo3.h(cn3.o0(z710Var.a, wceVar3, 0), null, null, null, null, 0.0f, null, wceVar3, 56, 124);
                } else {
                    wceVar3.w0();
                }
                return Unit.a;
            case 6:
                ((Integer) obj2).getClass();
                ((UiAlertParkDownloadStartedSnackbarFragment) obj3).d0((rk5) obj, p45.i0(1));
                return Unit.a;
            case 7:
                vl10 vl10Var = (vl10) obj3;
                rk5 rk5Var4 = (rk5) obj;
                int iIntValue4 = ((Integer) obj2).intValue();
                wce wceVar4 = (wce) rk5Var4;
                if (wceVar4.t0(iIntValue4 & 1, (iIntValue4 & 3) != 2)) {
                    cb60.g(vl10Var.a, vl10Var.b, wceVar4, 0);
                } else {
                    wceVar4.w0();
                }
                return Unit.a;
            case 8:
                sjx sjxVar = (sjx) obj3;
                rk5 rk5Var5 = (rk5) obj;
                int iIntValue5 = ((Integer) obj2).intValue();
                wce wceVar5 = (wce) rk5Var5;
                if (wceVar5.t0(iIntValue5 & 1, (iIntValue5 & 3) != 2)) {
                    vlf.u.I(new apy(sjxVar.a), null, null, null, null, 0, 0, null, null, null, wceVar5, 0, 0, 1022);
                } else {
                    wceVar5.w0();
                }
                return Unit.a;
            case 9:
                jx10 jx10Var = (jx10) obj3;
                long jLongValue = ((Long) obj).longValue();
                sdi sdiVar = (sdi) obj2;
                sdiVar.getClass();
                jx10Var.u.v(jLongValue, sdiVar, new tb2(jx10Var, jLongValue, sdiVar, (byte) 3));
                return Unit.a;
            case 10:
                ((Integer) obj2).getClass();
                zfj.C((v820) obj3, (rk5) obj, p45.i0(9));
                return Unit.a;
            case 11:
                ((Integer) obj2).getClass();
                t2j.M((qg20) obj3, (rk5) obj, p45.i0(1));
                return Unit.a;
            case 12:
                gu20 gu20Var = (gu20) obj3;
                rk5 rk5Var6 = (rk5) obj;
                int iIntValue6 = ((Integer) obj2).intValue();
                wce wceVar6 = (wce) rk5Var6;
                if (wceVar6.t0(iIntValue6 & 1, (iIntValue6 & 3) != 2)) {
                    zti.g(gu20Var.d, wceVar6, 0, 0);
                } else {
                    wceVar6.w0();
                }
                return Unit.a;
            case 13:
                ((Integer) obj2).getClass();
                t2j.E((zfy) obj3, (rk5) obj, p45.i0(1));
                return Unit.a;
            case 14:
                ((Integer) obj2).getClass();
                t2j.B((vrx) obj3, (rk5) obj, p45.i0(1));
                return Unit.a;
            default:
                cls clsVar = (cls) obj3;
                clsVar.b = Math.max(clsVar.b, ((Integer) obj).intValue() - ((Integer) obj2).intValue());
                return Unit.a;
        }
    }

    public /* synthetic */ xj00(Object obj, int i, byte b) {
        this.b = b;
        this.c = obj;
    }
}
