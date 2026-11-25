package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class s7g {
    public static final s7g BOTTOM;
    public static final s7g CENTER;
    public static final s7g DEFAULT;
    public static final s7g LEFT;
    public static final s7g RIGHT;
    public static final s7g TOP;
    public static final /* synthetic */ s7g[] b;
    public static final /* synthetic */ yra c;

    static {
        s7g s7gVar = new s7g("DEFAULT", 0);
        DEFAULT = s7gVar;
        s7g s7gVar2 = new s7g("TOP", 1);
        TOP = s7gVar2;
        s7g s7gVar3 = new s7g("BOTTOM", 2);
        BOTTOM = s7gVar3;
        s7g s7gVar4 = new s7g("CENTER", 3);
        CENTER = s7gVar4;
        s7g s7gVar5 = new s7g("LEFT", 4);
        LEFT = s7gVar5;
        s7g s7gVar6 = new s7g("RIGHT", 5);
        RIGHT = s7gVar6;
        s7g[] s7gVarArr = {s7gVar, s7gVar2, s7gVar3, s7gVar4, s7gVar5, s7gVar6};
        b = s7gVarArr;
        c = new yra(s7gVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static s7g valueOf(String str) {
        return (s7g) Enum.valueOf(s7g.class, str);
    }

    public static s7g[] values() {
        return (s7g[]) b.clone();
    }
}
