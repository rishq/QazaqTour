package defpackage;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0015\b\u0087\b\u0018\u0000 :2\u00020\u0001:\u0002;<BO\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\n\u0010\u000bBW\b\u0010\u0012\u0006\u0010\r\u001a\u00020\f\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\n\u0010\u0010J'\u0010\u0019\u001a\u00020\u00162\u0006\u0010\u0011\u001a\u00020\u00002\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014H\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0012\u0010\u001a\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u001bJ\u0012\u0010\u001c\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001dJ\u0012\u0010\u001e\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001e\u0010\u001bJ\u0012\u0010\u001f\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001f\u0010\u001bJ\u0012\u0010 \u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b \u0010\u001bJ\u0012\u0010!\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b!\u0010\u001dJX\u0010\"\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b\"\u0010#J\u0010\u0010$\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b$\u0010\u001bJ\u0010\u0010%\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b%\u0010&J\u001a\u0010)\u001a\u00020(2\b\u0010'\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b)\u0010*R\"\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0003\u0010+\u0012\u0004\b-\u0010.\u001a\u0004\b,\u0010\u001bR\"\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0005\u0010/\u0012\u0004\b1\u0010.\u001a\u0004\b0\u0010\u001dR\"\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0006\u0010+\u0012\u0004\b3\u0010.\u001a\u0004\b2\u0010\u001bR\"\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0007\u0010+\u0012\u0004\b5\u0010.\u001a\u0004\b4\u0010\u001bR\"\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\b\u0010+\u0012\u0004\b7\u0010.\u001a\u0004\b6\u0010\u001bR\"\u0010\t\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\t\u0010/\u0012\u0004\b9\u0010.\u001a\u0004\b8\u0010\u001d¨\u0006="}, d2 = {"Lq3h;", "", "", "sectionType", "", "sectionIndex", "detailedSectionType", "itemType", "itemSlug", "itemIndex", "<init>", "(Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;)V", "", "seen0", "Lpmv;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Lpmv;)V", "self", "Lbl5;", "output", "Lemv;", "serialDesc", "", "write$Self$QazaqTour_infra_infra_network_model", "(Lq3h;Lbl5;Lemv;)V", "write$Self", "component1", "()Ljava/lang/String;", "component2", "()Ljava/lang/Long;", "component3", "component4", "component5", "component6", "copy", "(Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;)Lq3h;", "toString", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getSectionType", "getSectionType$annotations", "()V", "Ljava/lang/Long;", "getSectionIndex", "getSectionIndex$annotations", "getDetailedSectionType", "getDetailedSectionType$annotations", "getItemType", "getItemType$annotations", "getItemSlug", "getItemSlug$annotations", "getItemIndex", "getItemIndex$annotations", "Companion", "a", "b", "QazaqTour.infra:infra-network-model"}, k = 1, mv = {2, 4, 0}, xi = 48)
@lmv
public final /* data */ class q3h {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String detailedSectionType;
    private final Long itemIndex;
    private final String itemSlug;
    private final String itemType;
    private final Long sectionIndex;
    private final String sectionType;

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    public static final /* synthetic */ class a implements zhe {
        public static final a INSTANCE;
        private static final emv descriptor;

        static {
            a aVar = new a();
            INSTANCE = aVar;
            qjq qjqVar = new qjq("com.qazaqtour.model.cardcarouselitem.ItemEventPropertiesDto", aVar, 6);
            qjqVar.k("sectionType", true);
            qjqVar.k("sectionIndex", true);
            qjqVar.k("detailedSectionType", true);
            qjqVar.k("itemType", true);
            qjqVar.k("itemSlug", true);
            qjqVar.k("itemIndex", true);
            descriptor = qjqVar;
        }

        private a() {
        }

        @Override // defpackage.zhe
        public final egh[] childSerializers() {
            gdx gdxVar = gdx.a;
            egh eghVarV = cn3.V(gdxVar);
            ojj ojjVar = ojj.a;
            return new egh[]{eghVarV, cn3.V(ojjVar), cn3.V(gdxVar), cn3.V(gdxVar), cn3.V(gdxVar), cn3.V(ojjVar)};
        }

        @Override // defpackage.egh
        public final q3h deserialize(xh8 xh8Var) {
            String str;
            Long l;
            String str2;
            int i;
            String str3;
            Long l2;
            String str4;
            xh8Var.getClass();
            emv emvVar = descriptor;
            zk5 zk5VarB = xh8Var.b(emvVar);
            if (zk5VarB instanceof q78) {
                gdx gdxVar = gdx.a;
                ut3 ut3Var = (ut3) zk5VarB;
                String str5 = (String) ut3Var.l(emvVar, 0, gdxVar);
                ojj ojjVar = ojj.a;
                Long l3 = (Long) ut3Var.l(emvVar, 1, ojjVar);
                String str6 = (String) ut3Var.l(emvVar, 2, gdxVar);
                String str7 = (String) ut3Var.l(emvVar, 3, gdxVar);
                str = (String) ut3Var.l(emvVar, 4, gdxVar);
                l = (Long) ut3Var.l(emvVar, 5, ojjVar);
                str2 = str7;
                i = 63;
                str3 = str6;
                l2 = l3;
                str4 = str5;
            } else {
                String str8 = null;
                Long l4 = null;
                String str9 = null;
                String str10 = null;
                Long l5 = null;
                String str11 = null;
                boolean z = true;
                int i2 = 0;
                while (z) {
                    int iY = zk5VarB.y(emvVar);
                    switch (iY) {
                        case -1:
                            z = false;
                            break;
                        case 0:
                            str11 = (String) zk5VarB.l(emvVar, 0, gdx.a);
                            i2 |= 1;
                            break;
                        case 1:
                            l5 = (Long) zk5VarB.l(emvVar, 1, ojj.a);
                            i2 |= 2;
                            break;
                        case 2:
                            str10 = (String) zk5VarB.l(emvVar, 2, gdx.a);
                            i2 |= 4;
                            break;
                        case 3:
                            str9 = (String) zk5VarB.l(emvVar, 3, gdx.a);
                            i2 |= 8;
                            break;
                        case 4:
                            str8 = (String) zk5VarB.l(emvVar, 4, gdx.a);
                            i2 |= 16;
                            break;
                        case 5:
                            l4 = (Long) zk5VarB.l(emvVar, 5, ojj.a);
                            i2 |= 32;
                            break;
                        default:
                            lr6.g(iY);
                            return null;
                    }
                }
                str = str8;
                l = l4;
                str2 = str9;
                i = i2;
                str3 = str10;
                l2 = l5;
                str4 = str11;
            }
            zk5VarB.a(emvVar);
            return new q3h(i, str4, l2, str3, str2, str, l, (pmv) null);
        }

        @Override // defpackage.egh
        public final emv getDescriptor() {
            return descriptor;
        }

        @Override // defpackage.egh
        public final void serialize(taa taaVar, q3h q3hVar) {
            taaVar.getClass();
            q3hVar.getClass();
            emv emvVar = descriptor;
            bl5 bl5VarB = taaVar.b(emvVar);
            q3h.write$Self$QazaqTour_infra_infra_network_model(q3hVar, bl5VarB, emvVar);
            bl5VarB.a(emvVar);
        }

        @Override // defpackage.zhe
        public /* bridge */ egh[] typeParametersSerializers() {
            return isg.f;
        }
    }

    public /* synthetic */ q3h(int i, String str, Long l, String str2, String str3, String str4, Long l2, pmv pmvVar) {
        if ((i & 1) == 0) {
            this.sectionType = null;
        } else {
            this.sectionType = str;
        }
        if ((i & 2) == 0) {
            this.sectionIndex = null;
        } else {
            this.sectionIndex = l;
        }
        if ((i & 4) == 0) {
            this.detailedSectionType = null;
        } else {
            this.detailedSectionType = str2;
        }
        if ((i & 8) == 0) {
            this.itemType = null;
        } else {
            this.itemType = str3;
        }
        if ((i & 16) == 0) {
            this.itemSlug = null;
        } else {
            this.itemSlug = str4;
        }
        if ((i & 32) == 0) {
            this.itemIndex = null;
        } else {
            this.itemIndex = l2;
        }
    }

    public static /* synthetic */ q3h copy$default(q3h q3hVar, String str, Long l, String str2, String str3, String str4, Long l2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = q3hVar.sectionType;
        }
        if ((i & 2) != 0) {
            l = q3hVar.sectionIndex;
        }
        if ((i & 4) != 0) {
            str2 = q3hVar.detailedSectionType;
        }
        if ((i & 8) != 0) {
            str3 = q3hVar.itemType;
        }
        if ((i & 16) != 0) {
            str4 = q3hVar.itemSlug;
        }
        if ((i & 32) != 0) {
            l2 = q3hVar.itemIndex;
        }
        String str5 = str4;
        Long l3 = l2;
        return q3hVar.copy(str, l, str2, str3, str5, l3);
    }

    public static final /* synthetic */ void write$Self$QazaqTour_infra_infra_network_model(q3h self, bl5 output, emv serialDesc) {
        if (output.e(serialDesc) || self.sectionType != null) {
            output.q(serialDesc, 0, gdx.a, self.sectionType);
        }
        if (output.e(serialDesc) || self.sectionIndex != null) {
            output.q(serialDesc, 1, ojj.a, self.sectionIndex);
        }
        if (output.e(serialDesc) || self.detailedSectionType != null) {
            output.q(serialDesc, 2, gdx.a, self.detailedSectionType);
        }
        if (output.e(serialDesc) || self.itemType != null) {
            output.q(serialDesc, 3, gdx.a, self.itemType);
        }
        if (output.e(serialDesc) || self.itemSlug != null) {
            output.q(serialDesc, 4, gdx.a, self.itemSlug);
        }
        if (!output.e(serialDesc) && self.itemIndex == null) {
            return;
        }
        output.q(serialDesc, 5, ojj.a, self.itemIndex);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getSectionType() {
        return this.sectionType;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Long getSectionIndex() {
        return this.sectionIndex;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getDetailedSectionType() {
        return this.detailedSectionType;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getItemType() {
        return this.itemType;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getItemSlug() {
        return this.itemSlug;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Long getItemIndex() {
        return this.itemIndex;
    }

    public final q3h copy(String sectionType, Long sectionIndex, String detailedSectionType, String itemType, String itemSlug, Long itemIndex) {
        return new q3h(sectionType, sectionIndex, detailedSectionType, itemType, itemSlug, itemIndex);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof q3h)) {
            return false;
        }
        q3h q3hVar = (q3h) other;
        return Intrinsics.f(this.sectionType, q3hVar.sectionType) && Intrinsics.f(this.sectionIndex, q3hVar.sectionIndex) && Intrinsics.f(this.detailedSectionType, q3hVar.detailedSectionType) && Intrinsics.f(this.itemType, q3hVar.itemType) && Intrinsics.f(this.itemSlug, q3hVar.itemSlug) && Intrinsics.f(this.itemIndex, q3hVar.itemIndex);
    }

    public final String getDetailedSectionType() {
        return this.detailedSectionType;
    }

    public final Long getItemIndex() {
        return this.itemIndex;
    }

    public final String getItemSlug() {
        return this.itemSlug;
    }

    public final String getItemType() {
        return this.itemType;
    }

    public final Long getSectionIndex() {
        return this.sectionIndex;
    }

    public final String getSectionType() {
        return this.sectionType;
    }

    public int hashCode() {
        String str = this.sectionType;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Long l = this.sectionIndex;
        int iHashCode2 = (iHashCode + (l == null ? 0 : l.hashCode())) * 31;
        String str2 = this.detailedSectionType;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.itemType;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.itemSlug;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Long l2 = this.itemIndex;
        return iHashCode5 + (l2 != null ? l2.hashCode() : 0);
    }

    public String toString() {
        String str = this.sectionType;
        Long l = this.sectionIndex;
        String str2 = this.detailedSectionType;
        String str3 = this.itemType;
        String str4 = this.itemSlug;
        Long l2 = this.itemIndex;
        StringBuilder sbH = hza.h("ItemEventPropertiesDto(sectionType=", str, ", sectionIndex=", l, ", detailedSectionType=");
        rr4.B(sbH, str2, ", itemType=", str3, ", itemSlug=");
        sbH.append(str4);
        sbH.append(", itemIndex=");
        sbH.append(l2);
        sbH.append(")");
        return sbH.toString();
    }

    /* JADX INFO: renamed from: q3h$b, reason: from kotlin metadata */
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

    public static /* synthetic */ void getDetailedSectionType$annotations() {
    }

    public static /* synthetic */ void getItemIndex$annotations() {
    }

    public static /* synthetic */ void getItemSlug$annotations() {
    }

    public static /* synthetic */ void getItemType$annotations() {
    }

    public static /* synthetic */ void getSectionIndex$annotations() {
    }

    public static /* synthetic */ void getSectionType$annotations() {
    }

    public q3h() {
        this((String) null, (Long) null, (String) null, (String) null, (String) null, (Long) null, 63, (DefaultConstructorMarker) null);
    }

    public q3h(String str, Long l, String str2, String str3, String str4, Long l2) {
        this.sectionType = str;
        this.sectionIndex = l;
        this.detailedSectionType = str2;
        this.itemType = str3;
        this.itemSlug = str4;
        this.itemIndex = l2;
    }

    public /* synthetic */ q3h(String str, Long l, String str2, String str3, String str4, Long l2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : l, (i & 4) != 0 ? null : str2, (i & 8) != 0 ? null : str3, (i & 16) != 0 ? null : str4, (i & 32) != 0 ? null : l2);
    }
}
