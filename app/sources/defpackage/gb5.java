package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.a;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class gb5 implements oj8 {
    public static final xi8 e = wv7.u(new xi4((byte) 17));
    public static final xi8 f = wv7.u(new xi4((byte) 18));
    public static final xi8 g = wv7.u(new xi4((byte) 19));
    public static final xi8 h = wv7.u(new xi4((byte) 20));
    public static final xi8 i = wv7.u(new xi4((byte) 21));
    public final s9 a;
    public final List b;
    public final Map c;
    public final List d;

    public gb5(s9 s9Var) {
        s9Var.getClass();
        this.a = s9Var;
        this.b = wv7.F(this, new xi4(this));
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        oi8 oi8Var = oi8.a;
        linkedHashMap.put("location", new ri8(oi8Var, "Location object", true));
        linkedHashMap.put("postId", new ri8(oi8Var, "Post ID. This only affects myPosts sub area deep links.", true));
        linkedHashMap.put("notificationId", new ri8(oi8Var, "Notificaiton ID for a given PostId. This will be user specific and only affects myPosts sub area deeplinks.", true));
        linkedHashMap.put("commentId", new ri8(oi8Var, "Comment ID for a given PostId. This will be used specific and only affects myPosts sub area deeplinks.", true));
        Unit unit = Unit.a;
        this.c = sjk.m(linkedHashMap);
        this.d = iz4.j("qazaqtour://screen/community", "qazaqtour://screen/community/feed", "qazaqtour://screen/community/following", "qazaqtour://screen/community/local", "qazaqtour://screen/community/local?location=cityo-7202", "qazaqtour://screen/community/local?location=state-6055", "qazaqtour://screen/community/local?location=invalid-this-wont-work", "qazaqtour://screen/community/local/search", "qazaqtour://screen/community/myPosts", "qazaqtour://screen/community/connect", "qazaqtour://screen/community/notifications", "https://www.invalid.local/community/feed", "https://www.invalid.local/community/following", "https://www.invalid.local/community/local", "https://www.invalid.local/community/local?location=cityo-7202", "https://www.invalid.local/community/search", "https://www.invalid.local/community/myPosts", "https://www.invalid.local/community/connect", "https://www.invalid.local/community/notifications", "https://www.invalid.local/myPosts");
    }

    public static drl d(ji8 ji8Var, boolean z) {
        return new drl(new qb5(ji8Var.b("location"), z), null);
    }

    public static void e(vei veiVar, ji8 ji8Var, long j) {
        String strB;
        veiVar.add(new btl(Long.valueOf(j), jer.Feed, null));
        String strB2 = ji8Var.b("postId");
        if (strB2 == null || StringsKt.T(strB2)) {
            return;
        }
        String strB3 = ji8Var.b("commentId");
        if ((strB3 == null || strB3.length() == 0) && ((strB = ji8Var.b("notificationId")) == null || strB.length() == 0)) {
            return;
        }
        veiVar.add(new otl(new cew(new hnc(strB2, iz4.k(ji8Var.b("commentId")), iz4.k(ji8Var.b("notificationId"))))));
    }

    public static hj8 f() {
        wra entries = hb5.getEntries();
        ArrayList arrayList = new ArrayList(jz4.q(10, entries));
        Iterator<E> it = entries.iterator();
        while (it.hasNext()) {
            arrayList.add(((ii8) ((Enum) it.next())).getValue());
        }
        return new hj8("communitySubArea", arrayList);
    }

    @Override // defpackage.oj8
    public final Object a(ji8 ji8Var, Continuation continuation) {
        Enum r4;
        Object next;
        ws10 ws10Var = this.a.a.k;
        ws10Var.getClass();
        long jP = ws10Var.p();
        vei veiVarB = a.b();
        xi8 xi8Var = ji8Var.a;
        if (xi8Var.equals(e)) {
            e(veiVarB, ji8Var, jP);
            Unit unit = Unit.a;
        } else if (xi8Var.equals(g) || xi8Var.equals(f)) {
            veiVarB.add(d(ji8Var, true));
        } else if (xi8Var.equals(h) || xi8Var.equals(i)) {
            e(veiVarB, ji8Var, jP);
            Unit unit2 = Unit.a;
        } else {
            String strB = ji8Var.b("communitySubArea");
            if (strB != null) {
                Iterator<E> it = hb5.getEntries().iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (!Intrinsics.f(((ii8) ((Enum) next)).getValue(), strB));
                r4 = (Enum) next;
            } else {
                r4 = null;
            }
            hb5 hb5Var = (hb5) r4;
            if (hb5Var == null) {
                hb5Var = hb5.Local;
            }
            switch (fb5.a[hb5Var.ordinal()]) {
                case 1:
                case 2:
                    veiVarB.add(new drl(nb5.INSTANCE, null));
                    break;
                case 3:
                    e(veiVarB, ji8Var, jP);
                    Unit unit3 = Unit.a;
                    break;
                case 4:
                    veiVarB.add(d(ji8Var, false));
                    break;
                case 5:
                    veiVarB.add(new drl(nb5.INSTANCE, n85.Connections));
                    break;
                case 6:
                    veiVarB.add(new drl(sb5.INSTANCE, n85.NotificationInbox));
                    break;
                default:
                    k530.a();
                    return null;
            }
        }
        return new rol(a.a(veiVarB));
    }

    @Override // defpackage.oj8
    public final List b() {
        return this.d;
    }

    @Override // defpackage.oj8
    public final List c() {
        return this.b;
    }

    @Override // defpackage.oj8
    public final String getName() {
        return "CommunityStrategy";
    }

    @Override // defpackage.oj8
    public final Map getParameters() {
        return this.c;
    }
}
