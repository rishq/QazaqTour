package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class hfo {
    public static final hfo Precipitation;
    public static final hfo SnowDepth;
    public static final hfo Temperature;
    public static final /* synthetic */ hfo[] b;
    public static final /* synthetic */ yra c;

    static {
        hfo hfoVar = new hfo("Precipitation", 0);
        Precipitation = hfoVar;
        hfo hfoVar2 = new hfo("Temperature", 1);
        Temperature = hfoVar2;
        hfo hfoVar3 = new hfo("SnowDepth", 2);
        SnowDepth = hfoVar3;
        hfo[] hfoVarArr = {hfoVar, hfoVar2, hfoVar3};
        b = hfoVarArr;
        c = new yra(hfoVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static hfo valueOf(String str) {
        return (hfo) Enum.valueOf(hfo.class, str);
    }

    public static hfo[] values() {
        return (hfo[]) b.clone();
    }
}
