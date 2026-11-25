package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class f9g {
    public static final f9g BOTH;
    public static final f9g HEIGHT;
    public static final f9g NONE;
    public static final f9g WIDTH;
    public static final /* synthetic */ f9g[] b;
    public static final /* synthetic */ yra c;

    static {
        f9g f9gVar = new f9g("NONE", 0);
        NONE = f9gVar;
        f9g f9gVar2 = new f9g("WIDTH", 1);
        WIDTH = f9gVar2;
        f9g f9gVar3 = new f9g("HEIGHT", 2);
        HEIGHT = f9gVar3;
        f9g f9gVar4 = new f9g("BOTH", 3);
        BOTH = f9gVar4;
        f9g[] f9gVarArr = {f9gVar, f9gVar2, f9gVar3, f9gVar4};
        b = f9gVarArr;
        c = new yra(f9gVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static f9g valueOf(String str) {
        return (f9g) Enum.valueOf(f9g.class, str);
    }

    public static f9g[] values() {
        return (f9g[]) b.clone();
    }
}
