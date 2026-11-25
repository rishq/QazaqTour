package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class bvw {
    public static final bvw ENDED;
    public static final bvw ENDING;
    public static final bvw STARTED;
    public static final /* synthetic */ bvw[] b;
    public static final /* synthetic */ yra c;

    static {
        bvw bvwVar = new bvw("STARTED", 0);
        STARTED = bvwVar;
        bvw bvwVar2 = new bvw("ENDING", 1);
        ENDING = bvwVar2;
        bvw bvwVar3 = new bvw("ENDED", 2);
        ENDED = bvwVar3;
        bvw[] bvwVarArr = {bvwVar, bvwVar2, bvwVar3};
        b = bvwVarArr;
        c = new yra(bvwVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static bvw valueOf(String str) {
        return (bvw) Enum.valueOf(bvw.class, str);
    }

    public static bvw[] values() {
        return (bvw[]) b.clone();
    }
}
