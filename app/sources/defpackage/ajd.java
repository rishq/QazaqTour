package defpackage;

import java.util.Arrays;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class ajd {
    public static final ajd EAGER_FLUSHING_EVENT;
    public static final ajd EVENT_THRESHOLD;
    public static final ajd EXPLICIT;
    public static final ajd PERSISTED_EVENTS;
    public static final ajd SESSION_CHANGE;
    public static final ajd TIMER;
    public static final /* synthetic */ ajd[] b;

    static {
        ajd ajdVar = new ajd("EXPLICIT", 0);
        EXPLICIT = ajdVar;
        ajd ajdVar2 = new ajd("TIMER", 1);
        TIMER = ajdVar2;
        ajd ajdVar3 = new ajd("SESSION_CHANGE", 2);
        SESSION_CHANGE = ajdVar3;
        ajd ajdVar4 = new ajd("PERSISTED_EVENTS", 3);
        PERSISTED_EVENTS = ajdVar4;
        ajd ajdVar5 = new ajd("EVENT_THRESHOLD", 4);
        EVENT_THRESHOLD = ajdVar5;
        ajd ajdVar6 = new ajd("EAGER_FLUSHING_EVENT", 5);
        EAGER_FLUSHING_EVENT = ajdVar6;
        b = new ajd[]{ajdVar, ajdVar2, ajdVar3, ajdVar4, ajdVar5, ajdVar6};
    }

    public static ajd valueOf(String str) {
        str.getClass();
        return (ajd) Enum.valueOf(ajd.class, str);
    }

    public static ajd[] values() {
        return (ajd[]) Arrays.copyOf(b, 6);
    }
}
