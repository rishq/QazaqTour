package defpackage;

import com.alltrails.alltrails.R;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.FormatStyle;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ues extends lwx implements Function2 {
    public b40 h;
    public ArrayList i;
    public String j;
    public String k;
    public String l;
    public String m;
    public eei n;
    public int o;
    public byte p;
    public /* synthetic */ Object q;
    public final /* synthetic */ dfs r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ues(dfs dfsVar, Continuation continuation) {
        super(2, continuation);
        this.r = dfsVar;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        ues uesVar = new ues(this.r, continuation);
        uesVar.q = obj;
        return uesVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ues) create((ses) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0246  */
    /* JADX WARN: Code duplicated, block: B:103:0x0253  */
    /* JADX WARN: Code duplicated, block: B:104:0x0259  */
    /* JADX WARN: Code duplicated, block: B:106:0x025d  */
    /* JADX WARN: Code duplicated, block: B:107:0x0263  */
    /* JADX WARN: Code duplicated, block: B:109:0x0267  */
    /* JADX WARN: Code duplicated, block: B:112:0x0287 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:114:0x028c  */
    /* JADX WARN: Code duplicated, block: B:117:0x0292 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:119:0x0297  */
    /* JADX WARN: Code duplicated, block: B:121:0x029b A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:124:0x02a1  */
    /* JADX WARN: Code duplicated, block: B:128:0x02d3  */
    /* JADX WARN: Code duplicated, block: B:131:0x02fc  */
    /* JADX WARN: Code duplicated, block: B:134:0x0313  */
    /* JADX WARN: Code duplicated, block: B:137:0x0342  */
    /* JADX WARN: Code duplicated, block: B:138:0x034e  */
    /* JADX WARN: Code duplicated, block: B:141:0x0360  */
    /* JADX WARN: Code duplicated, block: B:145:0x0368  */
    /* JADX WARN: Code duplicated, block: B:148:0x037b  */
    /* JADX WARN: Code duplicated, block: B:152:0x0385  */
    /* JADX WARN: Code duplicated, block: B:157:0x03bd A[LOOP:0: B:135:0x031b->B:157:0x03bd, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:158:0x03c1  */
    /* JADX WARN: Code duplicated, block: B:160:0x03c9  */
    /* JADX WARN: Code duplicated, block: B:162:0x03cf A[LOOP:1: B:35:0x0116->B:162:0x03cf, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:165:0x03ba A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:166:0x01c0 A[EDGE_INSN: B:166:0x01c0->B:66:0x01c0 BREAK  A[LOOP:1: B:35:0x0116->B:162:0x03cf], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:175:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:176:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:37:0x012b  */
    /* JADX WARN: Code duplicated, block: B:38:0x012e  */
    /* JADX WARN: Code duplicated, block: B:44:0x0145  */
    /* JADX WARN: Code duplicated, block: B:46:0x0149  */
    /* JADX WARN: Code duplicated, block: B:47:0x014b  */
    /* JADX WARN: Code duplicated, block: B:50:0x0160  */
    /* JADX WARN: Code duplicated, block: B:52:0x0165  */
    /* JADX WARN: Code duplicated, block: B:58:0x0175  */
    /* JADX WARN: Code duplicated, block: B:60:0x017b A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:63:0x0182  */
    /* JADX WARN: Code duplicated, block: B:68:0x01c6  */
    /* JADX WARN: Code duplicated, block: B:69:0x01c8  */
    /* JADX WARN: Code duplicated, block: B:76:0x01f1  */
    /* JADX WARN: Code duplicated, block: B:78:0x01f4  */
    /* JADX WARN: Code duplicated, block: B:79:0x01f8  */
    /* JADX WARN: Code duplicated, block: B:82:0x0205  */
    /* JADX WARN: Code duplicated, block: B:83:0x020a  */
    /* JADX WARN: Code duplicated, block: B:85:0x0210  */
    /* JADX WARN: Code duplicated, block: B:87:0x0214  */
    /* JADX WARN: Code duplicated, block: B:92:0x0223  */
    /* JADX WARN: Code duplicated, block: B:95:0x0239  */
    /* JADX WARN: Code duplicated, block: B:97:0x023d  */
    /* JADX WARN: Code duplicated, block: B:99:0x0243  */
    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        b40 b40Var;
        Object objZ;
        Object objB6;
        ArrayList arrayList;
        b40 b40Var2;
        List list;
        Object value;
        ecs ecsVar;
        float rating;
        String reviewComment;
        String str;
        boolean z;
        t60 t60Var;
        wq10 user;
        boolean z2;
        boolean z3;
        boolean z4;
        igt igtVar;
        String name;
        String str2;
        String str3;
        String str4;
        int i;
        String description;
        String str5;
        long trailId;
        String str6;
        Integer numValueOf;
        cei ceiVar;
        iym beiVar;
        boolean z5;
        Pair pair;
        boolean z6;
        boolean z7;
        boolean z8;
        eei eeiVar;
        long remoteId;
        vo6 vo6Var;
        String str7;
        String str8;
        String str9;
        String str10;
        int i2;
        long remoteId2;
        boolean z9;
        zt9 zt9Var;
        mr4 mr4Var;
        eei eeiVar2;
        b40 b40Var3;
        String str11;
        int i3;
        String str12;
        String str13;
        String str14;
        Object value2;
        wq10 user2;
        Long l;
        boolean z10;
        ggz activity;
        String str15;
        ecs ecsVarA;
        e6x e6xVar;
        String name2;
        dfs dfsVar = this.r;
        e6x e6xVar2 = dfsVar.x;
        ses sesVar = (ses) this.q;
        vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
        byte b = this.p;
        boolean z11 = false;
        boolean z12 = true;
        if (b == 0) {
            hzg.W(obj);
            b40Var = sesVar.a;
            nxe nxeVar = dfsVar.j;
            this.q = sesVar;
            this.h = b40Var;
            this.p = (byte) 1;
            objZ = ((ta2) nxeVar).Z();
            if (objZ != vo6Var2) {
            }
            return vo6Var2;
        }
        if (b == 1) {
            b40Var = this.h;
            hzg.W(obj);
            objZ = obj;
        } else if (b == 2) {
            ArrayList arrayList2 = this.i;
            b40Var2 = this.h;
            hzg.W(obj);
            objB6 = obj;
            arrayList = arrayList2;
            list = (List) objB6;
            while (true) {
                value = e6xVar2.getValue();
                ecsVar = (ecs) value;
                nv5 nv5Var = dfsVar.c;
                rating = b40Var2.getRating();
                reviewComment = b40Var2.getReviewComment();
                if (reviewComment == null) {
                    str = "";
                } else {
                    str = reviewComment;
                }
                z = sesVar.c;
                t60Var = sesVar.b;
                user = sesVar.a.getUser();
                if (user == null && user.isPro() == z12) {
                    z2 = z12;
                } else {
                    z2 = z11;
                }
                if (t60Var != null) {
                    z3 = z12;
                } else {
                    z3 = z11;
                }
                nv5Var.getClass();
                ecsVar.getClass();
                arrayList.getClass();
                list.getClass();
                z4 = !StringsKt.T(str);
                if (!z) {
                    igtVar = igt.HIDE;
                } else if (rating != 0.0f && str.length() == 0 && !z3) {
                    igtVar = igt.HIDE;
                } else if (str.length() != 0 && rating == 0.0f && z3) {
                    igtVar = igt.ADD_REVIEW;
                } else {
                    igtVar = igt.UPDATE_REVIEW;
                }
                if (e6xVar2.k(value, ecs.a(ecsVar, false, false, null, null, 0L, null, null, null, false, null, 0, null, null, false, null, 0, null, null, null, rating, str, z4, igtVar, z2, arrayList, list, false, false, null, -133169153))) {
                    break;
                }
                z11 = false;
                z12 = true;
            }
            name = b40Var2.getName();
            if (name == null) {
                str2 = "";
            } else {
                str2 = name;
            }
            try {
                str3 = DateTimeFormatter.ofLocalizedDate(FormatStyle.LONG).format(ZonedDateTime.parse(b40Var2.getMetadata().getCreatedAt()));
            } catch (Throwable th) {
                y.b("RecordingDetailViewModel", "Could not parse map metadata createdAt date format", th);
                str3 = "";
            }
            str4 = sesVar.f;
            if (str4.length() == 0) {
                str4 = str2;
            }
            if (z) {
                i = R.string.activity_details_your_route_label;
            } else {
                i = R.string.activity_details_route_label;
            }
            if (mbj.h0(b40Var2.getDescriptionSource())) {
                description = b40Var2.getDescriptionSource();
            } else {
                description = b40Var2.getDescription();
            }
            if (description == null) {
                str5 = "";
            } else {
                str5 = description;
            }
            trailId = b40Var2.getTrailId();
            if (t60Var != null || (str6 = t60Var.c.c) == null) {
                str6 = "";
            }
            boolean z13 = sesVar.g;
            numValueOf = Integer.valueOf(R.string.title_select_trail_for_recording);
            ceiVar = cei.o;
            if (trailId == 0) {
                beiVar = ceiVar;
            } else {
                if (trailId == -1) {
                    beiVar = dei.o;
                } else {
                    beiVar = new bei(trailId);
                }
                z5 = beiVar instanceof bei;
                if (z5) {
                    pair = new Pair(str6, numValueOf);
                } else if (beiVar instanceof cei) {
                    pair = new Pair("", numValueOf);
                } else {
                    if (beiVar instanceof dei) {
                        k530.a();
                        return null;
                    }
                    pair = new Pair("", Integer.valueOf(R.string.suggested_as_new_trail));
                }
                String str16 = (String) pair.b;
                int iIntValue = ((Number) pair.c).intValue();
                if (beiVar.equals(ceiVar) || !z) {
                    z6 = false;
                } else {
                    z6 = true;
                }
                if (z5 || !z) {
                    z7 = false;
                } else {
                    z7 = true;
                }
                if (!z || z5) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                eeiVar = new eei(beiVar, z7, str16, iIntValue, z6, z8, !z6, z13);
                remoteId = b40Var2.getRemoteId();
                this.q = sesVar;
                this.h = b40Var2;
                this.i = null;
                this.j = str2;
                this.k = str3;
                this.l = str4;
                this.m = str5;
                this.n = eeiVar;
                this.o = i;
                this.p = (byte) 3;
                vo6Var = vo6Var2;
                if (dfsVar.u.c(remoteId, z, this) == vo6Var) {
                    return vo6Var;
                }
                str7 = str4;
                str8 = str5;
                str9 = str2;
                str10 = str3;
                i2 = i;
                remoteId2 = b40Var2.getRemoteId();
                z9 = sesVar.c;
                this.q = sesVar;
                this.h = b40Var2;
                this.i = null;
                this.j = str9;
                this.k = str10;
                this.l = str7;
                this.m = str8;
                this.n = eeiVar;
                this.o = i2;
                this.p = (byte) 4;
                zt9Var = dfsVar.v;
                mr4Var = (mr4) zt9Var.e;
                if (mr4Var == null) {
                    Intrinsics.l("challengeScope");
                    throw null;
                }
                ln1.f0(mr4Var, null, null, new mpn(remoteId2, z9, zt9Var, null), 3);
                if (Unit.a == vo6Var) {
                    return vo6Var;
                }
                eeiVar2 = eeiVar;
                b40Var3 = b40Var2;
                str11 = str7;
            }
            z5 = beiVar instanceof bei;
            if (z5) {
                pair = new Pair(str6, numValueOf);
            } else if (beiVar instanceof cei) {
                pair = new Pair("", numValueOf);
            } else {
                if (beiVar instanceof dei) {
                    k530.a();
                    return null;
                }
                pair = new Pair("", Integer.valueOf(R.string.suggested_as_new_trail));
            }
            String str17 = (String) pair.b;
            int iIntValue2 = ((Number) pair.c).intValue();
            if (beiVar.equals(ceiVar)) {
                z6 = false;
            } else {
                z6 = false;
            }
            if (z5) {
                z7 = false;
            } else {
                z7 = false;
            }
            if (z) {
                z8 = true;
            } else {
                z8 = true;
            }
            eeiVar = new eei(beiVar, z7, str17, iIntValue2, z6, z8, !z6, z13);
            remoteId = b40Var2.getRemoteId();
            this.q = sesVar;
            this.h = b40Var2;
            this.i = null;
            this.j = str2;
            this.k = str3;
            this.l = str4;
            this.m = str5;
            this.n = eeiVar;
            this.o = i;
            this.p = (byte) 3;
            vo6Var = vo6Var2;
            if (dfsVar.u.c(remoteId, z, this) == vo6Var) {
                return vo6Var;
            }
            str7 = str4;
            str8 = str5;
            str9 = str2;
            str10 = str3;
            i2 = i;
            remoteId2 = b40Var2.getRemoteId();
            z9 = sesVar.c;
            this.q = sesVar;
            this.h = b40Var2;
            this.i = null;
            this.j = str9;
            this.k = str10;
            this.l = str7;
            this.m = str8;
            this.n = eeiVar;
            this.o = i2;
            this.p = (byte) 4;
            zt9Var = dfsVar.v;
            mr4Var = (mr4) zt9Var.e;
            if (mr4Var == null) {
                Intrinsics.l("challengeScope");
                throw null;
            }
            ln1.f0(mr4Var, null, null, new mpn(remoteId2, z9, zt9Var, null), 3);
            if (Unit.a == vo6Var) {
                return vo6Var;
            }
            eeiVar2 = eeiVar;
            b40Var3 = b40Var2;
            str11 = str7;
        } else if (b == 3) {
            i2 = this.o;
            eei eeiVar3 = this.n;
            String str18 = this.m;
            str7 = this.l;
            String str19 = this.k;
            String str20 = this.j;
            b40 b40Var4 = this.h;
            hzg.W(obj);
            vo6Var = vo6Var2;
            eeiVar = eeiVar3;
            str8 = str18;
            str9 = str20;
            b40Var2 = b40Var4;
            str10 = str19;
            remoteId2 = b40Var2.getRemoteId();
            z9 = sesVar.c;
            this.q = sesVar;
            this.h = b40Var2;
            this.i = null;
            this.j = str9;
            this.k = str10;
            this.l = str7;
            this.m = str8;
            this.n = eeiVar;
            this.o = i2;
            this.p = (byte) 4;
            zt9Var = dfsVar.v;
            mr4Var = (mr4) zt9Var.e;
            if (mr4Var == null) {
                Intrinsics.l("challengeScope");
                throw null;
            }
            ln1.f0(mr4Var, null, null, new mpn(remoteId2, z9, zt9Var, null), 3);
            if (Unit.a == vo6Var) {
                return vo6Var;
            }
            eeiVar2 = eeiVar;
            b40Var3 = b40Var2;
            str11 = str7;
        } else {
            if (b != 4) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            i2 = this.o;
            eei eeiVar4 = this.n;
            str8 = this.m;
            String str21 = this.l;
            str10 = this.k;
            str9 = this.j;
            b40 b40Var5 = this.h;
            hzg.W(obj);
            b40Var3 = b40Var5;
            eeiVar2 = eeiVar4;
            e6xVar2 = e6xVar2;
            str11 = str21;
        }
        i3 = i2;
        str12 = str8;
        str13 = str10;
        str14 = str9;
        while (true) {
            value2 = e6xVar2.getValue();
            ecs ecsVar2 = (ecs) value2;
            boolean z14 = sesVar.e;
            boolean z15 = sesVar.d;
            Long l2 = new Long(b40Var3.getRemoteId());
            long localId = b40Var3.getLocalId();
            String updatedAt = b40Var3.getMetadata().getUpdatedAt();
            user2 = b40Var3.getUser();
            if (user2 != null) {
                l = new Long(user2.getRemoteId());
            } else {
                l = null;
            }
            t60 t60Var2 = sesVar.b;
            boolean z16 = sesVar.c;
            if (b40Var3.getMapPhotos().isEmpty() || sesVar.c) {
                z10 = true;
            } else {
                z10 = false;
            }
            int size = b40Var3.getWaypoints().size();
            str13.getClass();
            activity = b40Var3.getActivity();
            if (activity != null || (name2 = activity.getName()) == null) {
                str15 = "";
            } else {
                str15 = name2;
            }
            ecsVarA = ecs.a(ecsVar2, z14, z15, b40Var3, l2, localId, updatedAt, l, t60Var2, z16, str11, i3, eeiVar2, str12, z10, str14, size, str13, str15, b40Var3.getMapPhotos(), 0.0f, null, false, null, false, null, null, false, false, b40Var3.getAttribution(), -1074757632);
            e6xVar = e6xVar2;
            if (e6xVar.k(value2, ecsVarA)) {
                return Unit.a;
            }
            e6xVar2 = e6xVar;
        }
        Set setQ0 = CollectionsKt.Q0(jz4.r(((Map) objZ).values()));
        ArrayList<ggz> arrayList3 = new ArrayList();
        for (Object obj2 : setQ0) {
            ggz ggzVar = (ggz) obj2;
            List<String> ratingReasonUids = b40Var.getRatingReasonUids();
            if (ratingReasonUids != null && ratingReasonUids.contains(ggzVar.getUid())) {
                arrayList3.add(obj2);
            }
        }
        ArrayList arrayList4 = new ArrayList(jz4.q(10, arrayList3));
        for (ggz ggzVar2 : arrayList3) {
            String uid = ggzVar2.getUid();
            uid.getClass();
            String name3 = ggzVar2.getName();
            name3.getClass();
            arrayList4.add(new h6y(uid, name3, false));
        }
        this.q = sesVar;
        this.h = b40Var;
        this.i = arrayList4;
        this.p = (byte) 2;
        objB6 = dfsVar.B6(b40Var, this);
        if (objB6 != vo6Var2) {
            arrayList = arrayList4;
            b40Var2 = b40Var;
            list = (List) objB6;
            while (true) {
                value = e6xVar2.getValue();
                ecsVar = (ecs) value;
                nv5 nv5Var2 = dfsVar.c;
                rating = b40Var2.getRating();
                reviewComment = b40Var2.getReviewComment();
                if (reviewComment == null) {
                    str = "";
                } else {
                    str = reviewComment;
                }
                z = sesVar.c;
                t60Var = sesVar.b;
                user = sesVar.a.getUser();
                if (user == null) {
                    z2 = z11;
                } else {
                    z2 = z11;
                }
                if (t60Var != null) {
                    z3 = z12;
                } else {
                    z3 = z11;
                }
                nv5Var2.getClass();
                ecsVar.getClass();
                arrayList.getClass();
                list.getClass();
                z4 = !StringsKt.T(str);
                if (!z) {
                    igtVar = igt.HIDE;
                } else if (rating != 0.0f) {
                    if (str.length() != 0) {
                        igtVar = igt.UPDATE_REVIEW;
                    } else {
                        igtVar = igt.UPDATE_REVIEW;
                    }
                } else if (str.length() != 0) {
                    igtVar = igt.UPDATE_REVIEW;
                } else {
                    igtVar = igt.UPDATE_REVIEW;
                }
                if (e6xVar2.k(value, ecs.a(ecsVar, false, false, null, null, 0L, null, null, null, false, null, 0, null, null, false, null, 0, null, null, null, rating, str, z4, igtVar, z2, arrayList, list, false, false, null, -133169153))) {
                    break;
                    break;
                }
                z11 = false;
                z12 = true;
            }
            name = b40Var2.getName();
            if (name == null) {
                str2 = "";
            } else {
                str2 = name;
            }
            str3 = DateTimeFormatter.ofLocalizedDate(FormatStyle.LONG).format(ZonedDateTime.parse(b40Var2.getMetadata().getCreatedAt()));
            str4 = sesVar.f;
            if (str4.length() == 0) {
                str4 = str2;
            }
            if (z) {
                i = R.string.activity_details_your_route_label;
            } else {
                i = R.string.activity_details_route_label;
            }
            if (mbj.h0(b40Var2.getDescriptionSource())) {
                description = b40Var2.getDescriptionSource();
            } else {
                description = b40Var2.getDescription();
            }
            if (description == null) {
                str5 = "";
            } else {
                str5 = description;
            }
            trailId = b40Var2.getTrailId();
            if (t60Var != null) {
                str6 = "";
            } else {
                str6 = "";
            }
            boolean z17 = sesVar.g;
            numValueOf = Integer.valueOf(R.string.title_select_trail_for_recording);
            ceiVar = cei.o;
            if (trailId == 0) {
                beiVar = ceiVar;
            } else {
                if (trailId == -1) {
                    beiVar = dei.o;
                } else {
                    beiVar = new bei(trailId);
                }
                z5 = beiVar instanceof bei;
                if (z5) {
                    pair = new Pair(str6, numValueOf);
                } else if (beiVar instanceof cei) {
                    pair = new Pair("", numValueOf);
                } else {
                    if (beiVar instanceof dei) {
                        k530.a();
                        return null;
                    }
                    pair = new Pair("", Integer.valueOf(R.string.suggested_as_new_trail));
                }
                String str110 = (String) pair.b;
                int iIntValue3 = ((Number) pair.c).intValue();
                if (beiVar.equals(ceiVar)) {
                    z6 = false;
                } else {
                    z6 = false;
                }
                if (z5) {
                    z7 = false;
                } else {
                    z7 = false;
                }
                if (z) {
                    z8 = true;
                } else {
                    z8 = true;
                }
                eeiVar = new eei(beiVar, z7, str110, iIntValue3, z6, z8, !z6, z17);
                remoteId = b40Var2.getRemoteId();
                this.q = sesVar;
                this.h = b40Var2;
                this.i = null;
                this.j = str2;
                this.k = str3;
                this.l = str4;
                this.m = str5;
                this.n = eeiVar;
                this.o = i;
                this.p = (byte) 3;
                vo6Var = vo6Var2;
                if (dfsVar.u.c(remoteId, z, this) == vo6Var) {
                    return vo6Var;
                }
                str7 = str4;
                str8 = str5;
                str9 = str2;
                str10 = str3;
                i2 = i;
                remoteId2 = b40Var2.getRemoteId();
                z9 = sesVar.c;
                this.q = sesVar;
                this.h = b40Var2;
                this.i = null;
                this.j = str9;
                this.k = str10;
                this.l = str7;
                this.m = str8;
                this.n = eeiVar;
                this.o = i2;
                this.p = (byte) 4;
                zt9Var = dfsVar.v;
                mr4Var = (mr4) zt9Var.e;
                if (mr4Var == null) {
                    Intrinsics.l("challengeScope");
                    throw null;
                }
                ln1.f0(mr4Var, null, null, new mpn(remoteId2, z9, zt9Var, null), 3);
                if (Unit.a == vo6Var) {
                    return vo6Var;
                }
                eeiVar2 = eeiVar;
                b40Var3 = b40Var2;
                str11 = str7;
                i3 = i2;
                str12 = str8;
                str13 = str10;
                str14 = str9;
                while (true) {
                    value2 = e6xVar2.getValue();
                    ecs ecsVar3 = (ecs) value2;
                    boolean z18 = sesVar.e;
                    boolean z19 = sesVar.d;
                    Long l3 = new Long(b40Var3.getRemoteId());
                    long localId2 = b40Var3.getLocalId();
                    String updatedAt2 = b40Var3.getMetadata().getUpdatedAt();
                    user2 = b40Var3.getUser();
                    if (user2 != null) {
                        l = new Long(user2.getRemoteId());
                    } else {
                        l = null;
                    }
                    t60 t60Var3 = sesVar.b;
                    boolean z110 = sesVar.c;
                    if (b40Var3.getMapPhotos().isEmpty()) {
                        z10 = true;
                    } else {
                        z10 = true;
                    }
                    int size2 = b40Var3.getWaypoints().size();
                    str13.getClass();
                    activity = b40Var3.getActivity();
                    if (activity != null) {
                        str15 = "";
                    } else {
                        str15 = "";
                    }
                    ecsVarA = ecs.a(ecsVar3, z18, z19, b40Var3, l3, localId2, updatedAt2, l, t60Var3, z110, str11, i3, eeiVar2, str12, z10, str14, size2, str13, str15, b40Var3.getMapPhotos(), 0.0f, null, false, null, false, null, null, false, false, b40Var3.getAttribution(), -1074757632);
                    e6xVar = e6xVar2;
                    if (e6xVar.k(value2, ecsVarA)) {
                        return Unit.a;
                    }
                    e6xVar2 = e6xVar;
                }
            }
            z5 = beiVar instanceof bei;
            if (z5) {
                pair = new Pair(str6, numValueOf);
            } else if (beiVar instanceof cei) {
                pair = new Pair("", numValueOf);
            } else {
                if (beiVar instanceof dei) {
                    k530.a();
                    return null;
                }
                pair = new Pair("", Integer.valueOf(R.string.suggested_as_new_trail));
            }
            String str111 = (String) pair.b;
            int iIntValue4 = ((Number) pair.c).intValue();
            if (beiVar.equals(ceiVar)) {
                z6 = false;
            } else {
                z6 = false;
            }
            if (z5) {
                z7 = false;
            } else {
                z7 = false;
            }
            if (z) {
                z8 = true;
            } else {
                z8 = true;
            }
            eeiVar = new eei(beiVar, z7, str111, iIntValue4, z6, z8, !z6, z17);
            remoteId = b40Var2.getRemoteId();
            this.q = sesVar;
            this.h = b40Var2;
            this.i = null;
            this.j = str2;
            this.k = str3;
            this.l = str4;
            this.m = str5;
            this.n = eeiVar;
            this.o = i;
            this.p = (byte) 3;
            vo6Var = vo6Var2;
            if (dfsVar.u.c(remoteId, z, this) == vo6Var) {
                return vo6Var;
            }
            str7 = str4;
            str8 = str5;
            str9 = str2;
            str10 = str3;
            i2 = i;
            remoteId2 = b40Var2.getRemoteId();
            z9 = sesVar.c;
            this.q = sesVar;
            this.h = b40Var2;
            this.i = null;
            this.j = str9;
            this.k = str10;
            this.l = str7;
            this.m = str8;
            this.n = eeiVar;
            this.o = i2;
            this.p = (byte) 4;
            zt9Var = dfsVar.v;
            mr4Var = (mr4) zt9Var.e;
            if (mr4Var == null) {
                Intrinsics.l("challengeScope");
                throw null;
            }
            ln1.f0(mr4Var, null, null, new mpn(remoteId2, z9, zt9Var, null), 3);
            if (Unit.a == vo6Var) {
                return vo6Var;
            }
            eeiVar2 = eeiVar;
            b40Var3 = b40Var2;
            str11 = str7;
            i3 = i2;
            str12 = str8;
            str13 = str10;
            str14 = str9;
            while (true) {
                value2 = e6xVar2.getValue();
                ecs ecsVar4 = (ecs) value2;
                boolean z111 = sesVar.e;
                boolean z112 = sesVar.d;
                Long l4 = new Long(b40Var3.getRemoteId());
                long localId3 = b40Var3.getLocalId();
                String updatedAt3 = b40Var3.getMetadata().getUpdatedAt();
                user2 = b40Var3.getUser();
                if (user2 != null) {
                    l = new Long(user2.getRemoteId());
                } else {
                    l = null;
                }
                t60 t60Var4 = sesVar.b;
                boolean z113 = sesVar.c;
                if (b40Var3.getMapPhotos().isEmpty()) {
                    z10 = true;
                } else {
                    z10 = true;
                }
                int size3 = b40Var3.getWaypoints().size();
                str13.getClass();
                activity = b40Var3.getActivity();
                if (activity != null) {
                    str15 = "";
                } else {
                    str15 = "";
                }
                ecsVarA = ecs.a(ecsVar4, z111, z112, b40Var3, l4, localId3, updatedAt3, l, t60Var4, z113, str11, i3, eeiVar2, str12, z10, str14, size3, str13, str15, b40Var3.getMapPhotos(), 0.0f, null, false, null, false, null, null, false, false, b40Var3.getAttribution(), -1074757632);
                e6xVar = e6xVar2;
                if (e6xVar.k(value2, ecsVarA)) {
                    return Unit.a;
                }
                e6xVar2 = e6xVar;
            }
        }
        return vo6Var2;
    }
}
