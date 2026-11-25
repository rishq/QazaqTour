package defpackage;

import java.util.Arrays;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class y6l {
    public static final y6l MTML_APP_EVENT_PREDICTION;
    public static final y6l MTML_INTEGRITY_DETECT;
    public static final /* synthetic */ y6l[] b;

    static {
        y6l y6lVar = new y6l("MTML_INTEGRITY_DETECT", 0);
        MTML_INTEGRITY_DETECT = y6lVar;
        y6l y6lVar2 = new y6l("MTML_APP_EVENT_PREDICTION", 1);
        MTML_APP_EVENT_PREDICTION = y6lVar2;
        b = new y6l[]{y6lVar, y6lVar2};
    }

    public static y6l valueOf(String str) {
        str.getClass();
        return (y6l) Enum.valueOf(y6l.class, str);
    }

    public static y6l[] values() {
        return (y6l[]) Arrays.copyOf(b, 2);
    }

    public final String toKey() {
        int i = x6l.a[ordinal()];
        if (i == 1) {
            return "integrity_detect";
        }
        if (i == 2) {
            return "app_event_pred";
        }
        k530.a();
        return null;
    }

    public final String toUseCase() {
        int i = x6l.a[ordinal()];
        if (i == 1) {
            return "MTML_INTEGRITY_DETECT";
        }
        if (i == 2) {
            return "MTML_APP_EVENT_PRED";
        }
        k530.a();
        return null;
    }
}
