package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class ya {
    public static final ya Individual;
    public static final ya Other;
    public static final ya Streak;
    public static final /* synthetic */ ya[] b;
    public static final /* synthetic */ yra c;

    static {
        ya yaVar = new ya("Individual", 0);
        Individual = yaVar;
        ya yaVar2 = new ya("Streak", 1);
        Streak = yaVar2;
        ya yaVar3 = new ya("Other", 2);
        Other = yaVar3;
        ya[] yaVarArr = {yaVar, yaVar2, yaVar3};
        b = yaVarArr;
        c = new yra(yaVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static ya valueOf(String str) {
        return (ya) Enum.valueOf(ya.class, str);
    }

    public static ya[] values() {
        return (ya[]) b.clone();
    }
}
