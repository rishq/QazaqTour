package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class l92 {
    public static final l92 ATTACHMENT_TOO_LARGE;
    public static final l92 OVER_MAX_ATTACHMENTS;
    public static final l92 UNKNOWN;
    public static final /* synthetic */ l92[] b;
    public static final /* synthetic */ yra c;

    static {
        l92 l92Var = new l92("ATTACHMENT_TOO_LARGE", 0);
        ATTACHMENT_TOO_LARGE = l92Var;
        l92 l92Var2 = new l92("OVER_MAX_ATTACHMENTS", 1);
        OVER_MAX_ATTACHMENTS = l92Var2;
        l92 l92Var3 = new l92("UNKNOWN", 2);
        UNKNOWN = l92Var3;
        l92[] l92VarArr = {l92Var, l92Var2, l92Var3};
        b = l92VarArr;
        c = new yra(l92VarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static l92 valueOf(String str) {
        return (l92) Enum.valueOf(l92.class, str);
    }

    public static l92[] values() {
        return (l92[]) b.clone();
    }
}
