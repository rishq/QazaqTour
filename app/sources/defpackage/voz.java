package defpackage;

import androidx.compose.runtime.b;
import ch.qos.logback.core.net.SyslogConstants;
import com.qazaqtour.qazaqtour.R;
import com.qazaqtour.shared.tooltips.domain.Tooltip;
import io.ktor.utils.io.ByteChannelKt;
import io.netty.channel.AdaptiveRecvByteBufAllocator;
import kotlin.Unit;
import kotlin.collections.a;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public abstract class voz {
    static {
        new uoz();
    }

    public static final void a(final z7g z7gVar, final bf5 bf5Var, final bb9 bb9Var, final boolean z, final Function0 function0, final Function0 function1, final Function0 function2, final Function0 function3, final Function0 function4, final Function0 function5, final Function0 function6, final boolean z2, o7l o7lVar, rk5 rk5Var, final int i) {
        int i2;
        final o7l o7lVar2;
        uhl uhlVar;
        uhl uhlVar2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-544058401);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? wceVar.h(z7gVar) : wceVar.j(z7gVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar.h(bf5Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= wceVar.h(bb9Var) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= wceVar.i(z) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= wceVar.j(function0) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= wceVar.j(function1) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
        }
        if ((1572864 & i) == 0) {
            i2 |= wceVar.j(function2) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288;
        }
        if ((i & 12582912) == 0) {
            i2 |= wceVar.j(function3) ? 8388608 : 4194304;
        }
        if ((i & 100663296) == 0) {
            i2 |= wceVar.j(function4) ? 67108864 : 33554432;
        }
        if ((i & 805306368) == 0) {
            i2 |= wceVar.j(function5) ? 536870912 : 268435456;
        }
        int i3 = (wceVar.j(function6) ? 4 : 2) | (wceVar.i(z2) ? 32 : 16) | 384;
        if (wceVar.t0(i2 & 1, ((306783379 & i2) == 306783378 && (i3 & 147) == 146) ? false : true)) {
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (objO0 == pk5Var) {
                objO0 = b.d(Boolean.FALSE, vlf.t);
                wceVar.R0(objO0);
            }
            uhl uhlVar3 = (uhl) objO0;
            mok mokVarC = rj3.c(jy9.c, false);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            l7l l7lVar = l7l.b;
            o7l o7lVarF = e78.F(wceVar, l7lVar);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            wceVar.J0();
            int i4 = i2;
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, mokVarC, ik5.g);
            h7z.f(wceVar, q2qVarP, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF, ik5.d);
            vlf vlfVar = vlf.j;
            a8g a8gVar = a8g.SMALL;
            zfx.a.getClass();
            mx8 mx8Var = mx8.a;
            fx8 fx8Var = fx8.G;
            String strD0 = uq50.d0(wceVar, !((Boolean) uhlVar3.getValue()).booleanValue() ? R.string.overflow_menu_button_on_click_label : R.string.overflow_menu_button_on_click_label_close);
            String strD1 = uq50.d0(wceVar, R.string.overflow_menu_button_content_description);
            o7l o7lVarQ = yg8.Q(yg8.Q(yg8.Q(l7lVar, bb9Var.a, new o1r((byte) 26), wceVar, 6), bb9Var.b, new o1r((byte) 27), wceVar, 0), z2, new o1r((byte) 25), wceVar, i3 & SyslogConstants.LOG_ALERT);
            boolean z3 = (i4 & 458752) == 131072;
            Object objO1 = wceVar.o0();
            if (z3 || objO1 == pk5Var) {
                uhlVar = uhlVar3;
                objO1 = new kw1(function1, uhlVar, (byte) 19);
                wceVar.R0(objO1);
            } else {
                uhlVar = uhlVar3;
            }
            uhl uhlVar4 = uhlVar;
            vlfVar.x(fx8Var, strD1, strD0, o7lVarQ, false, a8gVar, null, z7gVar, (Function0) objO1, wceVar, ((i4 << 21) & 29360128) | android.R.style.Animation, 80);
            boolean zBooleanValue = ((Boolean) uhlVar4.getValue()).booleanValue();
            Object objO2 = wceVar.o0();
            if (objO2 == pk5Var) {
                uhlVar2 = uhlVar4;
                objO2 = new e97(uhlVar2, (byte) 2);
                wceVar.R0(objO2);
            } else {
                uhlVar2 = uhlVar4;
            }
            o7l o7lVarN = yg8.n(l7lVar, py8.d.d(wceVar), bb20.k);
            final uhl uhlVar5 = uhlVar2;
            gh5 gh5VarK = szr.K(-1542167656, wceVar, new y3e() { // from class: poz
                @Override // defpackage.y3e
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    int i5;
                    rk5 rk5Var2 = (rk5) obj2;
                    int iIntValue = ((Integer) obj3).intValue();
                    ((y05) obj).getClass();
                    wce wceVar2 = (wce) rk5Var2;
                    if (wceVar2.t0(iIntValue & 1, (iIntValue & 17) != 16)) {
                        ye5 ye5Var = ye5.a;
                        bf5 bf5Var2 = bf5Var;
                        boolean zF = Intrinsics.f(bf5Var2, ye5Var);
                        int i6 = R.string.trail_details_overflow_mark_as_completed;
                        if (zF) {
                            i5 = R.string.trail_details_overflow_remove_from_completed;
                        } else if (Intrinsics.f(bf5Var2, ze5.a)) {
                            i5 = R.string.trail_details_overflow_mark_as_completed;
                        } else {
                            if (!Intrinsics.f(bf5Var2, af5.a)) {
                                k530.a();
                                return null;
                            }
                            i5 = R.string.trail_details_overflow_verified_completed;
                        }
                        if (Intrinsics.f(bf5Var2, ye5Var)) {
                            i6 = R.string.trail_details_overflow_remove_from_completed;
                        } else if (!Intrinsics.f(bf5Var2, ze5.a)) {
                            if (!Intrinsics.f(bf5Var2, af5.a)) {
                                k530.a();
                                return null;
                            }
                            i6 = R.string.trail_details_overflow_verified_completed_on_click_label;
                        }
                        String strD2 = uq50.d0(wceVar2, i6);
                        Function0 function7 = function0;
                        boolean zH = wceVar2.h(function7);
                        Object objO3 = wceVar2.o0();
                        uhl uhlVar6 = uhlVar5;
                        pk5 pk5Var2 = qk5.a;
                        if (zH || objO3 == pk5Var2) {
                            objO3 = new kw1(function7, uhlVar6, (byte) 20);
                            wceVar2.R0(objO3);
                        }
                        Function0 function8 = (Function0) objO3;
                        boolean zH2 = wceVar2.h(strD2);
                        Object objO4 = wceVar2.o0();
                        if (zH2 || objO4 == pk5Var2) {
                            objO4 = new agy(strD2, (byte) 8);
                            wceVar2.R0(objO4);
                        }
                        l7l l7lVar2 = l7l.b;
                        k71.b(function8, yhv.c(l7lVar2, false, (Function1) objO4), false, null, null, szr.K(-1751422699, wceVar2, new vu1(i5, (byte) 5)), wceVar2, 196608, 28);
                        if (z) {
                            wceVar2.F0(549831231);
                            Object objO5 = wceVar2.o0();
                            if (objO5 == pk5Var2) {
                                objO5 = new kmt(uhlVar6, (byte) 29);
                                wceVar2.R0(objO5);
                            }
                            Function0 function9 = (Function0) objO5;
                            bb9 bb9Var2 = bb9Var;
                            p9q.e(function9, function2, function3, bb9Var2.a, bb9Var2.b, wceVar2, 6);
                            wceVar2 = wceVar2;
                            String strD3 = uq50.d0(wceVar2, R.string.export_route_menu);
                            Function0 function10 = function4;
                            boolean zH3 = wceVar2.h(function10);
                            Object objO6 = wceVar2.o0();
                            if (zH3 || objO6 == pk5Var2) {
                                objO6 = new kw1(function10, uhlVar6, (byte) 21);
                                wceVar2.R0(objO6);
                            }
                            Function0 function11 = (Function0) objO6;
                            boolean zH4 = wceVar2.h(strD3);
                            Object objO7 = wceVar2.o0();
                            if (zH4 || objO7 == pk5Var2) {
                                objO7 = new agy(strD3, (byte) 9);
                                wceVar2.R0(objO7);
                            }
                            k71.b(function11, yhv.c(l7lVar2, false, (Function1) objO7), false, null, null, nat.e, wceVar2, 196608, 28);
                            String strD4 = uq50.d0(wceVar2, R.string.suggest_trail_update);
                            Function0 function12 = function5;
                            boolean zH5 = wceVar2.h(function12);
                            Object objO8 = wceVar2.o0();
                            if (zH5 || objO8 == pk5Var2) {
                                objO8 = new kw1(function12, uhlVar6, (byte) 22);
                                wceVar2.R0(objO8);
                            }
                            Function0 function13 = (Function0) objO8;
                            boolean zH6 = wceVar2.h(strD4);
                            Object objO9 = wceVar2.o0();
                            if (zH6 || objO9 == pk5Var2) {
                                objO9 = new agy(strD4, (byte) 10);
                                wceVar2.R0(objO9);
                            }
                            k71.b(function13, yhv.c(l7lVar2, false, (Function1) objO9), false, null, null, nat.f, wceVar2, 196608, 28);
                            wceVar2.w(false);
                        } else {
                            wceVar2.F0(551287146);
                            wceVar2.w(false);
                        }
                        if (z2) {
                            wceVar2.F0(551340466);
                            String strD5 = uq50.d0(wceVar2, R.string.hike_together_invite_friends);
                            Function0 function14 = function6;
                            boolean zH7 = wceVar2.h(function14);
                            Object objO10 = wceVar2.o0();
                            if (zH7 || objO10 == pk5Var2) {
                                objO10 = new kw1(function14, uhlVar6, (byte) 23);
                                wceVar2.R0(objO10);
                            }
                            Function0 function15 = (Function0) objO10;
                            boolean zH8 = wceVar2.h(strD5);
                            Object objO11 = wceVar2.o0();
                            if (zH8 || objO11 == pk5Var2) {
                                objO11 = new agy(strD5, (byte) 11);
                                wceVar2.R0(objO11);
                            }
                            k71.b(function15, yhv.c(l7lVar2, false, (Function1) objO11), false, null, null, nat.g, wceVar2, 196608, 28);
                            wceVar2.w(false);
                        } else {
                            wceVar2.F0(551886314);
                            wceVar2.w(false);
                        }
                    } else {
                        wceVar2.w0();
                    }
                    return Unit.a;
                }
            });
            wceVar = wceVar;
            k71.a(zBooleanValue, (Function0) ((dfh) objO2), o7lVarN, 0L, null, null, gh5VarK, wceVar, 1572912, 56);
            wceVar.w(true);
            o7lVar2 = l7lVar;
        } else {
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new Function2() { // from class: qoz
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iI0 = p45.i0(i | 1);
                    voz.a(z7gVar, bf5Var, bb9Var, z, function0, function1, function2, function3, function4, function5, function6, z2, o7lVar2, (rk5) obj, iI0);
                    return Unit.a;
                }
            };
        }
    }

    public static final void b(ooz oozVar, Function0 function0, Function0 function1, cxz cxzVar, rk5 rk5Var, int i) {
        int i2;
        int i3;
        pk5 pk5Var;
        boolean z;
        l7l l7lVar;
        int i4;
        pk5 pk5Var2;
        pk5 pk5Var3;
        pk5 pk5Var4;
        pk5 pk5Var5;
        pk5 pk5Var6;
        ooz oozVar2;
        vlf vlfVar = vlf.j;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1360986603);
        int i5 = i & 6;
        kdu kduVar = kdu.a;
        if (i5 == 0) {
            i2 = (wceVar.h(kduVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar.h(oozVar) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= wceVar.j(function0) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= wceVar.j(function1) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= wceVar.h(cxzVar) ? 16384 : 8192;
        }
        if (wceVar.t0(i2 & 1, (i2 & 9363) != 9362)) {
            Object objO0 = wceVar.o0();
            pk5 pk5Var7 = qk5.a;
            if (objO0 == pk5Var7) {
                objO0 = pqw.b(new eaw(function0, (byte) 12));
                wceVar.R0(objO0);
            }
            w5x w5xVar = (w5x) objO0;
            l7l l7lVar2 = l7l.b;
            e78.d(wceVar, kduVar.a(1.0f, l7lVar2, true));
            if (cxzVar.b) {
                wceVar.F0(-660115639);
                String strD0 = uq50.d0(wceVar, R.string.share_trail_title);
                w8g w8gVar = new w8g(R.drawable.ic_share);
                boolean z2 = (i2 & SyslogConstants.LOG_ALERT) == 32;
                Object objO1 = wceVar.o0();
                if (z2 || objO1 == pk5Var7) {
                    l7lVar = l7lVar2;
                    i3 = i2;
                    pk5Var = pk5Var7;
                    z = true;
                    jxw jxwVar = new jxw(0, oozVar, ooz.class, "onShareClick", "onShareClick()V", 0, (byte) 16);
                    wceVar.R0(jxwVar);
                    objO1 = jxwVar;
                } else {
                    i3 = i2;
                    pk5Var = pk5Var7;
                    l7lVar = l7lVar2;
                    z = true;
                }
                i4 = 32;
                vlfVar.x(w8gVar, uq50.d0(wceVar, R.string.share_title), strD0, e78.T(l7lVar, "trail_details_share_button"), false, a8g.SMALL, null, (z7g) w5xVar.getValue(), (Function0) ((dfh) objO1), wceVar, 16976896, 80);
                wceVar = wceVar;
                wceVar.w(false);
            } else {
                i3 = i2;
                pk5Var = pk5Var7;
                z = true;
                l7lVar = l7lVar2;
                i4 = 32;
                wceVar.F0(-659644563);
                wceVar.w(false);
            }
            zfx.a.getClass();
            mx8 mx8Var = mx8.a;
            fx8 fx8Var = fx8.i;
            int i6 = i3 & SyslogConstants.LOG_ALERT;
            boolean z3 = i6 == i4 ? z : false;
            Object objO2 = wceVar.o0();
            pk5 pk5Var8 = pk5Var;
            if (z3 || objO2 == pk5Var8) {
                jxw jxwVar2 = new jxw(0, oozVar, ooz.class, "onFavoriteClick", "onFavoriteClick()V", 0, (byte) 17);
                wceVar.R0(jxwVar2);
                objO2 = jxwVar2;
            }
            wce wceVar2 = wceVar;
            vlfVar.x(fx8Var, uq50.d0(wceVar, R.string.pro_long_feature_favorite_and_lists), null, c4z.c(e78.T(l7lVar, "trail_details_favorite_button"), a.c(Tooltip.TrailDetail.Save.INSTANCE), null, null, false, 14), false, a8g.SMALL, cxzVar.c ? a9g.b : c9g.b, (z7g) w5xVar.getValue(), (Function0) ((dfh) objO2), wceVar2, android.R.style.Widget.DeviceDefault.Light.GridView, 16);
            z7g z7gVar = (z7g) w5xVar.getValue();
            bf5 bf5Var = cxzVar.a;
            boolean z4 = cxzVar.b;
            boolean z5 = i6 == 32 ? z : false;
            Object objO3 = wceVar2.o0();
            if (z5 || objO3 == pk5Var8) {
                pk5Var2 = pk5Var8;
                jxw jxwVar3 = new jxw(0, oozVar, ooz.class, "onSendToGarminClick", "onSendToGarminClick()V", 0, (byte) 18);
                wceVar2.R0(jxwVar3);
                objO3 = jxwVar3;
            } else {
                pk5Var2 = pk5Var8;
            }
            dfh dfhVar = (dfh) objO3;
            boolean z6 = i6 == 32 ? z : false;
            Object objO4 = wceVar2.o0();
            pk5 pk5Var9 = pk5Var2;
            if (z6 || objO4 == pk5Var9) {
                pk5Var3 = pk5Var9;
                objO4 = new jxw(0, oozVar, ooz.class, "onSendToCorosClick", "onSendToCorosClick()V", 0, (byte) 19);
                wceVar2.R0(objO4);
            } else {
                pk5Var3 = pk5Var9;
            }
            dfh dfhVar2 = (dfh) objO4;
            boolean z7 = i6 == 32 ? z : false;
            Object objO5 = wceVar2.o0();
            pk5 pk5Var10 = pk5Var3;
            if (z7 || objO5 == pk5Var10) {
                pk5Var4 = pk5Var10;
                objO5 = new jxw(0, oozVar, ooz.class, "onExportRouteFileClick", "onExportRouteFileClick()V", 0, (byte) 20);
                wceVar2.R0(objO5);
            } else {
                pk5Var4 = pk5Var10;
            }
            dfh dfhVar3 = (dfh) objO5;
            boolean z8 = i6 == 32 ? z : false;
            Object objO6 = wceVar2.o0();
            pk5 pk5Var11 = pk5Var4;
            if (z8 || objO6 == pk5Var11) {
                pk5Var5 = pk5Var11;
                objO6 = new jxw(0, oozVar, ooz.class, "onSuggestTrailUpdateClick", "onSuggestTrailUpdateClick()V", 0, (byte) 21);
                wceVar2.R0(objO6);
            } else {
                pk5Var5 = pk5Var11;
            }
            dfh dfhVar4 = (dfh) objO6;
            boolean z9 = i6 == 32 ? z : false;
            Object objO7 = wceVar2.o0();
            pk5 pk5Var12 = pk5Var5;
            if (z9 || objO7 == pk5Var12) {
                pk5Var6 = pk5Var12;
                objO7 = new jxw(0, oozVar, ooz.class, "onInviteFriendsClick", "onInviteFriendsClick()V", 0, (byte) 22);
                oozVar2 = oozVar;
                wceVar2.R0(objO7);
            } else {
                oozVar2 = oozVar;
                pk5Var6 = pk5Var12;
            }
            dfh dfhVar5 = (dfh) objO7;
            boolean z10 = cxzVar.f;
            bb9 bb9Var = cxzVar.e;
            boolean z11 = i6 == 32 ? z : false;
            if ((i3 & 57344) != 16384) {
                z = false;
            }
            boolean z12 = z11 | z;
            Object objO8 = wceVar2.o0();
            if (z12 || objO8 == pk5Var6) {
                objO8 = new hny((Object) oozVar2, (Object) cxzVar, (byte) 10);
                wceVar2.R0(objO8);
            }
            a(z7gVar, bf5Var, bb9Var, z4, (Function0) objO8, function1, (Function0) dfhVar, (Function0) dfhVar2, (Function0) dfhVar3, (Function0) dfhVar4, (Function0) dfhVar5, z10, null, wceVar2, 8 | (458752 & (i3 << 6)));
            wceVar = wceVar2;
            if (cxzVar.d) {
                wceVar.F0(-658069608);
                nw4.l(null, 0.0f, 0L, wceVar, 0);
                wceVar.w(false);
            } else {
                wceVar.F0(-658018675);
                wceVar.w(false);
            }
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new r4s((Object) oozVar, function0, (b4e) function1, (Object) cxzVar, i, (byte) 20);
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0153  */
    /* JADX WARN: Code duplicated, block: B:104:0x0184  */
    /* JADX WARN: Code duplicated, block: B:107:0x01bb  */
    /* JADX WARN: Code duplicated, block: B:108:0x01bf  */
    /* JADX WARN: Code duplicated, block: B:111:0x020f  */
    /* JADX WARN: Code duplicated, block: B:112:0x0213  */
    /* JADX WARN: Code duplicated, block: B:115:0x0227  */
    /* JADX WARN: Code duplicated, block: B:116:0x0229  */
    /* JADX WARN: Code duplicated, block: B:119:0x0230 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:120:0x0232  */
    /* JADX WARN: Code duplicated, block: B:123:0x0237  */
    /* JADX WARN: Code duplicated, block: B:125:0x023b  */
    /* JADX WARN: Code duplicated, block: B:129:0x024a  */
    /* JADX WARN: Code duplicated, block: B:133:0x0266  */
    /* JADX WARN: Code duplicated, block: B:134:0x0268  */
    /* JADX WARN: Code duplicated, block: B:137:0x026f A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:140:0x0277  */
    /* JADX WARN: Code duplicated, block: B:143:0x0296  */
    /* JADX WARN: Code duplicated, block: B:144:0x029d  */
    /* JADX WARN: Code duplicated, block: B:147:0x02d7  */
    /* JADX WARN: Code duplicated, block: B:148:0x0308  */
    /* JADX WARN: Code duplicated, block: B:150:0x0311  */
    /* JADX WARN: Code duplicated, block: B:152:0x0343  */
    /* JADX WARN: Code duplicated, block: B:154:0x0348  */
    /* JADX WARN: Code duplicated, block: B:156:0x03a6  */
    /* JADX WARN: Code duplicated, block: B:158:0x03ae  */
    /* JADX WARN: Code duplicated, block: B:160:0x03b2  */
    /* JADX WARN: Code duplicated, block: B:162:0x03b6  */
    /* JADX WARN: Code duplicated, block: B:165:0x03c5  */
    /* JADX WARN: Code duplicated, block: B:167:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:44:0x0084  */
    /* JADX WARN: Code duplicated, block: B:47:0x0089  */
    /* JADX WARN: Code duplicated, block: B:49:0x008c  */
    /* JADX WARN: Code duplicated, block: B:51:0x0094  */
    /* JADX WARN: Code duplicated, block: B:52:0x0097  */
    /* JADX WARN: Code duplicated, block: B:56:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:57:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:60:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:62:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:63:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:66:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:68:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:70:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:73:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:74:0x00da  */
    /* JADX WARN: Code duplicated, block: B:77:0x00e1 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:78:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:81:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:83:0x0103  */
    /* JADX WARN: Code duplicated, block: B:89:0x0110 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:90:0x0112  */
    /* JADX WARN: Code duplicated, block: B:92:0x0116  */
    /* JADX WARN: Code duplicated, block: B:94:0x0131  */
    /* JADX WARN: Code duplicated, block: B:95:0x0139  */
    /* JADX WARN: Code duplicated, block: B:98:0x014b  */
    public static final void c(fxz fxzVar, t2v t2vVar, ooz oozVar, Function0 function0, o7l o7lVar, Function0 function1, rk5 rk5Var, int i, int i2) {
        int i3;
        int i4;
        int i5;
        int i6;
        boolean z;
        ooz oozVar2;
        wce wceVar;
        o7l o7lVar2;
        Function0 function2;
        f6s f6sVarE;
        l7l l7lVar;
        o7l o7lVar3;
        pk5 pk5Var;
        Function0 function3;
        boolean z2;
        Object objO0;
        int i7;
        boolean z3;
        Object objO1;
        p2v p2vVar;
        String str;
        apy apyVar;
        Object objO2;
        vuh vuhVar;
        boolean z4;
        Object objO3;
        bx8 bx8Var;
        boolean z5;
        Object objO4;
        boolean z6;
        z7g z7gVar;
        wce wceVar2;
        Function0 function4;
        boolean z7;
        Object objO5;
        fxzVar.getClass();
        t2vVar.getClass();
        oozVar.getClass();
        function0.getClass();
        wce wceVar3 = (wce) rk5Var;
        wceVar3.H0(-1493487682);
        if ((i & 6) == 0) {
            i3 = (wceVar3.h(fxzVar) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= wceVar3.h(t2vVar) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= wceVar3.h(oozVar) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= wceVar3.j(function0) ? 2048 : 1024;
        }
        int i8 = i2 & 16;
        if (i8 == 0) {
            if ((i & 24576) == 0) {
                i3 |= wceVar3.h(o7lVar) ? 16384 : 8192;
            }
            i4 = i2 & 32;
            if (i4 != 0) {
                if ((196608 & i) == 0) {
                    if (wceVar3.j(function1)) {
                        i5 = 131072;
                    } else {
                        i5 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
                    }
                    i3 |= i5;
                }
                i6 = i3;
                if ((74899 & i6) != 74898) {
                    z = true;
                } else {
                    z = false;
                }
                if (wceVar3.t0(i6 & 1, z)) {
                    l7lVar = l7l.b;
                    if (i8 != 0) {
                        o7lVar3 = l7lVar;
                    } else {
                        o7lVar3 = o7lVar;
                    }
                    pk5Var = qk5.a;
                    if (i4 != 0) {
                        objO5 = wceVar3.o0();
                        if (objO5 == pk5Var) {
                            objO5 = new e3z((byte) 18);
                            wceVar3.R0(objO5);
                        }
                        function3 = (Function0) objO5;
                    } else {
                        function3 = function1;
                    }
                    if ((i6 & SyslogConstants.LOG_ALERT) == 32) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    objO0 = wceVar3.o0();
                    if (z2 || objO0 == pk5Var) {
                        objO0 = pqw.b(new h0x(t2vVar, (byte) 16));
                        wceVar3.R0(objO0);
                    }
                    w5x w5xVar = (w5x) objO0;
                    i7 = i6 >> 3;
                    z3 = (((i7 & 14) ^ 6) <= 4 && wceVar3.h(t2vVar)) || (i7 & 6) == 4;
                    objO1 = wceVar3.o0();
                    if (z3 || objO1 == pk5Var) {
                        if (t2vVar instanceof s2v) {
                            s2v s2vVar = (s2v) t2vVar;
                            cpy cpyVar = s2vVar.a;
                            String str2 = s2vVar.b;
                            o7l o7lVarH0 = ut3.H0(l7lVar, 0.0f, 16.0f, 1);
                            zfx.a.getClass();
                            mx8 mx8Var = mx8.a;
                            ex8 ex8Var = ex8.f;
                            str = s2vVar.d;
                            if (str != null) {
                                apyVar = new apy(str);
                            } else {
                                apyVar = null;
                            }
                            p2vVar = new p2v(cpyVar, str2, cpyVar, cpyVar, o7lVarH0, ex8Var, apyVar);
                        } else {
                            if (!t2vVar.equals(r2v.a)) {
                                k530.a();
                                return;
                            }
                            p2vVar = new p2v(new apy(""), "", new apy("No search box"), new apy("No search box"), null, SyslogConstants.LOG_ALERT);
                        }
                        objO1 = p2vVar;
                        wceVar3.R0(objO1);
                    }
                    p2v p2vVar2 = (p2v) objO1;
                    objO2 = wceVar3.o0();
                    if (objO2 == pk5Var) {
                        objO2 = new fmy((byte) 29);
                        wceVar3.R0(objO2);
                    }
                    o7l o7lVarC = yhv.c(o7lVar3, false, (Function1) objO2);
                    x05 x05VarA = v05.a(al6.d, jy9.o, wceVar3, 0);
                    int iHashCode = Long.hashCode(wceVar3.T);
                    q2q q2qVarP = wceVar3.p();
                    o7l o7lVarF = e78.F(wceVar3, o7lVarC);
                    jk5.j0.getClass();
                    vuhVar = ik5.b;
                    wceVar3.J0();
                    if (wceVar3.S) {
                        wceVar3.o(vuhVar);
                    } else {
                        wceVar3.U0();
                    }
                    wa1 wa1Var = ik5.g;
                    h7z.f(wceVar3, x05VarA, wa1Var);
                    wa1 wa1Var2 = ik5.f;
                    h7z.f(wceVar3, q2qVarP, wa1Var2);
                    Integer numValueOf = Integer.valueOf(iHashCode);
                    wa1 wa1Var3 = ik5.j;
                    h7z.b(wceVar3, numValueOf, wa1Var3);
                    qa0 qa0Var = ik5.k;
                    h7z.e(wceVar3, qa0Var);
                    wa1 wa1Var4 = ik5.d;
                    h7z.f(wceVar3, o7lVarF, wa1Var4);
                    o7l o7lVar4 = o7lVar3;
                    idu iduVarA = hdu.a(new j42(8.0f, true, new b31((byte) 25)), jy9.m, wceVar3, 54);
                    int iHashCode2 = Long.hashCode(wceVar3.T);
                    q2q q2qVarP2 = wceVar3.p();
                    o7l o7lVarF2 = e78.F(wceVar3, l7lVar);
                    wceVar3.J0();
                    if (wceVar3.S) {
                        wceVar3.o(vuhVar);
                    } else {
                        wceVar3.U0();
                    }
                    h7z.f(wceVar3, iduVarA, wa1Var);
                    h7z.f(wceVar3, q2qVarP2, wa1Var2);
                    u.A(iHashCode2, wceVar3, wa1Var3, wceVar3, qa0Var);
                    h7z.f(wceVar3, o7lVarF2, wa1Var4);
                    if ((i6 & 14) == 4) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    objO3 = wceVar3.o0();
                    if (z4 || objO3 == pk5Var) {
                        if (!(fxzVar instanceof cxz) || (fxzVar instanceof dxz)) {
                            zfx.a.getClass();
                            mx8 mx8Var2 = mx8.a;
                            bx8Var = bx8.k;
                        } else if (!(fxzVar instanceof exz)) {
                            k530.a();
                            return;
                        } else {
                            zfx.a.getClass();
                            mx8 mx8Var3 = mx8.a;
                            bx8Var = bx8.D;
                        }
                        objO3 = bx8Var;
                        wceVar3.R0(objO3);
                    }
                    x8g x8gVar = (x8g) objO3;
                    vlf vlfVar = vlf.j;
                    a8g a8gVar = a8g.SMALL;
                    if ((i6 & 896) == 256) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    objO4 = wceVar3.o0();
                    if (z5 || objO4 == pk5Var) {
                        jxw jxwVar = new jxw(0, oozVar, ooz.class, "onBackClick", "onBackClick()V", 0, (byte) 23);
                        wceVar3.R0(jxwVar);
                        objO4 = jxwVar;
                    }
                    dfh dfhVar = (dfh) objO4;
                    z6 = fxzVar instanceof cxz;
                    if (z6) {
                        z7gVar = (z7g) function0.invoke();
                    } else {
                        z7gVar = x7g.b;
                    }
                    vlfVar.x(x8gVar, uq50.d0(wceVar3, R.string.button_back_content_description), uq50.d0(wceVar3, R.string.button_back_on_click_label), e78.T(a930.P(l7lVar, 180.0f), "trail_details_back_button"), false, a8gVar, null, z7gVar, (Function0) dfhVar, wceVar3, 16976896, 80);
                    wceVar2 = wceVar3;
                    if (z6) {
                        wceVar2.F0(18494456);
                        Function0 function5 = function3;
                        b(oozVar, function0, function5, (cxz) fxzVar, wceVar2, (i7 & 896) | 6 | (i7 & SyslogConstants.LOG_ALERT) | ((i6 >> 6) & 7168) | ((i6 << 12) & 57344));
                        oozVar2 = oozVar;
                        function4 = function5;
                        wceVar2.w(false);
                        Unit unit = Unit.a;
                        z7 = true;
                    } else {
                        oozVar2 = oozVar;
                        function4 = function3;
                        if (fxzVar instanceof dxz) {
                            wceVar2.F0(573762324);
                            vlf vlfVar2 = vlf.u;
                            bpy bpyVar = ((dxz) fxzVar).a;
                            riy riyVar = riy.Size200;
                            mx8 mx8Var4 = zfx.a;
                            vlfVar2.y(bpyVar, null, null, l29.d, riyVar, null, null, 0, 0, null, wceVar2, 24576, 0, 998);
                            wceVar2 = wceVar2;
                            wceVar2.w(false);
                            Unit unit2 = Unit.a;
                        } else {
                            if (fxzVar instanceof exz) {
                                throw yjx.p(wceVar2, 18491913, false);
                            }
                            wceVar2.F0(18528572);
                            wceVar2.w(false);
                            Unit unit3 = Unit.a;
                        }
                        z7 = true;
                    }
                    wceVar2.w(z7);
                    wce wceVar4 = wceVar2;
                    j740.b(y05.a, ((Boolean) w5xVar.getValue()).booleanValue(), null, bpa.p(3, null).a(bpa.e(null, null, 15)), bpa.t(3, null).a(bpa.l(null, null, 15)), null, szr.K(-1198797684, wceVar2, new x9w(p2vVar2, oozVar2, (byte) 9)), wceVar4, 1600518, 18);
                    wceVar = wceVar4;
                    wceVar.w(true);
                    function2 = function4;
                    o7lVar2 = o7lVar4;
                } else {
                    oozVar2 = oozVar;
                    wceVar = wceVar3;
                    wceVar.w0();
                    o7lVar2 = o7lVar;
                    function2 = function1;
                }
                f6sVarE = wceVar.E();
                if (f6sVarE != null) {
                    f6sVarE.d = new zr(fxzVar, t2vVar, oozVar2, function0, o7lVar2, function2, i, i2, (byte) 11);
                }
            }
            i3 |= 196608;
            i6 = i3;
            if ((74899 & i6) != 74898) {
                z = true;
            } else {
                z = false;
            }
            if (wceVar3.t0(i6 & 1, z)) {
                l7lVar = l7l.b;
                if (i8 != 0) {
                    o7lVar3 = l7lVar;
                } else {
                    o7lVar3 = o7lVar;
                }
                pk5Var = qk5.a;
                if (i4 != 0) {
                    objO5 = wceVar3.o0();
                    if (objO5 == pk5Var) {
                        objO5 = new e3z((byte) 18);
                        wceVar3.R0(objO5);
                    }
                    function3 = (Function0) objO5;
                } else {
                    function3 = function1;
                }
                if ((i6 & SyslogConstants.LOG_ALERT) == 32) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                objO0 = wceVar3.o0();
                if (z2) {
                    objO0 = pqw.b(new h0x(t2vVar, (byte) 16));
                    wceVar3.R0(objO0);
                } else {
                    objO0 = pqw.b(new h0x(t2vVar, (byte) 16));
                    wceVar3.R0(objO0);
                }
                w5x w5xVar2 = (w5x) objO0;
                i7 = i6 >> 3;
                if (((i7 & 14) ^ 6) <= 4) {
                }
                objO1 = wceVar3.o0();
                if (z3) {
                    if (t2vVar instanceof s2v) {
                        s2v s2vVar2 = (s2v) t2vVar;
                        cpy cpyVar2 = s2vVar2.a;
                        String str3 = s2vVar2.b;
                        o7l o7lVarH1 = ut3.H0(l7lVar, 0.0f, 16.0f, 1);
                        zfx.a.getClass();
                        mx8 mx8Var5 = mx8.a;
                        ex8 ex8Var2 = ex8.f;
                        str = s2vVar2.d;
                        if (str != null) {
                            apyVar = new apy(str);
                        } else {
                            apyVar = null;
                        }
                        p2vVar = new p2v(cpyVar2, str3, cpyVar2, cpyVar2, o7lVarH1, ex8Var2, apyVar);
                    } else {
                        if (!t2vVar.equals(r2v.a)) {
                            k530.a();
                            return;
                        }
                        p2vVar = new p2v(new apy(""), "", new apy("No search box"), new apy("No search box"), null, SyslogConstants.LOG_ALERT);
                    }
                    objO1 = p2vVar;
                    wceVar3.R0(objO1);
                } else {
                    if (t2vVar instanceof s2v) {
                        s2v s2vVar3 = (s2v) t2vVar;
                        cpy cpyVar3 = s2vVar3.a;
                        String str4 = s2vVar3.b;
                        o7l o7lVarH2 = ut3.H0(l7lVar, 0.0f, 16.0f, 1);
                        zfx.a.getClass();
                        mx8 mx8Var6 = mx8.a;
                        ex8 ex8Var3 = ex8.f;
                        str = s2vVar3.d;
                        if (str != null) {
                            apyVar = new apy(str);
                        } else {
                            apyVar = null;
                        }
                        p2vVar = new p2v(cpyVar3, str4, cpyVar3, cpyVar3, o7lVarH2, ex8Var3, apyVar);
                    } else {
                        if (!t2vVar.equals(r2v.a)) {
                            k530.a();
                            return;
                        }
                        p2vVar = new p2v(new apy(""), "", new apy("No search box"), new apy("No search box"), null, SyslogConstants.LOG_ALERT);
                    }
                    objO1 = p2vVar;
                    wceVar3.R0(objO1);
                }
                p2v p2vVar3 = (p2v) objO1;
                objO2 = wceVar3.o0();
                if (objO2 == pk5Var) {
                    objO2 = new fmy((byte) 29);
                    wceVar3.R0(objO2);
                }
                o7l o7lVarC2 = yhv.c(o7lVar3, false, (Function1) objO2);
                x05 x05VarA2 = v05.a(al6.d, jy9.o, wceVar3, 0);
                int iHashCode3 = Long.hashCode(wceVar3.T);
                q2q q2qVarP3 = wceVar3.p();
                o7l o7lVarF3 = e78.F(wceVar3, o7lVarC2);
                jk5.j0.getClass();
                vuhVar = ik5.b;
                wceVar3.J0();
                if (wceVar3.S) {
                    wceVar3.o(vuhVar);
                } else {
                    wceVar3.U0();
                }
                wa1 wa1Var5 = ik5.g;
                h7z.f(wceVar3, x05VarA2, wa1Var5);
                wa1 wa1Var6 = ik5.f;
                h7z.f(wceVar3, q2qVarP3, wa1Var6);
                Integer numValueOf2 = Integer.valueOf(iHashCode3);
                wa1 wa1Var7 = ik5.j;
                h7z.b(wceVar3, numValueOf2, wa1Var7);
                qa0 qa0Var2 = ik5.k;
                h7z.e(wceVar3, qa0Var2);
                wa1 wa1Var8 = ik5.d;
                h7z.f(wceVar3, o7lVarF3, wa1Var8);
                o7l o7lVar5 = o7lVar3;
                idu iduVarA2 = hdu.a(new j42(8.0f, true, new b31((byte) 25)), jy9.m, wceVar3, 54);
                int iHashCode4 = Long.hashCode(wceVar3.T);
                q2q q2qVarP4 = wceVar3.p();
                o7l o7lVarF4 = e78.F(wceVar3, l7lVar);
                wceVar3.J0();
                if (wceVar3.S) {
                    wceVar3.o(vuhVar);
                } else {
                    wceVar3.U0();
                }
                h7z.f(wceVar3, iduVarA2, wa1Var5);
                h7z.f(wceVar3, q2qVarP4, wa1Var6);
                u.A(iHashCode4, wceVar3, wa1Var7, wceVar3, qa0Var2);
                h7z.f(wceVar3, o7lVarF4, wa1Var8);
                if ((i6 & 14) == 4) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                objO3 = wceVar3.o0();
                if (z4) {
                    if (!(fxzVar instanceof cxz)) {
                        zfx.a.getClass();
                        mx8 mx8Var7 = mx8.a;
                        bx8Var = bx8.k;
                    } else if (!(fxzVar instanceof exz)) {
                        k530.a();
                        return;
                    } else {
                        zfx.a.getClass();
                        mx8 mx8Var8 = mx8.a;
                        bx8Var = bx8.D;
                    }
                    objO3 = bx8Var;
                    wceVar3.R0(objO3);
                } else {
                    if (!(fxzVar instanceof cxz)) {
                        zfx.a.getClass();
                        mx8 mx8Var9 = mx8.a;
                        bx8Var = bx8.k;
                    } else if (!(fxzVar instanceof exz)) {
                        k530.a();
                        return;
                    } else {
                        zfx.a.getClass();
                        mx8 mx8Var10 = mx8.a;
                        bx8Var = bx8.D;
                    }
                    objO3 = bx8Var;
                    wceVar3.R0(objO3);
                }
                x8g x8gVar2 = (x8g) objO3;
                vlf vlfVar3 = vlf.j;
                a8g a8gVar2 = a8g.SMALL;
                if ((i6 & 896) == 256) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                objO4 = wceVar3.o0();
                if (z5) {
                    jxw jxwVar2 = new jxw(0, oozVar, ooz.class, "onBackClick", "onBackClick()V", 0, (byte) 23);
                    wceVar3.R0(jxwVar2);
                    objO4 = jxwVar2;
                } else {
                    jxw jxwVar3 = new jxw(0, oozVar, ooz.class, "onBackClick", "onBackClick()V", 0, (byte) 23);
                    wceVar3.R0(jxwVar3);
                    objO4 = jxwVar3;
                }
                dfh dfhVar2 = (dfh) objO4;
                z6 = fxzVar instanceof cxz;
                if (z6) {
                    z7gVar = (z7g) function0.invoke();
                } else {
                    z7gVar = x7g.b;
                }
                vlfVar3.x(x8gVar2, uq50.d0(wceVar3, R.string.button_back_content_description), uq50.d0(wceVar3, R.string.button_back_on_click_label), e78.T(a930.P(l7lVar, 180.0f), "trail_details_back_button"), false, a8gVar2, null, z7gVar, (Function0) dfhVar2, wceVar3, 16976896, 80);
                wceVar2 = wceVar3;
                if (z6) {
                    wceVar2.F0(18494456);
                    Function0 function6 = function3;
                    b(oozVar, function0, function6, (cxz) fxzVar, wceVar2, (i7 & 896) | 6 | (i7 & SyslogConstants.LOG_ALERT) | ((i6 >> 6) & 7168) | ((i6 << 12) & 57344));
                    oozVar2 = oozVar;
                    function4 = function6;
                    wceVar2.w(false);
                    Unit unit4 = Unit.a;
                    z7 = true;
                } else {
                    oozVar2 = oozVar;
                    function4 = function3;
                    if (fxzVar instanceof dxz) {
                        wceVar2.F0(573762324);
                        vlf vlfVar4 = vlf.u;
                        bpy bpyVar2 = ((dxz) fxzVar).a;
                        riy riyVar2 = riy.Size200;
                        mx8 mx8Var11 = zfx.a;
                        vlfVar4.y(bpyVar2, null, null, l29.d, riyVar2, null, null, 0, 0, null, wceVar2, 24576, 0, 998);
                        wceVar2 = wceVar2;
                        wceVar2.w(false);
                        Unit unit5 = Unit.a;
                    } else {
                        if (fxzVar instanceof exz) {
                            throw yjx.p(wceVar2, 18491913, false);
                        }
                        wceVar2.F0(18528572);
                        wceVar2.w(false);
                        Unit unit6 = Unit.a;
                    }
                    z7 = true;
                }
                wceVar2.w(z7);
                wce wceVar5 = wceVar2;
                j740.b(y05.a, ((Boolean) w5xVar2.getValue()).booleanValue(), null, bpa.p(3, null).a(bpa.e(null, null, 15)), bpa.t(3, null).a(bpa.l(null, null, 15)), null, szr.K(-1198797684, wceVar2, new x9w(p2vVar3, oozVar2, (byte) 9)), wceVar5, 1600518, 18);
                wceVar = wceVar5;
                wceVar.w(true);
                function2 = function4;
                o7lVar2 = o7lVar5;
            } else {
                oozVar2 = oozVar;
                wceVar = wceVar3;
                wceVar.w0();
                o7lVar2 = o7lVar;
                function2 = function1;
            }
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new zr(fxzVar, t2vVar, oozVar2, function0, o7lVar2, function2, i, i2, (byte) 11);
            }
        }
        i3 |= 24576;
        i4 = i2 & 32;
        if (i4 != 0) {
            if ((196608 & i) == 0) {
                if (wceVar3.j(function1)) {
                    i5 = 131072;
                } else {
                    i5 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
                }
                i3 |= i5;
            }
            i6 = i3;
            if ((74899 & i6) != 74898) {
                z = true;
            } else {
                z = false;
            }
            if (wceVar3.t0(i6 & 1, z)) {
                l7lVar = l7l.b;
                if (i8 != 0) {
                    o7lVar3 = l7lVar;
                } else {
                    o7lVar3 = o7lVar;
                }
                pk5Var = qk5.a;
                if (i4 != 0) {
                    objO5 = wceVar3.o0();
                    if (objO5 == pk5Var) {
                        objO5 = new e3z((byte) 18);
                        wceVar3.R0(objO5);
                    }
                    function3 = (Function0) objO5;
                } else {
                    function3 = function1;
                }
                if ((i6 & SyslogConstants.LOG_ALERT) == 32) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                objO0 = wceVar3.o0();
                if (z2) {
                    objO0 = pqw.b(new h0x(t2vVar, (byte) 16));
                    wceVar3.R0(objO0);
                } else {
                    objO0 = pqw.b(new h0x(t2vVar, (byte) 16));
                    wceVar3.R0(objO0);
                }
                w5x w5xVar3 = (w5x) objO0;
                i7 = i6 >> 3;
                if (((i7 & 14) ^ 6) <= 4) {
                }
                objO1 = wceVar3.o0();
                if (z3) {
                    if (t2vVar instanceof s2v) {
                        s2v s2vVar4 = (s2v) t2vVar;
                        cpy cpyVar4 = s2vVar4.a;
                        String str5 = s2vVar4.b;
                        o7l o7lVarH3 = ut3.H0(l7lVar, 0.0f, 16.0f, 1);
                        zfx.a.getClass();
                        mx8 mx8Var12 = mx8.a;
                        ex8 ex8Var4 = ex8.f;
                        str = s2vVar4.d;
                        if (str != null) {
                            apyVar = new apy(str);
                        } else {
                            apyVar = null;
                        }
                        p2vVar = new p2v(cpyVar4, str5, cpyVar4, cpyVar4, o7lVarH3, ex8Var4, apyVar);
                    } else {
                        if (!t2vVar.equals(r2v.a)) {
                            k530.a();
                            return;
                        }
                        p2vVar = new p2v(new apy(""), "", new apy("No search box"), new apy("No search box"), null, SyslogConstants.LOG_ALERT);
                    }
                    objO1 = p2vVar;
                    wceVar3.R0(objO1);
                } else {
                    if (t2vVar instanceof s2v) {
                        s2v s2vVar5 = (s2v) t2vVar;
                        cpy cpyVar5 = s2vVar5.a;
                        String str6 = s2vVar5.b;
                        o7l o7lVarH4 = ut3.H0(l7lVar, 0.0f, 16.0f, 1);
                        zfx.a.getClass();
                        mx8 mx8Var13 = mx8.a;
                        ex8 ex8Var5 = ex8.f;
                        str = s2vVar5.d;
                        if (str != null) {
                            apyVar = new apy(str);
                        } else {
                            apyVar = null;
                        }
                        p2vVar = new p2v(cpyVar5, str6, cpyVar5, cpyVar5, o7lVarH4, ex8Var5, apyVar);
                    } else {
                        if (!t2vVar.equals(r2v.a)) {
                            k530.a();
                            return;
                        }
                        p2vVar = new p2v(new apy(""), "", new apy("No search box"), new apy("No search box"), null, SyslogConstants.LOG_ALERT);
                    }
                    objO1 = p2vVar;
                    wceVar3.R0(objO1);
                }
                p2v p2vVar4 = (p2v) objO1;
                objO2 = wceVar3.o0();
                if (objO2 == pk5Var) {
                    objO2 = new fmy((byte) 29);
                    wceVar3.R0(objO2);
                }
                o7l o7lVarC3 = yhv.c(o7lVar3, false, (Function1) objO2);
                x05 x05VarA3 = v05.a(al6.d, jy9.o, wceVar3, 0);
                int iHashCode5 = Long.hashCode(wceVar3.T);
                q2q q2qVarP5 = wceVar3.p();
                o7l o7lVarF5 = e78.F(wceVar3, o7lVarC3);
                jk5.j0.getClass();
                vuhVar = ik5.b;
                wceVar3.J0();
                if (wceVar3.S) {
                    wceVar3.o(vuhVar);
                } else {
                    wceVar3.U0();
                }
                wa1 wa1Var9 = ik5.g;
                h7z.f(wceVar3, x05VarA3, wa1Var9);
                wa1 wa1Var10 = ik5.f;
                h7z.f(wceVar3, q2qVarP5, wa1Var10);
                Integer numValueOf3 = Integer.valueOf(iHashCode5);
                wa1 wa1Var11 = ik5.j;
                h7z.b(wceVar3, numValueOf3, wa1Var11);
                qa0 qa0Var3 = ik5.k;
                h7z.e(wceVar3, qa0Var3);
                wa1 wa1Var12 = ik5.d;
                h7z.f(wceVar3, o7lVarF5, wa1Var12);
                o7l o7lVar6 = o7lVar3;
                idu iduVarA3 = hdu.a(new j42(8.0f, true, new b31((byte) 25)), jy9.m, wceVar3, 54);
                int iHashCode6 = Long.hashCode(wceVar3.T);
                q2q q2qVarP6 = wceVar3.p();
                o7l o7lVarF6 = e78.F(wceVar3, l7lVar);
                wceVar3.J0();
                if (wceVar3.S) {
                    wceVar3.o(vuhVar);
                } else {
                    wceVar3.U0();
                }
                h7z.f(wceVar3, iduVarA3, wa1Var9);
                h7z.f(wceVar3, q2qVarP6, wa1Var10);
                u.A(iHashCode6, wceVar3, wa1Var11, wceVar3, qa0Var3);
                h7z.f(wceVar3, o7lVarF6, wa1Var12);
                if ((i6 & 14) == 4) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                objO3 = wceVar3.o0();
                if (z4) {
                    if (!(fxzVar instanceof cxz)) {
                        zfx.a.getClass();
                        mx8 mx8Var14 = mx8.a;
                        bx8Var = bx8.k;
                    } else if (!(fxzVar instanceof exz)) {
                        k530.a();
                        return;
                    } else {
                        zfx.a.getClass();
                        mx8 mx8Var15 = mx8.a;
                        bx8Var = bx8.D;
                    }
                    objO3 = bx8Var;
                    wceVar3.R0(objO3);
                } else {
                    if (!(fxzVar instanceof cxz)) {
                        zfx.a.getClass();
                        mx8 mx8Var16 = mx8.a;
                        bx8Var = bx8.k;
                    } else if (!(fxzVar instanceof exz)) {
                        k530.a();
                        return;
                    } else {
                        zfx.a.getClass();
                        mx8 mx8Var17 = mx8.a;
                        bx8Var = bx8.D;
                    }
                    objO3 = bx8Var;
                    wceVar3.R0(objO3);
                }
                x8g x8gVar3 = (x8g) objO3;
                vlf vlfVar5 = vlf.j;
                a8g a8gVar3 = a8g.SMALL;
                if ((i6 & 896) == 256) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                objO4 = wceVar3.o0();
                if (z5) {
                    jxw jxwVar4 = new jxw(0, oozVar, ooz.class, "onBackClick", "onBackClick()V", 0, (byte) 23);
                    wceVar3.R0(jxwVar4);
                    objO4 = jxwVar4;
                } else {
                    jxw jxwVar5 = new jxw(0, oozVar, ooz.class, "onBackClick", "onBackClick()V", 0, (byte) 23);
                    wceVar3.R0(jxwVar5);
                    objO4 = jxwVar5;
                }
                dfh dfhVar3 = (dfh) objO4;
                z6 = fxzVar instanceof cxz;
                if (z6) {
                    z7gVar = (z7g) function0.invoke();
                } else {
                    z7gVar = x7g.b;
                }
                vlfVar5.x(x8gVar3, uq50.d0(wceVar3, R.string.button_back_content_description), uq50.d0(wceVar3, R.string.button_back_on_click_label), e78.T(a930.P(l7lVar, 180.0f), "trail_details_back_button"), false, a8gVar3, null, z7gVar, (Function0) dfhVar3, wceVar3, 16976896, 80);
                wceVar2 = wceVar3;
                if (z6) {
                    wceVar2.F0(18494456);
                    Function0 function7 = function3;
                    b(oozVar, function0, function7, (cxz) fxzVar, wceVar2, (i7 & 896) | 6 | (i7 & SyslogConstants.LOG_ALERT) | ((i6 >> 6) & 7168) | ((i6 << 12) & 57344));
                    oozVar2 = oozVar;
                    function4 = function7;
                    wceVar2.w(false);
                    Unit unit7 = Unit.a;
                    z7 = true;
                } else {
                    oozVar2 = oozVar;
                    function4 = function3;
                    if (fxzVar instanceof dxz) {
                        wceVar2.F0(573762324);
                        vlf vlfVar6 = vlf.u;
                        bpy bpyVar3 = ((dxz) fxzVar).a;
                        riy riyVar3 = riy.Size200;
                        mx8 mx8Var18 = zfx.a;
                        vlfVar6.y(bpyVar3, null, null, l29.d, riyVar3, null, null, 0, 0, null, wceVar2, 24576, 0, 998);
                        wceVar2 = wceVar2;
                        wceVar2.w(false);
                        Unit unit8 = Unit.a;
                    } else {
                        if (fxzVar instanceof exz) {
                            throw yjx.p(wceVar2, 18491913, false);
                        }
                        wceVar2.F0(18528572);
                        wceVar2.w(false);
                        Unit unit9 = Unit.a;
                    }
                    z7 = true;
                }
                wceVar2.w(z7);
                wce wceVar6 = wceVar2;
                j740.b(y05.a, ((Boolean) w5xVar3.getValue()).booleanValue(), null, bpa.p(3, null).a(bpa.e(null, null, 15)), bpa.t(3, null).a(bpa.l(null, null, 15)), null, szr.K(-1198797684, wceVar2, new x9w(p2vVar4, oozVar2, (byte) 9)), wceVar6, 1600518, 18);
                wceVar = wceVar6;
                wceVar.w(true);
                function2 = function4;
                o7lVar2 = o7lVar6;
            } else {
                oozVar2 = oozVar;
                wceVar = wceVar3;
                wceVar.w0();
                o7lVar2 = o7lVar;
                function2 = function1;
            }
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new zr(fxzVar, t2vVar, oozVar2, function0, o7lVar2, function2, i, i2, (byte) 11);
            }
        }
        i3 |= 196608;
        i6 = i3;
        if ((74899 & i6) != 74898) {
            z = true;
        } else {
            z = false;
        }
        if (wceVar3.t0(i6 & 1, z)) {
            l7lVar = l7l.b;
            if (i8 != 0) {
                o7lVar3 = l7lVar;
            } else {
                o7lVar3 = o7lVar;
            }
            pk5Var = qk5.a;
            if (i4 != 0) {
                objO5 = wceVar3.o0();
                if (objO5 == pk5Var) {
                    objO5 = new e3z((byte) 18);
                    wceVar3.R0(objO5);
                }
                function3 = (Function0) objO5;
            } else {
                function3 = function1;
            }
            if ((i6 & SyslogConstants.LOG_ALERT) == 32) {
                z2 = true;
            } else {
                z2 = false;
            }
            objO0 = wceVar3.o0();
            if (z2) {
                objO0 = pqw.b(new h0x(t2vVar, (byte) 16));
                wceVar3.R0(objO0);
            } else {
                objO0 = pqw.b(new h0x(t2vVar, (byte) 16));
                wceVar3.R0(objO0);
            }
            w5x w5xVar4 = (w5x) objO0;
            i7 = i6 >> 3;
            if (((i7 & 14) ^ 6) <= 4) {
            }
            objO1 = wceVar3.o0();
            if (z3) {
                if (t2vVar instanceof s2v) {
                    s2v s2vVar6 = (s2v) t2vVar;
                    cpy cpyVar6 = s2vVar6.a;
                    String str7 = s2vVar6.b;
                    o7l o7lVarH5 = ut3.H0(l7lVar, 0.0f, 16.0f, 1);
                    zfx.a.getClass();
                    mx8 mx8Var19 = mx8.a;
                    ex8 ex8Var6 = ex8.f;
                    str = s2vVar6.d;
                    if (str != null) {
                        apyVar = new apy(str);
                    } else {
                        apyVar = null;
                    }
                    p2vVar = new p2v(cpyVar6, str7, cpyVar6, cpyVar6, o7lVarH5, ex8Var6, apyVar);
                } else {
                    if (!t2vVar.equals(r2v.a)) {
                        k530.a();
                        return;
                    }
                    p2vVar = new p2v(new apy(""), "", new apy("No search box"), new apy("No search box"), null, SyslogConstants.LOG_ALERT);
                }
                objO1 = p2vVar;
                wceVar3.R0(objO1);
            } else {
                if (t2vVar instanceof s2v) {
                    s2v s2vVar7 = (s2v) t2vVar;
                    cpy cpyVar7 = s2vVar7.a;
                    String str8 = s2vVar7.b;
                    o7l o7lVarH6 = ut3.H0(l7lVar, 0.0f, 16.0f, 1);
                    zfx.a.getClass();
                    mx8 mx8Var110 = mx8.a;
                    ex8 ex8Var7 = ex8.f;
                    str = s2vVar7.d;
                    if (str != null) {
                        apyVar = new apy(str);
                    } else {
                        apyVar = null;
                    }
                    p2vVar = new p2v(cpyVar7, str8, cpyVar7, cpyVar7, o7lVarH6, ex8Var7, apyVar);
                } else {
                    if (!t2vVar.equals(r2v.a)) {
                        k530.a();
                        return;
                    }
                    p2vVar = new p2v(new apy(""), "", new apy("No search box"), new apy("No search box"), null, SyslogConstants.LOG_ALERT);
                }
                objO1 = p2vVar;
                wceVar3.R0(objO1);
            }
            p2v p2vVar5 = (p2v) objO1;
            objO2 = wceVar3.o0();
            if (objO2 == pk5Var) {
                objO2 = new fmy((byte) 29);
                wceVar3.R0(objO2);
            }
            o7l o7lVarC4 = yhv.c(o7lVar3, false, (Function1) objO2);
            x05 x05VarA4 = v05.a(al6.d, jy9.o, wceVar3, 0);
            int iHashCode7 = Long.hashCode(wceVar3.T);
            q2q q2qVarP7 = wceVar3.p();
            o7l o7lVarF7 = e78.F(wceVar3, o7lVarC4);
            jk5.j0.getClass();
            vuhVar = ik5.b;
            wceVar3.J0();
            if (wceVar3.S) {
                wceVar3.o(vuhVar);
            } else {
                wceVar3.U0();
            }
            wa1 wa1Var13 = ik5.g;
            h7z.f(wceVar3, x05VarA4, wa1Var13);
            wa1 wa1Var14 = ik5.f;
            h7z.f(wceVar3, q2qVarP7, wa1Var14);
            Integer numValueOf4 = Integer.valueOf(iHashCode7);
            wa1 wa1Var15 = ik5.j;
            h7z.b(wceVar3, numValueOf4, wa1Var15);
            qa0 qa0Var4 = ik5.k;
            h7z.e(wceVar3, qa0Var4);
            wa1 wa1Var16 = ik5.d;
            h7z.f(wceVar3, o7lVarF7, wa1Var16);
            o7l o7lVar7 = o7lVar3;
            idu iduVarA4 = hdu.a(new j42(8.0f, true, new b31((byte) 25)), jy9.m, wceVar3, 54);
            int iHashCode8 = Long.hashCode(wceVar3.T);
            q2q q2qVarP8 = wceVar3.p();
            o7l o7lVarF8 = e78.F(wceVar3, l7lVar);
            wceVar3.J0();
            if (wceVar3.S) {
                wceVar3.o(vuhVar);
            } else {
                wceVar3.U0();
            }
            h7z.f(wceVar3, iduVarA4, wa1Var13);
            h7z.f(wceVar3, q2qVarP8, wa1Var14);
            u.A(iHashCode8, wceVar3, wa1Var15, wceVar3, qa0Var4);
            h7z.f(wceVar3, o7lVarF8, wa1Var16);
            if ((i6 & 14) == 4) {
                z4 = true;
            } else {
                z4 = false;
            }
            objO3 = wceVar3.o0();
            if (z4) {
                if (!(fxzVar instanceof cxz)) {
                    zfx.a.getClass();
                    mx8 mx8Var111 = mx8.a;
                    bx8Var = bx8.k;
                } else if (!(fxzVar instanceof exz)) {
                    k530.a();
                    return;
                } else {
                    zfx.a.getClass();
                    mx8 mx8Var112 = mx8.a;
                    bx8Var = bx8.D;
                }
                objO3 = bx8Var;
                wceVar3.R0(objO3);
            } else {
                if (!(fxzVar instanceof cxz)) {
                    zfx.a.getClass();
                    mx8 mx8Var113 = mx8.a;
                    bx8Var = bx8.k;
                } else if (!(fxzVar instanceof exz)) {
                    k530.a();
                    return;
                } else {
                    zfx.a.getClass();
                    mx8 mx8Var114 = mx8.a;
                    bx8Var = bx8.D;
                }
                objO3 = bx8Var;
                wceVar3.R0(objO3);
            }
            x8g x8gVar4 = (x8g) objO3;
            vlf vlfVar7 = vlf.j;
            a8g a8gVar4 = a8g.SMALL;
            if ((i6 & 896) == 256) {
                z5 = true;
            } else {
                z5 = false;
            }
            objO4 = wceVar3.o0();
            if (z5) {
                jxw jxwVar6 = new jxw(0, oozVar, ooz.class, "onBackClick", "onBackClick()V", 0, (byte) 23);
                wceVar3.R0(jxwVar6);
                objO4 = jxwVar6;
            } else {
                jxw jxwVar7 = new jxw(0, oozVar, ooz.class, "onBackClick", "onBackClick()V", 0, (byte) 23);
                wceVar3.R0(jxwVar7);
                objO4 = jxwVar7;
            }
            dfh dfhVar4 = (dfh) objO4;
            z6 = fxzVar instanceof cxz;
            if (z6) {
                z7gVar = (z7g) function0.invoke();
            } else {
                z7gVar = x7g.b;
            }
            vlfVar7.x(x8gVar4, uq50.d0(wceVar3, R.string.button_back_content_description), uq50.d0(wceVar3, R.string.button_back_on_click_label), e78.T(a930.P(l7lVar, 180.0f), "trail_details_back_button"), false, a8gVar4, null, z7gVar, (Function0) dfhVar4, wceVar3, 16976896, 80);
            wceVar2 = wceVar3;
            if (z6) {
                wceVar2.F0(18494456);
                Function0 function8 = function3;
                b(oozVar, function0, function8, (cxz) fxzVar, wceVar2, (i7 & 896) | 6 | (i7 & SyslogConstants.LOG_ALERT) | ((i6 >> 6) & 7168) | ((i6 << 12) & 57344));
                oozVar2 = oozVar;
                function4 = function8;
                wceVar2.w(false);
                Unit unit10 = Unit.a;
                z7 = true;
            } else {
                oozVar2 = oozVar;
                function4 = function3;
                if (fxzVar instanceof dxz) {
                    wceVar2.F0(573762324);
                    vlf vlfVar8 = vlf.u;
                    bpy bpyVar4 = ((dxz) fxzVar).a;
                    riy riyVar4 = riy.Size200;
                    mx8 mx8Var115 = zfx.a;
                    vlfVar8.y(bpyVar4, null, null, l29.d, riyVar4, null, null, 0, 0, null, wceVar2, 24576, 0, 998);
                    wceVar2 = wceVar2;
                    wceVar2.w(false);
                    Unit unit11 = Unit.a;
                } else {
                    if (fxzVar instanceof exz) {
                        throw yjx.p(wceVar2, 18491913, false);
                    }
                    wceVar2.F0(18528572);
                    wceVar2.w(false);
                    Unit unit12 = Unit.a;
                }
                z7 = true;
            }
            wceVar2.w(z7);
            wce wceVar7 = wceVar2;
            j740.b(y05.a, ((Boolean) w5xVar4.getValue()).booleanValue(), null, bpa.p(3, null).a(bpa.e(null, null, 15)), bpa.t(3, null).a(bpa.l(null, null, 15)), null, szr.K(-1198797684, wceVar2, new x9w(p2vVar5, oozVar2, (byte) 9)), wceVar7, 1600518, 18);
            wceVar = wceVar7;
            wceVar.w(true);
            function2 = function4;
            o7lVar2 = o7lVar7;
        } else {
            oozVar2 = oozVar;
            wceVar = wceVar3;
            wceVar.w0();
            o7lVar2 = o7lVar;
            function2 = function1;
        }
        f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new zr(fxzVar, t2vVar, oozVar2, function0, o7lVar2, function2, i, i2, (byte) 11);
        }
    }
}
