package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class ex {
    public static final ex Caution;
    public static final ex Closure;
    public static final ex Danger;
    public static final ex Info;
    public static final /* synthetic */ ex[] b;
    public static final /* synthetic */ yra c;

    static {
        ex exVar = new ex("Caution", 0);
        Caution = exVar;
        ex exVar2 = new ex("Info", 1);
        Info = exVar2;
        ex exVar3 = new ex("Closure", 2);
        Closure = exVar3;
        ex exVar4 = new ex("Danger", 3);
        Danger = exVar4;
        ex[] exVarArr = {exVar, exVar2, exVar3, exVar4};
        b = exVarArr;
        c = new yra(exVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static ex valueOf(String str) {
        return (ex) Enum.valueOf(ex.class, str);
    }

    public static ex[] values() {
        return (ex[]) b.clone();
    }
}
