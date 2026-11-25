package defpackage;

import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v18 np1[], still in use, count: 1, list:
  (r0v18 np1[]) from 0x0100: CONSTRUCTOR (r0v18 np1[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:257) call: yra.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
/* JADX INFO: loaded from: classes2.dex */
public final class np1 implements eaz {
    UpsellDrawerFragmentVideoStart("upsell_drawer_fragment_start"),
    UpgradeSheetFragmentVideoStart("upgrade_sheet_fragment_start"),
    UpsellDrawerFragmentStartIncludeAllConfigs("upsell_drawer_fragment_start_include_all_configs"),
    UpgradeSheetFragmentStartIncludeAllConfigs("upgrade_sheet_fragment_start_include_all_configs"),
    DownloadsFetch("downloads_fetch"),
    FeedFetch("feed_fetch"),
    TrailDetailsFetch("trail_details_fetch"),
    TrailCarouselLoad("trail_carousel_load"),
    TrailCarouselFetch("trail_carousel_fetch"),
    NavigatorLoad("navigator_load"),
    NavigatorLoadTrailDetails("navigator_load_trail_details"),
    NavigatorLoadSavedDownloads("navigator_load_saved_downloads"),
    NavigatorLoadMapDetails("navigator_load_map_details"),
    SavedListsFetch("lists_fetch"),
    ProfileHeaderFetch("profile_header_fetch"),
    RemoteListsFetch("3p_list_fetch"),
    ParksAlgoliaFetch("guides_landing_algolia_parks_fetch"),
    MemoryAssetEncoded("memory_asset_encoded");

    public static final /* synthetic */ yra e;
    public final String b;
    public Set c;

    static {
        e = new yra(np1VarArr);
    }

    public np1(String str) {
        super(str, i);
        this.b = str;
        this.c = ((mfy) new wd1((byte) 5).invoke(new mfy())).a;
    }

    public static wra getEntries() {
        return e;
    }

    public static np1 valueOf(String str) {
        return (np1) Enum.valueOf(np1.class, str);
    }

    public static np1[] values() {
        return (np1[]) d.clone();
    }

    @Override // defpackage.eaz
    public /* bridge */ ruw asSpanRoot() {
        return super.asSpanRoot();
    }

    @Override // defpackage.eaz
    /* JADX INFO: renamed from: getExpectedDuration-FghU774 */
    public /* bridge */ wu9 mo13getExpectedDurationFghU774() {
        return null;
    }

    @Override // defpackage.eaz
    public String getId() {
        return this.b;
    }

    @Override // defpackage.eaz
    public /* bridge */ int getInstance() {
        return 0;
    }

    @Override // defpackage.eaz
    public Set<nfy> getTargets() {
        return this.c;
    }

    public void setTargets(Set<? extends nfy> set) {
        set.getClass();
        this.c = set;
    }

    @Override // defpackage.eaz
    public /* bridge */ void startWith(ofy ofyVar, Function1<? super laz, Unit> function1) throws Exception {
        super.startWith(ofyVar, function1);
    }
}
