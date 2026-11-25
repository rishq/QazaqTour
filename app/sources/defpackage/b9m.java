package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class b9m {
    public static final b9m AutoPause;
    public static final b9m NavigatorScreen;
    public static final b9m RecordingNotification;
    public static final b9m TrackRecorderServiceAutoResume;
    public static final b9m Unknown;
    public static final b9m WatchApp;
    public static final b9m WatchComplication;
    public static final b9m WatchTile;
    public static final /* synthetic */ b9m[] b;
    public static final /* synthetic */ yra c;

    static {
        b9m b9mVar = new b9m("Unknown", 0);
        Unknown = b9mVar;
        b9m b9mVar2 = new b9m("NavigatorScreen", 1);
        NavigatorScreen = b9mVar2;
        b9m b9mVar3 = new b9m("WatchApp", 2);
        WatchApp = b9mVar3;
        b9m b9mVar4 = new b9m("WatchComplication", 3);
        WatchComplication = b9mVar4;
        b9m b9mVar5 = new b9m("WatchTile", 4);
        WatchTile = b9mVar5;
        b9m b9mVar6 = new b9m("RecordingNotification", 5);
        RecordingNotification = b9mVar6;
        b9m b9mVar7 = new b9m("TrackRecorderServiceAutoResume", 6);
        TrackRecorderServiceAutoResume = b9mVar7;
        b9m b9mVar8 = new b9m("AutoPause", 7);
        AutoPause = b9mVar8;
        b9m[] b9mVarArr = {b9mVar, b9mVar2, b9mVar3, b9mVar4, b9mVar5, b9mVar6, b9mVar7, b9mVar8};
        b = b9mVarArr;
        c = new yra(b9mVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static b9m valueOf(String str) {
        return (b9m) Enum.valueOf(b9m.class, str);
    }

    public static b9m[] values() {
        return (b9m[]) b.clone();
    }
}
