package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class opd {
    public static final opd Follow;
    public static final opd Unfollow;
    public static final /* synthetic */ opd[] b;
    public static final /* synthetic */ yra c;

    static {
        opd opdVar = new opd("Follow", 0);
        Follow = opdVar;
        opd opdVar2 = new opd("Unfollow", 1);
        Unfollow = opdVar2;
        opd[] opdVarArr = {opdVar, opdVar2};
        b = opdVarArr;
        c = new yra(opdVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static opd valueOf(String str) {
        return (opd) Enum.valueOf(opd.class, str);
    }

    public static opd[] values() {
        return (opd[]) b.clone();
    }
}
