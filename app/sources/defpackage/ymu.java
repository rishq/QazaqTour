package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class ymu {
    public static final ymu Name;
    public static final ymu RecentlyAdded;
    public static final /* synthetic */ ymu[] b;
    public static final /* synthetic */ yra c;

    static {
        ymu ymuVar = new ymu("RecentlyAdded", 0);
        RecentlyAdded = ymuVar;
        ymu ymuVar2 = new ymu("Name", 1);
        Name = ymuVar2;
        ymu[] ymuVarArr = {ymuVar, ymuVar2};
        b = ymuVarArr;
        c = new yra(ymuVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static ymu valueOf(String str) {
        return (ymu) Enum.valueOf(ymu.class, str);
    }

    public static ymu[] values() {
        return (ymu[]) b.clone();
    }
}
