package defpackage;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public abstract class nmp {
    public static Serializable a(List list) {
        try {
            ect ectVar = gct.c;
            List list2 = list;
            ArrayList arrayList = new ArrayList(jz4.q(10, list2));
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                Object objF = f((pfa.a.b) it.next());
                hzg.W(objF);
                arrayList.add((jnp) objF);
            }
            return arrayList;
        } catch (Throwable th) {
            ect ectVar2 = gct.c;
            return new fct(th);
        }
    }

    public static Object b(pfa.a.b bVar) {
        bVar.getClass();
        try {
            ect ectVar = gct.c;
            List links = bVar.getLinks();
            if (links == null) {
                throw new IllegalStateException("links is a required field");
            }
            List list = links;
            ArrayList arrayList = new ArrayList(jz4.q(10, list));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                Object objE = e((pfa.a.b.C0090b) it.next());
                hzg.W(objE);
                arrayList.add((zep) objE);
            }
            return new anp(arrayList);
        } catch (Throwable th) {
            ect ectVar2 = gct.c;
            return new fct(th);
        }
    }

    public static Object c(pfa.a.C0088a c0088a) {
        try {
            ect ectVar = gct.c;
            String str = c0088a.getIo.ktor.http.LinkHeader.Parameters.Title java.lang.String();
            if (str == null) {
                str = "";
            }
            return new h2l(str);
        } catch (Throwable th) {
            ect ectVar2 = gct.c;
            return new fct(th);
        }
    }

    public static Object d(pfa.a.b.C0089a c0089a) {
        c0089a.getClass();
        try {
            ect ectVar = gct.c;
            for (Object obj : l48.getEntries()) {
                String strName = ((l48) obj).name();
                String day = c0089a.getDay();
                if (day == null) {
                    throw new IllegalStateException("day is a required field");
                }
                if (Intrinsics.f(strName, day)) {
                    l48 l48Var = (l48) obj;
                    String schedule = c0089a.getSchedule();
                    if (schedule != null) {
                        return new n48(l48Var, schedule);
                    }
                    throw new IllegalStateException("schedule is a required field");
                }
            }
            throw new NoSuchElementException("Collection contains no element matching the predicate.");
        } catch (Throwable th) {
            ect ectVar2 = gct.c;
            return new fct(th);
        }
    }

    public static Object e(pfa.a.b.C0090b c0090b) {
        yep yepVar;
        c0090b.getClass();
        try {
            ect ectVar = gct.c;
            String str = c0090b.getIo.ktor.http.LinkHeader.Parameters.Title java.lang.String();
            if (str == null) {
                throw new IllegalStateException("park link title is a required field");
            }
            String description = c0090b.getDescription();
            if (description == null) {
                description = "";
            }
            pfa.a.b.C0090b.EnumC0091a enumC0091a = c0090b.getIo.ktor.http.LinkHeader.Parameters.Rel java.lang.String();
            if (enumC0091a != null) {
                switch (mmp.b[enumC0091a.ordinal()]) {
                    case 1:
                        yepVar = yep.ContactPhone;
                        break;
                    case 2:
                        yepVar = yep.External;
                        break;
                    case 3:
                        yepVar = yep.ParkAccessibility;
                        break;
                    case 4:
                        yepVar = yep.ParkAlerts;
                        break;
                    case 5:
                        yepVar = yep.ParkHoursContact;
                        break;
                    case 6:
                        yepVar = yep.ParkPassesFees;
                        break;
                    default:
                        throw new NoWhenBranchMatchedException();
                }
                if (yepVar != null) {
                    String href = c0090b.getHref();
                    if (href != null) {
                        return new zep(str, description, yepVar, href);
                    }
                    throw new IllegalStateException("park link href is a required field");
                }
            }
            throw new IllegalStateException("park link rel is a required field");
        } catch (Throwable th) {
            ect ectVar2 = gct.c;
            return new fct(th);
        }
    }

    public static Object f(pfa.a.b bVar) {
        Object fctVar;
        Object fctVar2;
        bVar.getClass();
        try {
            ect ectVar = gct.c;
            pfa.a.b.c cVar = bVar.getIo.ktor.http.LinkHeader.Parameters.Type java.lang.String();
            switch (cVar == null ? -1 : mmp.a[cVar.ordinal()]) {
                case 1:
                    try {
                        String str = bVar.getIo.ktor.http.LinkHeader.Parameters.Title java.lang.String();
                        if (str == null) {
                            throw new IllegalStateException("title is a required field");
                        }
                        fctVar = new cnp(str);
                        hzg.W(fctVar);
                        return (jnp) fctVar;
                    } catch (Throwable th) {
                        ect ectVar2 = gct.c;
                        fctVar = new fct(th);
                    }
                    break;
                case 2:
                    try {
                        fctVar2 = new bnp(bVar.getPadding());
                        break;
                    } catch (Throwable th2) {
                        ect ectVar3 = gct.c;
                        fctVar2 = new fct(th2);
                    }
                    hzg.W(fctVar2);
                    return (jnp) fctVar2;
                case 3:
                    Object objJ = j(bVar);
                    hzg.W(objJ);
                    return (jnp) objJ;
                case 4:
                    Object objK = k(bVar);
                    hzg.W(objK);
                    return (jnp) objK;
                case 5:
                    Object objG = g(bVar);
                    hzg.W(objG);
                    return (jnp) objG;
                case 6:
                    Object objH = h(bVar);
                    hzg.W(objH);
                    return (jnp) objH;
                case 7:
                    Object objB = b(bVar);
                    hzg.W(objB);
                    return (jnp) objB;
                case 8:
                    Object objI = i(bVar);
                    hzg.W(objI);
                    return (jnp) objI;
                default:
                    throw new IllegalStateException("unknown section type");
            }
        } catch (Throwable th3) {
            ect ectVar4 = gct.c;
            return new fct(th3);
        }
        ect ectVar5 = gct.c;
        return new fct(th3);
    }

    public static Object g(pfa.a.b bVar) {
        bVar.getClass();
        try {
            ect ectVar = gct.c;
            String str = bVar.getIo.ktor.http.LinkHeader.Parameters.Title java.lang.String();
            if (str == null) {
                throw new IllegalStateException("title is a required field");
            }
            String description = bVar.getDescription();
            if (description != null) {
                return new dnp(str, description);
            }
            throw new IllegalStateException("description is a required field");
        } catch (Throwable th) {
            ect ectVar2 = gct.c;
            return new fct(th);
        }
    }

    public static Object h(pfa.a.b bVar) {
        bVar.getClass();
        try {
            ect ectVar = gct.c;
            String str = bVar.getIo.ktor.http.LinkHeader.Parameters.Title java.lang.String();
            if (str == null) {
                throw new IllegalStateException("title is a required field");
            }
            String description = bVar.getDescription();
            if (description == null) {
                description = "";
            }
            List dailyHours = bVar.getDailyHours();
            if (dailyHours == null) {
                throw new IllegalStateException("dailyHours is a required field");
            }
            List list = dailyHours;
            ArrayList arrayList = new ArrayList(jz4.q(10, list));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                Object objD = d((pfa.a.b.C0089a) it.next());
                hzg.W(objD);
                arrayList.add((n48) objD);
            }
            return new enp(str, description, arrayList);
        } catch (Throwable th) {
            ect ectVar2 = gct.c;
            return new fct(th);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [y9a] */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.util.ArrayList] */
    public static Object i(pfa.a.b bVar) {
        ?? arrayList;
        bVar.getClass();
        try {
            ect ectVar = gct.c;
            String str = bVar.getIo.ktor.http.LinkHeader.Parameters.Title java.lang.String();
            if (str == null) {
                throw new IllegalStateException("title is a required field");
            }
            String description = bVar.getDescription();
            if (description == null) {
                description = "";
            }
            List links = bVar.getLinks();
            if (links != null) {
                List list = links;
                arrayList = new ArrayList(jz4.q(10, list));
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    Object objE = e((pfa.a.b.C0090b) it.next());
                    hzg.W(objE);
                    arrayList.add((zep) objE);
                }
            } else {
                arrayList = y9a.b;
            }
            String cost = bVar.getCost();
            if (cost != null) {
                return new fnp(str, description, cost, arrayList);
            }
            throw new IllegalStateException("cost is a required field");
        } catch (Throwable th) {
            ect ectVar2 = gct.c;
            return new fct(th);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [y9a] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v2, types: [java.util.ArrayList] */
    public static Object j(pfa.a.b bVar) {
        ?? arrayList;
        bVar.getClass();
        try {
            ect ectVar = gct.c;
            String description = bVar.getDescription();
            if (description == null) {
                throw new IllegalStateException("description is a required field");
            }
            List links = bVar.getLinks();
            if (links != null) {
                List list = links;
                arrayList = new ArrayList(jz4.q(10, list));
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    Object objE = e((pfa.a.b.C0090b) it.next());
                    hzg.W(objE);
                    arrayList.add((zep) objE);
                }
            } else {
                arrayList = y9a.b;
            }
            return new hnp(description, arrayList);
        } catch (Throwable th) {
            ect ectVar2 = gct.c;
            return new fct(th);
        }
    }

    public static Object k(pfa.a.b bVar) {
        bVar.getClass();
        try {
            ect ectVar = gct.c;
            String str = bVar.getIo.ktor.http.LinkHeader.Parameters.Title java.lang.String();
            if (str == null) {
                throw new IllegalStateException("title is a required field");
            }
            String description = bVar.getDescription();
            if (description != null) {
                return new inp(str, description, bVar.getExpanded());
            }
            throw new IllegalStateException("description is a required field");
        } catch (Throwable th) {
            ect ectVar2 = gct.c;
            return new fct(th);
        }
    }
}
