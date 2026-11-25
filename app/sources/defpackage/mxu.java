package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class mxu {
    public static final mxu NAVIGATION_INTERRUPTED;
    public static final mxu SETTLED;
    public static final mxu TIMED_OUT;
    public static final mxu USER_INTERRUPTED;
    public static final /* synthetic */ mxu[] b;
    public static final /* synthetic */ yra c;

    static {
        mxu mxuVar = new mxu("SETTLED", 0);
        SETTLED = mxuVar;
        mxu mxuVar2 = new mxu("TIMED_OUT", 1);
        TIMED_OUT = mxuVar2;
        mxu mxuVar3 = new mxu("USER_INTERRUPTED", 2);
        USER_INTERRUPTED = mxuVar3;
        mxu mxuVar4 = new mxu("NAVIGATION_INTERRUPTED", 3);
        NAVIGATION_INTERRUPTED = mxuVar4;
        mxu[] mxuVarArr = {mxuVar, mxuVar2, mxuVar3, mxuVar4};
        b = mxuVarArr;
        c = new yra(mxuVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static mxu valueOf(String str) {
        return (mxu) Enum.valueOf(mxu.class, str);
    }

    public static mxu[] values() {
        return (mxu[]) b.clone();
    }
}
