package com.alltrails.invalid.localmunity.service.feed.models;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import com.google.gson.annotations.SerializedName;
import defpackage.blc;
import defpackage.fbu;
import defpackage.hza;
import defpackage.rr4;
import defpackage.u;
import defpackage.uz5;
import defpackage.y36;
import defpackage.znc;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0005\r\u000e\u000f\u0010\u0011B\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\f\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b\n\u0010\u000b\u0082\u0001\u0005\u0012\u0013\u0014\u0015\u0016¨\u0006\u0017"}, d2 = {"Lcom/alltrails/alltrails/community/service/feed/models/a;", "", "Lznc;", "sectionType", "<init>", "(Lznc;)V", "Lznc;", "getSectionType", "()Lznc;", "", "getUniqueId", "()Ljava/lang/String;", "uniqueId", "b", DateTokenConverter.CONVERTER_KEY, "a", "c", "e", "Lcom/alltrails/alltrails/community/service/feed/models/a$a;", "Lcom/alltrails/alltrails/community/service/feed/models/a$b;", "Lcom/alltrails/alltrails/community/service/feed/models/a$c;", "Lcom/alltrails/alltrails/community/service/feed/models/a$d;", "Lcom/alltrails/alltrails/community/service/feed/models/a$e;", "cmty-general"}, k = 1, mv = {2, 4, 0}, xi = 48)
public abstract class a {
    public static final int $stable = 8;

    @SerializedName("section_type")
    private final znc sectionType;

    /* JADX INFO: renamed from: com.alltrails.invalid.localmunity.service.feed.models.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    /* JADX INFO: loaded from: classes2.dex */
    public static final class C0030a extends a {
        public static final int $stable = 0;
        private final String cursor;
        private final boolean dismissible;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0030a(String str, boolean z) {
            super(znc.FeedEmptyCTA, null);
            str.getClass();
            this.cursor = str;
            this.dismissible = z;
        }

        public static /* synthetic */ C0030a copy$default(C0030a c0030a, String str, boolean z, int i, Object obj) {
            if ((i & 1) != 0) {
                str = c0030a.cursor;
            }
            if ((i & 2) != 0) {
                z = c0030a.dismissible;
            }
            return c0030a.copy(str, z);
        }

        public final String component1() {
            return this.cursor;
        }

        public final boolean component2() {
            return this.dismissible;
        }

        public final C0030a copy(String str, boolean z) {
            str.getClass();
            return new C0030a(str, z);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C0030a)) {
                return false;
            }
            C0030a c0030a = (C0030a) obj;
            return Intrinsics.f(this.cursor, c0030a.cursor) && this.dismissible == c0030a.dismissible;
        }

        public final String getCursor() {
            return this.cursor;
        }

        public final boolean getDismissible() {
            return this.dismissible;
        }

        public int hashCode() {
            return Boolean.hashCode(this.dismissible) + (this.cursor.hashCode() * 31);
        }

        public String toString() {
            return "FeedEmptyCta(cursor=" + this.cursor + ", dismissible=" + this.dismissible + ")";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    /* JADX INFO: loaded from: classes2.dex */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ$\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000e\u0010\tJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0017\u001a\u0004\b\u0018\u0010\tR\u001a\u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0019\u001a\u0004\b\u001a\u0010\u000b¨\u0006\u001b"}, d2 = {"Lcom/alltrails/alltrails/community/service/feed/models/a$b;", "Lcom/alltrails/alltrails/community/service/feed/models/a;", "", "cursor", "Lblc;", "feedItemData", "<init>", "(Ljava/lang/String;Lblc;)V", "component1", "()Ljava/lang/String;", "component2", "()Lblc;", "copy", "(Ljava/lang/String;Lblc;)Lcom/alltrails/alltrails/community/service/feed/models/a$b;", "toString", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getCursor", "Lblc;", "getFeedItemData", "cmty-general"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final /* data */ class b extends a {
        public static final int $stable = 8;
        private final String cursor;

        @SerializedName("itemData")
        private final blc feedItemData;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(String str, blc blcVar) {
            super(znc.FeedItem, null);
            str.getClass();
            blcVar.getClass();
            this.cursor = str;
            this.feedItemData = blcVar;
        }

        public static /* synthetic */ b copy$default(b bVar, String str, blc blcVar, int i, Object obj) {
            if ((i & 1) != 0) {
                str = bVar.cursor;
            }
            if ((i & 2) != 0) {
                blcVar = bVar.feedItemData;
            }
            return bVar.copy(str, blcVar);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getCursor() {
            return this.cursor;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final blc getFeedItemData() {
            return this.feedItemData;
        }

        public final b copy(String cursor, blc feedItemData) {
            cursor.getClass();
            feedItemData.getClass();
            return new b(cursor, feedItemData);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof b)) {
                return false;
            }
            b bVar = (b) other;
            return Intrinsics.f(this.cursor, bVar.cursor) && Intrinsics.f(this.feedItemData, bVar.feedItemData);
        }

        public final String getCursor() {
            return this.cursor;
        }

        public final blc getFeedItemData() {
            return this.feedItemData;
        }

        public int hashCode() {
            return this.feedItemData.hashCode() + (this.cursor.hashCode() * 31);
        }

        public String toString() {
            return "FeedItem(cursor=" + this.cursor + ", feedItemData=" + this.feedItemData + ")";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    /* JADX INFO: loaded from: classes2.dex */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\u000bJ\u0016\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ4\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u000bJ\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001a\u001a\u0004\b\u001b\u0010\u000bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u001a\u001a\u0004\b\u001c\u0010\u000bR \u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u001d\u001a\u0004\b\u001e\u0010\u000e¨\u0006\u001f"}, d2 = {"Lcom/alltrails/alltrails/community/service/feed/models/a$c;", "Lcom/alltrails/alltrails/community/service/feed/models/a;", "", "cursor", "recommendationType", "", "Lcom/alltrails/alltrails/community/service/feed/models/b$a;", "featuredTrails", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "()Ljava/util/List;", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)Lcom/alltrails/alltrails/community/service/feed/models/a$c;", "toString", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getCursor", "getRecommendationType", "Ljava/util/List;", "getFeaturedTrails", "cmty-general"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final /* data */ class c extends a {
        public static final int $stable = 8;
        private final String cursor;

        @SerializedName("trails")
        private final List<com.alltrails.invalid.localmunity.service.feed.models.b.a> featuredTrails;
        private final String recommendationType;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(String str, String str2, List<com.alltrails.invalid.localmunity.service.feed.models.b.a> list) {
            super(znc.RecommendedContent, null);
            str.getClass();
            str2.getClass();
            list.getClass();
            this.cursor = str;
            this.recommendationType = str2;
            this.featuredTrails = list;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ c copy$default(c cVar, String str, String str2, List list, int i, Object obj) {
            if ((i & 1) != 0) {
                str = cVar.cursor;
            }
            if ((i & 2) != 0) {
                str2 = cVar.recommendationType;
            }
            if ((i & 4) != 0) {
                list = cVar.featuredTrails;
            }
            return cVar.copy(str, str2, list);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getCursor() {
            return this.cursor;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getRecommendationType() {
            return this.recommendationType;
        }

        public final List<com.alltrails.invalid.localmunity.service.feed.models.b.a> component3() {
            return this.featuredTrails;
        }

        public final c copy(String cursor, String recommendationType, List<com.alltrails.invalid.localmunity.service.feed.models.b.a> featuredTrails) {
            cursor.getClass();
            recommendationType.getClass();
            featuredTrails.getClass();
            return new c(cursor, recommendationType, featuredTrails);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof c)) {
                return false;
            }
            c cVar = (c) other;
            return Intrinsics.f(this.cursor, cVar.cursor) && Intrinsics.f(this.recommendationType, cVar.recommendationType) && Intrinsics.f(this.featuredTrails, cVar.featuredTrails);
        }

        public final String getCursor() {
            return this.cursor;
        }

        public final List<com.alltrails.invalid.localmunity.service.feed.models.b.a> getFeaturedTrails() {
            return this.featuredTrails;
        }

        public final String getRecommendationType() {
            return this.recommendationType;
        }

        public int hashCode() {
            return this.featuredTrails.hashCode() + fbu.a(this.cursor.hashCode() * 31, 31, this.recommendationType);
        }

        public String toString() {
            String str = this.cursor;
            String str2 = this.recommendationType;
            return u.l(")", rr4.w("RecommendedContent(cursor=", str, ", recommendationType=", str2, ", featuredTrails="), this.featuredTrails);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    /* JADX INFO: loaded from: classes2.dex */
    public static final class d extends a {
        public static final int $stable = 8;
        private final y36 contactUploads;
        private final String cursor;
        private final String sectionTitle;
        private final List<uz5> suggestions;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(String str, String str2, List<uz5> list, y36 y36Var) {
            super(znc.FollowSuggestion, null);
            str.getClass();
            str2.getClass();
            list.getClass();
            y36Var.getClass();
            this.cursor = str;
            this.sectionTitle = str2;
            this.suggestions = list;
            this.contactUploads = y36Var;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ d copy$default(d dVar, String str, String str2, List list, y36 y36Var, int i, Object obj) {
            if ((i & 1) != 0) {
                str = dVar.cursor;
            }
            if ((i & 2) != 0) {
                str2 = dVar.sectionTitle;
            }
            if ((i & 4) != 0) {
                list = dVar.suggestions;
            }
            if ((i & 8) != 0) {
                y36Var = dVar.contactUploads;
            }
            return dVar.copy(str, str2, list, y36Var);
        }

        public final String component1() {
            return this.cursor;
        }

        public final String component2() {
            return this.sectionTitle;
        }

        public final List<uz5> component3() {
            return this.suggestions;
        }

        public final y36 component4() {
            return this.contactUploads;
        }

        public final d copy(String str, String str2, List<uz5> list, y36 y36Var) {
            str.getClass();
            str2.getClass();
            list.getClass();
            y36Var.getClass();
            return new d(str, str2, list, y36Var);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof d)) {
                return false;
            }
            d dVar = (d) obj;
            return Intrinsics.f(this.cursor, dVar.cursor) && Intrinsics.f(this.sectionTitle, dVar.sectionTitle) && Intrinsics.f(this.suggestions, dVar.suggestions) && Intrinsics.f(this.contactUploads, dVar.contactUploads);
        }

        public final y36 getContactUploads() {
            return this.contactUploads;
        }

        public final String getCursor() {
            return this.cursor;
        }

        public final String getSectionTitle() {
            return this.sectionTitle;
        }

        public final List<uz5> getSuggestions() {
            return this.suggestions;
        }

        public int hashCode() {
            return this.contactUploads.hashCode() + fbu.b(fbu.a(this.cursor.hashCode() * 31, 31, this.sectionTitle), 31, this.suggestions);
        }

        public String toString() {
            String str = this.cursor;
            String str2 = this.sectionTitle;
            List<uz5> list = this.suggestions;
            y36 y36Var = this.contactUploads;
            StringBuilder sbW = rr4.w("SuggestedFollows(cursor=", str, ", sectionTitle=", str2, ", suggestions=");
            sbW.append(list);
            sbW.append(", contactUploads=");
            sbW.append(y36Var);
            sbW.append(")");
            return sbW.toString();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    /* JADX INFO: loaded from: classes2.dex */
    public static final class e extends a {
        public static final int $stable = 0;
        public static final e INSTANCE = new e();

        private e() {
            super(znc.Unknown, null);
        }
    }

    private a(znc zncVar) {
        this.sectionType = zncVar;
    }

    public final znc getSectionType() {
        return this.sectionType;
    }

    public final String getUniqueId() {
        int iC = hza.C(this);
        if (iC == 0) {
            return ((b) this).getCursor();
        }
        if (iC == 1) {
            return ((d) this).getCursor();
        }
        if (iC != 2) {
            return iC != 3 ? "" : ((c) this).getCursor();
        }
        return ((C0030a) this).getCursor();
    }

    public /* synthetic */ a(znc zncVar, DefaultConstructorMarker defaultConstructorMarker) {
        this(zncVar);
    }
}
