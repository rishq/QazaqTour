package defpackage;

import android.R;
import android.app.Notification;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.Looper;
import com.alltrails.alltrails.ui.saved.SavedActivity;
import com.alltrails.alltrails.worker.map.MapDownloadException;
import com.alltrails.map.data.service.MapLayerDownloadService;
import com.mapbox.geojson.Point;
import com.mapbox.maps.MapSnapshotOptions;
import com.mapbox.maps.Size;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Pair;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class scn implements bo9 {
    public final ou6 a;
    public final m930 b;
    public final bdj c;
    public final qdf d;
    public final b9n e;
    public final wvh f;
    public final Context g;
    public final ConcurrentHashMap h;
    public final ConcurrentHashMap i;
    public final ConcurrentHashMap j;

    public scn(ou6 ou6Var, m930 m930Var, bdj bdjVar, qdf qdfVar, b9n b9nVar, wvh wvhVar, Context context) {
        bdjVar.getClass();
        b9nVar.getClass();
        wvhVar.getClass();
        this.a = ou6Var;
        this.b = m930Var;
        this.c = bdjVar;
        this.d = qdfVar;
        this.e = b9nVar;
        this.f = wvhVar;
        this.g = context;
        this.h = new ConcurrentHashMap();
        this.i = new ConcurrentHashMap();
        this.j = new ConcurrentHashMap();
    }

    @Override // defpackage.bo9
    public final void a(long j, Integer num, boolean z, Throwable th) {
        d8n d8nVar = (d8n) this.j.get(Long.valueOf(j));
        if (d8nVar != null) {
            wvh wvhVar = this.f;
            if (th != null || num == null) {
                Object obj = wvhVar.get();
                obj.getClass();
                co9.b((co9) obj, j, th, 4);
                return;
            }
            (z ? this.i : this.h).put(Long.valueOf(j), num);
            Pair pairC = c(j);
            int iIntValue = ((Number) pairC.b).intValue();
            int iIntValue2 = ((Number) pairC.c).intValue();
            if (iIntValue == iIntValue2) {
                Object obj2 = wvhVar.get();
                obj2.getClass();
                co9.b((co9) obj2, j, null, 6);
            } else {
                d8nVar.t(iIntValue2, iIntValue);
                Notification notificationC = d8nVar.c();
                notificationC.getClass();
                this.e.b((int) j, notificationC);
            }
        }
    }

    @Override // defpackage.bo9
    public final void b(long j, Throwable th, boolean z) {
        String message = th != null ? th.getMessage() : null;
        StringBuilder sbV = rr4.v("onDownloadTerminated: ", j, ", ", z);
        sbV.append(", ");
        sbV.append(message);
        sbV.append("\n");
        ConcurrentHashMap concurrentHashMap = this.j;
        sbV.append(concurrentHashMap);
        y.a("NotificationsForMapLayerDownloads", sbV.toString());
        d8n d8nVar = (d8n) concurrentHashMap.remove(Long.valueOf(j));
        if (d8nVar == null) {
            if (z) {
                return;
            }
            this.d.e(String.valueOf(j), null, null, "unexpected attempt to cancel notification with no builders", "throwable " + (th != null ? th.getMessage() : null) + " , builders: " + concurrentHashMap, "NotificationsForMapLayerDownloads", null);
            return;
        }
        b9n b9nVar = this.e;
        bdj bdjVar = this.c;
        if (th != null) {
            Long lValueOf = Long.valueOf(j);
            ConcurrentHashMap concurrentHashMap2 = this.h;
            if (concurrentHashMap2.containsKey(lValueOf)) {
                Pair pairC = c(j);
                int iIntValue = ((Number) pairC.b).intValue();
                int iIntValue2 = ((Number) pairC.c).intValue();
                concurrentHashMap2.remove(Long.valueOf(j));
                this.i.remove(Long.valueOf(j));
                bdjVar.b(j, th, iIntValue / iIntValue2);
            }
            d8nVar.d();
            m930 m930Var = this.b;
            d8nVar.n(((b9n) m930Var.e).c());
            d8nVar.g("err");
            d8nVar.s(1);
            d8nVar.t(0, 0);
            d8nVar.v(R.drawable.stat_notify_error);
            Context context = (Context) m930Var.b;
            String string = context.getString(com.alltrails.alltrails.R.string.retry);
            int i = (int) j;
            Intent intent = new Intent(context, (Class<?>) MapLayerDownloadService.class);
            intent.putExtra("RETRY_DOWNLOAD_ID", j);
            Unit unit = Unit.a;
            d8nVar.a(R.drawable.stat_notify_sync, PendingIntent.getForegroundService(context, i, intent, 67108864), string);
            d8nVar.w(xm9.Error.getSortKey());
            concurrentHashMap.put(Long.valueOf(j), d8nVar);
            Notification notificationC = d8nVar.c();
            notificationC.getClass();
            b9nVar.b(i, notificationC);
        } else if (z) {
            Pair pairC2 = c(j);
            bdjVar.b(j, MapDownloadException.MapboxDownloadCancelled.c, ((Number) pairC2.b).intValue() / ((Number) pairC2.c).intValue());
            b9nVar.d((int) j);
        } else {
            bdjVar.a(j);
            b9nVar.d((int) j);
        }
        Context context2 = this.g;
        context2.startForegroundService(new Intent(context2, (Class<?>) MapLayerDownloadService.class));
    }

    public final Pair c(long j) {
        Integer num = (Integer) this.i.get(Long.valueOf(j));
        Integer num2 = (Integer) this.h.get(Long.valueOf(j));
        int iIntValue = num2 != null ? num2.intValue() : 0;
        if (num != null) {
            iIntValue += num.intValue();
        }
        return new Pair(Integer.valueOf(iIntValue), Integer.valueOf(num == null ? 100 : 200));
    }

    public final void d(s0k s0kVar, String str, String str2, Point point, t3x t3xVar, ol0 ol0Var, cx0 cx0Var) {
        m930 m930Var = this.b;
        b9n b9nVar = (b9n) m930Var.e;
        s0kVar.getClass();
        str2.getClass();
        t3xVar.getClass();
        ol0Var.getClass();
        long jH = s0kVar.h();
        StringBuilder sb = new StringBuilder("startBuildingNotification id: ");
        sb.append(jH);
        sb.append(", builders: ");
        ConcurrentHashMap concurrentHashMap = this.j;
        sb.append(concurrentHashMap);
        y.a("NotificationsForMapLayerDownloads", sb.toString());
        bdj.c(this.c, s0kVar, null, ol0Var, cx0Var, 2);
        y.a("NotificationsForMapLayerDownloads", "startBuildingNotification mld: " + s0kVar);
        y.a("NotificationsForMapLayerDownloads", "startBuildingNotification eligibility: " + t3xVar);
        Long lValueOf = Long.valueOf(jH);
        ConcurrentHashMap concurrentHashMap2 = this.h;
        if (concurrentHashMap2.containsKey(lValueOf)) {
            y.c("NotificationsForMapLayerDownloads", "already downloading " + s0kVar, true);
            String string = concurrentHashMap.toString();
            string.getClass();
            this.d.d(s0kVar, "unexpected start already has download in progress", string, "NotificationsForMapLayerDownloads", null);
            return;
        }
        d8n d8nVar = (d8n) concurrentHashMap.get(Long.valueOf(jH));
        if (d8nVar != null) {
            Long lValueOf2 = Long.valueOf(jH);
            d8nVar.d();
            d8nVar.n(b9nVar.c());
            d8nVar.g("progress");
            d8nVar.s(0);
            d8nVar.v(R.drawable.stat_sys_download);
            concurrentHashMap.put(lValueOf2, d8nVar);
        } else {
            Long lValueOf3 = Long.valueOf(jH);
            String strG = s0kVar.g();
            String strA = this.e.a();
            strG.getClass();
            Context context = (Context) m930Var.b;
            d8n d8nVar2 = new d8n(context, strA);
            d8nVar2.k(context.getString(com.alltrails.alltrails.R.string.downloader_notification_control_static_application_label, str));
            d8nVar2.j(bty.b(((aue) m930Var.d).a, strG));
            d8nVar2.n(b9nVar.c());
            d8nVar2.g("progress");
            d8nVar2.v(R.drawable.stat_sys_download);
            d8nVar2.r();
            un8 un8Var = (un8) m930Var.c;
            int i = SavedActivity.y1;
            PendingIntent activity = PendingIntent.getActivity(context, 0, sju.h(context, (u8h) un8Var.c, new itl(qnl.DownloadedMaps)), 201326592);
            activity.getClass();
            d8nVar2.i(activity);
            d8nVar2.q();
            d8nVar2.f(false);
            d8nVar2.m(1);
            d8nVar2.w(xm9.InProgress.getSortKey());
            concurrentHashMap.put(lValueOf3, d8nVar2);
            uk8 uk8Var = new uk8(this, jH, (byte) 1);
            ou6 ou6Var = this.a;
            new Handler(Looper.getMainLooper()).post(new y83(ou6Var, new MapSnapshotOptions.Builder().size(new Size(ou6Var.c, ou6Var.b)).pixelRatio(1.0f).build(), str2, point, uk8Var, (byte) 2));
        }
        Context context2 = this.g;
        context2.startForegroundService(new Intent(context2, (Class<?>) MapLayerDownloadService.class));
        Integer numB = t3xVar.b();
        if (numB != null) {
            concurrentHashMap2.put(Long.valueOf(jH), Integer.valueOf(numB.intValue()));
        }
        Integer numA = t3xVar.a();
        if (numA != null) {
            this.i.put(Long.valueOf(jH), Integer.valueOf(numA.intValue()));
        }
    }
}
