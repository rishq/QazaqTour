package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class v4p {
    public static final v4p Caution;
    public static final v4p Closure;
    public static final v4p Danger;
    public static final v4p Info;
    public static final /* synthetic */ v4p[] b;
    public static final /* synthetic */ yra c;

    static {
        v4p v4pVar = new v4p("Caution", 0);
        Caution = v4pVar;
        v4p v4pVar2 = new v4p("Info", 1);
        Info = v4pVar2;
        v4p v4pVar3 = new v4p("Closure", 2);
        Closure = v4pVar3;
        v4p v4pVar4 = new v4p("Danger", 3);
        Danger = v4pVar4;
        v4p[] v4pVarArr = {v4pVar, v4pVar2, v4pVar3, v4pVar4};
        b = v4pVarArr;
        c = new yra(v4pVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static v4p valueOf(String str) {
        return (v4p) Enum.valueOf(v4p.class, str);
    }

    public static v4p[] values() {
        return (v4p[]) b.clone();
    }
}
