package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class nuh {
    public static final nuh BOUNDS;
    public static final nuh NONE;
    public static final /* synthetic */ nuh[] b;

    static {
        nuh nuhVar = new nuh("NONE", 0);
        NONE = nuhVar;
        nuh nuhVar2 = new nuh("BOUNDS", 1);
        BOUNDS = nuhVar2;
        b = new nuh[]{nuhVar, nuhVar2};
    }

    public static nuh valueOf(String str) {
        return (nuh) Enum.valueOf(nuh.class, str);
    }

    public static nuh[] values() {
        return (nuh[]) b.clone();
    }
}
