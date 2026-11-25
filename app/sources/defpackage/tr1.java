package defpackage;

import com.appsflyer.AppsFlyerLib;
import com.google.protobuf.d;
import io.netty.handler.codec.http.HttpConstants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IndexedValue;
import kotlin.collections.a;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class tr1 extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public /* synthetic */ Object i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ tr1(byte b) {
        super(2, null);
        this.h = b;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        switch (this.h) {
            case 0:
                tr1 tr1Var = new tr1(2, continuation, (byte) 0);
                tr1Var.i = obj;
                return tr1Var;
            case 1:
                tr1 tr1Var2 = new tr1(2, continuation, (byte) 1);
                tr1Var2.i = obj;
                return tr1Var2;
            case 2:
                tr1 tr1Var3 = new tr1(2, continuation, (byte) 2);
                tr1Var3.i = obj;
                return tr1Var3;
            case 3:
                tr1 tr1Var4 = new tr1(2, continuation, (byte) 3);
                tr1Var4.i = obj;
                return tr1Var4;
            case 4:
                tr1 tr1Var5 = new tr1(2, continuation, (byte) 4);
                tr1Var5.i = obj;
                return tr1Var5;
            case 5:
                tr1 tr1Var6 = new tr1(2, continuation, (byte) 5);
                tr1Var6.i = obj;
                return tr1Var6;
            case 6:
                tr1 tr1Var7 = new tr1(2, continuation, (byte) 6);
                tr1Var7.i = obj;
                return tr1Var7;
            case 7:
                tr1 tr1Var8 = new tr1(2, continuation, (byte) 7);
                tr1Var8.i = obj;
                return tr1Var8;
            case 8:
                tr1 tr1Var9 = new tr1(2, continuation, (byte) 8);
                tr1Var9.i = obj;
                return tr1Var9;
            case 9:
                tr1 tr1Var10 = new tr1(2, continuation, (byte) 9);
                tr1Var10.i = obj;
                return tr1Var10;
            case 10:
                tr1 tr1Var11 = new tr1(2, continuation, (byte) 10);
                tr1Var11.i = obj;
                return tr1Var11;
            case 11:
                tr1 tr1Var12 = new tr1(2, continuation, (byte) 11);
                tr1Var12.i = obj;
                return tr1Var12;
            case 12:
                tr1 tr1Var13 = new tr1(2, continuation, (byte) 12);
                tr1Var13.i = obj;
                return tr1Var13;
            case 13:
                tr1 tr1Var14 = new tr1(2, continuation, HttpConstants.CR);
                tr1Var14.i = obj;
                return tr1Var14;
            case 14:
                tr1 tr1Var15 = new tr1(2, continuation, (byte) 14);
                tr1Var15.i = obj;
                return tr1Var15;
            case 15:
                tr1 tr1Var16 = new tr1(2, continuation, (byte) 15);
                tr1Var16.i = obj;
                return tr1Var16;
            case 16:
                tr1 tr1Var17 = new tr1(2, continuation, (byte) 16);
                tr1Var17.i = obj;
                return tr1Var17;
            case 17:
                tr1 tr1Var18 = new tr1(2, continuation, (byte) 17);
                tr1Var18.i = obj;
                return tr1Var18;
            case 18:
                tr1 tr1Var19 = new tr1(2, continuation, (byte) 18);
                tr1Var19.i = obj;
                return tr1Var19;
            case 19:
                tr1 tr1Var20 = new tr1(2, continuation, (byte) 19);
                tr1Var20.i = obj;
                return tr1Var20;
            case 20:
                tr1 tr1Var21 = new tr1(2, continuation, (byte) 20);
                tr1Var21.i = obj;
                return tr1Var21;
            case 21:
                tr1 tr1Var22 = new tr1(2, continuation, (byte) 21);
                tr1Var22.i = obj;
                return tr1Var22;
            case 22:
                tr1 tr1Var23 = new tr1(2, continuation, (byte) 22);
                tr1Var23.i = obj;
                return tr1Var23;
            case 23:
                tr1 tr1Var24 = new tr1(2, continuation, (byte) 23);
                tr1Var24.i = obj;
                return tr1Var24;
            case 24:
                tr1 tr1Var25 = new tr1(2, continuation, (byte) 24);
                tr1Var25.i = obj;
                return tr1Var25;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                tr1 tr1Var26 = new tr1(2, continuation, (byte) 25);
                tr1Var26.i = obj;
                return tr1Var26;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                tr1 tr1Var27 = new tr1(2, continuation, (byte) 26);
                tr1Var27.i = obj;
                return tr1Var27;
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                tr1 tr1Var28 = new tr1(2, continuation, (byte) 27);
                tr1Var28.i = obj;
                return tr1Var28;
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                tr1 tr1Var29 = new tr1(2, continuation, (byte) 28);
                tr1Var29.i = obj;
                return tr1Var29;
            default:
                tr1 tr1Var30 = new tr1(2, continuation, (byte) 29);
                tr1Var30.i = obj;
                return tr1Var30;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.h) {
            case 0:
                return ((tr1) create((sm2) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 1:
                return ((tr1) create((zba) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 2:
                return ((tr1) create((IndexedValue) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 3:
                return ((tr1) create((List) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 4:
                return ((tr1) create((fh) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 5:
                return ((tr1) create((gja) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 6:
                return ((tr1) create((jt4) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 7:
                return ((tr1) create((jt4) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 8:
                return ((tr1) create((bx4) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 9:
                return ((tr1) create((ud3) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 10:
                return ((tr1) create((kig) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 11:
                return ((tr1) create((m06) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 12:
                return ((tr1) create((d26) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 13:
                return ((tr1) create((d26) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 14:
                return ((tr1) create((uz5) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 15:
                return ((tr1) create((f520) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 16:
                return ((tr1) create((sg10) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 17:
                return ((tr1) create((f520) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 18:
                return ((tr1) create((aia) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 19:
                return ((tr1) create((mek) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 20:
                return ((tr1) create((gx6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 21:
                return ((tr1) create((dca) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 22:
                return ((tr1) create((ama) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 23:
                return ((tr1) create((q9u) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 24:
                return ((tr1) create((b9u) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                return ((tr1) create((oau) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                return ((tr1) create((edu) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                return ((tr1) create((s5x) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                return ((tr1) create((ct10) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            default:
                return ((tr1) create((ghl) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
        }
    }

    /* JADX WARN: Code duplicated, block: B:118:0x02b5  */
    /* JADX WARN: Code duplicated, block: B:83:0x021f  */
    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        jbu jbuVar;
        ibu ibuVar;
        pau domain;
        m9y m9yVar;
        boolean z = false;
        switch (this.h) {
            case 0:
                sm2 sm2Var = (sm2) this.i;
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                AppsFlyerLib.getInstance().setCustomerUserId(String.valueOf(sm2Var.a));
                return Unit.a;
            case 1:
                zba zbaVar = (zba) this.i;
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                List list = zbaVar.a;
                ArrayList arrayList = new ArrayList(jz4.q(10, list));
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    vba vbaVar = (vba) it.next();
                    vbaVar.getClass();
                    long j = vbaVar.a;
                    long j2 = vbaVar.b;
                    yba ybaVar = vbaVar.c;
                    long j3 = ybaVar.a;
                    String str = ybaVar.b;
                    str.getClass();
                    long j4 = ybaVar.e;
                    si20 si20VarB0 = chj.b0(ybaVar.c);
                    int i = ybaVar.d;
                    String str2 = ybaVar.h;
                    String str3 = ybaVar.i;
                    Iterator it2 = it;
                    String str4 = ybaVar.j;
                    String str5 = ybaVar.k;
                    String str6 = ybaVar.l;
                    Double d = ybaVar.m;
                    Double d2 = ybaVar.n;
                    arrayList.add(new aek(j, j2, new gg20(j3, str, j4, si20VarB0, i, str2, str3, str4, str5, str6, (d == null || d2 == null) ? null : new vie(d.doubleValue(), d2.doubleValue(), (n3l) null), chj.a0(ybaVar.o), chj.T(ybaVar.p))));
                    it = it2;
                }
                return arrayList;
            case 2:
                vo6 vo6Var3 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                return Boolean.valueOf(((IndexedValue) this.i) != null);
            case 3:
                List list2 = (List) this.i;
                vo6 vo6Var4 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                List list3 = list2;
                ArrayList arrayList2 = new ArrayList(jz4.q(10, list3));
                Iterator it3 = list3.iterator();
                while (it3.hasNext()) {
                    arrayList2.add(hj30.V((ze4) it3.next()));
                }
                return arrayList2;
            case 4:
                fh fhVar = (fh) this.i;
                vo6 vo6Var5 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                List<lh> list4 = fhVar.a;
                ArrayList arrayList3 = new ArrayList(jz4.q(10, list4));
                for (lh lhVar : list4) {
                    lhVar.getClass();
                    long j5 = lhVar.a;
                    String str7 = lhVar.b;
                    str7.getClass();
                    String str8 = lhVar.c;
                    String str9 = lhVar.d;
                    String str10 = lhVar.e;
                    boolean z2 = lhVar.f;
                    kh khVar = lhVar.g;
                    arrayList3.add(new ch(j5, str7, str8, str9, str10, z2, new bh(khVar.a, khVar.b)));
                }
                return arrayList3;
            case 5:
                gja gjaVar = (gja) this.i;
                vo6 vo6Var6 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                return gjaVar.a.b();
            case 6:
                jt4 jt4Var = (jt4) this.i;
                vo6 vo6Var7 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                Object objG = nw4.G(jt4Var);
                hzg.W(objG);
                return objG;
            case 7:
                jt4 jt4Var2 = (jt4) this.i;
                vo6 vo6Var8 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                Object objG2 = nw4.G(jt4Var2);
                hzg.W(objG2);
                return objG2;
            case 8:
                bx4 bx4Var = (bx4) this.i;
                vo6 vo6Var9 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                return nw4.D(bx4Var);
            case 9:
                ud3 ud3Var = (ud3) this.i;
                vo6 vo6Var10 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                Object objM649toDomaind1pmJ48 = ud3Var.m649toDomaind1pmJ48();
                hzg.W(objM649toDomaind1pmJ48);
                return objM649toDomaind1pmJ48;
            case 10:
                kig kigVar = (kig) this.i;
                vo6 vo6Var11 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                return Boolean.valueOf(kigVar.b.getSectionType() != znc.Unknown);
            case 11:
                m06 m06Var = (m06) this.i;
                vo6 vo6Var12 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                Object domain2 = n06.toDomain(m06Var);
                hzg.W(domain2);
                return domain2;
            case 12:
                d26 d26Var = (d26) this.i;
                vo6 vo6Var13 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                return Boolean.valueOf(!u56.isConnectionBlocked(d26Var.getConnection()));
            case 13:
                d26 d26Var2 = (d26) this.i;
                vo6 vo6Var14 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                if (u56.isConnectionFollowedByYou(d26Var2.getConnection()) && !u56.isConnectionBlocked(d26Var2.getConnection())) {
                    z = true;
                }
                return Boolean.valueOf(z);
            case 14:
                uz5 uz5Var = (uz5) this.i;
                vo6 vo6Var15 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                return new d26(uz5Var, false);
            case 15:
                f520 f520Var = (f520) this.i;
                vo6 vo6Var16 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                List list5 = f520Var.a;
                ArrayList arrayList4 = new ArrayList();
                Iterator it4 = list5.iterator();
                while (it4.hasNext()) {
                    do6 do6VarX = j62.X((String) it4.next());
                    if (do6VarX != null) {
                        arrayList4.add(do6VarX);
                    }
                }
                return new gj4(arrayList4);
            case 16:
                sg10 sg10Var = (sg10) this.i;
                vo6 vo6Var17 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                return new gjv(sg10Var.a);
            case 17:
                f520 f520Var2 = (f520) this.i;
                vo6 vo6Var18 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                List list6 = f520Var2.a;
                ArrayList arrayList5 = new ArrayList();
                Iterator it5 = list6.iterator();
                while (it5.hasNext()) {
                    do6 do6VarX2 = j62.X((String) it5.next());
                    if (do6VarX2 != null) {
                        arrayList5.add(do6VarX2);
                    }
                }
                return new gj4(arrayList5);
            case 18:
                aia aiaVar = (aia) this.i;
                vo6 vo6Var19 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                long j6 = aiaVar.a;
                String str11 = aiaVar.b;
                String str12 = aiaVar.c;
                str12.getClass();
                return new hh20(j6, str11, str12);
            case 19:
                mek mekVar = (mek) this.i;
                vo6 vo6Var20 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                return Boolean.valueOf(mekVar.d.e);
            case 20:
                gx6 gx6Var = (gx6) this.i;
                vo6 vo6Var21 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                return gx6Var.getB40.PRESENTATION_TYPE_MAP java.lang.String();
            case 21:
                dca dcaVar = (dca) this.i;
                vo6 vo6Var22 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                return dcaVar.c.b();
            case 22:
                ama amaVar = (ama) this.i;
                vo6 vo6Var23 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                return amaVar.a.b();
            case 23:
                q9u q9uVar = (q9u) this.i;
                vo6 vo6Var24 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                return q9uVar;
            case 24:
                b9u b9uVar = (b9u) this.i;
                vo6 vo6Var25 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                x8u x8uVar = b9uVar.b;
                List<a9u> list7 = b9uVar.a;
                ArrayList arrayList6 = new ArrayList(jz4.q(10, list7));
                for (a9u a9uVar : list7) {
                    tov tovVar = a9uVar.a;
                    if (tovVar == null || (domain = tovVar.toDomain()) == null) {
                        domain = pau.Hike;
                    }
                    arrayList6.add(new e8u(domain, a9uVar.b, a9uVar.c.toDomain()));
                }
                vei veiVarB = a.b();
                bp6 bp6VarA = x8uVar.a.a(vv.ReduceElevation);
                if (bp6VarA != null) {
                    veiVarB.add(bp6VarA);
                }
                bp6 bp6VarA2 = x8uVar.c.a(vv.TakeScenicRoute);
                if (bp6VarA2 != null) {
                    veiVarB.add(bp6VarA2);
                }
                bp6 bp6VarA3 = x8uVar.d.a(vv.ShortenRoute);
                if (bp6VarA3 != null) {
                    veiVarB.add(bp6VarA3);
                }
                vei veiVarA = a.a(veiVarB);
                List<String> list8 = x8uVar.e.a;
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                for (String str13 : list8) {
                    str13.getClass();
                    int iHashCode = str13.hashCode();
                    if (iHashCode != -1558907893) {
                        if (iHashCode != -584098725) {
                            if (iHashCode == -393940263 && str13.equals("popular")) {
                                ibuVar = ibu.Popular;
                            } else {
                                ibuVar = null;
                            }
                        } else if (str13.equals("scenicViews")) {
                            ibuVar = ibu.ScenicViews;
                        } else {
                            ibuVar = null;
                        }
                    } else if (str13.equals("fewerCrowds")) {
                        ibuVar = ibu.FewerCrowds;
                    } else {
                        ibuVar = null;
                    }
                    if (ibuVar != null) {
                        linkedHashSet.add(ibuVar);
                    }
                }
                List<String> list9 = x8uVar.f.a;
                LinkedHashSet linkedHashSet2 = new LinkedHashSet();
                for (String str14 : list9) {
                    str14.getClass();
                    hbu hbuVar = str14.equals("more") ? hbu.More : str14.equals("less") ? hbu.Less : null;
                    if (hbuVar != null) {
                        linkedHashSet2.add(hbuVar);
                    }
                }
                List<String> list10 = x8uVar.g.a;
                LinkedHashSet linkedHashSet3 = new LinkedHashSet();
                for (String str15 : list10) {
                    str15.getClass();
                    int iHashCode2 = str15.hashCode();
                    if (iHashCode2 != -1237876985) {
                        if (iHashCode2 != 106440708) {
                            if (iHashCode2 == 1728911401 && str15.equals("natural")) {
                                jbuVar = jbu.Natural;
                            } else {
                                jbuVar = null;
                            }
                        } else if (str15.equals(ggz.PAVED)) {
                            jbuVar = jbu.Paved;
                        } else {
                            jbuVar = null;
                        }
                    } else if (str15.equals("gravel")) {
                        jbuVar = jbu.Gravel;
                    } else {
                        jbuVar = null;
                    }
                    if (jbuVar != null) {
                        linkedHashSet3.add(jbuVar);
                    }
                }
                gbu gbuVar = new gbu(linkedHashSet, linkedHashSet2, linkedHashSet3);
                List<n8u> list11 = b9uVar.c;
                ArrayList arrayList7 = new ArrayList(jz4.q(10, list11));
                for (n8u n8uVar : list11) {
                    uz domain3 = n8uVar.b.toDomain();
                    String str16 = n8uVar.c;
                    str16.getClass();
                    arrayList7.add(new d8u(domain3, str16, n8uVar.d.toDomain(), n8uVar.e.toDomain()));
                }
                return new f8u(arrayList6, veiVarA, arrayList7, gbuVar);
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                oau oauVar = (oau) this.i;
                vo6 vo6Var26 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                return oauVar.a();
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                edu eduVar = (edu) this.i;
                vo6 vo6Var27 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                Double dValueOf = Double.valueOf(100000.0d);
                ddu dduVar = (ddu) CollectionsKt.firstOrNull(eduVar.b);
                List list12 = dduVar != null ? dduVar.a : null;
                if (list12 == null) {
                    list12 = y9a.b;
                }
                List list13 = list12;
                ArrayList arrayList8 = new ArrayList(jz4.q(10, list13));
                Iterator it6 = list13.iterator();
                while (it6.hasNext()) {
                    arrayList8.add(new cci(l3j.D(((qov) it6.next()).a, new guq(iz4.j(fg9.LATITUDE, fg9.LONGITUDE), iz4.j(dValueOf, dValueOf))), false, null));
                }
                nov novVar = eduVar.a;
                vei veiVarB2 = a.b();
                veiVarB2.add(new rq1(vv.ReduceElevation, novVar.a));
                veiVarB2.add(new rq1(vv.TakeScenicRoute, novVar.b));
                veiVarB2.add(new rq1(vv.ShortenRoute, novVar.c));
                tyt tytVar = new tyt(arrayList8, a.a(veiVarB2), y9a.b);
                adu aduVar = eduVar.d;
                if (aduVar != null) {
                    double d3 = aduVar.a;
                    double d4 = aduVar.b;
                    double d5 = aduVar.c;
                    double d6 = aduVar.d;
                    double d7 = aduVar.e;
                    ycu ycuVar = aduVar.f;
                    m9yVar = new m9y(d3, d4, d5, d6, d7, ycuVar != null ? new q1u(ycuVar.a, ycuVar.b) : null);
                } else {
                    m9yVar = null;
                }
                String str17 = dduVar != null ? dduVar.b : null;
                if (!eduVar.c) {
                    str17 = null;
                }
                return new n9y(tytVar, m9yVar, str17 != null ? l3j.D(str17, new guq(a.c(fg9.ELEVATION), a.c(dValueOf))) : null);
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                vo6 vo6Var28 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                return Boolean.valueOf(!(((s5x) this.i) instanceof r1d));
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                ct10 ct10Var = (ct10) this.i;
                vo6 vo6Var29 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                bt10 bt10Var = (bt10) ct10Var.u();
                d dVar = bt10Var.b;
                if (dVar.o()) {
                    k530.l("Default instance must be immutable.");
                    return null;
                }
                bt10Var.c = dVar.r();
                return bt10Var.i();
            default:
                ghl ghlVar = (ghl) this.i;
                vo6 vo6Var30 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                d0r d0rVar = td8.g;
                ghlVar.e(td8.g, "None");
                return Unit.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ tr1(int i, Continuation continuation, byte b) {
        super(i, continuation);
        this.h = b;
    }
}
