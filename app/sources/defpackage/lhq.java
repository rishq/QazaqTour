package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class lhq {
    public static final lhq ERROR;
    public static final lhq LOADED;
    public static final lhq LOADING;
    public static final /* synthetic */ lhq[] b;
    public static final /* synthetic */ yra c;

    static {
        lhq lhqVar = new lhq("LOADING", 0);
        LOADING = lhqVar;
        lhq lhqVar2 = new lhq("ERROR", 1);
        ERROR = lhqVar2;
        lhq lhqVar3 = new lhq("LOADED", 2);
        LOADED = lhqVar3;
        lhq[] lhqVarArr = {lhqVar, lhqVar2, lhqVar3};
        b = lhqVarArr;
        c = new yra(lhqVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static lhq valueOf(String str) {
        return (lhq) Enum.valueOf(lhq.class, str);
    }

    public static lhq[] values() {
        return (lhq[]) b.clone();
    }
}
