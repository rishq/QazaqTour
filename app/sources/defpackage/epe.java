package defpackage;

import com.alltrails.review.flow.ui.review.ReviewDataSourceId;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class epe extends lwx implements Function2 {
    public ArrayList h;
    public ArrayList i;
    public ArrayList j;
    public sb60 k;
    public byte l;
    public final /* synthetic */ sb60 m;
    public final /* synthetic */ ReviewDataSourceId n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public epe(sb60 sb60Var, ReviewDataSourceId reviewDataSourceId, Continuation continuation) {
        super(2, continuation);
        this.m = sb60Var;
        this.n = reviewDataSourceId;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        return new epe(this.m, this.n, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((epe) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:106:0x0212  */
    /* JADX WARN: Code duplicated, block: B:109:0x0222  */
    /* JADX WARN: Code duplicated, block: B:128:0x0285  */
    /* JADX WARN: Code duplicated, block: B:131:0x0291  */
    /* JADX WARN: Code duplicated, block: B:139:0x02b8  */
    /* JADX WARN: Code duplicated, block: B:142:0x02d0  */
    /* JADX WARN: Code duplicated, block: B:147:0x02f1  */
    /* JADX WARN: Code duplicated, block: B:148:0x02f3  */
    /* JADX WARN: Code duplicated, block: B:152:0x0310  */
    /* JADX WARN: Code duplicated, block: B:161:0x0334  */
    /* JADX WARN: Code duplicated, block: B:165:0x0358  */
    /* JADX WARN: Code duplicated, block: B:168:0x0368  */
    /* JADX WARN: Code duplicated, block: B:171:0x037b A[LOOP:4: B:166:0x0362->B:171:0x037b, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:175:0x0388  */
    /* JADX WARN: Code duplicated, block: B:180:0x03a3  */
    /* JADX WARN: Code duplicated, block: B:183:0x03b3  */
    /* JADX WARN: Code duplicated, block: B:193:0x03db  */
    /* JADX WARN: Code duplicated, block: B:196:0x03eb  */
    /* JADX WARN: Code duplicated, block: B:209:0x02b3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:216:0x02da A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:218:0x02ca A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:221:0x031a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:223:0x030a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:227:0x038b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:228:0x037e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:229:0x0382 A[EDGE_INSN: B:229:0x0382->B:173:0x0382 BREAK  A[LOOP:4: B:166:0x0362->B:171:0x037b], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:231:0x03c9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:233:0x039d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:235:0x03c3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:239:0x0401 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:240:? A[LOOP:7: B:191:0x03d5->B:240:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:241:0x03fb A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:244:0x01b8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:247:0x018d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:249:0x01b3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:252:0x01fa A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:255:0x01cf A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:258:0x01f5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:260:0x0237 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:262:? A[LOOP:13: B:104:0x020c->B:262:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:263:0x0232 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:47:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:49:0x010c  */
    /* JADX WARN: Code duplicated, block: B:50:0x010e  */
    /* JADX WARN: Code duplicated, block: B:57:0x0124  */
    /* JADX WARN: Code duplicated, block: B:64:0x0149  */
    /* JADX WARN: Code duplicated, block: B:67:0x015a  */
    /* JADX WARN: Code duplicated, block: B:70:0x0167  */
    /* JADX WARN: Code duplicated, block: B:71:0x016a  */
    /* JADX WARN: Code duplicated, block: B:74:0x0172  */
    /* JADX WARN: Code duplicated, block: B:76:0x017c  */
    /* JADX WARN: Code duplicated, block: B:80:0x0193  */
    /* JADX WARN: Code duplicated, block: B:83:0x01a3  */
    /* JADX WARN: Code duplicated, block: B:93:0x01d5  */
    /* JADX WARN: Code duplicated, block: B:96:0x01e5  */
    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        Object objY;
        ArrayList arrayList;
        ArrayList arrayList2;
        Object objO;
        ArrayList arrayList3;
        Object objD0;
        ArrayList arrayList4;
        b40 b40Var;
        Integer num;
        Integer num2;
        List<String> combinedRatingReasonUids;
        Set setQ0;
        jaa jaaVar;
        ggz activity;
        String id;
        List<ggz> obstacles;
        Set set;
        List<ro5> conditionReportResponses;
        boolean zIsEmpty;
        ArrayList arrayList5;
        ArrayList arrayList6;
        qnp qnpVar;
        Iterator it;
        Object next;
        qnp qnpVar2;
        Iterator it2;
        Object next2;
        pnp pnpVar;
        Iterator it3;
        Object next3;
        nnp nnpVar;
        Set setQ1;
        List list;
        Iterator it4;
        Object next4;
        fet fetVar;
        ArrayList<String> arrayList7;
        Iterator<T> it5;
        Integer num3;
        Integer num4;
        ArrayList arrayList8;
        Iterator<T> it6;
        ggz activity2;
        String id2;
        ArrayList arrayList9;
        qnp qnpVar3;
        ArrayList arrayList10;
        qnp qnpVar4;
        Iterator it7;
        Object next5;
        qnp qnpVar5;
        Iterator it8;
        Object next6;
        pnp pnpVar2;
        Iterator it9;
        qnp qnpVar6;
        Object next7;
        nnp nnpVar2;
        String str;
        String str2;
        wq10 user;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        byte b = this.l;
        sb60 sb60Var = this.m;
        qnp qnpVar7 = null;
        if (b == 0) {
            hzg.W(obj);
            ta2 ta2Var = (ta2) sb60Var.c;
            this.l = (byte) 1;
            objY = ta2Var.Y();
            if (objY != vo6Var) {
            }
            return vo6Var;
        }
        if (b != 1) {
            if (b == 2) {
                sb60Var = this.k;
                arrayList4 = this.j;
                ArrayList arrayList11 = this.i;
                ArrayList arrayList12 = this.h;
                hzg.W(obj);
                arrayList2 = arrayList11;
                arrayList = arrayList12;
                objD0 = obj;
                b40Var = (b40) objD0;
                if (b40Var != null) {
                    long remoteId = b40Var.getRemoteId();
                    num = new Integer(b40Var.getRating());
                    if (num.intValue() > 0) {
                        num2 = num;
                    } else {
                        num2 = null;
                    }
                    String reviewComment = b40Var.getReviewComment();
                    combinedRatingReasonUids = b40Var.getCombinedRatingReasonUids();
                    if (combinedRatingReasonUids != null || (setQ0 = CollectionsKt.Q0(combinedRatingReasonUids)) == null) {
                        setQ0 = jaa.b;
                    }
                    Set set2 = setQ0;
                    Set setA = ((fn3) sb60Var.g).a(b40Var.getMapPhotos(), b40Var.getProfilePhotoId());
                    jaaVar = jaa.b;
                    activity = b40Var.getActivity();
                    if (activity != null || (id = activity.getUid()) == null) {
                        id = an.Hiking.getId();
                    }
                    String str3 = id;
                    String dataUid = b40Var.getDataUid();
                    obstacles = b40Var.getObstacles();
                    if (obstacles != null) {
                        kjz kjzVar = ljz.d;
                        setQ1 = CollectionsKt.Q0(kjz.a(obstacles));
                        if (setQ1 == null) {
                            set = jaaVar;
                        } else {
                            set = setQ1;
                        }
                    } else {
                        set = jaaVar;
                    }
                    conditionReportResponses = b40Var.getConditionReportResponses();
                    if (conditionReportResponses != null) {
                        zIsEmpty = true ^ conditionReportResponses.isEmpty();
                    } else {
                        zIsEmpty = false;
                    }
                    boolean z = zIsEmpty;
                    List<String> combinedParkingConditionUids = b40Var.getCombinedParkingConditionUids();
                    arrayList5 = new ArrayList();
                    for (String str4 : combinedParkingConditionUids) {
                        it3 = arrayList.iterator();
                        do {
                            if (it3.hasNext()) {
                                next3 = null;
                                break;
                            }
                            next3 = it3.next();
                        } while (!Intrinsics.f(((nnp) next3).b, str4));
                        nnpVar = (nnp) next3;
                        if (nnpVar != null) {
                            arrayList5.add(nnpVar);
                        }
                    }
                    Set setQ2 = CollectionsKt.Q0(arrayList5);
                    List<String> combinedParkingConditionUids2 = b40Var.getCombinedParkingConditionUids();
                    arrayList6 = new ArrayList();
                    for (String str5 : combinedParkingConditionUids2) {
                        it2 = arrayList2.iterator();
                        do {
                            if (it2.hasNext()) {
                                next2 = null;
                                break;
                            }
                            next2 = it2.next();
                        } while (!Intrinsics.f(((pnp) next2).b, str5));
                        pnpVar = (pnp) next2;
                        if (pnpVar != null) {
                            arrayList6.add(pnpVar);
                        }
                    }
                    Set setQ3 = CollectionsKt.Q0(arrayList6);
                    for (String str6 : b40Var.getCombinedParkingConditionUids()) {
                        it = arrayList4.iterator();
                        do {
                            if (it.hasNext()) {
                                next = null;
                                break;
                            }
                            next = it.next();
                        } while (!Intrinsics.f(((qnp) next).b, str6));
                        qnpVar2 = (qnp) next;
                        if (qnpVar2 != null) {
                            qnpVar = qnpVar2;
                            te9 te9Var = xe9.Companion;
                            Integer difficulty = b40Var.getDifficulty();
                            te9Var.getClass();
                            return new oit(new Long(remoteId), num2, set2, reviewComment, setA, jaaVar, str3, dataUid, set, z, setQ2, setQ3, qnpVar, te9.a(difficulty), null, 131076);
                        }
                    }
                    qnpVar = null;
                    te9 te9Var2 = xe9.Companion;
                    Integer difficulty2 = b40Var.getDifficulty();
                    te9Var2.getClass();
                    return new oit(new Long(remoteId), num2, set2, reviewComment, setA, jaaVar, str3, dataUid, set, z, setQ2, setQ3, qnpVar, te9.a(difficulty2), null, 131076);
                }
                return null;
            }
            if (b != 3) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            arrayList3 = this.j;
            ArrayList arrayList13 = this.i;
            ArrayList arrayList14 = this.h;
            hzg.W(obj);
            arrayList2 = arrayList13;
            arrayList = arrayList14;
            objO = obj;
            list = (List) objO;
            if (list != null) {
                it4 = list.iterator();
                while (true) {
                    if (it4.hasNext()) {
                        next4 = null;
                        break;
                    }
                    next4 = it4.next();
                    user = ((fet) next4).getUser();
                    if (user == null && user.getRemoteId() == ((s9) sb60Var.f).a.k.p()) {
                        break;
                    }
                }
                fetVar = (fet) next4;
                if (fetVar != null) {
                    List<rnp> infoAttributes = fetVar.getInfoAttributes();
                    infoAttributes.getClass();
                    arrayList7 = new ArrayList();
                    it5 = infoAttributes.iterator();
                    while (it5.hasNext()) {
                        str2 = ((rnp) it5.next()).a;
                        if (str2 != null) {
                            arrayList7.add(str2);
                        }
                    }
                    long remoteId2 = fetVar.getRemoteId();
                    num3 = new Integer(fetVar.getRating());
                    if (num3.intValue() > 0) {
                        num4 = num3;
                    } else {
                        num4 = null;
                    }
                    String comment = fetVar.getComment();
                    List<iyr> ratingAttributes = fetVar.getRatingAttributes();
                    ratingAttributes.getClass();
                    arrayList8 = new ArrayList();
                    it6 = ratingAttributes.iterator();
                    while (it6.hasNext()) {
                        str = ((iyr) it6.next()).a;
                        if (str != null) {
                            arrayList8.add(str);
                        }
                    }
                    Set setQ4 = CollectionsKt.Q0(arrayList8);
                    jaa jaaVar2 = jaa.b;
                    activity2 = fetVar.getActivity();
                    if (activity2 != null || (id2 = activity2.getUid()) == null) {
                        id2 = an.Hiking.getId();
                    }
                    String str7 = id2;
                    kjz kjzVar2 = ljz.d;
                    Set setQ5 = CollectionsKt.Q0(kjz.a(fetVar.getObstacles()));
                    arrayList9 = new ArrayList();
                    for (String str8 : arrayList7) {
                        it9 = arrayList.iterator();
                        while (true) {
                            if (it9.hasNext()) {
                                qnpVar6 = qnpVar7;
                                next7 = qnpVar6;
                                break;
                            }
                            next7 = it9.next();
                            qnpVar6 = qnpVar7;
                            if (Intrinsics.f(((nnp) next7).b, str8)) {
                                break;
                            }
                            qnpVar7 = qnpVar6;
                        }
                        nnpVar2 = (nnp) next7;
                        if (nnpVar2 != null) {
                            arrayList9.add(nnpVar2);
                        }
                        qnpVar7 = qnpVar6;
                    }
                    qnpVar3 = qnpVar7;
                    Set setQ6 = CollectionsKt.Q0(arrayList9);
                    arrayList10 = new ArrayList();
                    for (String str9 : arrayList7) {
                        it8 = arrayList2.iterator();
                        do {
                            if (it8.hasNext()) {
                                next6 = qnpVar3;
                                break;
                            }
                            next6 = it8.next();
                        } while (!Intrinsics.f(((pnp) next6).b, str9));
                        pnpVar2 = (pnp) next6;
                        if (pnpVar2 != null) {
                            arrayList10.add(pnpVar2);
                        }
                    }
                    Set setQ7 = CollectionsKt.Q0(arrayList10);
                    for (String str10 : arrayList7) {
                        it7 = arrayList3.iterator();
                        do {
                            if (it7.hasNext()) {
                                next5 = qnpVar3;
                                break;
                            }
                            next5 = it7.next();
                        } while (!Intrinsics.f(((qnp) next5).b, str10));
                        qnpVar5 = (qnp) next5;
                        if (qnpVar5 != null) {
                            qnpVar4 = qnpVar5;
                            te9 te9Var3 = xe9.Companion;
                            Integer num5 = new Integer(fetVar.getDifficulty());
                            te9Var3.getClass();
                            xe9 xe9VarA = te9.a(num5);
                            List<String> difficultyReasonUids = fetVar.getDifficultyReasonUids();
                            difficultyReasonUids.getClass();
                            return new oit(new Long(remoteId2), num4, setQ4, comment, jaaVar2, jaaVar2, str7, null, setQ5, false, setQ6, setQ7, qnpVar4, xe9VarA, CollectionsKt.Q0(difficultyReasonUids), 4100);
                        }
                    }
                    qnpVar4 = qnpVar3;
                    te9 te9Var4 = xe9.Companion;
                    Integer num6 = new Integer(fetVar.getDifficulty());
                    te9Var4.getClass();
                    xe9 xe9VarA2 = te9.a(num6);
                    List<String> difficultyReasonUids2 = fetVar.getDifficultyReasonUids();
                    difficultyReasonUids2.getClass();
                    return new oit(new Long(remoteId2), num4, setQ4, comment, jaaVar2, jaaVar2, str7, null, setQ5, false, setQ6, setQ7, qnpVar4, xe9VarA2, CollectionsKt.Q0(difficultyReasonUids2), 4100);
                }
            }
            return null;
        }
        hzg.W(obj);
        objY = obj;
        Iterable<ggz> iterable = (Iterable) objY;
        ArrayList arrayList15 = new ArrayList(jz4.q(10, iterable));
        for (ggz ggzVar : iterable) {
            snp.a.getClass();
            arrayList15.add(onp.a(ggzVar));
        }
        arrayList = new ArrayList();
        for (Object obj2 : arrayList15) {
            if (obj2 instanceof nnp) {
                arrayList.add(obj2);
            }
        }
        arrayList2 = new ArrayList();
        for (Object obj3 : arrayList15) {
            if (obj3 instanceof pnp) {
                arrayList2.add(obj3);
            }
        }
        ArrayList arrayList16 = new ArrayList();
        for (Object obj4 : arrayList15) {
            if (obj4 instanceof qnp) {
                arrayList16.add(obj4);
            }
        }
        ReviewDataSourceId reviewDataSourceId = this.n;
        if (reviewDataSourceId instanceof ReviewDataSourceId.Map) {
            Long l = ((ReviewDataSourceId.Map) reviewDataSourceId).b;
            if (l != null) {
                long jLongValue = l.longValue();
                rle rleVar = (rle) sb60Var.d;
                this.h = arrayList;
                this.i = arrayList2;
                this.j = arrayList16;
                this.k = sb60Var;
                this.l = (byte) 2;
                objD0 = ((sfk) rleVar).d0(jLongValue, this);
                if (objD0 != vo6Var) {
                    arrayList4 = arrayList16;
                    b40Var = (b40) objD0;
                    if (b40Var != null) {
                        long remoteId3 = b40Var.getRemoteId();
                        num = new Integer(b40Var.getRating());
                        if (num.intValue() > 0) {
                            num2 = num;
                        } else {
                            num2 = null;
                        }
                        String reviewComment2 = b40Var.getReviewComment();
                        combinedRatingReasonUids = b40Var.getCombinedRatingReasonUids();
                        if (combinedRatingReasonUids != null) {
                            setQ0 = jaa.b;
                        } else {
                            setQ0 = jaa.b;
                        }
                        Set set3 = setQ0;
                        Set setA2 = ((fn3) sb60Var.g).a(b40Var.getMapPhotos(), b40Var.getProfilePhotoId());
                        jaaVar = jaa.b;
                        activity = b40Var.getActivity();
                        if (activity != null) {
                            id = an.Hiking.getId();
                        } else {
                            id = an.Hiking.getId();
                        }
                        String str11 = id;
                        String dataUid2 = b40Var.getDataUid();
                        obstacles = b40Var.getObstacles();
                        if (obstacles != null) {
                            kjz kjzVar3 = ljz.d;
                            setQ1 = CollectionsKt.Q0(kjz.a(obstacles));
                            if (setQ1 == null) {
                                set = jaaVar;
                            } else {
                                set = setQ1;
                            }
                        } else {
                            set = jaaVar;
                        }
                        conditionReportResponses = b40Var.getConditionReportResponses();
                        if (conditionReportResponses != null) {
                            zIsEmpty = true ^ conditionReportResponses.isEmpty();
                        } else {
                            zIsEmpty = false;
                        }
                        boolean z2 = zIsEmpty;
                        List<String> combinedParkingConditionUids3 = b40Var.getCombinedParkingConditionUids();
                        arrayList5 = new ArrayList();
                        while (r5.hasNext()) {
                            it3 = arrayList.iterator();
                            do {
                                if (it3.hasNext()) {
                                    next3 = null;
                                    break;
                                }
                                next3 = it3.next();
                            } while (!Intrinsics.f(((nnp) next3).b, str4));
                            nnpVar = (nnp) next3;
                            if (nnpVar != null) {
                                arrayList5.add(nnpVar);
                            }
                        }
                        Set setQ8 = CollectionsKt.Q0(arrayList5);
                        List<String> combinedParkingConditionUids4 = b40Var.getCombinedParkingConditionUids();
                        arrayList6 = new ArrayList();
                        while (r2.hasNext()) {
                            it2 = arrayList2.iterator();
                            do {
                                if (it2.hasNext()) {
                                    next2 = null;
                                    break;
                                }
                                next2 = it2.next();
                            } while (!Intrinsics.f(((pnp) next2).b, str5));
                            pnpVar = (pnp) next2;
                            if (pnpVar != null) {
                                arrayList6.add(pnpVar);
                            }
                        }
                        Set setQ9 = CollectionsKt.Q0(arrayList6);
                        while (r2.hasNext()) {
                            it = arrayList4.iterator();
                            do {
                                if (it.hasNext()) {
                                    next = null;
                                    break;
                                }
                                next = it.next();
                            } while (!Intrinsics.f(((qnp) next).b, str6));
                            qnpVar2 = (qnp) next;
                            if (qnpVar2 != null) {
                                qnpVar = qnpVar2;
                                te9 te9Var5 = xe9.Companion;
                                Integer difficulty3 = b40Var.getDifficulty();
                                te9Var5.getClass();
                                return new oit(new Long(remoteId3), num2, set3, reviewComment2, setA2, jaaVar, str11, dataUid2, set, z2, setQ8, setQ9, qnpVar, te9.a(difficulty3), null, 131076);
                            }
                        }
                        qnpVar = null;
                        te9 te9Var6 = xe9.Companion;
                        Integer difficulty4 = b40Var.getDifficulty();
                        te9Var6.getClass();
                        return new oit(new Long(remoteId3), num2, set3, reviewComment2, setA2, jaaVar, str11, dataUid2, set, z2, setQ8, setQ9, qnpVar, te9.a(difficulty4), null, 131076);
                    }
                }
            }
            return null;
        }
        if (!(reviewDataSourceId instanceof ReviewDataSourceId.Trail)) {
            k530.a();
            return null;
        }
        nw3 nw3VarI = cn1.i(ast.b0(((ReviewDataSourceId.Trail) reviewDataSourceId).b, (ast) sb60Var.e));
        this.h = arrayList;
        this.i = arrayList2;
        this.j = arrayList16;
        this.l = (byte) 3;
        objO = cn3.O(nw3VarI, this);
        if (objO != vo6Var) {
            arrayList3 = arrayList16;
            list = (List) objO;
            if (list != null) {
                it4 = list.iterator();
                while (true) {
                    if (it4.hasNext()) {
                        next4 = null;
                        break;
                    }
                    next4 = it4.next();
                    user = ((fet) next4).getUser();
                    if (user == null) {
                    }
                }
                fetVar = (fet) next4;
                if (fetVar != null) {
                    List<rnp> infoAttributes2 = fetVar.getInfoAttributes();
                    infoAttributes2.getClass();
                    arrayList7 = new ArrayList();
                    it5 = infoAttributes2.iterator();
                    while (it5.hasNext()) {
                        str2 = ((rnp) it5.next()).a;
                        if (str2 != null) {
                            arrayList7.add(str2);
                        }
                    }
                    long remoteId4 = fetVar.getRemoteId();
                    num3 = new Integer(fetVar.getRating());
                    if (num3.intValue() > 0) {
                        num4 = num3;
                    } else {
                        num4 = null;
                    }
                    String comment2 = fetVar.getComment();
                    List<iyr> ratingAttributes2 = fetVar.getRatingAttributes();
                    ratingAttributes2.getClass();
                    arrayList8 = new ArrayList();
                    it6 = ratingAttributes2.iterator();
                    while (it6.hasNext()) {
                        str = ((iyr) it6.next()).a;
                        if (str != null) {
                            arrayList8.add(str);
                        }
                    }
                    Set setQ10 = CollectionsKt.Q0(arrayList8);
                    jaa jaaVar3 = jaa.b;
                    activity2 = fetVar.getActivity();
                    if (activity2 != null) {
                        id2 = an.Hiking.getId();
                    } else {
                        id2 = an.Hiking.getId();
                    }
                    String str12 = id2;
                    kjz kjzVar4 = ljz.d;
                    Set setQ11 = CollectionsKt.Q0(kjz.a(fetVar.getObstacles()));
                    arrayList9 = new ArrayList();
                    while (r8.hasNext()) {
                        it9 = arrayList.iterator();
                        while (true) {
                            if (it9.hasNext()) {
                                qnpVar6 = qnpVar7;
                                next7 = qnpVar6;
                                break;
                            }
                            next7 = it9.next();
                            qnpVar6 = qnpVar7;
                            if (Intrinsics.f(((nnp) next7).b, str8)) {
                                break;
                                break;
                            }
                            qnpVar7 = qnpVar6;
                        }
                        nnpVar2 = (nnp) next7;
                        if (nnpVar2 != null) {
                            arrayList9.add(nnpVar2);
                        }
                        qnpVar7 = qnpVar6;
                    }
                    qnpVar3 = qnpVar7;
                    Set setQ12 = CollectionsKt.Q0(arrayList9);
                    arrayList10 = new ArrayList();
                    while (r2.hasNext()) {
                        it8 = arrayList2.iterator();
                        do {
                            if (it8.hasNext()) {
                                next6 = qnpVar3;
                                break;
                            }
                            next6 = it8.next();
                        } while (!Intrinsics.f(((pnp) next6).b, str9));
                        pnpVar2 = (pnp) next6;
                        if (pnpVar2 != null) {
                            arrayList10.add(pnpVar2);
                        }
                    }
                    Set setQ13 = CollectionsKt.Q0(arrayList10);
                    while (r0.hasNext()) {
                        it7 = arrayList3.iterator();
                        do {
                            if (it7.hasNext()) {
                                next5 = qnpVar3;
                                break;
                            }
                            next5 = it7.next();
                        } while (!Intrinsics.f(((qnp) next5).b, str10));
                        qnpVar5 = (qnp) next5;
                        if (qnpVar5 != null) {
                            qnpVar4 = qnpVar5;
                            te9 te9Var7 = xe9.Companion;
                            Integer num7 = new Integer(fetVar.getDifficulty());
                            te9Var7.getClass();
                            xe9 xe9VarA3 = te9.a(num7);
                            List<String> difficultyReasonUids3 = fetVar.getDifficultyReasonUids();
                            difficultyReasonUids3.getClass();
                            return new oit(new Long(remoteId4), num4, setQ10, comment2, jaaVar3, jaaVar3, str12, null, setQ11, false, setQ12, setQ13, qnpVar4, xe9VarA3, CollectionsKt.Q0(difficultyReasonUids3), 4100);
                        }
                    }
                    qnpVar4 = qnpVar3;
                    te9 te9Var8 = xe9.Companion;
                    Integer num8 = new Integer(fetVar.getDifficulty());
                    te9Var8.getClass();
                    xe9 xe9VarA4 = te9.a(num8);
                    List<String> difficultyReasonUids4 = fetVar.getDifficultyReasonUids();
                    difficultyReasonUids4.getClass();
                    return new oit(new Long(remoteId4), num4, setQ10, comment2, jaaVar3, jaaVar3, str12, null, setQ11, false, setQ12, setQ13, qnpVar4, xe9VarA4, CollectionsKt.Q0(difficultyReasonUids4), 4100);
                }
            }
            return null;
        }
        return vo6Var;
    }
}
