package defpackage;

import com.google.gson.annotations.SerializedName;
import com.mapbox.maps.interactions.standard.generated.StandardPoi;
import kotlin.Metadata;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001j\u0002\b\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Lgnb;", "", "Trail", "Area", "Poi", "AllTrails:explore-search-data"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class gnb {

    @SerializedName("area")
    public static final gnb Area;

    @SerializedName(StandardPoi.FEATURESET_ID)
    public static final gnb Poi;

    @SerializedName("trail")
    public static final gnb Trail;
    public static final /* synthetic */ gnb[] b;
    public static final /* synthetic */ yra c;

    static {
        gnb gnbVar = new gnb("Trail", 0);
        Trail = gnbVar;
        gnb gnbVar2 = new gnb("Area", 1);
        Area = gnbVar2;
        gnb gnbVar3 = new gnb("Poi", 2);
        Poi = gnbVar3;
        gnb[] gnbVarArr = {gnbVar, gnbVar2, gnbVar3};
        b = gnbVarArr;
        c = new yra(gnbVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static gnb valueOf(String str) {
        return (gnb) Enum.valueOf(gnb.class, str);
    }

    public static gnb[] values() {
        return (gnb[]) b.clone();
    }
}
