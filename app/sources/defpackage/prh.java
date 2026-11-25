package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class prh {
    public static final prh ADD;
    public static final prh INVERT;
    public static final prh LUMA;
    public static final prh LUMA_INVERTED;
    public static final prh NONE;
    public static final prh UNKNOWN;
    public static final /* synthetic */ prh[] b;

    static {
        prh prhVar = new prh("NONE", 0);
        NONE = prhVar;
        prh prhVar2 = new prh("ADD", 1);
        ADD = prhVar2;
        prh prhVar3 = new prh("INVERT", 2);
        INVERT = prhVar3;
        prh prhVar4 = new prh("LUMA", 3);
        LUMA = prhVar4;
        prh prhVar5 = new prh("LUMA_INVERTED", 4);
        LUMA_INVERTED = prhVar5;
        prh prhVar6 = new prh("UNKNOWN", 5);
        UNKNOWN = prhVar6;
        b = new prh[]{prhVar, prhVar2, prhVar3, prhVar4, prhVar5, prhVar6};
    }

    public static prh valueOf(String str) {
        return (prh) Enum.valueOf(prh.class, str);
    }

    public static prh[] values() {
        return (prh[]) b.clone();
    }
}
