package defpackage;

import java.util.Arrays;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class htg {
    public static final htg Analysis;
    public static final htg AnrReport;
    public static final htg CrashReport;
    public static final htg CrashShield;
    public static final htg ThreadCheck;
    public static final htg Unknown;
    public static final /* synthetic */ htg[] b;

    static {
        htg htgVar = new htg("Unknown", 0);
        Unknown = htgVar;
        htg htgVar2 = new htg("Analysis", 1);
        Analysis = htgVar2;
        htg htgVar3 = new htg("AnrReport", 2);
        AnrReport = htgVar3;
        htg htgVar4 = new htg("CrashReport", 3);
        CrashReport = htgVar4;
        htg htgVar5 = new htg("CrashShield", 4);
        CrashShield = htgVar5;
        htg htgVar6 = new htg("ThreadCheck", 5);
        ThreadCheck = htgVar6;
        b = new htg[]{htgVar, htgVar2, htgVar3, htgVar4, htgVar5, htgVar6};
    }

    public static htg valueOf(String str) {
        str.getClass();
        return (htg) Enum.valueOf(htg.class, str);
    }

    public static htg[] values() {
        return (htg[]) Arrays.copyOf(b, 6);
    }

    public final String getLogPrefix() {
        int i = gtg.a[ordinal()];
        if (i == 1) {
            return "analysis_log_";
        }
        if (i == 2) {
            return "anr_log_";
        }
        if (i == 3) {
            return "crash_log_";
        }
        if (i != 4) {
            return i != 5 ? "Unknown" : "thread_check_log_";
        }
        return "shield_log_";
    }

    @Override // java.lang.Enum
    public String toString() {
        int i = gtg.a[ordinal()];
        if (i == 1) {
            return "Analysis";
        }
        if (i == 2) {
            return "AnrReport";
        }
        if (i == 3) {
            return "CrashReport";
        }
        if (i != 4) {
            return i != 5 ? "Unknown" : "ThreadCheck";
        }
        return "CrashShield";
    }
}
