package defpackage;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public abstract class vlc {

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    public static final class a extends vlc {
        private final String errorMessage;
        private final C0099a properties;
        private final String subtitle;
        private final String title;

        /* JADX INFO: renamed from: vlc$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
        public static final class C0099a {
            private final String id;
            private final String name;
            private final String objectId;
            private final String type;

            public C0099a(String str, String str2, String str3, String str4) {
                d6e.z(str, str2, str3, str4);
                this.name = str;
                this.id = str2;
                this.type = str3;
                this.objectId = str4;
            }

            public static /* synthetic */ C0099a copy$default(C0099a c0099a, String str, String str2, String str3, String str4, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = c0099a.name;
                }
                if ((i & 2) != 0) {
                    str2 = c0099a.id;
                }
                if ((i & 4) != 0) {
                    str3 = c0099a.type;
                }
                if ((i & 8) != 0) {
                    str4 = c0099a.objectId;
                }
                return c0099a.copy(str, str2, str3, str4);
            }

            public final String component1() {
                return this.name;
            }

            public final String component2() {
                return this.id;
            }

            public final String component3() {
                return this.type;
            }

            public final String component4() {
                return this.objectId;
            }

            public final C0099a copy(String str, String str2, String str3, String str4) {
                str.getClass();
                str2.getClass();
                str3.getClass();
                str4.getClass();
                return new C0099a(str, str2, str3, str4);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof C0099a)) {
                    return false;
                }
                C0099a c0099a = (C0099a) obj;
                return Intrinsics.f(this.name, c0099a.name) && Intrinsics.f(this.id, c0099a.id) && Intrinsics.f(this.type, c0099a.type) && Intrinsics.f(this.objectId, c0099a.objectId);
            }

            public final String getId() {
                return this.id;
            }

            public final String getName() {
                return this.name;
            }

            public final String getObjectId() {
                return this.objectId;
            }

            public final String getType() {
                return this.type;
            }

            public int hashCode() {
                return this.objectId.hashCode() + fbu.a(fbu.a(this.name.hashCode() * 31, 31, this.id), 31, this.type);
            }

            public String toString() {
                String str = this.name;
                String str2 = this.id;
                return rr4.r(rr4.w("FeedSearchLocationProperties(name=", str, ", id=", str2, ", type="), this.type, ", objectId=", this.objectId, ")");
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(String str, String str2, String str3, C0099a c0099a) {
            super(null);
            str.getClass();
            str2.getClass();
            str3.getClass();
            c0099a.getClass();
            this.title = str;
            this.subtitle = str2;
            this.errorMessage = str3;
            this.properties = c0099a;
        }

        public static /* synthetic */ a copy$default(a aVar, String str, String str2, String str3, C0099a c0099a, int i, Object obj) {
            if ((i & 1) != 0) {
                str = aVar.title;
            }
            if ((i & 2) != 0) {
                str2 = aVar.subtitle;
            }
            if ((i & 4) != 0) {
                str3 = aVar.errorMessage;
            }
            if ((i & 8) != 0) {
                c0099a = aVar.properties;
            }
            return aVar.copy(str, str2, str3, c0099a);
        }

        public final String component1() {
            return this.title;
        }

        public final String component2() {
            return this.subtitle;
        }

        public final String component3() {
            return this.errorMessage;
        }

        public final C0099a component4() {
            return this.properties;
        }

        public final a copy(String str, String str2, String str3, C0099a c0099a) {
            str.getClass();
            str2.getClass();
            str3.getClass();
            c0099a.getClass();
            return new a(str, str2, str3, c0099a);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return Intrinsics.f(this.title, aVar.title) && Intrinsics.f(this.subtitle, aVar.subtitle) && Intrinsics.f(this.errorMessage, aVar.errorMessage) && Intrinsics.f(this.properties, aVar.properties);
        }

        public final String getErrorMessage() {
            return this.errorMessage;
        }

        public final C0099a getProperties() {
            return this.properties;
        }

        public final String getSubtitle() {
            return this.subtitle;
        }

        public final String getTitle() {
            return this.title;
        }

        public int hashCode() {
            return this.properties.hashCode() + fbu.a(fbu.a(this.title.hashCode() * 31, 31, this.subtitle), 31, this.errorMessage);
        }

        public String toString() {
            String str = this.title;
            String str2 = this.subtitle;
            String str3 = this.errorMessage;
            C0099a c0099a = this.properties;
            StringBuilder sbW = rr4.w("Local(title=", str, ", subtitle=", str2, ", errorMessage=");
            sbW.append(str3);
            sbW.append(", properties=");
            sbW.append(c0099a);
            sbW.append(")");
            return sbW.toString();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    public static final class b extends vlc {
        public static final b INSTANCE = new b();

        private b() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    public static final class c extends vlc {
        public static final c INSTANCE = new c();

        private c() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    public static final class d extends vlc {
        private final String subtitle;
        private final String title;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(String str, String str2) {
            super(null);
            str.getClass();
            str2.getClass();
            this.title = str;
            this.subtitle = str2;
        }

        public static /* synthetic */ d copy$default(d dVar, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = dVar.title;
            }
            if ((i & 2) != 0) {
                str2 = dVar.subtitle;
            }
            return dVar.copy(str, str2);
        }

        public final String component1() {
            return this.title;
        }

        public final String component2() {
            return this.subtitle;
        }

        public final d copy(String str, String str2) {
            str.getClass();
            str2.getClass();
            return new d(str, str2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof d)) {
                return false;
            }
            d dVar = (d) obj;
            return Intrinsics.f(this.title, dVar.title) && Intrinsics.f(this.subtitle, dVar.subtitle);
        }

        public final String getSubtitle() {
            return this.subtitle;
        }

        public final String getTitle() {
            return this.title;
        }

        public int hashCode() {
            return this.subtitle.hashCode() + (this.title.hashCode() * 31);
        }

        public String toString() {
            return u.k("Timeline(title=", this.title, ", subtitle=", this.subtitle, ")");
        }
    }

    public /* synthetic */ vlc(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private vlc() {
    }
}
