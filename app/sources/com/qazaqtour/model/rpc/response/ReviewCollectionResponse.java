package com.qazaqtour.model.rpc.response;

import com.qazaqtour.model.rpc.ErrorCollection;
import com.qazaqtour.model.rpc.Meta;
import com.google.gson.annotations.SerializedName;
import defpackage.fet;
import defpackage.oyr;
import defpackage.y9a;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0086\b\u0018\u0000 )2\u00020\u0001:\u0001)B;\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fJ\u0016\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0012\u0010\u0011\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0012\u0010\u0013\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0014JD\u0010\u0015\u001a\u00020\u00002\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\tHÆ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0018\u001a\u00020\u0017HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001b\u001a\u00020\u001aHÖ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u001a\u0010\u001f\u001a\u00020\u001e2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001f\u0010 R \u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010!\u001a\u0004\b\"\u0010\u000eR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010#\u001a\u0004\b$\u0010\u0010R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010%\u001a\u0004\b&\u0010\u0012R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\n\u0010'\u001a\u0004\b(\u0010\u0014¨\u0006*"}, d2 = {"Lcom/qazaqtour/model/rpc/response/ReviewCollectionResponse;", "", "", "Lfet;", "reviews", "Loyr;", "ratingsBreakdown", "Lcom/qazaqtour/model/rpc/Meta;", "meta", "Lcom/qazaqtour/model/rpc/ErrorCollection;", "errors", "<init>", "(Ljava/util/List;Loyr;Lcom/qazaqtour/model/rpc/Meta;Lcom/qazaqtour/model/rpc/ErrorCollection;)V", "component1", "()Ljava/util/List;", "component2", "()Loyr;", "component3", "()Lcom/qazaqtour/model/rpc/Meta;", "component4", "()Lcom/qazaqtour/model/rpc/ErrorCollection;", "copy", "(Ljava/util/List;Loyr;Lcom/qazaqtour/model/rpc/Meta;Lcom/qazaqtour/model/rpc/ErrorCollection;)Lcom/qazaqtour/model/rpc/response/ReviewCollectionResponse;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/util/List;", "getReviews", "Loyr;", "getRatingsBreakdown", "Lcom/qazaqtour/model/rpc/Meta;", "getMeta", "Lcom/qazaqtour/model/rpc/ErrorCollection;", "getErrors", "Companion", "base"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final /* data */ class ReviewCollectionResponse {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final ReviewCollectionResponse NONE = new ReviewCollectionResponse(null, null, null, null, 15, null);
    private final ErrorCollection errors;
    private final Meta meta;

    @SerializedName("ratings_breakdown")
    private final oyr ratingsBreakdown;

    @SerializedName("trail_reviews")
    private final List<fet> reviews;

    public ReviewCollectionResponse(List list, oyr oyrVar, Meta meta, ErrorCollection errorCollection, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? y9a.b : list, (i & 2) != 0 ? null : oyrVar, (i & 4) != 0 ? null : meta, (i & 8) != 0 ? null : errorCollection);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ReviewCollectionResponse copy$default(ReviewCollectionResponse reviewCollectionResponse, List list, oyr oyrVar, Meta meta, ErrorCollection errorCollection, int i, Object obj) {
        if ((i & 1) != 0) {
            list = reviewCollectionResponse.reviews;
        }
        if ((i & 2) != 0) {
            oyrVar = reviewCollectionResponse.ratingsBreakdown;
        }
        if ((i & 4) != 0) {
            meta = reviewCollectionResponse.meta;
        }
        if ((i & 8) != 0) {
            errorCollection = reviewCollectionResponse.errors;
        }
        return reviewCollectionResponse.copy(list, oyrVar, meta, errorCollection);
    }

    public static final ReviewCollectionResponse getNONE() {
        return INSTANCE.getNONE();
    }

    public final List<fet> component1() {
        return this.reviews;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final oyr getRatingsBreakdown() {
        return this.ratingsBreakdown;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Meta getMeta() {
        return this.meta;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final ErrorCollection getErrors() {
        return this.errors;
    }

    public final ReviewCollectionResponse copy(List<? extends fet> reviews, oyr ratingsBreakdown, Meta meta, ErrorCollection errors) {
        reviews.getClass();
        return new ReviewCollectionResponse(reviews, ratingsBreakdown, meta, errors);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ReviewCollectionResponse)) {
            return false;
        }
        ReviewCollectionResponse reviewCollectionResponse = (ReviewCollectionResponse) other;
        return Intrinsics.f(this.reviews, reviewCollectionResponse.reviews) && Intrinsics.f(this.ratingsBreakdown, reviewCollectionResponse.ratingsBreakdown) && Intrinsics.f(this.meta, reviewCollectionResponse.meta) && Intrinsics.f(this.errors, reviewCollectionResponse.errors);
    }

    public final ErrorCollection getErrors() {
        return this.errors;
    }

    public final Meta getMeta() {
        return this.meta;
    }

    public final oyr getRatingsBreakdown() {
        return this.ratingsBreakdown;
    }

    public final List<fet> getReviews() {
        return this.reviews;
    }

    public int hashCode() {
        int iHashCode = ((this.reviews.hashCode() * 31) + (this.ratingsBreakdown == null ? 0 : this.ratingsBreakdown.hashCode())) * 31;
        Meta meta = this.meta;
        int iHashCode2 = (iHashCode + (meta == null ? 0 : meta.hashCode())) * 31;
        ErrorCollection errorCollection = this.errors;
        return iHashCode2 + (errorCollection != null ? errorCollection.hashCode() : 0);
    }

    public String toString() {
        return "ReviewCollectionResponse(reviews=" + this.reviews + ", ratingsBreakdown=" + this.ratingsBreakdown + ", meta=" + this.meta + ", errors=" + this.errors + ")";
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R \u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004r\u0002\b\t¢\u0006\u000e\n\u0000\u0012\u0004\b\u0006\u0010\u0003\u001a\u0004\b\u0007\u0010\b¨\u0006\n"}, d2 = {"Lcom/qazaqtour/model/rpc/response/ReviewCollectionResponse$Companion;", "", "<init>", "()V", "NONE", "Lcom/qazaqtour/model/rpc/response/ReviewCollectionResponse;", "getNONE$annotations", "getNONE", "()Lcom/qazaqtour/model/rpc/response/ReviewCollectionResponse;", "Lkotlin/jvm/JvmStatic;", "base"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final ReviewCollectionResponse getNONE() {
            return ReviewCollectionResponse.NONE;
        }

        private Companion() {
        }

        public static /* synthetic */ void getNONE$annotations() {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ReviewCollectionResponse(List<? extends fet> list, oyr oyrVar, Meta meta, ErrorCollection errorCollection) {
        list.getClass();
        this.reviews = list;
        this.ratingsBreakdown = oyrVar;
        this.meta = meta;
        this.errors = errorCollection;
    }

    public ReviewCollectionResponse() {
        this(null, null, null, null, 15, null);
    }
}
