package com.alltrails.alltrails.apiclient;

import com.mapbox.maps.MapboxMap;
import defpackage.a52;
import defpackage.bl5;
import defpackage.c6e;
import defpackage.d6e;
import defpackage.egh;
import defpackage.emv;
import defpackage.f2i;
import defpackage.gdx;
import defpackage.itr;
import defpackage.jg3;
import defpackage.k530;
import defpackage.lmv;
import defpackage.mb20;
import defpackage.myh;
import defpackage.ojj;
import defpackage.pmv;
import defpackage.pqp;
import defpackage.qba;
import defpackage.rr4;
import defpackage.xvh;
import defpackage.y9a;
import io.ktor.http.LinkHeader;
import java.util.List;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\bf\u0018\u00002\u00020\u0001:\u0005\u000b\f\r\u000e\u000fJ2\u0010\t\u001a\u00020\b2\b\b\u0001\u0010\u0003\u001a\u00020\u00022\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u0006H§@¢\u0006\u0004\b\t\u0010\nø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0010À\u0006\u0001"}, d2 = {"Lcom/alltrails/alltrails/apiclient/EndpointUserPhotosByUuid;", "", "Lmb20;", "userUuid", "", MapboxMap.QFE_LIMIT, "", "nextPageCursor", "Lcom/alltrails/alltrails/apiclient/EndpointUserPhotosByUuid$Response;", "getUserPhotos", "(Lmb20;Ljava/lang/Integer;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Response", "Photo", "User", "Metadata", "PageInfo", "app"}, k = 1, mv = {2, 4, 0}, xi = 48)
public interface EndpointUserPhotosByUuid {
    static /* synthetic */ Object getUserPhotos$default(EndpointUserPhotosByUuid endpointUserPhotosByUuid, mb20 mb20Var, Integer num, String str, Continuation continuation, int i, Object obj) {
        if (obj != null) {
            k530.o("Super calls with default arguments not supported in this target, function: getUserPhotos");
            return null;
        }
        if ((i & 2) != 0) {
            num = null;
        }
        if ((i & 4) != 0) {
            str = null;
        }
        return endpointUserPhotosByUuid.getUserPhotos(mb20Var, num, str, continuation);
    }

    @c6e("v4/users/{userUuid}/photos")
    Object getUserPhotos(@pqp("userUuid") mb20 mb20Var, @itr(MapboxMap.QFE_LIMIT) Integer num, @itr("after") String str, Continuation<? super Response> continuation);

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @kotlin.Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u0000 #2\u00020\u0001:\u0002$#B\u0013\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005B%\b\u0010\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u0004\u0010\nJ'\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0012\u0010\u0014\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u001c\u0010\u0016\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0015J\u0010\u0010\u0019\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u001a\u0010\u001d\u001a\u00020\u001c2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001d\u0010\u001eR\"\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0003\u0010\u001f\u0012\u0004\b!\u0010\"\u001a\u0004\b \u0010\u0015¨\u0006%"}, d2 = {"Lcom/alltrails/alltrails/apiclient/EndpointUserPhotosByUuid$Metadata;", "", "", "created", "<init>", "(Ljava/lang/String;)V", "", "seen0", "Lpmv;", "serializationConstructorMarker", "(ILjava/lang/String;Lpmv;)V", "self", "Lbl5;", "output", "Lemv;", "serialDesc", "", "write$Self$app", "(Lcom/alltrails/alltrails/apiclient/EndpointUserPhotosByUuid$Metadata;Lbl5;Lemv;)V", "write$Self", "component1", "()Ljava/lang/String;", "copy", "(Ljava/lang/String;)Lcom/alltrails/alltrails/apiclient/EndpointUserPhotosByUuid$Metadata;", "toString", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getCreated", "getCreated$annotations", "()V", "Companion", "$serializer", "app"}, k = 1, mv = {2, 4, 0}, xi = 48)
    @lmv
    public static final /* data */ class Metadata {
        public static final int $stable = 0;

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private final String created;

        public /* synthetic */ Metadata(int i, String str, pmv pmvVar) {
            if ((i & 1) == 0) {
                this.created = null;
            } else {
                this.created = str;
            }
        }

        public static /* synthetic */ Metadata copy$default(Metadata metadata, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = metadata.created;
            }
            return metadata.copy(str);
        }

        public static final /* synthetic */ void write$Self$app(Metadata self, bl5 output, emv serialDesc) {
            if (!output.e(serialDesc) && self.created == null) {
                return;
            }
            output.q(serialDesc, 0, gdx.a, self.created);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getCreated() {
            return this.created;
        }

        public final Metadata copy(String created) {
            return new Metadata(created);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Metadata) && Intrinsics.f(this.created, ((Metadata) other).created);
        }

        public final String getCreated() {
            return this.created;
        }

        public int hashCode() {
            String str = this.created;
            if (str == null) {
                return 0;
            }
            return str.hashCode();
        }

        public String toString() {
            return d6e.B("Metadata(created=", this.created, ")");
        }

        /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
        @kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/alltrails/alltrails/apiclient/EndpointUserPhotosByUuid$Metadata$Companion;", "", "<init>", "()V", "Legh;", "Lcom/alltrails/alltrails/apiclient/EndpointUserPhotosByUuid$Metadata;", "serializer", "()Legh;", "app"}, k = 1, mv = {2, 4, 0}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final egh serializer() {
                return EndpointUserPhotosByUuid$Metadata$$serializer.INSTANCE;
            }

            private Companion() {
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public Metadata() {
            this((String) null, 1, (DefaultConstructorMarker) (0 == true ? 1 : 0));
        }

        public Metadata(String str) {
            this.created = str;
        }

        public /* synthetic */ Metadata(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? null : str);
        }

        public static /* synthetic */ void getCreated$annotations() {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @kotlin.Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b \b\u0087\b\u0018\u0000 22\u00020\u0001:\u000232B3\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\nB?\b\u0010\u0012\u0006\u0010\u000b\u001a\u00020\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\t\u0010\u000eJ'\u0010\u0017\u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0018\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u001bJ\u0012\u0010\u001c\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001dJ\u0012\u0010\u001e\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u001e\u0010\u001dJ<\u0010\u001f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0006HÆ\u0001¢\u0006\u0004\b\u001f\u0010 J\u0010\u0010!\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b!\u0010\u001dJ\u0010\u0010\"\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\"\u0010\u0019J\u001a\u0010$\u001a\u00020\u00042\b\u0010#\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b$\u0010%R \u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0003\u0010&\u0012\u0004\b(\u0010)\u001a\u0004\b'\u0010\u0019R \u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0005\u0010*\u0012\u0004\b,\u0010)\u001a\u0004\b+\u0010\u001bR\"\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0007\u0010-\u0012\u0004\b/\u0010)\u001a\u0004\b.\u0010\u001dR\"\u0010\b\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\b\u0010-\u0012\u0004\b1\u0010)\u001a\u0004\b0\u0010\u001d¨\u00064"}, d2 = {"Lcom/alltrails/alltrails/apiclient/EndpointUserPhotosByUuid$PageInfo;", "", "", "itemCount", "", "hasNextPage", "", "nextCursor", "prevCursor", "<init>", "(IZLjava/lang/String;Ljava/lang/String;)V", "seen0", "Lpmv;", "serializationConstructorMarker", "(IIZLjava/lang/String;Ljava/lang/String;Lpmv;)V", "self", "Lbl5;", "output", "Lemv;", "serialDesc", "", "write$Self$app", "(Lcom/alltrails/alltrails/apiclient/EndpointUserPhotosByUuid$PageInfo;Lbl5;Lemv;)V", "write$Self", "component1", "()I", "component2", "()Z", "component3", "()Ljava/lang/String;", "component4", "copy", "(IZLjava/lang/String;Ljava/lang/String;)Lcom/alltrails/alltrails/apiclient/EndpointUserPhotosByUuid$PageInfo;", "toString", "hashCode", "other", "equals", "(Ljava/lang/Object;)Z", "I", "getItemCount", "getItemCount$annotations", "()V", "Z", "getHasNextPage", "getHasNextPage$annotations", "Ljava/lang/String;", "getNextCursor", "getNextCursor$annotations", "getPrevCursor", "getPrevCursor$annotations", "Companion", "$serializer", "app"}, k = 1, mv = {2, 4, 0}, xi = 48)
    @lmv
    public static final /* data */ class PageInfo {
        public static final int $stable = 0;

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private final boolean hasNextPage;
        private final int itemCount;
        private final String nextCursor;
        private final String prevCursor;

        public /* synthetic */ PageInfo(int i, int i2, boolean z, String str, String str2, pmv pmvVar) {
            if ((i & 1) == 0) {
                this.itemCount = 0;
            } else {
                this.itemCount = i2;
            }
            if ((i & 2) == 0) {
                this.hasNextPage = false;
            } else {
                this.hasNextPage = z;
            }
            if ((i & 4) == 0) {
                this.nextCursor = null;
            } else {
                this.nextCursor = str;
            }
            if ((i & 8) == 0) {
                this.prevCursor = null;
            } else {
                this.prevCursor = str2;
            }
        }

        public static /* synthetic */ PageInfo copy$default(PageInfo pageInfo, int i, boolean z, String str, String str2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                i = pageInfo.itemCount;
            }
            if ((i2 & 2) != 0) {
                z = pageInfo.hasNextPage;
            }
            if ((i2 & 4) != 0) {
                str = pageInfo.nextCursor;
            }
            if ((i2 & 8) != 0) {
                str2 = pageInfo.prevCursor;
            }
            return pageInfo.copy(i, z, str, str2);
        }

        public static final /* synthetic */ void write$Self$app(PageInfo self, bl5 output, emv serialDesc) {
            if (output.e(serialDesc) || self.itemCount != 0) {
                output.B(0, self.itemCount, serialDesc);
            }
            if (output.e(serialDesc) || self.hasNextPage) {
                output.j(serialDesc, 1, self.hasNextPage);
            }
            if (output.e(serialDesc) || self.nextCursor != null) {
                output.q(serialDesc, 2, gdx.a, self.nextCursor);
            }
            if (!output.e(serialDesc) && self.prevCursor == null) {
                return;
            }
            output.q(serialDesc, 3, gdx.a, self.prevCursor);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getItemCount() {
            return this.itemCount;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final boolean getHasNextPage() {
            return this.hasNextPage;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getNextCursor() {
            return this.nextCursor;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getPrevCursor() {
            return this.prevCursor;
        }

        public final PageInfo copy(int itemCount, boolean hasNextPage, String nextCursor, String prevCursor) {
            return new PageInfo(itemCount, hasNextPage, nextCursor, prevCursor);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PageInfo)) {
                return false;
            }
            PageInfo pageInfo = (PageInfo) other;
            return this.itemCount == pageInfo.itemCount && this.hasNextPage == pageInfo.hasNextPage && Intrinsics.f(this.nextCursor, pageInfo.nextCursor) && Intrinsics.f(this.prevCursor, pageInfo.prevCursor);
        }

        public final boolean getHasNextPage() {
            return this.hasNextPage;
        }

        public final int getItemCount() {
            return this.itemCount;
        }

        public final String getNextCursor() {
            return this.nextCursor;
        }

        public final String getPrevCursor() {
            return this.prevCursor;
        }

        public int hashCode() {
            int iB = jg3.b(Integer.hashCode(this.itemCount) * 31, 31, this.hasNextPage);
            String str = this.nextCursor;
            int iHashCode = (iB + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.prevCursor;
            return iHashCode + (str2 != null ? str2.hashCode() : 0);
        }

        public String toString() {
            int i = this.itemCount;
            boolean z = this.hasNextPage;
            String str = this.nextCursor;
            String str2 = this.prevCursor;
            StringBuilder sb = new StringBuilder("PageInfo(itemCount=");
            sb.append(i);
            sb.append(", hasNextPage=");
            sb.append(z);
            sb.append(", nextCursor=");
            return rr4.r(sb, str, ", prevCursor=", str2, ")");
        }

        /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
        @kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/alltrails/alltrails/apiclient/EndpointUserPhotosByUuid$PageInfo$Companion;", "", "<init>", "()V", "Legh;", "Lcom/alltrails/alltrails/apiclient/EndpointUserPhotosByUuid$PageInfo;", "serializer", "()Legh;", "app"}, k = 1, mv = {2, 4, 0}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final egh serializer() {
                return EndpointUserPhotosByUuid$PageInfo$$serializer.INSTANCE;
            }

            private Companion() {
            }
        }

        public static /* synthetic */ void getHasNextPage$annotations() {
        }

        public static /* synthetic */ void getItemCount$annotations() {
        }

        public static /* synthetic */ void getNextCursor$annotations() {
        }

        public static /* synthetic */ void getPrevCursor$annotations() {
        }

        public PageInfo() {
            this(0, false, (String) null, (String) null, 15, (DefaultConstructorMarker) null);
        }

        public PageInfo(int i, boolean z, String str, String str2) {
            this.itemCount = i;
            this.hasNextPage = z;
            this.nextCursor = str;
            this.prevCursor = str2;
        }

        public /* synthetic */ PageInfo(int i, boolean z, String str, String str2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? 0 : i, (i2 & 2) != 0 ? false : z, (i2 & 4) != 0 ? null : str, (i2 & 8) != 0 ? null : str2);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @kotlin.Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0017\b\u0087\b\u0018\u0000 B2\u00020\u0001:\u0002CBBM\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\f\u0010\rBU\b\u0010\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\f\u0010\u0012J'\u0010\u001b\u001a\u00020\u00182\u0006\u0010\u0013\u001a\u00020\u00002\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u0016H\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001c\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001dJ\u0012\u0010\u001e\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u001e\u0010\u001fJ\u0012\u0010 \u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b \u0010\u001fJ\u0012\u0010!\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b!\u0010\"J\u0012\u0010#\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b#\u0010$J\u0012\u0010%\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0004\b%\u0010&JV\u0010'\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\nHÆ\u0001¢\u0006\u0004\b'\u0010(J\u0010\u0010)\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b)\u0010\u001fJ\u0010\u0010*\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b*\u0010+J\u001a\u0010.\u001a\u00020-2\b\u0010,\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b.\u0010/R \u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0003\u00100\u0012\u0004\b2\u00103\u001a\u0004\b1\u0010\u001dR\"\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0005\u00104\u0012\u0004\b6\u00103\u001a\u0004\b5\u0010\u001fR\"\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0006\u00104\u0012\u0004\b8\u00103\u001a\u0004\b7\u0010\u001fR\"\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0007\u00109\u0012\u0004\b;\u00103\u001a\u0004\b:\u0010\"R\"\u0010\t\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\t\u0010<\u0012\u0004\b>\u00103\u001a\u0004\b=\u0010$R\"\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u000b\u0010?\u0012\u0004\bA\u00103\u001a\u0004\b@\u0010&¨\u0006D"}, d2 = {"Lcom/alltrails/alltrails/apiclient/EndpointUserPhotosByUuid$Photo;", "", "", "id", "", LinkHeader.Parameters.Title, "description", "trailId", "Lcom/alltrails/alltrails/apiclient/EndpointUserPhotosByUuid$User;", "user", "Lcom/alltrails/alltrails/apiclient/EndpointUserPhotosByUuid$Metadata;", "metadata", "<init>", "(JLjava/lang/String;Ljava/lang/String;Ljava/lang/Long;Lcom/alltrails/alltrails/apiclient/EndpointUserPhotosByUuid$User;Lcom/alltrails/alltrails/apiclient/EndpointUserPhotosByUuid$Metadata;)V", "", "seen0", "Lpmv;", "serializationConstructorMarker", "(IJLjava/lang/String;Ljava/lang/String;Ljava/lang/Long;Lcom/alltrails/alltrails/apiclient/EndpointUserPhotosByUuid$User;Lcom/alltrails/alltrails/apiclient/EndpointUserPhotosByUuid$Metadata;Lpmv;)V", "self", "Lbl5;", "output", "Lemv;", "serialDesc", "", "write$Self$app", "(Lcom/alltrails/alltrails/apiclient/EndpointUserPhotosByUuid$Photo;Lbl5;Lemv;)V", "write$Self", "component1", "()J", "component2", "()Ljava/lang/String;", "component3", "component4", "()Ljava/lang/Long;", "component5", "()Lcom/alltrails/alltrails/apiclient/EndpointUserPhotosByUuid$User;", "component6", "()Lcom/alltrails/alltrails/apiclient/EndpointUserPhotosByUuid$Metadata;", "copy", "(JLjava/lang/String;Ljava/lang/String;Ljava/lang/Long;Lcom/alltrails/alltrails/apiclient/EndpointUserPhotosByUuid$User;Lcom/alltrails/alltrails/apiclient/EndpointUserPhotosByUuid$Metadata;)Lcom/alltrails/alltrails/apiclient/EndpointUserPhotosByUuid$Photo;", "toString", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "J", "getId", "getId$annotations", "()V", "Ljava/lang/String;", "getTitle", "getTitle$annotations", "getDescription", "getDescription$annotations", "Ljava/lang/Long;", "getTrailId", "getTrailId$annotations", "Lcom/alltrails/alltrails/apiclient/EndpointUserPhotosByUuid$User;", "getUser", "getUser$annotations", "Lcom/alltrails/alltrails/apiclient/EndpointUserPhotosByUuid$Metadata;", "getMetadata", "getMetadata$annotations", "Companion", "$serializer", "app"}, k = 1, mv = {2, 4, 0}, xi = 48)
    @lmv
    public static final /* data */ class Photo {
        public static final int $stable = 0;

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private final String description;
        private final long id;
        private final Metadata metadata;
        private final String title;
        private final Long trailId;
        private final User user;

        public /* synthetic */ Photo(int i, long j, String str, String str2, Long l, User user, Metadata metadata, pmv pmvVar) {
            this.id = (i & 1) == 0 ? 0L : j;
            if ((i & 2) == 0) {
                this.title = null;
            } else {
                this.title = str;
            }
            if ((i & 4) == 0) {
                this.description = null;
            } else {
                this.description = str2;
            }
            if ((i & 8) == 0) {
                this.trailId = null;
            } else {
                this.trailId = l;
            }
            if ((i & 16) == 0) {
                this.user = null;
            } else {
                this.user = user;
            }
            if ((i & 32) == 0) {
                this.metadata = null;
            } else {
                this.metadata = metadata;
            }
        }

        public static /* synthetic */ Photo copy$default(Photo photo, long j, String str, String str2, Long l, User user, Metadata metadata, int i, Object obj) {
            if ((i & 1) != 0) {
                j = photo.id;
            }
            long j2 = j;
            if ((i & 2) != 0) {
                str = photo.title;
            }
            String str3 = str;
            if ((i & 4) != 0) {
                str2 = photo.description;
            }
            String str4 = str2;
            if ((i & 8) != 0) {
                l = photo.trailId;
            }
            Long l2 = l;
            if ((i & 16) != 0) {
                user = photo.user;
            }
            User user2 = user;
            if ((i & 32) != 0) {
                metadata = photo.metadata;
            }
            return photo.copy(j2, str3, str4, l2, user2, metadata);
        }

        public static final /* synthetic */ void write$Self$app(Photo self, bl5 output, emv serialDesc) {
            if (output.e(serialDesc) || self.id != 0) {
                output.g(serialDesc, 0, self.id);
            }
            if (output.e(serialDesc) || self.title != null) {
                output.q(serialDesc, 1, gdx.a, self.title);
            }
            if (output.e(serialDesc) || self.description != null) {
                output.q(serialDesc, 2, gdx.a, self.description);
            }
            if (output.e(serialDesc) || self.trailId != null) {
                output.q(serialDesc, 3, ojj.a, self.trailId);
            }
            if (output.e(serialDesc) || self.user != null) {
                output.q(serialDesc, 4, EndpointUserPhotosByUuid$User$$serializer.INSTANCE, self.user);
            }
            if (!output.e(serialDesc) && self.metadata == null) {
                return;
            }
            output.q(serialDesc, 5, EndpointUserPhotosByUuid$Metadata$$serializer.INSTANCE, self.metadata);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final long getId() {
            return this.id;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getDescription() {
            return this.description;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final Long getTrailId() {
            return this.trailId;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final User getUser() {
            return this.user;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final Metadata getMetadata() {
            return this.metadata;
        }

        public final Photo copy(long id, String title, String description, Long trailId, User user, Metadata metadata) {
            return new Photo(id, title, description, trailId, user, metadata);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Photo)) {
                return false;
            }
            Photo photo = (Photo) other;
            return this.id == photo.id && Intrinsics.f(this.title, photo.title) && Intrinsics.f(this.description, photo.description) && Intrinsics.f(this.trailId, photo.trailId) && Intrinsics.f(this.user, photo.user) && Intrinsics.f(this.metadata, photo.metadata);
        }

        public final String getDescription() {
            return this.description;
        }

        public final long getId() {
            return this.id;
        }

        public final Metadata getMetadata() {
            return this.metadata;
        }

        public final String getTitle() {
            return this.title;
        }

        public final Long getTrailId() {
            return this.trailId;
        }

        public final User getUser() {
            return this.user;
        }

        public int hashCode() {
            int iHashCode = Long.hashCode(this.id) * 31;
            String str = this.title;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.description;
            int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
            Long l = this.trailId;
            int iHashCode4 = (iHashCode3 + (l == null ? 0 : l.hashCode())) * 31;
            User user = this.user;
            int iHashCode5 = (iHashCode4 + (user == null ? 0 : user.hashCode())) * 31;
            Metadata metadata = this.metadata;
            return iHashCode5 + (metadata != null ? metadata.hashCode() : 0);
        }

        public String toString() {
            long j = this.id;
            String str = this.title;
            String str2 = this.description;
            Long l = this.trailId;
            User user = this.user;
            Metadata metadata = this.metadata;
            StringBuilder sbS = rr4.s(j, "Photo(id=", ", title=", str);
            sbS.append(", description=");
            sbS.append(str2);
            sbS.append(", trailId=");
            sbS.append(l);
            sbS.append(", user=");
            sbS.append(user);
            sbS.append(", metadata=");
            sbS.append(metadata);
            sbS.append(")");
            return sbS.toString();
        }

        /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
        @kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/alltrails/alltrails/apiclient/EndpointUserPhotosByUuid$Photo$Companion;", "", "<init>", "()V", "Legh;", "Lcom/alltrails/alltrails/apiclient/EndpointUserPhotosByUuid$Photo;", "serializer", "()Legh;", "app"}, k = 1, mv = {2, 4, 0}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final egh serializer() {
                return EndpointUserPhotosByUuid$Photo$$serializer.INSTANCE;
            }

            private Companion() {
            }
        }

        public static /* synthetic */ void getDescription$annotations() {
        }

        public static /* synthetic */ void getId$annotations() {
        }

        public static /* synthetic */ void getMetadata$annotations() {
        }

        public static /* synthetic */ void getTitle$annotations() {
        }

        public static /* synthetic */ void getTrailId$annotations() {
        }

        public static /* synthetic */ void getUser$annotations() {
        }

        public Photo() {
            this(0L, (String) null, (String) null, (Long) null, (User) null, (Metadata) null, 63, (DefaultConstructorMarker) null);
        }

        public Photo(long j, String str, String str2, Long l, User user, Metadata metadata) {
            this.id = j;
            this.title = str;
            this.description = str2;
            this.trailId = l;
            this.user = user;
            this.metadata = metadata;
        }

        public /* synthetic */ Photo(long j, String str, String str2, Long l, User user, Metadata metadata, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? 0L : j, (i & 2) != 0 ? null : str, (i & 4) != 0 ? null : str2, (i & 8) != 0 ? null : l, (i & 16) != 0 ? null : user, (i & 32) != 0 ? null : metadata);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @kotlin.Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u0000 -2\u00020\u0001:\u0002.-B#\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bB5\b\u0010\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u0007\u0010\rJ'\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u000e\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0016\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\u0012\u0010\u0019\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u001aJ,\u0010\u001b\u001a\u00020\u00002\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001e\u001a\u00020\u001dHÖ\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010 \u001a\u00020\tHÖ\u0001¢\u0006\u0004\b \u0010!J\u001a\u0010$\u001a\u00020#2\b\u0010\"\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b$\u0010%R&\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0004\u0010&\u0012\u0004\b(\u0010)\u001a\u0004\b'\u0010\u0018R\"\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0006\u0010*\u0012\u0004\b,\u0010)\u001a\u0004\b+\u0010\u001a¨\u0006/"}, d2 = {"Lcom/alltrails/alltrails/apiclient/EndpointUserPhotosByUuid$Response;", "", "", "Lcom/alltrails/alltrails/apiclient/EndpointUserPhotosByUuid$Photo;", "photos", "Lcom/alltrails/alltrails/apiclient/EndpointUserPhotosByUuid$PageInfo;", "pageInfo", "<init>", "(Ljava/util/List;Lcom/alltrails/alltrails/apiclient/EndpointUserPhotosByUuid$PageInfo;)V", "", "seen0", "Lpmv;", "serializationConstructorMarker", "(ILjava/util/List;Lcom/alltrails/alltrails/apiclient/EndpointUserPhotosByUuid$PageInfo;Lpmv;)V", "self", "Lbl5;", "output", "Lemv;", "serialDesc", "", "write$Self$app", "(Lcom/alltrails/alltrails/apiclient/EndpointUserPhotosByUuid$Response;Lbl5;Lemv;)V", "write$Self", "component1", "()Ljava/util/List;", "component2", "()Lcom/alltrails/alltrails/apiclient/EndpointUserPhotosByUuid$PageInfo;", "copy", "(Ljava/util/List;Lcom/alltrails/alltrails/apiclient/EndpointUserPhotosByUuid$PageInfo;)Lcom/alltrails/alltrails/apiclient/EndpointUserPhotosByUuid$Response;", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/util/List;", "getPhotos", "getPhotos$annotations", "()V", "Lcom/alltrails/alltrails/apiclient/EndpointUserPhotosByUuid$PageInfo;", "getPageInfo", "getPageInfo$annotations", "Companion", "$serializer", "app"}, k = 1, mv = {2, 4, 0}, xi = 48)
    @lmv
    public static final /* data */ class Response {
        private final PageInfo pageInfo;
        private final List<Photo> photos;

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        public static final int $stable = 8;
        private static final xvh[] $childSerializers = {myh.a(f2i.PUBLICATION, new qba(23)), null};

        public Response(int i, List list, PageInfo pageInfo, pmv pmvVar) {
            this.photos = (i & 1) == 0 ? y9a.b : list;
            if ((i & 2) == 0) {
                this.pageInfo = null;
            } else {
                this.pageInfo = pageInfo;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final /* synthetic */ egh _childSerializers$_anonymous_() {
            return new a52(EndpointUserPhotosByUuid$Photo$$serializer.INSTANCE, (byte) 0);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Response copy$default(Response response, List list, PageInfo pageInfo, int i, Object obj) {
            if ((i & 1) != 0) {
                list = response.photos;
            }
            if ((i & 2) != 0) {
                pageInfo = response.pageInfo;
            }
            return response.copy(list, pageInfo);
        }

        public static final void write$Self$app(Response self, bl5 output, emv serialDesc) {
            xvh[] xvhVarArr = $childSerializers;
            if (output.e(serialDesc) || !Intrinsics.f(self.photos, y9a.b)) {
                output.k(serialDesc, 0, (egh) xvhVarArr[0].getValue(), self.photos);
            }
            if (!output.e(serialDesc) && self.pageInfo == null) {
                return;
            }
            output.q(serialDesc, 1, EndpointUserPhotosByUuid$PageInfo$$serializer.INSTANCE, self.pageInfo);
        }

        public final List<Photo> component1() {
            return this.photos;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final PageInfo getPageInfo() {
            return this.pageInfo;
        }

        public final Response copy(List<Photo> photos, PageInfo pageInfo) {
            photos.getClass();
            return new Response(photos, pageInfo);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Response)) {
                return false;
            }
            Response response = (Response) other;
            return Intrinsics.f(this.photos, response.photos) && Intrinsics.f(this.pageInfo, response.pageInfo);
        }

        public final PageInfo getPageInfo() {
            return this.pageInfo;
        }

        public final List<Photo> getPhotos() {
            return this.photos;
        }

        public int hashCode() {
            int iHashCode = this.photos.hashCode() * 31;
            PageInfo pageInfo = this.pageInfo;
            return iHashCode + (pageInfo == null ? 0 : pageInfo.hashCode());
        }

        public String toString() {
            return "Response(photos=" + this.photos + ", pageInfo=" + this.pageInfo + ")";
        }

        /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
        @kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/alltrails/alltrails/apiclient/EndpointUserPhotosByUuid$Response$Companion;", "", "<init>", "()V", "Legh;", "Lcom/alltrails/alltrails/apiclient/EndpointUserPhotosByUuid$Response;", "serializer", "()Legh;", "app"}, k = 1, mv = {2, 4, 0}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final egh serializer() {
                return EndpointUserPhotosByUuid$Response$$serializer.INSTANCE;
            }

            private Companion() {
            }
        }

        public Response() {
            this((List) null, (PageInfo) null, 3, (DefaultConstructorMarker) null);
        }

        public static /* synthetic */ void getPageInfo$annotations() {
        }

        public static /* synthetic */ void getPhotos$annotations() {
        }

        public Response(List<Photo> list, PageInfo pageInfo) {
            list.getClass();
            this.photos = list;
            this.pageInfo = pageInfo;
        }

        public Response(List list, PageInfo pageInfo, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? y9a.b : list, (i & 2) != 0 ? null : pageInfo);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @kotlin.Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b'\b\u0087\b\u0018\u0000 <2\u00020\u0001:\u0002=<BK\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fBS\b\u0010\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\n\u001a\u00020\t\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u000b\u0010\u0011J'\u0010\u001a\u001a\u00020\u00172\u0006\u0010\u0012\u001a\u00020\u00002\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0015H\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u001cJ\u0012\u0010\u001d\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u001d\u0010\u001eJ\u0012\u0010\u001f\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u001f\u0010\u001eJ\u0012\u0010 \u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b \u0010\u001eJ\u0012\u0010!\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b!\u0010\u001eJ\u0010\u0010\"\u001a\u00020\tHÆ\u0003¢\u0006\u0004\b\"\u0010#JT\u0010$\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\n\u001a\u00020\tHÆ\u0001¢\u0006\u0004\b$\u0010%J\u0010\u0010&\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b&\u0010\u001eJ\u0010\u0010'\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b'\u0010(J\u001a\u0010*\u001a\u00020\t2\b\u0010)\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b*\u0010+R \u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0003\u0010,\u0012\u0004\b.\u0010/\u001a\u0004\b-\u0010\u001cR\"\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0005\u00100\u0012\u0004\b2\u0010/\u001a\u0004\b1\u0010\u001eR\"\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0006\u00100\u0012\u0004\b4\u0010/\u001a\u0004\b3\u0010\u001eR\"\u0010\u0007\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0007\u00100\u0012\u0004\b6\u0010/\u001a\u0004\b5\u0010\u001eR\"\u0010\b\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\b\u00100\u0012\u0004\b8\u0010/\u001a\u0004\b7\u0010\u001eR \u0010\n\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\n\u00109\u0012\u0004\b;\u0010/\u001a\u0004\b:\u0010#¨\u0006>"}, d2 = {"Lcom/alltrails/alltrails/apiclient/EndpointUserPhotosByUuid$User;", "", "", "id", "", "uuid", "username", "firstName", "lastName", "", "pro", "<init>", "(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V", "", "seen0", "Lpmv;", "serializationConstructorMarker", "(IJLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLpmv;)V", "self", "Lbl5;", "output", "Lemv;", "serialDesc", "", "write$Self$app", "(Lcom/alltrails/alltrails/apiclient/EndpointUserPhotosByUuid$User;Lbl5;Lemv;)V", "write$Self", "component1", "()J", "component2", "()Ljava/lang/String;", "component3", "component4", "component5", "component6", "()Z", "copy", "(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)Lcom/alltrails/alltrails/apiclient/EndpointUserPhotosByUuid$User;", "toString", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "J", "getId", "getId$annotations", "()V", "Ljava/lang/String;", "getUuid", "getUuid$annotations", "getUsername", "getUsername$annotations", "getFirstName", "getFirstName$annotations", "getLastName", "getLastName$annotations", "Z", "getPro", "getPro$annotations", "Companion", "$serializer", "app"}, k = 1, mv = {2, 4, 0}, xi = 48)
    @lmv
    public static final /* data */ class User {
        public static final int $stable = 0;

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private final String firstName;
        private final long id;
        private final String lastName;
        private final boolean pro;
        private final String username;
        private final String uuid;

        public /* synthetic */ User(int i, long j, String str, String str2, String str3, String str4, boolean z, pmv pmvVar) {
            this.id = (i & 1) == 0 ? 0L : j;
            if ((i & 2) == 0) {
                this.uuid = null;
            } else {
                this.uuid = str;
            }
            if ((i & 4) == 0) {
                this.username = null;
            } else {
                this.username = str2;
            }
            if ((i & 8) == 0) {
                this.firstName = null;
            } else {
                this.firstName = str3;
            }
            if ((i & 16) == 0) {
                this.lastName = null;
            } else {
                this.lastName = str4;
            }
            if ((i & 32) == 0) {
                this.pro = false;
            } else {
                this.pro = z;
            }
        }

        public static /* synthetic */ User copy$default(User user, long j, String str, String str2, String str3, String str4, boolean z, int i, Object obj) {
            if ((i & 1) != 0) {
                j = user.id;
            }
            long j2 = j;
            if ((i & 2) != 0) {
                str = user.uuid;
            }
            String str5 = str;
            if ((i & 4) != 0) {
                str2 = user.username;
            }
            String str6 = str2;
            if ((i & 8) != 0) {
                str3 = user.firstName;
            }
            String str7 = str3;
            if ((i & 16) != 0) {
                str4 = user.lastName;
            }
            String str8 = str4;
            if ((i & 32) != 0) {
                z = user.pro;
            }
            return user.copy(j2, str5, str6, str7, str8, z);
        }

        public static final /* synthetic */ void write$Self$app(User self, bl5 output, emv serialDesc) {
            if (output.e(serialDesc) || self.id != 0) {
                output.g(serialDesc, 0, self.id);
            }
            if (output.e(serialDesc) || self.uuid != null) {
                output.q(serialDesc, 1, gdx.a, self.uuid);
            }
            if (output.e(serialDesc) || self.username != null) {
                output.q(serialDesc, 2, gdx.a, self.username);
            }
            if (output.e(serialDesc) || self.firstName != null) {
                output.q(serialDesc, 3, gdx.a, self.firstName);
            }
            if (output.e(serialDesc) || self.lastName != null) {
                output.q(serialDesc, 4, gdx.a, self.lastName);
            }
            if (output.e(serialDesc) || self.pro) {
                output.j(serialDesc, 5, self.pro);
            }
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final long getId() {
            return this.id;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getUuid() {
            return this.uuid;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getUsername() {
            return this.username;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getFirstName() {
            return this.firstName;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getLastName() {
            return this.lastName;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final boolean getPro() {
            return this.pro;
        }

        public final User copy(long id, String uuid, String username, String firstName, String lastName, boolean pro) {
            return new User(id, uuid, username, firstName, lastName, pro);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof User)) {
                return false;
            }
            User user = (User) other;
            return this.id == user.id && Intrinsics.f(this.uuid, user.uuid) && Intrinsics.f(this.username, user.username) && Intrinsics.f(this.firstName, user.firstName) && Intrinsics.f(this.lastName, user.lastName) && this.pro == user.pro;
        }

        public final String getFirstName() {
            return this.firstName;
        }

        public final long getId() {
            return this.id;
        }

        public final String getLastName() {
            return this.lastName;
        }

        public final boolean getPro() {
            return this.pro;
        }

        public final String getUsername() {
            return this.username;
        }

        public final String getUuid() {
            return this.uuid;
        }

        public int hashCode() {
            int iHashCode = Long.hashCode(this.id) * 31;
            String str = this.uuid;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.username;
            int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.firstName;
            int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.lastName;
            return Boolean.hashCode(this.pro) + ((iHashCode4 + (str4 != null ? str4.hashCode() : 0)) * 31);
        }

        public String toString() {
            long j = this.id;
            String str = this.uuid;
            String str2 = this.username;
            String str3 = this.firstName;
            String str4 = this.lastName;
            boolean z = this.pro;
            StringBuilder sbS = rr4.s(j, "User(id=", ", uuid=", str);
            rr4.B(sbS, ", username=", str2, ", firstName=", str3);
            sbS.append(", lastName=");
            sbS.append(str4);
            sbS.append(", pro=");
            sbS.append(z);
            sbS.append(")");
            return sbS.toString();
        }

        /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
        @kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/alltrails/alltrails/apiclient/EndpointUserPhotosByUuid$User$Companion;", "", "<init>", "()V", "Legh;", "Lcom/alltrails/alltrails/apiclient/EndpointUserPhotosByUuid$User;", "serializer", "()Legh;", "app"}, k = 1, mv = {2, 4, 0}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final egh serializer() {
                return EndpointUserPhotosByUuid$User$$serializer.INSTANCE;
            }

            private Companion() {
            }
        }

        public static /* synthetic */ void getFirstName$annotations() {
        }

        public static /* synthetic */ void getId$annotations() {
        }

        public static /* synthetic */ void getLastName$annotations() {
        }

        public static /* synthetic */ void getPro$annotations() {
        }

        public static /* synthetic */ void getUsername$annotations() {
        }

        public static /* synthetic */ void getUuid$annotations() {
        }

        public User() {
            this(0L, (String) null, (String) null, (String) null, (String) null, false, 63, (DefaultConstructorMarker) null);
        }

        public User(long j, String str, String str2, String str3, String str4, boolean z) {
            this.id = j;
            this.uuid = str;
            this.username = str2;
            this.firstName = str3;
            this.lastName = str4;
            this.pro = z;
        }

        public /* synthetic */ User(long j, String str, String str2, String str3, String str4, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? 0L : j, (i & 2) != 0 ? null : str, (i & 4) != 0 ? null : str2, (i & 8) != 0 ? null : str3, (i & 16) == 0 ? str4 : null, (i & 32) != 0 ? false : z);
        }
    }
}
