package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class jux {
    public static final jux Condensed;
    public static final jux Full;
    public static final /* synthetic */ jux[] b;
    public static final /* synthetic */ yra c;

    static {
        jux juxVar = new jux("Full", 0);
        Full = juxVar;
        jux juxVar2 = new jux("Condensed", 1);
        Condensed = juxVar2;
        jux[] juxVarArr = {juxVar, juxVar2};
        b = juxVarArr;
        c = new yra(juxVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static jux valueOf(String str) {
        return (jux) Enum.valueOf(jux.class, str);
    }

    public static jux[] values() {
        return (jux[]) b.clone();
    }
}
