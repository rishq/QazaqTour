package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class jbw {
    public static final jbw FIELD_IN_JAVA_CLASS;
    public static final jbw FUNCTION;
    public static final jbw PROPERTY;
    public static final /* synthetic */ jbw[] b;

    static {
        jbw jbwVar = new jbw("FUNCTION", 0);
        FUNCTION = jbwVar;
        jbw jbwVar2 = new jbw("PROPERTY", 1);
        PROPERTY = jbwVar2;
        jbw jbwVar3 = new jbw("FIELD_IN_JAVA_CLASS", 2);
        FIELD_IN_JAVA_CLASS = jbwVar3;
        b = new jbw[]{jbwVar, jbwVar2, jbwVar3};
    }

    public static jbw valueOf(String str) {
        return (jbw) Enum.valueOf(jbw.class, str);
    }

    public static jbw[] values() {
        return (jbw[]) b.clone();
    }
}
