package defpackage;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class mtd implements oj8 {
    public final /* synthetic */ byte a;
    public final List b;
    public final Map c;
    public final Object d;
    public final Object e;

    public mtd(pop popVar) {
        this.a = (byte) 5;
        popVar.getClass();
        this.e = popVar;
        zi8 zi8Var = new zi8();
        zi8Var.c(new cj8("screen"), new cj8("profile"), new cj8("settings"), new cj8("manage-subscription"), new cj8("retention"));
        Unit unit = Unit.a;
        this.b = CollectionsKt.M0(zi8Var.a);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("offer", new ri8(oi8.a, "Server-defined renewal offer group name, e.g. retention_30", true));
        Unit unit2 = Unit.a;
        this.c = sjk.m(linkedHashMap);
        this.d = iz4.j("qazaqtour://screen/profile/settings/manage-subscription/retention?offer=retention_30", "qazaqtour://screen/profile/settings/manage-subscription/retention");
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0219  */
    /* JADX WARN: Code duplicated, block: B:123:0x02b3  */
    /* JADX WARN: Code duplicated, block: B:149:0x0347  */
    /* JADX WARN: Code duplicated, block: B:51:0x0101  */
    /* JADX WARN: Code duplicated, block: B:71:0x0182  */
    /* JADX WARN: Code duplicated, block: B:88:0x01cc  */
    /* JADX WARN: Code duplicated, block: B:91:0x01e3  */
    /* JADX WARN: Code duplicated, block: B:92:0x01e5  */
    /* JADX WARN: Code duplicated, block: B:94:0x0200  */
    /* JADX WARN: Code duplicated, block: B:9:0x0020  */
    /* JADX WARN: Code restructure failed: missing block: B:135:0x02f4, code lost:
    
        if (r10 == r12) goto L136;
     */
    @Override // defpackage.oj8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(defpackage.ji8 r11, kotlin.coroutines.Continuation r12) {
        /*
            Method dump skipped, instruction units count: 948
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mtd.a(ji8, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // defpackage.oj8
    public final List b() {
        switch (this.a) {
            case 0:
                return (List) this.d;
            case 1:
                return (List) this.d;
            case 2:
                return (List) this.d;
            case 3:
                return iz4.j("https://www.invalid.local/members/james-yox-1/custom-routes", "https://www.invalid.local/members/12345/custom-routes", "https://www.invalid.local/fr/members/james-yox-1/custom-routes", "qazaqtour://members/james-yox-1/custom-routes");
            case 4:
                return (List) this.d;
            case 5:
                return (List) this.d;
            default:
                return (List) this.d;
        }
    }

    @Override // defpackage.oj8
    public final List c() {
        switch (this.a) {
            case 0:
                break;
            case 1:
                break;
            case 2:
                break;
            case 3:
                break;
            case 4:
                break;
            case 5:
                break;
        }
        return this.b;
    }

    @Override // defpackage.oj8
    public final String getName() {
        switch (this.a) {
            case 0:
                return "ForYouStrategy";
            case 1:
                return "GuidePageStrategy";
            case 2:
                return "HikeTogetherEventDeepLinkStrategy";
            case 3:
                return "MemberCustomRouteStrategy";
            case 4:
                return "PartnerCollectionsDeepLinkStrategy";
            case 5:
                return "SubManagementRetentionOfferStrategy";
            default:
                return "YearInReviewDeepLinkStrategy";
        }
    }

    @Override // defpackage.oj8
    public final Map getParameters() {
        switch (this.a) {
            case 0:
                break;
            case 1:
                break;
            case 2:
                break;
            case 3:
                break;
            case 4:
                break;
            case 5:
                break;
        }
        return this.c;
    }

    public mtd(ecf ecfVar, byte b) {
        this.a = (byte) 2;
        this.e = ecfVar;
        this.b = wv7.F(this, new bxe((byte) 26));
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Unit unit = Unit.a;
        this.c = sjk.m(linkedHashMap);
        this.d = iz4.j("https://invalid.local/event/4t3pglxg5jfcjm9q5z2k7v8w0", "qazaqtour://event/4t3pglxg5jfcjm9q5z2k7v8w0");
    }

    public mtd(pxm pxmVar) {
        this.a = (byte) 4;
        this.e = pxmVar;
        this.b = wv7.F(this, new c4p((byte) 24));
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Unit unit = Unit.a;
        this.c = sjk.m(linkedHashMap);
        this.d = iz4.j("qazaqtour://partner-collections/testing-123", "https://invalid.local.inval/partner-collections/testing-123", "https://invalid.local.inval/en/partner-collections/testing-123");
    }

    public mtd(u620 u620Var, s9 s9Var) {
        this.a = (byte) 3;
        u620Var.getClass();
        s9Var.getClass();
        this.e = u620Var;
        this.d = s9Var;
        this.b = wv7.F(this, new bek((byte) 17));
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Unit unit = Unit.a;
        this.c = sjk.m(linkedHashMap);
    }

    public mtd(ecf ecfVar) {
        this.a = (byte) 1;
        this.e = ecfVar;
        this.b = wv7.F(this, new bxe((byte) 15));
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Unit unit = Unit.a;
        this.c = sjk.m(linkedHashMap);
        this.d = iz4.j("qazaqtour://guides/13", "https://www.invalid.local/guides/us/utah/hidden-gems-in-arches-national-park", "https://www.invalid.local/en/guides/us/utah/hidden-gems-in-arches-national-park");
    }

    public mtd(x66 x66Var) {
        this.a = (byte) 6;
        this.e = x66Var;
        ArrayList arrayList = new ArrayList();
        List listX = w52.X(new mj8[]{new cj8("screen"), new cj8("year-in-review")});
        h18.v(arrayList, listX, listX);
        Unit unit = Unit.a;
        this.b = CollectionsKt.M0(arrayList);
        this.c = sjk.m(new LinkedHashMap());
        this.d = a.c("qazaqtour://screen/year-in-review");
    }

    public mtd(n030 n030Var) {
        this.a = (byte) 0;
        this.e = n030Var;
        this.b = wv7.F(this, new awc((byte) 24));
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Unit unit = Unit.a;
        this.c = sjk.m(linkedHashMap);
        this.d = iz4.j("qazaqtour://screen/for-you", "https://www.invalid.local/for-you", "https://www.invalid.local/fr/for-you");
    }
}
