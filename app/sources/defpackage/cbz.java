package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class cbz {
    public static final cbz Lenient;
    public static final cbz Strict;
    public static final /* synthetic */ cbz[] b;
    public static final /* synthetic */ yra c;

    static {
        cbz cbzVar = new cbz("Strict", 0);
        Strict = cbzVar;
        cbz cbzVar2 = new cbz("Lenient", 1);
        Lenient = cbzVar2;
        cbz[] cbzVarArr = {cbzVar, cbzVar2};
        b = cbzVarArr;
        c = new yra(cbzVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static cbz valueOf(String str) {
        return (cbz) Enum.valueOf(cbz.class, str);
    }

    public static cbz[] values() {
        return (cbz[]) b.clone();
    }
}
