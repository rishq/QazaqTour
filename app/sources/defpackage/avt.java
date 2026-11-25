package defpackage;

import android.app.ActivityManager;
import android.content.Context;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class avt {
    public static final avt AUTOMATIC;
    public static final avt TRUNCATE;
    public static final avt WRITE_AHEAD_LOGGING;
    public static final /* synthetic */ avt[] b;
    public static final /* synthetic */ yra c;

    static {
        avt avtVar = new avt("AUTOMATIC", 0);
        AUTOMATIC = avtVar;
        avt avtVar2 = new avt("TRUNCATE", 1);
        TRUNCATE = avtVar2;
        avt avtVar3 = new avt("WRITE_AHEAD_LOGGING", 2);
        WRITE_AHEAD_LOGGING = avtVar3;
        avt[] avtVarArr = {avtVar, avtVar2, avtVar3};
        b = avtVarArr;
        c = new yra(avtVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static avt valueOf(String str) {
        return (avt) Enum.valueOf(avt.class, str);
    }

    public static avt[] values() {
        return (avt[]) b.clone();
    }

    public final avt resolve$room_runtime(Context context) {
        context.getClass();
        if (this != AUTOMATIC) {
            return this;
        }
        Object systemService = context.getSystemService(ggz.ACTIVITY);
        ActivityManager activityManager = systemService instanceof ActivityManager ? (ActivityManager) systemService : null;
        return (activityManager == null || activityManager.isLowRamDevice()) ? TRUNCATE : WRITE_AHEAD_LOGGING;
    }
}
