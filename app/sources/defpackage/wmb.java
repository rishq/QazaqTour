package defpackage;

import com.appsflyer.AdRevenueScheme;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a;
import kotlin.coroutines.Continuation;
import kotlin.text.c;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class wmb implements oj8 {
    public final /* synthetic */ byte a;
    public final List b;
    public final aaa c;
    public final List d;

    public wmb(byte b) {
        this.a = b;
        switch (b) {
            case 1:
                zi8 zi8Var = new zi8();
                zi8Var.c(aj8.a("placeType", iz4.j("city", "state", AdRevenueScheme.COUNTRY, "area")), new dj8("placeId"));
                Unit unit = Unit.a;
                this.b = CollectionsKt.M0(zi8Var.a);
                aaa aaaVar = aaa.b;
                aaaVar.getClass();
                this.c = aaaVar;
                this.d = iz4.j("qazaqtour://city/2820", "qazaqtour://state/18", "qazaqtour://country/115", "qazaqtour://area/20");
                break;
            default:
                ArrayList arrayList = new ArrayList();
                List listX = w52.X(new mj8[]{new cj8("screen"), new cj8("explore"), new cj8("referrals")});
                h18.v(arrayList, listX, listX);
                Unit unit2 = Unit.a;
                this.b = CollectionsKt.M0(arrayList);
                aaa aaaVar2 = aaa.b;
                aaaVar2.getClass();
                this.c = aaaVar2;
                this.d = a.c("qazaqtour://screen/explore/referrals");
                break;
        }
    }

    @Override // defpackage.oj8
    public final Object a(ji8 ji8Var, Continuation continuation) {
        switch (this.a) {
            case 0:
                return new rol(w52.X(new oul[]{new srl(null, ezf.Default, kib.INSTANCE, true), ftl.INSTANCE}));
            default:
                Map map = ji8Var.b;
                return new rol(w52.X(new oul[]{new srl(null, ezf.Default, new oib(null, null, null, d6e.o(c.n((String) map.get("placeType"), "city", true) ? "cityo" : (String) map.get("placeType"), "-", (String) map.get("placeId"))), true)}));
        }
    }

    @Override // defpackage.oj8
    public final List b() {
        switch (this.a) {
            case 0:
                break;
        }
        return this.d;
    }

    @Override // defpackage.oj8
    public final List c() {
        switch (this.a) {
            case 0:
                break;
        }
        return this.b;
    }

    @Override // defpackage.oj8
    public final String getName() {
        switch (this.a) {
            case 0:
                return "ExploreScreenReferralsStrategy";
            default:
                return "PlaceStrategy";
        }
    }

    @Override // defpackage.oj8
    public final Map getParameters() {
        byte b = this.a;
        return this.c;
    }
}
