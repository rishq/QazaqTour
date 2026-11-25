package defpackage;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class pfp {
    public static final pfp a = new pfp();

    public static Object a(nfp.c cVar) {
        cVar.getClass();
        try {
            ect ectVar = gct.c;
            List links = cVar.getLinks();
            zep zepVar = null;
            Object obj = null;
            if (links != null) {
                List list = links;
                ArrayList arrayList = new ArrayList(jz4.q(10, list));
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    Object objE = e((nfp.c.C0081c) it.next());
                    hzg.W(objE);
                    arrayList.add((zep) objE);
                }
                for (Object obj2 : arrayList) {
                    if (((zep) obj2).c == yep.ParkAlerts) {
                        obj = obj2;
                        break;
                    }
                }
                zepVar = (zep) obj;
            }
            if (zepVar == null) {
                throw new IllegalStateException("alert links rel type alerts is a required field");
            }
            String str = zepVar.a;
            nfp.c.a alertBanner = cVar.getAlertBanner();
            if (alertBanner == null) {
                throw new IllegalStateException("alertBanner is a required field");
            }
            Object objD = d(alertBanner);
            hzg.W(objD);
            jx jxVar = (jx) objD;
            Integer alertCount = cVar.getAlertCount();
            if (alertCount != null) {
                return new qgp(str, jxVar, alertCount.intValue());
            }
            throw new IllegalStateException("alert count is a required field");
        } catch (Throwable th) {
            ect ectVar2 = gct.c;
            return new fct(th);
        }
    }

    public static Serializable b(List list) {
        try {
            ect ectVar = gct.c;
            List list2 = list;
            ArrayList arrayList = new ArrayList(jz4.q(10, list2));
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                Object objI = i((nfp.c) it.next());
                hzg.W(objI);
                arrayList.add((ehp) objI);
            }
            return arrayList;
        } catch (Throwable th) {
            ect ectVar2 = gct.c;
            return new fct(th);
        }
    }

    public static Object c(nfp.a aVar) {
        Long boundaryLastUpdatedTimestamp;
        Long downloadKilobytesEstimatedByServer;
        try {
            ect ectVar = gct.c;
            Long id = aVar.getId();
            if (id == null) {
                throw new IllegalStateException("park page metadata id is a required field");
            }
            long jLongValue = id.longValue();
            String slug = aVar.getSlug();
            if (slug == null) {
                throw new IllegalStateException("park page metadata slug is a required field");
            }
            nfp.b parkDownloadInfo = aVar.getParkDownloadInfo();
            return new g2l(jLongValue, slug, new yap((parkDownloadInfo == null || (downloadKilobytesEstimatedByServer = parkDownloadInfo.getDownloadKilobytesEstimatedByServer()) == null) ? null : new uih(downloadKilobytesEstimatedByServer.longValue()), (parkDownloadInfo == null || (boundaryLastUpdatedTimestamp = parkDownloadInfo.getBoundaryLastUpdatedTimestamp()) == null) ? null : new xty(aij.D(boundaryLastUpdatedTimestamp.longValue())), parkDownloadInfo != null ? parkDownloadInfo.getDownloadTrailsCount() : null, parkDownloadInfo != null ? parkDownloadInfo.getShouldReportDownloadSize() : false), aVar.getShortName(), true);
        } catch (Throwable th) {
            ect ectVar2 = gct.c;
            return new fct(th);
        }
    }

    public static Object d(nfp.c.a aVar) {
        ix ixVar;
        try {
            ect ectVar = gct.c;
            nfp.c.a.EnumC0080a enumC0080a = aVar.getIo.ktor.http.LinkHeader.Parameters.Type java.lang.String();
            if (enumC0080a != null) {
                int i = ofp.c[enumC0080a.ordinal()];
                if (i == 1) {
                    ixVar = ix.ParkClosure;
                } else if (i == 2) {
                    ixVar = ix.Danger;
                } else {
                    if (i != 3) {
                        throw new NoWhenBranchMatchedException();
                    }
                    ixVar = ix.Info;
                }
                if (ixVar != null) {
                    String heading = aVar.getHeading();
                    String str = "";
                    if (heading == null) {
                        heading = "";
                    }
                    String subHeading = aVar.getSubHeading();
                    if (subHeading != null) {
                        str = subHeading;
                    }
                    return new jx(ixVar, heading, str);
                }
            }
            throw new IllegalStateException("alert banner type not specified");
        } catch (Throwable th) {
            ect ectVar2 = gct.c;
            return new fct(th);
        }
    }

    public static Object e(nfp.c.C0081c c0081c) {
        yep yepVar;
        c0081c.getClass();
        try {
            ect ectVar = gct.c;
            String str = c0081c.getIo.ktor.http.LinkHeader.Parameters.Title java.lang.String();
            if (str == null) {
                throw new IllegalStateException("park link title is a required field");
            }
            String description = c0081c.getDescription();
            if (description == null) {
                description = "";
            }
            nfp.c.C0081c.a aVar = c0081c.getIo.ktor.http.LinkHeader.Parameters.Rel java.lang.String();
            if (aVar != null) {
                switch (ofp.b[aVar.ordinal()]) {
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
                    String href = c0081c.getHref();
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

    public static Object f(nfp.c.d dVar) {
        dVar.getClass();
        try {
            ect ectVar = gct.c;
            String str = dVar.getOnh.MAP_MARKER_TYPE java.lang.String();
            if (str == null) {
                throw new IllegalStateException("park info stat label is a required field");
            }
            String value = dVar.getValue();
            if (value != null) {
                return new alp(str, value);
            }
            throw new IllegalStateException("park info stat value is a required field");
        } catch (Throwable th) {
            ect ectVar2 = gct.c;
            return new fct(th);
        }
    }

    public static Object g(nfp.c.e.a aVar) {
        try {
            ect ectVar = gct.c;
            Long id = aVar.getId();
            if (id == null) {
                throw new IllegalStateException("park trail profile photo id is a required field");
            }
            long jLongValue = id.longValue();
            String createdAt = aVar.getCreatedAt();
            if (createdAt == null) {
                throw new IllegalStateException("park trail profile photo createdAt is a required field");
            }
            String imgUrl = aVar.getImgUrl();
            if (imgUrl != null) {
                return new elp(jLongValue, createdAt, imgUrl);
            }
            throw new IllegalStateException("park trail profile photo imgUrl is a required field");
        } catch (Throwable th) {
            ect ectVar2 = gct.c;
            return new fct(th);
        }
    }

    public static Object h(nfp.c.e eVar) {
        eVar.getClass();
        try {
            ect ectVar = gct.c;
            Long id = eVar.getId();
            if (id == null) {
                throw new IllegalStateException("park trail id is a required field");
            }
            long jLongValue = id.longValue();
            String name = eVar.getName();
            if (name == null) {
                throw new IllegalStateException("park trail name is a required field");
            }
            Double avgRating = eVar.getAvgRating();
            if (avgRating == null) {
                throw new IllegalStateException("park trail avgRating is a required field");
            }
            double dDoubleValue = avgRating.doubleValue();
            String difficulty = eVar.getDifficulty();
            if (difficulty == null) {
                throw new IllegalStateException("park trail difficulty is a required field");
            }
            Double length = eVar.getLength();
            if (length == null) {
                throw new IllegalStateException("park trail length is a required field");
            }
            double dDoubleValue2 = length.doubleValue();
            String slug = eVar.getSlug();
            if (slug == null) {
                throw new IllegalStateException("park trail slug is a required field");
            }
            nfp.c.e.a profilePhoto = eVar.getProfilePhoto();
            elp elpVar = null;
            Object obj = null;
            if (profilePhoto != null) {
                Object objG = g(profilePhoto);
                if (!(objG instanceof fct)) {
                    obj = objG;
                }
                elpVar = (elp) obj;
            }
            Long verifiedMapId = eVar.getVerifiedMapId();
            if (verifiedMapId != null) {
                return new flp(jLongValue, name, dDoubleValue, difficulty, dDoubleValue2, slug, elpVar, verifiedMapId.longValue());
            }
            throw new IllegalStateException("park trail verifiedMapId is a required field");
        } catch (Throwable th) {
            ect ectVar2 = gct.c;
            return new fct(th);
        }
    }

    public static Object i(nfp.c cVar) {
        Object fctVar;
        Object fctVar2;
        cVar.getClass();
        try {
            ect ectVar = gct.c;
            nfp.c.f fVar = cVar.getIo.ktor.http.LinkHeader.Parameters.Type java.lang.String();
            switch (fVar == null ? -1 : ofp.a[fVar.ordinal()]) {
                case 1:
                    Object objK = k(cVar);
                    hzg.W(objK);
                    return (ehp) objK;
                case 2:
                    Object objO = o(cVar);
                    hzg.W(objO);
                    return (ehp) objO;
                case 3:
                    Object objA = a(cVar);
                    hzg.W(objA);
                    return (ehp) objA;
                case 4:
                    Object objL = l(cVar);
                    hzg.W(objL);
                    return (ehp) objL;
                case 5:
                    Object objM = m(cVar);
                    hzg.W(objM);
                    return (ehp) objM;
                case 6:
                    Object objN = n(cVar);
                    hzg.W(objN);
                    return (ehp) objN;
                case 7:
                    try {
                        String str = cVar.getIo.ktor.http.LinkHeader.Parameters.Title java.lang.String();
                        if (str == null) {
                            throw new IllegalStateException("top sights title is a required field");
                        }
                        fctVar = new chp(str);
                        hzg.W(fctVar);
                        return (ehp) fctVar;
                    } catch (Throwable th) {
                        ect ectVar2 = gct.c;
                        fctVar = new fct(th);
                    }
                    break;
                case 8:
                    try {
                        fctVar2 = new rgp(cVar.getPadding());
                        break;
                    } catch (Throwable th2) {
                        ect ectVar3 = gct.c;
                        fctVar2 = new fct(th2);
                    }
                    hzg.W(fctVar2);
                    return (ehp) fctVar2;
                default:
                    return dhp.a;
            }
        } catch (Throwable th3) {
            ect ectVar4 = gct.c;
            return new fct(th3);
        }
        ect ectVar5 = gct.c;
        return new fct(th3);
    }

    public static Object j(nfp nfpVar) {
        nfpVar.getClass();
        try {
            ect ectVar = gct.c;
            nfp.a metadata = nfpVar.getMetadata();
            if (metadata == null) {
                throw new IllegalStateException("park page metadata is a required field");
            }
            Object objC = c(metadata);
            hzg.W(objC);
            g2l g2lVar = (g2l) objC;
            List sections = nfpVar.getSections();
            if (sections == null) {
                throw new IllegalStateException("park page sections is a required field");
            }
            Serializable serializableB = b(sections);
            hzg.W(serializableB);
            return new xfp((List) serializableB, g2lVar);
        } catch (Throwable th) {
            ect ectVar2 = gct.c;
            return new fct(th);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [y9a] */
    /* JADX WARN: Type inference failed for: r0v4, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v5, types: [java.util.ArrayList] */
    public static Object k(nfp.c cVar) {
        ?? arrayList;
        ece eceVar;
        cVar.getClass();
        try {
            ect ectVar = gct.c;
            List gallerySections = cVar.getGallerySections();
            if (gallerySections != null) {
                List<nfp.c.b> list = gallerySections;
                arrayList = new ArrayList(jz4.q(10, list));
                for (nfp.c.b bVar : list) {
                    bVar.getClass();
                    int i = ofp.d[bVar.ordinal()];
                    if (i == 1) {
                        eceVar = ece.Top;
                    } else if (i == 2) {
                        eceVar = ece.Latest;
                    } else if (i == 3) {
                        eceVar = ece.Seasons;
                    } else if (i == 4) {
                        eceVar = ece.Trails;
                    } else {
                        if (i != 5) {
                            throw new NoWhenBranchMatchedException();
                        }
                        eceVar = ece.Sights;
                    }
                    arrayList.add(eceVar);
                }
            } else {
                arrayList = y9a.b;
            }
            return new sgp(arrayList);
        } catch (Throwable th) {
            ect ectVar2 = gct.c;
            return new fct(th);
        }
    }

    public static Object l(nfp.c cVar) {
        cVar.getClass();
        try {
            ect ectVar = gct.c;
            List stats = cVar.getStats();
            if (stats == null) {
                throw new IllegalStateException("park info stats is a required field");
            }
            List list = stats;
            ArrayList arrayList = new ArrayList(jz4.q(10, list));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                Object objF = f((nfp.c.d) it.next());
                hzg.W(objF);
                arrayList.add((alp) objF);
            }
            String description = cVar.getDescription();
            if (description == null) {
                description = "";
            }
            return new xgp(description, arrayList);
        } catch (Throwable th) {
            ect ectVar2 = gct.c;
            return new fct(th);
        }
    }

    public static Object m(nfp.c cVar) {
        cVar.getClass();
        try {
            ect ectVar = gct.c;
            String str = cVar.getIo.ktor.http.LinkHeader.Parameters.Title java.lang.String();
            if (str == null) {
                throw new IllegalStateException("plan your visit title is a required field");
            }
            List links = cVar.getLinks();
            if (links == null) {
                throw new IllegalStateException("plan your visit links is a required field");
            }
            List list = links;
            ArrayList arrayList = new ArrayList(jz4.q(10, list));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                Object objE = e((nfp.c.C0081c) it.next());
                hzg.W(objE);
                arrayList.add((zep) objE);
            }
            return new zgp(str, arrayList, pip.e);
        } catch (Throwable th) {
            ect ectVar2 = gct.c;
            return new fct(th);
        }
    }

    public static Object n(nfp.c cVar) {
        cVar.getClass();
        try {
            ect ectVar = gct.c;
            String str = cVar.getIo.ktor.http.LinkHeader.Parameters.Title java.lang.String();
            if (str == null) {
                throw new IllegalStateException("park popular trails title is a required field");
            }
            List trails = cVar.getTrails();
            if (trails == null) {
                throw new IllegalStateException("park trails is a required field");
            }
            List list = trails;
            ArrayList arrayList = new ArrayList(jz4.q(10, list));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                Object objH = h((nfp.c.e) it.next());
                hzg.W(objH);
                arrayList.add((flp) objH);
            }
            return new ahp(str, arrayList);
        } catch (Throwable th) {
            ect ectVar2 = gct.c;
            return new fct(th);
        }
    }

    public static Object o(nfp.c cVar) {
        cVar.getClass();
        try {
            ect ectVar = gct.c;
            String name = cVar.getName();
            if (name == null) {
                throw new IllegalStateException("park title name is a required field");
            }
            String location = cVar.getLocation();
            if (location != null) {
                return new ygp(name, location);
            }
            throw new IllegalStateException("park title location is a required field");
        } catch (Throwable th) {
            ect ectVar2 = gct.c;
            return new fct(th);
        }
    }
}
