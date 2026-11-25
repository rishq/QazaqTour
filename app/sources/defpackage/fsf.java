package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class fsf implements Function0 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Function1 c;

    public /* synthetic */ fsf(Function1 function1, byte b) {
        this.b = b;
        this.c = function1;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.b;
        ovi oviVar = ovi.b;
        dt1 dt1Var = dt1.a;
        Function1 function1 = this.c;
        switch (b) {
            case 0:
                function1.invoke(bsf.a);
                break;
            case 1:
                function1.invoke(urf.a);
                break;
            case 2:
                function1.invoke(dsf.a);
                break;
            case 3:
                function1.invoke(ct1.a);
                break;
            case 4:
                function1.invoke(dt1Var);
                break;
            case 5:
                function1.invoke(ft1.a);
                break;
            case 6:
                function1.invoke(xs1.a);
                break;
            case 7:
                function1.invoke(dt1Var);
                break;
            case 8:
                function1.invoke(dt1Var);
                break;
            case 9:
                function1.invoke(ht1.a);
                break;
            case 10:
                function1.invoke(vki.a);
                break;
            case 11:
                function1.invoke(ewi.b);
                break;
            case 12:
                function1.invoke(zvi.b);
                break;
            case 13:
                function1.invoke(bwi.b);
                break;
            case 14:
                function1.invoke(oviVar);
                break;
            case 15:
                function1.invoke(oviVar);
                break;
            case 16:
                function1.invoke(dwi.b);
                break;
            case 17:
                function1.invoke(awi.b);
                break;
            case 18:
                function1.invoke(qtk.a);
                break;
            case 19:
                function1.invoke(ptk.a);
                break;
            case 20:
                function1.invoke(lf2.b);
                break;
            case 21:
                function1.invoke(new lsz(hsz.b));
                break;
            case 22:
                function1.invoke(frz.a);
                break;
            case 23:
                function1.invoke(ndk.a);
                break;
            case 24:
                function1.invoke(pdk.a);
                break;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                function1.invoke(rdk.a);
                break;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                function1.invoke(sdk.a);
                break;
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                function1.invoke(qdk.a);
                break;
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                function1.invoke(tdk.a);
                break;
            default:
                function1.invoke(odk.a);
                break;
        }
        return Unit.a;
    }
}
