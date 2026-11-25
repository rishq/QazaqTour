package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ezz {
    public static final ezz TrailDetailsActivitiesTab;
    public static final ezz TrailDetailsSeeAllActivities;
    public static final /* synthetic */ ezz[] b;
    public static final /* synthetic */ yra c;

    static {
        ezz ezzVar = new ezz("TrailDetailsActivitiesTab", 0);
        TrailDetailsActivitiesTab = ezzVar;
        ezz ezzVar2 = new ezz("TrailDetailsSeeAllActivities", 1);
        TrailDetailsSeeAllActivities = ezzVar2;
        ezz[] ezzVarArr = {ezzVar, ezzVar2};
        b = ezzVarArr;
        c = new yra(ezzVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static ezz valueOf(String str) {
        return (ezz) Enum.valueOf(ezz.class, str);
    }

    public static ezz[] values() {
        return (ezz[]) b.clone();
    }
}
