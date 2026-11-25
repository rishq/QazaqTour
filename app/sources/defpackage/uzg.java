package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class uzg {
    public static final uzg DEFERRED;
    public static final uzg IGNORED;
    public static final uzg IMMINENT;
    public static final uzg SCHEDULED;
    public static final /* synthetic */ uzg[] b;
    public static final /* synthetic */ yra c;

    static {
        uzg uzgVar = new uzg("IGNORED", 0);
        IGNORED = uzgVar;
        uzg uzgVar2 = new uzg("SCHEDULED", 1);
        SCHEDULED = uzgVar2;
        uzg uzgVar3 = new uzg("DEFERRED", 2);
        DEFERRED = uzgVar3;
        uzg uzgVar4 = new uzg("IMMINENT", 3);
        IMMINENT = uzgVar4;
        uzg[] uzgVarArr = {uzgVar, uzgVar2, uzgVar3, uzgVar4};
        b = uzgVarArr;
        c = new yra(uzgVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static uzg valueOf(String str) {
        return (uzg) Enum.valueOf(uzg.class, str);
    }

    public static uzg[] values() {
        return (uzg[]) b.clone();
    }
}
