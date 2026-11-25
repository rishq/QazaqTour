package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class sax {
    public static final sax V3;
    public static final /* synthetic */ sax[] b;
    public static final /* synthetic */ yra c;

    static {
        sax saxVar = new sax("V3", 0);
        V3 = saxVar;
        sax[] saxVarArr = {saxVar};
        b = saxVarArr;
        c = new yra(saxVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static sax valueOf(String str) {
        return (sax) Enum.valueOf(sax.class, str);
    }

    public static sax[] values() {
        return (sax[]) b.clone();
    }

    public final int getRawValue() {
        return 3;
    }
}
