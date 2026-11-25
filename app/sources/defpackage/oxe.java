package defpackage;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v25 oxe[], still in use, count: 1, list:
  (r0v25 oxe[]) from 0x0154: CONSTRUCTOR (r0v25 oxe[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:341) call: yra.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
/* JADX INFO: loaded from: classes3.dex */
public final class oxe {
    FlyoverFragmentViewModel("FlyoverFragmentViewModel"),
    GetSupportedMapTypesUseCase("GetSupportedMapTypesUseCase"),
    MapDownloadProviderLoadMapByTrailId("MapDownloadProviderLoadMapByTrailId"),
    MapDownloadProviderOnMapLoaded("MapDownloadProviderOnMapLoaded"),
    RecorderContentManagerMapLocalIdPresent("RecorderContentManagerMapLocalIdPresent"),
    RecorderContentManagerShouldRunVerifier("RecorderContentManagerShouldRunVerifier"),
    RecorderContentManagerTrailRemoteIdPresent("RecorderContentManagerTrailRemoteIdPresent"),
    RecordingDetailViewModel("RecordingDetailViewModel"),
    SavedActivity("SavedActivity"),
    TrailDetailsExtendedPhotoListFragment("TrailDetailsExtendedPhotoListFragment"),
    TrailDetailsPhotoFragment("TrailDetailsPhotoFragment"),
    TrailSourceUseCase("TrailSourceUseCase"),
    DownloadListUseCase("DownloadListUseCase"),
    GetTrailCanonicalMapFromTrailCanonicalId("GetTrailCanonicalMapFromTrailCanonicalId"),
    GetNearbyTrailsLoad("GetNearbyTrailsLoad"),
    NearbyTrailsOverlayMapController("GetNearbyTrailsOverlayMapController"),
    ListMapViewViewModel("ListMapViewViewModel"),
    ListWorker("ListWorker"),
    LoadFullListFromNetwork("LoadFullListFromNetwork"),
    MapWorker("MapWorker"),
    MultiDayRouteSegments("MultiDayRouteSegments"),
    GetMarkersUseCase("GetMarkersUseCase"),
    CustomRoutesRepository("CustomRoutesRepository"),
    IsBackpackingTrailUseCase("IsBackpackingTrailUseCase"),
    TrailActivityCardViewStateMapper("TrailActivityCardViewStateMapper"),
    UnknownCaller("UnknownCaller");

    public static final /* synthetic */ yra d;
    public final String b;

    static {
        d = new yra(oxeVarArr);
    }

    public oxe(String str) {
        super(str, i);
        this.b = str;
    }

    public static wra getEntries() {
        return d;
    }

    public static oxe valueOf(String str) {
        return (oxe) Enum.valueOf(oxe.class, str);
    }

    public static oxe[] values() {
        return (oxe[]) c.clone();
    }

    public final String getKey() {
        return this.b;
    }
}
