package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class sl10 {
    public static final sl10 Center;
    public static final sl10 End;
    public static final sl10 Start;
    public static final /* synthetic */ sl10[] b;
    public static final /* synthetic */ yra c;

    static {
        sl10 sl10Var = new sl10("Start", 0);
        Start = sl10Var;
        sl10 sl10Var2 = new sl10("End", 1);
        End = sl10Var2;
        sl10 sl10Var3 = new sl10("Center", 2);
        Center = sl10Var3;
        sl10[] sl10VarArr = {sl10Var, sl10Var2, sl10Var3};
        b = sl10VarArr;
        c = new yra(sl10VarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static sl10 valueOf(String str) {
        return (sl10) Enum.valueOf(sl10.class, str);
    }

    public static sl10[] values() {
        return (sl10[]) b.clone();
    }

    public final yy toAlignment() {
        int i = rl10.a[ordinal()];
        if (i == 1) {
            return jy9.o;
        }
        if (i == 2) {
            return jy9.q;
        }
        if (i == 3) {
            return jy9.p;
        }
        k530.a();
        return null;
    }

    public final i42 toArrangement() {
        int i = rl10.a[ordinal()];
        if (i == 1) {
            return al6.b;
        }
        if (i == 2) {
            return al6.c;
        }
        if (i == 3) {
            return al6.f;
        }
        k530.a();
        return null;
    }

    /* JADX INFO: renamed from: toTextAlignment-e0LSkKk, reason: not valid java name */
    public final int m638toTextAlignmente0LSkKk() {
        int i = rl10.a[ordinal()];
        if (i == 1) {
            return 5;
        }
        if (i == 2) {
            return 6;
        }
        if (i == 3) {
            return 3;
        }
        k530.a();
        return 0;
    }
}
