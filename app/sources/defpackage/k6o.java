package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class k6o {
    public static final k6o COMMUNITY;
    public static final k6o EXPLORE;
    public static final k6o FOR_YOU;
    public static final k6o NAVIGATOR;
    public static final k6o PROFILE;
    public static final k6o SAVED;
    public static final k6o TRAIL;
    public static final /* synthetic */ k6o[] b;
    public static final /* synthetic */ yra c;

    static {
        k6o k6oVar = new k6o("NAVIGATOR", 0);
        NAVIGATOR = k6oVar;
        k6o k6oVar2 = new k6o("EXPLORE", 1);
        EXPLORE = k6oVar2;
        k6o k6oVar3 = new k6o("COMMUNITY", 2);
        COMMUNITY = k6oVar3;
        k6o k6oVar4 = new k6o("FOR_YOU", 3);
        FOR_YOU = k6oVar4;
        k6o k6oVar5 = new k6o("PROFILE", 4);
        PROFILE = k6oVar5;
        k6o k6oVar6 = new k6o("SAVED", 5);
        SAVED = k6oVar6;
        k6o k6oVar7 = new k6o("TRAIL", 6);
        TRAIL = k6oVar7;
        k6o[] k6oVarArr = {k6oVar, k6oVar2, k6oVar3, k6oVar4, k6oVar5, k6oVar6, k6oVar7};
        b = k6oVarArr;
        c = new yra(k6oVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static k6o valueOf(String str) {
        return (k6o) Enum.valueOf(k6o.class, str);
    }

    public static k6o[] values() {
        return (k6o[]) b.clone();
    }
}
