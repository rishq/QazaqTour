package defpackage;

import android.location.Location;
import com.mapbox.geojson.Feature;
import com.mapbox.geojson.LineString;
import java.io.File;
import java.time.YearMonth;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.text.c;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class m1e implements Function1 {
    public final /* synthetic */ byte b;

    public /* synthetic */ m1e(byte b) {
        this.b = b;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        ArrayList arrayList;
        switch (this.b) {
            case 0:
                o1e o1eVar = (o1e) obj;
                o1eVar.getClass();
                return o1eVar.a;
            case 1:
                qyi qyiVar = (qyi) obj;
                qyiVar.getClass();
                return new o1e(qyiVar);
            case 2:
                List list = (List) obj;
                list.getClass();
                return new n56(list.size(), CollectionsKt.F0(8, list));
            case 3:
                mfy mfyVar = (mfy) obj;
                mfyVar.getClass();
                mfyVar.c();
                mfyVar.d();
                mfyVar.f();
                mfyVar.a();
                mfyVar.e();
                return mfyVar;
            case 4:
                ((Integer) obj).getClass();
                return Unit.a;
            case 5:
                ((hhq) obj).getClass();
                return Unit.a;
            case 6:
                ((Boolean) obj).getClass();
                return Unit.a;
            case 7:
                ((qc1) obj).getClass();
                lr6 lr6Var = wx9.d;
                return new ei6(bpa.f(new j210(300, 400, lr6Var), 2), bpa.g(new j210(300, 400, lr6Var), 2));
            case 8:
                ool oolVar = (ool) obj;
                oolVar.getClass();
                oolVar.b = true;
                return Unit.a;
            case 9:
                gwh gwhVar = (gwh) obj;
                gwhVar.getClass();
                gwh.g(gwhVar, 18, null, c0f.b, 14);
                return Unit.a;
            case 10:
                ((mlt) obj).getClass();
                return Unit.a;
            case 11:
                qyi qyiVar2 = (qyi) obj;
                qyiVar2.getClass();
                return Boolean.valueOf(qyiVar2 instanceof kyi);
            case 12:
                kyi kyiVar = (kyi) obj;
                kyiVar.getClass();
                return kyiVar.a;
            case 13:
                obj.getClass();
                return new kyi(obj);
            case 14:
                gle gleVar = (gle) obj;
                gleVar.getClass();
                gleVar.a = false;
                gleVar.b = false;
                gleVar.c = false;
                gleVar.d = false;
                gleVar.e = false;
                gleVar.g = false;
                gleVar.h = false;
                gleVar.i = false;
                gleVar.k = false;
                gleVar.l = false;
                gleVar.m = false;
                gleVar.q = false;
                return Unit.a;
            case 15:
                String str = (String) obj;
                str.getClass();
                if (str.length() <= 0) {
                    return str;
                }
                StringBuilder sb = new StringBuilder();
                char cCharAt = str.charAt(0);
                sb.append((Object) (Character.isLowerCase(cCharAt) ? qri.W(cCharAt) : String.valueOf(cCharAt)));
                sb.append(str.substring(1));
                return sb.toString();
            case 16:
                ws10 ws10Var = (ws10) obj;
                ws10Var.getClass();
                ct10 ct10VarI = ws10Var.a.i();
                Iterable iterableO = ct10VarI != null ? ct10VarI.O() : null;
                if (iterableO == null) {
                    iterableO = y9a.b;
                }
                Iterable<ma9> iterable = iterableO;
                ArrayList arrayList2 = new ArrayList(jz4.q(10, iterable));
                for (ma9 ma9Var : iterable) {
                    String strZ = ma9Var.z();
                    strZ.getClass();
                    boolean zY = ma9Var.y();
                    List listA = ma9Var.A();
                    if (listA == null) {
                        listA = y9a.b;
                    }
                    String strX = ma9Var.x();
                    strX.getClass();
                    if (strX.length() <= 0) {
                        strX = null;
                    }
                    arrayList2.add(new us10(strZ, zY, listA, strX));
                }
                return arrayList2;
            case 17:
                i43 i43Var = (i43) obj;
                i43Var.getClass();
                return i43Var.getLayerUid();
            case 18:
                Location location = (Location) obj;
                location.getClass();
                return yg8.t(location);
            case 19:
                List list2 = (List) obj;
                list2.getClass();
                return Boolean.valueOf(!list2.isEmpty());
            case 20:
                Object[] objArr = (Object[]) obj;
                objArr.getClass();
                ArrayList arrayList3 = new ArrayList();
                for (Object obj2 : objArr) {
                    List list3 = obj2 instanceof List ? (List) obj2 : null;
                    if (list3 != null) {
                        arrayList = new ArrayList();
                        for (Object obj3 : list3) {
                            s0k s0kVar = obj3 instanceof s0k ? (s0k) obj3 : null;
                            if (s0kVar != null) {
                                arrayList.add(s0kVar);
                            }
                        }
                    } else {
                        arrayList = null;
                    }
                    if (arrayList != null) {
                        arrayList3.add(arrayList);
                    }
                }
                return jz4.r(arrayList3);
            case 21:
                YearMonth yearMonth = (YearMonth) obj;
                yearMonth.getClass();
                return yearMonth.minusMonths(1L);
            case 22:
                return tre.getViewPostWithCommentsLinkDomain_d1pmJ48$lambda$0$0((j9n) obj);
            case 23:
                return tre.getMarkAsReadLinkDomain_d1pmJ48$lambda$0$0((j9n) obj);
            case 24:
                return tre.getViewConnectionsLinkDomain_d1pmJ48$lambda$0$0((j9n) obj);
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                return tre.getViewPostLinkDomain_d1pmJ48$lambda$0$0((j9n) obj);
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                return tre.getViewPostWithCommentsLinkDomainV1_d1pmJ48$lambda$0$0((j9n) obj);
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                List list4 = (List) obj;
                list4.getClass();
                return Double.valueOf(((l010) list4.get(0)).a((l010) list4.get(1), o010.METERS));
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                String str2 = (String) obj;
                str2.getClass();
                if (c.t(str2, "asset://", false)) {
                    return str2;
                }
                return coi.g("http://localhost:", o3i.f, "/style/", new File(str2).getName());
            default:
                Feature feature = (Feature) obj;
                feature.getClass();
                return Boolean.valueOf(feature.geometry() instanceof LineString);
        }
    }
}
