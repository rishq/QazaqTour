package defpackage;

import android.app.ActivityManager;
import android.app.ApplicationExitInfo;
import android.content.Context;
import android.os.Build;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class fre {
    public final Context a;
    public final ofy b;

    public fre(ofy ofyVar, Context context) {
        ofyVar.getClass();
        this.a = context;
        this.b = ofyVar;
    }

    public final rdz a(long j) {
        Object next;
        String str;
        if (Build.VERSION.SDK_INT < 30) {
            return new rdz("Unknown - Pre Android API 30", -1, "Exit reason unknown pre Android version R", "");
        }
        ActivityManager activityManager = (ActivityManager) this.a.getSystemService(ggz.ACTIVITY);
        activityManager.getClass();
        List historicalProcessExitReasons = activityManager.getHistoricalProcessExitReasons(null, 0, 0);
        historicalProcessExitReasons.getClass();
        tfj.c(this.b.a(), "GetMostRecentExitReasonSince", "applicationExitInfoList " + historicalProcessExitReasons, null, 12);
        ArrayList arrayList = new ArrayList();
        for (Object obj : historicalProcessExitReasons) {
            if (rbc.c(obj).getTimestamp() > j) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        if (it.hasNext()) {
            next = it.next();
            if (it.hasNext()) {
                long timestamp = rbc.c(next).getTimestamp();
                do {
                    Object next2 = it.next();
                    long timestamp2 = rbc.c(next2).getTimestamp();
                    if (timestamp < timestamp2) {
                        next = next2;
                        timestamp = timestamp2;
                    }
                } while (it.hasNext());
            }
        } else {
            next = null;
        }
        ApplicationExitInfo applicationExitInfoC = rbc.c(next);
        if (applicationExitInfoC == null) {
            return null;
        }
        int reason = applicationExitInfoC.getReason();
        switch (applicationExitInfoC.getReason()) {
            case 0:
                str = "REASON_UNKNOWN";
                break;
            case 1:
                str = "REASON_EXIT_SELF";
                break;
            case 2:
                str = "REASON_SIGNALED";
                break;
            case 3:
                str = "REASON_LOW_MEMORY";
                break;
            case 4:
                str = "REASON_CRASH";
                break;
            case 5:
                str = "REASON_CRASH_NATIVE";
                break;
            case 6:
                str = "REASON_ANR";
                break;
            case 7:
                str = "REASON_INITIALIZATION_FAILURE";
                break;
            case 8:
                str = "REASON_PERMISSION_CHANGE";
                break;
            case 9:
                str = "REASON_EXCESSIVE_RESOURCE_USAGE";
                break;
            case 10:
                str = "REASON_USER_REQUESTED";
                break;
            case 11:
                str = "REASON_USER_STOPPED";
                break;
            case 12:
                str = "REASON_DEPENDENCY_DIED";
                break;
            case 13:
                str = "REASON_OTHER";
                break;
            default:
                str = "REASON CODE NOT FOUND";
                break;
        }
        String description = applicationExitInfoC.getDescription();
        if (description == null) {
            description = "";
        }
        String processName = applicationExitInfoC.getProcessName();
        return new rdz(str, reason, description, processName != null ? processName : "");
    }
}
