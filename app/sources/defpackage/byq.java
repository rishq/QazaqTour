package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class byq {
    public static final ayq Companion;
    public static final byq MIX;
    public static final byq RAIN;
    public static final byq SNOW;
    public static final byq UNKNOWN;
    public static final /* synthetic */ byq[] b;
    public static final /* synthetic */ yra c;

    static {
        byq byqVar = new byq("MIX", 0);
        MIX = byqVar;
        byq byqVar2 = new byq("RAIN", 1);
        RAIN = byqVar2;
        byq byqVar3 = new byq("SNOW", 2);
        SNOW = byqVar3;
        byq byqVar4 = new byq("UNKNOWN", 3);
        UNKNOWN = byqVar4;
        byq[] byqVarArr = {byqVar, byqVar2, byqVar3, byqVar4};
        b = byqVarArr;
        c = new yra(byqVarArr);
        Companion = new ayq();
    }

    public static wra getEntries() {
        return c;
    }

    public static byq valueOf(String str) {
        return (byq) Enum.valueOf(byq.class, str);
    }

    public static byq[] values() {
        return (byq[]) b.clone();
    }
}
