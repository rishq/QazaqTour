package defpackage;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public abstract class ifp {
    public static Serializable a(List list, Function2 function2) {
        Object obj;
        try {
            ect ectVar = gct.c;
            List list2 = list;
            ArrayList arrayList = new ArrayList(jz4.q(10, list2));
            int i = 0;
            for (Object obj2 : list2) {
                int i2 = i + 1;
                if (i < 0) {
                    iz4.p();
                    throw null;
                }
                nfa.a.c cVar = (nfa.a.c) obj2;
                Object objJ = j(cVar);
                Throwable thB = gct.b(objJ);
                if (thB == null) {
                    obj = (ehp) objJ;
                } else {
                    function2.invoke("Failed to convert park page section at index=" + i + " type=" + cVar.getIo.ktor.http.LinkHeader.Parameters.Type java.lang.String(), thB);
                    obj = dhp.a;
                }
                arrayList.add(obj);
                i = i2;
            }
            return arrayList;
        } catch (Throwable th) {
            ect ectVar2 = gct.c;
            return new fct(th);
        }
    }

    public static Object b(nfa.a.c cVar) {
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
                    Object objF = f((nfa.a.c.e) it.next());
                    hzg.W(objF);
                    arrayList.add((zep) objF);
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
            nfa.a.c.C0075a alertBanner = cVar.getAlertBanner();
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

    public static Object c(nfa.a.C0074a c0074a) {
        Boolean isInteractive;
        Long boundaryLastUpdatedTimestamp;
        Long downloadKilobytesEstimatedByServer;
        try {
            ect ectVar = gct.c;
            Long id = c0074a.getId();
            if (id == null) {
                throw new IllegalStateException("park page metadata id is a required field");
            }
            long jLongValue = id.longValue();
            String slug = c0074a.getSlug();
            if (slug == null) {
                throw new IllegalStateException("park page metadata slug is a required field");
            }
            nfa.a.b parkDownloadInfo = c0074a.getParkDownloadInfo();
            yap yapVar = new yap((parkDownloadInfo == null || (downloadKilobytesEstimatedByServer = parkDownloadInfo.getDownloadKilobytesEstimatedByServer()) == null) ? null : new uih(downloadKilobytesEstimatedByServer.longValue()), (parkDownloadInfo == null || (boundaryLastUpdatedTimestamp = parkDownloadInfo.getBoundaryLastUpdatedTimestamp()) == null) ? null : new xty(aij.D(boundaryLastUpdatedTimestamp.longValue())), parkDownloadInfo != null ? parkDownloadInfo.getDownloadTrailsCount() : null, parkDownloadInfo != null ? parkDownloadInfo.getShouldReportDownloadSize() : false);
            String shortName = c0074a.getShortName();
            nfa.a.b parkDownloadInfo2 = c0074a.getParkDownloadInfo();
            return new g2l(jLongValue, slug, yapVar, shortName, (parkDownloadInfo2 == null || (isInteractive = parkDownloadInfo2.getIsInteractive()) == null) ? false : isInteractive.booleanValue());
        } catch (Throwable th) {
            ect ectVar2 = gct.c;
            return new fct(th);
        }
    }

    public static Object d(nfa.a.c.C0075a c0075a) {
        ix ixVar;
        try {
            ect ectVar = gct.c;
            nfa.a.c.C0075a.EnumC0076a enumC0076a = c0075a.getIo.ktor.http.LinkHeader.Parameters.Type java.lang.String();
            if (enumC0076a != null) {
                int i = hfp.d[enumC0076a.ordinal()];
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
                    String heading = c0075a.getHeading();
                    String str = "";
                    if (heading == null) {
                        heading = "";
                    }
                    String subHeading = c0075a.getSubHeading();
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

    public static Object e(nfa.a.c.C0077c c0077c) {
        c0077c.getClass();
        try {
            ect ectVar = gct.c;
            String objectId = c0077c.getObjectId();
            if (objectId == null) {
                throw new IllegalStateException("guide objectId is a required field");
            }
            Long id = c0077c.getId();
            if (id == null) {
                throw new IllegalStateException("guide id is a required field");
            }
            long jLongValue = id.longValue();
            String slug = c0077c.getSlug();
            if (slug == null) {
                throw new IllegalStateException("guide slug is a required field");
            }
            String topic = c0077c.getTopic();
            if (topic == null) {
                topic = "";
            }
            String str = topic;
            String name = c0077c.getName();
            if (name == null) {
                throw new IllegalStateException("guide name is a required field");
            }
            String nameWithFormatting = c0077c.getNameWithFormatting();
            if (nameWithFormatting == null) {
                throw new IllegalStateException("guide name_with_formatting is a required field");
            }
            String backgroundColor = c0077c.getBackgroundColor();
            if (backgroundColor == null) {
                throw new IllegalStateException("guide background_color is a required field");
            }
            String photoUrl = c0077c.getPhotoUrl();
            if (photoUrl == null) {
                throw new IllegalStateException("guide photo_url is a required field");
            }
            String type = c0077c.getType();
            if (type != null) {
                return new tbf(objectId, jLongValue, slug, str, name, nameWithFormatting, backgroundColor, photoUrl, type);
            }
            throw new IllegalStateException("guide type is a required field");
        } catch (Throwable th) {
            ect ectVar2 = gct.c;
            return new fct(th);
        }
    }

    public static Object f(nfa.a.c.e eVar) {
        yep yepVar;
        eVar.getClass();
        try {
            ect ectVar = gct.c;
            String str = eVar.getIo.ktor.http.LinkHeader.Parameters.Title java.lang.String();
            if (str == null) {
                throw new IllegalStateException("park link title is a required field");
            }
            String description = eVar.getDescription();
            if (description == null) {
                description = "";
            }
            nfa.a.c.e.EnumC0078a enumC0078a = eVar.getIo.ktor.http.LinkHeader.Parameters.Rel java.lang.String();
            if (enumC0078a != null) {
                switch (hfp.b[enumC0078a.ordinal()]) {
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
                    String href = eVar.getHref();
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

    public static Object g(nfa.a.c.g gVar) {
        gVar.getClass();
        try {
            ect ectVar = gct.c;
            String str = gVar.getOnh.MAP_MARKER_TYPE java.lang.String();
            if (str == null) {
                throw new IllegalStateException("park info stat label is a required field");
            }
            String value = gVar.getValue();
            if (value != null) {
                return new alp(str, value);
            }
            throw new IllegalStateException("park info stat value is a required field");
        } catch (Throwable th) {
            ect ectVar2 = gct.c;
            return new fct(th);
        }
    }

    public static Object h(nfa.a.c.h.C0079a c0079a) {
        try {
            ect ectVar = gct.c;
            Long id = c0079a.getId();
            if (id == null) {
                throw new IllegalStateException("park trail profile photo id is a required field");
            }
            long jLongValue = id.longValue();
            String createdAt = c0079a.getCreatedAt();
            if (createdAt == null) {
                throw new IllegalStateException("park trail profile photo createdAt is a required field");
            }
            String imgUrl = c0079a.getImgUrl();
            if (imgUrl != null) {
                return new elp(jLongValue, createdAt, imgUrl);
            }
            throw new IllegalStateException("park trail profile photo imgUrl is a required field");
        } catch (Throwable th) {
            ect ectVar2 = gct.c;
            return new fct(th);
        }
    }

    public static Object i(nfa.a.c.h hVar) {
        hVar.getClass();
        try {
            ect ectVar = gct.c;
            Long id = hVar.getId();
            if (id == null) {
                throw new IllegalStateException("park trail id is a required field");
            }
            long jLongValue = id.longValue();
            String name = hVar.getName();
            if (name == null) {
                throw new IllegalStateException("park trail name is a required field");
            }
            Double avgRating = hVar.getAvgRating();
            if (avgRating == null) {
                throw new IllegalStateException("park trail avgRating is a required field");
            }
            double dDoubleValue = avgRating.doubleValue();
            String difficulty = hVar.getDifficulty();
            if (difficulty == null) {
                throw new IllegalStateException("park trail difficulty is a required field");
            }
            Double length = hVar.getLength();
            if (length == null) {
                throw new IllegalStateException("park trail length is a required field");
            }
            double dDoubleValue2 = length.doubleValue();
            String slug = hVar.getSlug();
            if (slug == null) {
                throw new IllegalStateException("park trail slug is a required field");
            }
            nfa.a.c.h.C0079a profilePhoto = hVar.getProfilePhoto();
            elp elpVar = null;
            Object obj = null;
            if (profilePhoto != null) {
                Object objH = h(profilePhoto);
                if (!(objH instanceof fct)) {
                    obj = objH;
                }
                elpVar = (elp) obj;
            }
            Long verifiedMapId = hVar.getVerifiedMapId();
            if (verifiedMapId != null) {
                return new flp(jLongValue, name, dDoubleValue, difficulty, dDoubleValue2, slug, elpVar, verifiedMapId.longValue());
            }
            throw new IllegalStateException("park trail verifiedMapId is a required field");
        } catch (Throwable th) {
            ect ectVar2 = gct.c;
            return new fct(th);
        }
    }

    public static Object j(nfa.a.c cVar) {
        Object fctVar;
        Object fctVar2;
        cVar.getClass();
        try {
            ect ectVar = gct.c;
            nfa.a.c.i iVar = cVar.getIo.ktor.http.LinkHeader.Parameters.Type java.lang.String();
            switch (iVar == null ? -1 : hfp.a[iVar.ordinal()]) {
                case 1:
                    Object objK = k(cVar);
                    hzg.W(objK);
                    return (ehp) objK;
                case 2:
                    Object objQ = q(cVar);
                    hzg.W(objQ);
                    return (ehp) objQ;
                case 3:
                    Object objB = b(cVar);
                    hzg.W(objB);
                    return (ehp) objB;
                case 4:
                    Object objN = n(cVar);
                    hzg.W(objN);
                    return (ehp) objN;
                case 5:
                    Object objO = o(cVar);
                    hzg.W(objO);
                    return (ehp) objO;
                case 6:
                    Object objL = l(cVar);
                    hzg.W(objL);
                    return (ehp) objL;
                case 7:
                    Object objP = p(cVar);
                    hzg.W(objP);
                    return (ehp) objP;
                case 8:
                    try {
                        String str = cVar.getIo.ktor.http.LinkHeader.Parameters.Title java.lang.String();
                        if (str == null) {
                            throw new IllegalStateException("top sights title is a required field");
                        }
                        fctVar2 = new chp(str);
                        hzg.W(fctVar2);
                        return (ehp) fctVar2;
                    } catch (Throwable th) {
                        ect ectVar2 = gct.c;
                        fctVar2 = new fct(th);
                    }
                    break;
                case 9:
                    Object objM = m(cVar);
                    hzg.W(objM);
                    return (ehp) objM;
                case 10:
                    try {
                        fctVar = new rgp(cVar.getPadding());
                        break;
                    } catch (Throwable th2) {
                        ect ectVar3 = gct.c;
                        fctVar = new fct(th2);
                    }
                    hzg.W(fctVar);
                    return (ehp) fctVar;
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

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [y9a] */
    /* JADX WARN: Type inference failed for: r0v4, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v5, types: [java.util.ArrayList] */
    public static Object k(nfa.a.c cVar) {
        ?? arrayList;
        ece eceVar;
        cVar.getClass();
        try {
            ect ectVar = gct.c;
            List gallerySections = cVar.getGallerySections();
            if (gallerySections != null) {
                List<nfa.a.c.b> list = gallerySections;
                arrayList = new ArrayList(jz4.q(10, list));
                for (nfa.a.c.b bVar : list) {
                    bVar.getClass();
                    int i = hfp.f[bVar.ordinal()];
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

    public static Object l(nfa.a.c cVar) {
        cVar.getClass();
        try {
            ect ectVar = gct.c;
            String str = cVar.getIo.ktor.http.LinkHeader.Parameters.Title java.lang.String();
            if (str == null) {
                throw new IllegalStateException("park guides title is a required field");
            }
            List guides = cVar.getGuides();
            if (guides == null) {
                throw new IllegalStateException("park guides is a required field");
            }
            List list = guides;
            ArrayList arrayList = new ArrayList(jz4.q(10, list));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                Object objE = e((nfa.a.c.C0077c) it.next());
                hzg.W(objE);
                arrayList.add((tbf) objE);
            }
            return new tgp(str, arrayList);
        } catch (Throwable th) {
            ect ectVar2 = gct.c;
            return new fct(th);
        }
    }

    public static Object m(nfa.a.c cVar) {
        wgp wgpVar;
        cVar.getClass();
        try {
            ect ectVar = gct.c;
            nfa.a.c.d highlightType = cVar.getHighlightType();
            if (highlightType != null) {
                int i = hfp.e[highlightType.ordinal()];
                if (i == 1) {
                    wgpVar = wgp.LowCellService;
                } else {
                    if (i != 2) {
                        throw new NoWhenBranchMatchedException();
                    }
                    wgpVar = wgp.ParkPass;
                }
                if (wgpVar != null) {
                    String highlightTitle = cVar.getHighlightTitle();
                    if (highlightTitle == null) {
                        throw new IllegalStateException("park highlight title is a required field");
                    }
                    String subtitle = cVar.getSubtitle();
                    if (subtitle == null) {
                        throw new IllegalStateException("park highlight subtitle is a required field");
                    }
                    int i2 = hfp.c[wgpVar.ordinal()];
                    if (i2 == 1) {
                        return new ugp(highlightTitle, subtitle);
                    }
                    if (i2 != 2) {
                        throw new NoWhenBranchMatchedException();
                    }
                    String href = cVar.getHref();
                    if (href != null) {
                        return new vgp(highlightTitle, subtitle, href);
                    }
                    throw new IllegalStateException("park highlight href is required for park pass");
                }
            }
            throw new IllegalStateException("park highlight type is a required field");
        } catch (Throwable th) {
            ect ectVar2 = gct.c;
            return new fct(th);
        }
    }

    public static Object n(nfa.a.c cVar) {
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
                Object objG = g((nfa.a.c.g) it.next());
                hzg.W(objG);
                arrayList.add((alp) objG);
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

    public static Object o(nfa.a.c cVar) {
        pip pipVar;
        Object fctVar;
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
                Object objF = f((nfa.a.c.e) it.next());
                hzg.W(objF);
                arrayList.add((zep) objF);
            }
            nfa.a.c.f fVar = cVar.getA8k.MAP_MARKER_TYPE java.lang.String();
            if (fVar != null) {
                try {
                    ect ectVar2 = gct.c;
                    String str2 = fVar.getIo.ktor.http.LinkHeader.Parameters.Title java.lang.String();
                    String str3 = str2 == null ? "" : str2;
                    String description = fVar.getDescription();
                    String str4 = description == null ? "" : description;
                    String hash = fVar.getHash();
                    String str5 = hash == null ? "" : hash;
                    Long id = fVar.getId();
                    fctVar = new pip(id != null ? id.longValue() : 0L, str3, str4, str5);
                } catch (Throwable th) {
                    ect ectVar3 = gct.c;
                    fctVar = new fct(th);
                }
                hzg.W(fctVar);
                pipVar = (pip) fctVar;
            } else {
                pipVar = pip.e;
            }
            return new zgp(str, arrayList, pipVar);
        } catch (Throwable th2) {
            ect ectVar4 = gct.c;
            return new fct(th2);
        }
    }

    public static Object p(nfa.a.c cVar) {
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
                Object objI = i((nfa.a.c.h) it.next());
                hzg.W(objI);
                arrayList.add((flp) objI);
            }
            return new ahp(str, arrayList);
        } catch (Throwable th) {
            ect ectVar2 = gct.c;
            return new fct(th);
        }
    }

    public static Object q(nfa.a.c cVar) {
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
