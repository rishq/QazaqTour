package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class bkr {
    public static final bkr DEBUG;
    public static final bkr NONE;
    public static final bkr PRETTY;
    public static final /* synthetic */ bkr[] b;

    static {
        bkr bkrVar = new bkr("PRETTY", 0);
        PRETTY = bkrVar;
        bkr bkrVar2 = new bkr("DEBUG", 1);
        DEBUG = bkrVar2;
        bkr bkrVar3 = new bkr("NONE", 2);
        NONE = bkrVar3;
        b = new bkr[]{bkrVar, bkrVar2, bkrVar3};
    }

    public static bkr valueOf(String str) {
        return (bkr) Enum.valueOf(bkr.class, str);
    }

    public static bkr[] values() {
        return (bkr[]) b.clone();
    }
}
