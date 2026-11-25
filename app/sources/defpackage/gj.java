package defpackage;

import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import com.google.android.gms.internal.ads.zzgwz;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class gj implements hu5, c660, or50 {
    public boolean b;
    public Object c;

    public gj(hz0 hz0Var) {
        hz0Var.getClass();
        this.c = hz0Var;
    }

    @Override // defpackage.hu5
    public void Q() {
        Intent intent = new Intent("android.settings.APP_NOTIFICATION_SETTINGS");
        dsm dsmVar = (dsm) this.c;
        intent.putExtra("android.provider.extra.APP_PACKAGE", dsmVar.a.requireContext().getPackageName());
        dsmVar.a.startActivity(intent);
        dsmVar.h.B6(new mzl(spm.NOTIFICATION_PERMISSION_DENIED));
    }

    @Override // defpackage.or50
    public Object a(Object obj) {
        long j;
        tnt tntVar = (tnt) this.c;
        SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) obj;
        if (this.b) {
            ((Context) tntVar.c).deleteDatabase("OfflineUpload.db");
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Cursor cursorQuery = sQLiteDatabase.query("offline_signal_contents", new String[]{"serialized_proto_data"}, null, null, null, null, null);
        while (cursorQuery.moveToNext()) {
            try {
                arrayList.add(s840.P(cursorQuery.getBlob(cursorQuery.getColumnIndexOrThrow("serialized_proto_data"))));
            } catch (zzgwz e) {
                zvz.T("Unable to deserialize proto from offline signals database:");
                zvz.T(e.getMessage());
            }
        }
        cursorQuery.close();
        Context context = (Context) tntVar.c;
        t840 t840VarH = v840.H();
        String packageName = context.getPackageName();
        t840VarH.d();
        ((v840) t840VarH.c).E(packageName);
        String str = Build.MODEL;
        t840VarH.d();
        ((v840) t840VarH.c).G();
        int iA = ze50.a(sQLiteDatabase, 0);
        t840VarH.d();
        ((v840) t840VarH.c).z(iA);
        t840VarH.d();
        ((v840) t840VarH.c).D(arrayList);
        int iA2 = ze50.a(sQLiteDatabase, 1);
        t840VarH.d();
        ((v840) t840VarH.c).B(iA2);
        int iA3 = ze50.a(sQLiteDatabase, 3);
        t840VarH.d();
        ((v840) t840VarH.c).F(iA3);
        g470.A.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        t840VarH.d();
        ((v840) t840VarH.c).C(jCurrentTimeMillis);
        Cursor cursorC = ze50.c(sQLiteDatabase, 2);
        if (cursorC.getCount() > 0) {
            cursorC.moveToNext();
            j = cursorC.getLong(cursorC.getColumnIndexOrThrow("value"));
        } else {
            j = 0;
        }
        cursorC.close();
        t840VarH.d();
        ((v840) t840VarH.c).A(j);
        v840 v840Var = (v840) t840VarH.c();
        int size = arrayList.size();
        long jM = 0;
        for (int i = 0; i < size; i++) {
            s840 s840Var = (s840) arrayList.get(i);
            if (s840Var.N() == ia40.ENUM_TRUE && s840Var.M() > jM) {
                jM = s840Var.M();
            }
        }
        if (jM != 0) {
            ContentValues contentValues = new ContentValues();
            contentValues.put("value", Long.valueOf(jM));
            sQLiteDatabase.update("offline_signal_statistics", contentValues, "statistic_name = 'last_successful_request_time'", null);
        }
        i840 i840Var = (i840) tntVar.b;
        synchronized (i840Var) {
            if (i840Var.c) {
                try {
                    ja40 ja40Var = i840Var.b;
                    ja40Var.d();
                    ((ka40) ja40Var.c).C(v840Var);
                } catch (NullPointerException e2) {
                    g470.A.g.h("AdMobClearcutLogger.modify", e2);
                }
            }
        }
        VersionInfoParcel versionInfoParcel = (VersionInfoParcel) tntVar.d;
        b940 b940VarC = c940.C();
        int i2 = versionInfoParcel.c;
        b940VarC.d();
        ((c940) b940VarC.c).z(i2);
        int i3 = ((VersionInfoParcel) tntVar.d).d;
        b940VarC.d();
        ((c940) b940VarC.c).B(i3);
        int i4 = true != ((VersionInfoParcel) tntVar.d).e ? 2 : 0;
        b940VarC.d();
        ((c940) b940VarC.c).A(i4);
        c940 c940Var = (c940) b940VarC.c();
        i840 i840Var2 = (i840) tntVar.b;
        synchronized (i840Var2) {
            if (i840Var2.c) {
                try {
                    ja40 ja40Var2 = i840Var2.b;
                    ea40 ea40Var = (ea40) ((ka40) ja40Var2.c).J().n();
                    ea40Var.d();
                    ((fa40) ea40Var.c).A(c940Var);
                    ja40Var2.d();
                    ((ka40) ja40Var2.c).H((fa40) ea40Var.c());
                } catch (NullPointerException e3) {
                    g470.A.g.h("AdMobClearcutLogger.modify", e3);
                }
            }
        }
        ((i840) tntVar.b).b(fta.INVALID_PERMISSION_RATIONALE_DECLARATION);
        sQLiteDatabase.delete("offline_signal_contents", null, null);
        ze50.e(sQLiteDatabase, "failed_requests");
        ze50.e(sQLiteDatabase, "total_requests");
        ze50.e(sQLiteDatabase, "completed_requests");
        return null;
    }

    public boolean b() {
        return this.b;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:22:0x0061  */
    /* JADX WARN: Code duplicated, block: B:25:0x006f  */
    /* JADX WARN: Code duplicated, block: B:27:0x0077  */
    /* JADX WARN: Code duplicated, block: B:28:0x007a  */
    /* JADX WARN: Code duplicated, block: B:30:0x0082  */
    /* JADX WARN: Code duplicated, block: B:31:0x0085  */
    /* JADX WARN: Code duplicated, block: B:33:0x008d  */
    /* JADX WARN: Code duplicated, block: B:34:0x0090  */
    /* JADX WARN: Code duplicated, block: B:36:0x0098  */
    /* JADX WARN: Code duplicated, block: B:37:0x009b  */
    /* JADX WARN: Code duplicated, block: B:41:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:42:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:44:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:46:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:47:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:48:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:50:0x0109  */
    /* JADX WARN: Code duplicated, block: B:51:0x010c  */
    /* JADX WARN: Code duplicated, block: B:52:0x010f  */
    /* JADX WARN: Code duplicated, block: B:53:0x0112  */
    @Override // defpackage.c660
    public void c(Object obj) {
        List listUnmodifiableList;
        List listAsList;
        ArrayList arrayList;
        Iterator it;
        m840 m840VarB;
        int i;
        int i2;
        n840 n840Var;
        y940 y940Var;
        ve50 ve50Var = (ve50) this.c;
        k050 k050Var = (k050) obj;
        if (((mp60) ve50Var.a).k()) {
            return;
        }
        Bundle bundle = k050Var.a;
        Object obj2 = bundle.get("ad_types");
        if (!(obj2 instanceof List)) {
            if (obj2 instanceof String[]) {
                listAsList = Arrays.asList((String[]) obj2);
            } else {
                listUnmodifiableList = Collections.EMPTY_LIST;
            }
            arrayList = new ArrayList();
            it = listUnmodifiableList.iterator();
            while (it.hasNext()) {
                switch ((String) it.next()) {
                    case "banner":
                        y940Var = y940.BANNER;
                        break;
                    case "native":
                        y940Var = y940.NATIVE_APP_INSTALL;
                        break;
                    case "rewarded":
                        y940Var = y940.REWARD_BASED_VIDEO_AD;
                        break;
                    case "interstitial":
                        y940Var = y940.INTERSTITIAL;
                        break;
                    default:
                        y940Var = y940.AD_FORMAT_TYPE_UNSPECIFIED;
                        break;
                }
                arrayList.add(y940Var);
            }
            u840 u840Var = (u840) ve50.h.get(iq50.a(iq50.a(bundle, "device"), "network").getInt("active_network_state", -1), u840.UNSPECIFIED);
            m840VarB = p840.B();
            i = bundle.getInt("cnt", -2);
            i2 = bundle.getInt("gnt", 0);
            if (i == -1) {
                ve50Var.g = ia40.ENUM_TRUE;
            } else {
                ve50Var.g = ia40.ENUM_FALSE;
                if (i != 0) {
                    o840 o840Var = o840.CELL;
                    m840VarB.d();
                    ((p840) m840VarB.c).A(o840Var);
                } else if (i != 1) {
                    o840 o840Var2 = o840.NETWORKTYPE_UNSPECIFIED;
                    m840VarB.d();
                    ((p840) m840VarB.c).A(o840Var2);
                } else {
                    o840 o840Var3 = o840.WIFI;
                    m840VarB.d();
                    ((p840) m840VarB.c).A(o840Var3);
                }
                switch (i2) {
                    case 1:
                    case 2:
                    case 4:
                    case 7:
                    case 11:
                    case 16:
                        n840Var = n840.TWO_G;
                        break;
                    case 3:
                    case 5:
                    case 6:
                    case 8:
                    case 9:
                    case 10:
                    case 12:
                    case 14:
                    case 15:
                    case 17:
                        n840Var = n840.THREE_G;
                        break;
                    case 13:
                        n840Var = n840.LTE;
                        break;
                    default:
                        n840Var = n840.CELLULAR_NETWORK_TYPE_UNSPECIFIED;
                        break;
                }
                m840VarB.d();
                ((p840) m840VarB.c).z(n840Var);
            }
            p840 p840Var = (p840) m840VarB.c();
            boolean z = this.b;
            lp3 lp3Var = new lp3();
            lp3Var.c = this;
            lp3Var.b = z;
            lp3Var.d = arrayList;
            lp3Var.e = p840Var;
            lp3Var.f = u840Var;
            ((ne20) ve50Var.b).w(lp3Var);
        }
        listAsList = (List) obj2;
        ArrayList arrayList2 = new ArrayList(listAsList.size());
        for (Object obj3 : listAsList) {
            if (obj3 instanceof String) {
                arrayList2.add((String) obj3);
            }
        }
        listUnmodifiableList = Collections.unmodifiableList(arrayList2);
        arrayList = new ArrayList();
        it = listUnmodifiableList.iterator();
        while (it.hasNext()) {
            switch ((String) it.next()) {
                case -1396342996:
                    if (!r3.equals("banner")) {
                        y940Var = y940.BANNER;
                    } else {
                        y940Var = y940.AD_FORMAT_TYPE_UNSPECIFIED;
                    }
                    break;
                case -1052618729:
                    if (!r3.equals("native")) {
                        y940Var = y940.NATIVE_APP_INSTALL;
                    } else {
                        y940Var = y940.AD_FORMAT_TYPE_UNSPECIFIED;
                    }
                    break;
                case -239580146:
                    if (!r3.equals("rewarded")) {
                        y940Var = y940.REWARD_BASED_VIDEO_AD;
                    } else {
                        y940Var = y940.AD_FORMAT_TYPE_UNSPECIFIED;
                    }
                    break;
                case 604727084:
                    if (!r3.equals("interstitial")) {
                        y940Var = y940.INTERSTITIAL;
                    } else {
                        y940Var = y940.AD_FORMAT_TYPE_UNSPECIFIED;
                    }
                    break;
                default:
                    y940Var = y940.AD_FORMAT_TYPE_UNSPECIFIED;
                    break;
            }
            arrayList.add(y940Var);
        }
        u840 u840Var2 = (u840) ve50.h.get(iq50.a(iq50.a(bundle, "device"), "network").getInt("active_network_state", -1), u840.UNSPECIFIED);
        m840VarB = p840.B();
        i = bundle.getInt("cnt", -2);
        i2 = bundle.getInt("gnt", 0);
        if (i == -1) {
            ve50Var.g = ia40.ENUM_TRUE;
        } else {
            ve50Var.g = ia40.ENUM_FALSE;
            if (i != 0) {
                o840 o840Var4 = o840.CELL;
                m840VarB.d();
                ((p840) m840VarB.c).A(o840Var4);
            } else if (i != 1) {
                o840 o840Var5 = o840.NETWORKTYPE_UNSPECIFIED;
                m840VarB.d();
                ((p840) m840VarB.c).A(o840Var5);
            } else {
                o840 o840Var6 = o840.WIFI;
                m840VarB.d();
                ((p840) m840VarB.c).A(o840Var6);
            }
            switch (i2) {
                case 1:
                case 2:
                case 4:
                case 7:
                case 11:
                case 16:
                    n840Var = n840.TWO_G;
                    break;
                case 3:
                case 5:
                case 6:
                case 8:
                case 9:
                case 10:
                case 12:
                case 14:
                case 15:
                case 17:
                    n840Var = n840.THREE_G;
                    break;
                case 13:
                    n840Var = n840.LTE;
                    break;
                default:
                    n840Var = n840.CELLULAR_NETWORK_TYPE_UNSPECIFIED;
                    break;
            }
            m840VarB.d();
            ((p840) m840VarB.c).z(n840Var);
        }
        p840 p840Var2 = (p840) m840VarB.c();
        boolean z2 = this.b;
        lp3 lp3Var2 = new lp3();
        lp3Var2.c = this;
        lp3Var2.b = z2;
        lp3Var2.d = arrayList;
        lp3Var2.e = p840Var2;
        lp3Var2.f = u840Var2;
        ((ne20) ve50Var.b).w(lp3Var2);
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0036  */
    public boolean d(int i, CharSequence charSequence) {
        char c = 0;
        if (charSequence == null || i < 0 || charSequence.length() - i < 0) {
            qfu.e();
            return false;
        }
        if (((gsv) this.c) == null) {
            return b();
        }
        c = 2;
        for (int i2 = 0; i2 < i && c == 2; i2++) {
            byte directionality = Character.getDirectionality(charSequence.charAt(i2));
            gj gjVar = zjy.a;
            if (directionality == 0) {
                c = 1;
                continue;
            } else if (directionality != 1 && directionality != 2) {
                switch (directionality) {
                    case 14:
                    case 15:
                        c = 1;
                        continue;
                    case 16:
                    case 17:
                        break;
                    default:
                        c = 2;
                        continue;
                }
            }
        }
        if (c == 0) {
            return true;
        }
        if (c != 1) {
            return b();
        }
        return false;
    }

    public void e(int i, int i2, mhq mhqVar) {
        mhqVar.getClass();
        if (this.b || i <= 0) {
            return;
        }
        this.b = true;
        ((hz0) this.c).b(new me30(i, i2, mhqVar.getAnalyticsValue$feature_year_in_review_ui()));
    }

    public synchronized void f(iat iatVar, boolean z) {
        try {
            if (this.b || z) {
                ((Handler) this.c).obtainMessage(1, iatVar).sendToTarget();
            } else {
                this.b = true;
                iatVar.c();
                this.b = false;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public void g(hq60 hq60Var) {
        if (this.b) {
            tq40.h("BillingLogger", "Skipping logging since initialization failed.");
            return;
        }
        try {
            ((g7) this.c).r(new ws2(hq60Var, n5r.DEFAULT, null), new qfu((byte) 23));
        } catch (Throwable unused) {
            tq40.h("BillingLogger", "logging failed.");
        }
    }

    @Override // defpackage.hu5
    public void p0() {
        dsm dsmVar = (dsm) this.c;
        ln1.f0(nn1.H(dsmVar.a), null, null, new a10((Object) dsmVar, this.b, (Continuation) null, (byte) 10), 3);
    }

    @Override // defpackage.c660
    public void s(Throwable th) {
        zvz.T("Failed to get signals bundle");
    }

    public /* synthetic */ gj(Object obj, boolean z) {
        this.c = obj;
        this.b = z;
    }

    public gj(gsv gsvVar, boolean z) {
        this.c = gsvVar;
        this.b = z;
    }

    @Override // defpackage.hu5
    public void e0() {
    }
}
