package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class lqa {
    public static final lqa ACTIVE;
    public static final lqa PENDING;
    public static final /* synthetic */ lqa[] b;
    public static final /* synthetic */ yra c;

    static {
        lqa lqaVar = new lqa("ACTIVE", 0);
        ACTIVE = lqaVar;
        lqa lqaVar2 = new lqa("PENDING", 1);
        PENDING = lqaVar2;
        lqa[] lqaVarArr = {lqaVar, lqaVar2};
        b = lqaVarArr;
        c = new yra(lqaVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static lqa valueOf(String str) {
        return (lqa) Enum.valueOf(lqa.class, str);
    }

    public static lqa[] values() {
        return (lqa[]) b.clone();
    }
}
