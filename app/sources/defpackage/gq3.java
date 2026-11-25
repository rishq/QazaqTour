package defpackage;

import com.qazaqtour.qazaqtour.ui.user.CalorieInfoFragment;
import io.ktor.http.cio.CIOHeaders;
import io.ktor.util.CaseInsensitiveMap;
import io.ktor.util.CaseInsensitiveString;
import java.text.DateFormat;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class gq3 implements Function1 {
    public final /* synthetic */ byte b;

    public /* synthetic */ gq3(byte b) {
        this.b = b;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.b) {
            case 0:
                miv mivVar = (miv) obj;
                mivVar.getClass();
                jiv.p(mivVar, 0.0f);
                return Unit.a;
            case 1:
                miv mivVar2 = (miv) obj;
                mivVar2.getClass();
                jiv.o(mivVar2);
                return Unit.a;
            case 2:
                miv mivVar3 = (miv) obj;
                mivVar3.getClass();
                jiv.p(mivVar3, 1.0f);
                return Unit.a;
            case 3:
                rdt rdtVar = (rdt) obj;
                rdtVar.getClass();
                rdtVar.g(1);
                return Unit.a;
            case 4:
                return CIOHeaders.getAll$lambda$2((CharSequence) obj);
            case 5:
                int iIntValue = ((Integer) obj).intValue();
                DateFormat dateFormat = CalorieInfoFragment.q;
                return rr4.h(iIntValue, " kg");
            case 6:
                wq10 wq10Var = (wq10) obj;
                DateFormat dateFormat2 = CalorieInfoFragment.q;
                wq10Var.getClass();
                return wq10Var;
            case 7:
                double dDoubleValue = ((Double) obj).doubleValue();
                DateFormat dateFormat3 = CalorieInfoFragment.q;
                return Double.valueOf(dDoubleValue / 2.2d);
            case 8:
                double dDoubleValue2 = ((Double) obj).doubleValue();
                DateFormat dateFormat4 = CalorieInfoFragment.q;
                return Double.valueOf(dDoubleValue2 * 2.2d);
            case 9:
                int iIntValue2 = ((Integer) obj).intValue();
                DateFormat dateFormat5 = CalorieInfoFragment.q;
                return rr4.h(iIntValue2, " lbs");
            case 10:
                Double d = (Double) obj;
                d.doubleValue();
                DateFormat dateFormat6 = CalorieInfoFragment.q;
                return d;
            case 11:
                int iIntValue3 = ((Integer) obj).intValue();
                DateFormat dateFormat7 = CalorieInfoFragment.q;
                return rr4.h(iIntValue3, " cm");
            case 12:
                double dDoubleValue3 = ((Double) obj).doubleValue();
                DateFormat dateFormat8 = CalorieInfoFragment.q;
                return Double.valueOf(dDoubleValue3 * 2.54d);
            case 13:
                double dDoubleValue4 = ((Double) obj).doubleValue();
                DateFormat dateFormat9 = CalorieInfoFragment.q;
                return Double.valueOf(dDoubleValue4 / 2.54d);
            case 14:
                int iIntValue4 = ((Integer) obj).intValue();
                DateFormat dateFormat10 = CalorieInfoFragment.q;
                return (iIntValue4 / 12) + "' " + (iIntValue4 % 12) + "\"";
            case 15:
                return Unit.a;
            case 16:
                rdt rdtVar2 = (rdt) obj;
                rdtVar2.getClass();
                rdtVar2.g(1);
                return Unit.a;
            case 17:
                qlg qlgVar = (qlg) obj;
                qlgVar.getClass();
                return qlgVar.getClass().getSimpleName();
            case 18:
                ((Integer) obj).getClass();
                return Unit.a;
            case 19:
                return CaseInsensitiveMap._get_entries_$lambda$3((Map.Entry) obj);
            case 20:
                return CaseInsensitiveMap._get_entries_$lambda$4((Map.Entry) obj);
            case 21:
                return CaseInsensitiveMap._get_keys_$lambda$1((CaseInsensitiveString) obj);
            case 22:
                return CaseInsensitiveMap._get_keys_$lambda$2((String) obj);
            case 23:
                miv mivVar4 = (miv) obj;
                mivVar4.getClass();
                jiv.o(mivVar4);
                return Unit.a;
            case 24:
                k3w k3wVar = (k3w) obj;
                k3wVar.getClass();
                return k3w.b(k3wVar, false, null, w2w.Copied, 191);
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                k3w k3wVar2 = (k3w) obj;
                k3wVar2.getClass();
                return k3w.b(k3wVar2, false, null, w2w.ShareError, 175);
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                k3w k3wVar3 = (k3w) obj;
                k3wVar3.getClass();
                return k3w.b(k3wVar3, false, null, w2w.Saved, 175);
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                k3w k3wVar4 = (k3w) obj;
                k3wVar4.getClass();
                return k3w.b(k3wVar4, false, null, null, 239);
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                k3w k3wVar5 = (k3w) obj;
                k3wVar5.getClass();
                return k3w.b(k3wVar5, false, null, w2w.AssetCopied, 175);
            default:
                ((Integer) obj).getClass();
                return Unit.a;
        }
    }
}
