package defpackage;

import android.content.Context;
import android.content.res.Resources;
import ch.qos.logback.classic.Level;
import com.qazaqtour.qazaqtour.R;
import java.time.format.DateTimeFormatter;
import java.time.format.FormatStyle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class tki extends bl20 implements xji {
    public final spu c;
    public final skd d;
    public final hw5 e;
    public final sx5 f;
    public final rgg g;
    public final k3l h;
    public final ti00 i;
    public final ybp j;
    public final vhi k;
    public final io6 l;
    public final e6x m;
    public final g1s n;
    public final e6x o;
    public final g1s p;

    public tki(spu spuVar, n030 n030Var, o220 o220Var, s9 s9Var, skd skdVar, hw5 hw5Var, sx5 sx5Var, rgg rggVar, k3l k3lVar, ti00 ti00Var, ybp ybpVar, vhi vhiVar, io6 io6Var) {
        spuVar.getClass();
        o220Var.getClass();
        s9Var.getClass();
        ti00Var.getClass();
        ybpVar.getClass();
        io6Var.getClass();
        this.c = spuVar;
        this.d = skdVar;
        this.e = hw5Var;
        this.f = sx5Var;
        this.g = rggVar;
        this.h = k3lVar;
        this.i = ti00Var;
        this.j = ybpVar;
        this.k = vhiVar;
        this.l = io6Var;
        byte b = 1;
        boolean z = n030Var.k() == vok.Metric;
        y9a y9aVar = y9a.b;
        boolean z2 = C6() instanceof bki;
        aaa aaaVar = aaa.b;
        aaaVar.getClass();
        e6x e6xVarO = al6.O(new eli(y9aVar, y9aVar, y9aVar, y9aVar, aaaVar, z, z2, null));
        this.m = e6xVarO;
        this.n = oo3.s(e6xVarO);
        Continuation continuation = null;
        e6x e6xVarO2 = al6.O(null);
        this.o = e6xVarO2;
        this.p = oo3.s(e6xVarO2);
        uq50.O(new ced(new ucb(j740.v(new ku5(e6xVarO, (byte) 25)), this, (byte) 27), new tzf((Object) this, continuation, (byte) 12), (byte) 2), a930.G(this));
        ws10 ws10Var = s9Var.a.k;
        ws10Var.getClass();
        uq50.O(new nfd(new ku5(e6xVarO, (byte) 26), ((p320) o220Var).d(ws10Var.p()), new d90(this, continuation, (byte) 10)), a930.G(this));
        mr4 mr4VarG = a930.G(this);
        e6x e6xVar = rggVar.k;
        o220 o220Var2 = rggVar.g;
        ws10 ws10Var2 = rggVar.c.a.k;
        ws10Var2.getClass();
        uq50.O(new nfd(e6xVar, ((p320) o220Var2).d(ws10Var2.p()), new fd((Object) rggVar, continuation, (byte) 20)), mr4VarG);
        oh4 oh4VarC = ued.c(j740.v(new ku5(e6xVar, (byte) 24)), new k1g(continuation, rggVar, b));
        aaa aaaVar2 = aaa.b;
        aaaVar2.getClass();
        uq50.O(new ced(new qm(aaaVar2, oh4VarC, new pgg(3, null), (byte) 5), new qgg(rggVar, null), (byte) 2), mr4VarG);
        uq50.O(new ced(ut3.g0(new ku5(e6xVar, (byte) 22), j740.v(new ku5(e6xVar, (byte) 23)), rggVar.i.a(ggc.ShowAllActivityPolylines), new ph7(rggVar, continuation, b)), new tzf((Object) rggVar, continuation, (byte) 3), (byte) 2), mr4VarG);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    public final Object B6(dki dkiVar, List list, yk6 yk6Var) {
        mki mkiVar;
        if (yk6Var instanceof mki) {
            mkiVar = (mki) yk6Var;
            int i = mkiVar.j;
            if ((i & Level.ALL_INT) != 0) {
                mkiVar.j = i - Level.ALL_INT;
            } else {
                mkiVar = new mki(this, yk6Var);
            }
        } else {
            mkiVar = new mki(this, yk6Var);
        }
        Object objK0 = mkiVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = mkiVar.j;
        Object[] objArr = 0;
        if (i2 == 0) {
            hzg.W(objK0);
            List list2 = list;
            ArrayList arrayList = new ArrayList(jz4.q(10, list2));
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                arrayList.add(((t60) it.next()).g.b);
            }
            if (!arrayList.isEmpty() || !(dkiVar instanceof yji)) {
                return arrayList;
            }
            long j = ((yji) dkiVar).b;
            mkiVar.j = 1;
            vhi vhiVar = this.k;
            objK0 = ln1.K0((io6) vhiVar.f, new b22(vhiVar, j, objArr == true ? 1 : 0, (byte) 0), mkiVar);
            if (objK0 == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(objK0);
        }
        rie rieVar = (rie) objK0;
        List listA = rieVar != null ? rieVar.a() : null;
        return listA == null ? y9a.b : listA;
    }

    public final dki C6() {
        spu spuVar = this.c;
        spuVar.getClass();
        return (dki) spuVar.b.h("ListMapViewComposeFragment.LoadConfig");
    }

    /* JADX WARN: Code duplicated, block: B:104:0x028a  */
    /* JADX WARN: Code duplicated, block: B:105:0x028d  */
    /* JADX WARN: Code duplicated, block: B:109:0x02cb A[LOOP:1: B:22:0x008c->B:109:0x02cb, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:133:0x02b8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:134:0x0168 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:137:0x0156 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:146:0x01ae A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:149:0x019c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:151:0x0287 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:55:0x012f  */
    /* JADX WARN: Code duplicated, block: B:56:0x0132  */
    /* JADX WARN: Code duplicated, block: B:60:0x0142  */
    /* JADX WARN: Code duplicated, block: B:64:0x015c  */
    /* JADX WARN: Code duplicated, block: B:70:0x017b  */
    /* JADX WARN: Code duplicated, block: B:79:0x01a2  */
    /* JADX WARN: Code duplicated, block: B:84:0x01ba  */
    /* JADX WARN: Code duplicated, block: B:86:0x01f8  */
    /* JADX WARN: Code duplicated, block: B:88:0x01fe  */
    /* JADX WARN: Code duplicated, block: B:89:0x0205  */
    /* JADX WARN: Code duplicated, block: B:91:0x0248  */
    /* JADX WARN: Code duplicated, block: B:92:0x024b  */
    /* JADX WARN: Code duplicated, block: B:95:0x0253  */
    /* JADX WARN: Code duplicated, block: B:99:0x0275  */
    public final void D6(yki ykiVar) {
        e6x e6xVar;
        Object value;
        y9a y9aVar;
        e6x e6xVar2;
        Object value2;
        Object value3;
        Object next;
        String str;
        zi ziVar;
        pm9 pm9Var;
        b40 b40Var;
        String strJ;
        cck mapSummaryStats;
        long remoteId;
        ArrayList arrayList;
        Iterator<T> it;
        ArrayList arrayList2;
        Iterator it2;
        oeg oegVar;
        String str2;
        String str3;
        String name;
        apy apyVar;
        apy apyVar2;
        apy apyVar3;
        apy apyVar4;
        Iterator it3;
        Object next2;
        boolean z;
        String localPath;
        String localPath2;
        pd00 trailPhoto;
        Double elevationGain;
        cc10 cc10Var;
        String strC;
        Double distanceTotal;
        Continuation continuation = null;
        if (ykiVar.equals(wki.a)) {
            ln1.f0(a930.G(this), null, null, new zz0((Object) this, continuation, (byte) 5), 3);
            return;
        }
        if (ykiVar instanceof xki) {
            ln1.f0(a930.G(this), null, null, new lv8(this, ((xki) ykiVar).a, continuation, (byte) 4), 3);
            return;
        }
        boolean z2 = ykiVar instanceof uki;
        rgg rggVar = this.g;
        if (!z2) {
            if (!ykiVar.equals(vki.a)) {
                k530.a();
                return;
            }
            do {
                e6xVar = this.m;
                value = e6xVar.getValue();
                y9aVar = y9a.b;
            } while (!e6xVar.k(value, eli.a((eli) value, null, null, null, y9aVar, null, null, 247)));
            e6x e6xVar3 = rggVar.k;
            fj fjVar = ((zi) e6xVar3.getValue()).c;
            if (fjVar != null) {
                long j = fjVar.a;
                LinkedHashMap linkedHashMapN = sjk.n(((zi) e6xVar3.getValue()).e);
                pm9 pm9Var2 = (pm9) linkedHashMapN.get(Long.valueOf(j));
                if (pm9Var2 != null) {
                    Long lValueOf = Long.valueOf(j);
                    vn9 vn9Var = pm9Var2.b;
                    vn9Var.getClass();
                    linkedHashMapN.put(lValueOf, new pm9(un9.a, vn9Var));
                    do {
                        value3 = e6xVar3.getValue();
                    } while (!e6xVar3.k(value3, zi.a((zi) value3, null, null, null, null, linkedHashMapN, null, 43)));
                }
            }
            jki jkiVar = new jki(new puq(isg.c0(y9aVar), false, null, null, 14));
            do {
                e6xVar2 = this.o;
                value2 = e6xVar2.getValue();
            } while (!e6xVar2.k(value2, jkiVar));
            return;
        }
        long j2 = ((uki) ykiVar).a;
        xef xefVar = new xef(1, this, tki.class, "updateEvent", "updateEvent(Lcom/qazaqtour/qazaqtour/ui/contentlist/listmapview/ListMapViewComposeUiEvent;)V", 0, (byte) 24);
        e6x e6xVar4 = rggVar.k;
        zi ziVar2 = (zi) e6xVar4.getValue();
        Iterator it4 = ziVar2.b.b.iterator();
        do {
            if (!it4.hasNext()) {
                next = null;
                break;
            }
            next = it4.next();
        } while (((b40) next).getRemoteId() != j2);
        b40 b40Var2 = (b40) next;
        if (b40Var2 == null) {
            tfj.b(rggVar.d, "ListMapUserActivityDelegate", d6e.i(j2, "Map was not found for id:"), null, 12);
            return;
        }
        tfg tfgVarB = z0v.B(b40Var2);
        pm9 pm9Var3 = (pm9) ziVar2.e.get(Long.valueOf(b40Var2.getRemoteId()));
        while (true) {
            Object value4 = e6xVar4.getValue();
            zi ziVar3 = (zi) value4;
            lng lngVar = rggVar.e;
            tfg tfgVar = ziVar2.d;
            pm9 pm9Var4 = pm9Var3 == null ? pm9.c : pm9Var3;
            Context context = (Context) lngVar.c;
            pm9Var4.getClass();
            boolean z3 = ((n030) lngVar.d).k() == vok.Metric;
            String createdAt = b40Var2.getMetadata().getCreatedAt();
            if (createdAt == null || (str = DateTimeFormatter.ofLocalizedDate(FormatStyle.LONG).format(mri.L(createdAt, b40Var2.getMetadata().getTimezone()))) == null) {
                str = "";
            }
            String string = context.getString(R.string.label_nodata);
            string.getClass();
            cck mapSummaryStats2 = b40Var2.getMapSummaryStats();
            ggg gggVar = ggg.a;
            q3l q3lVar = q3l.a;
            if (mapSummaryStats2 == null || (distanceTotal = mapSummaryStats2.getDistanceTotal()) == null) {
                ziVar = ziVar2;
                pm9Var = pm9Var3;
                b40Var = b40Var2;
            } else {
                ziVar = ziVar2;
                pm9Var = pm9Var3;
                double dDoubleValue = distanceTotal.doubleValue();
                cc10 cc10Var2 = z3 ? q3lVar : gggVar;
                b40Var = b40Var2;
                Resources resources = context.getResources();
                resources.getClass();
                strJ = cc10Var2.j(resources, dDoubleValue);
                if (strJ == null) {
                }
                mapSummaryStats = b40Var.getMapSummaryStats();
                if (mapSummaryStats != null && (elevationGain = mapSummaryStats.getElevationGain()) != null) {
                    double dDoubleValue2 = elevationGain.doubleValue();
                    if (z3) {
                        cc10Var = q3lVar;
                    } else {
                        cc10Var = gggVar;
                    }
                    Resources resources2 = context.getResources();
                    resources2.getClass();
                    strC = cc10Var.c(resources2, dDoubleValue2);
                    if (strC != null) {
                        string = strC;
                    }
                }
                remoteId = b40Var.getRemoteId();
                List<a8k> mapPhotos = b40Var.getMapPhotos();
                arrayList = new ArrayList();
                it = mapPhotos.iterator();
                while (it.hasNext()) {
                    trailPhoto = ((a8k) it.next()).getTrailPhoto();
                    if (trailPhoto != null) {
                        arrayList.add(trailPhoto);
                    }
                }
                ArrayList arrayList3 = new ArrayList();
                for (Object obj : arrayList) {
                    localPath2 = ((pd00) obj).getLocalPath();
                    if (localPath2 == null && localPath2.length() != 0) {
                        arrayList3.add(obj);
                    }
                }
                arrayList2 = new ArrayList();
                it2 = arrayList3.iterator();
                while (it2.hasNext()) {
                    localPath = ((pd00) it2.next()).getLocalPath();
                    if (localPath != null) {
                        arrayList2.add(localPath);
                    }
                }
                if (b40Var.getPhotoCount() > 0) {
                    ri1.a.getClass();
                    oegVar = new oeg(ri1.a(context), d6e.j(b40Var.getRemoteId(), "maps/", "/photos/0"), beg.c, tdg.b, z7v.a("VSVyEmxVWhNSCAQKbj1aG3k0ZlRQJWEbbzV0EX85XAs="), false, null, false, false, null, null, null, null, null, null, 65504);
                } else {
                    if (arrayList2.isEmpty()) {
                        ri1.a.getClass();
                        oegVar = new oeg(ri1.a(context), d6e.j(b40Var.getRemoteId(), "v4/maps/", "/static_map"), new ydg(250, 250), udg.b, z7v.a("VSVyEmxVWhNSCAQKbj1aG3k0ZlRQJWEbbzV0EX85XAs="), false, null, false, false, null, null, null, null, null, null, 65504);
                    } else {
                        str2 = (String) CollectionsKt.firstOrNull(arrayList2);
                    }
                    if (str2 == null) {
                        str3 = "";
                    } else {
                        str3 = str2;
                    }
                    name = b40Var.getName();
                    if (name == null) {
                        name = "";
                    }
                    apyVar = new apy(name);
                    apyVar2 = new apy(str);
                    apyVar3 = new apy(strJ);
                    apyVar4 = new apy(string);
                    it3 = tfgVar.b.iterator();
                    do {
                        if (it3.hasNext()) {
                            next2 = null;
                            break;
                        }
                        next2 = it3.next();
                    } while (((r30) next2).a != b40Var.getRemoteId());
                    if (next2 != null) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (e6xVar4.k(value4, zi.a(ziVar3, null, null, new fj(remoteId, str3, apyVar, apyVar2, apyVar3, apyVar4, new f4l(pm9Var4, z)), null, null, null, 59))) {
                        xefVar.invoke(new jki(new puq(tfgVarB, false, null, null, 14)));
                        return;
                    } else {
                        ziVar2 = ziVar;
                        pm9Var3 = pm9Var;
                        b40Var2 = b40Var;
                    }
                }
                str2 = oegVar.p;
                if (str2 == null) {
                    str3 = "";
                } else {
                    str3 = str2;
                }
                name = b40Var.getName();
                if (name == null) {
                    name = "";
                }
                apyVar = new apy(name);
                apyVar2 = new apy(str);
                apyVar3 = new apy(strJ);
                apyVar4 = new apy(string);
                it3 = tfgVar.b.iterator();
                do {
                    if (it3.hasNext()) {
                        next2 = null;
                        break;
                    }
                    next2 = it3.next();
                } while (((r30) next2).a != b40Var.getRemoteId());
                if (next2 != null) {
                    z = true;
                } else {
                    z = false;
                }
                if (e6xVar4.k(value4, zi.a(ziVar3, null, null, new fj(remoteId, str3, apyVar, apyVar2, apyVar3, apyVar4, new f4l(pm9Var4, z)), null, null, null, 59))) {
                    xefVar.invoke(new jki(new puq(tfgVarB, false, null, null, 14)));
                    return;
                } else {
                    ziVar2 = ziVar;
                    pm9Var3 = pm9Var;
                    b40Var2 = b40Var;
                }
            }
            strJ = string;
            mapSummaryStats = b40Var.getMapSummaryStats();
            if (mapSummaryStats != null) {
                double dDoubleValue3 = elevationGain.doubleValue();
                if (z3) {
                    cc10Var = q3lVar;
                } else {
                    cc10Var = gggVar;
                }
                Resources resources3 = context.getResources();
                resources3.getClass();
                strC = cc10Var.c(resources3, dDoubleValue3);
                if (strC != null) {
                    string = strC;
                }
            }
            remoteId = b40Var.getRemoteId();
            List<a8k> mapPhotos2 = b40Var.getMapPhotos();
            arrayList = new ArrayList();
            it = mapPhotos2.iterator();
            while (it.hasNext()) {
                trailPhoto = ((a8k) it.next()).getTrailPhoto();
                if (trailPhoto != null) {
                    arrayList.add(trailPhoto);
                }
            }
            ArrayList arrayList4 = new ArrayList();
            while (r4.hasNext()) {
                localPath2 = ((pd00) obj).getLocalPath();
                if (localPath2 == null) {
                }
            }
            arrayList2 = new ArrayList();
            it2 = arrayList4.iterator();
            while (it2.hasNext()) {
                localPath = ((pd00) it2.next()).getLocalPath();
                if (localPath != null) {
                    arrayList2.add(localPath);
                }
            }
            if (b40Var.getPhotoCount() > 0) {
                ri1.a.getClass();
                oegVar = new oeg(ri1.a(context), d6e.j(b40Var.getRemoteId(), "maps/", "/photos/0"), beg.c, tdg.b, z7v.a("VSVyEmxVWhNSCAQKbj1aG3k0ZlRQJWEbbzV0EX85XAs="), false, null, false, false, null, null, null, null, null, null, 65504);
            } else {
                if (arrayList2.isEmpty()) {
                    str2 = (String) CollectionsKt.firstOrNull(arrayList2);
                } else {
                    ri1.a.getClass();
                    oegVar = new oeg(ri1.a(context), d6e.j(b40Var.getRemoteId(), "v4/maps/", "/static_map"), new ydg(250, 250), udg.b, z7v.a("VSVyEmxVWhNSCAQKbj1aG3k0ZlRQJWEbbzV0EX85XAs="), false, null, false, false, null, null, null, null, null, null, 65504);
                }
                if (str2 == null) {
                    str3 = "";
                } else {
                    str3 = str2;
                }
                name = b40Var.getName();
                if (name == null) {
                    name = "";
                }
                apyVar = new apy(name);
                apyVar2 = new apy(str);
                apyVar3 = new apy(strJ);
                apyVar4 = new apy(string);
                it3 = tfgVar.b.iterator();
                do {
                    if (it3.hasNext()) {
                        next2 = null;
                        break;
                    }
                    next2 = it3.next();
                } while (((r30) next2).a != b40Var.getRemoteId());
                if (next2 != null) {
                    z = true;
                } else {
                    z = false;
                }
                if (e6xVar4.k(value4, zi.a(ziVar3, null, null, new fj(remoteId, str3, apyVar, apyVar2, apyVar3, apyVar4, new f4l(pm9Var4, z)), null, null, null, 59))) {
                    xefVar.invoke(new jki(new puq(tfgVarB, false, null, null, 14)));
                    return;
                } else {
                    ziVar2 = ziVar;
                    pm9Var3 = pm9Var;
                    b40Var2 = b40Var;
                }
            }
            str2 = oegVar.p;
            if (str2 == null) {
                str3 = "";
            } else {
                str3 = str2;
            }
            name = b40Var.getName();
            if (name == null) {
                name = "";
            }
            apyVar = new apy(name);
            apyVar2 = new apy(str);
            apyVar3 = new apy(strJ);
            apyVar4 = new apy(string);
            it3 = tfgVar.b.iterator();
            do {
                if (it3.hasNext()) {
                    next2 = null;
                    break;
                }
                next2 = it3.next();
            } while (((r30) next2).a != b40Var.getRemoteId());
            if (next2 != null) {
                z = true;
            } else {
                z = false;
            }
            if (e6xVar4.k(value4, zi.a(ziVar3, null, null, new fj(remoteId, str3, apyVar, apyVar2, apyVar3, apyVar4, new f4l(pm9Var4, z)), null, null, null, 59))) {
                xefVar.invoke(new jki(new puq(tfgVarB, false, null, null, 14)));
                return;
            } else {
                ziVar2 = ziVar;
                pm9Var3 = pm9Var;
                b40Var2 = b40Var;
            }
        }
    }

    @Override // defpackage.xji
    public final b40 O(long j) {
        return this.g.O(j);
    }

    @Override // defpackage.xji
    public final void d5(long j, to6 to6Var) {
        to6Var.getClass();
        this.g.d5(j, to6Var);
    }
}
