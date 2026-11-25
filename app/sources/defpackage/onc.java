package defpackage;

import android.content.Context;
import com.alltrails.alltrails.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public abstract class onc {
    public static dpc a(long j, t60 t60Var, jmc jmcVar) {
        t60Var.getClass();
        jmcVar.getClass();
        y60 y60Var = t60Var.f;
        long j2 = y60Var.b;
        int i = t60Var.k.b;
        if (i <= 0) {
            i = 1;
        }
        return new dpc(j, new rbg(j2, i), y60Var, jmcVar.c.b(y60Var));
    }

    public static ipc b(List list, long j, long j2, wq10 wq10Var) {
        jpc jpcVar = jpc.c;
        list.getClass();
        wq10Var.getClass();
        long j3 = j * ((long) iym.l[4]);
        List<omc> list2 = list;
        ArrayList arrayList = new ArrayList(jz4.q(10, list2));
        for (omc omcVar : list2) {
            arrayList.add(new hpc(omcVar.getId(), j2, omcVar.getCreatedAt(), wq10Var, 0.0d, omcVar.getImgUrl(), jpcVar));
        }
        return new ipc(j3, arrayList, jpcVar, null);
    }

    public static lpc c(olc olcVar, ae3 ae3Var, long j, long j2, String str, Map map) {
        Object next;
        Object next2;
        Object next3;
        be3 newestCommentsLink;
        be3 oldestCommentsLink;
        Integer totalCount;
        klc klcVar;
        str.getClass();
        map.getClass();
        String href = null;
        if (olcVar != null) {
            mlc mlcVar = (mlc) map.getOrDefault(str, new mlc.a(olcVar));
            if (mlcVar != null) {
                if (mlcVar instanceof mlc.a) {
                    olc feedItemReactionsSummary = ((mlc.a) mlcVar).getFeedItemReactionsSummary();
                    Iterator<T> it = feedItemReactionsSummary.getReactions().iterator();
                    do {
                        if (!it.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it.next();
                    } while (((glc) next).getKind() != jlc.Like);
                    glc glcVar = (glc) next;
                    if (glcVar != null) {
                        Iterator<T> it2 = glcVar.getLinks().iterator();
                        do {
                            if (!it2.hasNext()) {
                                next2 = null;
                                break;
                            }
                            next2 = it2.next();
                            klcVar = (klc) next2;
                            if (klcVar.getRel() == llc.Add) {
                                break;
                            }
                        } while (klcVar.getRel() != llc.Remove);
                        klc klcVar2 = (klc) next2;
                        Iterator<T> it3 = glcVar.getLinks().iterator();
                        do {
                            if (!it3.hasNext()) {
                                next3 = null;
                                break;
                            }
                            next3 = it3.next();
                        } while (((klc) next3).getRel() != llc.Reactors);
                        klc klcVar3 = (klc) next3;
                        boolean me2 = glcVar.getMe();
                        String description = feedItemReactionsSummary.getDescription();
                        int iIntValue = (ae3Var == null || (totalCount = ae3Var.getTotalCount()) == null) ? 0 : totalCount.intValue();
                        String description2 = ae3Var != null ? ae3Var.getDescription() : null;
                        String href2 = (ae3Var == null || (oldestCommentsLink = ae3Var.getOldestCommentsLink()) == null) ? null : oldestCommentsLink.getHref();
                        if (ae3Var != null && (newestCommentsLink = ae3Var.getNewestCommentsLink()) != null) {
                            href = newestCommentsLink.getHref();
                        }
                        return new lpc(j, j2, me2, description, klcVar2, klcVar3, str, iIntValue, description2, href2, href, false);
                    }
                } else if (mlcVar instanceof mlc.b) {
                    mlc.b bVar = (mlc.b) mlcVar;
                    return new lpc(j, j2, bVar.getOptimisticFeedStatusOverrides().getOrDefault(jlc.Like, Boolean.FALSE).booleanValue(), bVar.getFeedItemReactionsSummary().e, null, null, str, 0, bVar.getFeedItemReactionsSummary().j, null, null, true);
                }
            }
            k530.a();
            return null;
        }
        return null;
    }

    public static npc d(long j, fet fetVar, jmc jmcVar, Integer num) {
        String commentOriginal;
        String language;
        jmcVar.getClass();
        if (fetVar == null || (commentOriginal = fetVar.getCommentOriginal()) == null || commentOriginal.length() == 0) {
            return null;
        }
        String commentOriginal2 = fetVar.getCommentOriginal();
        String commentLocale = fetVar.getCommentLocale();
        long remoteId = fetVar.getRemoteId();
        int dimensionPixelOffset = num != null ? jmcVar.a.getResources().getDimensionPixelOffset(num.intValue()) : 0;
        long j2 = j * ((long) iym.l[8]);
        String str = commentOriginal2 == null ? "" : commentOriginal2;
        if (commentLocale == null || (language = Locale.forLanguageTag(commentLocale).getLanguage()) == null) {
            Locale locale = Locale.getDefault();
            locale.getClass();
            language = locale.getLanguage();
        }
        String str2 = language;
        str2.getClass();
        npc npcVar = new npc(j2, str, str2, new kyi(new hq00("")), b610.DisplayOriginalText, false, dimensionPixelOffset, remoteId);
        npc npcVar2 = (npc) jmcVar.k.get(Long.valueOf(remoteId));
        return npcVar2 != null ? npc.a(npcVar, npcVar2.e, npcVar2.f, npcVar2.g, 199) : npcVar;
    }

    public static wpc e(wq10 wq10Var, String str, lr10 lr10Var, ey10 ey10Var, long j, Context context, boolean z) {
        wq10Var.getClass();
        ey10Var.getClass();
        context.getClass();
        long j2 = ((long) iym.l[0]) * j;
        String string = context.getString(R.string.user_full_name, wq10Var.getFirstName(), wq10Var.getLastName());
        string.getClass();
        boolean zIsPro = wq10Var.isPro();
        long remoteId = wq10Var.getRemoteId();
        ri1.a.getClass();
        String strA = ri1.a(context);
        long remoteId2 = wq10Var.getRemoteId();
        return new wpc(j2, string, zIsPro, str, lr10Var, ey10Var, remoteId, new oeg(strA, d6e.j(remoteId2, "v3/profile_photos/", "/image"), feg.c, null, null, false, null, true, false, null, null, null, null, null, null, 65400).p, z);
    }
}
