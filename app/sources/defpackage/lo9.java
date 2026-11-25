package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class lo9 {
    public static final lo9 LandmarkLensInitiated;
    public static final lo9 UserInitiated;
    public static final /* synthetic */ lo9[] b;
    public static final /* synthetic */ yra c;

    static {
        lo9 lo9Var = new lo9("LandmarkLensInitiated", 0);
        LandmarkLensInitiated = lo9Var;
        lo9 lo9Var2 = new lo9("UserInitiated", 1);
        UserInitiated = lo9Var2;
        lo9[] lo9VarArr = {lo9Var, lo9Var2};
        b = lo9VarArr;
        c = new yra(lo9VarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static lo9 valueOf(String str) {
        return (lo9) Enum.valueOf(lo9.class, str);
    }

    public static lo9[] values() {
        return (lo9[]) b.clone();
    }
}
