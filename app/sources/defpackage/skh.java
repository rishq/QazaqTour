package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class skh {
    public static final skh IN;
    public static final skh INVARIANT;
    public static final skh OUT;
    public static final /* synthetic */ skh[] b;

    static {
        skh skhVar = new skh("INVARIANT", 0);
        INVARIANT = skhVar;
        skh skhVar2 = new skh("IN", 1);
        IN = skhVar2;
        skh skhVar3 = new skh("OUT", 2);
        OUT = skhVar3;
        b = new skh[]{skhVar, skhVar2, skhVar3};
    }

    public static skh valueOf(String str) {
        return (skh) Enum.valueOf(skh.class, str);
    }

    public static skh[] values() {
        return (skh[]) b.clone();
    }
}
