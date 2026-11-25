package defpackage;

import io.ktor.http.LinkHeader;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0014\b\u0087\b\u0018\u0000 92\u00020\u0001:\u0002:;BC\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bBM\b\u0010\u0012\u0006\u0010\r\u001a\u00020\f\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\n\u0010\u0010J'\u0010\u0019\u001a\u00020\u00162\u0006\u0010\u0011\u001a\u00020\u00002\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014H\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0012\u0010\u001a\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u001bJ\u0012\u0010\u001c\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001bJ\u0012\u0010\u001d\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001d\u0010\u001bJ\u0012\u0010\u001e\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u001e\u0010\u001fJ\u0012\u0010 \u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b \u0010!JL\u0010\"\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\bHÆ\u0001¢\u0006\u0004\b\"\u0010#J\u0010\u0010$\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b$\u0010\u001bJ\u0010\u0010%\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b%\u0010&J\u001a\u0010)\u001a\u00020(2\b\u0010'\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b)\u0010*R\"\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0003\u0010+\u0012\u0004\b-\u0010.\u001a\u0004\b,\u0010\u001bR\"\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0004\u0010+\u0012\u0004\b0\u0010.\u001a\u0004\b/\u0010\u001bR\"\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0005\u0010+\u0012\u0004\b2\u0010.\u001a\u0004\b1\u0010\u001bR\"\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0007\u00103\u0012\u0004\b5\u0010.\u001a\u0004\b4\u0010\u001fR\"\u0010\t\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\t\u00106\u0012\u0004\b8\u0010.\u001a\u0004\b7\u0010!¨\u0006<"}, d2 = {"Lj94;", "", "", LinkHeader.Parameters.Title, "subtitle", "imageUrl", "Lk9h;", "clickAction", "Lq3h;", "eventProperties", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lk9h;Lq3h;)V", "", "seen0", "Lpmv;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lk9h;Lq3h;Lpmv;)V", "self", "Lbl5;", "output", "Lemv;", "serialDesc", "", "write$Self$QazaqTour_infra_infra_network_model", "(Lj94;Lbl5;Lemv;)V", "write$Self", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "()Lk9h;", "component5", "()Lq3h;", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lk9h;Lq3h;)Lj94;", "toString", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getTitle", "getTitle$annotations", "()V", "getSubtitle", "getSubtitle$annotations", "getImageUrl", "getImageUrl$annotations", "Lk9h;", "getClickAction", "getClickAction$annotations", "Lq3h;", "getEventProperties", "getEventProperties$annotations", "Companion", "a", "b", "QazaqTour.infra:infra-network-model"}, k = 1, mv = {2, 4, 0}, xi = 48)
@lmv
public final /* data */ class j94 {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final k9h clickAction;
    private final q3h eventProperties;
    private final String imageUrl;
    private final String subtitle;
    private final String title;

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    public static final /* synthetic */ class a implements zhe {
        public static final a INSTANCE;
        private static final emv descriptor;

        static {
            a aVar = new a();
            INSTANCE = aVar;
            qjq qjqVar = new qjq("com.qazaqtour.model.cardcarouselitem.CardCarouselItemDto", aVar, 5);
            qjqVar.k(LinkHeader.Parameters.Title, true);
            qjqVar.k("subtitle", true);
            qjqVar.k("imageUrl", true);
            qjqVar.k("clickAction", true);
            qjqVar.k("eventProperties", true);
            descriptor = qjqVar;
        }

        private a() {
        }

        @Override // defpackage.zhe
        public final egh[] childSerializers() {
            gdx gdxVar = gdx.a;
            return new egh[]{cn3.V(gdxVar), cn3.V(gdxVar), cn3.V(gdxVar), cn3.V(o9h.a), cn3.V(q3h.a.INSTANCE)};
        }

        @Override // defpackage.egh
        public final j94 deserialize(xh8 xh8Var) {
            String str;
            k9h k9hVar;
            q3h q3hVar;
            int i;
            String str2;
            String str3;
            xh8Var.getClass();
            emv emvVar = descriptor;
            zk5 zk5VarB = xh8Var.b(emvVar);
            if (zk5VarB instanceof q78) {
                gdx gdxVar = gdx.a;
                ut3 ut3Var = (ut3) zk5VarB;
                String str4 = (String) ut3Var.l(emvVar, 0, gdxVar);
                String str5 = (String) ut3Var.l(emvVar, 1, gdxVar);
                str = (String) ut3Var.l(emvVar, 2, gdxVar);
                k9hVar = (k9h) ut3Var.l(emvVar, 3, o9h.a);
                q3hVar = (q3h) ut3Var.l(emvVar, 4, q3h.a.INSTANCE);
                i = 31;
                str2 = str5;
                str3 = str4;
            } else {
                boolean z = true;
                int i2 = 0;
                String str6 = null;
                k9h k9hVar2 = null;
                q3h q3hVar2 = null;
                String str7 = null;
                String str8 = null;
                while (z) {
                    int iY = zk5VarB.y(emvVar);
                    if (iY == -1) {
                        z = false;
                    } else if (iY == 0) {
                        str8 = (String) zk5VarB.l(emvVar, 0, gdx.a);
                        i2 |= 1;
                    } else if (iY == 1) {
                        str7 = (String) zk5VarB.l(emvVar, 1, gdx.a);
                        i2 |= 2;
                    } else if (iY == 2) {
                        str6 = (String) zk5VarB.l(emvVar, 2, gdx.a);
                        i2 |= 4;
                    } else if (iY == 3) {
                        k9hVar2 = (k9h) zk5VarB.l(emvVar, 3, o9h.a);
                        i2 |= 8;
                    } else {
                        if (iY != 4) {
                            lr6.g(iY);
                            return null;
                        }
                        q3hVar2 = (q3h) zk5VarB.l(emvVar, 4, q3h.a.INSTANCE);
                        i2 |= 16;
                    }
                }
                str = str6;
                k9hVar = k9hVar2;
                q3hVar = q3hVar2;
                i = i2;
                str2 = str7;
                str3 = str8;
            }
            zk5VarB.a(emvVar);
            return new j94(i, str3, str2, str, k9hVar, q3hVar, (pmv) null);
        }

        @Override // defpackage.egh
        public final emv getDescriptor() {
            return descriptor;
        }

        @Override // defpackage.egh
        public final void serialize(taa taaVar, j94 j94Var) {
            taaVar.getClass();
            j94Var.getClass();
            emv emvVar = descriptor;
            bl5 bl5VarB = taaVar.b(emvVar);
            j94.write$Self$QazaqTour_infra_infra_network_model(j94Var, bl5VarB, emvVar);
            bl5VarB.a(emvVar);
        }

        @Override // defpackage.zhe
        public /* bridge */ egh[] typeParametersSerializers() {
            return isg.f;
        }
    }

    public /* synthetic */ j94(int i, String str, String str2, String str3, k9h k9hVar, q3h q3hVar, pmv pmvVar) {
        if ((i & 1) == 0) {
            this.title = null;
        } else {
            this.title = str;
        }
        if ((i & 2) == 0) {
            this.subtitle = null;
        } else {
            this.subtitle = str2;
        }
        if ((i & 4) == 0) {
            this.imageUrl = null;
        } else {
            this.imageUrl = str3;
        }
        if ((i & 8) == 0) {
            this.clickAction = null;
        } else {
            this.clickAction = k9hVar;
        }
        if ((i & 16) == 0) {
            this.eventProperties = null;
        } else {
            this.eventProperties = q3hVar;
        }
    }

    public static /* synthetic */ j94 copy$default(j94 j94Var, String str, String str2, String str3, k9h k9hVar, q3h q3hVar, int i, Object obj) {
        if ((i & 1) != 0) {
            str = j94Var.title;
        }
        if ((i & 2) != 0) {
            str2 = j94Var.subtitle;
        }
        if ((i & 4) != 0) {
            str3 = j94Var.imageUrl;
        }
        if ((i & 8) != 0) {
            k9hVar = j94Var.clickAction;
        }
        if ((i & 16) != 0) {
            q3hVar = j94Var.eventProperties;
        }
        q3h q3hVar2 = q3hVar;
        String str4 = str3;
        return j94Var.copy(str, str2, str4, k9hVar, q3hVar2);
    }

    public static final /* synthetic */ void write$Self$QazaqTour_infra_infra_network_model(j94 self, bl5 output, emv serialDesc) {
        if (output.e(serialDesc) || self.title != null) {
            output.q(serialDesc, 0, gdx.a, self.title);
        }
        if (output.e(serialDesc) || self.subtitle != null) {
            output.q(serialDesc, 1, gdx.a, self.subtitle);
        }
        if (output.e(serialDesc) || self.imageUrl != null) {
            output.q(serialDesc, 2, gdx.a, self.imageUrl);
        }
        if (output.e(serialDesc) || self.clickAction != null) {
            output.q(serialDesc, 3, o9h.a, self.clickAction);
        }
        if (!output.e(serialDesc) && self.eventProperties == null) {
            return;
        }
        output.q(serialDesc, 4, q3h.a.INSTANCE, self.eventProperties);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getSubtitle() {
        return this.subtitle;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getImageUrl() {
        return this.imageUrl;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final k9h getClickAction() {
        return this.clickAction;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final q3h getEventProperties() {
        return this.eventProperties;
    }

    public final j94 copy(String title, String subtitle, String imageUrl, k9h clickAction, q3h eventProperties) {
        return new j94(title, subtitle, imageUrl, clickAction, eventProperties);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof j94)) {
            return false;
        }
        j94 j94Var = (j94) other;
        return Intrinsics.f(this.title, j94Var.title) && Intrinsics.f(this.subtitle, j94Var.subtitle) && Intrinsics.f(this.imageUrl, j94Var.imageUrl) && Intrinsics.f(this.clickAction, j94Var.clickAction) && Intrinsics.f(this.eventProperties, j94Var.eventProperties);
    }

    public final k9h getClickAction() {
        return this.clickAction;
    }

    public final q3h getEventProperties() {
        return this.eventProperties;
    }

    public final String getImageUrl() {
        return this.imageUrl;
    }

    public final String getSubtitle() {
        return this.subtitle;
    }

    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        String str = this.title;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.subtitle;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.imageUrl;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        k9h k9hVar = this.clickAction;
        int iHashCode4 = (iHashCode3 + (k9hVar == null ? 0 : k9hVar.hashCode())) * 31;
        q3h q3hVar = this.eventProperties;
        return iHashCode4 + (q3hVar != null ? q3hVar.hashCode() : 0);
    }

    public String toString() {
        String str = this.title;
        String str2 = this.subtitle;
        String str3 = this.imageUrl;
        k9h k9hVar = this.clickAction;
        q3h q3hVar = this.eventProperties;
        StringBuilder sbW = rr4.w("CardCarouselItemDto(title=", str, ", subtitle=", str2, ", imageUrl=");
        sbW.append(str3);
        sbW.append(", clickAction=");
        sbW.append(k9hVar);
        sbW.append(", eventProperties=");
        sbW.append(q3hVar);
        sbW.append(")");
        return sbW.toString();
    }

    /* JADX INFO: renamed from: j94$b, reason: from kotlin metadata */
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

    public static /* synthetic */ void getClickAction$annotations() {
    }

    public static /* synthetic */ void getEventProperties$annotations() {
    }

    public static /* synthetic */ void getImageUrl$annotations() {
    }

    public static /* synthetic */ void getSubtitle$annotations() {
    }

    public static /* synthetic */ void getTitle$annotations() {
    }

    public j94() {
        this((String) null, (String) null, (String) null, (k9h) null, (q3h) null, 31, (DefaultConstructorMarker) null);
    }

    public j94(String str, String str2, String str3, k9h k9hVar, q3h q3hVar) {
        this.title = str;
        this.subtitle = str2;
        this.imageUrl = str3;
        this.clickAction = k9hVar;
        this.eventProperties = q3hVar;
    }

    public /* synthetic */ j94(String str, String str2, String str3, k9h k9hVar, q3h q3hVar, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? null : k9hVar, (i & 16) != 0 ? null : q3hVar);
    }
}
