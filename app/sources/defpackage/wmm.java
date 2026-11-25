package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class wmm {
    public static final wmm Ascent;
    public static final vmm Companion;
    public static final wmm Descent;
    public static final /* synthetic */ wmm[] b;
    public static final /* synthetic */ yra c;

    static {
        wmm wmmVar = new wmm("Ascent", 0);
        Ascent = wmmVar;
        wmm wmmVar2 = new wmm("Descent", 1);
        Descent = wmmVar2;
        wmm[] wmmVarArr = {wmmVar, wmmVar2};
        b = wmmVarArr;
        c = new yra(wmmVarArr);
        Companion = new vmm();
    }

    public static wra getEntries() {
        return c;
    }

    public static wmm valueOf(String str) {
        return (wmm) Enum.valueOf(wmm.class, str);
    }

    public static wmm[] values() {
        return (wmm[]) b.clone();
    }
}
