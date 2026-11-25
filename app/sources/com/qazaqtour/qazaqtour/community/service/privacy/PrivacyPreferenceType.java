package com.qazaqtour.invalid.localmunity.service.privacy;

import defpackage.c7r;
import defpackage.d6e;
import defpackage.k530;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u0000 \r2\u00020\u0001:\r\u000e\u000f\u0010\u0011\u0012\u0013\u0014\u0015\u0016\u0017\u0018\u0019\u001aB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\r\u0010\u0007\u001a\u00020\u0000¢\u0006\u0004\b\u0007\u0010\bR\u0011\u0010\f\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b\n\u0010\u000b\u0082\u0001\f\u001b\u001c\u001d\u001e\u001f !\"#$%&¨\u0006'"}, d2 = {"Lcom/qazaqtour/qazaqtour/community/service/privacy/PrivacyPreferenceType;", "Ljava/io/Serializable;", "<init>", "()V", "", "isUserDefaultType", "()Z", "mapToDefaultType", "()Lcom/qazaqtour/qazaqtour/community/service/privacy/PrivacyPreferenceType;", "Lc7r;", "getPrivacyPreferenceDataType", "()Lc7r;", "privacyPreferenceDataType", "Companion", "None", "CommunityFollowerRequests", "YourCommunity", "ListsDefault", "List", "FavoritesList", "MapsDefault", "Map", "RecordingsDefault", "Recording", "CompletedTrailsDefault", "WaypointsDefault", "a", "Lcom/qazaqtour/qazaqtour/community/service/privacy/PrivacyPreferenceType$CommunityFollowerRequests;", "Lcom/qazaqtour/qazaqtour/community/service/privacy/PrivacyPreferenceType$CompletedTrailsDefault;", "Lcom/qazaqtour/qazaqtour/community/service/privacy/PrivacyPreferenceType$FavoritesList;", "Lcom/qazaqtour/qazaqtour/community/service/privacy/PrivacyPreferenceType$List;", "Lcom/qazaqtour/qazaqtour/community/service/privacy/PrivacyPreferenceType$ListsDefault;", "Lcom/qazaqtour/qazaqtour/community/service/privacy/PrivacyPreferenceType$Map;", "Lcom/qazaqtour/qazaqtour/community/service/privacy/PrivacyPreferenceType$MapsDefault;", "Lcom/qazaqtour/qazaqtour/community/service/privacy/PrivacyPreferenceType$None;", "Lcom/qazaqtour/qazaqtour/community/service/privacy/PrivacyPreferenceType$Recording;", "Lcom/qazaqtour/qazaqtour/community/service/privacy/PrivacyPreferenceType$RecordingsDefault;", "Lcom/qazaqtour/qazaqtour/community/service/privacy/PrivacyPreferenceType$WaypointsDefault;", "Lcom/qazaqtour/qazaqtour/community/service/privacy/PrivacyPreferenceType$YourCommunity;", "QazaqTour:privacy-level-domain"}, k = 1, mv = {2, 4, 0}, xi = 48)
public abstract class PrivacyPreferenceType implements Serializable {
    public static final String LEVEL_KEY = "privacy_preference_level";
    public static final String TYPE_KEY = "privacy_preference_type";
    private static final long serialVersionUID = 1;

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003Ê\u0001\u0002\b\u0005¨\u0006\u0004"}, d2 = {"Lcom/qazaqtour/qazaqtour/community/service/privacy/PrivacyPreferenceType$CommunityFollowerRequests;", "Lcom/qazaqtour/qazaqtour/community/service/privacy/PrivacyPreferenceType;", "<init>", "()V", "QazaqTour:privacy-level-domain", "Landroidx/annotation/Keep;"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final class CommunityFollowerRequests extends PrivacyPreferenceType {
        public static final CommunityFollowerRequests INSTANCE = new CommunityFollowerRequests();

        private CommunityFollowerRequests() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003Ê\u0001\u0002\b\u0005¨\u0006\u0004"}, d2 = {"Lcom/qazaqtour/qazaqtour/community/service/privacy/PrivacyPreferenceType$CompletedTrailsDefault;", "Lcom/qazaqtour/qazaqtour/community/service/privacy/PrivacyPreferenceType;", "<init>", "()V", "QazaqTour:privacy-level-domain", "Landroidx/annotation/Keep;"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final class CompletedTrailsDefault extends PrivacyPreferenceType {
        public static final CompletedTrailsDefault INSTANCE = new CompletedTrailsDefault();

        private CompletedTrailsDefault() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003Ê\u0001\u0002\b\u0005¨\u0006\u0004"}, d2 = {"Lcom/qazaqtour/qazaqtour/community/service/privacy/PrivacyPreferenceType$FavoritesList;", "Lcom/qazaqtour/qazaqtour/community/service/privacy/PrivacyPreferenceType;", "<init>", "()V", "QazaqTour:privacy-level-domain", "Landroidx/annotation/Keep;"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final class FavoritesList extends PrivacyPreferenceType {
        public static final FavoritesList INSTANCE = new FavoritesList();

        private FavoritesList() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003Ê\u0001\u0002\b\u0005¨\u0006\u0004"}, d2 = {"Lcom/qazaqtour/qazaqtour/community/service/privacy/PrivacyPreferenceType$ListsDefault;", "Lcom/qazaqtour/qazaqtour/community/service/privacy/PrivacyPreferenceType;", "<init>", "()V", "QazaqTour:privacy-level-domain", "Landroidx/annotation/Keep;"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final class ListsDefault extends PrivacyPreferenceType {
        public static final ListsDefault INSTANCE = new ListsDefault();

        private ListsDefault() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003Ê\u0001\u0002\b\u0005¨\u0006\u0004"}, d2 = {"Lcom/qazaqtour/qazaqtour/community/service/privacy/PrivacyPreferenceType$MapsDefault;", "Lcom/qazaqtour/qazaqtour/community/service/privacy/PrivacyPreferenceType;", "<init>", "()V", "QazaqTour:privacy-level-domain", "Landroidx/annotation/Keep;"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final class MapsDefault extends PrivacyPreferenceType {
        public static final MapsDefault INSTANCE = new MapsDefault();

        private MapsDefault() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003Ê\u0001\u0002\b\u0005¨\u0006\u0004"}, d2 = {"Lcom/qazaqtour/qazaqtour/community/service/privacy/PrivacyPreferenceType$None;", "Lcom/qazaqtour/qazaqtour/community/service/privacy/PrivacyPreferenceType;", "<init>", "()V", "QazaqTour:privacy-level-domain", "Landroidx/annotation/Keep;"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final class None extends PrivacyPreferenceType {
        public static final None INSTANCE = new None();

        private None() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003Ê\u0001\u0002\b\u0005¨\u0006\u0004"}, d2 = {"Lcom/qazaqtour/qazaqtour/community/service/privacy/PrivacyPreferenceType$RecordingsDefault;", "Lcom/qazaqtour/qazaqtour/community/service/privacy/PrivacyPreferenceType;", "<init>", "()V", "QazaqTour:privacy-level-domain", "Landroidx/annotation/Keep;"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final class RecordingsDefault extends PrivacyPreferenceType {
        public static final RecordingsDefault INSTANCE = new RecordingsDefault();

        private RecordingsDefault() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003Ê\u0001\u0002\b\u0005¨\u0006\u0004"}, d2 = {"Lcom/qazaqtour/qazaqtour/community/service/privacy/PrivacyPreferenceType$WaypointsDefault;", "Lcom/qazaqtour/qazaqtour/community/service/privacy/PrivacyPreferenceType;", "<init>", "()V", "QazaqTour:privacy-level-domain", "Landroidx/annotation/Keep;"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final class WaypointsDefault extends PrivacyPreferenceType {
        public static final WaypointsDefault INSTANCE = new WaypointsDefault();

        private WaypointsDefault() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003Ê\u0001\u0002\b\u0005¨\u0006\u0004"}, d2 = {"Lcom/qazaqtour/qazaqtour/community/service/privacy/PrivacyPreferenceType$YourCommunity;", "Lcom/qazaqtour/qazaqtour/community/service/privacy/PrivacyPreferenceType;", "<init>", "()V", "QazaqTour:privacy-level-domain", "Landroidx/annotation/Keep;"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final class YourCommunity extends PrivacyPreferenceType {
        public static final YourCommunity INSTANCE = new YourCommunity();

        private YourCommunity() {
            super(null);
        }
    }

    public /* synthetic */ PrivacyPreferenceType(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public final c7r getPrivacyPreferenceDataType() {
        return this instanceof CommunityFollowerRequests ? c7r.BooleanValue : c7r.Tiered;
    }

    public final boolean isUserDefaultType() {
        return (this instanceof CommunityFollowerRequests) || (this instanceof YourCommunity) || (this instanceof ListsDefault) || (this instanceof MapsDefault) || (this instanceof RecordingsDefault) || (this instanceof CompletedTrailsDefault) || (this instanceof WaypointsDefault);
    }

    public final PrivacyPreferenceType mapToDefaultType() {
        if (this instanceof CommunityFollowerRequests) {
            return CommunityFollowerRequests.INSTANCE;
        }
        if (this instanceof YourCommunity) {
            return YourCommunity.INSTANCE;
        }
        if ((this instanceof ListsDefault) || (this instanceof List) || (this instanceof FavoritesList)) {
            return ListsDefault.INSTANCE;
        }
        if ((this instanceof MapsDefault) || (this instanceof Map)) {
            return MapsDefault.INSTANCE;
        }
        if ((this instanceof RecordingsDefault) || (this instanceof Recording)) {
            return RecordingsDefault.INSTANCE;
        }
        if (this instanceof CompletedTrailsDefault) {
            return CompletedTrailsDefault.INSTANCE;
        }
        if (this instanceof WaypointsDefault) {
            return WaypointsDefault.INSTANCE;
        }
        k530.f("Missing type when mapping to default types");
        return null;
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u0000 \u00172\u00020\u0001:\u0001\u0018B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0015\u001a\u0004\b\u0016\u0010\u0007¨\u0006\u0019"}, d2 = {"Lcom/qazaqtour/qazaqtour/community/service/privacy/PrivacyPreferenceType$List;", "Lcom/qazaqtour/qazaqtour/community/service/privacy/PrivacyPreferenceType;", "", "localId", "<init>", "(J)V", "component1", "()J", "copy", "(J)Lcom/qazaqtour/qazaqtour/community/service/privacy/PrivacyPreferenceType$List;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "J", "getLocalId", "Companion", "a", "QazaqTour:privacy-level-domain"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final /* data */ class List extends PrivacyPreferenceType {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private final long localId;

        public List(long j) {
            super(null);
            this.localId = j;
        }

        public static /* synthetic */ List copy$default(List list, long j, int i, Object obj) {
            if ((i & 1) != 0) {
                j = list.localId;
            }
            return list.copy(j);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final long getLocalId() {
            return this.localId;
        }

        public final List copy(long localId) {
            return new List(localId);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof List) && this.localId == ((List) other).localId;
        }

        public final long getLocalId() {
            return this.localId;
        }

        public int hashCode() {
            return Long.hashCode(this.localId);
        }

        public String toString() {
            return d6e.j(this.localId, "List(localId=", ")");
        }

        /* JADX INFO: renamed from: com.qazaqtour.invalid.localmunity.service.privacy.PrivacyPreferenceType$List$a, reason: from kotlin metadata */
        /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final List getNO_ID() {
                return new List(0L);
            }

            private Companion() {
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u0000 \u00172\u00020\u0001:\u0001\u0018B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0015\u001a\u0004\b\u0016\u0010\u0007¨\u0006\u0019"}, d2 = {"Lcom/qazaqtour/qazaqtour/community/service/privacy/PrivacyPreferenceType$Map;", "Lcom/qazaqtour/qazaqtour/community/service/privacy/PrivacyPreferenceType;", "", "localId", "<init>", "(J)V", "component1", "()J", "copy", "(J)Lcom/qazaqtour/qazaqtour/community/service/privacy/PrivacyPreferenceType$Map;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "J", "getLocalId", "Companion", "a", "QazaqTour:privacy-level-domain"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final /* data */ class Map extends PrivacyPreferenceType {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private final long localId;

        public Map(long j) {
            super(null);
            this.localId = j;
        }

        public static /* synthetic */ Map copy$default(Map map, long j, int i, Object obj) {
            if ((i & 1) != 0) {
                j = map.localId;
            }
            return map.copy(j);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final long getLocalId() {
            return this.localId;
        }

        public final Map copy(long localId) {
            return new Map(localId);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Map) && this.localId == ((Map) other).localId;
        }

        public final long getLocalId() {
            return this.localId;
        }

        public int hashCode() {
            return Long.hashCode(this.localId);
        }

        public String toString() {
            return d6e.j(this.localId, "Map(localId=", ")");
        }

        /* JADX INFO: renamed from: com.qazaqtour.invalid.localmunity.service.privacy.PrivacyPreferenceType$Map$a, reason: from kotlin metadata */
        /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final Map getNO_ID() {
                return new Map(0L);
            }

            private Companion() {
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u0000 \u00172\u00020\u0001:\u0001\u0018B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0015\u001a\u0004\b\u0016\u0010\u0007¨\u0006\u0019"}, d2 = {"Lcom/qazaqtour/qazaqtour/community/service/privacy/PrivacyPreferenceType$Recording;", "Lcom/qazaqtour/qazaqtour/community/service/privacy/PrivacyPreferenceType;", "", "localId", "<init>", "(J)V", "component1", "()J", "copy", "(J)Lcom/qazaqtour/qazaqtour/community/service/privacy/PrivacyPreferenceType$Recording;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "J", "getLocalId", "Companion", "a", "QazaqTour:privacy-level-domain"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final /* data */ class Recording extends PrivacyPreferenceType {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private final long localId;

        public Recording(long j) {
            super(null);
            this.localId = j;
        }

        public static /* synthetic */ Recording copy$default(Recording recording, long j, int i, Object obj) {
            if ((i & 1) != 0) {
                j = recording.localId;
            }
            return recording.copy(j);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final long getLocalId() {
            return this.localId;
        }

        public final Recording copy(long localId) {
            return new Recording(localId);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Recording) && this.localId == ((Recording) other).localId;
        }

        public final long getLocalId() {
            return this.localId;
        }

        public int hashCode() {
            return Long.hashCode(this.localId);
        }

        public String toString() {
            return d6e.j(this.localId, "Recording(localId=", ")");
        }

        /* JADX INFO: renamed from: com.qazaqtour.invalid.localmunity.service.privacy.PrivacyPreferenceType$Recording$a, reason: from kotlin metadata */
        /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final Recording getNO_ID() {
                return new Recording(0L);
            }

            private Companion() {
            }
        }
    }

    private PrivacyPreferenceType() {
    }
}
