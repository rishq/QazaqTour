package defpackage;

import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u000f\b\u0086\u0081\u0002\u0018\u0000 \u00042\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0005B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000f¨\u0006\u0010"}, d2 = {"Lqlc;", "", "<init>", "(Ljava/lang/String;I)V", "Companion", "a", "Unknown", "ReviewCreated", "TrailPhotosUploaded", "TrailPhotosUploadedV1", "ActivityPhotosUploaded", "ActivityPhotosUploadedV1", "TrailCompleted", "ActivityCreated", "ListItemAdded", "ListItemAddedV1", "AllTrails.cmty:cmty-feed-service"}, k = 1, mv = {2, 4, 0}, xi = 48)
public enum qlc {
    Unknown,
    ReviewCreated,
    TrailPhotosUploaded,
    TrailPhotosUploadedV1,
    ActivityPhotosUploaded,
    ActivityPhotosUploadedV1,
    TrailCompleted,
    ActivityCreated,
    ListItemAdded,
    ListItemAddedV1;

    public static final String ACTIVITY_CREATED_API_VALUE = "activity:created";
    public static final String ACTIVITY_PHOTOS_UPLOADED_API_VALUE = "activity:photos:uploaded";
    public static final String ACTIVITY_PHOTOS_UPLOADED_API_VALUE_V1 = "activity:photos:uploaded:v1";
    public static final String LIST_ITEM_ADDED_API_VALUE = "list:item:added";
    public static final String LIST_ITEM_ADDED_V1_API_VALUE = "list:item:added:v1";
    public static final String REVIEW_CREATED_API_VALUE = "reviews:created";
    public static final String TRAIL_COMPLETED_API_VALUE = "trail:completed";
    public static final String TRAIL_PHOTOS_UPLOADED_API_VALUE = "trail:photos:uploaded";
    public static final String TRAIL_PHOTOS_UPLOADED_API_VALUE_V1 = "trail:photos:uploaded:v1";
    private static final /* synthetic */ wra $ENTRIES = ln1.O(values());

    public static wra getEntries() {
        return $ENTRIES;
    }
}
