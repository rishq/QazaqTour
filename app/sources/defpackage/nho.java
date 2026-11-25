package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class nho {
    public static final nho None;
    public static final nho PrivateLandFeature;
    public static final nho PublicLandFeature;
    public static final nho WildfireDetail;
    public static final /* synthetic */ nho[] b;
    public static final /* synthetic */ yra c;

    static {
        nho nhoVar = new nho("None", 0);
        None = nhoVar;
        nho nhoVar2 = new nho("PublicLandFeature", 1);
        PublicLandFeature = nhoVar2;
        nho nhoVar3 = new nho("PrivateLandFeature", 2);
        PrivateLandFeature = nhoVar3;
        nho nhoVar4 = new nho("WildfireDetail", 3);
        WildfireDetail = nhoVar4;
        nho[] nhoVarArr = {nhoVar, nhoVar2, nhoVar3, nhoVar4};
        b = nhoVarArr;
        c = new yra(nhoVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static nho valueOf(String str) {
        return (nho) Enum.valueOf(nho.class, str);
    }

    public static nho[] values() {
        return (nho[]) b.clone();
    }
}
