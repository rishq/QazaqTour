package defpackage;

import android.content.Context;
import android.text.Html;
import com.alltrails.alltrails.R;
import com.alltrails.alltrails.community.service.feed.models.a;
import com.alltrails.alltrails.community.service.feed.models.b;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class nnc {
    /* JADX WARN: Code duplicated, block: B:63:0x0118  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r17v28 */
    /* JADX WARN: Type inference failed for: r22v6 */
    /* JADX WARN: Type inference failed for: r2v43, types: [java.lang.Object, ofy] */
    /* JADX WARN: Type inference failed for: r4v24, types: [java.util.List, vei] */
    /* JADX WARN: Type inference failed for: r6v9, types: [oq9] */
    public static xpc a(a aVar, jmc jmcVar, o920 o920Var, Function1 function1, ene eneVar) {
        i16 i16Var;
        i16 i16Var2;
        i16 g16Var;
        i16 g16Var2;
        char c;
        int i;
        int i2;
        aox aoxVar;
        char c2;
        ey10 ey10VarA;
        yoc yocVar;
        int i3;
        tb20 sgVar;
        String comment;
        int i4;
        ey10 ey10VarA2;
        crw crwVar;
        int[] iArr = iym.l;
        aVar.getClass();
        jmcVar.getClass();
        Context context = jmcVar.a;
        Map map = jmcVar.i;
        long j = jmcVar.j;
        eneVar.getClass();
        long jHashCode = aVar.getUniqueId().hashCode();
        if (aVar instanceof a.b) {
            blc feedItemData = ((a.b) aVar).getFeedItemData();
            feedItemData.getClass();
            boolean z = o920Var.a;
            if (z) {
                uz5 connection = feedItemData.getConnection();
                if (connection == null) {
                    ey10VarA = o920.a(feedItemData);
                    c = 2;
                    i = 3;
                    i2 = 4;
                    aoxVar = null;
                    c2 = '\n';
                } else {
                    long remoteId = connection.getUser().getRemoteId();
                    c2 = '\n';
                    if (Intrinsics.f(o920Var.c.get(Long.valueOf(remoteId)), Boolean.TRUE)) {
                        ey10VarA = dy10.Loading;
                        c = 2;
                        i = 3;
                        i2 = 4;
                        aoxVar = null;
                    } else {
                        uz5 uz5Var = (uz5) o920Var.b.get(Long.valueOf(remoteId));
                        if (uz5Var != null) {
                            connection = uz5Var;
                        }
                        Object domain$default = s06.toDomain$default(connection, null, 1, null);
                        if (gct.b(domain$default) == null) {
                            lr10 lr10Var = (lr10) domain$default;
                            lr10Var.getClass();
                            List list = lr10Var.c;
                            if (list.contains(jr10.Blocking) || list.contains(jr10.BlockedBy)) {
                                crwVar = crw.Blocked;
                            } else {
                                hr10 hr10VarW = a3j.w(lr10Var);
                                gr10 gr10Var = hr10VarW != null ? hr10VarW.b : null;
                                int i5 = gr10Var == null ? -1 : drw.a[gr10Var.ordinal()];
                                if (i5 == -1) {
                                    crwVar = crw.Unknown;
                                } else if (i5 == 1) {
                                    crwVar = crw.CanFollow;
                                } else if (i5 != 2) {
                                    crwVar = i5 != 3 ? crw.Unknown : crw.Following;
                                } else {
                                    crwVar = crw.FollowRequested;
                                }
                            }
                            int i6 = n920.a[crwVar.ordinal()];
                            if (i6 != 1) {
                                c = 2;
                                if (i6 != 2) {
                                    i = 3;
                                    if (i6 != 3) {
                                        i4 = 4;
                                        if (i6 != 4 && i6 != 5) {
                                            k530.a();
                                            return null;
                                        }
                                    } else {
                                        i4 = 4;
                                        aoxVar = null;
                                        ey10VarA2 = dy10.Requested;
                                    }
                                } else {
                                    i4 = 4;
                                    i = 3;
                                    aoxVar = null;
                                    ey10VarA2 = dy10.Following;
                                }
                            } else {
                                i4 = 4;
                                c = 2;
                                i = 3;
                                aoxVar = null;
                                ey10VarA2 = dy10.Follow;
                            }
                            if (ey10VarA2 == null) {
                                ey10VarA2 = o920.a(feedItemData);
                            }
                            ey10VarA = ey10VarA2;
                            i2 = i4;
                        } else {
                            i4 = 4;
                            c = 2;
                            i = 3;
                        }
                        aoxVar = null;
                        ey10VarA2 = null;
                        if (ey10VarA2 == null) {
                            ey10VarA2 = o920.a(feedItemData);
                        }
                        ey10VarA = ey10VarA2;
                        i2 = i4;
                    }
                }
            } else {
                c = 2;
                i = 3;
                i2 = 4;
                aoxVar = null;
                c2 = '\n';
                if (z) {
                    k530.a();
                    return null;
                }
                ey10VarA = o920.a(feedItemData);
            }
            if (feedItemData instanceof zkc) {
                zkc zkcVar = (zkc) feedItemData;
                ey10VarA.getClass();
                int i7 = i;
                int i8 = i2;
                ?? r2 = aoxVar;
                wpc wpcVarE = onc.e(zkcVar.getUser(), zkcVar.getTimestampMessage(), clc.toDomainConnection(zkcVar), ey10VarA, jHashCode, jmcVar.a, j == zkcVar.getUser().getRemoteId());
                lpc lpcVarC = onc.c(zkcVar.getReactionSummary(), zkcVar.getCommentSummary(), jHashCode, zkcVar.getUser().getRemoteId(), zkcVar.getItemID(), map);
                ipc ipcVarB = onc.b(zkcVar.getPhotos(), jHashCode, zkcVar.getTrail().getId(), zkcVar.getUser());
                opc opcVar = new opc(Html.fromHtml(zkcVar.getDescription(), 0).toString(), lwi.N(dlc.toTrailCore$default(zkcVar.getTrail(), r2, 1, r2), context), jHashCode);
                xpc[] xpcVarArr = new xpc[i8];
                xpcVarArr[0] = wpcVarE;
                xpcVarArr[1] = ipcVarB;
                xpcVarArr[c] = opcVar;
                xpcVarArr[i7] = lpcVarC;
                return new xoc(jHashCode, w52.v(xpcVarArr), null, 12);
            }
            char c3 = c;
            int i9 = i2;
            aox aoxVar2 = aoxVar;
            if (feedItemData instanceof vkc) {
                vkc vkcVar = (vkc) feedItemData;
                ey10VarA.getClass();
                wpc wpcVarE2 = onc.e(vkcVar.getUser(), vkcVar.getTimestampMessage(), clc.toDomainConnection(vkcVar), ey10VarA, jHashCode, jmcVar.a, j == vkcVar.getUser().getRemoteId());
                int i10 = i;
                lpc lpcVarC2 = onc.c(vkcVar.getReactionSummary(), vkcVar.getCommentSummary(), jHashCode, vkcVar.getUser().getRemoteId(), vkcVar.getItemID(), map);
                ipc ipcVarB2 = onc.b(vkcVar.getPhotos(), jHashCode, 0L, vkcVar.getUser());
                String name = vkcVar.getActivity().getName();
                opc opcVar2 = new opc(Html.fromHtml(vkcVar.getDescription(), 0).toString(), iz4.k(name != null ? new aox(name, vkcVar.getActivity().getRemoteId()) : aoxVar2), jHashCode);
                xpc[] xpcVarArr2 = new xpc[i9];
                xpcVarArr2[0] = wpcVarE2;
                xpcVarArr2[1] = ipcVarB2;
                xpcVarArr2[c3] = opcVar2;
                xpcVarArr2[i10] = lpcVarC2;
                return new xoc(jHashCode, w52.v(xpcVarArr2), null, 12);
            }
            if (feedItemData instanceof ukc) {
                ukc ukcVar = (ukc) feedItemData;
                ey10VarA.getClass();
                boolean zBooleanValue = ((Boolean) function1.invoke(ukcVar.getActivity())).booleanValue();
                lxm lxmVarA = eneVar.a();
                ?? B = kotlin.collections.a.b();
                B.add(onc.e(ukcVar.getUser(), ukcVar.getTimestampMessage(), clc.toDomainConnection(ukcVar), ey10VarA, jHashCode, jmcVar.a, j == ukcVar.getUser().getRemoteId()));
                b40 activity = ukcVar.getActivity();
                noc trail = ukcVar.getTrail();
                t60 trailCore$default = trail != null ? dlc.toTrailCore$default(trail, null, 1, null) : null;
                activity.getClass();
                lxmVarA.getClass();
                lvp lvpVarA = jmcVar.c.a(activity);
                Context context2 = jmcVar.a;
                boolean z2 = jmcVar.b;
                if (trailCore$default != null) {
                    i3 = R.dimen.space_16;
                    sgVar = new sg(trailCore$default);
                } else {
                    i3 = R.dimen.space_16;
                    sgVar = tg.i;
                }
                B.add(new qpc(((long) iArr[6]) * jHashCode, new ki6(uf30.A(activity, lvpVarA, context2, z2, sgVar, zBooleanValue, false, lxmVarA))));
                fet review = ukcVar.getReview();
                float rating = review != null ? review.getRating() : ukcVar.getActivity().getRating();
                B.add(rating == 0.0f ? null : new rpc(((long) iArr[c2]) * jHashCode, rating));
                fet review2 = ukcVar.getReview();
                if (review2 != null && (comment = review2.getComment()) != null && mbj.h0(comment)) {
                    B.add(onc.d(jHashCode, ukcVar.getReview(), jmcVar, Integer.valueOf(i3)));
                } else if (ukcVar.getUser().getRemoteId() == j) {
                    long remoteId2 = ukcVar.getActivity().getRemoteId() + jHashCode;
                    String itemID = ukcVar.getItemID();
                    itemID.getClass();
                    long remoteId3 = ukcVar.getActivity().getRemoteId();
                    long trailId = ukcVar.getActivity().getTrailId();
                    B.add(new woc(remoteId2, itemID, remoteId3, trailId != 0 ? Long.valueOf(trailId) : null));
                }
                B.add(onc.c(ukcVar.getReactionSummary(), ukcVar.getCommentSummary(), jHashCode, ukcVar.getUser().getRemoteId(), ukcVar.getItemID(), map));
                return new xoc(jHashCode, CollectionsKt.S(kotlin.collections.a.a(B)), null, 12);
            }
            if (feedItemData instanceof xkc) {
                xkc xkcVar = (xkc) feedItemData;
                ey10VarA.getClass();
                wpc wpcVarE3 = onc.e(xkcVar.getUser(), xkcVar.getTimestampMessage(), clc.toDomainConnection(xkcVar), ey10VarA, jHashCode, jmcVar.a, j == xkcVar.getUser().getRemoteId());
                npc npcVarD = onc.d(jHashCode, xkcVar.getReview(), jmcVar, null);
                int i11 = i;
                char c4 = c2;
                lpc lpcVarC3 = onc.c(xkcVar.getReactionSummary(), xkcVar.getCommentSummary(), jHashCode, xkcVar.getUser().getRemoteId(), xkcVar.getItemID(), map);
                t60 trailCore$default2 = dlc.toTrailCore$default(xkcVar.getTrail(), null, 1, null);
                trailCore$default2.getClass();
                context.getClass();
                ArrayList arrayListN = lwi.N(trailCore$default2, context);
                String string = context.getString(R.string.wrote_a_trail_review);
                string.getClass();
                opc opcVar3 = new opc(string, arrayListN, jHashCode);
                dpc dpcVarA = onc.a(jHashCode, dlc.toTrailCore$default(xkcVar.getTrail(), null, 1, null), jmcVar);
                float rating2 = xkcVar.getReview().getRating();
                rpc rpcVar = rating2 == 0.0f ? null : new rpc(jHashCode * ((long) iArr[c4]), rating2);
                xpc[] xpcVarArr3 = new xpc[6];
                xpcVarArr3[0] = wpcVarE3;
                xpcVarArr3[1] = dpcVarA;
                xpcVarArr3[c3] = opcVar3;
                xpcVarArr3[i11] = rpcVar;
                xpcVarArr3[4] = npcVarD;
                xpcVarArr3[5] = lpcVarC3;
                return new xoc(jHashCode, w52.v(xpcVarArr3), null, 12);
            }
            int i12 = i;
            if (feedItemData instanceof wkc) {
                wkc wkcVar = (wkc) feedItemData;
                ey10VarA.getClass();
                wpc wpcVarE4 = onc.e(wkcVar.getUser(), wkcVar.getTimestampMessage(), clc.toDomainConnection(wkcVar), ey10VarA, jHashCode, jmcVar.a, j == wkcVar.getUser().getRemoteId());
                List<pu> additions = wkcVar.getAdditions();
                long jA = wkcVar.getList().a();
                long remoteId4 = wkcVar.getUser().getRemoteId();
                additions.getClass();
                context.getClass();
                List listF0 = CollectionsKt.F0(i12, additions);
                ArrayList arrayList = new ArrayList();
                Iterator it = listF0.iterator();
                int i13 = 0;
                while (true) {
                    String strM620getNameEi__Vqw = "";
                    if (!it.hasNext()) {
                        zoc zocVar = new zoc(jHashCode, arrayList, jA, remoteId4);
                        String description = wkcVar.getDescription();
                        String subtext = wkcVar.getSubtext();
                        strM620getNameEi__Vqw = subtext != null ? subtext : "";
                        description.getClass();
                        apc apcVar = new apc(jHashCode, description, strM620getNameEi__Vqw);
                        lpc lpcVarC4 = onc.c(wkcVar.getReactionSummary(), wkcVar.getCommentSummary(), jHashCode, wkcVar.getUser().getRemoteId(), wkcVar.getItemID(), map);
                        xpc[] xpcVarArr4 = new xpc[i9];
                        xpcVarArr4[0] = wpcVarE4;
                        xpcVarArr4[1] = zocVar;
                        xpcVarArr4[c3] = apcVar;
                        xpcVarArr4[i12] = lpcVarC4;
                        return new xoc(jHashCode, w52.v(xpcVarArr4), null, 12);
                    }
                    Object next = it.next();
                    int i14 = i13 + 1;
                    if (i13 < 0) {
                        iz4.p();
                        throw null;
                    }
                    pu puVar = (pu) next;
                    String imageUrlForAddition = puVar.getImageUrlForAddition(context, i13 == 0);
                    if (imageUrlForAddition == null) {
                        yocVar = null;
                    } else {
                        if (puVar instanceof pu.b) {
                            String name2 = ((pu.b) puVar).getMap().getName();
                            if (name2 != null) {
                                strM620getNameEi__Vqw = name2;
                            }
                        } else if (puVar instanceof pu.c) {
                            strM620getNameEi__Vqw = ((pu.c) puVar).getAdditionData().m620getNameEi__Vqw();
                        }
                        yocVar = new yoc(imageUrlForAddition, strM620getNameEi__Vqw);
                    }
                    if (yocVar != null) {
                        arrayList.add(yocVar);
                    }
                    i13 = i14;
                }
            } else {
                if (feedItemData instanceof ykc) {
                    ykc ykcVar = (ykc) feedItemData;
                    ey10VarA.getClass();
                    wpc wpcVarE5 = onc.e(ykcVar.getUser(), ykcVar.getTimestampMessage(), clc.toDomainConnection(ykcVar), ey10VarA, jHashCode, jmcVar.a, j == ykcVar.getUser().getRemoteId());
                    lpc lpcVarC5 = onc.c(ykcVar.getReactionSummary(), ykcVar.getCommentSummary(), jHashCode, ykcVar.getUser().getRemoteId(), ykcVar.getItemID(), map);
                    dpc dpcVarA2 = onc.a(jHashCode, dlc.toTrailCore$default(ykcVar.getTrail(), null, 1, null), jmcVar);
                    opc opcVar4 = new opc(ykcVar.getDescription(), lwi.N(dlc.toTrailCore$default(ykcVar.getTrail(), null, 1, null), context), jHashCode);
                    xpc[] xpcVarArr5 = new xpc[i9];
                    xpcVarArr5[0] = wpcVarE5;
                    xpcVarArr5[1] = dpcVarA2;
                    xpcVarArr5[c3] = opcVar4;
                    xpcVarArr5[i12] = lpcVarC5;
                    return new xoc(jHashCode, w52.v(xpcVarArr5), null, 12);
                }
                if (!(feedItemData instanceof alc)) {
                    k530.a();
                    return null;
                }
            }
        } else {
            boolean z3 = true;
            boolean z4 = false;
            char c5 = 3;
            char c6 = 4;
            int i15 = R.dimen.space_16;
            if (aVar instanceof a.C0030a) {
                return new fpc(jHashCode, ((a.C0030a) aVar).getDismissible());
            }
            if (aVar instanceof a.c) {
                a.c cVar = (a.c) aVar;
                mpc mpcVar = new mpc(jHashCode, cVar.getFeaturedTrails().size());
                List<b.a> featuredTrails = cVar.getFeaturedTrails();
                ArrayList arrayList2 = new ArrayList(jz4.q(10, featuredTrails));
                int i16 = 0;
                for (Object obj : featuredTrails) {
                    int i17 = i16 + 1;
                    if (i16 < 0) {
                        iz4.p();
                        throw null;
                    }
                    b.a aVar2 = (b.a) obj;
                    char c7 = c6;
                    boolean z5 = i16 < cVar.getFeaturedTrails().size() + (-1) ? z3 : z4;
                    char c8 = c5;
                    long jM52getTrailCanonicalIddZX2Y0k = aVar2.m52getTrailCanonicalIddZX2Y0k() + (((long) iArr[9]) * jHashCode);
                    vei veiVarB = kotlin.collections.a.b();
                    boolean z6 = z3;
                    String description2 = aVar2.getDescription();
                    description2.getClass();
                    boolean z7 = z4;
                    veiVarB.add(new spc(((long) iArr[c8]) * jM52getTrailCanonicalIddZX2Y0k, description2));
                    List<yic> photos = aVar2.getPhotos();
                    long jM52getTrailCanonicalIddZX2Y0k2 = aVar2.m52getTrailCanonicalIddZX2Y0k();
                    jpc jpcVar = jpc.b;
                    long j2 = jM52getTrailCanonicalIddZX2Y0k * ((long) iArr[c7]);
                    List<yic> list2 = photos;
                    ArrayList arrayList3 = new ArrayList(jz4.q(10, list2));
                    for (yic yicVar : list2) {
                        arrayList3.add(new hpc(yicVar.getId(), jM52getTrailCanonicalIddZX2Y0k2, yicVar.getCreatedAt(), yicVar.getUser(), yicVar.getPhotoScore(), yicVar.getImgUrl(), jpcVar));
                    }
                    int i18 = i15;
                    veiVarB.add(new ipc(j2, arrayList3, jpcVar, new ea4(i18, i18, 12)));
                    if (z5) {
                        veiVarB.add(new bpc(jM52getTrailCanonicalIddZX2Y0k));
                    }
                    arrayList2.add(kotlin.collections.a.a(veiVarB));
                    c5 = c8;
                    i16 = i17;
                    i15 = i18;
                    z3 = z6;
                    z4 = z7;
                    c6 = c7;
                }
                boolean z8 = z3;
                bpc bpcVar = new bpc(mpcVar.b);
                xpc[] xpcVarArr6 = new xpc[2];
                xpcVarArr6[z4 ? 1 : 0] = mpcVar;
                xpcVarArr6[z8 ? 1 : 0] = bpcVar;
                return new xoc(jHashCode, CollectionsKt.s0(iz4.j(xpcVarArr6), jz4.r(arrayList2)), lk9.None, 8);
            }
            if (aVar instanceof a.d) {
                a.d dVar = (a.d) aVar;
                List<uz5> suggestions = dVar.getSuggestions();
                ArrayList arrayList4 = new ArrayList(jz4.q(10, suggestions));
                Iterator it2 = suggestions.iterator();
                while (it2.hasNext()) {
                    arrayList4.add(new d26((uz5) it2.next(), false));
                }
                q56 q56Var = jmcVar.g;
                lvp lvpVar = jmcVar.h;
                ArrayList arrayList5 = new ArrayList(jz4.q(10, arrayList4));
                Iterator it3 = arrayList4.iterator();
                while (it3.hasNext()) {
                    arrayList5.add(q56Var.a((d26) it3.next()));
                }
                ArrayList arrayList6 = new ArrayList();
                for (Object obj2 : arrayList5) {
                    if (!u56.isConnectionBlocked(((d26) obj2).getConnection())) {
                        arrayList6.add(obj2);
                    }
                }
                ArrayList arrayList7 = new ArrayList();
                for (Object obj3 : arrayList6) {
                    if (!((d26) obj3).getConnection().getConnectionStatuses().contains(u26.Dismissed)) {
                        arrayList7.add(obj3);
                    }
                }
                ArrayList arrayList8 = new ArrayList();
                Iterator it4 = arrayList7.iterator();
                while (it4.hasNext()) {
                    a36 a36VarQ = p9q.Q((d26) it4.next(), jmcVar.a, true, false, false, 12);
                    if (a36VarQ != null) {
                        arrayList8.add(a36VarQ);
                    }
                }
                ArrayList arrayList9 = new ArrayList(jz4.q(10, arrayList8));
                Iterator it5 = arrayList8.iterator();
                while (it5.hasNext()) {
                    arrayList9.add(new qjc((a36) it5.next()));
                }
                ArrayList arrayListO0 = CollectionsKt.O0(y9a.b);
                ?? oq9Var = new oq9((Object) jmcVar, (byte) 25);
                boolean z9 = lvpVar instanceof jvp;
                if (z9) {
                    l36 facebook = dVar.getContactUploads().getFacebook();
                    if (facebook != null) {
                        a16 a16Var = a16.FACEBOOK;
                        dvg status = facebook.getStatus();
                        a16Var.getClass();
                        status.getClass();
                        int i19 = f16.a[status.ordinal()];
                        if (i19 == 1) {
                            g16Var2 = new g16(a16Var);
                        } else if (i19 == 2) {
                            g16Var2 = new h16(a16Var);
                        } else {
                            if (i19 != 3 && i19 != 4) {
                                k530.a();
                                return null;
                            }
                            g16Var2 = new e16(a16Var);
                        }
                        i16Var = g16Var2;
                    } else {
                        i16Var = null;
                    }
                } else {
                    if (!(lvpVar instanceof kvp)) {
                        k530.a();
                        return null;
                    }
                    i16Var = ((z36) ((kvp) lvpVar).a).a;
                }
                if (i16Var != null && !(i16Var instanceof g16)) {
                    String string2 = context.getString(R.string.facebook);
                    String strP = sh5.p(context, R.string.find_your_friends, string2);
                    tz00 tz00Var = (tz00) oq9Var.invoke(i16Var);
                    arrayListO0.add(new pjc(R.drawable.facebook_connect_icon, i16Var.a.getId(), string2, strP, (String) tz00Var.b, ((Boolean) tz00Var.d).booleanValue(), ((Boolean) tz00Var.c).booleanValue()));
                }
                if (z9) {
                    l36 contactBook = dVar.getContactUploads().getContactBook();
                    if (contactBook != null) {
                        a16 a16Var2 = a16.CONTACT_BOOK;
                        dvg status2 = contactBook.getStatus();
                        a16Var2.getClass();
                        status2.getClass();
                        int i20 = f16.a[status2.ordinal()];
                        if (i20 == 1) {
                            g16Var = new g16(a16Var2);
                        } else if (i20 == 2) {
                            g16Var = new h16(a16Var2);
                        } else {
                            if (i20 != 3 && i20 != 4) {
                                k530.a();
                                return null;
                            }
                            g16Var = new e16(a16Var2);
                        }
                        i16Var2 = g16Var;
                    } else {
                        i16Var2 = null;
                    }
                } else {
                    if (!(lvpVar instanceof kvp)) {
                        k530.a();
                        return null;
                    }
                    i16Var2 = ((z36) ((kvp) lvpVar).a).b;
                }
                if (i16Var2 != null && !(i16Var2 instanceof g16)) {
                    String string3 = context.getString(R.string.contacts);
                    String strP2 = sh5.p(context, R.string.find_members, string3);
                    tz00 tz00Var2 = (tz00) oq9Var.invoke(i16Var2);
                    arrayListO0.add(new pjc(R.drawable.contacts_connect_icon, i16Var2.a.getId(), string3, strP2, (String) tz00Var2.b, ((Boolean) tz00Var2.d).booleanValue(), ((Boolean) tz00Var2.c).booleanValue()));
                }
                return new cpc(jHashCode, dVar.getSectionTitle(), CollectionsKt.s0(arrayList9, arrayListO0));
            }
            if (!(aVar instanceof a.e)) {
                k530.a();
                return null;
            }
        }
        return vpc.b;
    }
}
