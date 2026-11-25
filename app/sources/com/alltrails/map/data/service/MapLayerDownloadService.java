package com.alltrails.map.data.service;

import android.app.Notification;
import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.net.ConnectivityManager;
import android.os.IBinder;
import com.alltrails.alltrails.R;
import defpackage.b9n;
import defpackage.d6e;
import defpackage.d8n;
import defpackage.eud;
import defpackage.ln1;
import defpackage.luv;
import defpackage.m930;
import defpackage.ofy;
import defpackage.pfj;
import defpackage.scn;
import defpackage.swi;
import defpackage.tfj;
import defpackage.ut3;
import defpackage.xm9;
import defpackage.yg8;
import defpackage.zdk;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class MapLayerDownloadService extends Service {
    public scn b;
    public zdk c;
    public ConnectivityManager d;
    public ofy e;

    public final ofy a() {
        ofy ofyVar = this.e;
        if (ofyVar != null) {
            return ofyVar;
        }
        Intrinsics.l("telemetry");
        throw null;
    }

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        return null;
    }

    @Override // android.app.Service
    public final void onCreate() {
        ut3.x0(this);
        super.onCreate();
    }

    @Override // android.app.Service
    public final void onDestroy() {
        tfj.i(a().a(), "MapLayerDownloadService", d6e.h(hashCode(), "onDestroy (", ")"), null, 12);
        super.onDestroy();
    }

    @Override // android.app.Service, android.content.ComponentCallbacks
    public final void onLowMemory() {
        tfj.i(a().a(), "MapLayerDownloadService", "onLowMemory", null, 12);
        super.onLowMemory();
    }

    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i, int i2) {
        Object next;
        eud eudVar;
        tfj.i(a().a(), "MapLayerDownloadService", "onStartCommand\nintent: " + intent + "\nflags: " + i + ", startId: " + i2, null, 12);
        scn scnVar = this.b;
        if (scnVar == null) {
            Intrinsics.l("notificationsForMapLayerDownloads");
            throw null;
        }
        Set setEntrySet = scnVar.j.entrySet();
        setEntrySet.getClass();
        Iterator it = setEntrySet.iterator();
        if (it.hasNext()) {
            next = it.next();
            if (it.hasNext()) {
                Long l = (Long) ((Map.Entry) next).getKey();
                do {
                    Object next2 = it.next();
                    Long l2 = (Long) ((Map.Entry) next2).getKey();
                    if (l.compareTo(l2) < 0) {
                        next = next2;
                        l = l2;
                    }
                } while (it.hasNext());
            }
        } else {
            next = null;
        }
        Map.Entry entry = (Map.Entry) next;
        if (entry != null) {
            int iLongValue = (int) ((Number) entry.getKey()).longValue();
            Notification notificationC = ((d8n) entry.getValue()).c();
            notificationC.getClass();
            eudVar = new eud(iLongValue, notificationC, false);
        } else {
            m930 m930Var = scnVar.b;
            String strA = scnVar.e.a();
            Context context = (Context) m930Var.b;
            d8n d8nVar = new d8n(context, strA);
            d8nVar.k(context.getString(R.string.download_group_notification_title));
            d8nVar.n(((b9n) m930Var.e).c());
            d8nVar.g("progress");
            d8nVar.v(android.R.drawable.stat_sys_download);
            d8nVar.r();
            d8nVar.q();
            d8nVar.u();
            d8nVar.m(2);
            d8nVar.w(xm9.InProgress.getSortKey());
            Notification notificationC2 = d8nVar.c();
            notificationC2.getClass();
            eudVar = new eud(-1, notificationC2, true);
        }
        startForeground(eudVar.a(), eudVar.b());
        tfj.i(a().a(), "MapLayerDownloadService", "startForeground returned id=" + eudVar.a() + " placeholder=" + eudVar.c(), null, 12);
        long longExtra = intent != null ? intent.getLongExtra("RETRY_DOWNLOAD_ID", -1L) : -1L;
        if (longExtra == -1) {
            if (eudVar.c()) {
                swi.M(this);
                stopSelf();
            }
            return 2;
        }
        tfj.i(a().a(), "MapLayerDownloadService", d6e.i(longExtra, "received restart request for "), null, 12);
        ConnectivityManager connectivityManager = this.d;
        if (connectivityManager == null) {
            Intrinsics.l("connectivityManager");
            throw null;
        }
        if (!yg8.J(connectivityManager)) {
            tfj.k(a().a(), "MapLayerDownloadService", "ignoring retry request received while offline", null, null, null, 28);
            Unit unit = Unit.a;
            return 2;
        }
        zdk zdkVar = this.c;
        if (zdkVar != null) {
            ln1.C0(zdkVar.p(longExtra), "MapLayerDownloadService", null, 4);
            return 2;
        }
        Intrinsics.l("restartMapLayerDownload");
        throw null;
    }

    public final void onTimeout(int i, int i2) {
        tfj.h(a().a(), "MapLayerDownloadService", "onTimeout - stopping download service to prevent crash", null, null, luv.b(pfj.a), 12);
        stopSelf();
        super.onTimeout(i, i2);
    }
}
