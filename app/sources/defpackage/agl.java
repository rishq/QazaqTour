package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class agl {
    public static final agl MUTABLE;
    public static final agl READ_ONLY;
    public static final /* synthetic */ agl[] b;

    static {
        agl aglVar = new agl("READ_ONLY", 0);
        READ_ONLY = aglVar;
        agl aglVar2 = new agl("MUTABLE", 1);
        MUTABLE = aglVar2;
        b = new agl[]{aglVar, aglVar2};
    }

    public static agl valueOf(String str) {
        return (agl) Enum.valueOf(agl.class, str);
    }

    public static agl[] values() {
        return (agl[]) b.clone();
    }
}
