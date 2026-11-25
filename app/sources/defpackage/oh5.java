package defpackage;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.c;
import kotlin.coroutines.e;
import kotlin.coroutines.h;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class oh5 implements Function2 {
    public final /* synthetic */ byte b;

    public /* synthetic */ oh5(byte b) {
        this.b = b;
    }

    /* JADX WARN: Code duplicated, block: B:168:0x0173 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:41:0x016e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:42:0x0170 A[LOOP:1: B:29:0x0129->B:42:0x0170, LOOP_END] */
    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        c cVar;
        switch (this.b) {
            case 0:
                rk5 rk5Var = (rk5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                wce wceVar = (wce) rk5Var;
                if (!wceVar.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                    wceVar.w0();
                }
                return Unit.a;
            case 1:
                rk5 rk5Var2 = (rk5) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                wce wceVar2 = (wce) rk5Var2;
                if (!wceVar2.t0(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    wceVar2.w0();
                }
                return Unit.a;
            case 2:
                rk5 rk5Var3 = (rk5) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                wce wceVar3 = (wce) rk5Var3;
                if (wceVar3.t0(1 & iIntValue3, (iIntValue3 & 3) != 2)) {
                    jq6.h(0, wceVar3, null, false);
                } else {
                    wceVar3.w0();
                }
                return Unit.a;
            case 3:
                rk5 rk5Var4 = (rk5) obj;
                int iIntValue4 = ((Integer) obj2).intValue();
                wce wceVar4 = (wce) rk5Var4;
                if (wceVar4.t0(1 & iIntValue4, (iIntValue4 & 3) != 2)) {
                    jq6.g(null, wceVar4, 0);
                } else {
                    wceVar4.w0();
                }
                return Unit.a;
            case 4:
                rk5 rk5Var5 = (rk5) obj;
                int iIntValue5 = ((Integer) obj2).intValue();
                wce wceVar5 = (wce) rk5Var5;
                if (!wceVar5.t0(iIntValue5 & 1, (iIntValue5 & 3) != 2)) {
                    wceVar5.w0();
                }
                return Unit.a;
            case 5:
                rk5 rk5Var6 = (rk5) obj;
                int iIntValue6 = ((Integer) obj2).intValue();
                wce wceVar6 = (wce) rk5Var6;
                if (!wceVar6.t0(iIntValue6 & 1, (iIntValue6 & 3) != 2)) {
                    wceVar6.w0();
                }
                return Unit.a;
            case 6:
                rk5 rk5Var7 = (rk5) obj;
                int iIntValue7 = ((Integer) obj2).intValue();
                wce wceVar7 = (wce) rk5Var7;
                if (!wceVar7.t0(iIntValue7 & 1, (iIntValue7 & 3) != 2)) {
                    wceVar7.w0();
                }
                return Unit.a;
            case 7:
                rk5 rk5Var8 = (rk5) obj;
                int iIntValue8 = ((Integer) obj2).intValue();
                wce wceVar8 = (wce) rk5Var8;
                if (!wceVar8.t0(iIntValue8 & 1, (iIntValue8 & 3) != 2)) {
                    wceVar8.w0();
                }
                return Unit.a;
            case 8:
                rk5 rk5Var9 = (rk5) obj;
                int iIntValue9 = ((Integer) obj2).intValue();
                wce wceVar9 = (wce) rk5Var9;
                if (!wceVar9.t0(iIntValue9 & 1, (iIntValue9 & 3) != 2)) {
                    wceVar9.w0();
                }
                return Unit.a;
            case 9:
                rk5 rk5Var10 = (rk5) obj;
                int iIntValue10 = ((Integer) obj2).intValue();
                wce wceVar10 = (wce) rk5Var10;
                if (!wceVar10.t0(iIntValue10 & 1, (iIntValue10 & 3) != 2)) {
                    wceVar10.w0();
                }
                return Unit.a;
            case 10:
                CoroutineContext coroutineContext = (CoroutineContext) obj;
                CoroutineContext.Element element = (CoroutineContext.Element) obj2;
                coroutineContext.getClass();
                element.getClass();
                CoroutineContext coroutineContextMinusKey = coroutineContext.minusKey(element.getKey());
                h hVar = h.b;
                if (coroutineContextMinusKey == hVar) {
                    return element;
                }
                zk6 zk6Var = e.m1;
                e eVar = (e) coroutineContextMinusKey.get(zk6Var);
                if (eVar == null) {
                    cVar = new c(element, coroutineContextMinusKey);
                } else {
                    CoroutineContext coroutineContextMinusKey2 = coroutineContextMinusKey.minusKey(zk6Var);
                    if (coroutineContextMinusKey2 == hVar) {
                        return new c(eVar, element);
                    }
                    cVar = new c(eVar, new c(element, coroutineContextMinusKey2));
                }
                return cVar;
            case 11:
                return Boolean.valueOf(((Boolean) obj).booleanValue());
            case 12:
                return ((CoroutineContext) obj).plus((CoroutineContext.Element) obj2);
            case 13:
                return ((CoroutineContext) obj).plus((CoroutineContext.Element) obj2);
            case 14:
                return (gt9) ((nqw) ((ft9) obj2).a.g).getValue();
            case 15:
                return Boolean.valueOf(Intrinsics.f(obj, obj2));
            case 16:
                e1i e1iVar = (e1i) obj2;
                return iz4.j(Integer.valueOf(e1iVar.e.d()), Integer.valueOf(e1iVar.e.e()));
            case 17:
                return Integer.valueOf(((Integer) obj).intValue() + 1);
            case 18:
                fju fjuVar = (fju) obj2;
                Map map = fjuVar.b;
                nhl nhlVar = fjuVar.c;
                Object[] objArr = nhlVar.b;
                Object[] objArr2 = nhlVar.c;
                long[] jArr = nhlVar.a;
                int length = jArr.length - 2;
                if (length >= 0) {
                    int i = 0;
                    while (true) {
                        long j = jArr[i];
                        if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                            int i2 = 8 - ((~(i - length)) >>> 31);
                            for (int i3 = 0; i3 < i2; i3++) {
                                if ((255 & j) < 128) {
                                    int i4 = (i << 3) + i3;
                                    Object obj3 = objArr[i4];
                                    Map mapE = ((iju) objArr2[i4]).e();
                                    if (mapE.isEmpty()) {
                                        map.remove(obj3);
                                    } else {
                                        map.put(obj3, mapE);
                                    }
                                }
                                j >>= 8;
                            }
                            if (i2 == 8) {
                                if (i != length) {
                                    i++;
                                }
                            }
                        } else if (i != length) {
                            i++;
                        }
                    }
                }
                if (map.isEmpty()) {
                    return null;
                }
                return map;
            case 19:
                return obj2;
            case 20:
                vf1 vf1Var = (vf1) obj2;
                return iz4.f(vf1Var.c, itu.a(vf1Var.b, itu.b, (dju) obj));
            case 21:
                return Integer.valueOf(((ujy) obj2).a);
            case 22:
                xly xlyVar = (xly) obj2;
                return iz4.f(Float.valueOf(xlyVar.a), Float.valueOf(xlyVar.b));
            case 23:
                dju djuVar = (dju) obj;
                yly ylyVar = (yly) obj2;
                qoy qoyVar = new qoy(ylyVar.a);
                gtu gtuVar = itu.x;
                return iz4.f(itu.a(qoyVar, gtuVar, djuVar), itu.a(new qoy(ylyVar.b), gtuVar, djuVar));
            case 24:
                return Integer.valueOf(((grd) obj2).b);
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                hdi hdiVar = (hdi) obj2;
                return iz4.f(hdiVar.c(), itu.a(hdiVar.b(), itu.j, (dju) obj));
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                return Float.valueOf(((s73) obj2).a);
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                dju djuVar2 = (dju) obj;
                List list = (List) obj2;
                ArrayList arrayList = new ArrayList(list.size());
                int size = list.size();
                for (int i5 = 0; i5 < size; i5++) {
                    arrayList.add(itu.a((uf1) list.get(i5), itu.c, djuVar2));
                }
                return arrayList;
            default:
                tny tnyVar = (tny) obj2;
                return iz4.f(Integer.valueOf((int) (tnyVar.a >> 32)), Integer.valueOf((int) (tnyVar.a & 4294967295L)));
        }
    }
}
