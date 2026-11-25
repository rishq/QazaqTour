package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class aab {
    public static final aab ButtonTap;
    public static final aab SwipeDown;
    public static final aab Unknown;
    public static final /* synthetic */ aab[] b;
    public static final /* synthetic */ yra c;

    static {
        aab aabVar = new aab("SwipeDown", 0);
        SwipeDown = aabVar;
        aab aabVar2 = new aab("ButtonTap", 1);
        ButtonTap = aabVar2;
        aab aabVar3 = new aab("Unknown", 2);
        Unknown = aabVar3;
        aab[] aabVarArr = {aabVar, aabVar2, aabVar3};
        b = aabVarArr;
        c = new yra(aabVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static aab valueOf(String str) {
        return (aab) Enum.valueOf(aab.class, str);
    }

    public static aab[] values() {
        return (aab[]) b.clone();
    }
}
