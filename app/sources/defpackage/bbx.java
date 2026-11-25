package defpackage;

import com.alltrails.infra.db.database.content.DatabaseContent;
import com.google.gson.Gson;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class bbx {
    public static final long g;
    public static final /* synthetic */ int h = 0;
    public final Gson a;
    public final DatabaseContent b;
    public final io6 c;
    public final g4y d;
    public final mv8 e;
    public final dc8 f;

    static {
        vu9 vu9Var = wu9.c;
        g = bb20.G0(1, cv9.HOURS);
    }

    public bbx(Gson gson, DatabaseContent databaseContent, io6 io6Var, g4y g4yVar, mv8 mv8Var) {
        gson.getClass();
        databaseContent.getClass();
        io6Var.getClass();
        g4yVar.getClass();
        this.a = gson;
        this.b = databaseContent;
        this.c = io6Var;
        this.d = g4yVar;
        this.e = mv8Var;
        this.f = databaseContent.z();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final cra a(long j, long j2, bbx bbxVar, bra braVar, pfa.a aVar) {
        ArrayList arrayList;
        pmp.b.c cVar;
        ArrayList arrayList2;
        ArrayList arrayList3;
        pmp.b.C0092b.a aVar2;
        pmp.b.c cVar2;
        aVar.getClass();
        pfa.a.C0088a metadata = aVar.getMetadata();
        cra craVar = null;
        pmp.a aVar3 = metadata != null ? new pmp.a(metadata.getIo.ktor.http.LinkHeader.Parameters.Title java.lang.String()) : null;
        List sections = aVar.getSections();
        if (sections != null) {
            List<pfa.a.b> list = sections;
            ArrayList arrayList4 = new ArrayList(jz4.q(10, list));
            for (pfa.a.b bVar : list) {
                pfa.a.b.c cVar3 = bVar.getIo.ktor.http.LinkHeader.Parameters.Type java.lang.String();
                if (cVar3 != null) {
                    switch (omp.a[cVar3.ordinal()]) {
                        case 1:
                            cVar2 = pmp.b.c.Header;
                            break;
                        case 2:
                            cVar2 = pmp.b.c.Divider;
                            break;
                        case 3:
                            cVar2 = pmp.b.c.TextBlock;
                            break;
                        case 4:
                            cVar2 = pmp.b.c.TextBlockExpandable;
                            break;
                        case 5:
                            cVar2 = pmp.b.c.HoursSummary;
                            break;
                        case 6:
                            cVar2 = pmp.b.c.HoursWeekly;
                            break;
                        case 7:
                            cVar2 = pmp.b.c.Contact;
                            break;
                        case 8:
                            cVar2 = pmp.b.c.PassFee;
                            break;
                        default:
                            k530.a();
                            return craVar;
                    }
                    cVar = cVar2;
                } else {
                    cVar = craVar;
                }
                String str = bVar.getIo.ktor.http.LinkHeader.Parameters.Title java.lang.String();
                boolean padding = bVar.getPadding();
                String description = bVar.getDescription();
                List links = bVar.getLinks();
                if (links != null) {
                    List<pfa.a.b.C0090b> list2 = links;
                    ArrayList arrayList5 = new ArrayList(jz4.q(10, list2));
                    for (pfa.a.b.C0090b c0090b : list2) {
                        pfa.a.b.C0090b.EnumC0091a enumC0091a = c0090b.getIo.ktor.http.LinkHeader.Parameters.Rel java.lang.String();
                        if (enumC0091a != null) {
                            switch (omp.b[enumC0091a.ordinal()]) {
                                case 1:
                                    aVar2 = pmp.b.C0092b.a.ContactPhone;
                                    break;
                                case 2:
                                    aVar2 = pmp.b.C0092b.a.External;
                                    break;
                                case 3:
                                    aVar2 = pmp.b.C0092b.a.ParkAccessibility;
                                    break;
                                case 4:
                                    aVar2 = pmp.b.C0092b.a.ParkAlerts;
                                    break;
                                case 5:
                                    aVar2 = pmp.b.C0092b.a.ParkHoursContact;
                                    break;
                                case 6:
                                    aVar2 = pmp.b.C0092b.a.ParkPassesFees;
                                    break;
                                default:
                                    k530.a();
                                    return craVar;
                            }
                        } else {
                            aVar2 = craVar;
                        }
                        arrayList5.add(new pmp.b.C0092b(aVar2, c0090b.getIo.ktor.http.LinkHeader.Parameters.Title java.lang.String(), c0090b.getDescription(), c0090b.getHref()));
                        craVar = null;
                    }
                    arrayList2 = arrayList5;
                } else {
                    arrayList2 = null;
                }
                boolean expanded = bVar.getExpanded();
                List dailyHours = bVar.getDailyHours();
                if (dailyHours != null) {
                    List<pfa.a.b.C0089a> list3 = dailyHours;
                    ArrayList arrayList6 = new ArrayList(jz4.q(10, list3));
                    for (pfa.a.b.C0089a c0089a : list3) {
                        arrayList6.add(new pmp.b.a(c0089a.getDay(), c0089a.getSchedule()));
                    }
                    arrayList3 = arrayList6;
                } else {
                    arrayList3 = null;
                }
                arrayList4.add(new pmp.b(cVar, str, padding, description, arrayList2, expanded, arrayList3, bVar.getCost()));
                craVar = null;
            }
            arrayList = arrayList4;
        } else {
            arrayList = null;
        }
        pmp pmpVar = new pmp(aVar3, arrayList);
        hzg.W(rmp.f(pmpVar));
        return new cra(0L, j, Long.valueOf(j2), braVar, 1, bbxVar.a.toJson(pmpVar));
    }
}
