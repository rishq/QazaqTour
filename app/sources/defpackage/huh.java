package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class huh {
    public static final huh Ltr;
    public static final huh Rtl;
    public static final /* synthetic */ huh[] b;
    public static final /* synthetic */ yra c;

    static {
        huh huhVar = new huh("Ltr", 0);
        Ltr = huhVar;
        huh huhVar2 = new huh("Rtl", 1);
        Rtl = huhVar2;
        huh[] huhVarArr = {huhVar, huhVar2};
        b = huhVarArr;
        c = new yra(huhVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static huh valueOf(String str) {
        return (huh) Enum.valueOf(huh.class, str);
    }

    public static huh[] values() {
        return (huh[]) b.clone();
    }
}
