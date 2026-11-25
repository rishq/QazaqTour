package defpackage;

import android.content.Context;
import com.google.gson.Gson;
import com.mapbox.common.HttpRequestError;
import com.mapbox.common.http_backend.RequestObserver;
import com.mapbox.common.module.MapboxHttpClient;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class li implements Runnable {
    public final /* synthetic */ byte b;
    public final /* synthetic */ long c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ li(long j, Context context, String str) {
        this.b = (byte) 0;
        this.c = j;
        this.d = str;
        this.e = context;
    }

    @Override // java.lang.Runnable
    public final void run() {
        uy2 uy2Var;
        nfp.a aVar;
        ArrayList arrayList;
        long j;
        cra craVarA;
        ofa.a.b.C0083a photo;
        Long id;
        Long id2;
        String name;
        ofa.a.b.C0083a photo2;
        Long id3;
        ArrayList arrayList2;
        ArrayList arrayList3;
        a5p.b.EnumC0000b enumC0000b;
        ArrayList arrayList4;
        nfp.c cVar;
        nfp.c.f fVar;
        nfp.c.a aVar2;
        ArrayList arrayList5;
        ArrayList arrayList6;
        ArrayList arrayList7;
        ArrayList arrayList8;
        nfp.c.b bVar;
        nfp.c.C0081c.a aVar3;
        nfp.c.a.EnumC0080a enumC0080a;
        nfp.c.f fVar2;
        Long l;
        na8 na8VarH;
        Long l2;
        byte b = 11;
        switch (this.b) {
            case 0:
                long j2 = this.c;
                String str = (String) this.d;
                Context context = (Context) this.e;
                uy2 uy2Var2 = oi.f;
                Long l3 = uy2Var2 == null ? null : (Long) uy2Var2.c;
                if (oi.f == null) {
                    oi.f = new uy2(Long.valueOf(j2), null);
                    gsv gsvVar = gsv.c;
                    String str2 = oi.h;
                    context.getClass();
                    gsv.x(context, str, str2);
                } else if (l3 != null) {
                    long jLongValue = j2 - l3.longValue();
                    String str3 = oi.a;
                    avc avcVar = avc.a;
                    xuc xucVarB = avc.b(y8c.b());
                    if (jLongValue > (xucVarB == null ? 60 : xucVarB.b) * 1000) {
                        gsv gsvVar2 = gsv.c;
                        gsv.z(str, oi.f, oi.h);
                        String str4 = oi.h;
                        context.getClass();
                        gsv.x(context, str, str4);
                        oi.f = new uy2(Long.valueOf(j2), null);
                    } else if (jLongValue > 1000 && (uy2Var = oi.f) != null) {
                        uy2Var.a++;
                    }
                }
                uy2 uy2Var3 = oi.f;
                if (uy2Var3 != null) {
                    uy2Var3.c = Long.valueOf(j2);
                }
                uy2 uy2Var4 = oi.f;
                if (uy2Var4 != null) {
                    uy2Var4.r();
                    break;
                }
                break;
            case 1:
                aq6 aq6Var = (aq6) this.e;
                long j3 = this.c;
                String str5 = (String) this.d;
                xp6 xp6Var = aq6Var.h;
                ir6 ir6Var = xp6Var.n;
                if (ir6Var == null || !ir6Var.e.get()) {
                    ((swc) xp6Var.i.d).z(j3, str5);
                }
                break;
            case 2:
                MapboxHttpClient.request$lambda$5((RequestObserver) this.d, this.c, (HttpRequestError) this.e);
                break;
            case 3:
                MapboxHttpClient.request$lambda$6((RequestObserver) this.d, this.c, (Exception) this.e);
                break;
            case 4:
                bbx bbxVar = (bbx) this.d;
                z1e z1eVar = (z1e) this.e;
                long j4 = this.c;
                long j5 = z1eVar.a;
                int i = bbx.h;
                dc8 dc8Var = bbxVar.f;
                Gson gson = bbxVar.a;
                uqa uqaVar = (uqa) khg.x0(dc8Var.a, true, false, new ub8(j5, b));
                xty xtyVar = (uqaVar == null || (l = uqaVar.d) == null || (na8VarH = dc8Var.H(l.longValue())) == null || (l2 = na8VarH.b) == null) ? null : new xty(aij.D(l2.longValue()));
                long j6 = xtyVar != null ? xtyVar.a : j4;
                bbxVar.e.a(z1eVar.a, false);
                long jO = dc8Var.O(new na8(0L, Long.valueOf(wu9.f(j6)), Long.valueOf(wu9.f(j4)), Long.valueOf(wu9.q(bbx.g, cv9.SECONDS))));
                bvt bvtVar = dc8Var.a;
                long j7 = z1eVar.a;
                nfa.a aVar4 = z1eVar.b;
                aVar4.getClass();
                nfa.a.C0074a metadata = aVar4.getMetadata();
                if (metadata != null) {
                    Long id4 = metadata.getId();
                    String slug = metadata.getSlug();
                    nfa.a.b parkDownloadInfo = metadata.getParkDownloadInfo();
                    aVar = new nfp.a(id4, slug, parkDownloadInfo != null ? new nfp.b(parkDownloadInfo.getDownloadKilobytesEstimatedByServer(), parkDownloadInfo.getBoundaryLastUpdatedTimestamp(), parkDownloadInfo.getDownloadTrailsCount(), parkDownloadInfo.getShouldReportDownloadSize()) : null, metadata.getShortName());
                } else {
                    j7 = j7;
                    jO = jO;
                    aVar = null;
                }
                List<nfa.a.c> sections = aVar4.getSections();
                int i2 = 3;
                int i3 = 2;
                int i4 = 10;
                if (sections != null) {
                    arrayList = new ArrayList();
                    for (nfa.a.c cVar2 : sections) {
                        if (cVar2.getIo.ktor.http.LinkHeader.Parameters.Type java.lang.String() == nfa.a.c.i.Guides || cVar2.getIo.ktor.http.LinkHeader.Parameters.Type java.lang.String() == nfa.a.c.i.Highlight) {
                            cVar2 = null;
                        }
                        if (cVar2 != null) {
                            nfa.a.c.i iVar = cVar2.getIo.ktor.http.LinkHeader.Parameters.Type java.lang.String();
                            if (iVar != null) {
                                switch (jfp.a[iVar.ordinal()]) {
                                    case 1:
                                        fVar2 = nfp.c.f.Gallery;
                                        break;
                                    case 2:
                                        fVar2 = nfp.c.f.Title;
                                        break;
                                    case 3:
                                        fVar2 = nfp.c.f.AlertBanner;
                                        break;
                                    case 4:
                                        fVar2 = nfp.c.f.Info;
                                        break;
                                    case 5:
                                        fVar2 = nfp.c.f.PlanYourVisit;
                                        break;
                                    case 6:
                                        fVar2 = nfp.c.f.PopularTrails;
                                        break;
                                    case 7:
                                        fVar2 = nfp.c.f.TopSights;
                                        break;
                                    case 8:
                                        fVar2 = nfp.c.f.Divider;
                                        break;
                                    case 9:
                                    case 10:
                                        fVar2 = null;
                                        break;
                                    default:
                                        k530.a();
                                        break;
                                }
                                fVar = fVar2;
                            } else {
                                fVar = null;
                            }
                            String name2 = cVar2.getName();
                            String location = cVar2.getLocation();
                            nfa.a.c.C0075a alertBanner = cVar2.getAlertBanner();
                            if (alertBanner != null) {
                                nfa.a.c.C0075a.EnumC0076a enumC0076a = alertBanner.getIo.ktor.http.LinkHeader.Parameters.Type java.lang.String();
                                if (enumC0076a != null) {
                                    int i5 = jfp.b[enumC0076a.ordinal()];
                                    if (i5 == 1) {
                                        enumC0080a = nfp.c.a.EnumC0080a.Closure;
                                    } else if (i5 == i3) {
                                        enumC0080a = nfp.c.a.EnumC0080a.Danger;
                                    } else if (i5 != i2) {
                                        k530.a();
                                    } else {
                                        enumC0080a = nfp.c.a.EnumC0080a.Info;
                                    }
                                } else {
                                    enumC0080a = null;
                                }
                                aVar2 = new nfp.c.a(enumC0080a, alertBanner.getHeading(), alertBanner.getSubHeading());
                            } else {
                                aVar2 = null;
                            }
                            Integer alertCount = cVar2.getAlertCount();
                            List stats = cVar2.getStats();
                            if (stats != null) {
                                List<nfa.a.c.g> list = stats;
                                ArrayList arrayList9 = new ArrayList(jz4.q(i4, list));
                                for (nfa.a.c.g gVar : list) {
                                    arrayList9.add(new nfp.c.d(gVar.getOnh.MAP_MARKER_TYPE java.lang.String(), gVar.getValue()));
                                }
                                arrayList5 = arrayList9;
                            } else {
                                arrayList5 = null;
                            }
                            String description = cVar2.getDescription();
                            String str6 = cVar2.getIo.ktor.http.LinkHeader.Parameters.Title java.lang.String();
                            List links = cVar2.getLinks();
                            if (links != null) {
                                List<nfa.a.c.e> list2 = links;
                                ArrayList arrayList10 = new ArrayList(jz4.q(i4, list2));
                                for (nfa.a.c.e eVar : list2) {
                                    nfa.a.c.e.EnumC0078a enumC0078a = eVar.getIo.ktor.http.LinkHeader.Parameters.Rel java.lang.String();
                                    if (enumC0078a != null) {
                                        switch (jfp.c[enumC0078a.ordinal()]) {
                                            case 1:
                                                aVar3 = nfp.c.C0081c.a.ContactPhone;
                                                break;
                                            case 2:
                                                aVar3 = nfp.c.C0081c.a.External;
                                                break;
                                            case 3:
                                                aVar3 = nfp.c.C0081c.a.ParkAccessibility;
                                                break;
                                            case 4:
                                                aVar3 = nfp.c.C0081c.a.ParkAlerts;
                                                break;
                                            case 5:
                                                aVar3 = nfp.c.C0081c.a.ParkHoursContact;
                                                break;
                                            case 6:
                                                aVar3 = nfp.c.C0081c.a.ParkPassesFees;
                                                break;
                                            default:
                                                k530.a();
                                                break;
                                        }
                                    } else {
                                        aVar3 = null;
                                    }
                                    arrayList10.add(new nfp.c.C0081c(aVar3, eVar.getIo.ktor.http.LinkHeader.Parameters.Title java.lang.String(), eVar.getDescription(), eVar.getHref()));
                                }
                                arrayList6 = arrayList10;
                            } else {
                                arrayList6 = null;
                            }
                            List trails = cVar2.getTrails();
                            if (trails != null) {
                                List<nfa.a.c.h> list3 = trails;
                                ArrayList arrayList11 = new ArrayList(jz4.q(10, list3));
                                for (nfa.a.c.h hVar : list3) {
                                    Long id5 = hVar.getId();
                                    String name3 = hVar.getName();
                                    Double avgRating = hVar.getAvgRating();
                                    String difficulty = hVar.getDifficulty();
                                    Double length = hVar.getLength();
                                    String slug2 = hVar.getSlug();
                                    nfa.a.c.h.C0079a profilePhoto = hVar.getProfilePhoto();
                                    arrayList11.add(new nfp.c.e(id5, name3, avgRating, difficulty, length, slug2, profilePhoto != null ? new nfp.c.e.a(profilePhoto.getId(), profilePhoto.getCreatedAt(), profilePhoto.getImgUrl()) : null, hVar.getVerifiedMapId()));
                                }
                                arrayList7 = arrayList11;
                            } else {
                                arrayList7 = null;
                            }
                            boolean padding = cVar2.getPadding();
                            List gallerySections = cVar2.getGallerySections();
                            if (gallerySections != null) {
                                List list4 = gallerySections;
                                ArrayList arrayList12 = new ArrayList(jz4.q(10, list4));
                                Iterator it = list4.iterator();
                                while (it.hasNext()) {
                                    int i6 = jfp.d[((nfa.a.c.b) it.next()).ordinal()];
                                    if (i6 == 1) {
                                        bVar = nfp.c.b.Top;
                                    } else if (i6 == 2) {
                                        bVar = nfp.c.b.Latest;
                                    } else if (i6 == 3) {
                                        bVar = nfp.c.b.Seasons;
                                    } else if (i6 == 4) {
                                        bVar = nfp.c.b.Trails;
                                    } else if (i6 != 5) {
                                        k530.a();
                                    } else {
                                        bVar = nfp.c.b.Sights;
                                    }
                                    arrayList12.add(bVar);
                                    break;
                                }
                                arrayList8 = arrayList12;
                            } else {
                                arrayList8 = null;
                            }
                            cVar = new nfp.c(fVar, name2, location, aVar2, alertCount, arrayList5, description, str6, arrayList6, arrayList7, padding, arrayList8);
                        } else {
                            cVar = null;
                        }
                        if (cVar != null) {
                            arrayList.add(cVar);
                        }
                        i2 = 3;
                        i3 = 2;
                        i4 = 10;
                    }
                } else {
                    arrayList = null;
                }
                nfp nfpVar = new nfp(aVar, arrayList);
                hzg.W(pfp.j(nfpVar));
                nfp.a metadata2 = nfpVar.getMetadata();
                khg.x0(bvtVar, false, true, new ob8(dc8Var, new uqa(1, 0L, j7, Long.valueOf(jO), metadata2 != null ? metadata2.getSlug() : null, gson.toJson(nfpVar)), (byte) 6));
                mfa.a aVar5 = z1eVar.c;
                if (aVar5 != null) {
                    long j8 = z1eVar.a;
                    List sections2 = aVar5.getSections();
                    if (sections2 != null) {
                        List<mfa.a.b> list5 = sections2;
                        arrayList2 = new ArrayList(jz4.q(10, list5));
                        for (mfa.a.b bVar2 : list5) {
                            String str7 = bVar2.getIo.ktor.http.LinkHeader.Parameters.Title java.lang.String();
                            mfa.a.b.EnumC0072b enumC0072b = bVar2.getIo.ktor.http.LinkHeader.Parameters.Type java.lang.String();
                            if (enumC0072b != null) {
                                int i7 = z4p.a[enumC0072b.ordinal()];
                                if (i7 == 1) {
                                    enumC0000b = a5p.b.EnumC0000b.Caution;
                                } else if (i7 == 2) {
                                    enumC0000b = a5p.b.EnumC0000b.Information;
                                } else if (i7 == 3) {
                                    enumC0000b = a5p.b.EnumC0000b.Closure;
                                } else if (i7 != 4) {
                                    k530.a();
                                } else {
                                    enumC0000b = a5p.b.EnumC0000b.Danger;
                                }
                            } else {
                                enumC0000b = null;
                            }
                            List alerts = bVar2.getAlerts();
                            if (alerts != null) {
                                List<mfa.a.b.C0071a> list6 = alerts;
                                arrayList4 = new ArrayList(jz4.q(10, list6));
                                for (mfa.a.b.C0071a c0071a : list6) {
                                    arrayList4.add(new a5p.b.a(c0071a.getIo.ktor.http.LinkHeader.Parameters.Title java.lang.String(), c0071a.getDescription(), c0071a.getId(), c0071a.getUpdatedAt()));
                                    aVar5 = aVar5;
                                    j8 = j8;
                                }
                            } else {
                                arrayList4 = null;
                            }
                            mfa.a aVar6 = aVar5;
                            long j9 = j8;
                            arrayList2.add(new a5p.b(str7, enumC0000b, arrayList4));
                            aVar5 = aVar6;
                            j8 = j9;
                        }
                    } else {
                        arrayList2 = null;
                    }
                    long j10 = j8;
                    List links2 = aVar5.getLinks();
                    if (links2 != null) {
                        List<mfa.a.C0070a> list7 = links2;
                        arrayList3 = new ArrayList(jz4.q(10, list7));
                        for (mfa.a.C0070a c0070a : list7) {
                            arrayList3.add(new a5p.a(c0070a.getIo.ktor.http.LinkHeader.Parameters.Rel java.lang.String(), c0070a.getHref()));
                        }
                    } else {
                        arrayList3 = null;
                    }
                    a5p a5pVar = new a5p(arrayList2, arrayList3);
                    hzg.W(c5p.f(a5pVar));
                    khg.x0(bvtVar, false, true, new ob8(dc8Var, new vqa(1, 0L, j10, Long.valueOf(jO), gson.toJson(a5pVar)), (byte) 4));
                }
                long j11 = z1eVar.a;
                pfa.a aVar7 = z1eVar.d;
                pfa.a aVar8 = z1eVar.e;
                pfa.a aVar9 = z1eVar.f;
                if (aVar7 != null) {
                    j = jO;
                    craVarA = bbx.a(j11, j, bbxVar, bra.Accessibility, aVar7);
                } else {
                    j = jO;
                    craVarA = null;
                }
                khg.x0(bvtVar, false, true, new rb8(dc8Var, w52.v(new cra[]{craVarA, aVar8 != null ? bbx.a(j11, j, bbxVar, bra.HoursContact, aVar8) : null, aVar9 != null ? bbx.a(j11, j, bbxVar, bra.PassesFees, aVar9) : null}), (byte) 3));
                long j12 = z1eVar.a;
                List<ofa.a.b> photos = z1eVar.g.getPhotos();
                if (photos != null) {
                    for (ofa.a.b bVar3 : photos) {
                        if (bVar3 == null || (photo2 = bVar3.getA8k.MAP_MARKER_TYPE java.lang.String()) == null || (id3 = photo2.getId()) == null) {
                            k530.f("Missing gallery photo ID");
                        } else {
                            long j13 = j12;
                            ((Number) khg.x0(bvtVar, false, true, new ob8(dc8Var, new xqa(0L, j13, id3.longValue()), (byte) 9))).longValue();
                            j12 = j13;
                        }
                    }
                }
                long j14 = z1eVar.a;
                List<ofa.a.b> photos2 = z1eVar.h.getPhotos();
                if (photos2 != null) {
                    for (ofa.a.b bVar4 : photos2) {
                        if (bVar4 == null || (photo = bVar4.getA8k.MAP_MARKER_TYPE java.lang.String()) == null || (id = photo.getId()) == null) {
                            k530.f("Missing top sight photo ID");
                        } else {
                            long jLongValue2 = id.longValue();
                            ofa.a.b.C0086b topSight = bVar4.getTopSight();
                            if (topSight == null || (id2 = topSight.getId()) == null) {
                                k530.f("Missing top sight ID");
                            } else {
                                long jLongValue3 = id2.longValue();
                                ofa.a.b.C0086b topSight2 = bVar4.getTopSight();
                                if (topSight2 == null || (name = topSight2.getName()) == null) {
                                    k530.f("Missing top sight photo name");
                                } else {
                                    ((Number) khg.x0(bvtVar, false, true, new ob8(dc8Var, new ara(0L, j14, jLongValue3, name, jLongValue2), (byte) 2))).longValue();
                                }
                            }
                        }
                        break;
                    }
                    break;
                }
                break;
            default:
                vd2 vd2Var = (vd2) this.d;
                Object obj = this.e;
                long j15 = this.c;
                g2b g2bVar = vd2Var.b;
                String str8 = va20.a;
                m2b m2bVar = g2bVar.b;
                cl8 cl8Var = m2bVar.s;
                fz0 fz0VarN = cl8Var.N();
                cl8Var.O(fz0VarN, 26, new e30(fz0VarN, obj, j15));
                if (m2bVar.S == obj) {
                    m2bVar.m.f(26, new dx9(b));
                }
                break;
        }
    }

    public /* synthetic */ li(aq6 aq6Var, long j, String str) {
        this.b = (byte) 1;
        this.e = aq6Var;
        this.c = j;
        this.d = str;
    }

    public /* synthetic */ li(RequestObserver requestObserver, long j, Serializable serializable, byte b) {
        this.b = b;
        this.d = requestObserver;
        this.c = j;
        this.e = serializable;
    }

    public /* synthetic */ li(Object obj, Object obj2, long j, byte b) {
        this.b = b;
        this.d = obj;
        this.e = obj2;
        this.c = j;
    }
}
