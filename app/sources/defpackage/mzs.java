package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class mzs {
    public static final mzs LAUNCH_INITIAL_REFRESH;
    public static final mzs SKIP_INITIAL_REFRESH;
    public static final /* synthetic */ mzs[] b;
    public static final /* synthetic */ yra c;

    static {
        mzs mzsVar = new mzs("LAUNCH_INITIAL_REFRESH", 0);
        LAUNCH_INITIAL_REFRESH = mzsVar;
        mzs mzsVar2 = new mzs("SKIP_INITIAL_REFRESH", 1);
        SKIP_INITIAL_REFRESH = mzsVar2;
        mzs[] mzsVarArr = {mzsVar, mzsVar2};
        b = mzsVarArr;
        c = new yra(mzsVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static mzs valueOf(String str) {
        return (mzs) Enum.valueOf(mzs.class, str);
    }

    public static mzs[] values() {
        return (mzs[]) b.clone();
    }
}
