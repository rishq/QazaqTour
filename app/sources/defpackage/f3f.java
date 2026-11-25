package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class f3f {
    public static final e3f Companion;
    public static final f3f EASY;
    public static final f3f HARD;
    public static final f3f MODERATE;
    public static final /* synthetic */ f3f[] b;
    public static final /* synthetic */ yra c;

    static {
        f3f f3fVar = new f3f("HARD", 0);
        HARD = f3fVar;
        f3f f3fVar2 = new f3f("MODERATE", 1);
        MODERATE = f3fVar2;
        f3f f3fVar3 = new f3f("EASY", 2);
        EASY = f3fVar3;
        f3f[] f3fVarArr = {f3fVar, f3fVar2, f3fVar3};
        b = f3fVarArr;
        c = new yra(f3fVarArr);
        Companion = new e3f();
    }

    public static wra getEntries() {
        return c;
    }

    public static f3f valueOf(String str) {
        return (f3f) Enum.valueOf(f3f.class, str);
    }

    public static f3f[] values() {
        return (f3f[]) b.clone();
    }
}
