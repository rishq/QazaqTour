package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class nsw {
    public static final nsw Name;
    public static final nsw PersistedReorder;
    public static final nsw UpdatedAt;
    public static final /* synthetic */ nsw[] b;
    public static final /* synthetic */ yra c;

    static {
        nsw nswVar = new nsw("PersistedReorder", 0);
        PersistedReorder = nswVar;
        nsw nswVar2 = new nsw("UpdatedAt", 1);
        UpdatedAt = nswVar2;
        nsw nswVar3 = new nsw("Name", 2);
        Name = nswVar3;
        nsw[] nswVarArr = {nswVar, nswVar2, nswVar3};
        b = nswVarArr;
        c = new yra(nswVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static nsw valueOf(String str) {
        return (nsw) Enum.valueOf(nsw.class, str);
    }

    public static nsw[] values() {
        return (nsw[]) b.clone();
    }
}
