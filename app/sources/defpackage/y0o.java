package defpackage;

import android.os.Message;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class y0o implements Comparator {
    public final /* synthetic */ byte b;

    public /* synthetic */ y0o(byte b) {
        this.b = b;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        y2v y2vVar;
        y2v y2vVar2;
        switch (this.b) {
            case 0:
                return Long.valueOf(((pik) obj2).c).compareTo(Long.valueOf(((pik) obj).c));
            case 1:
                return Integer.valueOf(((yho) obj).b()).compareTo(Integer.valueOf(((yho) obj2).b()));
            case 2:
                return Integer.valueOf(((k0x) obj2).f).compareTo(Integer.valueOf(((k0x) obj).f));
            case 3:
                return ((vxp) obj).a.compareTo((Object) ((vxp) obj2).a);
            case 4:
                return ed5.b(((h0q) obj).a, ((h0q) obj2).a);
            case 5:
                return Double.valueOf(((joq) obj2).e).compareTo(Double.valueOf(((joq) obj).e));
            case 6:
                lpq lpqVar = ((ilq) obj2).h;
                Double dValueOf = Double.valueOf(lpqVar != null ? lpqVar.a : Double.MIN_VALUE);
                lpq lpqVar2 = ((ilq) obj).h;
                return dValueOf.compareTo(Double.valueOf(lpqVar2 != null ? lpqVar2.a : Double.MIN_VALUE));
            case 7:
                return Double.valueOf(((krq) obj).b).compareTo(Double.valueOf(((krq) obj2).b));
            case 8:
                return Integer.valueOf(((Number) ((Pair) obj).b).intValue()).compareTo(Integer.valueOf(((Number) ((Pair) obj2).b).intValue()));
            case 9:
                return ((nqp) obj2).b() - ((nqp) obj).b();
            case 10:
                List list = k4t.n;
                return Integer.valueOf(list.indexOf(((qo5) obj).a)).compareTo(Integer.valueOf(list.indexOf(((qo5) obj2).a)));
            case 11:
                return ed5.b(((snp) obj2).getUid(), ((snp) obj).getUid());
            case 12:
                qnp qnpVar = (qnp) ((Pair) obj).c;
                snp.a.getClass();
                return Integer.valueOf(onp.b(qnpVar)).compareTo(Integer.valueOf(onp.b((qnp) ((Pair) obj2).c)));
            case 13:
                return Integer.valueOf(((ira) obj).d).compareTo(Integer.valueOf(((ira) obj2).d));
            case 14:
                return Integer.valueOf(((ira) obj).d).compareTo(Integer.valueOf(((ira) obj2).d));
            case 15:
                return Double.valueOf(((q9q) obj).a).compareTo(Double.valueOf(((q9q) obj2).a));
            case 16:
                return Boolean.valueOf(((h020) obj2).h()).compareTo(Boolean.valueOf(((h020) obj).h()));
            case 17:
                return Long.valueOf(((l22) obj2).a.a).compareTo(Long.valueOf(((l22) obj).a.a));
            case 18:
                String strB = ((klu) obj).b();
                Locale locale = Locale.ROOT;
                String lowerCase = strB.toLowerCase(locale);
                lowerCase.getClass();
                String lowerCase2 = ((klu) obj2).b().toLowerCase(locale);
                lowerCase2.getClass();
                return ed5.b(lowerCase, lowerCase2);
            case 19:
                Long lA = ((klu) obj2).a();
                Long lValueOf = Long.valueOf(lA != null ? lA.longValue() : Long.MIN_VALUE);
                Long lA2 = ((klu) obj).a();
                return lValueOf.compareTo(Long.valueOf(lA2 != null ? lA2.longValue() : Long.MIN_VALUE));
            case 20:
                Long lA3 = ((klu) obj2).a();
                Long lValueOf2 = Long.valueOf(lA3 != null ? lA3.longValue() : Long.MIN_VALUE);
                Long lA4 = ((klu) obj).a();
                return lValueOf2.compareTo(Long.valueOf(lA4 != null ? lA4.longValue() : Long.MIN_VALUE));
            case 21:
                return ((e60) obj).a.b.compareTo(((e60) obj2).a.b);
            case 22:
                return new wu9(((e60) obj2).a.e).compareTo(new wu9(((e60) obj).a.e));
            case 23:
                return ed5.b((Integer) ((Map.Entry) obj).getKey(), (Integer) ((Map.Entry) obj2).getKey());
            case 24:
                return ed5.b((Integer) ((Map.Entry) obj).getKey(), (Integer) ((Map.Entry) obj2).getKey());
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                qou qouVar = ((vou) obj).a;
                if (qouVar != null) {
                    if ((qouVar instanceof oou) || (qouVar instanceof jou) || (qouVar instanceof lou) || (qouVar instanceof mou)) {
                        y2vVar = y2v.Trail;
                    } else if (qouVar instanceof pou) {
                        y2vVar = y2v.List;
                    } else if (qouVar instanceof nou) {
                        y2vVar = y2v.Park;
                    } else if (qouVar instanceof kou) {
                        y2vVar = y2v.Area;
                    }
                    qou qouVar2 = ((vou) obj2).a;
                    if (qouVar2 != null) {
                        if ((qouVar2 instanceof oou) || (qouVar2 instanceof jou) || (qouVar2 instanceof lou) || (qouVar2 instanceof mou)) {
                            y2vVar2 = y2v.Trail;
                        } else if (qouVar2 instanceof pou) {
                            y2vVar2 = y2v.List;
                        } else if (qouVar2 instanceof nou) {
                            y2vVar2 = y2v.Park;
                        } else if (qouVar2 instanceof kou) {
                            y2vVar2 = y2v.Area;
                        }
                        return ed5.b(y2vVar, y2vVar2);
                    }
                }
                k530.a();
                return 0;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                xty xtyVar = ((vou) obj2).b;
                wu9 wu9Var = xtyVar != null ? new wu9(xtyVar.a) : null;
                xty xtyVar2 = ((vou) obj).b;
                return ed5.b(wu9Var, xtyVar2 != null ? new wu9(xtyVar2.a) : null);
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                return Long.valueOf(((Message) obj).getWhen()).compareTo(Long.valueOf(((Message) obj2).getWhen()));
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                String str = ((a5w) obj).a;
                Locale locale2 = Locale.ROOT;
                String lowerCase3 = str.toLowerCase(locale2);
                lowerCase3.getClass();
                String lowerCase4 = ((a5w) obj2).a.toLowerCase(locale2);
                lowerCase4.getClass();
                return lowerCase3.compareTo(lowerCase4);
            default:
                return Integer.valueOf(((c8v) obj).a.getOrder$infra_ui_denali()).compareTo(Integer.valueOf(((c8v) obj2).a.getOrder$infra_ui_denali()));
        }
    }
}
