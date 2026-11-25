package defpackage;

import android.app.ActivityManager;
import android.app.Application;
import android.content.Context;
import android.os.Build;
import android.os.Process;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class oar {
    public static final oar a = new oar();

    public static ArrayList a(Context context) {
        context.getClass();
        int i = context.getApplicationInfo().uid;
        String str = context.getApplicationInfo().processName;
        Object systemService = context.getSystemService(ggz.ACTIVITY);
        ActivityManager activityManager = systemService instanceof ActivityManager ? (ActivityManager) systemService : null;
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = activityManager != null ? activityManager.getRunningAppProcesses() : null;
        if (runningAppProcesses == null) {
            runningAppProcesses = y9a.b;
        }
        ArrayList arrayListS = CollectionsKt.S(runningAppProcesses);
        ArrayList<ActivityManager.RunningAppProcessInfo> arrayList = new ArrayList();
        for (Object obj : arrayListS) {
            if (((ActivityManager.RunningAppProcessInfo) obj).uid == i) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(jz4.q(10, arrayList));
        for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : arrayList) {
            gs2 gs2Var = new gs2();
            String str2 = runningAppProcessInfo.processName;
            if (str2 == null) {
                k530.j("Null processName");
                return null;
            }
            gs2Var.a = str2;
            gs2Var.b = runningAppProcessInfo.pid;
            byte b = (byte) (gs2Var.e | 1);
            gs2Var.c = runningAppProcessInfo.importance;
            gs2Var.e = (byte) (b | 2);
            gs2Var.d = Intrinsics.f(str2, str);
            gs2Var.e = (byte) (gs2Var.e | 4);
            arrayList2.add(gs2Var.a());
        }
        return arrayList2;
    }

    public final sq6 b(Context context) {
        Object next;
        String processName;
        context.getClass();
        int iMyPid = Process.myPid();
        Iterator it = a(context).iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (((hs2) ((sq6) next)).b != iMyPid);
        sq6 sq6Var = (sq6) next;
        if (sq6Var != null) {
            return sq6Var;
        }
        if (Build.VERSION.SDK_INT >= 33) {
            processName = Process.myProcessName();
            processName.getClass();
        } else {
            processName = Application.getProcessName();
            if (processName == null) {
                processName = "";
            }
        }
        gs2 gs2Var = new gs2();
        gs2Var.a = processName;
        gs2Var.b = iMyPid;
        byte b = (byte) (gs2Var.e | 1);
        gs2Var.c = 0;
        gs2Var.d = false;
        gs2Var.e = (byte) (((byte) (b | 2)) | 4);
        return gs2Var.a();
    }
}
