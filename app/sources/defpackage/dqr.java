package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class dqr implements lzq {
    public static final dqr FreeTrial1mPeakEnabled;
    public static final /* synthetic */ dqr[] b;
    public static final /* synthetic */ yra c;

    static {
        dqr dqrVar = new dqr("FreeTrial1mPeakEnabled", 0);
        FreeTrial1mPeakEnabled = dqrVar;
        dqr[] dqrVarArr = {dqrVar};
        b = dqrVarArr;
        c = new yra(dqrVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static dqr valueOf(String str) {
        return (dqr) Enum.valueOf(dqr.class, str);
    }

    public static dqr[] values() {
        return (dqr[]) b.clone();
    }

    @Override // defpackage.lzq
    public /* bridge */ /* synthetic */ String getName() {
        return name();
    }
}
