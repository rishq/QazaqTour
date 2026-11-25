package defpackage;

import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IndexedValue;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000È\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b#\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u001f\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0010\b\u0017\u0018\u0000 ä\u00012\u00020\u0001:\u0006å\u0001æ\u0001ç\u0001B\u0011\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0000¢\u0006\u0004\b\u0003\u0010\u0004B\t\b\u0016¢\u0006\u0004\b\u0003\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\bJ\u000f\u0010\n\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\n\u0010\bJ\r\u0010\u000b\u001a\u00020\u0006¢\u0006\u0004\b\u000b\u0010\bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0013\u001a\u00020\u00062\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\r\u0010\u0015\u001a\u00020\u0006¢\u0006\u0004\b\u0015\u0010\bR\"\u0010\u0017\u001a\u00020\u00168\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\"\u0010\u001d\u001a\u00020\u00168\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u0018\u001a\u0004\b\u001e\u0010\u001a\"\u0004\b\u001f\u0010\u001cR$\u0010 \u001a\u0004\u0018\u00010\f8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\"\u0010\u000e\"\u0004\b#\u0010$R\u0018\u0010%\u001a\u0004\u0018\u00010\u00168\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b%\u0010&R$\u0010'\u001a\u0004\u0018\u00010\f8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b'\u0010!\u001a\u0004\b(\u0010\u000e\"\u0004\b)\u0010$R$\u0010*\u001a\u0004\u0018\u00010\f8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b*\u0010!\u001a\u0004\b+\u0010\u000e\"\u0004\b,\u0010$R$\u0010-\u001a\u0004\u0018\u00010\f8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b-\u0010!\u001a\u0004\b.\u0010\u000e\"\u0004\b/\u0010$R$\u00100\u001a\u0004\u0018\u00010\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b0\u0010!\u001a\u0004\b1\u0010\u000e\"\u0004\b2\u0010$R*\u00104\u001a\u00020\f2\u0006\u00103\u001a\u00020\f8\u0006@FX\u0087\u000e¢\u0006\u0012\n\u0004\b4\u0010!\u001a\u0004\b5\u0010\u000e\"\u0004\b6\u0010$R*\u00107\u001a\u00020\f2\u0006\u00103\u001a\u00020\f8F@BX\u0087\u000e¢\u0006\u0012\n\u0004\b7\u0010!\u0012\u0004\b9\u0010\u0005\u001a\u0004\b8\u0010\u000eR$\u0010;\u001a\u0004\u0018\u00010:8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b;\u0010<\u001a\u0004\b=\u0010>\"\u0004\b?\u0010@R$\u0010B\u001a\u0004\u0018\u00010A8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\bB\u0010C\u001a\u0004\bD\u0010E\"\u0004\bF\u0010GR$\u0010I\u001a\u0004\u0018\u00010H8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bI\u0010J\u001a\u0004\bK\u0010L\"\u0004\bM\u0010NR(\u0010Q\u001a\b\u0012\u0004\u0012\u00020P0O8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\bQ\u0010R\u001a\u0004\bS\u0010T\"\u0004\bU\u0010VR(\u0010X\u001a\b\u0012\u0004\u0012\u00020W0O8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\bX\u0010R\u001a\u0004\bY\u0010T\"\u0004\bZ\u0010VR(\u0010\\\u001a\b\u0012\u0004\u0012\u00020[0O8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\\\u0010R\u001a\u0004\b]\u0010T\"\u0004\b^\u0010VR(\u0010`\u001a\b\u0012\u0004\u0012\u00020_0O8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b`\u0010R\u001a\u0004\ba\u0010T\"\u0004\bb\u0010VR(\u0010d\u001a\b\u0012\u0004\u0012\u00020c0O8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\bd\u0010R\u001a\u0004\be\u0010T\"\u0004\bf\u0010VR(\u0010h\u001a\b\u0012\u0004\u0012\u00020g0O8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bh\u0010R\u001a\u0004\bi\u0010T\"\u0004\bj\u0010VR\"\u0010k\u001a\u00020\u00168\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\bk\u0010\u0018\u001a\u0004\bl\u0010\u001a\"\u0004\bm\u0010\u001cR\"\u0010o\u001a\u00020n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bo\u0010p\u001a\u0004\bq\u0010r\"\u0004\bs\u0010tR\"\u0010u\u001a\u00020\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bu\u0010v\u001a\u0004\bw\u0010\u0011\"\u0004\bx\u0010yR%\u0010{\u001a\u0004\u0018\u00010z8\u0006@\u0006X\u0086\u000e¢\u0006\u0013\n\u0004\b{\u0010|\u001a\u0004\b}\u0010~\"\u0005\b\u007f\u0010\u0080\u0001R&\u0010\u0081\u0001\u001a\u00020\u000f8\u0006@\u0006X\u0087\u000e¢\u0006\u0015\n\u0005\b\u0081\u0001\u0010v\u001a\u0005\b\u0082\u0001\u0010\u0011\"\u0005\b\u0083\u0001\u0010yR,\u0010\u0085\u0001\u001a\u0005\u0018\u00010\u0084\u00018\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0006\b\u0085\u0001\u0010\u0086\u0001\u001a\u0006\b\u0087\u0001\u0010\u0088\u0001\"\u0006\b\u0089\u0001\u0010\u008a\u0001R,\u0010\u008c\u0001\u001a\u0005\u0018\u00010\u008b\u00018\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0006\b\u008c\u0001\u0010\u008d\u0001\u001a\u0006\b\u008e\u0001\u0010\u008f\u0001\"\u0006\b\u0090\u0001\u0010\u0091\u0001R(\u0010\u0092\u0001\u001a\u0004\u0018\u00010\f8\u0006@\u0006X\u0087\u000e¢\u0006\u0015\n\u0005\b\u0092\u0001\u0010!\u001a\u0005\b\u0093\u0001\u0010\u000e\"\u0005\b\u0094\u0001\u0010$RA\u0010\u0095\u0001\u001a\u000b\u0012\u0005\u0012\u00030\u0084\u0001\u0018\u00010O2\u0010\u0010\u0095\u0001\u001a\u000b\u0012\u0005\u0012\u00030\u0084\u0001\u0018\u00010O8\u0006@FX\u0086\u000e¢\u0006\u0015\n\u0005\b\u0095\u0001\u0010R\u001a\u0005\b\u0096\u0001\u0010T\"\u0005\b\u0097\u0001\u0010VR#\u0010\u0098\u0001\u001a\b\u0012\u0004\u0012\u00020\f0O8\u0006X\u0087\u0004¢\u0006\u000e\n\u0005\b\u0098\u0001\u0010R\u001a\u0005\b\u0099\u0001\u0010TR(\u0010\u009a\u0001\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\b\u009a\u0001\u0010\u009b\u0001\u001a\u0005\b\u009c\u0001\u0010\b\"\u0006\b\u009d\u0001\u0010\u009e\u0001R(\u0010\u009f\u0001\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\b\u009f\u0001\u0010\u009b\u0001\u001a\u0005\b \u0001\u0010\b\"\u0006\b¡\u0001\u0010\u009e\u0001R(\u0010¢\u0001\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\b¢\u0001\u0010\u009b\u0001\u001a\u0005\b£\u0001\u0010\b\"\u0006\b¤\u0001\u0010\u009e\u0001R(\u0010¥\u0001\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\b¥\u0001\u0010\u009b\u0001\u001a\u0005\b¦\u0001\u0010\b\"\u0006\b§\u0001\u0010\u009e\u0001R&\u0010¨\u0001\u001a\u00020\u000f8\u0006@\u0006X\u0087\u000e¢\u0006\u0015\n\u0005\b¨\u0001\u0010v\u001a\u0005\b©\u0001\u0010\u0011\"\u0005\bª\u0001\u0010yR,\u0010¬\u0001\u001a\u0005\u0018\u00010«\u00018\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0006\b¬\u0001\u0010\u00ad\u0001\u001a\u0006\b®\u0001\u0010¯\u0001\"\u0006\b°\u0001\u0010±\u0001R&\u0010²\u0001\u001a\u00020\u00168\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b²\u0001\u0010\u0018\u001a\u0005\b³\u0001\u0010\u001a\"\u0005\b´\u0001\u0010\u001cR/\u0010¶\u0001\u001a\u000b\u0012\u0004\u0012\u00020\f\u0018\u00010µ\u00018\u0006@\u0006X\u0087\u000e¢\u0006\u0015\n\u0005\b¶\u0001\u0010R\u001a\u0005\b·\u0001\u0010T\"\u0005\b¸\u0001\u0010VR0\u0010º\u0001\u001a\f\u0012\u0005\u0012\u00030¹\u0001\u0018\u00010µ\u00018\u0006@\u0006X\u0087\u000e¢\u0006\u0015\n\u0005\bº\u0001\u0010R\u001a\u0005\b»\u0001\u0010T\"\u0005\b¼\u0001\u0010VR6\u0010½\u0001\u001a\u000b\u0012\u0004\u0012\u00020\f\u0018\u00010µ\u00018\u0006@\u0006X\u0087\u000e¢\u0006\u001c\n\u0005\b½\u0001\u0010R\u0012\u0005\bÀ\u0001\u0010\u0005\u001a\u0005\b¾\u0001\u0010T\"\u0005\b¿\u0001\u0010VR7\u0010Â\u0001\u001a\f\u0012\u0005\u0012\u00030Á\u0001\u0018\u00010µ\u00018\u0006@\u0006X\u0087\u000e¢\u0006\u001c\n\u0005\bÂ\u0001\u0010R\u0012\u0005\bÅ\u0001\u0010\u0005\u001a\u0005\bÃ\u0001\u0010T\"\u0005\bÄ\u0001\u0010VR3\u0010Ç\u0001\u001a\u0005\u0018\u00010Æ\u00018\u0006@\u0006X\u0087\u000e¢\u0006\u001f\n\u0006\bÇ\u0001\u0010È\u0001\u0012\u0005\bÍ\u0001\u0010\u0005\u001a\u0006\bÉ\u0001\u0010Ê\u0001\"\u0006\bË\u0001\u0010Ì\u0001R2\u0010Î\u0001\u001a\u0004\u0018\u00010\u000f8\u0006@\u0006X\u0087\u000e¢\u0006\u001f\n\u0006\bÎ\u0001\u0010Ï\u0001\u0012\u0005\bÔ\u0001\u0010\u0005\u001a\u0006\bÐ\u0001\u0010Ñ\u0001\"\u0006\bÒ\u0001\u0010Ó\u0001R(\u0010Õ\u0001\u001a\u0004\u0018\u00010\f8\u0006@\u0006X\u0087\u000e¢\u0006\u0015\n\u0005\bÕ\u0001\u0010!\u001a\u0005\bÖ\u0001\u0010\u000e\"\u0005\b×\u0001\u0010$R0\u0010Ù\u0001\u001a\f\u0012\u0005\u0012\u00030Ø\u0001\u0018\u00010µ\u00018\u0006@\u0006X\u0087\u000e¢\u0006\u0015\n\u0005\bÙ\u0001\u0010R\u001a\u0005\bÚ\u0001\u0010T\"\u0005\bÛ\u0001\u0010VR'\u0010Þ\u0001\u001a\u00020\u00162\u0006\u00103\u001a\u00020\u00168F@FX\u0086\u000e¢\u0006\u000e\u001a\u0005\bÜ\u0001\u0010\u001a\"\u0005\bÝ\u0001\u0010\u001cR\u001c\u0010à\u0001\u001a\u000b\u0012\u0004\u0012\u00020\f\u0018\u00010µ\u00018F¢\u0006\u0007\u001a\u0005\bß\u0001\u0010TR\u001a\u0010â\u0001\u001a\t\u0012\u0004\u0012\u00020\f0µ\u00018F¢\u0006\u0007\u001a\u0005\bá\u0001\u0010TR\u0013\u0010ã\u0001\u001a\u00020\u00068F¢\u0006\u0007\u001a\u0005\bã\u0001\u0010\b¨\u0006è\u0001"}, d2 = {"Lb40;", "", b40.PRESENTATION_TYPE_MAP, "<init>", "(Lb40;)V", "()V", "", "hasRoutesOrTracks", "()Z", "isV2Map", "isCustomRoute", "originalMapIdIsNotSet", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "obj", "equals", "(Ljava/lang/Object;)Z", "hasPopulatedRoutes", "", "localId", "J", "getLocalId", "()J", "setLocalId", "(J)V", "remoteId", "getRemoteId", "setRemoteId", "presentationType", "Ljava/lang/String;", "getPresentationType", "setPresentationType", "(Ljava/lang/String;)V", "nullableTrailId", "Ljava/lang/Long;", "name", "getName", "setName", "description", "getDescription", "setDescription", "descriptionSource", "getDescriptionSource", "setDescriptionSource", "slug", "getSlug", "setSlug", "value", "dataUid", "getDataUid", "setDataUid", "data_uid", "getData_uid", "getData_uid$annotations", "Lk8j;", "location", "Lk8j;", "getLocation", "()Lk8j;", "setLocation", "(Lk8j;)V", "Lej3;", "bounds", "Lej3;", "getBounds", "()Lej3;", "setBounds", "(Lej3;)V", "Lwq10;", "user", "Lwq10;", "getUser", "()Lwq10;", "setUser", "(Lwq10;)V", "", "Lxwt;", "routes", "Ljava/util/List;", "getRoutes", "()Ljava/util/List;", "setRoutes", "(Ljava/util/List;)V", "Labz;", "tracks", "getTracks", "setTracks", "Lnz1;", "areas", "getAreas", "setAreas", "Lonh;", "labels", "getLabels", "setLabels", "Lzq20;", "waypoints", "getWaypoints", "setWaypoints", "La8k;", "mapPhotos", "getMapPhotos", "setMapPhotos", "originalMapId", "getOriginalMapId", "setOriginalMapId", "Li2l;", "metadata", "Li2l;", "getMetadata", "()Li2l;", "setMetadata", "(Li2l;)V", "detailLevel", "I", "getDetailLevel", "setDetailLevel", "(I)V", "Lyxw;", "splits", "Lyxw;", "getSplits", "()Lyxw;", "setSplits", "(Lyxw;)V", "rating", "getRating", "setRating", "Lggz;", ggz.ACTIVITY, "Lggz;", "getActivity", "()Lggz;", "setActivity", "(Lggz;)V", "Lcck;", "mapSummaryStats", "Lcck;", "getMapSummaryStats", "()Lcck;", "setMapSummaryStats", "(Lcck;)V", "reviewComment", "getReviewComment", "setReviewComment", "obstacles", "getObstacles", "setObstacles", "obstacleUids", "getObstacleUids", "markedForSync", "Z", "getMarkedForSync", "setMarkedForSync", "(Z)V", r020.MARKED_FOR_DELETION_COLUMN, "getMarkedForDeletion", "setMarkedForDeletion", "doNotDelete", "getDoNotDelete", "setDoNotDelete", "navigatorDoNotDelete", "getNavigatorDoNotDelete", "setNavigatorDoNotDelete", "photoCount", "getPhotoCount", "setPhotoCount", "Lcom/qazaqtour/qazaqtour/community/service/privacy/a;", "privacyLevel", "Lcom/qazaqtour/qazaqtour/community/service/privacy/a;", "getPrivacyLevel", "()Lcom/qazaqtour/qazaqtour/community/service/privacy/a;", "setPrivacyLevel", "(Lcom/qazaqtour/qazaqtour/community/service/privacy/a;)V", "profilePhotoId", "getProfilePhotoId", "setProfilePhotoId", "", "ratingReasonUids", "getRatingReasonUids", "setRatingReasonUids", "Lr9k;", "ratingAttributes", "getRatingAttributes", "setRatingAttributes", "trailInfoUids", "getTrailInfoUids", "setTrailInfoUids", "getTrailInfoUids$annotations", "Lk0k;", "infoAttributes", "getInfoAttributes", "setInfoAttributes", "getInfoAttributes$annotations", "Ls9k;", "reportedIssue", "Ls9k;", "getReportedIssue", "()Ls9k;", "setReportedIssue", "(Ls9k;)V", "getReportedIssue$annotations", "difficulty", "Ljava/lang/Integer;", "getDifficulty", "()Ljava/lang/Integer;", "setDifficulty", "(Ljava/lang/Integer;)V", "getDifficulty$annotations", "attribution", "getAttribution", "setAttribution", "Lro5;", "conditionReportResponses", "getConditionReportResponses", "setConditionReportResponses", "getTrailId", "setTrailId", "trailId", "getCombinedRatingReasonUids", "combinedRatingReasonUids", "getCombinedParkingConditionUids", "combinedParkingConditionUids", "isRecording", "Companion", "b", "c", "a", "QazaqTour.infra:infra-network-model"}, k = 1, mv = {2, 4, 0}, xi = 48)
public class b40 {
    public static final n5n NONE = new n5n();
    public static final String PRESENTATION_TYPE_MAP = "map";
    public static final String PRESENTATION_TYPE_TRACK = "track";
    public static final long SUGGEST_NEW_TRAIL = -1;
    public static final long serialVersionUID = 1;

    @iuj
    private ggz activity;

    @iuj
    private List<nz1> areas;

    @SerializedName("attribution")
    private String attribution;

    @iuj
    private ej3 bounds;

    @SerializedName("condition_reports")
    @iuj
    private List<ro5> conditionReportResponses;

    @iuj
    private String dataUid;

    @SerializedName("data_uid")
    @iuj
    private String data_uid;

    @iuj
    private String description;

    @SerializedName("description_source")
    private String descriptionSource;
    private int detailLevel;

    @SerializedName("difficulty")
    @iuj
    private Integer difficulty;
    private boolean doNotDelete;

    @SerializedName("infoAttributes")
    private List<k0k> infoAttributes;

    @iuj
    private List<onh> labels;
    private long localId;

    @iuj
    private k8j location;
    private List<a8k> mapPhotos;

    @SerializedName("summaryStats")
    private cck mapSummaryStats;
    private boolean markedForDeletion;
    private boolean markedForSync;
    private i2l metadata;

    @iuj
    private String name;
    private boolean navigatorDoNotDelete;

    @SerializedName("trailId")
    @iuj
    private Long nullableTrailId;

    @SerializedName("obstacle_uids")
    @iuj
    private final List<String> obstacleUids;
    private List<ggz> obstacles;

    @SerializedName("originalAtMapId")
    @iuj
    private long originalMapId;

    @SerializedName("photoCount")
    private int photoCount;

    @iuj
    private String presentationType;

    @SerializedName("contentPrivacy")
    @iuj
    private com.qazaqtour.invalid.localmunity.service.privacy.a privacyLevel;
    private long profilePhotoId;

    @iuj
    private int rating;

    @SerializedName("ratingAttributes")
    private List<r9k> ratingAttributes;

    @SerializedName("trailRatingUids")
    @iuj
    private List<String> ratingReasonUids;

    @SerializedName("id")
    private long remoteId;

    @SerializedName("reportedIssue")
    @iuj
    private s9k reportedIssue;

    @SerializedName("comment")
    @iuj
    private String reviewComment;

    @iuj
    private List<xwt> routes;
    private String slug;
    private yxw splits;

    @iuj
    private List<abz> tracks;

    @SerializedName("trailInfoUids")
    @iuj
    private List<String> trailInfoUids;
    private wq10 user;

    @iuj
    private List<zq20> waypoints;

    /* JADX WARN: Code duplicated, block: B:16:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:25:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:34:0x0135  */
    /* JADX WARN: Code duplicated, block: B:43:0x0174  */
    public b40(b40 b40Var) {
        xwt[] xwtVarArr;
        abz[] abzVarArr;
        nz1[] nz1VarArr;
        onh[] onhVarArr;
        ArrayList arrayList;
        b40Var.getClass();
        String strF = rr4.f();
        this.dataUid = strF;
        this.data_uid = strF;
        this.routes = new ArrayList();
        this.tracks = new ArrayList();
        this.areas = new ArrayList();
        this.labels = new ArrayList();
        this.waypoints = new ArrayList();
        this.mapPhotos = new ArrayList();
        this.metadata = new i2l(null, null, null, null, null, 31, null);
        this.obstacles = new ArrayList();
        this.obstacleUids = new ArrayList();
        this.presentationType = b40Var.presentationType;
        setTrailId(b40Var.getTrailId());
        this.name = b40Var.name;
        this.description = b40Var.description;
        this.descriptionSource = b40Var.descriptionSource;
        k8j k8jVar = b40Var.location;
        if (k8jVar != null) {
            this.location = new k8j(k8jVar);
        }
        ej3 ej3Var = b40Var.bounds;
        if (ej3Var != null) {
            this.bounds = new ej3(ej3Var);
        }
        List<xwt> list = b40Var.routes;
        if (list != null) {
            List<xwt> list2 = list;
            ArrayList arrayList2 = new ArrayList(jz4.q(10, list2));
            Iterator<T> it = list2.iterator();
            while (it.hasNext()) {
                arrayList2.add(new xwt((xwt) it.next()));
            }
            xwtVarArr = (xwt[]) arrayList2.toArray(new xwt[0]);
            xwtVarArr = xwtVarArr == null ? new xwt[0] : xwtVarArr;
        }
        this.routes = iz4.l(Arrays.copyOf(xwtVarArr, xwtVarArr.length));
        List<abz> list3 = b40Var.tracks;
        if (list3 != null) {
            List<abz> list4 = list3;
            ArrayList arrayList3 = new ArrayList(jz4.q(10, list4));
            Iterator<T> it2 = list4.iterator();
            while (it2.hasNext()) {
                arrayList3.add(new abz((abz) it2.next()));
            }
            abzVarArr = (abz[]) arrayList3.toArray(new abz[0]);
            abzVarArr = abzVarArr == null ? new abz[0] : abzVarArr;
        }
        this.tracks = iz4.l(Arrays.copyOf(abzVarArr, abzVarArr.length));
        List<nz1> list5 = b40Var.areas;
        if (list5 != null) {
            List<nz1> list6 = list5;
            ArrayList arrayList4 = new ArrayList(jz4.q(10, list6));
            Iterator<T> it3 = list6.iterator();
            while (it3.hasNext()) {
                arrayList4.add(new nz1((nz1) it3.next()));
            }
            nz1VarArr = (nz1[]) arrayList4.toArray(new nz1[0]);
            nz1VarArr = nz1VarArr == null ? new nz1[0] : nz1VarArr;
        }
        this.areas = iz4.l(Arrays.copyOf(nz1VarArr, nz1VarArr.length));
        List<onh> list7 = b40Var.labels;
        if (list7 != null) {
            List<onh> list8 = list7;
            ArrayList arrayList5 = new ArrayList(jz4.q(10, list8));
            Iterator<T> it4 = list8.iterator();
            while (it4.hasNext()) {
                arrayList5.add(new onh((onh) it4.next()));
            }
            onhVarArr = (onh[]) arrayList5.toArray(new onh[0]);
            onhVarArr = onhVarArr == null ? new onh[0] : onhVarArr;
        }
        this.labels = iz4.l(Arrays.copyOf(onhVarArr, onhVarArr.length));
        List<zq20> list9 = b40Var.waypoints;
        if (list9 != null) {
            u52 u52VarT0 = CollectionsKt.T0(list9);
            ArrayList arrayList6 = new ArrayList(jz4.q(10, u52VarT0));
            Iterator it5 = u52VarT0.iterator();
            while (true) {
                s3 s3Var = (s3) it5;
                if (!((Iterator) s3Var.d).hasNext()) {
                    break;
                }
                IndexedValue indexedValue = (IndexedValue) s3Var.next();
                zq20 zq20Var = new zq20((zq20) indexedValue.b);
                zq20Var.setOrder(indexedValue.a);
                arrayList6.add(zq20Var);
            }
            arrayList = new ArrayList(arrayList6);
        } else {
            arrayList = new ArrayList();
        }
        this.waypoints = arrayList;
        this.originalMapId = b40Var.remoteId;
        String string = UUID.randomUUID().toString();
        string.getClass();
        setDataUid(string);
        cck cckVar = b40Var.mapSummaryStats;
        this.mapSummaryStats = cckVar != null ? cck.copy$default(cckVar, null, null, null, null, null, null, null, null, null, null, 1023, null) : null;
        this.profilePhotoId = b40Var.profilePhotoId;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !getClass().equals(obj.getClass())) {
            return false;
        }
        b40 b40Var = (b40) obj;
        if (this.localId != b40Var.localId || this.remoteId != b40Var.remoteId || !Intrinsics.f(this.routes, b40Var.routes) || this.waypoints.size() != b40Var.waypoints.size() || this.mapPhotos.size() != b40Var.mapPhotos.size()) {
            return false;
        }
        int size = this.waypoints.size();
        for (int i = 0; i < size; i++) {
            if (!Intrinsics.f(this.waypoints.get(i), b40Var.waypoints.get(i))) {
                return false;
            }
        }
        List<a8k> list = this.mapPhotos;
        list.getClass();
        int size2 = list.size();
        for (int i2 = 0; i2 < size2; i2++) {
            List<a8k> list2 = this.mapPhotos;
            list2.getClass();
            a8k a8kVar = list2.get(i2);
            List<a8k> list3 = b40Var.mapPhotos;
            list3.getClass();
            if (!Intrinsics.f(a8kVar, list3.get(i2))) {
                return false;
            }
        }
        return true;
    }

    public final ggz getActivity() {
        return this.activity;
    }

    public final List<nz1> getAreas() {
        return this.areas;
    }

    public final String getAttribution() {
        return this.attribution;
    }

    public final ej3 getBounds() {
        return this.bounds;
    }

    public final List<String> getCombinedParkingConditionUids() {
        List<String> arrayList = this.trailInfoUids;
        if (arrayList == null) {
            List<k0k> list = this.infoAttributes;
            if (list != null) {
                arrayList = new ArrayList<>();
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    String uid = ((k0k) it.next()).getUid();
                    if (uid != null) {
                        arrayList.add(uid);
                    }
                }
            } else {
                arrayList = null;
            }
            if (arrayList == null) {
                return y9a.b;
            }
        }
        return arrayList;
    }

    public final List<String> getCombinedRatingReasonUids() {
        List<String> list = this.ratingReasonUids;
        if (list != null) {
            return list;
        }
        List<r9k> list2 = this.ratingAttributes;
        if (list2 == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = list2.iterator();
        while (it.hasNext()) {
            String uid = ((r9k) it.next()).getUid();
            if (uid != null) {
                arrayList.add(uid);
            }
        }
        return arrayList;
    }

    public final List<ro5> getConditionReportResponses() {
        return this.conditionReportResponses;
    }

    public final String getDataUid() {
        return this.dataUid;
    }

    public final String getData_uid() {
        return this.dataUid;
    }

    public final String getDescription() {
        return this.description;
    }

    public final String getDescriptionSource() {
        return this.descriptionSource;
    }

    public final int getDetailLevel() {
        return this.detailLevel;
    }

    public final Integer getDifficulty() {
        return this.difficulty;
    }

    public final boolean getDoNotDelete() {
        return this.doNotDelete;
    }

    public final List<k0k> getInfoAttributes() {
        return this.infoAttributes;
    }

    public final List<onh> getLabels() {
        return this.labels;
    }

    public final long getLocalId() {
        return this.localId;
    }

    public final k8j getLocation() {
        return this.location;
    }

    public final List<a8k> getMapPhotos() {
        return this.mapPhotos;
    }

    public final cck getMapSummaryStats() {
        return this.mapSummaryStats;
    }

    public final boolean getMarkedForDeletion() {
        return this.markedForDeletion;
    }

    public final boolean getMarkedForSync() {
        return this.markedForSync;
    }

    public final i2l getMetadata() {
        return this.metadata;
    }

    public final String getName() {
        return this.name;
    }

    public final boolean getNavigatorDoNotDelete() {
        return this.navigatorDoNotDelete;
    }

    public final List<String> getObstacleUids() {
        return this.obstacleUids;
    }

    public final List<ggz> getObstacles() {
        return this.obstacles;
    }

    public final long getOriginalMapId() {
        return this.originalMapId;
    }

    public final int getPhotoCount() {
        return this.photoCount;
    }

    public final String getPresentationType() {
        return this.presentationType;
    }

    public final com.qazaqtour.invalid.localmunity.service.privacy.a getPrivacyLevel() {
        return this.privacyLevel;
    }

    public final long getProfilePhotoId() {
        return this.profilePhotoId;
    }

    public final int getRating() {
        return this.rating;
    }

    public final List<r9k> getRatingAttributes() {
        return this.ratingAttributes;
    }

    public final List<String> getRatingReasonUids() {
        return this.ratingReasonUids;
    }

    public final long getRemoteId() {
        return this.remoteId;
    }

    public final s9k getReportedIssue() {
        return this.reportedIssue;
    }

    public final String getReviewComment() {
        return this.reviewComment;
    }

    public final List<xwt> getRoutes() {
        return this.routes;
    }

    public final String getSlug() {
        return this.slug;
    }

    public final yxw getSplits() {
        return this.splits;
    }

    public final List<abz> getTracks() {
        return this.tracks;
    }

    public final long getTrailId() {
        Long l = this.nullableTrailId;
        if (l != null) {
            return l.longValue();
        }
        return 0L;
    }

    public final List<String> getTrailInfoUids() {
        return this.trailInfoUids;
    }

    public final wq10 getUser() {
        return this.user;
    }

    public final List<zq20> getWaypoints() {
        return this.waypoints;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0043 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:17:0x0044 A[RETURN] */
    public final boolean hasPopulatedRoutes() {
        Object obj;
        Object next;
        Iterator<T> it = this.routes.iterator();
        do {
            obj = null;
            if (it.hasNext()) {
                next = it.next();
                List<bci> lineSegments = ((xwt) next).getLineSegments();
                lineSegments.getClass();
                for (Object obj2 : lineSegments) {
                    vtq polyline = ((bci) obj2).getPolyline();
                    if (polyline != null && polyline.hasPopulatedPointsData()) {
                        obj = obj2;
                        break;
                    }
                }
            }
            if (obj != null) {
                return true;
            }
            return false;
        } while (obj == null);
        obj = next;
        if (obj != null) {
            return true;
        }
        return false;
    }

    public final boolean hasRoutesOrTracks() {
        return (this.routes.isEmpty() && this.tracks.isEmpty()) ? false : true;
    }

    public int hashCode() {
        long j = this.localId;
        return ((((int) (j ^ (j >>> 32))) + 31) * 31) + ((int) ((this.remoteId >>> 32) ^ this.remoteId));
    }

    @v39
    public final boolean isCustomRoute() {
        return getTrailId() <= 0 && Intrinsics.f(this.presentationType, PRESENTATION_TYPE_MAP) && !this.routes.isEmpty() && this.tracks.isEmpty();
    }

    public final boolean isRecording() {
        return Intrinsics.f(this.presentationType, "track");
    }

    public final boolean isV2Map() {
        return (!isCustomRoute() && this.ratingReasonUids == null && this.trailInfoUids == null && this.infoAttributes == null && this.reportedIssue == null) ? false : true;
    }

    public final boolean originalMapIdIsNotSet() {
        return this.originalMapId <= 0;
    }

    public final void setActivity(ggz ggzVar) {
        this.activity = ggzVar;
    }

    public final void setAreas(List<nz1> list) {
        list.getClass();
        this.areas = list;
    }

    public final void setAttribution(String str) {
        this.attribution = str;
    }

    public final void setBounds(ej3 ej3Var) {
        this.bounds = ej3Var;
    }

    public final void setConditionReportResponses(List<ro5> list) {
        this.conditionReportResponses = list;
    }

    public final void setDataUid(String str) {
        str.getClass();
        this.dataUid = str;
        this.data_uid = str;
    }

    public final void setDescription(String str) {
        this.description = str;
    }

    public final void setDescriptionSource(String str) {
        this.descriptionSource = str;
    }

    public final void setDetailLevel(int i) {
        this.detailLevel = i;
    }

    public final void setDifficulty(Integer num) {
        this.difficulty = num;
    }

    public final void setDoNotDelete(boolean z) {
        this.doNotDelete = z;
    }

    public final void setInfoAttributes(List<k0k> list) {
        this.infoAttributes = list;
    }

    public final void setLabels(List<onh> list) {
        list.getClass();
        this.labels = list;
    }

    public final void setLocalId(long j) {
        this.localId = j;
    }

    public final void setLocation(k8j k8jVar) {
        this.location = k8jVar;
    }

    public final void setMapPhotos(List<a8k> list) {
        list.getClass();
        this.mapPhotos = list;
    }

    public final void setMapSummaryStats(cck cckVar) {
        this.mapSummaryStats = cckVar;
    }

    public final void setMarkedForDeletion(boolean z) {
        this.markedForDeletion = z;
    }

    public final void setMarkedForSync(boolean z) {
        this.markedForSync = z;
    }

    public final void setMetadata(i2l i2lVar) {
        i2lVar.getClass();
        this.metadata = i2lVar;
    }

    public final void setName(String str) {
        this.name = str;
    }

    public final void setNavigatorDoNotDelete(boolean z) {
        this.navigatorDoNotDelete = z;
    }

    public final void setObstacles(List<ggz> list) {
        this.obstacles = list;
        this.obstacleUids.clear();
        if (list != null) {
            for (ggz ggzVar : list) {
                if (ggzVar != null) {
                    List<String> list2 = this.obstacleUids;
                    String uid = ggzVar.getUid();
                    uid.getClass();
                    list2.add(uid);
                }
            }
        }
    }

    public final void setOriginalMapId(long j) {
        this.originalMapId = j;
    }

    public final void setPhotoCount(int i) {
        this.photoCount = i;
    }

    public final void setPresentationType(String str) {
        this.presentationType = str;
    }

    public final void setPrivacyLevel(com.qazaqtour.invalid.localmunity.service.privacy.a aVar) {
        this.privacyLevel = aVar;
    }

    public final void setProfilePhotoId(long j) {
        this.profilePhotoId = j;
    }

    public final void setRating(int i) {
        this.rating = i;
    }

    public final void setRatingAttributes(List<r9k> list) {
        this.ratingAttributes = list;
    }

    public final void setRatingReasonUids(List<String> list) {
        this.ratingReasonUids = list;
    }

    public final void setRemoteId(long j) {
        this.remoteId = j;
    }

    public final void setReportedIssue(s9k s9kVar) {
        this.reportedIssue = s9kVar;
    }

    public final void setReviewComment(String str) {
        this.reviewComment = str;
    }

    public final void setRoutes(List<xwt> list) {
        list.getClass();
        this.routes = list;
    }

    public final void setSlug(String str) {
        this.slug = str;
    }

    public final void setSplits(yxw yxwVar) {
        this.splits = yxwVar;
    }

    public final void setTracks(List<abz> list) {
        list.getClass();
        this.tracks = list;
    }

    public final void setTrailId(long j) {
        if (j == 0) {
            this.nullableTrailId = null;
        } else {
            this.nullableTrailId = Long.valueOf(j);
        }
    }

    public final void setTrailInfoUids(List<String> list) {
        this.trailInfoUids = list;
    }

    public final void setUser(wq10 wq10Var) {
        this.user = wq10Var;
    }

    public final void setWaypoints(List<zq20> list) {
        list.getClass();
        this.waypoints = list;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("Map [localId=");
        sb.append(this.localId);
        sb.append(", remoteId=");
        sb.append(this.remoteId);
        sb.append(", presentationType=");
        sb.append(this.presentationType);
        sb.append(", trailId=");
        sb.append(getTrailId());
        sb.append(", name=");
        sb.append(this.name);
        sb.append(", description=");
        sb.append(this.description);
        sb.append(", slug=");
        sb.append(this.slug);
        sb.append(", location=");
        sb.append(this.location);
        sb.append(", bounds=");
        sb.append(this.bounds);
        sb.append(", user=");
        sb.append(this.user);
        sb.append(", routes=");
        sb.append(this.routes);
        sb.append(", tracks=");
        sb.append(this.tracks);
        sb.append(", areas=");
        sb.append(this.areas);
        sb.append(", labels=");
        sb.append(this.labels);
        sb.append(", waypoints=");
        sb.append(this.waypoints);
        sb.append(", mapPhotos=");
        sb.append(this.mapPhotos);
        sb.append(", originalAtMapId=");
        sb.append(this.originalMapId);
        sb.append(", dataUid=");
        sb.append(this.dataUid);
        sb.append(", metadata=");
        sb.append(this.metadata);
        sb.append(", photoCount=" + this.photoCount);
        sb.append(", privacyLevel=");
        sb.append(this.privacyLevel);
        sb.append(", activity=" + this.activity);
        sb.append("]");
        return sb.toString();
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    /* JADX INFO: loaded from: classes4.dex */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\n\b\u0087@\u0018\u0000 \u00162\u00020\u0001:\u0002\u0017\u0018B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\t\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\r\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0012\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\u0088\u0001\u0003\u0092\u0001\u00020\u0002¨\u0006\u0019"}, d2 = {"Lb40$c;", "", "", "id", "constructor-impl", "(J)J", "", "toString-impl", "(J)Ljava/lang/String;", "toString", "", "hashCode-impl", "(J)I", "hashCode", "other", "", "equals-impl", "(JLjava/lang/Object;)Z", "equals", "J", "getId", "()J", "Companion", "a", "b", "QazaqTour.infra:infra-network-model"}, k = 1, mv = {2, 4, 0}, xi = 48)
    @lmv
    public static final class c {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private final long id;

        /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
        public static final /* synthetic */ class a implements zhe {
            public static final a INSTANCE;
            private static final emv descriptor;

            static {
                a aVar = new a();
                INSTANCE = aVar;
                cmg cmgVar = new cmg("com.qazaqtour.model.QazaqTourMap.RowId", aVar);
                cmgVar.k("id", false);
                descriptor = cmgVar;
            }

            private a() {
            }

            @Override // defpackage.zhe
            public final egh[] childSerializers() {
                return new egh[]{ojj.a};
            }

            @Override // defpackage.egh
            public /* bridge */ /* synthetic */ Object deserialize(xh8 xh8Var) {
                return c.m29boximpl(m36deserialize5kgNINk(xh8Var));
            }

            /* JADX INFO: renamed from: deserialize-5kgNINk, reason: not valid java name */
            public final long m36deserialize5kgNINk(xh8 xh8Var) {
                xh8Var.getClass();
                return c.m30constructorimpl(xh8Var.m(descriptor).o());
            }

            @Override // defpackage.egh
            public final emv getDescriptor() {
                return descriptor;
            }

            @Override // defpackage.egh
            public /* bridge */ /* synthetic */ void serialize(taa taaVar, Object obj) {
                m37serializevfag5WE(taaVar, ((c) obj).m35unboximpl());
            }

            /* JADX INFO: renamed from: serialize-vfag5WE, reason: not valid java name */
            public final void m37serializevfag5WE(taa taaVar, long j) {
                taaVar.getClass();
                taa taaVarI = taaVar.i(descriptor);
                if (taaVarI == null) {
                    return;
                }
                taaVarI.r(j);
            }

            @Override // defpackage.zhe
            public /* bridge */ egh[] typeParametersSerializers() {
                return isg.f;
            }
        }

        private /* synthetic */ c(long j) {
            this.id = j;
        }

        /* JADX INFO: renamed from: box-impl, reason: not valid java name */
        public static final /* synthetic */ c m29boximpl(long j) {
            return new c(j);
        }

        /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
        public static boolean m31equalsimpl(long j, Object obj) {
            return (obj instanceof c) && j == ((c) obj).m35unboximpl();
        }

        /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
        public static final boolean m32equalsimpl0(long j, long j2) {
            return j == j2;
        }

        /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
        public static int m33hashCodeimpl(long j) {
            return Long.hashCode(j);
        }

        /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
        public static String m34toStringimpl(long j) {
            return d6e.j(j, "RowId(id=", ")");
        }

        public boolean equals(Object obj) {
            return m31equalsimpl(this.id, obj);
        }

        public final long getId() {
            return this.id;
        }

        public int hashCode() {
            return m33hashCodeimpl(this.id);
        }

        public String toString() {
            return m34toStringimpl(this.id);
        }

        /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
        public final /* synthetic */ long m35unboximpl() {
            return this.id;
        }

        /* JADX INFO: renamed from: b40$c$b, reason: from kotlin metadata */
        /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final egh serializer() {
                return a.INSTANCE;
            }

            private Companion() {
            }
        }

        /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
        public static long m30constructorimpl(long j) {
            return j;
        }
    }

    public static /* synthetic */ void getData_uid$annotations() {
    }

    public static /* synthetic */ void getDifficulty$annotations() {
    }

    public static /* synthetic */ void getInfoAttributes$annotations() {
    }

    public static /* synthetic */ void getReportedIssue$annotations() {
    }

    public static /* synthetic */ void getTrailInfoUids$annotations() {
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    /* JADX INFO: loaded from: classes3.dex */
    public static final class a {
        private final long id;

        private /* synthetic */ a(long j) {
            this.id = j;
        }

        /* JADX INFO: renamed from: box-impl, reason: not valid java name */
        public static final /* synthetic */ a m22boximpl(long j) {
            return new a(j);
        }

        /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
        public static boolean m24equalsimpl(long j, Object obj) {
            return (obj instanceof a) && j == ((a) obj).m28unboximpl();
        }

        /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
        public static final boolean m25equalsimpl0(long j, long j2) {
            return j == j2;
        }

        /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
        public static int m26hashCodeimpl(long j) {
            return Long.hashCode(j);
        }

        /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
        public static String m27toStringimpl(long j) {
            return d6e.j(j, "CanonicalId(id=", ")");
        }

        public boolean equals(Object obj) {
            return m24equalsimpl(this.id, obj);
        }

        public final long getId() {
            return this.id;
        }

        public int hashCode() {
            return m26hashCodeimpl(this.id);
        }

        public String toString() {
            return m27toStringimpl(this.id);
        }

        /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
        public final /* synthetic */ long m28unboximpl() {
            return this.id;
        }

        /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
        public static long m23constructorimpl(long j) {
            return j;
        }
    }

    public b40() {
        String strF = rr4.f();
        this.dataUid = strF;
        this.data_uid = strF;
        this.routes = new ArrayList();
        this.tracks = new ArrayList();
        this.areas = new ArrayList();
        this.labels = new ArrayList();
        this.waypoints = new ArrayList();
        this.mapPhotos = new ArrayList();
        this.metadata = new i2l(null, null, null, null, null, 31, null);
        this.obstacles = new ArrayList();
        this.obstacleUids = new ArrayList();
    }
}
