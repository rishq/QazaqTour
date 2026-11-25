package defpackage;

import io.ktor.server.routing.RoutingPath;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ebu implements Function1 {
    public final /* synthetic */ byte b;

    public /* synthetic */ ebu(byte b) {
        this.b = b;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        nvw nvwVar = null;
        jnyVar = null;
        jny jnyVar = null;
        nvwVar = null;
        int i = 0;
        switch (this.b) {
            case 0:
                return Boolean.valueOf(RoutingPath.Companion.parse$lambda$0((String) obj));
            case 1:
                return RoutingPath.Companion.parse$lambda$1((String) obj);
            case 2:
                return Unit.a;
            case 3:
                obj.getClass();
                return Unit.a;
            case 4:
                return new fju((Map) obj);
            case 5:
                return obj;
            case 6:
                obj.getClass();
                List list = (List) obj;
                Object obj2 = list.get(0);
                Function1 function1 = (Function1) itu.i.d;
                Boolean bool = Boolean.FALSE;
                nvw nvwVar2 = (Intrinsics.f(obj2, bool) || obj2 == null) ? null : (nvw) function1.invoke(obj2);
                Object obj3 = list.get(1);
                nvw nvwVar3 = (Intrinsics.f(obj3, bool) || obj3 == null) ? null : (nvw) function1.invoke(obj3);
                Object obj4 = list.get(2);
                nvw nvwVar4 = (Intrinsics.f(obj4, bool) || obj4 == null) ? null : (nvw) function1.invoke(obj4);
                Object obj5 = list.get(3);
                if (!Intrinsics.f(obj5, bool) && obj5 != null) {
                    nvwVar = (nvw) function1.invoke(obj5);
                }
                return new jny(nvwVar2, nvwVar3, nvwVar4, nvwVar);
            case 7:
                obj.getClass();
                List list2 = (List) obj;
                Object obj6 = list2.get(1);
                List list3 = (Intrinsics.f(obj6, Boolean.FALSE) || obj6 == null) ? null : (List) ((Function1) itu.b.d).invoke(obj6);
                Object obj7 = list2.get(0);
                String str = obj7 != null ? (String) obj7 : null;
                str.getClass();
                return new vf1(list3, str);
            case 8:
                obj.getClass();
                return new ujy(((Integer) obj).intValue());
            case 9:
                obj.getClass();
                List list4 = (List) obj;
                return new xly(((Number) list4.get(0)).floatValue(), ((Number) list4.get(1)).floatValue());
            case 10:
                obj.getClass();
                List list5 = (List) obj;
                Object obj8 = list5.get(0);
                soy[] soyVarArr = qoy.b;
                gtu gtuVar = itu.x;
                Boolean bool2 = Boolean.FALSE;
                Intrinsics.f(obj8, bool2);
                qoy qoyVar = obj8 != null ? (qoy) gtuVar.d(obj8) : null;
                qoyVar.getClass();
                long j = qoyVar.a;
                Object obj9 = list5.get(1);
                Intrinsics.f(obj9, bool2);
                qoy qoyVar2 = obj9 != null ? (qoy) gtuVar.d(obj9) : null;
                qoyVar2.getClass();
                return new yly(j, qoyVar2.a);
            case 11:
                obj.getClass();
                return new grd(((Integer) obj).intValue());
            case 12:
                obj.getClass();
                return new s73(((Float) obj).floatValue());
            case 13:
                obj.getClass();
                List list6 = (List) obj;
                Object obj10 = list6.get(0);
                Integer num = obj10 != null ? (Integer) obj10 : null;
                num.getClass();
                int iIntValue = num.intValue();
                Object obj11 = list6.get(1);
                Integer num2 = obj11 != null ? (Integer) obj11 : null;
                num2.getClass();
                return new tny(uny.a(iIntValue, num2.intValue()));
            case 14:
                obj.getClass();
                List list7 = (List) obj;
                Object obj12 = list7.get(0);
                int i2 = vz4.k;
                gtu gtuVar2 = itu.r;
                Boolean bool3 = Boolean.FALSE;
                Intrinsics.f(obj12, bool3);
                vz4 vz4Var = obj12 != null ? (vz4) gtuVar2.d(obj12) : null;
                vz4Var.getClass();
                long j2 = vz4Var.a;
                Object obj13 = list7.get(1);
                gtu gtuVar3 = itu.z;
                Intrinsics.f(obj13, bool3);
                z1o z1oVar = obj13 != null ? (z1o) gtuVar3.d(obj13) : null;
                z1oVar.getClass();
                long j3 = z1oVar.a;
                Object obj14 = list7.get(2);
                Float f = obj14 != null ? (Float) obj14 : null;
                f.getClass();
                return new fwv(f.floatValue(), j2, j3);
            case 15:
                obj.getClass();
                return new uhy(((Integer) obj).intValue());
            case 16:
                obj.getClass();
                List list8 = (List) obj;
                Object obj15 = list8.get(0);
                String str2 = obj15 != null ? (String) obj15 : null;
                str2.getClass();
                Object obj16 = list8.get(1);
                fzq fzqVar = itu.j;
                if (!Intrinsics.f(obj16, Boolean.FALSE) && obj16 != null) {
                    jnyVar = (jny) ((Function1) fzqVar.d).invoke(obj16);
                }
                return new hdi(str2, jnyVar);
            case 17:
                obj.getClass();
                return new yjy(((Integer) obj).intValue());
            case 18:
                obj.getClass();
                return new y5g(((Integer) obj).intValue());
            case 19:
                obj.getClass();
                List list9 = (List) obj;
                ArrayList arrayList = new ArrayList(list9.size());
                int size = list9.size();
                while (i < size) {
                    Object obj17 = list9.get(i);
                    uf1 uf1Var = (Intrinsics.f(obj17, Boolean.FALSE) || obj17 == null) ? null : (uf1) ((Function1) itu.c.d).invoke(obj17);
                    uf1Var.getClass();
                    arrayList.add(uf1Var);
                    i++;
                }
                return arrayList;
            case 20:
                obj.getClass();
                return new crd(((Integer) obj).intValue());
            case 21:
                obj.getClass();
                return new drd(((Integer) obj).intValue());
            case 22:
                Boolean bool4 = Boolean.FALSE;
                if (Intrinsics.f(obj, bool4)) {
                    return new qoy(qoy.c);
                }
                obj.getClass();
                List list10 = (List) obj;
                Object obj18 = list10.get(0);
                Float f2 = obj18 != null ? (Float) obj18 : null;
                f2.getClass();
                float fFloatValue = f2.floatValue();
                Object obj19 = list10.get(1);
                gtu gtuVar4 = itu.y;
                Intrinsics.f(obj19, bool4);
                soy soyVar = obj19 != null ? (soy) gtuVar4.d(obj19) : null;
                soyVar.getClass();
                return new qoy(roy.l(soyVar.a, fFloatValue));
            case 23:
                if (Intrinsics.f(obj, 0)) {
                    return new soy(8589934592L);
                }
                return Intrinsics.f(obj, 1) ? new soy(4294967296L) : new soy(0L);
            case 24:
                if (Intrinsics.f(obj, Boolean.FALSE)) {
                    return new z1o(9205357640488583168L);
                }
                obj.getClass();
                List list11 = (List) obj;
                Object obj20 = list11.get(0);
                Float f3 = obj20 != null ? (Float) obj20 : null;
                f3.getClass();
                float fFloatValue2 = f3.floatValue();
                Object obj21 = list11.get(1);
                Float f4 = obj21 != null ? (Float) obj21 : null;
                f4.getClass();
                return new z1o((((long) Float.floatToRawIntBits(f4.floatValue())) & 4294967295L) | (((long) Float.floatToRawIntBits(fFloatValue2)) << 32));
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                obj.getClass();
                List list12 = (List) obj;
                ArrayList arrayList2 = new ArrayList(list12.size());
                int size2 = list12.size();
                while (i < size2) {
                    Object obj22 = list12.get(i);
                    u7j u7jVar = (Intrinsics.f(obj22, Boolean.FALSE) || obj22 == null) ? null : (u7j) ((Function1) itu.B.d).invoke(obj22);
                    u7jVar.getClass();
                    arrayList2.add(u7jVar);
                    i++;
                }
                return new w7j(arrayList2);
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                obj.getClass();
                return new u7j(c8j.B((String) obj));
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                obj.getClass();
                List list13 = (List) obj;
                Object obj23 = list13.get(0);
                String str3 = obj23 != null ? (String) obj23 : null;
                str3.getClass();
                Object obj24 = list13.get(1);
                return new gdi(str3, (Intrinsics.f(obj24, Boolean.FALSE) || obj24 == null) ? null : (jny) ((Function1) itu.j.d).invoke(obj24), null);
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                obj.getClass();
                List list14 = (List) obj;
                Object obj25 = list14.get(0);
                float f5 = qbi.b;
                gtu gtuVar5 = itu.D;
                Boolean bool5 = Boolean.FALSE;
                Intrinsics.f(obj25, bool5);
                qbi qbiVar = obj25 != null ? (qbi) gtuVar5.d(obj25) : null;
                qbiVar.getClass();
                float f6 = qbiVar.a;
                Object obj26 = list14.get(1);
                gtu gtuVar6 = itu.E;
                Intrinsics.f(obj26, bool5);
                sbi sbiVar = obj26 != null ? (sbi) gtuVar6.d(obj26) : null;
                sbiVar.getClass();
                int i3 = sbiVar.a;
                Object obj27 = list14.get(2);
                gtu gtuVar7 = itu.F;
                Intrinsics.f(obj27, bool5);
                rbi rbiVar = obj27 != null ? (rbi) gtuVar7.d(obj27) : null;
                rbiVar.getClass();
                return new tbi(i3, f6, rbiVar.e());
            default:
                obj.getClass();
                float fFloatValue3 = ((Float) obj).floatValue();
                qbi.a(fFloatValue3);
                return new qbi(fFloatValue3);
        }
    }
}
