package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class l9k {
    public static final l9k LongPress;
    public static final l9k Tap;
    public static final /* synthetic */ l9k[] b;
    public static final /* synthetic */ yra c;

    static {
        l9k l9kVar = new l9k("Tap", 0);
        Tap = l9kVar;
        l9k l9kVar2 = new l9k("LongPress", 1);
        LongPress = l9kVar2;
        l9k[] l9kVarArr = {l9kVar, l9kVar2};
        b = l9kVarArr;
        c = new yra(l9kVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static l9k valueOf(String str) {
        return (l9k) Enum.valueOf(l9k.class, str);
    }

    public static l9k[] values() {
        return (l9k[]) b.clone();
    }
}
