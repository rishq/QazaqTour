package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class jfv {
    public static final jfv EditableText;
    public static final jfv StaticText;
    public static final /* synthetic */ jfv[] b;
    public static final /* synthetic */ yra c;

    static {
        jfv jfvVar = new jfv("EditableText", 0);
        EditableText = jfvVar;
        jfv jfvVar2 = new jfv("StaticText", 1);
        StaticText = jfvVar2;
        jfv[] jfvVarArr = {jfvVar, jfvVar2};
        b = jfvVarArr;
        c = new yra(jfvVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static jfv valueOf(String str) {
        return (jfv) Enum.valueOf(jfv.class, str);
    }

    public static jfv[] values() {
        return (jfv[]) b.clone();
    }
}
