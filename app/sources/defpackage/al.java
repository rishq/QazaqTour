package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class al {
    public static final al Activities;
    public static final al Community;
    public static final al Following;
    public static final al Overview;
    public static final /* synthetic */ al[] b;
    public static final /* synthetic */ yra c;

    static {
        al alVar = new al("Overview", 0);
        Overview = alVar;
        al alVar2 = new al("Activities", 1);
        Activities = alVar2;
        al alVar3 = new al("Following", 2);
        Following = alVar3;
        al alVar4 = new al("Community", 3);
        Community = alVar4;
        al[] alVarArr = {alVar, alVar2, alVar3, alVar4};
        b = alVarArr;
        c = new yra(alVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static al valueOf(String str) {
        return (al) Enum.valueOf(al.class, str);
    }

    public static al[] values() {
        return (al[]) b.clone();
    }
}
