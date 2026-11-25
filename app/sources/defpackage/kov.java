package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@lmv
public final class kov {
    public static final kov Caution;
    public static final kov Closure;
    public static final jov Companion;
    public static final kov Danger;
    public static final kov Information;
    public static final xvh b;
    public static final /* synthetic */ kov[] c;
    public static final /* synthetic */ yra d;

    static {
        kov kovVar = new kov("Danger", 0);
        Danger = kovVar;
        kov kovVar2 = new kov("Closure", 1);
        Closure = kovVar2;
        kov kovVar3 = new kov("Caution", 2);
        Caution = kovVar3;
        kov kovVar4 = new kov("Information", 3);
        Information = kovVar4;
        kov[] kovVarArr = {kovVar, kovVar2, kovVar3, kovVar4};
        c = kovVarArr;
        d = new yra(kovVarArr);
        Companion = new jov();
        b = myh.a(f2i.PUBLICATION, new mcu((byte) 25));
    }

    public static wra getEntries() {
        return d;
    }

    public static kov valueOf(String str) {
        return (kov) Enum.valueOf(kov.class, str);
    }

    public static kov[] values() {
        return (kov[]) c.clone();
    }
}
