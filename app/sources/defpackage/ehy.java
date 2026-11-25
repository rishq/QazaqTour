package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class ehy {
    public static final ehy General;
    public static final ehy NoKeyLoad;
    public static final ehy NoReviewsOrWeather;
    public static final ehy NoSurfaceType;
    public static final /* synthetic */ ehy[] b;
    public static final /* synthetic */ yra c;

    static {
        ehy ehyVar = new ehy("NoSurfaceType", 0);
        NoSurfaceType = ehyVar;
        ehy ehyVar2 = new ehy("NoReviewsOrWeather", 1);
        NoReviewsOrWeather = ehyVar2;
        ehy ehyVar3 = new ehy("NoKeyLoad", 2);
        NoKeyLoad = ehyVar3;
        ehy ehyVar4 = new ehy("General", 3);
        General = ehyVar4;
        ehy[] ehyVarArr = {ehyVar, ehyVar2, ehyVar3, ehyVar4};
        b = ehyVarArr;
        c = new yra(ehyVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static ehy valueOf(String str) {
        return (ehy) Enum.valueOf(ehy.class, str);
    }

    public static ehy[] values() {
        return (ehy[]) b.clone();
    }
}
