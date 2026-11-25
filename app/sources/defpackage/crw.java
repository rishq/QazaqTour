package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class crw {
    public static final crw Blocked;
    public static final crw CanFollow;
    public static final crw FollowRequested;
    public static final crw Following;
    public static final crw Unknown;
    public static final /* synthetic */ crw[] b;
    public static final /* synthetic */ yra c;

    static {
        crw crwVar = new crw("CanFollow", 0);
        CanFollow = crwVar;
        crw crwVar2 = new crw("FollowRequested", 1);
        FollowRequested = crwVar2;
        crw crwVar3 = new crw("Following", 2);
        Following = crwVar3;
        crw crwVar4 = new crw("Blocked", 3);
        Blocked = crwVar4;
        crw crwVar5 = new crw("Unknown", 4);
        Unknown = crwVar5;
        crw[] crwVarArr = {crwVar, crwVar2, crwVar3, crwVar4, crwVar5};
        b = crwVarArr;
        c = new yra(crwVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static crw valueOf(String str) {
        return (crw) Enum.valueOf(crw.class, str);
    }

    public static crw[] values() {
        return (crw[]) b.clone();
    }
}
