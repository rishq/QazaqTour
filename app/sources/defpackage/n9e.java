package defpackage;

import android.app.Activity;
import android.os.Looper;
import androidx.media3.exoplayer.ExoPlayer;
import com.qazaqtour.infra.plus.upsell.domain.UpsellTrigger;
import io.embrace.android.embracesdk.internal.api.delegate.ReactNativeInternalInterfaceImpl;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class n9e implements Function0 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;

    public /* synthetic */ n9e(q3j q3jVar, Function0 function0, Function0 function1, uhl uhlVar, uhl uhlVar2) {
        this.b = (byte) 9;
        this.c = q3jVar;
        this.f = function0;
        this.d = function1;
        this.e = uhlVar;
        this.g = uhlVar2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Object value;
        Integer num;
        Long l;
        byte b = this.b;
        chq chqVar = chq.a;
        Object obj = this.g;
        Object obj2 = this.f;
        Object obj3 = this.c;
        Object obj4 = this.e;
        Object obj5 = this.d;
        switch (b) {
            case 0:
                ((Function1) obj3).invoke(chqVar);
                ((Function1) obj5).invoke(new p7e(((u7e) obj4).a, ((pce) obj).a.a));
                Unit unit = Unit.a;
                ((Function0) obj2).invoke();
                return Unit.a;
            case 1:
                ((Function1) obj3).invoke(chqVar);
                ga00 ga00Var = ((h8z) ((i8z) obj2)).d;
                ((Function1) obj5).invoke(new r7e((String) obj4, ga00Var.c));
                ((Function1) obj).invoke(new hce(ga00Var.b));
                return Unit.a;
            case 2:
                nt20 nt20Var = (nt20) obj3;
                Function0 function0 = (Function0) obj5;
                Function0 function1 = (Function0) obj4;
                Function0 function2 = (Function0) obj;
                ((Function0) obj2).invoke();
                if (nt20Var != null) {
                    if (nt20Var instanceof mt20) {
                        function0.invoke();
                    } else if (nt20Var instanceof kt20) {
                        function1.invoke();
                    } else if (nt20Var instanceof lt20) {
                        function2.invoke();
                    }
                    return Unit.a;
                }
                k530.a();
                return null;
            case 3:
                ktp ktpVar = (ktp) ((itp) obj2);
                return new ReactNativeInternalInterfaceImpl((y6a) obj3, (a7a) ((v2y) ((kvf) obj5).b).getValue(), (cal) obj4, (mut) ktpVar.a.getValue(), ktpVar.b, ((blg) ((zkg) obj)).a);
            case 4:
                shj.X((aum) obj3, (Activity) obj5, (foj) obj4, new UpsellTrigger.Feature.PaywallWithParams.RouteDirectionsEndOfActivityCta(1, Boolean.valueOf(((t2d) obj).h)));
                ((Function0) obj2).invoke();
                return Unit.a;
            case 5:
                aum aumVar = (aum) obj3;
                qa00 qa00Var = (qa00) obj5;
                Function0 function3 = (Function0) obj2;
                Activity activity = (Activity) obj4;
                foj fojVar = (foj) obj;
                w07 w07Var = aumVar.B;
                e6x e6xVar = w07Var.c;
                Object value2 = e6xVar.getValue();
                pa00 pa00Var = value2 instanceof pa00 ? (pa00) value2 : null;
                if (pa00Var != null) {
                    xib xibVar = (xib) w07Var.f;
                    ta00 ta00Var = pa00Var.a;
                    long j = pa00Var.d;
                    ta00Var.getClass();
                    xibVar.a.b(new ppm(xib.b(ta00Var), xib.c(ta00Var), Long.valueOf(j)));
                }
                e6xVar.m(null, oa00.a);
                pa00 pa00Var2 = (pa00) qa00Var;
                int i = wam.a[pa00Var2.a.ordinal()];
                if (i == 1) {
                    function3.invoke();
                } else {
                    if (i != 2 && i != 3 && i != 4) {
                        k530.a();
                        return null;
                    }
                    shj.X(aumVar, activity, fojVar, pa00Var2.a.getUpsellTrigger());
                }
                return Unit.a;
            case 6:
                ozq ozqVar = (ozq) obj3;
                ((uhl) obj4).setValue("");
                ((uhl) obj2).setValue("");
                ((uhl) obj).setValue(null);
                ozqVar.f(iip.ParkPassportLatitude, "", kzq.Apply);
                ozqVar.f(iip.ParkPassportLongitude, "", kzq.Apply);
                e6x e6xVar2 = ((nip) obj5).e;
                do {
                    value = e6xVar2.getValue();
                } while (!e6xVar2.k(value, kip.a((kip) value, null, null, null, null, 12)));
                return Unit.a;
            case 7:
                Function1 function4 = (Function1) obj3;
                uhl uhlVar = (uhl) obj4;
                uhl uhlVar2 = (uhl) obj2;
                uhl uhlVar3 = (uhl) obj;
                if (((Boolean) ((w5x) obj5).getValue()).booleanValue()) {
                    function4.invoke(new tqs((String) uhlVar.getValue(), (String) uhlVar2.getValue(), (String) uhlVar3.getValue()));
                }
                return Unit.a;
            case 8:
                qtg qtgVar = (qtg) obj3;
                ecf ecfVar = (ecf) obj5;
                v2y v2yVar = (v2y) obj;
                vy2 vy2Var = (vy2) ((v2y) obj4).getValue();
                cr4 cr4Var = qtgVar.d;
                Looper looper = (Looper) ((v2y) obj2).getValue();
                looper.getClass();
                xxg xxgVar = qtgVar.c;
                vqy vqyVar = (vqy) ecfVar.c;
                long jLongValue = (vqyVar == null || (l = vqyVar.b) == null) ? 100L : l.longValue();
                vqy vqyVar2 = (vqy) ecfVar.c;
                return new te3(vy2Var, cr4Var, looper, xxgVar, (zqy) v2yVar.getValue(), jLongValue, (vqyVar2 == null || (num = vqyVar2.f) == null) ? 1000 : num.intValue());
            case 9:
                q3j q3jVar = (q3j) obj3;
                Function0 function5 = (Function0) obj2;
                Function0 function6 = (Function0) obj5;
                uhl uhlVar4 = (uhl) obj4;
                uhl uhlVar5 = (uhl) obj;
                ExoPlayer exoPlayer = q3jVar.a;
                if (((m2b) exoPlayer).w()) {
                    ((m2b) exoPlayer).M(false);
                    uhlVar4.setValue(ugq.a);
                    function5.invoke();
                } else {
                    uhlVar5.setValue(Boolean.FALSE);
                    q3jVar.c();
                    uhlVar4.setValue(tgq.a);
                    function6.invoke();
                }
                return Unit.a;
            default:
                d030 d030Var = (d030) obj5;
                String str = (String) obj4;
                Function1 function7 = (Function1) obj3;
                uhl uhlVar6 = (uhl) obj;
                Integer numG = a3j.G(d030Var, (String) ((uhl) obj2).getValue());
                if (numG == null) {
                    uhlVar6.setValue(str);
                } else if (numG.intValue() == 0) {
                    function7.invoke(zz20.a);
                } else {
                    uhlVar6.setValue(a3j.F(d030Var, numG.intValue() - 1));
                }
                return Unit.a;
        }
    }

    public /* synthetic */ n9e(aum aumVar, qa00 qa00Var, Function0 function0, Activity activity, foj fojVar) {
        this.b = (byte) 5;
        this.c = aumVar;
        this.d = qa00Var;
        this.f = function0;
        this.e = activity;
        this.g = fojVar;
    }

    public /* synthetic */ n9e(aum aumVar, Activity activity, foj fojVar, t2d t2dVar, Function0 function0) {
        this.b = (byte) 4;
        this.c = aumVar;
        this.d = activity;
        this.e = fojVar;
        this.g = t2dVar;
        this.f = function0;
    }

    public /* synthetic */ n9e(d030 d030Var, String str, Function1 function1, uhl uhlVar, uhl uhlVar2) {
        this.b = (byte) 10;
        this.d = d030Var;
        this.e = str;
        this.c = function1;
        this.f = uhlVar;
        this.g = uhlVar2;
    }

    public /* synthetic */ n9e(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.b = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
        this.g = obj5;
    }

    public /* synthetic */ n9e(Function0 function0, nt20 nt20Var, Function0 function1, Function0 function2, Function0 function3) {
        this.b = (byte) 2;
        this.f = function0;
        this.c = nt20Var;
        this.d = function1;
        this.e = function2;
        this.g = function3;
    }

    public /* synthetic */ n9e(Function1 function1, u7e u7eVar, Function0 function0, Function1 function2, pce pceVar) {
        this.b = (byte) 0;
        this.c = function1;
        this.e = u7eVar;
        this.f = function0;
        this.d = function2;
        this.g = pceVar;
    }
}
