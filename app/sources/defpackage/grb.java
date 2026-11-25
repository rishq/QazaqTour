package defpackage;

import com.appsflyer.AdRevenueScheme;
import com.google.gson.annotations.SerializedName;
import com.mapbox.maps.interactions.standard.generated.StandardPoi;
import io.ktor.http.LinkHeader;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0003R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\r\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\f¨\u0006\u000e"}, d2 = {"Lgrb;", "Ljrb;", "", "a", "Ljava/lang/Long;", "getId", "()Ljava/lang/Long;", "id", "Lgrb$a;", "b", "Lgrb$a;", "getType", "()Lgrb$a;", LinkHeader.Parameters.Type, "QazaqTour:explore-search-data"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final /* data */ class grb implements jrb {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @SerializedName("id")
    private final Long id;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @SerializedName("placeType")
    private final a type;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001j\u0002\b\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lgrb$a;", "", "City", "State", "Country", "Area", "Poi", "QazaqTour:explore-search-data"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final class a {

        @SerializedName("area")
        public static final a Area;

        @SerializedName("city")
        public static final a City;

        @SerializedName(AdRevenueScheme.COUNTRY)
        public static final a Country;

        @SerializedName(StandardPoi.FEATURESET_ID)
        public static final a Poi;

        @SerializedName("state")
        public static final a State;
        public static final /* synthetic */ a[] b;
        public static final /* synthetic */ yra c;

        static {
            a aVar = new a("City", 0);
            City = aVar;
            a aVar2 = new a("State", 1);
            State = aVar2;
            a aVar3 = new a("Country", 2);
            Country = aVar3;
            a aVar4 = new a("Area", 3);
            Area = aVar4;
            a aVar5 = new a("Poi", 4);
            Poi = aVar5;
            a[] aVarArr = {aVar, aVar2, aVar3, aVar4, aVar5};
            b = aVarArr;
            c = new yra(aVarArr);
        }

        public static wra getEntries() {
            return c;
        }

        public static a valueOf(String str) {
            return (a) Enum.valueOf(a.class, str);
        }

        public static a[] values() {
            return (a[]) b.clone();
        }
    }

    public grb(Long l, a aVar) {
        this.id = l;
        this.type = aVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof grb)) {
            return false;
        }
        grb grbVar = (grb) obj;
        return Intrinsics.f(this.id, grbVar.id) && this.type == grbVar.type;
    }

    public final int hashCode() {
        return ((this.id == null ? 0 : this.id.hashCode()) * 31) + (this.type != null ? this.type.hashCode() : 0);
    }

    public final String toString() {
        return "Place(id=" + this.id + ", type=" + this.type + ")";
    }
}
