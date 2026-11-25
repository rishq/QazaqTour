package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class b5y {
    public static final b5y End;
    public static final b5y Start;
    public static final /* synthetic */ b5y[] b;
    public static final /* synthetic */ yra c;

    static {
        b5y b5yVar = new b5y("Start", 0);
        Start = b5yVar;
        b5y b5yVar2 = new b5y("End", 1);
        End = b5yVar2;
        b5y[] b5yVarArr = {b5yVar, b5yVar2};
        b = b5yVarArr;
        c = new yra(b5yVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static b5y valueOf(String str) {
        return (b5y) Enum.valueOf(b5y.class, str);
    }

    public static b5y[] values() {
        return (b5y[]) b.clone();
    }
}
