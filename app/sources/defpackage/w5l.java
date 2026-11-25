package defpackage;

import android.content.Context;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.alltrails.alltrails.ui.parks.ParkActivity;
import com.alltrails.alltrails.ui.parks.ParkDetailsActivity;
import com.alltrails.greylock.infra.environment.a;
import com.alltrails.growth.plus.upsell.ui.modular.ModularUpsellFragment;
import com.alltrails.infra.permissions.android.PermissionDialog;
import com.alltrails.parks.download.ui.education.navigation.ParkDownloadEducationFragment;
import io.ktor.client.engine.okhttp.OkHttpEngineKt;
import io.ktor.server.netty.http2.NettyHttp2ApplicationResponse;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class w5l implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;

    public /* synthetic */ w5l(Object obj, byte b) {
        this.b = b;
        this.c = obj;
    }

    /* JADX WARN: Code duplicated, block: B:197:0x0543 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:198:0x0545 A[Catch: all -> 0x0580, LOOP:0: B:188:0x0516->B:198:0x0545, LOOP_END, TryCatch #0 {all -> 0x0580, blocks: (B:185:0x04f6, B:188:0x0516, B:190:0x0523, B:192:0x052d, B:194:0x0533, B:195:0x053c, B:200:0x054d, B:203:0x0558, B:205:0x0563, B:207:0x056d, B:209:0x0573, B:212:0x0582, B:215:0x058a, B:216:0x058d, B:198:0x0545), top: B:258:0x04f6 }] */
    /* JADX WARN: Code duplicated, block: B:214:0x0588 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:215:0x058a A[Catch: all -> 0x0580, LOOP:2: B:203:0x0558->B:215:0x058a, LOOP_END, TryCatch #0 {all -> 0x0580, blocks: (B:185:0x04f6, B:188:0x0516, B:190:0x0523, B:192:0x052d, B:194:0x0533, B:195:0x053c, B:200:0x054d, B:203:0x0558, B:205:0x0563, B:207:0x056d, B:209:0x0573, B:212:0x0582, B:215:0x058a, B:216:0x058d, B:198:0x0545), top: B:258:0x04f6 }] */
    /* JADX WARN: Code duplicated, block: B:261:0x054d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:266:0x058d A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v3 */
    /* JADX WARN: Type inference failed for: r12v4, types: [int] */
    /* JADX WARN: Type inference failed for: r12v6 */
    /* JADX WARN: Type inference failed for: r19v3, types: [int] */
    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        long j;
        long j2;
        lxm lxmVar;
        String str;
        String str2;
        byte b = this.b;
        boolean z = false;
        byte b2 = 2;
        byte b3 = 1;
        Object obj3 = this.c;
        switch (b) {
            case 0:
                d6l d6lVar = (d6l) obj3;
                d21 d21Var = d6lVar.b;
                uug uugVar = (uug) obj;
                float fG = b96.g(((b96) obj2).a);
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put(e6l.Hidden, Float.valueOf(fG));
                float f = fG / 2.0f;
                if (!d6lVar.a && ((int) (uugVar.a & 4294967295L)) > f) {
                    linkedHashMap.put(e6l.HalfExpanded, Float.valueOf(f));
                }
                int i = (int) (uugVar.a & 4294967295L);
                if (i != 0) {
                    linkedHashMap.put(e6l.Expanded, Float.valueOf(Math.max(0.0f, fG - i)));
                }
                Unit unit = Unit.a;
                dzj dzjVar = new dzj(linkedHashMap);
                boolean z2 = d21Var.d().a.size() > 0;
                e6l e6lVar = (e6l) ((nqw) d21Var.g).getValue();
                if (z2 || !linkedHashMap.containsKey(e6lVar)) {
                    int i2 = b6l.a[((e6l) d21Var.h.getValue()).ordinal()];
                    if (i2 == 1) {
                        e6lVar = e6l.Hidden;
                    } else {
                        if (i2 != 2 && i2 != 3) {
                            k530.a();
                            return null;
                        }
                        e6lVar = e6l.HalfExpanded;
                        if (!linkedHashMap.containsKey(e6lVar)) {
                            e6lVar = e6l.Expanded;
                            if (!linkedHashMap.containsKey(e6lVar)) {
                                e6lVar = e6l.Hidden;
                            }
                        }
                    }
                }
                return new Pair(dzjVar, e6lVar);
            case 1:
                ((Integer) obj2).getClass();
                ((ModularUpsellFragment) obj3).Content((rk5) obj, p45.i0(1));
                return Unit.a;
            case 2:
                nfl nflVar = (nfl) obj3;
                Set set = (Set) obj;
                synchronized (nflVar.a) {
                    try {
                        nhl nhlVar = nflVar.c;
                        v5k v5kVar = new v5k((Object) set, (Object) nflVar, (byte) 22);
                        p310.e(1, v5kVar);
                        Object[] objArr = nhlVar.b;
                        long[] jArr = nhlVar.a;
                        int length = jArr.length - 2;
                        if (length >= 0) {
                            int i3 = 0;
                            j = 128;
                            while (true) {
                                long j3 = jArr[i3];
                                j2 = 255;
                                if ((((~j3) << 7) & j3 & (-9187201950435737472L)) != -9187201950435737472L) {
                                    int i4 = 8 - ((~(i3 - length)) >>> 31);
                                    for (?? r12 = z; r12 < i4; r12++) {
                                        if ((j3 & 255) < 128) {
                                            v5kVar.invoke(objArr[(i3 << 3) + r12]);
                                        }
                                        j3 >>= 8;
                                    }
                                    if (i4 == 8) {
                                        if (i3 != length) {
                                            i3++;
                                            z = false;
                                        }
                                    }
                                } else if (i3 != length) {
                                    i3++;
                                    z = false;
                                }
                            }
                        } else {
                            j = 128;
                            j2 = 255;
                        }
                        ohl ohlVar = nflVar.e;
                        Object[] objArr2 = ohlVar.b;
                        long[] jArr2 = ohlVar.a;
                        int length2 = jArr2.length - 2;
                        if (length2 >= 0) {
                            int i5 = 0;
                            while (true) {
                                long j4 = jArr2[i5];
                                if ((((~j4) << 7) & j4 & (-9187201950435737472L)) != -9187201950435737472L) {
                                    int i6 = 8 - ((~(i5 - length2)) >>> 31);
                                    for (int i7 = 0; i7 < i6; i7++) {
                                        if ((j4 & j2) < j) {
                                            ((yiv) objArr2[(i5 << 3) + i7]).mo44trySendJP2dKIU(Unit.a);
                                        }
                                        j4 >>= 8;
                                    }
                                    if (i6 == 8) {
                                        if (i5 != length2) {
                                            i5++;
                                        }
                                    }
                                } else if (i5 != length2) {
                                    i5++;
                                }
                            }
                        }
                        nflVar.e.b();
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return Unit.a;
            case 3:
                nuu nuuVar = (nuu) obj3;
                rk5 rk5Var = (rk5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                    nuuVar.getContent().invoke(wceVar, 0);
                } else {
                    wceVar.w0();
                }
                return Unit.a;
            case 4:
                ((Integer) obj2).getClass();
                s2j.j((iam) obj3, (rk5) obj, p45.i0(1));
                return Unit.a;
            case 5:
                ((Integer) obj2).getClass();
                s2j.g((xje) obj3, (rk5) obj, p45.i0(1));
                return Unit.a;
            case 6:
                npm npmVar = (npm) obj3;
                rk5 rk5Var2 = (rk5) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                wce wceVar2 = (wce) rk5Var2;
                if (wceVar2.t0(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    cqm.d(npmVar.d, wceVar2, 0);
                } else {
                    wceVar2.w0();
                }
                return Unit.a;
            case 7:
                ((Integer) obj2).getClass();
                iaj.r((qlm) obj3, (rk5) obj, p45.i0(1));
                return Unit.a;
            case 8:
                ((Integer) obj2).getClass();
                alm.a((ejo) obj3, (rk5) obj, p45.i0(9));
                return Unit.a;
            case 9:
                ((Integer) obj2).getClass();
                cqm.e((vpm) obj3, (rk5) obj, p45.i0(1));
                return Unit.a;
            case 10:
                huj hujVar = (huj) obj3;
                rk5 rk5Var3 = (rk5) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                wce wceVar3 = (wce) rk5Var3;
                if (!wceVar3.t0(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                    wceVar3.w0();
                } else if (hujVar.i) {
                    wceVar3.F0(1440205038);
                    s9j.a(0, 1, wceVar3, null);
                    wceVar3.w(false);
                } else {
                    wceVar3.F0(1440271347);
                    wceVar3.w(false);
                }
                return Unit.a;
            case 11:
                return NettyHttp2ApplicationResponse.respondOutgoingContent$lambda$2$lambda$1((NettyHttp2ApplicationResponse) obj3, (String) obj, (List) obj2);
            case 12:
                c0n c0nVar = (c0n) obj3;
                rk5 rk5Var4 = (rk5) obj;
                int iIntValue4 = ((Integer) obj2).intValue();
                wce wceVar4 = (wce) rk5Var4;
                if (wceVar4.t0(iIntValue4 & 1, (iIntValue4 & 3) != 2)) {
                    fzm.a(c0nVar, wceVar4, 0);
                } else {
                    wceVar4.w0();
                }
                return Unit.a;
            case 13:
                a aVar = (a) obj3;
                rk5 rk5Var5 = (rk5) obj;
                int iIntValue5 = ((Integer) obj2).intValue();
                wce wceVar5 = (wce) rk5Var5;
                if (wceVar5.t0(iIntValue5 & 1, (iIntValue5 & 3) != 2)) {
                    vlf vlfVar = vlf.u;
                    String strA = tos.a.b(aVar.getClass()).A();
                    if (strA == null) {
                        strA = "";
                    }
                    vlfVar.I(new apy(strA), null, null, null, null, 0, 0, null, null, null, wceVar5, 0, 0, 1022);
                } else {
                    wceVar5.w0();
                }
                return Unit.a;
            case 14:
                lxm lxmVar2 = (lxm) obj3;
                rk5 rk5Var6 = (rk5) obj;
                int iIntValue6 = ((Integer) obj2).intValue();
                wce wceVar6 = (wce) rk5Var6;
                if (wceVar6.t0(iIntValue6 & 1, (iIntValue6 & 3) != 2)) {
                    vlf.u.I(new apy(lxmVar2.a), null, null, null, null, 0, 0, null, null, null, wceVar6, 0, 0, 1022);
                } else {
                    wceVar6.w0();
                }
                return Unit.a;
            case 15:
                ((Integer) obj2).getClass();
                fzm.g((k0n) obj3, (rk5) obj, p45.i0(9));
                return Unit.a;
            case 16:
                ((Integer) obj2).getClass();
                uhj.e((apn) obj3, (rk5) obj, p45.i0(1));
                return Unit.a;
            case 17:
                ((Integer) obj2).getClass();
                isi.B((myn) obj3, (rk5) obj, p45.i0(9));
                return Unit.a;
            case 18:
                return OkHttpEngineKt.convertToOkHttpRequest$lambda$1$lambda$0((m6t) obj3, (String) obj, (String) obj2);
            case 19:
                String str3 = (String) obj;
                boolean zBooleanValue = ((Boolean) obj2).booleanValue();
                str3.getClass();
                ((m8d) obj3).J4(new k8d(str3, zBooleanValue));
                return Unit.a;
            case 20:
                ((Integer) obj).getClass();
                sxo sxoVar = (sxo) obj2;
                sxoVar.getClass();
                return ((qvo) obj3).a + "-" + Long.valueOf(sxoVar.a);
            case 21:
                ParkActivity parkActivity = (ParkActivity) obj3;
                rk5 rk5Var7 = (rk5) obj;
                int iIntValue7 = ((Integer) obj2).intValue();
                int i8 = ParkActivity.L;
                wce wceVar7 = (wce) rk5Var7;
                if (wceVar7.t0(iIntValue7 & 1, (iIntValue7 & 3) != 2)) {
                    uhl uhlVarD0 = ut3.d0(parkActivity.H().c.d, wceVar7, 0);
                    ohp ohpVar = (ohp) uhlVarD0.getValue();
                    nhp nhpVar = ohpVar instanceof nhp ? (nhp) ohpVar : null;
                    if (nhpVar == null || (lxmVar = nhpVar.j) == null) {
                        lxmVar = jxm.c;
                    }
                    rwm.a(lxmVar, szr.K(1974788843, wceVar7, new f4p(parkActivity, uhlVarD0, b3)), wceVar7, 48);
                } else {
                    wceVar7.w0();
                }
                return Unit.a;
            case 22:
                ParkDetailsActivity parkDetailsActivity = (ParkDetailsActivity) obj3;
                rk5 rk5Var8 = (rk5) obj;
                int iIntValue8 = ((Integer) obj2).intValue();
                int i9 = ParkDetailsActivity.A;
                wce wceVar8 = (wce) rk5Var8;
                if (wceVar8.t0(iIntValue8 & 1, (iIntValue8 & 3) != 2)) {
                    b39.a(sao.z((Context) wceVar8.n(AndroidCompositionLocals_androidKt.b)), false, null, szr.K(-143253059, wceVar8, new clo(parkDetailsActivity, ut3.d0(((x8p) parkDetailsActivity.w.getValue()).c.d, wceVar8, 0), b2)), wceVar8, 3072, 6);
                } else {
                    wceVar8.w0();
                }
                return Unit.a;
            case 23:
                ((Integer) obj2).getClass();
                ((ParkDownloadEducationFragment) obj3).Content((rk5) obj, p45.i0(1));
                return Unit.a;
            case 24:
                ffp ffpVar = (ffp) obj3;
                rk5 rk5Var9 = (rk5) obj;
                int iIntValue9 = ((Integer) obj2).intValue();
                wce wceVar9 = (wce) rk5Var9;
                if (wceVar9.t0(iIntValue9 & 1, (iIntValue9 & 3) != 2)) {
                    al6.R(ffpVar.e, wceVar9, 0);
                } else {
                    wceVar9.w0();
                }
                return Unit.a;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                tfj.k(((iop) obj3).j.a(), "ParksRepositoryImpl", (String) obj, (Throwable) obj2, null, null, 24);
                return Unit.a;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                zjo zjoVar = (zjo) obj3;
                rk5 rk5Var10 = (rk5) obj;
                int iIntValue10 = ((Integer) obj2).intValue();
                wce wceVar10 = (wce) rk5Var10;
                if (wceVar10.t0(iIntValue10 & 1, (iIntValue10 & 3) != 2)) {
                    a3j.g(zjoVar.a, zjoVar.c, zjoVar.b.a.getExpanded(), wceVar10, 0);
                } else {
                    wceVar10.w0();
                }
                return Unit.a;
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                ((Integer) obj2).getClass();
                ((PermissionDialog) obj3).d0((rk5) obj, p45.i0(1));
                return Unit.a;
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                ((Integer) obj2).getClass();
                ((n93) obj3).h((rk5) obj, p45.i0(7));
                return Unit.a;
            default:
                m1q m1qVar = (m1q) obj3;
                rk5 rk5Var11 = (rk5) obj;
                int iIntValue11 = ((Integer) obj2).intValue();
                wce wceVar11 = (wce) rk5Var11;
                if (wceVar11.t0(iIntValue11 & 1, (iIntValue11 & 3) != 2)) {
                    l7l l7lVar = l7l.b;
                    x05 x05VarA = v05.a(al6.d, jy9.o, wceVar11, 0);
                    int iHashCode = Long.hashCode(wceVar11.T);
                    q2q q2qVarP = wceVar11.p();
                    o7l o7lVarF = e78.F(wceVar11, l7lVar);
                    jk5.j0.getClass();
                    vuh vuhVar = ik5.b;
                    wceVar11.J0();
                    if (wceVar11.S) {
                        wceVar11.o(vuhVar);
                    } else {
                        wceVar11.U0();
                    }
                    h7z.f(wceVar11, x05VarA, ik5.g);
                    h7z.f(wceVar11, q2qVarP, ik5.f);
                    h7z.b(wceVar11, Integer.valueOf(iHashCode), ik5.j);
                    h7z.e(wceVar11, ik5.k);
                    h7z.f(wceVar11, o7lVarF, ik5.d);
                    vlf vlfVar2 = vlf.u;
                    int[] iArr = e2q.a;
                    switch (iArr[m1qVar.ordinal()]) {
                        case 1:
                            str = "Off (real endpoint)";
                            break;
                        case 2:
                            str = "Booking open";
                            break;
                        case 3:
                            str = "Booking not open yet";
                            break;
                        case 4:
                            str = "Reminder already set";
                            break;
                        case 5:
                            str = "No permits";
                            break;
                        case 6:
                            str = "No lottery info";
                            break;
                        case 7:
                            str = "Angels Landing";
                            break;
                        case 8:
                            str = "Failed request";
                            break;
                        default:
                            k530.a();
                            return null;
                    }
                    vlfVar2.J(new apy(str), null, null, null, null, 0, 0, null, null, null, wceVar11, 0, 1022);
                    switch (iArr[m1qVar.ordinal()]) {
                        case 1:
                            str2 = "Permits come from geo-service as normal.";
                            break;
                        case 2:
                            str2 = "The soonest trip date is two days out, so its lottery window is open today.";
                            break;
                        case 3:
                            str2 = "Every trip date is ten or more days out, so no lottery window has opened.";
                            break;
                        case 4:
                            str2 = "Booking not open yet, with a reminder already set for the soonest trip date.";
                            break;
                        case 5:
                            str2 = "Empty response: the trail needs no permits.";
                            break;
                        case 6:
                            str2 = "A permit with details but no lottery windows.";
                            break;
                        case 7:
                            str2 = "Quota-only permit across four seasons; only tomorrow has a lottery window. Always shown on Angels Landing (10006571).";
                            break;
                        case 8:
                            str2 = "The permits request fails with a 500.";
                            break;
                        default:
                            k530.a();
                            return null;
                    }
                    vlfVar2.I(new apy(str2), null, null, null, uiy.Size100, 0, 0, null, null, null, wceVar11, 24576, 0, 1006);
                    wceVar11.w(true);
                } else {
                    wceVar11.w0();
                }
                return Unit.a;
        }
    }

    public /* synthetic */ w5l(Object obj, int i, byte b) {
        this.b = b;
        this.c = obj;
    }
}
