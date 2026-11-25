package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class w6v {
    public static final w6v BROAD;
    public static final w6v NARROW;
    public static final /* synthetic */ w6v[] b;
    public static final /* synthetic */ yra c;

    static {
        w6v w6vVar = new w6v("NARROW", 0);
        NARROW = w6vVar;
        w6v w6vVar2 = new w6v("BROAD", 1);
        BROAD = w6vVar2;
        w6v[] w6vVarArr = {w6vVar, w6vVar2};
        b = w6vVarArr;
        c = new yra(w6vVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static w6v valueOf(String str) {
        return (w6v) Enum.valueOf(w6v.class, str);
    }

    public static w6v[] values() {
        return (w6v[]) b.clone();
    }
}
