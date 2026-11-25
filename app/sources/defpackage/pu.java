package defpackage;

import android.content.Context;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class pu {
    private static final int FIRST_IMAGE_INDEX = 0;
    public static final a Companion = new a(null);
    public static final int $stable = 8;

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    /* JADX INFO: loaded from: classes2.dex */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0015\u001a\u0004\b\u0016\u0010\u0007¨\u0006\u0017"}, d2 = {"Lpu$b;", "Lpu;", "Lb40;", b40.PRESENTATION_TYPE_MAP, "<init>", "(Lb40;)V", "component1", "()Lb40;", "copy", "(Lb40;)Lpu$b;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lb40;", "getMap", "cmty-general"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final /* data */ class b extends pu {
        public static final int $stable = 8;

        @SerializedName("additionData")
        private final b40 map;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(b40 b40Var) {
            super(null);
            b40Var.getClass();
            this.map = b40Var;
        }

        public static /* synthetic */ b copy$default(b bVar, b40 b40Var, int i, Object obj) {
            if ((i & 1) != 0) {
                b40Var = bVar.map;
            }
            return bVar.copy(b40Var);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final b40 getMap() {
            return this.map;
        }

        public final b copy(b40 map) {
            map.getClass();
            return new b(map);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof b) && Intrinsics.f(this.map, ((b) other).map);
        }

        public final b40 getMap() {
            return this.map;
        }

        public int hashCode() {
            return this.map.hashCode();
        }

        public String toString() {
            return "MapAddition(map=" + this.map + ")";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    /* JADX INFO: loaded from: classes2.dex */
    public static final class d extends pu {
        public static final int $stable = 0;
        public static final d INSTANCE = new d();

        private d() {
            super(null);
        }
    }

    public /* synthetic */ pu(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public final of0 getAnalyticsPostContentType() {
        int iW = cy3.w(this);
        if (iW != 0) {
            return iW != 1 ? of0.Unknown : of0.Activity;
        }
        return of0.Trail;
    }

    public final String getImageUrlForAddition(Context context, boolean z) {
        context.getClass();
        ri1.a.getClass();
        String strA = ri1.a(context);
        int iW = cy3.w(this);
        if (iW != 0) {
            if (iW != 1) {
                return null;
            }
            b bVar = (b) this;
            if (bVar.getMap().getPhotoCount() == 0) {
                return obq.i(context, Long.valueOf(bVar.getMap().getRemoteId()));
            }
            return z ? v5g.K(strA, bVar.getMap().getRemoteId(), zdg.c) : v5g.K(strA, bVar.getMap().getRemoteId(), beg.c);
        }
        tdg tdgVar = tdg.b;
        if (z) {
            return new oeg(strA, d6e.j(((c) this).getAdditionData().m619getIddZX2Y0k(), "trails/", "/photos/0"), eeg.c, tdgVar, null, false, null, false, false, null, null, null, null, null, null, 65520).p;
        }
        return new oeg(strA, d6e.j(((c) this).getAdditionData().m619getIddZX2Y0k(), "trails/", "/photos/0"), beg.c, tdgVar, null, false, null, false, false, null, null, null, null, null, null, 65520).p;
    }

    public final Long getRemoteId() {
        int iW = cy3.w(this);
        if (iW == 0) {
            return Long.valueOf(((c) this).getAdditionData().m619getIddZX2Y0k());
        }
        if (iW != 1) {
            return null;
        }
        return Long.valueOf(((b) this).getMap().getRemoteId());
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    /* JADX INFO: loaded from: classes2.dex */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    private pu() {
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    /* JADX INFO: loaded from: classes2.dex */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001:\u0001\u0017B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0015\u001a\u0004\b\u0016\u0010\u0007¨\u0006\u0018"}, d2 = {"Lpu$c;", "Lpu;", "Lpu$c$a;", "additionData", "<init>", "(Lpu$c$a;)V", "component1", "()Lpu$c$a;", "copy", "(Lpu$c$a;)Lpu$c;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lpu$c$a;", "getAdditionData", "a", "cmty-general"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final /* data */ class c extends pu {
        public static final int $stable = 0;

        @SerializedName("additionData")
        private final a additionData;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(a aVar) {
            super(null);
            aVar.getClass();
            this.additionData = aVar;
        }

        public static /* synthetic */ c copy$default(c cVar, a aVar, int i, Object obj) {
            if ((i & 1) != 0) {
                aVar = cVar.additionData;
            }
            return cVar.copy(aVar);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final a getAdditionData() {
            return this.additionData;
        }

        public final c copy(a additionData) {
            additionData.getClass();
            return new c(additionData);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof c) && Intrinsics.f(this.additionData, ((c) other).additionData);
        }

        public final a getAdditionData() {
            return this.additionData;
        }

        public int hashCode() {
            return this.additionData.hashCode();
        }

        public String toString() {
            return "TrailAddition(additionData=" + this.additionData + ")";
        }

        /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
        public static final class a {
            public static final int $stable = 0;
            private final long id;
            private final String name;

            private a(String str, long j) {
                str.getClass();
                this.name = str;
                this.id = j;
            }

            /* JADX INFO: renamed from: copy-xc-0xXQ$default, reason: not valid java name */
            public static /* synthetic */ a m615copyxc0xXQ$default(a aVar, String str, long j, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = aVar.name;
                }
                if ((i & 2) != 0) {
                    j = aVar.id;
                }
                return aVar.m618copyxc0xXQ(str, j);
            }

            /* JADX INFO: renamed from: component1-Ei__Vqw, reason: not valid java name */
            public final String m616component1Ei__Vqw() {
                return this.name;
            }

            /* JADX INFO: renamed from: component2-dZX2Y0k, reason: not valid java name */
            public final long m617component2dZX2Y0k() {
                return this.id;
            }

            /* JADX INFO: renamed from: copy-xc-0xXQ, reason: not valid java name */
            public final a m618copyxc0xXQ(String str, long j) {
                str.getClass();
                return new a(str, j, null);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof a)) {
                    return false;
                }
                a aVar = (a) obj;
                return Intrinsics.f(this.name, aVar.name) && v30.b(this.id, aVar.id);
            }

            /* JADX INFO: renamed from: getId-dZX2Y0k, reason: not valid java name */
            public final long m619getIddZX2Y0k() {
                return this.id;
            }

            /* JADX INFO: renamed from: getName-Ei__Vqw, reason: not valid java name */
            public final String m620getNameEi__Vqw() {
                return this.name;
            }

            public int hashCode() {
                return Long.hashCode(this.id) + (this.name.hashCode() * 31);
            }

            public String toString() {
                return u.k("TrailAdditionData(name=", sm30.H(this.name), ", id=", v30.d(this.id), ")");
            }

            public /* synthetic */ a(String str, long j, DefaultConstructorMarker defaultConstructorMarker) {
                this(str, j);
            }
        }
    }
}
