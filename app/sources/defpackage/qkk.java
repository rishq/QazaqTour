package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class qkk {
    public static final qkk MASK_MODE_ADD;
    public static final qkk MASK_MODE_INTERSECT;
    public static final qkk MASK_MODE_NONE;
    public static final qkk MASK_MODE_SUBTRACT;
    public static final /* synthetic */ qkk[] b;

    static {
        qkk qkkVar = new qkk("MASK_MODE_ADD", 0);
        MASK_MODE_ADD = qkkVar;
        qkk qkkVar2 = new qkk("MASK_MODE_SUBTRACT", 1);
        MASK_MODE_SUBTRACT = qkkVar2;
        qkk qkkVar3 = new qkk("MASK_MODE_INTERSECT", 2);
        MASK_MODE_INTERSECT = qkkVar3;
        qkk qkkVar4 = new qkk("MASK_MODE_NONE", 3);
        MASK_MODE_NONE = qkkVar4;
        b = new qkk[]{qkkVar, qkkVar2, qkkVar3, qkkVar4};
    }

    public static qkk valueOf(String str) {
        return (qkk) Enum.valueOf(qkk.class, str);
    }

    public static qkk[] values() {
        return (qkk[]) b.clone();
    }
}
