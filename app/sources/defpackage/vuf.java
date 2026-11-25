package defpackage;

import ch.qos.logback.classic.Level;
import io.ktor.sse.ServerSentEventKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.text.c;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class vuf implements oj8 {
    public final /* synthetic */ byte a;
    public final List b;
    public final Object c;
    public final Map d;

    public vuf(u620 u620Var) {
        this.a = (byte) 1;
        u620Var.getClass();
        this.c = u620Var;
        ArrayList arrayList = new ArrayList();
        List listX = w52.X(new mj8[]{new cj8("members"), new ej8("member_slug_key")});
        listX.getClass();
        arrayList.add(new wi8(listX));
        List listX2 = w52.X(new mj8[]{new cj8("members"), new ej8("member_slug_key")});
        h18.v(arrayList, listX2, listX2);
        Unit unit = Unit.a;
        this.b = CollectionsKt.M0(arrayList);
        this.d = sjk.m(new LinkedHashMap());
    }

    /* JADX WARN: Code duplicated, block: B:25:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:27:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:28:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:30:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:31:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:34:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:36:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:37:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:39:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:40:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:42:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:51:0x011c  */
    /* JADX WARN: Code duplicated, block: B:85:0x0206  */
    @Override // defpackage.oj8
    public final Object a(ji8 ji8Var, Continuation continuation) {
        List listC;
        iuk iukVar;
        cul bulVar;
        Object next;
        g130 g130Var;
        String strB;
        Boolean boolO0;
        boolean zBooleanValue;
        byte b = this.a;
        Object obj = this.c;
        plz llzVar = null;
        switch (b) {
            case 0:
                ws10 ws10Var = ((s9) obj).a.k;
                ws10Var.getClass();
                long jP = ws10Var.p();
                String str = (String) ji8Var.b.get("location");
                if (str == null) {
                    listC = a.c(new itl(qnl.Lists, null));
                } else {
                    int iHashCode = str.hashCode();
                    if (iHashCode != -1402931637) {
                        if (iHashCode != 109757599) {
                            if (iHashCode == 735527074 && str.equals("recordings")) {
                                listC = a.c(new drl(sb5.INSTANCE, null));
                            } else {
                                listC = a.c(new itl(qnl.Lists, null));
                            }
                        } else if (str.equals("stats")) {
                            listC = iz4.j(new btl(new Long(jP), jer.Feed, null), new mul(jP, null));
                        } else {
                            listC = a.c(new itl(qnl.Lists, null));
                        }
                    } else if (str.equals("completed")) {
                        listC = a.c(new btl(new Long(jP), jer.Completed, null));
                    } else {
                        listC = a.c(new itl(qnl.Lists, null));
                    }
                }
                return new rol(listC);
            case 1:
                if (continuation instanceof iuk) {
                    iukVar = (iuk) continuation;
                    int i = iukVar.k;
                    if ((i & Level.ALL_INT) != 0) {
                        iukVar.k = i - Level.ALL_INT;
                    } else {
                        iukVar = new iuk(this, (yk6) continuation);
                    }
                } else {
                    iukVar = new iuk(this, (yk6) continuation);
                }
                Object objA0 = iukVar.i;
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                int i2 = iukVar.k;
                if (i2 == 0) {
                    hzg.W(objA0);
                    String strT = pjf.T(ji8Var, "member_slug_key");
                    iukVar.h = ji8Var;
                    iukVar.k = 1;
                    objA0 = ((ba20) ((u620) obj)).a0(strT, iukVar);
                    if (objA0 == vo6Var) {
                        return vo6Var;
                    }
                } else {
                    if (i2 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ji8Var = iukVar.h;
                    hzg.W(objA0);
                }
                Long l = (Long) objA0;
                if (l != null) {
                    return ocr.a(new rol(w52.X(new oul[]{new btl(new Long(l.longValue()), jer.Feed, null)})));
                }
                k530.l("Unable to resolve user slug ".concat(pjf.T(ji8Var, "member_slug_key")));
                return null;
            default:
                srl srlVar = new srl(null, ezf.Default, kib.INSTANCE, false);
                Long lA = ji8Var.a("trailId");
                if (lA != null) {
                    bulVar = new ytl(lA.longValue());
                } else {
                    String str2 = (String) ji8Var.b.get("<trail_slug>");
                    if (str2 == null) {
                        k530.l("Required trail slug not found");
                        return null;
                    }
                    bulVar = new bul(str2);
                }
                String strZ = wq60.z(ji8Var);
                boolean zBooleanValue2 = ((Boolean) ((p37) obj).invoke()).booleanValue();
                f130 f130Var = g130.Companion;
                String strB2 = ji8Var.b("webToAppAction");
                f130Var.getClass();
                Iterator<E> it = g130.getEntries().iterator();
                do {
                    if (it.hasNext()) {
                        next = it.next();
                    } else {
                        next = null;
                    }
                    g130Var = (g130) next;
                    String strB3 = ji8Var.b("reviewId");
                    if (!Intrinsics.f(ji8Var.b("action_type"), "edit") && strB3 != null) {
                        llzVar = new klz("review", Long.parseLong(strB3));
                    } else if (g130Var == g130.DownloadInApp) {
                        llzVar = new mlz(zBooleanValue2, g130Var.getAnalyticsValue());
                    } else if (g130Var == g130.OpenInApp) {
                        llzVar = new llz(zBooleanValue2, g130Var.getAnalyticsValue());
                    } else if (!CollectionsKt.O(g130Var, iz4.j(g130.LiveShare, g130.Navigate))) {
                        strB = ji8Var.b("startDownload");
                        if (strB != null) {
                            boolO0 = StringsKt.o0(strB);
                        } else {
                            boolO0 = null;
                        }
                        if (boolO0 != null) {
                            zBooleanValue = boolO0.booleanValue();
                        } else {
                            zBooleanValue = false;
                        }
                        if (zBooleanValue) {
                            llzVar = olz.a;
                        }
                    }
                    return new rol(w52.X(new oul[]{srlVar, new dul(bulVar, strZ, llzVar)}));
                } while (!Intrinsics.f(strB2 != null ? c.q(strB2, ServerSentEventKt.SPACE, "_", false) : null, ((g130) next).getRawValue()));
                g130Var = (g130) next;
                String strB4 = ji8Var.b("reviewId");
                if (!Intrinsics.f(ji8Var.b("action_type"), "edit")) {
                    if (g130Var == g130.DownloadInApp) {
                        llzVar = new mlz(zBooleanValue2, g130Var.getAnalyticsValue());
                    } else if (g130Var == g130.OpenInApp) {
                        llzVar = new llz(zBooleanValue2, g130Var.getAnalyticsValue());
                    } else if (!CollectionsKt.O(g130Var, iz4.j(g130.LiveShare, g130.Navigate))) {
                        strB = ji8Var.b("startDownload");
                        if (strB != null) {
                            boolO0 = StringsKt.o0(strB);
                        } else {
                            boolO0 = null;
                        }
                        if (boolO0 != null) {
                            zBooleanValue = boolO0.booleanValue();
                        } else {
                            zBooleanValue = false;
                        }
                        if (zBooleanValue) {
                            llzVar = olz.a;
                        }
                    }
                } else if (g130Var == g130.DownloadInApp) {
                    llzVar = new mlz(zBooleanValue2, g130Var.getAnalyticsValue());
                } else if (g130Var == g130.OpenInApp) {
                    llzVar = new llz(zBooleanValue2, g130Var.getAnalyticsValue());
                } else if (!CollectionsKt.O(g130Var, iz4.j(g130.LiveShare, g130.Navigate))) {
                    strB = ji8Var.b("startDownload");
                    if (strB != null) {
                        boolO0 = StringsKt.o0(strB);
                    } else {
                        boolO0 = null;
                    }
                    if (boolO0 != null) {
                        zBooleanValue = boolO0.booleanValue();
                    } else {
                        zBooleanValue = false;
                    }
                    if (zBooleanValue) {
                        llzVar = olz.a;
                    }
                }
                return new rol(w52.X(new oul[]{srlVar, new dul(bulVar, strZ, llzVar)}));
        }
    }

    @Override // defpackage.oj8
    public final List b() {
        switch (this.a) {
            case 0:
                return iz4.j("qazaqtour://screen/history", "qazaqtour://screen/history/recordings", "qazaqtour://screen/history/completed", "qazaqtour://screen/history/stats");
            case 1:
                return iz4.j("https://www.invalid.local/members/james-yox-1", "qazaqtour://members/james-yox-1");
            default:
                return iz4.j("qazaqtour://trail/11974557", "qazaqtour://trail/10005585?gtm-campaign=hike-together", "qazaqtour://trail/us/california/lands-end-trail", "qazaqtour://trail/10275816/review/7272549?action_type=edit", "qazaqtour://trail/10241961?startDownload=true&webToAppAction=download+in+app", "https://www.invalid.local/trail/us/california/lands-end-trail", "https://www.invalid.local/de/route/germany/baden-wurttemberg/feldbergsteig", "https://www.invalid.local/trail/us/california/lands-end-trail/review/7208234?action_type=edit");
        }
    }

    @Override // defpackage.oj8
    public final List c() {
        switch (this.a) {
            case 0:
                break;
            case 1:
                break;
        }
        return this.b;
    }

    @Override // defpackage.oj8
    public final String getName() {
        switch (this.a) {
            case 0:
                return "HistoryNavStrategy";
            case 1:
                return "MemberProfileStrategy";
            default:
                return "TrailStrategy";
        }
    }

    @Override // defpackage.oj8
    public final Map getParameters() {
        switch (this.a) {
            case 0:
                return (aaa) this.d;
            case 1:
                return this.d;
            default:
                return this.d;
        }
    }

    public vuf(s9 s9Var) {
        this.a = (byte) 0;
        s9Var.getClass();
        this.c = s9Var;
        this.b = wv7.F(this, new bxe((byte) 28));
        aaa aaaVar = aaa.b;
        aaaVar.getClass();
        this.d = aaaVar;
    }

    public vuf(p37 p37Var) {
        this.a = (byte) 2;
        this.c = p37Var;
        this.d = wq60.M(this, new gl00((byte) 0));
        this.b = wv7.F(this, new gl00((byte) 1));
    }
}
