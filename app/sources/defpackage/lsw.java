package defpackage;

import android.view.View;
import com.qazaqtour.infra.plus.upsell.domain.UpsellTrigger;
import java.io.File;
import java.util.Comparator;
import java.util.Locale;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class lsw implements Comparator {
    public final /* synthetic */ byte b;

    public /* synthetic */ lsw(byte b) {
        this.b = b;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.b) {
            case 0:
                return ed5.b((Long) ((Pair) obj).c, (Long) ((Pair) obj2).c);
            case 1:
                return ed5.b(((ebx) obj).d, ((ebx) obj2).d);
            case 2:
                return ed5.b(((File) obj).getName(), ((File) obj2).getName());
            case 3:
                return Integer.valueOf(((k0x) obj2).f).compareTo(Integer.valueOf(((k0x) obj).f));
            case 4:
                return Float.valueOf(((qux) obj2).c.a).compareTo(Float.valueOf(((qux) obj).c.a));
            case 5:
                return Float.valueOf(((tux) obj2).b).compareTo(Float.valueOf(((tux) obj).b));
            case 6:
                return ed5.b(((o5y) obj).a, ((o5y) obj2).a);
            case 7:
                return ed5.b(((q5y) obj).a, ((q5y) obj2).a);
            case 8:
                return ((View) obj).getTop() - ((View) obj2).getTop();
            case 9:
                return ed5.b(((g70) obj).a(), ((g70) obj2).a());
            case 10:
                return Long.valueOf(((ovy) obj).b).compareTo(Long.valueOf(((ovy) obj2).b));
            case 11:
                return Double.valueOf(((avm) obj).c).compareTo(Double.valueOf(((avm) obj2).c));
            case 12:
                return Integer.valueOf(((fb8) obj).b).compareTo(Integer.valueOf(((fb8) obj2).b));
            case 13:
                return Integer.valueOf(((eb8) obj).c).compareTo(Integer.valueOf(((eb8) obj2).c));
            case 14:
                return Integer.valueOf(((rl00) obj).a).compareTo(Integer.valueOf(((rl00) obj2).a));
            case 15:
                return Double.valueOf(((wd10) obj).b).compareTo(Double.valueOf(((wd10) obj2).b));
            case 16:
                return ed5.b(((UpsellTrigger.Generic) obj).name(), ((UpsellTrigger.Generic) obj2).name());
            case 17:
                return ed5.b(((UpsellTrigger.Behavioral) obj).name(), ((UpsellTrigger.Behavioral) obj2).name());
            case 18:
                return ed5.b(((UpsellTrigger.Feature.Paywall) obj).name(), ((UpsellTrigger.Feature.Paywall) obj2).name());
            case 19:
                return Boolean.valueOf(d8j.M((c220) obj2)).compareTo(Boolean.valueOf(d8j.M((c220) obj)));
            case 20:
                String strF6 = b020.F6((c220) obj);
                Locale locale = Locale.ROOT;
                String lowerCase = strF6.toLowerCase(locale);
                lowerCase.getClass();
                String lowerCase2 = b020.F6((c220) obj2).toLowerCase(locale);
                lowerCase2.getClass();
                return lowerCase.compareTo(lowerCase2);
            case 21:
                return new wu9(b020.H6((c220) obj2)).compareTo(new wu9(b020.H6((c220) obj)));
            case 22:
                return ed5.b(((pd00) obj2).getMetadata().getCreatedAt(), ((pd00) obj).getMetadata().getCreatedAt());
            case 23:
                return ((am20) obj).b - ((am20) obj2).b;
            case 24:
                return Integer.valueOf(((zq20) obj).getOrder()).compareTo(Integer.valueOf(((zq20) obj2).getOrder()));
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                return Integer.valueOf(((eu20) obj).m).compareTo(Integer.valueOf(((eu20) obj2).m));
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                return Boolean.valueOf(((it20) obj).e).compareTo(Boolean.valueOf(((it20) obj2).e));
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                return Integer.valueOf(((rnh) obj).a).compareTo(Integer.valueOf(((rnh) obj2).a));
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                return ed5.b(((ve30) obj).a, ((ve30) obj2).a);
            default:
                return Float.valueOf(((View) obj).getZ()).compareTo(Float.valueOf(((View) obj2).getZ()));
        }
    }
}
