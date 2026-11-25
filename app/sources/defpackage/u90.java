package defpackage;

import com.alltrails.alltrails.R;
import java.util.Set;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 u90[], still in use, count: 1, list:
  (r0v1 u90[]) from 0x00a4: CONSTRUCTOR (r0v1 u90[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:165) call: yra.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
	at java.base/java.util.ArrayList.forEach(ArrayList.java:1597)
	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
	at jadx.core.utils.InsnRemover.removeAllAndUnbind(InsnRemover.java:257)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:187)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class u90 {
    Bathrooms(R.string.navigator_map_search_category_bathrooms, R.drawable.osm_toilet, luv.b("toilets"), en0.Bathrooms),
    WaterSources(R.string.navigator_map_search_category_water_sources, R.drawable.osm_drinking_water, luv.b("drinking_water"), en0.WaterSources),
    OvernightSpots(R.string.navigator_map_search_category_overnight_spots, R.drawable.osm_campsite, w52.a0(new String[]{"camp_site", "caravan_site"}), en0.OvernightSpots),
    Parking(R.string.navigator_map_search_category_parking, R.drawable.osm_parking, luv.b("parking"), en0.Parking),
    Information(R.string.navigator_map_search_category_information, R.drawable.osm_information, luv.b("information"), en0.Information),
    PicnicTable(R.string.navigator_map_search_category_picnic_table, R.drawable.osm_picnic_table, w52.a0(new String[]{"picnic_site", "picnic_table"}), en0.PicnicTables);

    public static final /* synthetic */ yra g;
    public final int b;
    public final int c;
    public final Set d;
    public final en0 e;

    static {
        g = new yra(u90VarArr);
    }

    public u90(int i, int i2, Set set, en0 en0Var) {
        super(str, i);
        this.b = i;
        this.c = i2;
        this.d = set;
        this.e = en0Var;
    }

    public static wra getEntries() {
        return g;
    }

    public static u90 valueOf(String str) {
        return (u90) Enum.valueOf(u90.class, str);
    }

    public static u90[] values() {
        return (u90[]) f.clone();
    }

    public final en0 getAnalyticsFilter() {
        return this.e;
    }

    public final int getIconRes() {
        return this.c;
    }

    public final Set<String> getOsmCategories() {
        return this.d;
    }

    public final int getTitleRes() {
        return this.b;
    }
}
