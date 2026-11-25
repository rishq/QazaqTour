package defpackage;

import android.content.Context;
import android.os.Build;
import java.time.Instant;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class fn3 implements c060 {
    public final Context b;

    public /* synthetic */ fn3(Context context) {
        this.b = context;
    }

    public static boolean c(a8k a8kVar, long j, int i) {
        pd00 trailPhoto;
        if (j == 0 && i == 0) {
            return true;
        }
        return (j == 0 || (trailPhoto = a8kVar.getTrailPhoto()) == null || j != trailPhoto.getRemoteId()) ? false : true;
    }

    public Set a(List list, long j) {
        qt ntVar;
        Instant instant;
        list.getClass();
        List list2 = list;
        ArrayList arrayList = new ArrayList(jz4.q(10, list2));
        int i = 0;
        for (Object obj : list2) {
            int i2 = i + 1;
            if (i < 0) {
                iz4.p();
                throw null;
            }
            arrayList.add(new Pair(Integer.valueOf(i), (a8k) obj));
            i = i2;
        }
        List<Pair> listB0 = CollectionsKt.B0(arrayList, new fsw(this, j));
        ArrayList arrayList2 = new ArrayList();
        for (Pair pair : listB0) {
            int iIntValue = ((Number) pair.b).intValue();
            a8k a8kVar = (a8k) pair.c;
            pd00 trailPhoto = a8kVar.getTrailPhoto();
            String localPath = trailPhoto != null ? trailPhoto.getLocalPath() : null;
            boolean zC = c(a8kVar, j, iIntValue);
            String strC = obq.c(a8kVar.getTrailPhoto(), this.b);
            if (strC != null) {
                String createdDate = a8kVar.getCreatedDate();
                if (createdDate != null) {
                    try {
                        instant = (Instant) DateTimeFormatter.ISO_DATE_TIME.parse(createdDate, new vty((byte) 2));
                    } catch (DateTimeParseException e) {
                        y.b("TimeUtil", "Error parsing date/time ".concat(createdDate), e);
                        instant = null;
                    }
                } else {
                    instant = null;
                }
                pd00 trailPhoto2 = a8kVar.getTrailPhoto();
                ntVar = new ot(trailPhoto2 != null ? trailPhoto2.getRemoteId() : 0L, instant != null ? instant.toEpochMilli() : 0L, strC, true, zC);
            } else {
                ntVar = null;
            }
            if (ntVar == null && localPath != null && localPath.length() != 0) {
                ntVar = new nt(Long.valueOf(a8kVar.getLocalId()), localPath, true, zC);
            }
            if (ntVar != null) {
                arrayList2.add(ntVar);
            }
        }
        return CollectionsKt.Q0(arrayList2);
    }

    @Override // defpackage.c060
    /* JADX INFO: renamed from: b */
    public Object mo550b() {
        return o670.c(this.b);
    }

    public lpi d(boolean z) {
        y6z y6zVar;
        try {
            lxe lxeVar = new lxe(z);
            Context context = this.b;
            vo voVar = vo.a;
            int i = Build.VERSION.SDK_INT;
            if ((i >= 30 ? voVar.a() : 0) >= 5) {
                y6zVar = new y6z(context, (byte) 1);
            } else {
                y6zVar = (i >= 30 ? voVar.a() : 0) == 4 ? new y6z(context, (byte) 0) : null;
            }
            z6z z6zVar = y6zVar != null ? new z6z(y6zVar) : null;
            return z6zVar != null ? z6zVar.a(lxeVar) : ha50.d(new IllegalStateException());
        } catch (Exception e) {
            return ha50.d(e);
        }
    }
}
