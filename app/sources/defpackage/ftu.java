package defpackage;

import android.content.res.Resources;
import com.alltrails.alltrails.StartActivity;
import io.ktor.http.LinkHeader;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ftu implements Function1 {
    public final /* synthetic */ byte b;

    public /* synthetic */ ftu(byte b) {
        this.b = b;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) throws Exception {
        byte b = 2;
        switch (this.b) {
            case 0:
                obj.getClass();
                return new sbi(((Integer) obj).intValue());
            case 1:
                uf1 uf1Var = null;
                obj.getClass();
                List list = (List) obj;
                Object obj2 = list.get(0);
                tg1 tg1Var = obj2 != null ? (tg1) obj2 : null;
                tg1Var.getClass();
                Object obj3 = list.get(2);
                Integer num = obj3 != null ? (Integer) obj3 : null;
                num.getClass();
                int iIntValue = num.intValue();
                Object obj4 = list.get(3);
                Integer num2 = obj4 != null ? (Integer) obj4 : null;
                num2.getClass();
                int iIntValue2 = num2.intValue();
                Object obj5 = list.get(4);
                String str = obj5 != null ? (String) obj5 : null;
                str.getClass();
                switch (htu.a[tg1Var.ordinal()]) {
                    case 1:
                        Object obj6 = list.get(1);
                        n2p n2pVar = (Intrinsics.f(obj6, Boolean.FALSE) || obj6 == null) ? null : (n2p) ((Function1) itu.h.d).invoke(obj6);
                        n2pVar.getClass();
                        uf1Var = new uf1(iIntValue, iIntValue2, n2pVar, str);
                        break;
                    case 2:
                        Object obj7 = list.get(1);
                        nvw nvwVar = (Intrinsics.f(obj7, Boolean.FALSE) || obj7 == null) ? null : (nvw) ((Function1) itu.i.d).invoke(obj7);
                        nvwVar.getClass();
                        uf1Var = new uf1(iIntValue, iIntValue2, nvwVar, str);
                        break;
                    case 3:
                        Object obj8 = list.get(1);
                        ze20 ze20Var = (Intrinsics.f(obj8, Boolean.FALSE) || obj8 == null) ? null : (ze20) ((Function1) itu.d.d).invoke(obj8);
                        ze20Var.getClass();
                        uf1Var = new uf1(iIntValue, iIntValue2, ze20Var, str);
                        break;
                    case 4:
                        Object obj9 = list.get(1);
                        aq10 aq10Var = (Intrinsics.f(obj9, Boolean.FALSE) || obj9 == null) ? null : (aq10) ((Function1) itu.e.d).invoke(obj9);
                        aq10Var.getClass();
                        uf1Var = new uf1(iIntValue, iIntValue2, aq10Var, str);
                        break;
                    case 5:
                        Object obj10 = list.get(1);
                        hdi hdiVar = (Intrinsics.f(obj10, Boolean.FALSE) || obj10 == null) ? null : (hdi) ((Function1) itu.f.d).invoke(obj10);
                        hdiVar.getClass();
                        uf1Var = new uf1(iIntValue, iIntValue2, hdiVar, str);
                        break;
                    case 6:
                        Object obj11 = list.get(1);
                        gdi gdiVar = (Intrinsics.f(obj11, Boolean.FALSE) || obj11 == null) ? null : (gdi) ((Function1) itu.g.d).invoke(obj11);
                        gdiVar.getClass();
                        uf1Var = new uf1(iIntValue, iIntValue2, gdiVar, str);
                        break;
                    case 7:
                        Object obj12 = list.get(1);
                        String str2 = obj12 != null ? (String) obj12 : null;
                        str2.getClass();
                        uf1Var = new uf1(iIntValue, iIntValue2, zcx.a(str2), str);
                        break;
                    default:
                        k530.a();
                        break;
                }
                return uf1Var;
            case 2:
                obj.getClass();
                return rbi.a(((Integer) obj).intValue());
            case 3:
                String str3 = obj != null ? (String) obj : null;
                str3.getClass();
                return new ze20(str3);
            case 4:
                String str4 = obj != null ? (String) obj : null;
                str4.getClass();
                return new aq10(str4);
            case 5:
                obj.getClass();
                List list2 = (List) obj;
                Object obj13 = list2.get(0);
                gtu gtuVar = itu.s;
                Boolean bool = Boolean.FALSE;
                Intrinsics.f(obj13, bool);
                uhy uhyVar = obj13 != null ? (uhy) gtuVar.d(obj13) : null;
                uhyVar.getClass();
                int i = uhyVar.a;
                Object obj14 = list2.get(1);
                gtu gtuVar2 = itu.t;
                Intrinsics.f(obj14, bool);
                yjy yjyVar = obj14 != null ? (yjy) gtuVar2.d(obj14) : null;
                yjyVar.getClass();
                int i2 = yjyVar.a;
                Object obj15 = list2.get(2);
                soy[] soyVarArr = qoy.b;
                gtu gtuVar3 = itu.x;
                Intrinsics.f(obj15, bool);
                qoy qoyVar = obj15 != null ? (qoy) gtuVar3.d(obj15) : null;
                qoyVar.getClass();
                long j = qoyVar.a;
                Object obj16 = list2.get(3);
                yly ylyVar = yly.c;
                yly ylyVar2 = (Intrinsics.f(obj16, bool) || obj16 == null) ? null : (yly) ((Function1) itu.m.d).invoke(obj16);
                Object obj17 = list2.get(4);
                kfq kfqVar = (Intrinsics.f(obj17, bool) || obj17 == null) ? null : (kfq) ((Function1) ml6.e.d).invoke(obj17);
                Object obj18 = list2.get(5);
                tbi tbiVar = tbi.d;
                tbi tbiVar2 = (Intrinsics.f(obj18, bool) || obj18 == null) ? null : (tbi) ((Function1) itu.C.d).invoke(obj18);
                Object obj19 = list2.get(6);
                r9i r9iVar = (Intrinsics.f(obj19, bool) || obj19 == null) ? null : (r9i) ((Function1) ml6.g.d).invoke(obj19);
                r9iVar.getClass();
                int i3 = r9iVar.a;
                Object obj20 = list2.get(7);
                gtu gtuVar4 = itu.u;
                Intrinsics.f(obj20, bool);
                y5g y5gVar = obj20 != null ? (y5g) gtuVar4.d(obj20) : null;
                y5gVar.getClass();
                int i4 = y5gVar.a;
                Object obj21 = list2.get(8);
                return new n2p(i, i2, j, ylyVar2, kfqVar, tbiVar2, i3, i4, (Intrinsics.f(obj21, bool) || obj21 == null) ? null : (nny) ((Function1) ml6.h.d).invoke(obj21));
            case 6:
                obj.getClass();
                List list3 = (List) obj;
                Object obj22 = list3.get(0);
                int i5 = vz4.k;
                gtu gtuVar5 = itu.r;
                Boolean bool2 = Boolean.FALSE;
                Intrinsics.f(obj22, bool2);
                vz4 vz4Var = obj22 != null ? (vz4) gtuVar5.d(obj22) : null;
                vz4Var.getClass();
                long j2 = vz4Var.a;
                Object obj23 = list3.get(1);
                soy[] soyVarArr2 = qoy.b;
                gtu gtuVar6 = itu.x;
                Intrinsics.f(obj23, bool2);
                qoy qoyVar2 = obj23 != null ? (qoy) gtuVar6.d(obj23) : null;
                qoyVar2.getClass();
                long j3 = qoyVar2.a;
                Object obj24 = list3.get(2);
                grd grdVar = grd.c;
                grd grdVar2 = (Intrinsics.f(obj24, bool2) || obj24 == null) ? null : (grd) ((Function1) itu.n.d).invoke(obj24);
                Object obj25 = list3.get(3);
                crd crdVar = (Intrinsics.f(obj25, bool2) || obj25 == null) ? null : (crd) ((Function1) itu.v.d).invoke(obj25);
                Object obj26 = list3.get(4);
                drd drdVar = (Intrinsics.f(obj26, bool2) || obj26 == null) ? null : (drd) ((Function1) itu.w.d).invoke(obj26);
                Object obj27 = list3.get(6);
                String str5 = obj27 != null ? (String) obj27 : null;
                Object obj28 = list3.get(7);
                Intrinsics.f(obj28, bool2);
                qoy qoyVar3 = obj28 != null ? (qoy) gtuVar6.d(obj28) : null;
                qoyVar3.getClass();
                long j4 = qoyVar3.a;
                Object obj29 = list3.get(8);
                s73 s73Var = (Intrinsics.f(obj29, bool2) || obj29 == null) ? null : (s73) ((Function1) itu.o.d).invoke(obj29);
                Object obj30 = list3.get(9);
                xly xlyVar = (Intrinsics.f(obj30, bool2) || obj30 == null) ? null : (xly) ((Function1) itu.l.d).invoke(obj30);
                Object obj31 = list3.get(10);
                w7j w7jVar = w7j.d;
                w7j w7jVar2 = (Intrinsics.f(obj31, bool2) || obj31 == null) ? null : (w7j) ((Function1) itu.A.d).invoke(obj31);
                Object obj32 = list3.get(11);
                Intrinsics.f(obj32, bool2);
                vz4 vz4Var2 = obj32 != null ? (vz4) gtuVar5.d(obj32) : null;
                vz4Var2.getClass();
                long j5 = vz4Var2.a;
                Object obj33 = list3.get(12);
                ujy ujyVar = (Intrinsics.f(obj33, bool2) || obj33 == null) ? null : (ujy) ((Function1) itu.k.d).invoke(obj33);
                Object obj34 = list3.get(13);
                fwv fwvVar = fwv.d;
                return new nvw(j2, j3, grdVar2, crdVar, drdVar, (gqd) null, str5, j4, s73Var, xlyVar, w7jVar2, j5, ujyVar, (Intrinsics.f(obj34, bool2) || obj34 == null) ? null : (fwv) ((Function1) itu.q.d).invoke(obj34), 49184);
            case 7:
                return new zyu(((Integer) obj).intValue());
            case 8:
                ctq ctqVar = (ctq) obj;
                return Boolean.valueOf(!(ctqVar != null && ctqVar.a == 2));
            case 9:
                List list4 = (List) obj;
                list4.getClass();
                return new kyi(list4);
            case 10:
                ((miv) obj).getClass();
                return Unit.a;
            case 11:
                Throwable th = (Throwable) obj;
                th.getClass();
                y.d(th);
                return Unit.a;
            case 12:
                z1o z1oVar = (z1o) obj;
                long j6 = z1oVar.a;
                return (9223372034707292159L & j6) != 9205357640488583168L ? new xe1(Float.intBitsToFloat((int) (j6 >> 32)), Float.intBitsToFloat((int) (4294967295L & z1oVar.a))) : ogv.a;
            case 13:
                xe1 xe1Var = (xe1) obj;
                return new z1o((((long) Float.floatToRawIntBits(xe1Var.a)) << 32) | (((long) Float.floatToRawIntBits(xe1Var.b)) & 4294967295L));
            case 14:
                return Boolean.valueOf(obj == null);
            case 15:
                ceh cehVar = (ceh) obj;
                cehVar.getClass();
                egh eghVarK0 = jq6.k0(cehVar);
                if (eghVarK0 != null) {
                    return eghVarK0;
                }
                if (vbh.E(cehVar).isInterface()) {
                    return new xuq(cehVar);
                }
                return null;
            case 16:
                ceh cehVar2 = (ceh) obj;
                cehVar2.getClass();
                egh eghVarK1 = jq6.k0(cehVar2);
                if (eghVarK1 == null) {
                    eghVarK1 = vbh.E(cehVar2).isInterface() ? new xuq(cehVar2) : null;
                }
                if (eghVarK1 != null) {
                    return cn3.V(eghVarK1);
                }
                return null;
            case 17:
                return Unit.a;
            case 18:
                return Unit.a;
            case 19:
                ag10 ag10Var = (ag10) obj;
                int i6 = StartActivity.K1;
                ag10Var.getClass();
                return new rew(new xf10(ag10Var, b), (byte) 0);
            case 20:
                ag10 ag10Var2 = (ag10) obj;
                int i7 = StartActivity.K1;
                ag10Var2.getClass();
                byte b2 = 1;
                return new de5(new xf10(ag10Var2, b2), b2);
            case 21:
                Resources resources = (Resources) obj;
                resources.getClass();
                return Boolean.valueOf((resources.getConfiguration().uiMode & 48) == 32);
            case 22:
                List list5 = (List) obj;
                Object obj35 = list5.get(1);
                obj35.getClass();
                lbo lboVar = ((Boolean) obj35).booleanValue() ? lbo.Vertical : lbo.Horizontal;
                Object obj36 = list5.get(0);
                obj36.getClass();
                return new fly(lboVar, ((Float) obj36).floatValue());
            case 23:
                return Unit.a;
            case 24:
                obj.getClass();
                List list6 = (List) obj;
                Object obj37 = list6.get(0);
                fzq fzqVar = itu.a;
                Boolean bool3 = Boolean.FALSE;
                vf1 vf1Var = (Intrinsics.f(obj37, bool3) || obj37 == null) ? null : (vf1) ((Function1) fzqVar.d).invoke(obj37);
                vf1Var.getClass();
                Object obj38 = list6.get(1);
                int i8 = tny.c;
                tny tnyVar = (Intrinsics.f(obj38, bool3) || obj38 == null) ? null : (tny) ((Function1) itu.p.d).invoke(obj38);
                tnyVar.getClass();
                return new vly(vf1Var, tnyVar.a, (tny) null);
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                List list7 = (List) obj;
                list7.getClass();
                ArrayList arrayList = new ArrayList();
                for (Object obj39 : list7) {
                    if (((s0k) obj39).f() != 3) {
                        arrayList.add(obj39);
                    }
                }
                return arrayList;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                ofu ofuVar = (ofu) obj;
                ofuVar.getClass();
                ufu ufuVarI1 = ofuVar.i1("DELETE FROM trail_photo_lookup_table");
                try {
                    ufuVarI1.g1();
                    return Unit.a;
                } finally {
                    ufuVarI1.close();
                }
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                ofu ofuVar2 = (ofu) obj;
                ofuVar2.getClass();
                ufu ufuVarI2 = ofuVar2.i1("SELECT * FROM trail_photos WHERE is_marked_for_sync = 1 OR is_marked_for_deletion = 1");
                try {
                    int iT = iyi.t(ufuVarI2, "id");
                    int iT2 = iyi.t(ufuVarI2, "remote_id");
                    int iT3 = iyi.t(ufuVarI2, "created_at");
                    int iT4 = iyi.t(ufuVarI2, "updated_at");
                    int iT5 = iyi.t(ufuVarI2, LinkHeader.Parameters.Title);
                    int iT6 = iyi.t(ufuVarI2, "description");
                    int iT7 = iyi.t(ufuVarI2, "location_id");
                    int iT8 = iyi.t(ufuVarI2, "user_local_id");
                    int iT9 = iyi.t(ufuVarI2, "local_path");
                    int iT10 = iyi.t(ufuVarI2, "like_count");
                    int iT11 = iyi.t(ufuVarI2, "upload_attempt_count");
                    int iT12 = iyi.t(ufuVarI2, "is_marked_for_sync");
                    int iT13 = iyi.t(ufuVarI2, "is_marked_for_deletion");
                    ArrayList arrayList2 = new ArrayList();
                    while (ufuVarI2.g1()) {
                        long j7 = ufuVarI2.getLong(iT);
                        long j8 = ufuVarI2.getLong(iT2);
                        String strQ0 = ufuVarI2.isNull(iT3) ? null : ufuVarI2.Q0(iT3);
                        String strQ1 = ufuVarI2.isNull(iT4) ? null : ufuVarI2.Q0(iT4);
                        String strQ2 = ufuVarI2.isNull(iT5) ? null : ufuVarI2.Q0(iT5);
                        String strQ3 = ufuVarI2.isNull(iT6) ? null : ufuVarI2.Q0(iT6);
                        Long lValueOf = ufuVarI2.isNull(iT7) ? null : Long.valueOf(ufuVarI2.getLong(iT7));
                        Long lValueOf2 = ufuVarI2.isNull(iT8) ? null : Long.valueOf(ufuVarI2.getLong(iT8));
                        String strQ4 = ufuVarI2.isNull(iT9) ? null : ufuVarI2.Q0(iT9);
                        Integer numValueOf = ufuVarI2.isNull(iT10) ? null : Integer.valueOf((int) ufuVarI2.getLong(iT10));
                        Integer numValueOf2 = ufuVarI2.isNull(iT11) ? null : Integer.valueOf((int) ufuVarI2.getLong(iT11));
                        Integer numValueOf3 = ufuVarI2.isNull(iT12) ? null : Integer.valueOf((int) ufuVarI2.getLong(iT12));
                        Boolean boolValueOf = numValueOf3 != null ? Boolean.valueOf(numValueOf3.intValue() != 0) : null;
                        Integer numValueOf4 = ufuVarI2.isNull(iT13) ? null : Integer.valueOf((int) ufuVarI2.getLong(iT13));
                        arrayList2 = arrayList2;
                        arrayList2.add(new xd00(j7, j8, strQ0, strQ1, strQ2, strQ3, lValueOf, lValueOf2, strQ4, numValueOf, numValueOf2, boolValueOf, numValueOf4 != null ? Boolean.valueOf(numValueOf4.intValue() != 0) : null));
                        break;
                    }
                    return arrayList2;
                } finally {
                    ufuVarI2.close();
                }
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                ofu ofuVar3 = (ofu) obj;
                ofuVar3.getClass();
                ufu ufuVarI3 = ofuVar3.i1("DELETE FROM trail_photos");
                try {
                    ufuVarI3.g1();
                    return Unit.a;
                } finally {
                    ufuVarI3.close();
                }
            default:
                ofu ofuVar4 = (ofu) obj;
                ofuVar4.getClass();
                ufu ufuVarI4 = ofuVar4.i1("DELETE FROM userlists");
                try {
                    ufuVarI4.g1();
                    return Unit.a;
                } finally {
                    ufuVarI4.close();
                }
        }
    }
}
