package com.alltrails.alltrails.community.service.feed.models;

import defpackage.fbu;
import defpackage.u;
import defpackage.v30;
import defpackage.yic;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public abstract class b {

    /* JADX INFO: renamed from: com.alltrails.alltrails.community.service.feed.models.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    public static final class C0031b extends b {
        public static final C0031b INSTANCE = new C0031b();

        private C0031b() {
            super(null);
        }
    }

    public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private b() {
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    public static final class a extends b {
        private final String description;
        private final List<yic> photos;
        private final long trailCanonicalId;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        private a(String str, List<yic> list, long j) {
            super(null);
            str.getClass();
            list.getClass();
            this.description = str;
            this.photos = list;
            this.trailCanonicalId = j;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: renamed from: copy-7fLQYE8$default, reason: not valid java name */
        public static /* synthetic */ a m49copy7fLQYE8$default(a aVar, String str, List list, long j, int i, Object obj) {
            if ((i & 1) != 0) {
                str = aVar.description;
            }
            if ((i & 2) != 0) {
                list = aVar.photos;
            }
            if ((i & 4) != 0) {
                j = aVar.trailCanonicalId;
            }
            return aVar.m51copy7fLQYE8(str, list, j);
        }

        public final String component1() {
            return this.description;
        }

        public final List<yic> component2() {
            return this.photos;
        }

        /* JADX INFO: renamed from: component3-dZX2Y0k, reason: not valid java name */
        public final long m50component3dZX2Y0k() {
            return this.trailCanonicalId;
        }

        /* JADX INFO: renamed from: copy-7fLQYE8, reason: not valid java name */
        public final a m51copy7fLQYE8(String str, List<yic> list, long j) {
            str.getClass();
            list.getClass();
            return new a(str, list, j, null);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return Intrinsics.f(this.description, aVar.description) && Intrinsics.f(this.photos, aVar.photos) && v30.b(this.trailCanonicalId, aVar.trailCanonicalId);
        }

        public final String getDescription() {
            return this.description;
        }

        public final List<yic> getPhotos() {
            return this.photos;
        }

        /* JADX INFO: renamed from: getTrailCanonicalId-dZX2Y0k, reason: not valid java name */
        public final long m52getTrailCanonicalIddZX2Y0k() {
            return this.trailCanonicalId;
        }

        public int hashCode() {
            return Long.hashCode(this.trailCanonicalId) + fbu.b(this.description.hashCode() * 31, 31, this.photos);
        }

        public String toString() {
            String str = this.description;
            List<yic> list = this.photos;
            String strD = v30.d(this.trailCanonicalId);
            StringBuilder sb = new StringBuilder("TrailFeaturedPhotos(description=");
            sb.append(str);
            sb.append(", photos=");
            sb.append(list);
            sb.append(", trailCanonicalId=");
            return u.p(sb, strD, ")");
        }

        public /* synthetic */ a(String str, List list, long j, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, list, j);
        }
    }
}
