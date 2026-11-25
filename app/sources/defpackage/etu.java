package defpackage;

import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.List;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class etu implements Function2 {
    public final /* synthetic */ byte b;

    public /* synthetic */ etu(byte b) {
        this.b = b;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) throws IllegalAccessException, InvocationTargetException {
        tg1 tg1Var;
        Object objA;
        switch (this.b) {
            case 0:
                return Integer.valueOf(((uhy) obj2).a);
            case 1:
                return Integer.valueOf(((yjy) obj2).a);
            case 2:
                return Integer.valueOf(((y5g) obj2).a);
            case 3:
                return Integer.valueOf(((crd) obj2).a);
            case 4:
                return Integer.valueOf(((drd) obj2).a);
            case 5:
                qoy qoyVar = (qoy) obj2;
                return qoyVar != null ? qoy.a(qoyVar.a, qoy.c) : false ? Boolean.FALSE : iz4.f(Float.valueOf(qoy.c(qoyVar.a)), itu.a(new soy(qoy.b(qoyVar.a)), itu.y, (dju) obj));
            case 6:
                gdi gdiVar = (gdi) obj2;
                return iz4.f(gdiVar.c(), itu.a(gdiVar.b(), itu.j, (dju) obj));
            case 7:
                long j = ((soy) obj2).a;
                if (soy.a(j, 8589934592L)) {
                    return 0;
                }
                if (soy.a(j, 4294967296L)) {
                    return 1;
                }
                return Boolean.FALSE;
            case 8:
                z1o z1oVar = (z1o) obj2;
                return z1oVar != null ? z1o.d(z1oVar.a, 9205357640488583168L) : false ? Boolean.FALSE : iz4.f(Float.valueOf(Float.intBitsToFloat((int) (z1oVar.a >> 32))), Float.valueOf(Float.intBitsToFloat((int) (z1oVar.a & 4294967295L))));
            case 9:
                dju djuVar = (dju) obj;
                uf1 uf1Var = (uf1) obj2;
                Object obj3 = uf1Var.a;
                if (obj3 instanceof n2p) {
                    tg1Var = tg1.Paragraph;
                } else if (obj3 instanceof nvw) {
                    tg1Var = tg1.Span;
                } else if (obj3 instanceof ze20) {
                    tg1Var = tg1.VerbatimTts;
                } else if (obj3 instanceof aq10) {
                    tg1Var = tg1.Url;
                } else if (obj3 instanceof hdi) {
                    tg1Var = tg1.Link;
                } else if (obj3 instanceof gdi) {
                    tg1Var = tg1.Clickable;
                } else {
                    if (!(obj3 instanceof zcx)) {
                        lr6.p();
                        return null;
                    }
                    tg1Var = tg1.String;
                }
                switch (htu.a[tg1Var.ordinal()]) {
                    case 1:
                        obj3.getClass();
                        objA = itu.a((n2p) obj3, itu.h, djuVar);
                        break;
                    case 2:
                        obj3.getClass();
                        objA = itu.a((nvw) obj3, itu.i, djuVar);
                        break;
                    case 3:
                        obj3.getClass();
                        objA = itu.a((ze20) obj3, itu.d, djuVar);
                        break;
                    case 4:
                        obj3.getClass();
                        objA = itu.a((aq10) obj3, itu.e, djuVar);
                        break;
                    case 5:
                        obj3.getClass();
                        objA = itu.a((hdi) obj3, itu.f, djuVar);
                        break;
                    case 6:
                        obj3.getClass();
                        objA = itu.a((gdi) obj3, itu.g, djuVar);
                        break;
                    case 7:
                        obj3.getClass();
                        objA = ((zcx) obj3).b();
                        break;
                    default:
                        k530.a();
                        return null;
                }
                return iz4.f(tg1Var, objA, Integer.valueOf(uf1Var.b), Integer.valueOf(uf1Var.c), uf1Var.d);
            case 10:
                dju djuVar2 = (dju) obj;
                List list = ((w7j) obj2).b;
                ArrayList arrayList = new ArrayList(list.size());
                int size = list.size();
                for (int i = 0; i < size; i++) {
                    arrayList.add(itu.a((u7j) list.get(i), itu.B, djuVar2));
                }
                return arrayList;
            case 11:
                return ((u7j) obj2).a.toLanguageTag();
            case 12:
                dju djuVar3 = (dju) obj;
                tbi tbiVar = (tbi) obj2;
                return iz4.f(itu.a(new qbi(tbiVar.a), itu.D, djuVar3), itu.a(new sbi(tbiVar.b), itu.E, djuVar3), itu.a(rbi.a(tbiVar.c), itu.F, djuVar3));
            case 13:
                return Float.valueOf(((qbi) obj2).a);
            case 14:
                return Integer.valueOf(((sbi) obj2).a);
            case 15:
                return Integer.valueOf(((rbi) obj2).e());
            case 16:
                return ((ze20) obj2).a();
            case 17:
                dju djuVar4 = (dju) obj;
                n2p n2pVar = (n2p) obj2;
                Object objA2 = itu.a(new uhy(n2pVar.a), itu.s, djuVar4);
                Object objA3 = itu.a(new yjy(n2pVar.b), itu.t, djuVar4);
                Object objA4 = itu.a(new qoy(n2pVar.c), itu.x, djuVar4);
                yly ylyVar = n2pVar.d;
                yly ylyVar2 = yly.c;
                Object objA5 = itu.a(ylyVar, itu.m, djuVar4);
                Object objA6 = itu.a(n2pVar.e, ml6.e, djuVar4);
                tbi tbiVar2 = n2pVar.f;
                tbi tbiVar3 = tbi.d;
                return iz4.f(objA2, objA3, objA4, objA5, objA6, itu.a(tbiVar2, itu.C, djuVar4), itu.a(new r9i(n2pVar.g), ml6.g, djuVar4), itu.a(new y5g(n2pVar.h), itu.u, djuVar4), itu.a(n2pVar.i, ml6.h, djuVar4));
            case 18:
                return ((aq10) obj2).a();
            case 19:
                dju djuVar5 = (dju) obj;
                nvw nvwVar = (nvw) obj2;
                vz4 vz4Var = new vz4(nvwVar.a.e());
                gtu gtuVar = itu.r;
                Object objA7 = itu.a(vz4Var, gtuVar, djuVar5);
                qoy qoyVar2 = new qoy(nvwVar.b);
                gtu gtuVar2 = itu.x;
                Object objA8 = itu.a(qoyVar2, gtuVar2, djuVar5);
                grd grdVar = nvwVar.c;
                grd grdVar2 = grd.c;
                Object objA9 = itu.a(grdVar, itu.n, djuVar5);
                Object objA10 = itu.a(nvwVar.d, itu.v, djuVar5);
                Object objA11 = itu.a(nvwVar.e, itu.w, djuVar5);
                String str = nvwVar.g;
                Object objA12 = itu.a(new qoy(nvwVar.h), gtuVar2, djuVar5);
                Object objA13 = itu.a(nvwVar.i, itu.o, djuVar5);
                Object objA14 = itu.a(nvwVar.j, itu.l, djuVar5);
                w7j w7jVar = nvwVar.k;
                w7j w7jVar2 = w7j.d;
                Object objA15 = itu.a(w7jVar, itu.A, djuVar5);
                Object objA16 = itu.a(new vz4(nvwVar.l), gtuVar, djuVar5);
                Object objA17 = itu.a(nvwVar.m, itu.k, djuVar5);
                fwv fwvVar = nvwVar.n;
                fwv fwvVar2 = fwv.d;
                return iz4.f(objA7, objA8, objA9, objA10, objA11, -1, str, objA12, objA13, objA14, objA15, objA16, objA17, itu.a(fwvVar, itu.q, djuVar5));
            case 20:
                dju djuVar6 = (dju) obj;
                jny jnyVar = (jny) obj2;
                nvw nvwVarD = jnyVar.d();
                fzq fzqVar = itu.i;
                return iz4.f(itu.a(nvwVarD, fzqVar, djuVar6), itu.a(jnyVar.a(), fzqVar, djuVar6), itu.a(jnyVar.b(), fzqVar, djuVar6), itu.a(jnyVar.c(), fzqVar, djuVar6));
            case 21:
                return Integer.valueOf(((zyu) obj2).g());
            case 22:
                ceh cehVar = (ceh) obj;
                List list2 = (List) obj2;
                cehVar.getClass();
                list2.getClass();
                ArrayList arrayListL0 = jq6.l0(env.a, list2, true);
                arrayListL0.getClass();
                return jq6.Q(cehVar, arrayListL0, new xp8(list2, (byte) 1));
            case 23:
                ceh cehVar2 = (ceh) obj;
                List list3 = (List) obj2;
                cehVar2.getClass();
                list3.getClass();
                ArrayList arrayListL1 = jq6.l0(env.a, list3, true);
                arrayListL1.getClass();
                egh eghVarQ = jq6.Q(cehVar2, arrayListL1, new xp8(list3, (byte) 2));
                if (eghVarQ != null) {
                    return cn3.V(eghVarQ);
                }
                return null;
            case 24:
                ((Float) obj).getClass();
                ((Float) obj2).getClass();
                return Float.valueOf(0.0f);
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                fly flyVar = (fly) obj2;
                return iz4.j(Float.valueOf(flyVar.a()), Boolean.valueOf(((lbo) ((nqw) flyVar.f).getValue()) == lbo.Vertical));
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                dju djuVar7 = (dju) obj;
                vly vlyVar = (vly) obj2;
                return iz4.f(itu.a(vlyVar.a, itu.a, djuVar7), itu.a(new tny(vlyVar.b), itu.p, djuVar7));
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                CoroutineContext.Element element = (CoroutineContext.Element) obj2;
                if (!(element instanceof cry)) {
                    return obj;
                }
                Integer num = obj instanceof Integer ? (Integer) obj : null;
                int iIntValue = num != null ? num.intValue() : 1;
                return iIntValue == 0 ? element : Integer.valueOf(iIntValue + 1);
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                cry cryVar = (cry) obj;
                CoroutineContext.Element element2 = (CoroutineContext.Element) obj2;
                if (cryVar != null) {
                    return cryVar;
                }
                if (element2 instanceof cry) {
                    return (cry) element2;
                }
                return null;
            default:
                Ctry ctry = (Ctry) obj;
                CoroutineContext.Element element3 = (CoroutineContext.Element) obj2;
                if (element3 instanceof cry) {
                    cry cryVar2 = (cry) element3;
                    CoroutineContext coroutineContext = ctry.a;
                    ctry.a(cryVar2, cryVar2.z());
                }
                return ctry;
        }
    }
}
