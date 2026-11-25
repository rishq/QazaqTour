package defpackage;

import android.graphics.PointF;
import com.qazaqtour.qazaqtour.ui.parks.b;
import com.mapbox.bindgen.Value;
import java.io.Serializable;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class mth extends v4e implements Function2 {
    public final /* synthetic */ byte b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mth(bvt bvtVar, byte b) {
        super(2, bvtVar, cvt.class, "compatTransactionCoroutineExecute", "compatTransactionCoroutineExecute(Landroidx/room/RoomDatabase;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 1);
        this.b = b;
        switch (b) {
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                super(2, bvtVar, cvt.class, "compatTransactionCoroutineExecute", "compatTransactionCoroutineExecute(Landroidx/room/RoomDatabase;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 1);
                break;
            default:
                break;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = 0;
        byte b2 = 1;
        Continuation continuation = null;
        switch (this.b) {
            case 0:
                String str = (String) obj;
                Value value = (Value) obj2;
                str.getClass();
                value.getClass();
                ((nth) this.receiver).m(str, value);
                return Unit.a;
            case 1:
                long jLongValue = ((Number) obj).longValue();
                String str2 = (String) obj2;
                str2.getClass();
                nwl nwlVar = (nwl) this.receiver;
                nwlVar.getClass();
                z5x.j(nwlVar, new swu(str2), jLongValue);
                return Unit.a;
            case 2:
                String str3 = (String) obj;
                boolean zBooleanValue = ((Boolean) obj2).booleanValue();
                str3.getClass();
                ((ugm) this.receiver).i(str3, zBooleanValue);
                return Unit.a;
            case 3:
                String str4 = (String) obj;
                boolean zBooleanValue2 = ((Boolean) obj2).booleanValue();
                str4.getClass();
                ((ugm) this.receiver).i(str4, zBooleanValue2);
                return Unit.a;
            case 4:
                long j = ((v30) obj).a;
                long jLongValue2 = ((Number) obj2).longValue();
                boq boqVar = (boq) this.receiver;
                boqVar.getClass();
                ln1.f0(a930.G(boqVar), null, null, new aoq(boqVar, j, jLongValue2, null), 3);
                return Unit.a;
            case 5:
                k2n k2nVar = (k2n) this.receiver;
                k2nVar.getClass();
                return k2nVar.a(new i2n(k2nVar, (String) obj, continuation, b), new j2n(k2nVar, continuation, b), (Continuation) obj2);
            case 6:
                k2n k2nVar2 = (k2n) this.receiver;
                k2nVar2.getClass();
                return k2nVar2.a(new i2n(k2nVar2, (String) obj, continuation, b2), new j2n(k2nVar2, continuation, b2), (Continuation) obj2);
            case 7:
                ocn ocnVar = (ocn) obj;
                boolean zBooleanValue3 = ((Boolean) obj2).booleanValue();
                ocnVar.getClass();
                dcn dcnVar = (dcn) this.receiver;
                dcnVar.getClass();
                qyi qyiVar = dcnVar.U4().b;
                Continuation continuation2 = null;
                kyi kyiVar = qyiVar instanceof kyi ? (kyi) qyiVar : null;
                if (!Intrinsics.f(kyiVar != null ? (w9n) kyiVar.a : null, w9n.c)) {
                    ln1.f0(a930.G(dcnVar), null, null, new q93((Object) dcnVar, (Serializable) ocnVar, zBooleanValue3, continuation2, (byte) 14), 3);
                }
                return Unit.a;
            case 8:
                return ((ydn) this.receiver).c(((Number) obj).longValue(), (Continuation) obj2);
            case 9:
                return ((ydn) this.receiver).a((String) obj, (Continuation) obj2);
            case 10:
                long j2 = ((v30) obj).a;
                long jLongValue3 = ((Number) obj2).longValue();
                htn htnVar = (htn) this.receiver;
                htnVar.getClass();
                ln1.f0(a930.G(htnVar), null, null, new btn(j2, jLongValue3, htnVar, null), 3);
                return Unit.a;
            case 11:
                String str5 = (String) obj;
                String str6 = (String) obj2;
                str5.getClass();
                str6.getClass();
                d9o d9oVar = (d9o) this.receiver;
                d9oVar.getClass();
                ptr ptrVar = d9oVar.h;
                return (ptrVar == null || !ptrVar.a(str5)) ? str6 : "<redacted>";
            case 12:
                PointF pointF = (PointF) obj;
                PointF pointF2 = (PointF) obj2;
                pointF.getClass();
                pointF2.getClass();
                ((fa3) this.receiver).getClass();
                return fa3.a(pointF, pointF2);
            case 13:
                PointF pointF3 = (PointF) obj;
                PointF pointF4 = (PointF) obj2;
                pointF3.getClass();
                pointF4.getClass();
                ((fa3) this.receiver).getClass();
                return fa3.a(pointF3, pointF4);
            case 14:
                ((e4p) this.receiver).h1(((Number) obj).intValue());
                return Unit.a;
            case 15:
                ((e4p) this.receiver).c2(((v30) obj).a, ((Number) obj2).longValue());
                return Unit.a;
            case 16:
                n6z n6zVar = (n6z) obj;
                int iIntValue = ((Number) obj2).intValue();
                n6zVar.getClass();
                ((e4p) this.receiver).p0(n6zVar, iIntValue);
                return Unit.a;
            case 17:
                Object objM6 = ((b) this.receiver).M6((cgp) obj, (Continuation) obj2);
                return objM6 == vo6.COROUTINE_SUSPENDED ? objM6 : Unit.a;
            case 18:
                f0q f0qVar = (f0q) obj;
                long j3 = f0qVar.a;
                LocalDate localDate = (LocalDate) obj2;
                localDate.getClass();
                dzp dzpVar = (dzp) this.receiver;
                dzpVar.getClass();
                g1s g1sVar = dzpVar.r;
                if (!((m0q) g1sVar.b.getValue()).f(localDate)) {
                    e6x e6xVar = dzpVar.n;
                    m0q m0qVar = (m0q) g1sVar.b.getValue();
                    m0qVar.getClass();
                    k0q k0qVarH = m0q.h(m0qVar, null, null, sjk.i(m0qVar.i(), new Pair(f0qVar, localDate)), nuv.e(localDate, m0qVar.b()), null, null, 51);
                    e6xVar.getClass();
                    e6xVar.m(null, k0qVarH);
                    ln1.f0(a930.G(dzpVar), dzpVar.g, null, new pa1(dzpVar, j3, null, (byte) 24), 2);
                }
                return Unit.a;
            case 19:
                String str7 = (String) obj;
                Value value2 = (Value) obj2;
                str7.getClass();
                value2.getClass();
                ((zwr) this.receiver).a(str7, value2);
                return Unit.a;
            case 20:
                v0g v0gVar = (v0g) obj;
                boolean zBooleanValue4 = ((Boolean) obj2).booleanValue();
                v0gVar.getClass();
                mgs mgsVar = (mgs) this.receiver;
                mgsVar.getClass();
                g1s g1sVar2 = mgsVar.n;
                List list = ((ngs) g1sVar2.b.getValue()).b;
                e6x e6xVar2 = mgsVar.l;
                ngs ngsVar = (ngs) g1sVar2.b.getValue();
                List<v0g> list2 = list;
                ArrayList arrayList = new ArrayList(jz4.q(10, list2));
                for (v0g v0gVarA : list2) {
                    if (v0gVar.equals(v0gVarA)) {
                        v0gVarA = v0g.a(v0gVarA, zBooleanValue4);
                    } else if (v0gVarA.c) {
                        v0gVarA = v0g.a(v0gVarA, false);
                    }
                    arrayList.add(v0gVarA);
                }
                ngs ngsVarA = ngs.a(ngsVar, null, arrayList, null, null, false, null, false, 253);
                e6xVar2.getClass();
                e6xVar2.m(null, ngsVarA);
                return Unit.a;
            case 21:
                v0g v0gVar2 = (v0g) obj;
                boolean zBooleanValue5 = ((Boolean) obj2).booleanValue();
                v0gVar2.getClass();
                mgs mgsVar2 = (mgs) this.receiver;
                mgsVar2.getClass();
                e6x e6xVar3 = mgsVar2.l;
                List list3 = ((ngs) e6xVar3.getValue()).c;
                ngs ngsVar2 = (ngs) mgsVar2.n.b.getValue();
                List<v0g> list4 = list3;
                ArrayList arrayList2 = new ArrayList(jz4.q(10, list4));
                for (v0g v0gVarA2 : list4) {
                    if (v0gVar2.equals(v0gVarA2)) {
                        v0gVarA2 = v0g.a(v0gVarA2, zBooleanValue5);
                    }
                    arrayList2.add(v0gVarA2);
                }
                e6xVar3.m(null, ngs.a(ngsVar2, null, null, arrayList2, null, false, null, false, 251));
                return Unit.a;
            case 22:
                String str8 = (String) obj;
                List list5 = (List) obj2;
                str8.getClass();
                list5.getClass();
                s5t s5tVar = (s5t) this.receiver;
                s5tVar.getClass();
                ln1.f0(a930.G(s5tVar), null, null, new gmq((Object) s5tVar, (Object) str8, (Object) list5, (Continuation) null, (byte) 14), 3);
                return Unit.a;
            case 23:
                String str9 = (String) obj;
                List list6 = (List) obj2;
                str9.getClass();
                list6.getClass();
                s5t s5tVar2 = (s5t) this.receiver;
                s5tVar2.getClass();
                ln1.f0(a930.G(s5tVar2), null, null, new gmq((Object) s5tVar2, (Object) str9, (Object) list6, (Continuation) null, (byte) 14), 3);
                return Unit.a;
            case 24:
                return cvt.r((bvt) this.receiver, (Function1) obj, (Continuation) obj2);
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                return cvt.r((bvt) this.receiver, (Function1) obj, (Continuation) obj2);
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                String str10 = (String) obj;
                String str11 = ((pfn) obj2).a;
                str10.getClass();
                vjv vjvVar = (vjv) this.receiver;
                vjvVar.getClass();
                ln1.f0(a930.G(vjvVar), null, null, new k3v(vjvVar, str10, str11, null, (byte) 5), 3);
                return Unit.a;
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                return ((bvv) this.receiver).a((f3r) obj, (Continuation) obj2);
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                String str12 = (String) obj;
                Value value3 = (Value) obj2;
                str12.getClass();
                value3.getClass();
                ((brw) this.receiver).a(str12, value3);
                return Unit.a;
            default:
                String str13 = (String) obj;
                Value value4 = (Value) obj2;
                str13.getClass();
                value4.getClass();
                ntw ntwVar = (ntw) this.receiver;
                ntwVar.getClass();
                ntwVar.i(str13, value4, true);
                return Unit.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ mth(int i, Object obj, Class cls, String str, String str2, int i2, byte b) {
        super(i, obj, cls, str, str2, i2);
        this.b = b;
    }
}
