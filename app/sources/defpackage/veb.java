package defpackage;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import com.google.gson.annotations.SerializedName;
import io.netty.channel.AdaptiveRecvByteBufAllocator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0004\u001a\u0004\b\t\u0010\u0006¨\u0006\u000b"}, d2 = {"Lveb;", "", "", "f", "Ljava/lang/String;", "c", "()Ljava/lang/String;", "objectId", "g", DateTokenConverter.CONVERTER_KEY, "queryId", "base"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final /* data */ class veb {
    public final Long a;
    public final String b;
    public final String c;
    public final k8j d;
    public final double e;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @SerializedName("algoliaObjectId")
    private final String objectId;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @SerializedName("algoliaQueryId")
    private final String queryId;
    public final cpb h;
    public final dpb i;
    public final apb j;
    public final String k;
    public final String l;
    public final Boolean m;
    public final Integer n;

    public /* synthetic */ veb(Long l, String str, String str2, k8j k8jVar, double d, String str3, String str4, cpb cpbVar, dpb dpbVar, apb apbVar, String str5, String str6, Boolean bool, Integer num, int i) {
        this(l, str, str2, k8jVar, d, (i & 128) != 0 ? null : str3, (i & 256) != 0 ? null : str4, (i & 512) != 0 ? null : cpbVar, dpbVar, (i & 2048) != 0 ? null : apbVar, (i & 4096) != 0 ? null : str5, (i & 8192) != 0 ? null : str6, (i & 16384) != 0 ? null : bool, (i & AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM) != 0 ? null : num);
    }

    public static veb a(veb vebVar, String str, apb apbVar, String str2, String str3, int i) {
        Long l = vebVar.a;
        String str4 = (i & 2) != 0 ? vebVar.b : str;
        String str5 = vebVar.c;
        String str6 = str4;
        k8j k8jVar = vebVar.d;
        double d = vebVar.e;
        String str7 = vebVar.objectId;
        String str8 = vebVar.queryId;
        cpb cpbVar = vebVar.h;
        dpb dpbVar = vebVar.i;
        apb apbVar2 = (i & 2048) != 0 ? vebVar.j : apbVar;
        Boolean bool = vebVar.m;
        Integer num = vebVar.n;
        str6.getClass();
        return new veb(l, str6, str5, k8jVar, d, str7, str8, cpbVar, dpbVar, apbVar2, str2, str3, bool, num);
    }

    public final String b() {
        String str = this.b;
        String str2 = this.k;
        if (str2 != null && !StringsKt.T(str2)) {
            return d6e.o(str, ", ", str2);
        }
        String str3 = this.l;
        return (str3 == null || StringsKt.T(str3)) ? str : d6e.o(str, ", ", str3);
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getObjectId() {
        return this.objectId;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getQueryId() {
        return this.queryId;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof veb)) {
            return false;
        }
        veb vebVar = (veb) obj;
        return Intrinsics.f(this.a, vebVar.a) && Intrinsics.f(this.b, vebVar.b) && Intrinsics.f(this.c, vebVar.c) && Intrinsics.f(this.d, vebVar.d) && Double.compare(this.e, vebVar.e) == 0 && Intrinsics.f(this.objectId, vebVar.objectId) && Intrinsics.f(this.queryId, vebVar.queryId) && this.h == vebVar.h && this.i == vebVar.i && this.j == vebVar.j && Intrinsics.f(this.k, vebVar.k) && Intrinsics.f(this.l, vebVar.l) && Intrinsics.f(this.m, vebVar.m) && Intrinsics.f(this.n, vebVar.n);
    }

    public final int hashCode() {
        Long l = this.a;
        int iA = fbu.a((l == null ? 0 : l.hashCode()) * 31, 31, this.b);
        String str = this.c;
        int iHashCode = (iA + (str == null ? 0 : str.hashCode())) * 31;
        k8j k8jVar = this.d;
        int iA2 = (((jg3.a(this.e, (iHashCode + (k8jVar == null ? 0 : k8jVar.hashCode())) * 31, 29791) + (this.objectId == null ? 0 : this.objectId.hashCode())) * 31) + (this.queryId == null ? 0 : this.queryId.hashCode())) * 31;
        cpb cpbVar = this.h;
        int iHashCode2 = (iA2 + (cpbVar == null ? 0 : cpbVar.hashCode())) * 31;
        dpb dpbVar = this.i;
        int iHashCode3 = (iHashCode2 + (dpbVar == null ? 0 : dpbVar.hashCode())) * 31;
        apb apbVar = this.j;
        int iHashCode4 = (iHashCode3 + (apbVar == null ? 0 : apbVar.hashCode())) * 31;
        String str2 = this.k;
        int iHashCode5 = (iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.l;
        int iHashCode6 = (iHashCode5 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Boolean bool = this.m;
        int iHashCode7 = (iHashCode6 + (bool == null ? 0 : bool.hashCode())) * 961;
        Integer num = this.n;
        return iHashCode7 + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        String str = this.objectId;
        String str2 = this.queryId;
        StringBuilder sbG = hza.g("ExploreLocation(id=", this.a, ", name=", this.b, ", slug=");
        sbG.append(this.c);
        sbG.append(", location=");
        sbG.append(this.d);
        sbG.append(", popularity=");
        sbG.append(this.e);
        sbG.append(", searchRadius=null, zoomLevel=null, objectId=");
        sbG.append(str);
        sbG.append(", queryId=");
        sbG.append(str2);
        sbG.append(", subType=");
        sbG.append(this.h);
        sbG.append(", placeType=");
        sbG.append(this.i);
        sbG.append(", placeSubType=");
        sbG.append(this.j);
        rr4.B(sbG, ", stateName=", this.k, ", countryName=", this.l);
        sbG.append(", isInteractive=");
        sbG.append(this.m);
        sbG.append(", hasApplicableTrails=null, trailsCount=");
        sbG.append(this.n);
        sbG.append(")");
        return sbG.toString();
    }

    public veb(Long l, String str, String str2, k8j k8jVar, double d, String str3, String str4, cpb cpbVar, dpb dpbVar, apb apbVar, String str5, String str6, Boolean bool, Integer num) {
        str.getClass();
        this.a = l;
        this.b = str;
        this.c = str2;
        this.d = k8jVar;
        this.e = d;
        this.objectId = str3;
        this.queryId = str4;
        this.h = cpbVar;
        this.i = dpbVar;
        this.j = apbVar;
        this.k = str5;
        this.l = str6;
        this.m = bool;
        this.n = num;
    }
}
