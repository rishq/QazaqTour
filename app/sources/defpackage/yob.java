package defpackage;

import android.location.Location;
import com.alltrails.model.filter.Filter;
import com.google.gson.annotations.SerializedName;
import io.ktor.utils.io.ByteChannelKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\r\b\u0086\b\u0018\u00002\u00020\u0001:\t\u0005\b\u0003\t\n\u000b\f\r\u000eR\u001a\u0010\u0007\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u000f"}, d2 = {"Lyob;", "", "", "c", "Ljava/lang/String;", "b", "()Ljava/lang/String;", "objectId", "fpb", "a", "epb", "dpb", "apb", "cpb", "xob", "base"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final /* data */ class yob {
    public final String a;
    public final dpb b;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @SerializedName("algoliaObjectId")
    private final String objectId;
    public final ysb d;
    public final veb e;
    public final String f;
    public final Filter g;
    public final cpb h;
    public final String i;
    public final b j;
    public final List k;
    public final String l;
    public final xob m;
    public final vrb n;
    public final wrb o;
    public final q6p p;
    public final String q;
    public final boolean r;
    public final double s;
    public final hsb t;
    public final yrb u;
    public final epb v;
    public final List w;
    public final c x;
    public final a y;

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    /* JADX INFO: loaded from: classes2.dex */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0016X\u0097\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006¨\u0006\b"}, d2 = {"Lyob$a;", "Lfpb;", "", "a", "Ljava/lang/String;", "b", "()Ljava/lang/String;", "objectId", "base"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final /* data */ class a implements fpb {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        @SerializedName("algoliaObjectId")
        private final String objectId;
        public final Long b;
        public final String c;
        public final String d;
        public final String e;
        public final Integer f;
        public final String g;
        public final String h;

        public a(Integer num, Long l, String str, String str2, String str3, String str4, String str5, String str6) {
            this.objectId = str;
            this.b = l;
            this.c = str2;
            this.d = str3;
            this.e = str4;
            this.f = num;
            this.g = str5;
            this.h = str6;
        }

        @Override // defpackage.fpb
        /* JADX INFO: renamed from: a, reason: from getter */
        public final Long getB() {
            return this.b;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getObjectId() {
            return this.objectId;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final String getC() {
            return this.c;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return Intrinsics.f(this.objectId, aVar.objectId) && Intrinsics.f(this.b, aVar.b) && Intrinsics.f(this.c, aVar.c) && Intrinsics.f(this.d, aVar.d) && Intrinsics.f(this.e, aVar.e) && Intrinsics.f(this.f, aVar.f) && Intrinsics.f(this.g, aVar.g) && Intrinsics.f(this.h, aVar.h);
        }

        public final int hashCode() {
            int iHashCode = (this.objectId == null ? 0 : this.objectId.hashCode()) * 31;
            Long l = this.b;
            int iHashCode2 = (iHashCode + (l == null ? 0 : l.hashCode())) * 31;
            String str = this.c;
            int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.d;
            int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.e;
            int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
            Integer num = this.f;
            int iHashCode6 = (iHashCode5 + (num == null ? 0 : num.hashCode())) * 31;
            String str4 = this.g;
            int iHashCode7 = (iHashCode6 + (str4 == null ? 0 : str4.hashCode())) * 31;
            String str5 = this.h;
            return iHashCode7 + (str5 != null ? str5.hashCode() : 0);
        }

        public final String toString() {
            StringBuilder sbH = hza.h("ExploreCollectionSearchInfo(objectId=", this.objectId, ", listId=", this.b, ", slug=");
            rr4.B(sbH, this.c, ", name=", this.d, ", photoUrl=");
            h18.u(sbH, this.e, ", trailCount=", this.f, ", typeLabel=");
            return rr4.r(sbH, this.g, ", locationLabel=", this.h, ")");
        }
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    /* JADX INFO: loaded from: classes2.dex */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006¨\u0006\b"}, d2 = {"Lyob$b;", "", "", "a", "Ljava/lang/String;", "c", "()Ljava/lang/String;", "objectId", "base"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final /* data */ class b {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        @SerializedName("algoliaObjectId")
        private final String objectId;
        public final Long b;
        public final String c;
        public final String d;
        public final String e;
        public final String f;
        public final Integer g;
        public final String h;

        public b(Integer num, Long l, String str, String str2, String str3, String str4, String str5, String str6) {
            this.objectId = str;
            this.b = l;
            this.c = str2;
            this.d = str3;
            this.e = str4;
            this.f = str5;
            this.g = num;
            this.h = str6;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getF() {
            return this.f;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final Long getB() {
            return this.b;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final String getObjectId() {
            return this.objectId;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return Intrinsics.f(this.objectId, bVar.objectId) && Intrinsics.f(this.b, bVar.b) && Intrinsics.f(this.c, bVar.c) && Intrinsics.f(this.d, bVar.d) && Intrinsics.f(this.e, bVar.e) && Intrinsics.f(this.f, bVar.f) && Intrinsics.f(this.g, bVar.g) && Intrinsics.f(this.h, bVar.h);
        }

        public final int hashCode() {
            int iHashCode = (this.objectId == null ? 0 : this.objectId.hashCode()) * 31;
            Long l = this.b;
            int iHashCode2 = (iHashCode + (l == null ? 0 : l.hashCode())) * 31;
            String str = this.c;
            int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.d;
            int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.e;
            int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.f;
            int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
            Integer num = this.g;
            int iHashCode7 = (iHashCode6 + (num == null ? 0 : num.hashCode())) * 31;
            String str5 = this.h;
            return iHashCode7 + (str5 != null ? str5.hashCode() : 0);
        }

        public final String toString() {
            StringBuilder sbH = hza.h("GuideSearchInfo(objectId=", this.objectId, ", guideId=", this.b, ", slug=");
            rr4.B(sbH, this.c, ", name=", this.d, ", nameWithFormatting=");
            rr4.B(sbH, this.e, ", backgroundColorHexString=", this.f, ", trailCount=");
            sbH.append(this.g);
            sbH.append(", photoUrl=");
            sbH.append(this.h);
            sbH.append(")");
            return sbH.toString();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    /* JADX INFO: loaded from: classes2.dex */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0016X\u0097\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006¨\u0006\b"}, d2 = {"Lyob$c;", "Lfpb;", "", "a", "Ljava/lang/String;", "b", "()Ljava/lang/String;", "objectId", "base"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final /* data */ class c implements fpb {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        @SerializedName("algoliaObjectId")
        private final String objectId;
        public final Long b;
        public final String c;
        public final String d;
        public final String e;
        public final Integer f;
        public final String g;
        public final String h;

        public c(Integer num, Long l, String str, String str2, String str3, String str4, String str5, String str6) {
            this.objectId = str;
            this.b = l;
            this.c = str2;
            this.d = str3;
            this.e = str4;
            this.f = num;
            this.g = str5;
            this.h = str6;
        }

        @Override // defpackage.fpb
        /* JADX INFO: renamed from: a, reason: from getter */
        public final Long getB() {
            return this.b;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getObjectId() {
            return this.objectId;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final String getC() {
            return this.c;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            return Intrinsics.f(this.objectId, cVar.objectId) && Intrinsics.f(this.b, cVar.b) && Intrinsics.f(this.c, cVar.c) && Intrinsics.f(this.d, cVar.d) && Intrinsics.f(this.e, cVar.e) && Intrinsics.f(this.f, cVar.f) && Intrinsics.f(this.g, cVar.g) && Intrinsics.f(this.h, cVar.h);
        }

        public final int hashCode() {
            int iHashCode = (this.objectId == null ? 0 : this.objectId.hashCode()) * 31;
            Long l = this.b;
            int iHashCode2 = (iHashCode + (l == null ? 0 : l.hashCode())) * 31;
            String str = this.c;
            int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.d;
            int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.e;
            int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
            Integer num = this.f;
            int iHashCode6 = (iHashCode5 + (num == null ? 0 : num.hashCode())) * 31;
            String str4 = this.g;
            int iHashCode7 = (iHashCode6 + (str4 == null ? 0 : str4.hashCode())) * 31;
            String str5 = this.h;
            return iHashCode7 + (str5 != null ? str5.hashCode() : 0);
        }

        public final String toString() {
            StringBuilder sbH = hza.h("SponsoredListSearchInfo(objectId=", this.objectId, ", listId=", this.b, ", slug=");
            rr4.B(sbH, this.c, ", name=", this.d, ", photoUrl=");
            h18.u(sbH, this.e, ", trailCount=", this.f, ", typeLabel=");
            return rr4.r(sbH, this.g, ", locationLabel=", this.h, ")");
        }
    }

    public yob(String str, dpb dpbVar, String str2, ysb ysbVar, veb vebVar, String str3, Filter filter, cpb cpbVar, String str4, b bVar, List list, String str5, xob xobVar, vrb vrbVar, wrb wrbVar, q6p q6pVar, String str6, boolean z, double d, hsb hsbVar, yrb yrbVar, epb epbVar, List list2, c cVar, a aVar, int i) {
        ysb ysbVar2 = (i & 8) != 0 ? null : ysbVar;
        veb vebVar2 = (i & 16) != 0 ? null : vebVar;
        Filter filter2 = (i & 64) != 0 ? null : filter;
        cpb cpbVar2 = (i & 256) != 0 ? null : cpbVar;
        String str7 = (i & 512) != 0 ? null : str4;
        b bVar2 = (i & 1024) != 0 ? null : bVar;
        List list3 = (i & 2048) != 0 ? y9a.b : list;
        String str8 = (i & 4096) != 0 ? "" : str5;
        xob xobVar2 = (i & 8192) != 0 ? xob.UNKNOWN : xobVar;
        vrb vrbVar2 = (i & 16384) != 0 ? null : vrbVar;
        wrb wrbVar2 = (32768 & i) != 0 ? null : wrbVar;
        q6p q6pVar2 = (65536 & i) != 0 ? null : q6pVar;
        String str9 = (131072 & i) != 0 ? null : str6;
        boolean z2 = (i & 262144) != 0 ? false : z;
        double d2 = (i & 524288) != 0 ? 0.0d : d;
        hsb hsbVar2 = (i & ByteChannelKt.CHANNEL_MAX_SIZE) != 0 ? null : hsbVar;
        yrb yrbVar2 = (i & 2097152) != 0 ? null : yrbVar;
        epb epbVar2 = (i & 4194304) != 0 ? null : epbVar;
        List list4 = (i & 8388608) != 0 ? y9a.b : list2;
        c cVar2 = (i & 16777216) != 0 ? null : cVar;
        a aVar2 = (i & 33554432) != 0 ? null : aVar;
        str.getClass();
        dpbVar.getClass();
        str2.getClass();
        str3.getClass();
        list3.getClass();
        str8.getClass();
        xobVar2.getClass();
        list4.getClass();
        this.a = str;
        this.b = dpbVar;
        this.objectId = str2;
        this.d = ysbVar2;
        this.e = vebVar2;
        this.f = str3;
        this.g = filter2;
        this.h = cpbVar2;
        this.i = str7;
        this.j = bVar2;
        this.k = list3;
        this.l = str8;
        this.m = xobVar2;
        this.n = vrbVar2;
        this.o = wrbVar2;
        this.p = q6pVar2;
        this.q = str9;
        this.r = z2;
        this.s = d2;
        this.t = hsbVar2;
        this.u = yrbVar2;
        this.v = epbVar2;
        this.w = list4;
        this.x = cVar2;
        this.y = aVar2;
    }

    public final Location a() {
        i70 i70VarB;
        i70 i70VarB2;
        k8j k8jVar;
        k8j k8jVar2;
        Location location = new Location("");
        switch (gpb.a[this.b.ordinal()]) {
            case 1:
                ysb ysbVar = this.d;
                location.setLatitude((ysbVar == null || (i70VarB2 = ysbVar.b()) == null) ? 0.0d : i70VarB2.b().b);
                location.setLongitude((ysbVar == null || (i70VarB = ysbVar.b()) == null) ? 0.0d : i70VarB.b().c);
                break;
            case 2:
            case 3:
            case 4:
            case 5:
                veb vebVar = this.e;
                location.setLatitude((vebVar == null || (k8jVar2 = vebVar.d) == null) ? 0.0d : k8jVar2.getLat());
                location.setLongitude((vebVar == null || (k8jVar = vebVar.d) == null) ? 0.0d : k8jVar.getLng());
                break;
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
                break;
            default:
                k530.a();
                return null;
        }
        if (location.getLatitude() == 0.0d || location.getLongitude() == 0.0d) {
            return null;
        }
        return location;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getObjectId() {
        return this.objectId;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof yob)) {
            return false;
        }
        yob yobVar = (yob) obj;
        return Intrinsics.f(this.a, yobVar.a) && this.b == yobVar.b && Intrinsics.f(this.objectId, yobVar.objectId) && Intrinsics.f(this.d, yobVar.d) && Intrinsics.f(this.e, yobVar.e) && Intrinsics.f(this.f, yobVar.f) && Intrinsics.f(this.g, yobVar.g) && this.h == yobVar.h && Intrinsics.f(this.i, yobVar.i) && Intrinsics.f(this.j, yobVar.j) && Intrinsics.f(this.k, yobVar.k) && Intrinsics.f(this.l, yobVar.l) && this.m == yobVar.m && Intrinsics.f(this.n, yobVar.n) && Intrinsics.f(this.o, yobVar.o) && Intrinsics.f(this.p, yobVar.p) && Intrinsics.f(this.q, yobVar.q) && this.r == yobVar.r && n3l.g(this.s, yobVar.s) && Intrinsics.f(this.t, yobVar.t) && Intrinsics.f(this.u, yobVar.u) && Intrinsics.f(this.v, yobVar.v) && Intrinsics.f(this.w, yobVar.w) && Intrinsics.f(this.x, yobVar.x) && Intrinsics.f(this.y, yobVar.y);
    }

    public final int hashCode() {
        int iA = fbu.a((this.b.hashCode() + (this.a.hashCode() * 31)) * 31, 31, this.objectId);
        ysb ysbVar = this.d;
        int iHashCode = (iA + (ysbVar == null ? 0 : ysbVar.hashCode())) * 31;
        veb vebVar = this.e;
        int iA2 = fbu.a((iHashCode + (vebVar == null ? 0 : vebVar.hashCode())) * 31, 31, this.f);
        Filter filter = this.g;
        int iHashCode2 = (iA2 + (filter == null ? 0 : filter.hashCode())) * 961;
        cpb cpbVar = this.h;
        int iHashCode3 = (iHashCode2 + (cpbVar == null ? 0 : cpbVar.hashCode())) * 31;
        String str = this.i;
        int iHashCode4 = (iHashCode3 + (str == null ? 0 : str.hashCode())) * 31;
        b bVar = this.j;
        int iHashCode5 = (this.m.hashCode() + fbu.a(fbu.b((iHashCode4 + (bVar == null ? 0 : bVar.hashCode())) * 31, 31, this.k), 31, this.l)) * 31;
        vrb vrbVar = this.n;
        int iHashCode6 = (iHashCode5 + (vrbVar == null ? 0 : vrbVar.hashCode())) * 31;
        wrb wrbVar = this.o;
        int iHashCode7 = (iHashCode6 + (wrbVar == null ? 0 : wrbVar.hashCode())) * 31;
        q6p q6pVar = this.p;
        int iC = (iHashCode7 + (q6pVar == null ? 0 : q6p.c(q6pVar.e()))) * 31;
        String str2 = this.q;
        int iA3 = jg3.a(this.s, jg3.b((iC + (str2 == null ? 0 : str2.hashCode())) * 31, 31, this.r), 31);
        hsb hsbVar = this.t;
        int iHashCode8 = (iA3 + (hsbVar == null ? 0 : hsbVar.hashCode())) * 31;
        yrb yrbVar = this.u;
        int iHashCode9 = (iHashCode8 + (yrbVar == null ? 0 : yrbVar.hashCode())) * 31;
        epb epbVar = this.v;
        int iB = fbu.b((iHashCode9 + (epbVar == null ? 0 : epbVar.hashCode())) * 31, 31, this.w);
        c cVar = this.x;
        int iHashCode10 = (iB + (cVar == null ? 0 : cVar.hashCode())) * 31;
        a aVar = this.y;
        return Integer.hashCode(0) + ((iHashCode10 + (aVar == null ? 0 : aVar.hashCode())) * 31);
    }

    public final String toString() {
        String str = this.objectId;
        String strK = n3l.k(this.s);
        StringBuilder sb = new StringBuilder("ExploreSearchItem(name=");
        sb.append(this.a);
        sb.append(", type=");
        sb.append(this.b);
        sb.append(", objectId=");
        sb.append(str);
        sb.append(", trail=");
        sb.append(this.d);
        sb.append(", exploreLocation=");
        sb.append(this.e);
        sb.append(", highlightedName=");
        sb.append(this.f);
        sb.append(", filter=");
        sb.append(this.g);
        sb.append(", exploreBounds=null, subType=");
        sb.append(this.h);
        sb.append(", subText=");
        sb.append(this.i);
        sb.append(", guideInfo=");
        sb.append(this.j);
        sb.append(", relatedGuides=");
        sb.append(this.k);
        sb.append(", shortName=");
        sb.append(this.l);
        sb.append(", areaType=");
        sb.append(this.m);
        sb.append(", exploreSearchPark=");
        sb.append(this.n);
        sb.append(", exploreSearchPoi=");
        sb.append(this.o);
        sb.append(", parkId=");
        sb.append(this.p);
        sb.append(", encodedPolyline=");
        hza.j(this.q, ", isClosed=", ", length=", sb, this.r);
        sb.append(strK);
        sb.append(", ugcContent=");
        sb.append(this.t);
        sb.append(", badge=");
        sb.append(this.u);
        sb.append(", reviewItem=");
        sb.append(this.v);
        sb.append(", relatedLists=");
        sb.append(this.w);
        sb.append(", sponsoredListInfo=");
        sb.append(this.x);
        sb.append(", exploreCollectionInfo=");
        sb.append(this.y);
        sb.append(", reviewCount=0)");
        return sb.toString();
    }
}
