package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class tdl {
    public static final tdl Easy;
    public static final tdl Hard;
    public static final tdl Moderate;
    public static final tdl Strenuous;
    public static final /* synthetic */ tdl[] b;
    public static final /* synthetic */ yra c;

    static {
        tdl tdlVar = new tdl("Easy", 0);
        Easy = tdlVar;
        tdl tdlVar2 = new tdl("Moderate", 1);
        Moderate = tdlVar2;
        tdl tdlVar3 = new tdl("Hard", 2);
        Hard = tdlVar3;
        tdl tdlVar4 = new tdl("Strenuous", 3);
        Strenuous = tdlVar4;
        tdl[] tdlVarArr = {tdlVar, tdlVar2, tdlVar3, tdlVar4};
        b = tdlVarArr;
        c = new yra(tdlVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static tdl valueOf(String str) {
        return (tdl) Enum.valueOf(tdl.class, str);
    }

    public static tdl[] values() {
        return (tdl[]) b.clone();
    }
}
