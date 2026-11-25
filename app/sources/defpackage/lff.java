package defpackage;

import android.text.TextUtils;
import java.io.File;
import java.lang.reflect.Method;
import java.util.Comparator;
import java.util.Locale;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class lff implements Comparator {
    public final /* synthetic */ byte b;

    public /* synthetic */ lff(byte b) {
        this.b = b;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        int i;
        int i2 = -1;
        switch (this.b) {
            case 0:
                return Double.valueOf(((zff) obj2).e).compareTo(Double.valueOf(((zff) obj).e));
            case 1:
                return ((u5x) obj).d - ((u5x) obj2).d;
            case 2:
                return vsf.a((hrf) obj2).compareTo(vsf.a((hrf) obj));
            case 3:
                return Long.valueOf(((p40) obj).j).compareTo(Long.valueOf(((p40) obj2).j));
            case 4:
                return Long.valueOf(((i40) obj).e).compareTo(Long.valueOf(((i40) obj2).e));
            case 5:
                return Integer.valueOf(((rtg) obj).a()).compareTo(Integer.valueOf(((rtg) obj2).a()));
            case 6:
                return ed5.b(((Method) obj).getName(), ((Method) obj2).getName());
            case 7:
                return ed5.b(((Method) obj).getName(), ((Method) obj2).getName());
            case 8:
                return ed5.b((Double) ((Pair) obj).c, (Double) ((Pair) obj2).c);
            case 9:
                return ed5.b((Double) ((Pair) obj).c, (Double) ((Pair) obj2).c);
            case 10:
                Regex regex = cfh.b;
                Integer numB = a79.b((zt8) obj, (zt8) obj2);
                if (numB != null) {
                    return numB.intValue();
                }
                return 0;
            case 11:
                return Integer.compare(((hhh) obj).a, ((hhh) obj2).a);
            case 12:
                return Integer.valueOf(((bph) obj2).a).compareTo(Integer.valueOf(((bph) obj).a));
            case 13:
                return Integer.valueOf(((j020) obj).getOrder()).compareTo(Integer.valueOf(((j020) obj2).getOrder()));
            case 14:
                String name = ((j020) obj).getName();
                Locale locale = Locale.ROOT;
                String lowerCase = name.toLowerCase(locale);
                lowerCase.getClass();
                String lowerCase2 = ((j020) obj2).getName().toLowerCase(locale);
                lowerCase2.getClass();
                return lowerCase.compareTo(lowerCase2);
            case 15:
                return new wu9(((j020) obj2).d()).compareTo(new wu9(((j020) obj).d()));
            case 16:
                return Long.valueOf(((File) obj2).lastModified()).compareTo(Long.valueOf(((File) obj).lastModified()));
            case 17:
                return ed5.b(((ogs) obj).a, ((ogs) obj2).a);
            case 18:
                wb2 wb2Var = (wb2) obj2;
                String str = wb2Var.b;
                String str2 = wb2Var.b;
                if (Intrinsics.f(str, "https://www.mapbox.com/telemetry/")) {
                    i = -1;
                } else if (Intrinsics.f(str2, "geofencing_url_marker")) {
                    i = -2;
                } else if (Intrinsics.f(str2, "https://www.mapbox.com/legal/privacy#product-privacy-policy/")) {
                    i = -3;
                } else {
                    i = c5q.B(wb2Var) ? -4 : 0;
                }
                Integer numValueOf = Integer.valueOf(i);
                wb2 wb2Var2 = (wb2) obj;
                String str3 = wb2Var2.b;
                String str4 = wb2Var2.b;
                if (!Intrinsics.f(str3, "https://www.mapbox.com/telemetry/")) {
                    if (Intrinsics.f(str4, "geofencing_url_marker")) {
                        i2 = -2;
                    } else if (Intrinsics.f(str4, "https://www.mapbox.com/legal/privacy#product-privacy-policy/")) {
                        i2 = -3;
                    } else {
                        i2 = c5q.B(wb2Var2) ? -4 : 0;
                    }
                }
                return numValueOf.compareTo(Integer.valueOf(i2));
            case 19:
                return ed5.b(((hzc) obj).a(), ((hzc) obj2).a());
            case 20:
                return ed5.b(((uq1) obj).b.b(), ((uq1) obj2).b.b());
            case 21:
                return Integer.valueOf(((zp5) obj).j).compareTo(Integer.valueOf(((zp5) obj2).j));
            case 22:
                a8k a8kVar = (a8k) obj;
                a8k a8kVar2 = (a8k) obj2;
                if (a8kVar.getTrailPhoto() == null || a8kVar2.getTrailPhoto() == null || a8kVar.getTrailPhoto().getMetadata() == null || a8kVar2.getTrailPhoto().getMetadata() == null || TextUtils.isEmpty(a8kVar.getTrailPhoto().getMetadata().getCreatedAt()) || TextUtils.isEmpty(a8kVar2.getTrailPhoto().getMetadata().getCreatedAt())) {
                    return (int) (a8kVar.getLocalId() - a8kVar2.getLocalId());
                }
                long jC = hyg.c(a8kVar.getTrailPhoto().getMetadata().getCreatedAt());
                long jC2 = hyg.c(a8kVar2.getTrailPhoto().getMetadata().getCreatedAt());
                if (jC == jC2) {
                    return 0;
                }
                return jC > jC2 ? -1 : 1;
            case 23:
                return ed5.b(((File) obj).getName(), ((File) obj2).getName());
            case 24:
                Integer num = 0;
                Integer intOrNull = StringsKt.toIntOrNull(((o2l) obj2).b);
                if (intOrNull == null) {
                    intOrNull = num;
                }
                Integer intOrNull2 = StringsKt.toIntOrNull(((o2l) obj).b);
                return intOrNull.compareTo(intOrNull2 != null ? intOrNull2 : 0);
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                return ed5.b(((o2l) obj).a, ((o2l) obj2).a);
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                return Integer.valueOf(((app) obj2).c).compareTo(Integer.valueOf(((app) obj).c));
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                return Boolean.valueOf(((y2u) obj).d).compareTo(Boolean.valueOf(((y2u) obj2).d));
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                return Float.valueOf(((xmm) obj).e.a).compareTo(Float.valueOf(((xmm) obj2).e.a));
            default:
                return Boolean.valueOf(((y2u) obj).d).compareTo(Boolean.valueOf(((y2u) obj2).d));
        }
    }
}
