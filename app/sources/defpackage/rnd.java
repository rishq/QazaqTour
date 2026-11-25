package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class rnd implements lzq {
    public static final rnd FocusedSegment;
    public static final /* synthetic */ rnd[] b;
    public static final /* synthetic */ yra c;

    static {
        rnd rndVar = new rnd("FocusedSegment", 0);
        FocusedSegment = rndVar;
        rnd[] rndVarArr = {rndVar};
        b = rndVarArr;
        c = new yra(rndVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static rnd valueOf(String str) {
        return (rnd) Enum.valueOf(rnd.class, str);
    }

    public static rnd[] values() {
        return (rnd[]) b.clone();
    }

    @Override // defpackage.lzq
    public /* bridge */ /* synthetic */ String getName() {
        return name();
    }
}
