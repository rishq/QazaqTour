package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class jsl {
    public static final jsl ENSURE_RECORDING_ON_LANDING;
    public static final jsl MAP_LOADED;
    public static final jsl PAUSE_ON_LANDING;
    public static final jsl SHOW_AUDIO_ALERTS_UPSELL_ON_LANDING;
    public static final jsl SHOW_ROUTE_DIRECTIONS_UPSELL_ON_LANDING;
    public static final jsl START_ON_LANDING;
    public static final jsl TRAIL_LOADED;
    public static final /* synthetic */ jsl[] b;
    public static final /* synthetic */ yra c;

    static {
        jsl jslVar = new jsl("START_ON_LANDING", 0);
        START_ON_LANDING = jslVar;
        jsl jslVar2 = new jsl("PAUSE_ON_LANDING", 1);
        PAUSE_ON_LANDING = jslVar2;
        jsl jslVar3 = new jsl("TRAIL_LOADED", 2);
        TRAIL_LOADED = jslVar3;
        jsl jslVar4 = new jsl("MAP_LOADED", 3);
        MAP_LOADED = jslVar4;
        jsl jslVar5 = new jsl("SHOW_ROUTE_DIRECTIONS_UPSELL_ON_LANDING", 4);
        SHOW_ROUTE_DIRECTIONS_UPSELL_ON_LANDING = jslVar5;
        jsl jslVar6 = new jsl("SHOW_AUDIO_ALERTS_UPSELL_ON_LANDING", 5);
        SHOW_AUDIO_ALERTS_UPSELL_ON_LANDING = jslVar6;
        jsl jslVar7 = new jsl("ENSURE_RECORDING_ON_LANDING", 6);
        ENSURE_RECORDING_ON_LANDING = jslVar7;
        jsl[] jslVarArr = {jslVar, jslVar2, jslVar3, jslVar4, jslVar5, jslVar6, jslVar7};
        b = jslVarArr;
        c = new yra(jslVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static jsl valueOf(String str) {
        return (jsl) Enum.valueOf(jsl.class, str);
    }

    public static jsl[] values() {
        return (jsl[]) b.clone();
    }
}
