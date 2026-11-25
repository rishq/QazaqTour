package defpackage;

import com.mapbox.common.MapboxServices;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class deq implements oj8 {
    public final /* synthetic */ byte a;
    public final s9 b;
    public final List c;
    public final aaa d;
    public final List e;

    public deq(s9 s9Var, byte b) {
        this.a = b;
        s9Var.getClass();
        switch (b) {
            case 1:
                this.b = s9Var;
                ArrayList arrayList = new ArrayList();
                List listX = w52.X(new mj8[]{new cj8("user"), new dj8("userRemoteId"), new cj8("list"), new dj8("listRemoteId")});
                h18.v(arrayList, listX, listX);
                Unit unit = Unit.a;
                this.c = CollectionsKt.M0(arrayList);
                aaa aaaVar = aaa.b;
                aaaVar.getClass();
                this.d = aaaVar;
                this.e = iz4.j("alltrails://user/11975728/list/10313161", "alltrails://user/11975728/list/10313161?i=abc123");
                break;
            default:
                this.b = s9Var;
                this.c = wv7.F(this, new v3q((byte) 9));
                aaa aaaVar2 = aaa.b;
                aaaVar2.getClass();
                this.d = aaaVar2;
                this.e = iz4.j("alltrails://screen/plan", "alltrails://screen/plan/maps", "alltrails://screen/plan/favorites", "alltrails://screen/plan/lists", "alltrails://screen/favorites");
                break;
        }
    }

    /* JADX WARN: Code duplicated, block: B:41:0x0105 A[REMOVE] */
    @Override // defpackage.oj8
    public final Object a(ji8 ji8Var, Continuation continuation) {
        List listC;
        byte b = this.a;
        s9 s9Var = this.b;
        switch (b) {
            case 0:
                String str = (String) ji8Var.b.get("tab_key");
                if (str == null) {
                    listC = a.c(new itl(qnl.Lists, null));
                } else {
                    int iHashCode = str.hashCode();
                    if (iHashCode != -1785238953) {
                        if (iHashCode != 3344023) {
                            if (iHashCode == 102982549 && str.equals("lists")) {
                                listC = a.c(new itl(qnl.Lists, null));
                            } else {
                                listC = a.c(new itl(qnl.Lists, null));
                            }
                        } else if (str.equals(MapboxServices.MAPS)) {
                            qnl qnlVar = qnl.Lists;
                            ws10 ws10Var = s9Var.a.k;
                            ws10Var.getClass();
                            listC = a.c(new itl(qnlVar, new fzi(true, ws10Var.p())));
                        } else {
                            listC = a.c(new itl(qnl.Lists, null));
                        }
                    } else if (str.equals("favorites")) {
                        listC = a.c(new itl(qnl.Lists, hzi.INSTANCE));
                    } else {
                        listC = a.c(new itl(qnl.Lists, null));
                    }
                }
                return new rol(listC);
            default:
                ws10 ws10Var2 = s9Var.a.k;
                ws10Var2.getClass();
                long jP = ws10Var2.p();
                Long lA = ji8Var.a("listRemoteId");
                if (lA == null) {
                    k530.l("Required long not found for listRemoteId");
                    return null;
                }
                long jLongValue = lA.longValue();
                Long lA2 = ji8Var.a("userRemoteId");
                if (lA2 == null) {
                    k530.l("Required long not found for userRemoteId");
                    return null;
                }
                long jLongValue2 = lA2.longValue();
                boolean z = jP == jLongValue2;
                if (z) {
                    return new rol(w52.X(new oul[]{new itl(qnl.Lists, new kzi(jLongValue2, false, 0L, jLongValue, 48))}));
                }
                if (!z) {
                    return new rol(w52.X(new oul[]{new btl(lA2, jer.Feed, null), new jul(new qs10(new kzi(jLongValue2, false, 0L, jLongValue, 48)))}));
                }
                k530.a();
                return null;
        }
    }

    @Override // defpackage.oj8
    public final List b() {
        switch (this.a) {
            case 0:
                break;
        }
        return this.e;
    }

    @Override // defpackage.oj8
    public final List c() {
        switch (this.a) {
            case 0:
                break;
        }
        return this.c;
    }

    @Override // defpackage.oj8
    public final String getName() {
        switch (this.a) {
            case 0:
                return "PlanDeepLinkStrategy";
            default:
                return "UserLinkDeepLinkStrategy";
        }
    }

    @Override // defpackage.oj8
    public final Map getParameters() {
        byte b = this.a;
        return this.d;
    }
}
