package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class fyx {
    public static final fyx FORCE_NONE;
    public static final fyx FORCE_RECTANGLE;
    public static final fyx FORCE_SQUARE;
    public static final /* synthetic */ fyx[] b;

    static {
        fyx fyxVar = new fyx("FORCE_NONE", 0);
        FORCE_NONE = fyxVar;
        fyx fyxVar2 = new fyx("FORCE_SQUARE", 1);
        FORCE_SQUARE = fyxVar2;
        fyx fyxVar3 = new fyx("FORCE_RECTANGLE", 2);
        FORCE_RECTANGLE = fyxVar3;
        b = new fyx[]{fyxVar, fyxVar2, fyxVar3};
    }

    public static fyx valueOf(String str) {
        return (fyx) Enum.valueOf(fyx.class, str);
    }

    public static fyx[] values() {
        return (fyx[]) b.clone();
    }
}
