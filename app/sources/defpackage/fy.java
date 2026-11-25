package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class fy {
    public static final fy Caution;
    public static final fy Closure;
    public static final fy Danger;
    public static final fy Info;
    public static final /* synthetic */ fy[] b;
    public static final /* synthetic */ yra c;

    static {
        fy fyVar = new fy("Caution", 0);
        Caution = fyVar;
        fy fyVar2 = new fy("Info", 1);
        Info = fyVar2;
        fy fyVar3 = new fy("Closure", 2);
        Closure = fyVar3;
        fy fyVar4 = new fy("Danger", 3);
        Danger = fyVar4;
        fy[] fyVarArr = {fyVar, fyVar2, fyVar3, fyVar4};
        b = fyVarArr;
        c = new yra(fyVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static fy valueOf(String str) {
        return (fy) Enum.valueOf(fy.class, str);
    }

    public static fy[] values() {
        return (fy[]) b.clone();
    }
}
