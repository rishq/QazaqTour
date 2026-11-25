package defpackage;

import com.alltrails.alltrails.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.a;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class kn3 {
    public final n030 a;

    public kn3(n030 n030Var) {
        this.a = n030Var;
    }

    public static slu b(b40 b40Var) {
        Object localPath;
        long jM23constructorimpl = b40.a.m23constructorimpl(b40Var.getRemoteId());
        int photoCount = b40Var.getPhotoCount();
        List<a8k> mapPhotos = b40Var.getMapPhotos();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = mapPhotos.iterator();
        while (true) {
            localPath = null;
            if (!it.hasNext()) {
                break;
            }
            pd00 trailPhoto = ((a8k) it.next()).getTrailPhoto();
            localPath = trailPhoto != null ? trailPhoto.getLocalPath() : null;
            if (localPath != null) {
                arrayList.add(localPath);
            }
        }
        for (Object obj : arrayList) {
            if (!StringsKt.T((String) obj)) {
                localPath = obj;
                break;
            }
        }
        return new slu(photoCount, jM23constructorimpl, (String) localPath);
    }

    public final vei a(b40 b40Var) {
        Double elevationGain;
        Double distanceTotal;
        vei veiVarB = a.b();
        cck mapSummaryStats = b40Var.getMapSummaryStats();
        n030 n030Var = this.a;
        if (mapSummaryStats != null && (distanceTotal = mapSummaryStats.getDistanceTotal()) != null) {
            if (distanceTotal.doubleValue() <= 0.0d) {
                distanceTotal = null;
            }
            if (distanceTotal != null) {
                double dDoubleValue = distanceTotal.doubleValue();
                boolean zIsMetric = n030Var.k().isMetric();
                String strB = ec10.b((zIsMetric ? new xih(n3l.i(dDoubleValue)) : new w3l(n3l.j(dDoubleValue))).getValue());
                strB.getClass();
                apy apyVar = new apy(strB);
                veiVarB.add(zIsMetric ? dpy.e(R.string.distance_kilometers_label, apyVar) : dpy.e(R.string.distance_miles_label, apyVar));
            }
        }
        cck mapSummaryStats2 = b40Var.getMapSummaryStats();
        if (mapSummaryStats2 != null && (elevationGain = mapSummaryStats2.getElevationGain()) != null) {
            Double d = elevationGain.doubleValue() > 0.0d ? elevationGain : null;
            if (d != null) {
                double dDoubleValue2 = d.doubleValue();
                boolean zIsMetric2 = n030Var.k().isMetric();
                String strC = ec10.c((zIsMetric2 ? new n3l(dDoubleValue2) : new lqc(n3l.h(dDoubleValue2))).getValue());
                strC.getClass();
                apy apyVar2 = new apy(strC);
                veiVarB.add(zIsMetric2 ? dpy.e(R.string.distance_meters_label, apyVar2) : dpy.e(R.string.distance_feet_label, apyVar2));
            }
        }
        return a.a(veiVarB);
    }
}
