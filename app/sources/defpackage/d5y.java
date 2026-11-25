package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class d5y {
    public static final d5y Center;
    public static final d5y FullWidth;
    public static final d5y Left;
    public static final /* synthetic */ d5y[] b;
    public static final /* synthetic */ yra c;

    static {
        d5y d5yVar = new d5y("Left", 0);
        Left = d5yVar;
        d5y d5yVar2 = new d5y("Center", 1);
        Center = d5yVar2;
        d5y d5yVar3 = new d5y("FullWidth", 2);
        FullWidth = d5yVar3;
        d5y[] d5yVarArr = {d5yVar, d5yVar2, d5yVar3};
        b = d5yVarArr;
        c = new yra(d5yVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static d5y valueOf(String str) {
        return (d5y) Enum.valueOf(d5y.class, str);
    }

    public static d5y[] values() {
        return (d5y[]) b.clone();
    }
}
