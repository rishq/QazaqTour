package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class kpa {
    public static final kpa ascii;
    public static final /* synthetic */ kpa[] b;
    public static final kpa fallback;
    public static final kpa utf;

    static {
        kpa kpaVar = new kpa("ascii", 0);
        ascii = kpaVar;
        kpa kpaVar2 = new kpa("utf", 1);
        utf = kpaVar2;
        kpa kpaVar3 = new kpa("fallback", 2);
        fallback = kpaVar3;
        b = new kpa[]{kpaVar, kpaVar2, kpaVar3};
    }

    public static kpa valueOf(String str) {
        return (kpa) Enum.valueOf(kpa.class, str);
    }

    public static kpa[] values() {
        return (kpa[]) b.clone();
    }
}
