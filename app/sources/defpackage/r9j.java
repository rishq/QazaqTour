package defpackage;

import android.content.ContentResolver;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.AssetFileDescriptor;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.ParcelFileDescriptor;
import android.util.Base64;
import android.view.View;
import androidx.compose.runtime.b;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import ch.qos.logback.core.net.SyslogConstants;
import com.alltrails.alltrails.R;
import com.bumptech.glide.a;
import com.bumptech.glide.integration.okhttp3.OkHttpGlideModule;
import com.facebook.AccessToken;
import io.ktor.utils.io.ByteChannelKt;
import io.netty.channel.AdaptiveRecvByteBufAllocator;
import io.netty.handler.codec.http.HttpConstants;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.URL;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.WeakHashMap;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.h;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.text.c;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public abstract class r9j {
    public static final void A(l9z l9zVar, final Function1 function1, Function1 function2, Function0 function0, Function0 function3, Function1 function4, final Function0 function5, o7l o7lVar, rk5 rk5Var, int i) {
        int i2;
        Function0 function6;
        wce wceVar;
        yp8 yp8Var;
        uhl uhlVar;
        boolean z;
        Continuation continuation;
        kif kifVar;
        Object lhyVar;
        Continuation continuation2;
        yp8 yp8Var2;
        l9z l9zVar2;
        Integer num;
        uhl uhlVar2;
        boolean z2;
        hb1 hb1Var;
        final l9z l9zVar3 = l9zVar;
        Function1 function7 = function1;
        vlf vlfVar = vlf.t;
        l9zVar3.getClass();
        tfg tfgVar = l9zVar3.a;
        function7.getClass();
        function2.getClass();
        function0.getClass();
        function3.getClass();
        function4.getClass();
        function5.getClass();
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(-1980836467);
        if ((i & 6) == 0) {
            i2 = (wceVar2.h(l9zVar3) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar2.j(function7) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= wceVar2.j(function2) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= wceVar2.j(function0) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= wceVar2.j(function3) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= wceVar2.j(function4) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
        }
        if ((i & 1572864) == 0) {
            i2 |= wceVar2.j(function5) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288;
        }
        if ((i & 12582912) == 0) {
            i2 |= wceVar2.h(o7lVar) ? 8388608 : 4194304;
        }
        if (wceVar2.t0(i2 & 1, (i2 & 4793491) != 4793490)) {
            boolean z3 = Build.VERSION.SDK_INT >= 31;
            kif kifVar2 = (kif) wceVar2.n(lm5.l);
            int i3 = i2 & 14;
            boolean z4 = i3 == 4;
            Object objO0 = wceVar2.o0();
            pk5 pk5Var = qk5.a;
            if (z4 || objO0 == pk5Var) {
                objO0 = new h0x(l9zVar3, (byte) 18);
                wceVar2.R0(objO0);
            }
            yp8 yp8VarB = k0p.b(0, 0, 3, wceVar2, (Function0) objO0);
            Object objO1 = wceVar2.o0();
            if (objO1 == pk5Var) {
                objO1 = b.d(Boolean.FALSE, vlfVar);
                wceVar2.R0(objO1);
            }
            uhl uhlVar3 = (uhl) objO1;
            Object objO2 = wceVar2.o0();
            if (objO2 == pk5Var) {
                objO2 = b.d(Boolean.FALSE, vlfVar);
                wceVar2.R0(objO2);
            }
            uhl uhlVar4 = (uhl) objO2;
            int i4 = i2;
            Object objO3 = wceVar2.o0();
            if (objO3 == pk5Var) {
                objO3 = b.d(Boolean.FALSE, vlfVar);
                wceVar2.R0(objO3);
            }
            uhl uhlVar5 = (uhl) objO3;
            Object objO4 = wceVar2.o0();
            if (objO4 == pk5Var) {
                objO4 = cn3.a(0.0f);
                wceVar2.R0(objO4);
            }
            hb1 hb1Var2 = (hb1) objO4;
            Object objO5 = wceVar2.o0();
            if (objO5 == pk5Var) {
                objO5 = cn3.a(0.0f);
                wceVar2.R0(objO5);
            }
            final hb1 hb1Var3 = (hb1) objO5;
            boolean z5 = l9zVar3.d;
            boolean z6 = l9zVar3.c.c;
            int i5 = l9zVar3.b;
            o8z o8zVar = (o8z) CollectionsKt.W(i5, tfgVar);
            String str = o8zVar != null ? o8zVar.a.c : null;
            boolean zH = wceVar2.h(yp8VarB);
            int i6 = i4 & SyslogConstants.LOG_ALERT;
            boolean z7 = zH | (i6 == 32);
            Object objO6 = wceVar2.o0();
            if (z7 || objO6 == pk5Var) {
                yp8Var = yp8VarB;
                uhlVar = uhlVar3;
                z = false;
                lhy lhyVar2 = new lhy(yp8Var, function1, uhlVar, null, HttpConstants.CR);
                continuation = null;
                wceVar2.R0(lhyVar2);
                objO6 = lhyVar2;
            } else {
                yp8Var = yp8VarB;
                uhlVar = uhlVar3;
                z = false;
                continuation = null;
            }
            isg.k(wceVar2, yp8Var, (Function2) objO6);
            Integer numValueOf = Integer.valueOf(i5);
            boolean zH2 = wceVar2.h(yp8Var) | (i3 == 4 ? true : z) | wceVar2.j(kifVar2) | (i6 == 32 ? true : z);
            Object objO7 = wceVar2.o0();
            if (zH2 || objO7 == pk5Var) {
                kifVar = kifVar2;
                yp8 yp8Var3 = yp8Var;
                wxo wxoVar = new wxo((Object) uhlVar, (Object) yp8Var3, (Object) l9zVar3, (Object) kifVar, (Object) function1, (Continuation) null, (byte) 17);
                yp8Var = yp8Var3;
                wceVar2.R0(wxoVar);
                objO7 = wxoVar;
            } else {
                kifVar = kifVar2;
            }
            isg.l(yp8Var, tfgVar, numValueOf, (Function2) objO7, wceVar2);
            Boolean boolValueOf = Boolean.valueOf((boolean) r31);
            Integer numValueOf2 = Integer.valueOf(i5);
            boolean zH3 = wceVar2.h(yp8Var) | (i3 == 4 ? true : z) | wceVar2.j(kifVar);
            Object objO8 = wceVar2.o0();
            if (zH3 || objO8 == pk5Var) {
                yp8 yp8Var4 = yp8Var;
                kif kifVar3 = kifVar;
                continuation2 = continuation;
                lhyVar = new lhy(yp8Var4, l9zVar, kifVar3, continuation2, (byte) 14);
                yp8Var2 = yp8Var4;
                l9zVar2 = l9zVar;
                wceVar2.R0(lhyVar);
            } else {
                lhyVar = objO8;
                yp8Var2 = yp8Var;
                continuation2 = continuation;
                l9zVar2 = l9zVar;
            }
            isg.l(yp8Var2, boolValueOf, numValueOf2, (Function2) lhyVar, wceVar2);
            Object objO9 = wceVar2.o0();
            if (objO9 == pk5Var) {
                objO9 = b.d(Boolean.FALSE, vlfVar);
                wceVar2.R0(objO9);
            }
            uhl uhlVar6 = (uhl) objO9;
            Object objO10 = wceVar2.o0();
            if (objO10 == pk5Var) {
                objO10 = new b000(uhlVar6, (byte) 3);
                wceVar2.R0(objO10);
            }
            zvz.o(yp8Var2, (Function0) objO10, wceVar2, 48);
            Object objO11 = wceVar2.o0();
            if (objO11 == pk5Var) {
                objO11 = b.d(Boolean.FALSE, vlfVar);
                wceVar2.R0(objO11);
            }
            uhl uhlVar7 = (uhl) objO11;
            Boolean boolValueOf2 = Boolean.valueOf(z6);
            boolean z8 = i3 == 4 ? true : z;
            Object objO12 = wceVar2.o0();
            if (z8 || objO12 == pk5Var) {
                objO12 = new h7x(l9zVar2, uhlVar7, continuation2, (byte) 21);
                wceVar2.R0(objO12);
            }
            isg.k(wceVar2, boolValueOf2, (Function2) objO12);
            if (((Boolean) uhlVar7.getValue()).booleanValue() || ((Boolean) uhlVar6.getValue()).booleanValue()) {
                wceVar2.F0(1754312009);
                Object objO13 = wceVar2.o0();
                if (objO13 == pk5Var) {
                    objO13 = new sqw();
                    wceVar2.R0(objO13);
                }
                sqw sqwVar = (sqw) objO13;
                u7e u7eVar = (u7e) wceVar2.n(q5j.a);
                l8i l8iVar = (l8i) wceVar2.n(AndroidCompositionLocals_androidKt.getLocalLifecycleOwner());
                isg.f(l8iVar, new iae(u7eVar, l8iVar, sqwVar, function2, (byte) 4), wceVar2);
                isg.k(wceVar2, yp8Var2, new lhy(yp8Var2, sqwVar, continuation2, l9zVar2));
                wceVar2.w(z);
            } else {
                wceVar2.F0(1754508053);
                wceVar2.w(z);
            }
            Boolean boolValueOf3 = Boolean.valueOf(z5);
            Integer numValueOf3 = Integer.valueOf(i5);
            boolean z9 = (i6 == 32 ? true : z) | (i3 == 4 ? true : z) | ((i4 & 57344) == 16384 ? true : z) | ((i4 & 458752) == 131072 ? true : z);
            Object objO14 = wceVar2.o0();
            if (z9 || objO14 == pk5Var) {
                num = numValueOf3;
                uhlVar2 = uhlVar5;
                fu fuVar = new fu((Object) l9zVar2, (Object) function1, (Object) function3, (Object) function4, (Object) uhlVar4, (Object) uhlVar2, (Continuation) null, (byte) 20);
                wceVar2.R0(fuVar);
                objO14 = fuVar;
            } else {
                num = numValueOf3;
                uhlVar2 = uhlVar5;
            }
            isg.m(boolValueOf3, num, (Function2) objO14, wceVar2);
            Boolean bool = (Boolean) uhlVar2.getValue();
            bool.getClass();
            boolean zJ = wceVar2.j(hb1Var3) | wceVar2.j(hb1Var2);
            Object objO15 = wceVar2.o0();
            if (zJ || objO15 == pk5Var) {
                z2 = z3;
                objO15 = new djq(uhlVar2, z2, hb1Var3, hb1Var2, (Continuation) null);
                hb1Var = hb1Var2;
                wceVar2.R0(objO15);
            } else {
                hb1Var = hb1Var2;
                z2 = z3;
            }
            isg.k(wceVar2, bool, (Function2) objO15);
            boolean z10 = !z5;
            l9zVar3 = l9zVar;
            final uhl uhlVar8 = uhlVar2;
            final boolean z11 = z2;
            final hb1 hb1Var4 = hb1Var;
            final String str2 = str;
            function7 = function1;
            ln1.c(yp8Var2, o7lVar, null, null, 2, 0.0f, null, null, z10, null, null, null, null, szr.K(-1020778964, wceVar2, new a4e() { // from class: d800
                @Override // defpackage.a4e
                public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                    Bitmap bitmapT;
                    vlf vlfVar2 = vlf.t;
                    int iIntValue = ((Integer) obj2).intValue();
                    rk5 rk5Var2 = (rk5) obj3;
                    int iIntValue2 = ((Integer) obj4).intValue();
                    ((wzo) obj).getClass();
                    if ((iIntValue2 & 48) == 0) {
                        iIntValue2 |= ((wce) rk5Var2).f(iIntValue) ? 32 : 16;
                    }
                    boolean z12 = false;
                    wce wceVar3 = (wce) rk5Var2;
                    if (wceVar3.t0(iIntValue2 & 1, (iIntValue2 & 145) != 144)) {
                        Object objO16 = wceVar3.o0();
                        pk5 pk5Var2 = qk5.a;
                        if (objO16 == pk5Var2) {
                            objO16 = b.d(Boolean.FALSE, vlfVar2);
                            wceVar3.R0(objO16);
                        }
                        uhl uhlVar9 = (uhl) objO16;
                        l9z l9zVar4 = l9zVar3;
                        boolean z13 = l9zVar4.b == iIntValue;
                        Object objO17 = wceVar3.o0();
                        if (objO17 == pk5Var2) {
                            objO17 = b.b(0);
                            wceVar3.R0(objO17);
                        }
                        hqw hqwVar = (hqw) objO17;
                        Object objO18 = wceVar3.o0();
                        if (objO18 == pk5Var2) {
                            objO18 = b.d(null, vlfVar2);
                            wceVar3.R0(objO18);
                        }
                        uhl uhlVar10 = (uhl) objO18;
                        pcg pcgVar = new pcg((Context) wceVar3.n(AndroidCompositionLocals_androidKt.b));
                        pcgVar.c = ((o8z) l9zVar4.a.b.get(iIntValue)).a.a;
                        Integer numValueOf4 = Integer.valueOf(hqwVar.g());
                        pnj pnjVar = pcgVar.p;
                        if (pnjVar == null) {
                            pnjVar = new pnj((byte) 1);
                            pcgVar.p = pnjVar;
                        }
                        pnjVar.a.put("retry_hash", new k3p(numValueOf4));
                        rcg rcgVarA = pcgVar.a();
                        Object objO19 = wceVar3.o0();
                        if (objO19 == pk5Var2) {
                            String str3 = str2;
                            if (str3 != null) {
                                byte[] bArrDecode = Base64.decode(str3, 0);
                                bArrDecode.getClass();
                                bitmapT = wgj.T(bArrDecode);
                            } else {
                                bitmapT = null;
                            }
                            objO19 = b.d(bitmapT, vlfVar2);
                            wceVar3.R0(objO19);
                        }
                        uhl uhlVar11 = (uhl) objO19;
                        o7l o7lVarD = phw.d(l7l.b, 1.0f);
                        if (((Boolean) uhlVar9.getValue()).booleanValue() && z13) {
                            z12 = true;
                        }
                        o7l o7lVarV = a930.v(cm60.D(o7lVarD, z12, null, 14), null, function5, 3);
                        gh5 gh5VarK = szr.K(1811969605, wceVar3, new zf(uhlVar11, (byte) 11));
                        gh5 gh5VarK2 = szr.K(941341099, wceVar3, new n7q(z11, hb1Var4, uhlVar10, uhlVar8, hb1Var3));
                        Function1 function8 = function1;
                        gh5 gh5VarK3 = szr.K(-504910641, wceVar3, new fr(function8, hqwVar, (byte) 24));
                        boolean zI = wceVar3.i(z13) | wceVar3.h(function8);
                        Object objO20 = wceVar3.o0();
                        if (zI || objO20 == pk5Var2) {
                            objO20 = new ni7((byte) 2, function8, z13);
                            wceVar3.R0(objO20);
                        }
                        Function1 function9 = (Function1) objO20;
                        boolean zI2 = wceVar3.i(z13) | wceVar3.h(l9zVar4) | wceVar3.h(function8);
                        Object objO21 = wceVar3.o0();
                        if (zI2 || objO21 == pk5Var2) {
                            u81 u81Var = new u81(z13, (Object) l9zVar4, (Object) function8, uhlVar9, (byte) 10);
                            wceVar3.R0(u81Var);
                            objO21 = u81Var;
                        }
                        thj.s(rcgVarA, null, o7lVarV, gh5VarK, gh5VarK2, gh5VarK3, function9, (Function1) objO21, null, null, wceVar3, 1794096, 0, 130568);
                    } else {
                        wceVar3.w0();
                    }
                    return Unit.a;
                }
            }), wceVar2, ((i4 >> 18) & SyslogConstants.LOG_ALERT) | 24576, 24576, 16108);
            wceVar = wceVar2;
            if (!((Boolean) uhlVar8.getValue()).booleanValue() || l9zVar3.f) {
                function6 = function0;
                wceVar.F0(1759694229);
                wceVar.w(z);
            } else {
                wceVar.F0(1759404968);
                float fFloatValue = ((Number) hb1Var4.e()).floatValue();
                boolean z12 = (i6 == 32 ? true : z) | ((i4 & 7168) != 2048 ? z : true);
                Object objO16 = wceVar.o0();
                if (z12 || objO16 == pk5Var) {
                    function6 = function0;
                    objO16 = new p07(function7, function6, (byte) 12);
                    wceVar.R0(objO16);
                } else {
                    function6 = function0;
                }
                B(fFloatValue, (Function0) objO16, l9zVar3.e, wceVar, z);
                wceVar.w(z);
            }
        } else {
            function6 = function0;
            wceVar = wceVar2;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new p94(l9zVar3, function7, function2, function6, function3, function4, function5, o7lVar, i);
        }
    }

    public static final void B(float f, Function0 function0, i1r i1rVar, rk5 rk5Var, int i) {
        function0.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-740313491);
        int i2 = (wceVar.e(f) ? 4 : 2) | i | (wceVar.j(function0) ? 32 : 16) | (wceVar.f(i1rVar.ordinal()) ? 256 : 128);
        if (wceVar.t0(i2 & 1, (i2 & 147) != 146)) {
            fos.j(new bpy(R.string.gallery_unlock_tour_title), new bpy(R.string.gallery_unlock_tour_cta), i1rVar, function0, a930.k(l7l.b, f), null, wceVar, (i2 & 896) | ((i2 << 6) & 7168), 32);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new jq3(f, (Object) function0, (Object) i1rVar, i, (byte) 8);
        }
    }

    public static final void C(int i, rk5 rk5Var, o7l o7lVar, Function0 function0) {
        function0.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1325345372);
        int i2 = i | (wceVar.j(function0) ? 4 : 2) | (wceVar.h(o7lVar) ? 32 : 16);
        if (wceVar.t0(i2 & 1, (i2 & 19) != 18)) {
            ja3 ja3Var = jy9.m;
            zfx.b.getClass();
            j42 j42Var = new j42(y29.D, true, new b31((byte) 25));
            o7l o7lVarF0 = ut3.F0(androidx.compose.foundation.b.c(yg8.n(hzg.i(phw.e(o7lVar, 1.0f), pwt.b(16.0f)), ay8.d.d(wceVar), bb20.k), false, uq50.d0(wceVar, R.string.accessibility_trip_assistant_banner_click_label), null, function0, 13), y29.E);
            idu iduVarA = hdu.a(j42Var, ja3Var, wceVar, 48);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarF0);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            wa1 wa1Var = ik5.g;
            h7z.f(wceVar, iduVarA, wa1Var);
            wa1 wa1Var2 = ik5.f;
            h7z.f(wceVar, q2qVarP, wa1Var2);
            Integer numValueOf = Integer.valueOf(iHashCode);
            wa1 wa1Var3 = ik5.j;
            h7z.b(wceVar, numValueOf, wa1Var3);
            qa0 qa0Var = ik5.k;
            h7z.e(wceVar, qa0Var);
            wa1 wa1Var4 = ik5.d;
            h7z.f(wceVar, o7lVarF, wa1Var4);
            b2p b2pVarO0 = cn3.o0(2131232786, wceVar, 0);
            l7l l7lVar = l7l.b;
            oo3.h(b2pVarO0, null, phw.n(l7lVar, 60.0f), null, null, 0.0f, null, wceVar, 440, SyslogConstants.LOG_CLOCK);
            uvh uvhVar = new uvh(1.0f, true);
            x05 x05VarA = v05.a(al6.d, jy9.o, wceVar, 0);
            int iHashCode2 = Long.hashCode(wceVar.T);
            q2q q2qVarP2 = wceVar.p();
            o7l o7lVarF2 = e78.F(wceVar, uvhVar);
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, x05VarA, wa1Var);
            h7z.f(wceVar, q2qVarP2, wa1Var2);
            u.A(iHashCode2, wceVar, wa1Var3, wceVar, qa0Var);
            h7z.f(wceVar, o7lVarF2, wa1Var4);
            vlf vlfVar = vlf.u;
            wceVar = wceVar;
            vlfVar.y(new bpy(R.string.trip_assistant_banner_title), null, null, null, riy.Size200, null, null, 2, 1, null, wceVar, 113270784, 0, 622);
            vlfVar.I(jwo.g(l7lVar, y29.A, wceVar, R.string.trip_assistant_banner_subtitle), null, null, o29.d, uiy.Size100, 2, 2, null, null, null, wceVar, 1794048, 0, 902);
            wceVar.w(true);
            ofj ofjVar = ofj.p;
            zfx.a.getClass();
            mx8 mx8Var = mx8.a;
            ofjVar.o(bx8.w, null, null, m8g.Medium, l29.d, wceVar, 3120, 4);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new pcv(function0, o7lVar, i, (byte) 6);
        }
    }

    public static final ug9 D(ug9 ug9Var, ug9 ug9Var2, hgv hgvVar, long j, kfv kfvVar) {
        ug9 ug9Var3;
        if (kfvVar != null) {
            int iCompare = hgvVar.f.compare(Long.valueOf(kfvVar.c), Long.valueOf(j));
            if (iCompare < 0) {
                ug9Var3 = ug9.BEFORE;
            } else {
                ug9Var3 = iCompare > 0 ? ug9.AFTER : ug9.ON;
            }
            if (ug9Var3 != null) {
                return ug9Var3;
            }
        }
        return shj.W(ug9Var, ug9Var2);
    }

    public static final String E(String str) {
        String strJ0 = StringsKt.j0(str, "://", "");
        String strM0 = StringsKt.m0('/', strJ0, strJ0);
        return strM0.length() == 0 ? "unknown" : strM0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void F(View view, final upt uptVar, final skt sktVar) {
        View.OnClickListener onClickListener;
        Object[] objArr = 0;
        final byte b = 1;
        if (uptVar instanceof tpt) {
            final Object[] objArr2 = objArr == true ? 1 : 0;
            onClickListener = new View.OnClickListener() { // from class: v420
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    byte b2 = objArr2;
                    upt uptVar2 = uptVar;
                    skt sktVar2 = sktVar;
                    switch (b2) {
                        case 0:
                            sktVar2.d0(((tpt) uptVar2).a);
                            break;
                        default:
                            sktVar2.w2(((spt) uptVar2).a);
                            break;
                    }
                }
            };
        } else {
            if (!(uptVar instanceof spt)) {
                k530.a();
                return;
            }
            onClickListener = ((spt) uptVar).d ? new View.OnClickListener() { // from class: v420
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    byte b2 = b;
                    upt uptVar2 = uptVar;
                    skt sktVar2 = sktVar;
                    switch (b2) {
                        case 0:
                            sktVar2.d0(((tpt) uptVar2).a);
                            break;
                        default:
                            sktVar2.w2(((spt) uptVar2).a);
                            break;
                    }
                }
            } : null;
        }
        view.setOnClickListener(onClickListener);
        view.setClickable(onClickListener != null);
        view.setFocusable(onClickListener != null);
    }

    public static e4f G(String str, AccessToken accessToken, String str2) {
        String str3;
        if (str == null) {
            return null;
        }
        String str4 = e4f.j;
        e4f e4fVarO = jq6.O(accessToken, String.format(Locale.US, "%s/app_indexing", Arrays.copyOf(new Object[]{str2}, 1)), null, null);
        Bundle bundle = e4fVarO.d;
        if (bundle == null) {
            bundle = new Bundle();
        }
        bundle.putString("tree", str);
        Context contextA = y8c.a();
        try {
            str3 = contextA.getPackageManager().getPackageInfo(contextA.getPackageName(), 0).versionName;
            str3.getClass();
        } catch (PackageManager.NameNotFoundException unused) {
            str3 = "";
        }
        bundle.putString("app_version", str3);
        bundle.putString("platform", "android");
        bundle.putString("request_type", "app_indexing");
        bundle.putString("device_session_id", us4.a());
        e4fVarO.d = bundle;
        e4fVarO.j(new mn1((byte) 2));
        return e4fVarO;
    }

    public static bqs H(a aVar, List list, kf60 kf60Var) {
        oat br3Var;
        oat ic3Var;
        byte b;
        xc3 xc3Var = aVar.c;
        lwh lwhVar = aVar.f;
        e0f e0fVar = aVar.e;
        Context applicationContext = e0fVar.getApplicationContext();
        n030 n030Var = e0fVar.g;
        bqs bqsVar = new bqs();
        sn8 sn8Var = new sn8();
        j3a j3aVar = bqsVar.g;
        synchronized (j3aVar) {
            j3aVar.a.add(sn8Var);
        }
        l1b l1bVar = new l1b();
        j3a j3aVar2 = bqsVar.g;
        synchronized (j3aVar2) {
            j3aVar2.a.add(l1bVar);
        }
        Resources resources = applicationContext.getResources();
        ArrayList arrayListE = bqsVar.e();
        er3 er3Var = new er3(applicationContext, arrayListE, xc3Var, lwhVar);
        oat bh20Var = new bh20(xc3Var, new kdw((byte) 7));
        dp9 dp9Var = new dp9(bqsVar.e(), resources.getDisplayMetrics(), xc3Var, lwhVar);
        byte b2 = 0;
        if (((Map) n030Var.b).containsKey(b0f.class)) {
            ic3Var = new cr3((byte) 1);
            br3Var = new cr3((byte) 0);
        } else {
            br3Var = new br3(dp9Var, b2);
            ic3Var = new ic3(dp9Var, lwhVar, (byte) 2);
        }
        bqsVar.d("Animation", InputStream.class, Drawable.class, new ad1(new lng(arrayListE, lwhVar, (byte) 4), (byte) 1));
        bqsVar.d("Animation", ByteBuffer.class, Drawable.class, new ad1(new lng(arrayListE, lwhVar, (byte) 4), (byte) 0));
        oat qatVar = new qat(applicationContext);
        rat kc3Var = new kc3(lwhVar);
        Bitmap.CompressFormat compressFormat = Bitmap.CompressFormat.JPEG;
        abt gsvVar = new gsv((byte) 26);
        abt fv5Var = new fv5();
        ContentResolver contentResolver = applicationContext.getContentResolver();
        bqsVar.a(ByteBuffer.class, new a0t());
        bqsVar.a(InputStream.class, new ykg((Object) lwhVar, (byte) 27));
        bqsVar.d("Bitmap", ByteBuffer.class, Bitmap.class, br3Var);
        bqsVar.d("Bitmap", InputStream.class, Bitmap.class, ic3Var);
        String str = Build.FINGERPRINT;
        if (!"robolectric".equals(str)) {
            bqsVar.d("Bitmap", ParcelFileDescriptor.class, Bitmap.class, new br3(dp9Var, (byte) 1));
        }
        bqsVar.d("Bitmap", ParcelFileDescriptor.class, Bitmap.class, bh20Var);
        bqsVar.d("Bitmap", AssetFileDescriptor.class, Bitmap.class, new bh20(xc3Var, new onu((byte) 8)));
        v6l v6lVar = nb10.b;
        bqsVar.c(Bitmap.class, Bitmap.class, v6lVar);
        bqsVar.d("Bitmap", Bitmap.class, Bitmap.class, new ewc((byte) 1));
        bqsVar.b(Bitmap.class, kc3Var);
        bqsVar.d("BitmapDrawable", ByteBuffer.class, BitmapDrawable.class, new ic3(resources, br3Var));
        bqsVar.d("BitmapDrawable", InputStream.class, BitmapDrawable.class, new ic3(resources, ic3Var));
        bqsVar.d("BitmapDrawable", ParcelFileDescriptor.class, BitmapDrawable.class, new ic3(resources, bh20Var));
        bqsVar.b(BitmapDrawable.class, new zk60(xc3Var, kc3Var, (byte) 9));
        bqsVar.d("Animation", InputStream.class, oze.class, new ccx(arrayListE, er3Var, lwhVar));
        bqsVar.d("Animation", ByteBuffer.class, oze.class, er3Var);
        bqsVar.b(oze.class, new nv5());
        bqsVar.c(g2x.class, g2x.class, v6lVar);
        bqsVar.d("Bitmap", g2x.class, Bitmap.class, new sc3(xc3Var));
        bqsVar.d("legacy_append", Uri.class, Drawable.class, qatVar);
        bqsVar.d("legacy_append", Uri.class, Bitmap.class, new ic3(qatVar, xc3Var, (byte) 1));
        bqsVar.h(new fr3((byte) 0));
        bqsVar.c(File.class, ByteBuffer.class, new nb10((byte) 3));
        bqsVar.c(File.class, InputStream.class, new pwc(new nv5()));
        bqsVar.d("legacy_append", File.class, File.class, new ewc((byte) 0));
        bqsVar.c(File.class, ParcelFileDescriptor.class, new pwc(new fv5()));
        bqsVar.c(File.class, File.class, v6lVar);
        bqsVar.h(new tng(lwhVar));
        if ("robolectric".equals(str)) {
            b = 2;
        } else {
            b = 2;
            bqsVar.h(new fr3(b));
        }
        v6l rg9Var = new rg9(applicationContext, b);
        v6l rg9Var2 = new rg9(applicationContext, (byte) 0);
        v6l rg9Var3 = new rg9(applicationContext, (byte) 1);
        Class cls = Integer.TYPE;
        bqsVar.c(cls, InputStream.class, rg9Var);
        bqsVar.c(Integer.class, InputStream.class, rg9Var);
        bqsVar.c(cls, AssetFileDescriptor.class, rg9Var2);
        bqsVar.c(Integer.class, AssetFileDescriptor.class, rg9Var2);
        bqsVar.c(cls, Drawable.class, rg9Var3);
        bqsVar.c(Integer.class, Drawable.class, rg9Var3);
        bqsVar.c(Uri.class, InputStream.class, new rg9(applicationContext, (byte) 7));
        bqsVar.c(Uri.class, AssetFileDescriptor.class, new rg9(applicationContext, (byte) 6));
        v6l watVar = new wat(resources, (byte) 2);
        v6l watVar2 = new wat(resources, (byte) 0);
        v6l watVar3 = new wat(resources, (byte) 1);
        bqsVar.c(Integer.class, Uri.class, watVar);
        bqsVar.c(cls, Uri.class, watVar);
        bqsVar.c(Integer.class, AssetFileDescriptor.class, watVar2);
        bqsVar.c(cls, AssetFileDescriptor.class, watVar2);
        bqsVar.c(Integer.class, InputStream.class, watVar3);
        bqsVar.c(cls, InputStream.class, watVar3);
        bqsVar.c(String.class, InputStream.class, new j3o((byte) 1));
        bqsVar.c(Uri.class, InputStream.class, new j3o((byte) 1));
        bqsVar.c(String.class, InputStream.class, new nb10((byte) 6));
        byte b3 = 5;
        bqsVar.c(String.class, ParcelFileDescriptor.class, new nb10(b3));
        byte b4 = 4;
        bqsVar.c(String.class, AssetFileDescriptor.class, new nb10(b4));
        bqsVar.c(Uri.class, InputStream.class, new w62(applicationContext.getAssets(), (byte) 1));
        bqsVar.c(Uri.class, AssetFileDescriptor.class, new w62(applicationContext.getAssets(), (byte) 0));
        bqsVar.c(Uri.class, InputStream.class, new rg9(applicationContext, b4));
        bqsVar.c(Uri.class, InputStream.class, new rg9(applicationContext, b3));
        if (Build.VERSION.SDK_INT >= 29) {
            bqsVar.c(Uri.class, InputStream.class, new atr(applicationContext, InputStream.class));
            bqsVar.c(Uri.class, ParcelFileDescriptor.class, new atr(applicationContext, ParcelFileDescriptor.class));
        }
        bqsVar.c(Uri.class, InputStream.class, new vp10(contentResolver, (byte) 2));
        bqsVar.c(Uri.class, ParcelFileDescriptor.class, new vp10(contentResolver, (byte) 1));
        bqsVar.c(Uri.class, AssetFileDescriptor.class, new vp10(contentResolver, (byte) 0));
        bqsVar.c(Uri.class, InputStream.class, new nb10((byte) 8));
        bqsVar.c(URL.class, InputStream.class, new nb10((byte) 7));
        bqsVar.c(Uri.class, File.class, new rg9(applicationContext, (byte) 3));
        bqsVar.c(q0f.class, InputStream.class, new j3o((byte) 2));
        bqsVar.c(byte[].class, ByteBuffer.class, new nb10((byte) 1));
        bqsVar.c(byte[].class, InputStream.class, new nb10((byte) 2));
        bqsVar.c(Uri.class, Uri.class, v6lVar);
        bqsVar.c(Drawable.class, Drawable.class, v6lVar);
        bqsVar.d("legacy_append", Drawable.class, Drawable.class, new ewc((byte) 2));
        bqsVar.i(Bitmap.class, BitmapDrawable.class, new jc3(resources, (byte) 0));
        bqsVar.i(Bitmap.class, byte[].class, gsvVar);
        bqsVar.i(Drawable.class, byte[].class, new pl40(xc3Var, gsvVar, fv5Var, (byte) 26));
        bqsVar.i(oze.class, byte[].class, fv5Var);
        oat bh20Var2 = new bh20(xc3Var, new xpu((byte) 8));
        bqsVar.d("legacy_append", ByteBuffer.class, Bitmap.class, bh20Var2);
        bqsVar.d("legacy_append", ByteBuffer.class, BitmapDrawable.class, new ic3(resources, bh20Var2));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            OkHttpGlideModule okHttpGlideModule = (OkHttpGlideModule) it.next();
            try {
                okHttpGlideModule.a(applicationContext, aVar, bqsVar);
            } catch (AbstractMethodError e) {
                i1f.n("Attempting to register a Glide v3 module. If you see this, you or one of your dependencies may be including Glide v3 even though you're using Glide v4. You'll need to find and remove (or update) the offending dependency. The v3 module name is: ".concat(okHttpGlideModule.getClass().getName()), e);
                return null;
            }
        }
        if (kf60Var != null) {
            kf60Var.O(applicationContext, aVar, bqsVar);
        }
        return bqsVar;
    }

    public static void I(yr9 yr9Var, eny enyVar, long j, long j2, int i) {
        tel telVar = enyVar.b;
        dny dnyVar = enyVar.a;
        long jB = (i & 2) != 0 ? vz4.j : j;
        nvw nvwVar = dnyVar.b.a;
        fwv fwvVar = nvwVar.n;
        ujy ujyVar = nvwVar.m;
        vbh vbhVar = nvwVar.o;
        rt60 rt60VarB0 = yr9Var.B0();
        long jO = rt60VarB0.o();
        rt60VarB0.k().q();
        try {
            s0f s0fVar = (s0f) rt60VarB0.b;
            s0fVar.C(Float.intBitsToFloat((int) (j2 >> 32)), Float.intBitsToFloat((int) (j2 & 4294967295L)));
            if (enyVar.e() && dnyVar.f != 3) {
                long j3 = enyVar.c;
                s0fVar.m(0.0f, 0.0f, (int) (j3 >> 32), (int) (j3 & 4294967295L), 1);
            }
            ioy ioyVar = dnyVar.b;
            yl3 yl3VarR = ioyVar.a.a.r();
            if (yl3VarR == null || jB != 16) {
                k74 k74VarK = yr9Var.B0().k();
                if (jB == 16) {
                    jB = ioyVar.b();
                }
                telVar.i(k74VarK, d3j.P(jB, Float.NaN), fwvVar, ujyVar, vbhVar);
            } else {
                v5g.G(telVar, yr9Var.B0().k(), yl3VarR, Float.isNaN(Float.NaN) ? ioyVar.a.a.b() : Float.NaN, fwvVar, ujyVar, vbhVar);
            }
        } finally {
            u.D(rt60VarB0, jO);
        }
    }

    public static final nfd J(i710 i710Var, e710 e710Var, ycd ycdVar) {
        i710Var.getClass();
        return new nfd(i710Var.i, ycdVar, new d90(e710Var, null, (byte) 23));
    }

    public static final int K(long j, eny enyVar) {
        int i = (int) (4294967295L & j);
        if (Float.intBitsToFloat(i) <= 0.0f) {
            return 0;
        }
        float fIntBitsToFloat = Float.intBitsToFloat(i);
        tel telVar = enyVar.b;
        return fIntBitsToFloat >= telVar.e ? enyVar.a.a.c.length() : telVar.g(j);
    }

    public static String L(InputStream inputStream) throws IOException {
        int i;
        scj.u(inputStream, "Cannot get String from a null object");
        char[] cArr = new char[AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM];
        StringBuilder sb = new StringBuilder();
        InputStreamReader inputStreamReader = new InputStreamReader(inputStream, "UTF-8");
        do {
            try {
                i = inputStreamReader.read(cArr, 0, AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM);
                if (i > 0) {
                    sb.append(cArr, 0, i);
                }
            } catch (Throwable th) {
                try {
                    inputStreamReader.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } while (i >= 0);
        inputStreamReader.close();
        return sb.toString();
    }

    public static final boolean M(s0y s0yVar, j0y[] j0yVarArr, boolean z) {
        if (s0yVar != null) {
            for (j0y j0yVar : j0yVarArr) {
                if (c.n(j0yVar.c, s0yVar.a(), z)) {
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean N(int i) {
        int type = Character.getType(i);
        return type == 23 || type == 20 || type == 22 || type == 30 || type == 29 || type == 24 || type == 21;
    }

    public static final ypr O(boolean z, Function0 function0, float f, rk5 rk5Var, int i) {
        if ((i & 8) != 0) {
            f = 56.0f;
        }
        if (fp9.a(80.0f, 0.0f) <= 0) {
            k530.l("The refresh trigger must be greater than zero!");
            return null;
        }
        wce wceVar = (wce) rk5Var;
        Object objO0 = wceVar.o0();
        pk5 pk5Var = qk5.a;
        if (objO0 == pk5Var) {
            objO0 = isg.y(h.b, wceVar);
            wceVar.R0(objO0);
        }
        to6 to6Var = (to6) objO0;
        uhl uhlVarN0 = al6.N0(function0, wceVar);
        bls blsVar = new bls();
        bls blsVar2 = new bls();
        j39 j39Var = (j39) wceVar.n(lm5.h);
        blsVar.b = j39Var.x0(80.0f);
        blsVar2.b = j39Var.x0(f);
        boolean zH = wceVar.h(to6Var);
        Object objO1 = wceVar.o0();
        if (zH || objO1 == pk5Var) {
            objO1 = new ypr(to6Var, uhlVarN0, blsVar2.b, blsVar.b);
            wceVar.R0(objO1);
        }
        ypr yprVar = (ypr) objO1;
        boolean zJ = wceVar.j(yprVar) | wceVar.i(z) | wceVar.e(blsVar.b) | wceVar.e(blsVar2.b);
        Object objO2 = wceVar.o0();
        if (zJ || objO2 == pk5Var) {
            objO2 = new ke7(yprVar, z, blsVar, blsVar2);
            wceVar.R0(objO2);
        }
        wceVar.l0((Function0) objO2);
        return yprVar;
    }

    public static s7a P(l44 l44Var, String str, v7a v7aVar, Long l, d5a d5aVar, boolean z, s9j s9jVar, int i) {
        if ((i & 8) != 0) {
            d5aVar = d4a.c;
        }
        d5a d5aVar2 = d5aVar;
        boolean z2 = (i & 16) != 0;
        boolean z3 = (i & 32) != 0 ? false : z;
        if ((i & 64) != 0) {
            s9jVar = pvw.a;
        }
        l44Var.getClass();
        str.getClass();
        d5aVar2.getClass();
        s7a s7aVarB = l44Var.b(str, v7aVar, d5aVar2, z2, z3, s9jVar);
        return s7aVarB.k(l) ? s7aVarB : s5n.a;
    }

    public static final hht Q(vgt vgtVar, long j, Long l) {
        long j2 = vgtVar.a;
        j2l j2lVar = vgtVar.n;
        String str = j2lVar.a;
        String str2 = j2lVar.b;
        vq10 vq10Var = vgtVar.m;
        Long lValueOf = vq10Var != null ? Long.valueOf(vq10Var.a) : null;
        String str3 = vgtVar.b;
        String str4 = vgtVar.d;
        String str5 = vgtVar.c;
        String str6 = vgtVar.g;
        int i = vgtVar.h;
        jet jetVar = vgtVar.i;
        fht fhtVar = jetVar != null ? new fht(jetVar.a, jetVar.b) : null;
        z62 z62Var = vgtVar.l;
        eht ehtVar = z62Var != null ? new eht(Long.valueOf(z62Var.a), z62Var.b, z62Var.c, z62Var.d.getRawValue()) : null;
        Integer num = vgtVar.r;
        boolean z = vgtVar.s;
        String str7 = vgtVar.t;
        rrt rrtVar = vgtVar.u;
        return new hht(j, l, j2, str, str2, lValueOf, str3, str4, str5, str6, i, num, z, str7, fhtVar, ehtVar, rrtVar != null ? srt.a(rrtVar) : null);
    }

    public static int R(xb4 xb4Var, int i, int i2, int i3) {
        i150.d(Math.max(Math.max(i, i2), i3) <= 31);
        int i4 = (1 << i) - 1;
        int i5 = (1 << i2) - 1;
        zs40.a(zs40.a(i4, i5), 1 << i3);
        if (xb4Var.q() >= i) {
            int iV = xb4Var.v(i);
            if (iV == i4) {
                if (xb4Var.q() >= i2) {
                    int iV2 = xb4Var.v(i2);
                    iV += iV2;
                    if (iV2 == i5) {
                        if (xb4Var.q() >= i3) {
                            return xb4Var.v(i3) + iV;
                        }
                    }
                }
            }
            return iV;
        }
        return -1;
    }

    public static void S(xb4 xb4Var) {
        xb4Var.K(3);
        xb4Var.K(8);
        boolean zM = xb4Var.M();
        boolean zM2 = xb4Var.M();
        if (zM) {
            xb4Var.K(5);
        }
        if (zM2) {
            xb4Var.K(6);
        }
    }

    public static void T(xb4 xb4Var) {
        int iV;
        int iV2 = xb4Var.v(2);
        if (iV2 == 0) {
            xb4Var.K(6);
            return;
        }
        int iR = R(xb4Var, 5, 8, 16) + 1;
        if (iV2 == 1) {
            xb4Var.K(iR * 7);
            return;
        }
        if (iV2 == 2) {
            boolean zM = xb4Var.M();
            int i = true != zM ? 5 : 1;
            int i2 = true == zM ? 7 : 5;
            int i3 = true == zM ? 8 : 6;
            int i4 = 0;
            while (i4 < iR) {
                if (xb4Var.M()) {
                    xb4Var.K(7);
                    iV = 0;
                } else {
                    if (xb4Var.v(2) == 3 && xb4Var.v(i2) * i != 0) {
                        xb4Var.J();
                    }
                    iV = xb4Var.v(i3) * i;
                    if (iV != 0 && iV != 180) {
                        xb4Var.J();
                    }
                    xb4Var.J();
                }
                if (iV != 0 && iV != 180 && xb4Var.M()) {
                    i4++;
                }
                i4++;
            }
        }
    }

    public static final void a(cpy cpyVar, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1303315464);
        int i2 = (wceVar.h(cpyVar) ? 4 : 2) | i;
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            vlf vlfVar = vlf.u;
            viy viyVar = viy.Size50;
            mx8 mx8Var = zfx.a;
            b29 b29Var = b29.d;
            zfx.b.getClass();
            vlfVar.J(cpyVar, ut3.G0(yg8.n(hzg.i(l7l.b, pwt.b(y29.l)), yx8.d.d(wceVar), bb20.k), y29.C, y29.x), null, b29Var, viyVar, 0, 1, null, null, null, wceVar, (i2 & 14) | 1597440, 932);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new yyc(cpyVar, i, (byte) 7);
        }
    }

    public static final void b(final o7l o7lVar, long j, final gh5 gh5Var, rk5 rk5Var, final int i, final int i2) {
        int i3;
        final long jD;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-189418173);
        if ((i & 6) == 0) {
            i3 = (wceVar.h(o7lVar) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            if ((i2 & 2) == 0) {
                jD = j;
                int i4 = wceVar.g(jD) ? 32 : 16;
                i3 |= i4;
            } else {
                jD = j;
            }
            i3 |= i4;
        } else {
            jD = j;
        }
        if ((i & 384) == 0) {
            i3 |= wceVar.j(gh5Var) ? 256 : 128;
        }
        if (wceVar.t0(i3 & 1, (i3 & 147) != 146)) {
            wceVar.y0();
            if ((i & 1) != 0 && !wceVar.R()) {
                wceVar.w0();
                if ((i2 & 2) != 0) {
                    i3 &= -113;
                }
            } else if ((i2 & 2) != 0) {
                mx8 mx8Var = zfx.a;
                jD = py8.d.d(wceVar);
                i3 &= -113;
            }
            wceVar.x();
            o7l o7lVarE = phw.e(jq6.n(1.0f, o7lVar, false), 1.0f);
            mok mokVarC = rj3.c(jy9.g, false);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarE);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            wceVar.J0();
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
            gh5Var.invoke(wceVar, Integer.valueOf((i3 >> 6) & 14));
            e78.d(wceVar, yg8.n(a930.o(fk3.a.a(phw.e(phw.g(l7l.b, 32.0f), 1.0f), jy9.j)), jD, pwt.d(24.0f, 24.0f, 0.0f, 0.0f, 12)));
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new Function2() { // from class: bep
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    r9j.b(o7lVar, jD, gh5Var, (rk5) obj, p45.i0(i | 1), i2);
                    return Unit.a;
                }
            };
        }
    }

    public static final void c(yt20 yt20Var, o7l o7lVar, rk5 rk5Var, int i, int i2) {
        o7l o7lVar2;
        int i3;
        yt20Var.getClass();
        String str = yt20Var.a;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(161602540);
        int i4 = i | (wceVar.h(yt20Var) ? 4 : 2);
        int i5 = i2 & 2;
        if (i5 != 0) {
            i3 = i4 | 48;
            o7lVar2 = o7lVar;
        } else {
            o7lVar2 = o7lVar;
            i3 = i4 | (wceVar.h(o7lVar2) ? 32 : 16);
        }
        if (wceVar.t0(i3 & 1, (i3 & 19) != 18)) {
            l7l l7lVar = l7l.b;
            o7l o7lVar3 = i5 != 0 ? l7lVar : o7lVar2;
            uq4 uq4Var = (uq4) wceVar.n(lm5.e);
            String strD0 = uq50.d0(wceVar, R.string.custom_route_waypoints_copy_coordinates_on_click_label);
            String strD1 = uq50.d0(wceVar, R.string.coordinates_label);
            o7l o7lVarG0 = ut3.G0(o7lVar3, y29.G, y29.E);
            boolean zH = ((i3 & 14) == 4) | wceVar.h(strD1) | wceVar.j(uq4Var);
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (zH || objO0 == pk5Var) {
                objO0 = new ijd(strD1, yt20Var, uq4Var, (byte) 10);
                wceVar.R0(objO0);
            }
            o7l o7lVarC = androidx.compose.foundation.b.c(o7lVarG0, false, strD0, null, (Function0) objO0, 13);
            idu iduVarA = hdu.a(al6.b, jy9.m, wceVar, 54);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarC);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, iduVarA, ik5.g);
            h7z.f(wceVar, q2qVarP, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF, ik5.d);
            ofj ofjVar = ofj.p;
            mx8 mx8Var = mx8.a;
            dx8 dx8Var = dx8.f;
            mx8 mx8Var2 = zfx.a;
            ofjVar.o(dx8Var, null, null, m8g.Medium, l29.d, wceVar, 3120, 4);
            e78.d(wceVar, phw.r(l7lVar, y29.C));
            String strC0 = uq50.c0(R.string.custom_route_waypoints_copy_coordinates_content_desc, new Object[]{str}, wceVar);
            vlf vlfVar = vlf.u;
            boolean zH2 = wceVar.h(strC0);
            Object objO1 = wceVar.o0();
            if (zH2 || objO1 == pk5Var) {
                objO1 = new zac(strC0, (byte) 23);
                wceVar.R0(objO1);
            }
            vlfVar.t(new apy(str), uiy.Size200, yhv.c(l7lVar, false, (Function1) objO1), false, null, null, null, null, null, null, 0, 0, null, 0, wceVar, 48, 0, 32760);
            wceVar = wceVar;
            wceVar.w(true);
            o7lVar2 = o7lVar3;
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ia4((byte) 7, i, i2, yt20Var, o7lVar2);
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static final void d(ith ithVar, Function0 function0, o7l o7lVar, lsy lsyVar, Function0 function1, rk5 rk5Var, int i) {
        wce wceVar;
        m1r m1rVarA;
        l7l l7lVar;
        boolean z;
        boolean z2;
        String strC;
        ka3 ka3Var;
        fk3 fk3Var;
        i1r i1rVar;
        ka3 ka3Var2 = jy9.k;
        ithVar.getClass();
        function0.getClass();
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(575480998);
        int i2 = i | (wceVar2.h(ithVar) ? 4 : 2) | (wceVar2.j(function0) ? 32 : 16) | (wceVar2.h(o7lVar) ? 256 : 128) | (wceVar2.f(lsyVar == null ? -1 : lsyVar.ordinal()) ? 2048 : 1024) | (wceVar2.j(function1) ? 16384 : 8192);
        if (wceVar2.t0(i2 & 1, (i2 & 9363) != 9362)) {
            boolean z3 = ithVar instanceof eth;
            boolean z4 = ithVar instanceof fth;
            zfx.b.getClass();
            owt owtVarB = pwt.b(y29.m);
            boolean z5 = !z3;
            Object objO0 = wceVar2.o0();
            pk5 pk5Var = qk5.a;
            if (objO0 == pk5Var) {
                objO0 = u.d(wceVar2);
            }
            o7l o7lVarF = oie.F(o7lVar, z4, (lgl) objO0, null, z5, new put(0), function0);
            float f = y29.C;
            x05 x05VarA = v05.a(new j42(f, true, new b31((byte) 25)), jy9.o, wceVar2, 0);
            int iHashCode = Long.hashCode(wceVar2.T);
            q2q q2qVarP = wceVar2.p();
            o7l o7lVarF2 = e78.F(wceVar2, o7lVarF);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            wceVar2.J0();
            if (wceVar2.S) {
                wceVar2.o(vuhVar);
            } else {
                wceVar2.U0();
            }
            wa1 wa1Var = ik5.g;
            h7z.f(wceVar2, x05VarA, wa1Var);
            wa1 wa1Var2 = ik5.f;
            h7z.f(wceVar2, q2qVarP, wa1Var2);
            Integer numValueOf = Integer.valueOf(iHashCode);
            wa1 wa1Var3 = ik5.j;
            h7z.b(wceVar2, numValueOf, wa1Var3);
            qa0 qa0Var = ik5.k;
            h7z.e(wceVar2, qa0Var);
            wa1 wa1Var4 = ik5.d;
            h7z.f(wceVar2, o7lVarF2, wa1Var4);
            l7l l7lVar2 = l7l.b;
            o7l o7lVarM = uq50.m(hzg.i(phw.g(phw.e(l7lVar2, 1.0f), 72.0f), owtVarB), z4 ? 1.5f : 1.0f, ithVar.b().a(wceVar2, 0).a, owtVarB);
            ka3 ka3Var3 = jy9.c;
            mok mokVarC = rj3.c(ka3Var3, false);
            int iHashCode2 = Long.hashCode(wceVar2.T);
            q2q q2qVarP2 = wceVar2.p();
            o7l o7lVarF3 = e78.F(wceVar2, o7lVarM);
            wceVar2.J0();
            if (wceVar2.S) {
                wceVar2.o(vuhVar);
            } else {
                wceVar2.U0();
            }
            h7z.f(wceVar2, mokVarC, wa1Var);
            h7z.f(wceVar2, q2qVarP2, wa1Var2);
            u.A(iHashCode2, wceVar2, wa1Var3, wceVar2, qa0Var);
            h7z.f(wceVar2, o7lVarF3, wa1Var4);
            o3x o3xVarJ = ithVar.j();
            o7l o7lVarD = phw.d(l7lVar2, 1.0f);
            boolean zI = wceVar2.i(z3);
            Object objO1 = wceVar2.o0();
            if (zI || objO1 == pk5Var) {
                objO1 = new vj2(z3, (byte) 10);
                wceVar2.R0(objO1);
            }
            x(o3xVarJ, ln1.Z(o7lVarD, (Function1) objO1), wceVar2, 0);
            ipe ipeVarA = ithVar.a();
            hpe hpeVar = ipeVarA instanceof hpe ? (hpe) ipeVarA : null;
            if (hpeVar == null || (i1rVar = hpeVar.a) == null) {
                m1rVarA = null;
            } else {
                i1r.Companion.getClass();
                m1rVarA = h1r.a(i1rVar);
            }
            fk3 fk3Var2 = fk3.a;
            if (m1rVarA == null) {
                wceVar2.F0(-152151159);
                wceVar2.w(false);
                z2 = false;
                l7lVar = l7lVar2;
                z = true;
            } else {
                wceVar2.F0(-152151158);
                o7l o7lVarN = yg8.n(phw.n(ut3.F0(fk3Var2.a(l7lVar2, ka3Var3), f), 20.0f), vz4.c(vz4.e, 0.8f), pwt.a);
                mok mokVarC2 = rj3.c(jy9.g, false);
                int iHashCode3 = Long.hashCode(wceVar2.T);
                q2q q2qVarP3 = wceVar2.p();
                o7l o7lVarF4 = e78.F(wceVar2, o7lVarN);
                wceVar2.J0();
                if (wceVar2.S) {
                    wceVar2.o(vuhVar);
                } else {
                    wceVar2.U0();
                }
                h7z.f(wceVar2, mokVarC2, wa1Var);
                h7z.f(wceVar2, q2qVarP3, wa1Var2);
                u.A(iHashCode3, wceVar2, wa1Var3, wceVar2, qa0Var);
                h7z.f(wceVar2, o7lVarF4, wa1Var4);
                l7lVar = l7lVar2;
                m1rVarA.a(phw.n(l7lVar, 20.0f), wceVar2, 6);
                z = true;
                wceVar2.w(true);
                Unit unit = Unit.a;
                z2 = false;
                wceVar2.w(false);
            }
            if (lsyVar == null) {
                wceVar2.F0(-151633428);
                wceVar2.w(z2);
                fk3Var = fk3Var2;
                wceVar = wceVar2;
                ka3Var = ka3Var2;
            } else {
                wceVar2.F0(-151633427);
                egc egcVar = egc.z;
                cpy cpyVarN = ithVar.n();
                if (cpyVarN == null) {
                    wceVar2.F0(-1701185025);
                    wceVar2.w(z2);
                    strC = null;
                } else {
                    wceVar2.F0(-1855992254);
                    strC = cpyVarN.c(wceVar2, z2 ? 1 : 0);
                    wceVar2.w(z2);
                }
                if (strC == null) {
                    strC = "";
                }
                String str = strC;
                ka3Var = ka3Var2;
                wceVar = wceVar2;
                fk3Var = fk3Var2;
                egcVar.i(str, lsyVar == lsy.Checked ? z : false, phw.n(ut3.F0(fk3Var2.a(l7lVar, ka3Var), f), y29.G), (z3 != 0 || lsyVar == lsy.LimitReached) ? false : z, null, null, wceVar, 24576, 32);
                Unit unit2 = Unit.a;
                z2 = false;
                wceVar.w(false);
            }
            jba jbaVarC = ithVar.c();
            gba gbaVar = jbaVarC instanceof gba ? (gba) jbaVarC : null;
            if (gbaVar == null) {
                wceVar.F0(-150896837);
                wceVar.w(z2);
            } else {
                wceVar.F0(-150896836);
                hj30.j(gbaVar.a, z3, function1, ut3.F0(fk3Var.a(l7lVar, ka3Var), f), wceVar, (i2 >> 6) & 896);
                Unit unit3 = Unit.a;
                z2 = false;
                wceVar.w(false);
            }
            wceVar.w(z);
            cpy cpyVarN2 = ithVar.n();
            if (cpyVarN2 == null) {
                wceVar.F0(718814761);
                wceVar.w(z2);
            } else {
                wceVar.F0(718814762);
                wce wceVar3 = wceVar;
                vlf.u.J(cpyVarN2, null, new uhy(5), ithVar.m().f(), viy.Size100, 0, 2, null, null, null, wceVar3, 1597440, 930);
                wceVar = wceVar3;
                Unit unit4 = Unit.a;
                wceVar.w(false);
            }
            wceVar.w(z);
        } else {
            wceVar = wceVar2;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new bli(ithVar, function0, o7lVar, lsyVar, function1, i, (byte) 2);
        }
    }

    public static final void e(xvq xvqVar, Function0 function0, Function2 function2, rk5 rk5Var, int i) {
        int i2;
        wce wceVar;
        int i3;
        vlf vlfVar;
        boolean z;
        boolean z2;
        vlf vlfVar2;
        int i4;
        vlf vlfVar3 = vlf.u;
        function0.getClass();
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(1051306563);
        if ((i & 6) == 0) {
            i2 = (wceVar2.h(xvqVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar2.j(function0) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= wceVar2.j(function2) ? 256 : 128;
        }
        if (wceVar2.t0(i2 & 1, (i2 & 147) != 146)) {
            l7l l7lVar = l7l.b;
            o7l o7lVarF0 = ut3.F0(phw.e(l7lVar, 1.0f), 24.0f);
            x05 x05VarA = v05.a(al6.d, jy9.o, wceVar2, 0);
            int iHashCode = Long.hashCode(wceVar2.T);
            q2q q2qVarP = wceVar2.p();
            o7l o7lVarF = e78.F(wceVar2, o7lVarF0);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            wceVar2.J0();
            if (wceVar2.S) {
                wceVar2.o(vuhVar);
            } else {
                wceVar2.U0();
            }
            wa1 wa1Var = ik5.g;
            h7z.f(wceVar2, x05VarA, wa1Var);
            wa1 wa1Var2 = ik5.f;
            h7z.f(wceVar2, q2qVarP, wa1Var2);
            Integer numValueOf = Integer.valueOf(iHashCode);
            wa1 wa1Var3 = ik5.j;
            h7z.b(wceVar2, numValueOf, wa1Var3);
            qa0 qa0Var = ik5.k;
            h7z.e(wceVar2, qa0Var);
            wa1 wa1Var4 = ik5.d;
            h7z.f(wceVar2, o7lVarF, wa1Var4);
            if (function2 != null) {
                wceVar2.F0(1050021597);
                o7l o7lVarJ0 = ut3.J0(phw.v(phw.e(l7lVar, 1.0f), 3), 0.0f, 0.0f, 0.0f, 16.0f, 7);
                i3 = i2;
                mok mokVarC = rj3.c(jy9.c, false);
                int iHashCode2 = Long.hashCode(wceVar2.T);
                q2q q2qVarP2 = wceVar2.p();
                o7l o7lVarF2 = e78.F(wceVar2, o7lVarJ0);
                wceVar2.J0();
                vlfVar = vlfVar3;
                if (wceVar2.S) {
                    wceVar2.o(vuhVar);
                } else {
                    wceVar2.U0();
                }
                h7z.f(wceVar2, mokVarC, wa1Var);
                h7z.f(wceVar2, q2qVarP2, wa1Var2);
                u.A(iHashCode2, wceVar2, wa1Var3, wceVar2, qa0Var);
                h7z.f(wceVar2, o7lVarF2, wa1Var4);
                function2.invoke(wceVar2, Integer.valueOf((i3 >> 6) & 14));
                wceVar2.w(true);
                z = false;
                wceVar2.w(false);
            } else {
                i3 = i2;
                vlfVar = vlfVar3;
                z = false;
                wceVar2.F0(1050259925);
                wceVar2.w(false);
            }
            Integer num = xvqVar.e;
            if (num == null) {
                wceVar2.F0(1050297031);
                wceVar2.w(z);
                z2 = z;
                vlfVar2 = vlfVar;
                i4 = 32;
            } else {
                wceVar2.F0(1050297032);
                int iIntValue = num.intValue();
                z2 = z;
                vlfVar2 = vlfVar;
                i4 = 32;
                vlfVar2.y(new bpy(iIntValue), ut3.J0(l7lVar, 0.0f, 0.0f, xvqVar.j ? 16.0f : 0.0f, 0.0f, 11), null, null, riy.Size200, null, null, 0, 0, null, wceVar2, 24576, 0, 1004);
                wceVar2 = wceVar2;
                wceVar2.w(z2);
            }
            Integer num2 = xvqVar.f;
            if (num2 == null) {
                wceVar2.F0(1050621198);
                wceVar2.w(z2);
                wceVar = wceVar2;
            } else {
                wceVar2.F0(1050621199);
                wceVar = wceVar2;
                vlfVar2.C(new bpy(num2.intValue()), tiy.Size100, ut3.J0(l7lVar, 0.0f, 4.0f, 0.0f, 0.0f, 13), null, null, null, 0, 0, null, wceVar, 432, 0, 1016);
                wceVar.w(z2);
            }
            if (xvqVar.i == null && xvqVar.g == null) {
                wceVar.F0(1051315413);
                wceVar.w(z2);
            } else {
                wceVar.F0(1050963687);
                xx8 xx8Var = xvqVar.i;
                boolean z3 = xvqVar.c;
                Integer num3 = xvqVar.g;
                Integer num4 = xvqVar.h;
                boolean z4 = (i3 & SyslogConstants.LOG_ALERT) == i4 ? true : z2;
                Object objO0 = wceVar.o0();
                if (z4 || objO0 == qk5.a) {
                    objO0 = new zyp(function0, (byte) 12);
                    wceVar.R0(objO0);
                }
                q(xx8Var, z3, num3, num4, (Function0) objO0, wceVar, 0);
                wceVar.w(z2);
            }
            wceVar.w(true);
        } else {
            wceVar = wceVar2;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new j0m((Object) xvqVar, (Object) function0, (Object) function2, i, (byte) 17);
        }
    }

    public static final void f(bs bsVar, z4t z4tVar, Function1 function1, rk5 rk5Var, int i) {
        int i2;
        z4tVar.getClass();
        function1.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1694958037);
        byte b = 2;
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? wceVar.h(bsVar) : wceVar.j(bsVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar.h(z4tVar) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= wceVar.j(function1) ? 256 : 128;
        }
        if (wceVar.t0(i2 & 1, (i2 & 147) != 146)) {
            Object objO0 = wceVar.o0();
            if (objO0 == qk5.a) {
                objO0 = b.d(z4tVar instanceof y4t ? (y4t) z4tVar : null, vlf.t);
                wceVar.R0(objO0);
            }
            uhl uhlVar = (uhl) objO0;
            y4t y4tVar = z4tVar instanceof y4t ? (y4t) z4tVar : null;
            if (y4tVar != null) {
                uhlVar.setValue(y4tVar);
            }
            bsVar.d(null, null, null, null, szr.K(-1210219289, wceVar, new j37(uhlVar, function1, b)), wceVar, 24576 | ((i2 << 15) & 458752), 15);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new j0m((byte) 4, i, (Object) bsVar, (Object) z4tVar, function1);
        }
    }

    public static final void g(boolean z, boolean z2, File file, Function0 function0, Function0 function1, rk5 rk5Var, int i) {
        int i2;
        boolean z3;
        file.getClass();
        function0.getClass();
        function1.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(118200511);
        if ((i & 6) == 0) {
            i2 = (wceVar.i(z) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            z3 = z2;
            i2 |= wceVar.i(z3) ? 32 : 16;
        } else {
            z3 = z2;
        }
        if ((i & 384) == 0) {
            i2 |= wceVar.j(file) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= wceVar.j(function0) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= wceVar.j(function1) ? 16384 : 8192;
        }
        if (wceVar.t0(i2 & 1, (i2 & 9363) != 9362)) {
            d8j.e(z, function1, new iv8(new wjf(file), new z4r(new bpy(R.string.delete), new bpy(R.string.observation_delete_scan_click_action), null, z3, false)), function0, function1, wceVar, (i2 & 14) | ((i2 >> 9) & SyslogConstants.LOG_ALERT) | 512 | (i2 & 7168) | (i2 & 57344));
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ja4(z, z2, file, function0, function1, i);
        }
    }

    public static final void h(zjo zjoVar, Function1 function1, o7l o7lVar, rk5 rk5Var, int i) {
        function1.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-750496562);
        int i2 = (wceVar.h(zjoVar) ? 4 : 2) | i | (wceVar.j(function1) ? 32 : 16) | (wceVar.h(o7lVar) ? 256 : 128);
        if (wceVar.t0(i2 & 1, (i2 & 147) != 146)) {
            mx8 mx8Var = zfx.a;
            o7l o7lVarN = yg8.n(o7lVar, py8.d.d(wceVar), bb20.k);
            idu iduVarA = hdu.a(al6.f, jy9.m, wceVar, 54);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarN);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, iduVarA, ik5.g);
            h7z.f(wceVar, q2qVarP, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF, ik5.d);
            int i3 = i2 & 126;
            a3j.k(zjoVar, function1, wceVar, i3);
            aij.i(zjoVar, function1, new uvh(1.0f, true), wceVar, i3);
            x9j.l(zjoVar, function1, wceVar, i3);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new p0o((Object) zjoVar, function1, o7lVar, i, (byte) 4);
        }
    }

    public static final void i(o7l o7lVar, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1434324415);
        int i2 = i | 6;
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            bx9 bx9Var = biw.a;
            vlf.c.s(false, szr.K(-407341462, wceVar, new gsn((byte) 12)), wceVar, 48, 1);
            o7lVar = l7l.b;
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new s3n(o7lVar, i, (byte) 4);
        }
    }

    public static final void j(int i, rk5 rk5Var, o7l o7lVar, Function1 function1) {
        int i2;
        o7l o7lVar2;
        Function1 function2 = function1;
        function2.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-315951249);
        if ((i & 6) == 0) {
            i2 = i | (wceVar.j(function2) ? 4 : 2);
        } else {
            i2 = i;
        }
        int i3 = i2 | 48;
        if (wceVar.t0(i3 & 1, (i3 & 19) != 18)) {
            zfx.b.getClass();
            float f = y29.G;
            l7l l7lVar = l7l.b;
            o7l o7lVarN = yg8.n(hzg.i(phw.v(phw.e(ut3.F0(l7lVar, f), 1.0f), 3), pwt.b(y29.l)), ry8.d.d(wceVar), bb20.k);
            idu iduVarA = hdu.a(al6.h, jy9.m, wceVar, 54);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarN);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, iduVarA, ik5.g);
            h7z.f(wceVar, q2qVarP, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF, ik5.d);
            vlf vlfVar = vlf.u;
            bpy bpyVar = new bpy(R.string.scrub_bar_error_state_message);
            float f2 = y29.E;
            vlfVar.I(bpyVar, ut3.F0(l7lVar, f2), null, null, null, 0, 0, null, null, null, wceVar, 0, 0, 1020);
            wceVar.F0(104829015);
            tf1 tf1Var = new tf1();
            int iH = tf1Var.h(new nvw(0L, 0L, (grd) null, (crd) null, (drd) null, (gqd) null, (String) null, 0L, (s73) null, (xly) null, (w7j) null, 0L, ujy.c, (fwv) null, 61439));
            try {
                tf1Var.e(new bpy(R.string.scrub_bar_error_state_cta).c(wceVar, 0));
                Unit unit = Unit.a;
                tf1Var.g(iH);
                vf1 vf1VarI = tf1Var.i();
                wceVar.w(false);
                o7l o7lVarF0 = ut3.F0(l7lVar, f2);
                byte b = 4;
                boolean z = (i3 & 14) == 4;
                Object objO0 = wceVar.o0();
                if (z || objO0 == qk5.a) {
                    function2 = function1;
                    objO0 = new hxn(function2, b);
                    wceVar.R0(objO0);
                } else {
                    function2 = function1;
                }
                vlfVar.J(new toy(vf1VarI), androidx.compose.foundation.b.c(o7lVarF0, false, null, null, (Function0) objO0, 15), new uhy(6), null, viy.Size200, 0, 0, null, null, null, wceVar, 24576, 1000);
                wceVar.w(true);
                o7lVar2 = l7lVar;
            } catch (Throwable th) {
                tf1Var.g(iH);
                throw th;
            }
        } else {
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new a8o(function2, o7lVar2, i, (byte) 2);
        }
    }

    public static final void k(final hpf hpfVar, final e1i e1iVar, final long j, final Function1 function1, final y3e y3eVar, final Function0 function0, o7l o7lVar, Function2 function2, Function0 function3, rk5 rk5Var, final int i, final int i2) {
        int i3;
        Function1 function4;
        y3e y3eVar2;
        Function0 function5;
        int i4;
        Function0 function6;
        int i5;
        final o7l o7lVar2;
        final Function2 function7;
        final Function0 function8;
        Function2 function9;
        Function0 function10;
        e1iVar.getClass();
        function1.getClass();
        y3eVar.getClass();
        function0.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(590515922);
        if ((i & 6) == 0) {
            i3 = (wceVar.h(hpfVar) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i6 = i3 | (wceVar.h(e1iVar) ? 32 : 16) | (wceVar.g(j) ? 2048 : 1024);
        if ((i & 24576) == 0) {
            function4 = function1;
            i6 |= wceVar.j(function4) ? 16384 : 8192;
        } else {
            function4 = function1;
        }
        if ((196608 & i) == 0) {
            y3eVar2 = y3eVar;
            i6 |= wceVar.j(y3eVar2) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
        } else {
            y3eVar2 = y3eVar;
        }
        if ((1572864 & i) == 0) {
            function5 = function0;
            i6 |= wceVar.j(function5) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288;
        } else {
            function5 = function0;
        }
        int i7 = 12582912 | i6;
        int i8 = i2 & 256;
        if (i8 != 0) {
            i4 = i6 | 113246208;
        } else {
            i4 = i7 | (wceVar.j(function2) ? 67108864 : 33554432);
        }
        int i9 = i2 & 512;
        if (i9 != 0) {
            i5 = i4 | 805306368;
            function6 = function3;
        } else {
            function6 = function3;
            i5 = i4 | (wceVar.j(function6) ? 536870912 : 268435456);
        }
        if (wceVar.t0(i5 & 1, (306783379 & i5) != 306783378)) {
            byte b = 20;
            pk5 pk5Var = qk5.a;
            if (i8 != 0) {
                Object objO0 = wceVar.o0();
                if (objO0 == pk5Var) {
                    objO0 = new gsn(b);
                    wceVar.R0(objO0);
                }
                function9 = (Function2) objO0;
            } else {
                function9 = function2;
            }
            if (i9 != 0) {
                Object objO1 = wceVar.o0();
                if (objO1 == pk5Var) {
                    objO1 = new vpo(b);
                    wceVar.R0(objO1);
                }
                function10 = (Function0) objO1;
            } else {
                function10 = function6;
            }
            gh5 gh5VarK = szr.K(-603952194, wceVar, new yf((Object) e1iVar, (Object) function4, (Object) hpfVar, (Object) y3eVar2, (Object) function9, (Object) function10, (Object) function5, (byte) 11));
            int i10 = 390 | ((i5 >> 6) & SyslogConstants.LOG_ALERT);
            l7l l7lVar = l7l.b;
            b(l7lVar, j, gh5VarK, wceVar, i10, 0);
            o7lVar2 = l7lVar;
            function7 = function9;
            function8 = function10;
        } else {
            wceVar.w0();
            o7lVar2 = o7lVar;
            function7 = function2;
            function8 = function6;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new Function2() { // from class: cep
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    r9j.k(hpfVar, e1iVar, j, function1, y3eVar, function0, o7lVar2, function7, function8, (rk5) obj, p45.i0(i | 1), i2);
                    return Unit.a;
                }
            };
        }
    }

    public static final void l(o7l o7lVar, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1639132361);
        int i2 = i | 6;
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            l7l l7lVar = l7l.b;
            b(phw.e(l7lVar, 1.0f), 0L, psg.e, wceVar, 384, 2);
            o7lVar = l7lVar;
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new s3n(o7lVar, i, (byte) 10);
        }
    }

    /* JADX WARN: Type inference failed for: r12v14 */
    /* JADX WARN: Type inference failed for: r12v15, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r12v16 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static final void m(final izp izpVar, final boolean z, Function0 function0, final Function1 function1, Function0 function2, Function1 function3, final Function2 function4, final Function0 function5, rk5 rk5Var, int i) {
        int i2;
        final Function0 function6;
        Function1 function7;
        boolean z2;
        wce wceVar;
        o7l o7lVarB;
        ?? r12;
        final Function0 function8 = function0;
        izpVar.getClass();
        function8.getClass();
        function1.getClass();
        function2.getClass();
        function3.getClass();
        function4.getClass();
        function5.getClass();
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(405170353);
        if ((i & 6) == 0) {
            i2 = (wceVar2.h(izpVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar2.i(z) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= wceVar2.j(function8) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= wceVar2.j(function1) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            function6 = function2;
            i2 |= wceVar2.j(function6) ? 16384 : 8192;
        } else {
            function6 = function2;
        }
        if ((196608 & i) == 0) {
            function7 = function3;
            i2 |= wceVar2.j(function7) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
        } else {
            function7 = function3;
        }
        if ((1572864 & i) == 0) {
            i2 |= wceVar2.j(function4) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288;
        }
        if ((i & 12582912) == 0) {
            i2 |= wceVar2.j(function5) ? 8388608 : 4194304;
        }
        int i3 = i & 100663296;
        l7l l7lVar = l7l.b;
        if (i3 == 0) {
            i2 |= wceVar2.h(l7lVar) ? 67108864 : 33554432;
        }
        if (wceVar2.t0(i2 & 1, (i2 & 38347923) != 38347922)) {
            ks ksVarL = doj.L(z ? f7w.Expanded : f7w.MidExpanded, wceVar2, 0);
            WeakHashMap weakHashMap = p530.x;
            float fD = uq50.j(wsy.a(wceVar2).g, wceVar2).d();
            final boolean z3 = Build.VERSION.SDK_INT >= 31;
            pk5 pk5Var = qk5.a;
            if (z) {
                wceVar2.F0(1572605835);
                zfx.b.getClass();
                float f = y29.G;
                o7l o7lVarB2 = mwr.B(l7lVar, f, f, bb20.k);
                Object objO0 = wceVar2.o0();
                if (objO0 == pk5Var) {
                    objO0 = new c4p((byte) 27);
                    wceVar2.R0(objO0);
                }
                o7lVarB = yhv.b(o7lVarB2, (Function1) objO0);
                wceVar2.w(false);
            } else {
                wceVar2.F0(1572710553);
                wceVar2.w(false);
                o7lVarB = l7lVar;
            }
            chg chgVar = chg.d;
            boolean zE = wceVar2.e(fD);
            Object objO1 = wceVar2.o0();
            if (zE || objO1 == pk5Var) {
                objO1 = new x48(fD, (byte) 5);
                wceVar2.R0(objO1);
            }
            Function1 function9 = (Function1) objO1;
            int i4 = i2 & SyslogConstants.LOG_ALERT;
            int i5 = i2 & 896;
            int i6 = i2;
            boolean zH = ((i2 & 7168) == 2048) | (i5 == 256) | (i4 == 32) | wceVar2.h(o7lVarB) | ((i2 & 14) == 4) | ((i6 & 57344) == 16384) | ((i6 & 458752) == 131072) | ((i6 & 3670016) == 1048576) | ((i6 & 29360128) == 8388608);
            Object objO2 = wceVar2.o0();
            if (zH || objO2 == pk5Var) {
                final o7l o7lVar = o7lVarB;
                final Function1 function10 = function7;
                Function1 function11 = new Function1() { // from class: yyp
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        xr xrVar = (xr) obj;
                        xrVar.getClass();
                        boolean z4 = z;
                        Function0 function12 = function8;
                        byte b = 1;
                        if (!z4) {
                            xr.c(xrVar, new m9v(0.5f), new gh5(true, -1814040029, new fgp(function12, b)), 14);
                        }
                        xr.b(xrVar, new n9v(3, 0.0f), new gh5(true, 95161032, new xf(o7lVar, izpVar, function12, function6, function5, function1, function10, function4, z4, z3)), 2);
                        return Unit.a;
                    }
                };
                wceVar2.R0(function11);
                objO2 = function11;
            }
            function8 = function0;
            wceVar = wceVar2;
            z2 = z;
            chgVar.d(true, ksVarL, function8, l7lVar, null, null, null, function9, (Function1) objO2, wceVar, i5 | 6 | ((i6 >> 15) & 7168), SyslogConstants.LOG_ALERT);
            Boolean boolValueOf = Boolean.valueOf(z2);
            boolean zH2 = wceVar.h(ksVarL) | (i4 == 32);
            Object objO3 = wceVar.o0();
            if (zH2 || objO3 == pk5Var) {
                objO3 = new wq(z2, ksVarL, null, (byte) 7);
                wceVar.R0(objO3);
            }
            isg.k(wceVar, boolValueOf, (Function2) objO3);
            boolean z4 = i5 == 256;
            Object objO4 = wceVar.o0();
            if (z4 || objO4 == pk5Var) {
                r12 = 0;
                objO4 = new zyp(function8, (byte) 0);
                wceVar.R0(objO4);
            } else {
                r12 = 0;
            }
            yg8.b(r12, 1, wceVar, (Function0) objO4, r12);
        } else {
            z2 = z;
            wceVar = wceVar2;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new o14(izpVar, z2, function8, function1, function2, function3, function4, function5, i);
        }
    }

    public static final el30 n() {
        return new el30((byte) 2);
    }

    public static final void o(boolean z, int i, Integer num, Function0 function0, rk5 rk5Var, int i2) {
        int i3;
        wce wceVar;
        boolean z2;
        function0.getClass();
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(-958194038);
        if ((i2 & 6) == 0) {
            i3 = (wceVar2.i(z) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= wceVar2.f(i) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= wceVar2.h(num) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= wceVar2.j(function0) ? 2048 : 1024;
        }
        if (wceVar2.t0(i3 & 1, (i3 & 1171) != 1170)) {
            mok mokVarC = rj3.c(jy9.c, false);
            int iHashCode = Long.hashCode(wceVar2.T);
            q2q q2qVarP = wceVar2.p();
            l7l l7lVar = l7l.b;
            o7l o7lVarF = e78.F(wceVar2, l7lVar);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            wceVar2.J0();
            if (wceVar2.S) {
                wceVar2.o(vuhVar);
            } else {
                wceVar2.U0();
            }
            h7z.f(wceVar2, mokVarC, ik5.g);
            h7z.f(wceVar2, q2qVarP, ik5.f);
            h7z.b(wceVar2, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar2, ik5.k);
            h7z.f(wceVar2, o7lVarF, ik5.d);
            jy9 jy9Var = jy9.r;
            xp3 xp3Var = xp3.SMALL;
            bpy bpyVar = new bpy(i);
            bpy bpyVar2 = num != null ? new bpy(num.intValue()) : null;
            boolean z3 = (i3 & 7168) == 2048;
            Object objO0 = wceVar2.o0();
            if (z3 || objO0 == qk5.a) {
                objO0 = new zyp(function0, (byte) 9);
                wceVar2.R0(objO0);
            }
            jy9Var.E(bpyVar, bpyVar2, (Function0) objO0, null, xp3Var, false, false, null, null, 0, 0, wceVar2, 24576, 4072);
            wceVar = wceVar2;
            if (z) {
                wceVar.F0(504790615);
                z2 = true;
                chg.f.l(ln1.q0(fk3.a.a(l7lVar, jy9.d), 0.0f, -6.0f, 1), wceVar, 0);
                wceVar.w(false);
            } else {
                z2 = true;
                wceVar.F0(504981854);
                wceVar.w(false);
            }
            wceVar.w(z2);
        } else {
            wceVar = wceVar2;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new izc(z, i, num, function0, i2);
        }
    }

    public static final void p(vvq vvqVar, xvq xvqVar, o7l o7lVar, Function2 function2, Function0 function0, Function0 function1, rk5 rk5Var, int i) {
        int i2;
        wce wceVar;
        o7l o7lVar2;
        boolean z;
        l7l l7lVar;
        boolean z2;
        int i3;
        float f;
        l7l l7lVar2;
        bx8 bx8Var = bx8.D;
        ka3 ka3Var = jy9.e;
        vlf vlfVar = vlf.j;
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(-1773635000);
        if ((i & 48) == 0) {
            i2 = (wceVar2.h(xvqVar) ? 32 : 16) | i;
        } else {
            i2 = i;
        }
        int i4 = i2 | 384;
        if ((i & 3072) == 0) {
            i4 |= wceVar2.j(function2) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i4 |= wceVar2.j(function0) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i4 |= wceVar2.j(function1) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
        }
        if (wceVar2.t0(i4 & 1, (74897 & i4) != 74896)) {
            Object objO0 = wceVar2.o0();
            pk5 pk5Var = qk5.a;
            if (objO0 == pk5Var) {
                objO0 = new v3q((byte) 29);
                wceVar2.R0(objO0);
            }
            l7l l7lVar3 = l7l.b;
            o7l o7lVarC = yhv.c(l7lVar3, false, (Function1) objO0);
            vfx vfxVar = xvqVar.a;
            Integer num = xvqVar.d;
            o7l o7lVarH0 = ut3.H0(yg8.n(o7lVarC, vfxVar.a(wceVar2, 0).a, bb20.k), 0.0f, 8.0f, 1);
            mok mokVarC = rj3.c(jy9.c, false);
            int iHashCode = Long.hashCode(wceVar2.T);
            q2q q2qVarP = wceVar2.p();
            o7l o7lVarF = e78.F(wceVar2, o7lVarH0);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            wceVar2.J0();
            if (wceVar2.S) {
                wceVar2.o(vuhVar);
            } else {
                wceVar2.U0();
            }
            wa1 wa1Var = ik5.g;
            h7z.f(wceVar2, mokVarC, wa1Var);
            wa1 wa1Var2 = ik5.f;
            h7z.f(wceVar2, q2qVarP, wa1Var2);
            Integer numValueOf = Integer.valueOf(iHashCode);
            wa1 wa1Var3 = ik5.j;
            h7z.b(wceVar2, numValueOf, wa1Var3);
            qa0 qa0Var = ik5.k;
            h7z.e(wceVar2, qa0Var);
            int i5 = i4;
            wa1 wa1Var4 = ik5.d;
            h7z.f(wceVar2, o7lVarF, wa1Var4);
            x05 x05VarA = v05.a(al6.d, jy9.o, wceVar2, 0);
            int iHashCode2 = Long.hashCode(wceVar2.T);
            q2q q2qVarP2 = wceVar2.p();
            o7l o7lVarF2 = e78.F(wceVar2, l7lVar3);
            wceVar2.J0();
            if (wceVar2.S) {
                wceVar2.o(vuhVar);
            } else {
                wceVar2.U0();
            }
            h7z.f(wceVar2, x05VarA, wa1Var);
            h7z.f(wceVar2, q2qVarP2, wa1Var2);
            u.A(iHashCode2, wceVar2, wa1Var3, wceVar2, qa0Var);
            h7z.f(wceVar2, o7lVarF2, wa1Var4);
            if (num == null) {
                wceVar2.F0(1783042983);
                wceVar2.w(false);
                wceVar = wceVar2;
                l7lVar = l7lVar3;
                z2 = false;
                z = true;
                i3 = 16384;
                f = 8.0f;
            } else {
                wceVar2.F0(1783042984);
                z = true;
                l7lVar = l7lVar3;
                z2 = false;
                i3 = 16384;
                f = 8.0f;
                oo3.h(cn3.o0(num.intValue(), wceVar2, 0), null, phw.v(phw.e(l7lVar3, 1.0f), 3), null, ofj.i, 0.0f, null, wceVar2, 25016, SyslogConstants.LOG_AUDIT);
                wceVar = wceVar2;
                Unit unit = Unit.a;
                wceVar.w(false);
            }
            int i6 = i5 >> 3;
            e(xvqVar, function1, function2, wceVar, (i6 & 896) | (i6 & 14) | ((i5 >> 12) & SyslogConstants.LOG_ALERT));
            wceVar.w(z);
            if (xvqVar.b) {
                wceVar.F0(597933734);
                fk3 fk3Var = fk3.a;
                if (num == null) {
                    wceVar.F0(598003546);
                    o7l o7lVarJ0 = ut3.J0(fk3Var.a(l7lVar, ka3Var), 0.0f, f, f, 0.0f, 9);
                    zfx.a.getClass();
                    mx8 mx8Var = mx8.a;
                    a8g a8gVar = a8g.SMALL;
                    x7g x7gVar = x7g.b;
                    String strResolve = l8.PopoverClose.resolve(wceVar, 6);
                    String strResolve2 = l8.PopoverCloseAction.resolve(wceVar, 6);
                    boolean z3 = (i5 & 57344) == i3 ? z : z2;
                    Object objO1 = wceVar.o0();
                    if (z3 || objO1 == pk5Var) {
                        objO1 = new zyp(function0, (byte) 10);
                        wceVar.R0(objO1);
                    }
                    Function0 function3 = (Function0) objO1;
                    l7lVar2 = l7lVar;
                    wce wceVar3 = wceVar;
                    vlfVar.x(bx8Var, strResolve, strResolve2, o7lVarJ0, false, a8gVar, null, x7gVar, function3, wceVar3, 12779520, 80);
                    wceVar = wceVar3;
                    wceVar.w(z2);
                } else {
                    l7l l7lVar4 = l7lVar;
                    wceVar.F0(598643169);
                    o7l o7lVarJ1 = ut3.J0(fk3Var.a(l7lVar4, ka3Var), 0.0f, f, f, 0.0f, 9);
                    zfx.a.getClass();
                    mx8 mx8Var2 = mx8.a;
                    a8g a8gVar2 = a8g.SMALL;
                    String strResolve3 = l8.PopoverClose.resolve(wceVar, 6);
                    String strResolve4 = l8.PopoverCloseAction.resolve(wceVar, 6);
                    boolean z4 = (i5 & 57344) == i3 ? z : z2;
                    Object objO2 = wceVar.o0();
                    if (z4 || objO2 == r18) {
                        objO2 = new zyp(function0, (byte) 11);
                        wceVar.R0(objO2);
                    }
                    wce wceVar4 = wceVar;
                    l7lVar2 = l7lVar4;
                    vlfVar.O(bx8Var, strResolve3, strResolve4, o7lVarJ1, false, a8gVar2, null, (Function0) objO2, wceVar4, 196608, 80);
                    wceVar = wceVar4;
                    wceVar.w(z2);
                }
                wceVar.w(z2);
            } else {
                l7lVar2 = l7lVar;
                wceVar.F0(599158048);
                wceVar.w(z2);
            }
            wceVar.w(z);
            o7lVar2 = l7lVar2;
        } else {
            wceVar = wceVar2;
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new yr((Object) vvqVar, (Object) xvqVar, (Object) o7lVar2, (Object) function2, (Object) function0, (Object) function1, i, (byte) 12);
        }
    }

    public static final void q(xx8 xx8Var, boolean z, Integer num, Integer num2, Function0 function0, rk5 rk5Var, int i) {
        float f;
        int i2;
        Unit unit;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1204071337);
        int i3 = i | (wceVar.j(xx8Var) ? 4 : 2) | (wceVar.i(z) ? 32 : 16) | (wceVar.h(num) ? 256 : 128) | (wceVar.h(num2) ? 2048 : 1024) | (wceVar.j(function0) ? 16384 : 8192);
        if (wceVar.t0(i3 & 1, (i3 & 9363) != 9362)) {
            l7l l7lVar = l7l.b;
            o7l o7lVarJ0 = ut3.J0(phw.v(phw.e(l7lVar, 1.0f), 3), 0.0f, 16.0f, 0.0f, 0.0f, 13);
            ja3 ja3Var = jy9.m;
            idu iduVarA = hdu.a(al6.b, ja3Var, wceVar, 48);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarJ0);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, iduVarA, ik5.g);
            h7z.f(wceVar, q2qVarP, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF, ik5.d);
            if (xx8Var == null) {
                wceVar.F0(-1220911917);
                wceVar.w(false);
                f = 1.0f;
            } else {
                wceVar.F0(-1220911916);
                f = 1.0f;
                e0t.o.u(xx8Var.a + 1, xx8Var.b, new tf20(ja3Var), null, wceVar, 54);
                wceVar.w(false);
            }
            e78.d(wceVar, new uvh(f, true));
            if (num == null) {
                wceVar.F0(-1220514435);
                wceVar.w(false);
                unit = null;
                i2 = 3;
            } else {
                wceVar.F0(-1220514434);
                i2 = 3;
                o(z, num.intValue(), num2, function0, wceVar, (i3 >> 3) & 8078);
                wceVar = wceVar;
                wceVar.w(false);
                unit = Unit.a;
            }
            if (unit == null) {
                wceVar.F0(-1220260420);
                e78.d(wceVar, phw.x(phw.g(l7lVar, 16.0f), i2));
                wceVar.w(false);
            } else {
                wceVar.F0(1484648827);
                wceVar.w(false);
            }
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new wk(xx8Var, z, num, num2, function0, i);
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static final void r(Function0 function0, Function0 function1, rk5 rk5Var, int i) {
        function0.getClass();
        function1.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-513017720);
        int i2 = i | (wceVar.j(function0) ? 4 : 2) | (wceVar.j(function1) ? 32 : 16);
        if (wceVar.t0(i2 & 1, (i2 & 19) != 18)) {
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (objO0 == pk5Var) {
                objO0 = cn3.a(1.0f);
                wceVar.R0(objO0);
            }
            hb1 hb1Var = (hb1) objO0;
            Unit unit = Unit.a;
            boolean zJ = wceVar.j(hb1Var) | ((i2 & SyslogConstants.LOG_ALERT) == 32);
            Object objO1 = wceVar.o0();
            if (zJ || objO1 == pk5Var) {
                objO1 = new moq(function1, hb1Var, null, (byte) 10);
                wceVar.R0(objO1);
            }
            isg.k(wceVar, unit, (Function2) objO1);
            jy9 jy9Var = jy9.r;
            bpy bpyVar = new bpy(R.string.navigator_route_details_indicator);
            boolean zJ2 = wceVar.j(hb1Var);
            Object objO2 = wceVar.o0();
            byte b = 6;
            if (zJ2 || objO2 == pk5Var) {
                objO2 = new kw9(hb1Var, b);
                wceVar.R0(objO2);
            }
            o7l o7lVarZ = ln1.Z(l7l.b, (Function1) objO2);
            bpy bpyVar2 = new bpy(R.string.navigator_route_details_indicator);
            mx8 mx8Var = zfx.a;
            m29 m29Var = m29.d;
            zp3 zp3Var = new zp3(m29Var, m29Var);
            float f = bq3.a;
            pl8 pl8VarA = bq3.a(c09.d.d(wceVar), 0L, 0L, 0L, wceVar, 14);
            xp3 xp3Var = xp3.SMALL;
            mx8 mx8Var2 = mx8.a;
            jy9Var.v(bpyVar2, bpyVar, function0, zp3Var, pl8VarA, xp3Var, true, o7lVarZ, null, false, null, ax8.i, 2, 1, wceVar, ((i2 << 6) & 896) | 807075840, 3456, 17664);
            wceVar = wceVar;
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new hqc(function0, function1, i, (byte) 11);
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0197 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:101:0x0199  */
    /* JADX WARN: Code duplicated, block: B:104:0x01e2  */
    /* JADX WARN: Code duplicated, block: B:105:0x01e6  */
    /* JADX WARN: Code duplicated, block: B:108:0x01fd  */
    /* JADX WARN: Code duplicated, block: B:109:0x01ff  */
    /* JADX WARN: Code duplicated, block: B:112:0x0206 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:115:0x0210  */
    /* JADX WARN: Code duplicated, block: B:118:0x025e  */
    /* JADX WARN: Code duplicated, block: B:119:0x0278  */
    /* JADX WARN: Code duplicated, block: B:121:0x0291  */
    /* JADX WARN: Code duplicated, block: B:124:0x02a1  */
    /* JADX WARN: Code duplicated, block: B:126:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:31:0x0061  */
    /* JADX WARN: Code duplicated, block: B:33:0x0066  */
    /* JADX WARN: Code duplicated, block: B:35:0x006a  */
    /* JADX WARN: Code duplicated, block: B:37:0x0072  */
    /* JADX WARN: Code duplicated, block: B:38:0x0074  */
    /* JADX WARN: Code duplicated, block: B:42:0x007d  */
    /* JADX WARN: Code duplicated, block: B:43:0x0082  */
    /* JADX WARN: Code duplicated, block: B:45:0x0088  */
    /* JADX WARN: Code duplicated, block: B:47:0x008e  */
    /* JADX WARN: Code duplicated, block: B:48:0x0091  */
    /* JADX WARN: Code duplicated, block: B:52:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:53:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:56:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:58:0x00af  */
    /* JADX WARN: Code duplicated, block: B:59:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:62:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:64:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:66:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:68:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:70:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:72:0x00df  */
    /* JADX WARN: Code duplicated, block: B:74:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:77:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:79:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:81:0x0102  */
    /* JADX WARN: Code duplicated, block: B:84:0x0119  */
    /* JADX WARN: Code duplicated, block: B:85:0x011b  */
    /* JADX WARN: Code duplicated, block: B:88:0x0122 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:89:0x0124  */
    /* JADX WARN: Code duplicated, block: B:92:0x015c  */
    /* JADX WARN: Code duplicated, block: B:93:0x0160  */
    /* JADX WARN: Code duplicated, block: B:96:0x018e  */
    /* JADX WARN: Code duplicated, block: B:97:0x0190  */
    public static final void s(lpu lpuVar, kpu kpuVar, float f, Function1 function1, Function1 function2, vmd vmdVar, rk5 rk5Var, int i, int i2) {
        float f2;
        int i3;
        Function1 function3;
        int i4;
        int i5;
        int i6;
        vmd vmdVar2;
        int i7;
        boolean z;
        float f3;
        Function1 function4;
        vmd vmdVar3;
        Function1 function5;
        f6s f6sVarE;
        float f4;
        pk5 pk5Var;
        Function1 function6;
        Function1 function7;
        vmd vmdVar4;
        vmd vmdVar5;
        boolean z2;
        Object objO0;
        vuh vuhVar;
        float f5;
        vmd vmdVar6;
        boolean z3;
        Object objO1;
        boolean z4;
        Object objO2;
        Function1 function8;
        boolean z5;
        boolean z6;
        float f6;
        Object objO3;
        Object objO4;
        Object objO5;
        kpuVar.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1743892761);
        int i8 = (wceVar.h(lpuVar) ? 4 : 2) | i | (wceVar.h(kpuVar) ? 32 : 16);
        int i9 = i2 & 4;
        if (i9 != 0) {
            i3 = i8 | 384;
            f2 = f;
        } else {
            f2 = f;
            i3 = i8 | (wceVar.e(f2) ? 256 : 128);
        }
        int i10 = i2 & 8;
        if (i10 == 0) {
            if ((i & 3072) == 0) {
                function3 = function1;
                i3 |= wceVar.j(function3) ? 2048 : 1024;
            }
            i4 = i2 & 16;
            if (i4 != 0) {
                if ((i & 24576) == 0) {
                    if (wceVar.j(function2)) {
                        i5 = 16384;
                    } else {
                        i5 = 8192;
                    }
                    i3 |= i5;
                }
                i6 = i2 & 32;
                if (i6 != 0) {
                    i3 |= 196608;
                    vmdVar2 = vmdVar;
                } else {
                    vmdVar2 = vmdVar;
                    if ((i & 196608) == 0) {
                        if (wceVar.h(vmdVar2)) {
                            i7 = 131072;
                        } else {
                            i7 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
                        }
                        i3 |= i7;
                    }
                }
                if ((i3 & 74899) != 74898) {
                    z = true;
                } else {
                    z = false;
                }
                if (wceVar.t0(i3 & 1, z)) {
                    if (i9 != 0) {
                        f4 = 1.0f;
                    } else {
                        f4 = f2;
                    }
                    pk5Var = qk5.a;
                    if (i10 != 0) {
                        objO5 = wceVar.o0();
                        if (objO5 == pk5Var) {
                            objO5 = new fmt((byte) 26);
                            wceVar.R0(objO5);
                        }
                        function6 = (Function1) objO5;
                    } else {
                        function6 = function3;
                    }
                    if (i4 != 0) {
                        objO4 = wceVar.o0();
                        if (objO4 == pk5Var) {
                            objO4 = new fmt((byte) 27);
                            wceVar.R0(objO4);
                        }
                        function7 = (Function1) objO4;
                    } else {
                        function7 = function2;
                    }
                    if (i6 != 0) {
                        vmdVar2 = null;
                    }
                    vmdVar4 = vmdVar2;
                    if (vmdVar4 == null) {
                        wceVar.F0(-384500290);
                        objO3 = wceVar.o0();
                        if (objO3 == pk5Var) {
                            objO3 = new vmd();
                            wceVar.R0(objO3);
                        }
                        vmdVar5 = (vmd) objO3;
                        wceVar.w(false);
                    } else {
                        wceVar.F0(-843687786);
                        wceVar.w(false);
                        vmdVar5 = vmdVar4;
                    }
                    l7l l7lVar = l7l.b;
                    o7l o7lVarE = phw.e(l7lVar, 1.0f);
                    if ((57344 & i3) == 16384) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    objO0 = wceVar.o0();
                    if (z2 || objO0 == pk5Var) {
                        objO0 = new dep(function7, (byte) 15);
                        wceVar.R0(objO0);
                    }
                    o7l o7lVarF = eo1.F(o7lVarE, (Function1) objO0);
                    g42 g42Var = al6.d;
                    ia3 ia3Var = jy9.o;
                    x05 x05VarA = v05.a(g42Var, ia3Var, wceVar, 0);
                    int iHashCode = Long.hashCode(wceVar.T);
                    q2q q2qVarP = wceVar.p();
                    o7l o7lVarF2 = e78.F(wceVar, o7lVarF);
                    jk5.j0.getClass();
                    vuhVar = ik5.b;
                    wceVar.J0();
                    f5 = f4;
                    if (wceVar.S) {
                        wceVar.o(vuhVar);
                    } else {
                        wceVar.U0();
                    }
                    wa1 wa1Var = ik5.g;
                    h7z.f(wceVar, x05VarA, wa1Var);
                    wa1 wa1Var2 = ik5.f;
                    h7z.f(wceVar, q2qVarP, wa1Var2);
                    Integer numValueOf = Integer.valueOf(iHashCode);
                    wa1 wa1Var3 = ik5.j;
                    h7z.b(wceVar, numValueOf, wa1Var3);
                    qa0 qa0Var = ik5.k;
                    h7z.e(wceVar, qa0Var);
                    vmdVar6 = vmdVar5;
                    wa1 wa1Var4 = ik5.d;
                    h7z.f(wceVar, o7lVarF2, wa1Var4);
                    o7l o7lVarE2 = phw.e(l7lVar, 1.0f);
                    if ((i3 & 7168) == 2048) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    objO1 = wceVar.o0();
                    if (z3 || objO1 == pk5Var) {
                        objO1 = new dep(function6, (byte) 16);
                        wceVar.R0(objO1);
                    }
                    o7l o7lVarF3 = eo1.F(o7lVarE2, (Function1) objO1);
                    mx8 mx8Var = zfx.a;
                    Function1 function9 = function6;
                    o7l o7lVarN = yg8.n(o7lVarF3, py8.d.d(wceVar), bb20.k);
                    zfx.b.getClass();
                    o7l o7lVarG0 = ut3.G0(o7lVarN, y29.G, y29.C);
                    x05 x05VarA2 = v05.a(g42Var, ia3Var, wceVar, 0);
                    int iHashCode2 = Long.hashCode(wceVar.T);
                    q2q q2qVarP2 = wceVar.p();
                    o7l o7lVarF4 = e78.F(wceVar, o7lVarG0);
                    wceVar.J0();
                    if (wceVar.S) {
                        wceVar.o(vuhVar);
                    } else {
                        wceVar.U0();
                    }
                    h7z.f(wceVar, x05VarA2, wa1Var);
                    h7z.f(wceVar, q2qVarP2, wa1Var2);
                    u.A(iHashCode2, wceVar, wa1Var3, wceVar, qa0Var);
                    h7z.f(wceVar, o7lVarF4, wa1Var4);
                    vlf vlfVar = vlf.j;
                    if ((i3 & SyslogConstants.LOG_ALERT) == 32) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    objO2 = wceVar.o0();
                    if (!z4 || objO2 == pk5Var) {
                        function8 = function7;
                        z5 = true;
                        z6 = false;
                        vau vauVar = new vau(0, kpuVar, kpu.class, "onBackClick", "onBackClick()V", 0, (byte) 25);
                        wceVar.R0(vauVar);
                        objO2 = vauVar;
                    } else {
                        function8 = function7;
                        z5 = true;
                        z6 = false;
                    }
                    zfx.a.getClass();
                    mx8 mx8Var2 = mx8.a;
                    vlfVar.O(bx8.l, uq50.d0(wceVar, R.string.button_back_content_description), uq50.d0(wceVar, R.string.button_back_on_click_label), null, false, a8g.SMALL, null, (Function0) ((dfh) objO2), wceVar, 196608, 88);
                    wceVar.w(z5);
                    if (f5 > 0.0f) {
                        wceVar.F0(2119885681);
                        f6 = f5;
                        t(lpuVar, kpuVar, f6, vmdVar6, wceVar, i3 & 1022);
                        wceVar.w(z6);
                    } else {
                        f6 = f5;
                        wceVar.F0(2120100945);
                        wceVar.w(z6);
                    }
                    wceVar.w(z5);
                    f3 = f6;
                    function4 = function9;
                    function5 = function8;
                    vmdVar3 = vmdVar4;
                } else {
                    wceVar.w0();
                    f3 = f2;
                    function4 = function3;
                    vmdVar3 = vmdVar2;
                    function5 = function2;
                }
                f6sVarE = wceVar.E();
                if (f6sVarE != null) {
                    f6sVarE.d = new i2r(lpuVar, kpuVar, f3, function4, function5, vmdVar3, i, i2, (byte) 1);
                }
            }
            i3 |= 24576;
            i6 = i2 & 32;
            if (i6 != 0) {
                i3 |= 196608;
                vmdVar2 = vmdVar;
            } else {
                vmdVar2 = vmdVar;
                if ((i & 196608) == 0) {
                    if (wceVar.h(vmdVar2)) {
                        i7 = 131072;
                    } else {
                        i7 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
                    }
                    i3 |= i7;
                }
            }
            if ((i3 & 74899) != 74898) {
                z = true;
            } else {
                z = false;
            }
            if (wceVar.t0(i3 & 1, z)) {
                if (i9 != 0) {
                    f4 = 1.0f;
                } else {
                    f4 = f2;
                }
                pk5Var = qk5.a;
                if (i10 != 0) {
                    objO5 = wceVar.o0();
                    if (objO5 == pk5Var) {
                        objO5 = new fmt((byte) 26);
                        wceVar.R0(objO5);
                    }
                    function6 = (Function1) objO5;
                } else {
                    function6 = function3;
                }
                if (i4 != 0) {
                    objO4 = wceVar.o0();
                    if (objO4 == pk5Var) {
                        objO4 = new fmt((byte) 27);
                        wceVar.R0(objO4);
                    }
                    function7 = (Function1) objO4;
                } else {
                    function7 = function2;
                }
                if (i6 != 0) {
                    vmdVar2 = null;
                }
                vmdVar4 = vmdVar2;
                if (vmdVar4 == null) {
                    wceVar.F0(-384500290);
                    objO3 = wceVar.o0();
                    if (objO3 == pk5Var) {
                        objO3 = new vmd();
                        wceVar.R0(objO3);
                    }
                    vmdVar5 = (vmd) objO3;
                    wceVar.w(false);
                } else {
                    wceVar.F0(-843687786);
                    wceVar.w(false);
                    vmdVar5 = vmdVar4;
                }
                l7l l7lVar2 = l7l.b;
                o7l o7lVarE3 = phw.e(l7lVar2, 1.0f);
                if ((57344 & i3) == 16384) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                objO0 = wceVar.o0();
                if (z2) {
                    objO0 = new dep(function7, (byte) 15);
                    wceVar.R0(objO0);
                } else {
                    objO0 = new dep(function7, (byte) 15);
                    wceVar.R0(objO0);
                }
                o7l o7lVarF5 = eo1.F(o7lVarE3, (Function1) objO0);
                g42 g42Var2 = al6.d;
                ia3 ia3Var2 = jy9.o;
                x05 x05VarA3 = v05.a(g42Var2, ia3Var2, wceVar, 0);
                int iHashCode3 = Long.hashCode(wceVar.T);
                q2q q2qVarP3 = wceVar.p();
                o7l o7lVarF6 = e78.F(wceVar, o7lVarF5);
                jk5.j0.getClass();
                vuhVar = ik5.b;
                wceVar.J0();
                f5 = f4;
                if (wceVar.S) {
                    wceVar.o(vuhVar);
                } else {
                    wceVar.U0();
                }
                wa1 wa1Var5 = ik5.g;
                h7z.f(wceVar, x05VarA3, wa1Var5);
                wa1 wa1Var6 = ik5.f;
                h7z.f(wceVar, q2qVarP3, wa1Var6);
                Integer numValueOf2 = Integer.valueOf(iHashCode3);
                wa1 wa1Var7 = ik5.j;
                h7z.b(wceVar, numValueOf2, wa1Var7);
                qa0 qa0Var2 = ik5.k;
                h7z.e(wceVar, qa0Var2);
                vmdVar6 = vmdVar5;
                wa1 wa1Var8 = ik5.d;
                h7z.f(wceVar, o7lVarF6, wa1Var8);
                o7l o7lVarE4 = phw.e(l7lVar2, 1.0f);
                if ((i3 & 7168) == 2048) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                objO1 = wceVar.o0();
                if (z3) {
                    objO1 = new dep(function6, (byte) 16);
                    wceVar.R0(objO1);
                } else {
                    objO1 = new dep(function6, (byte) 16);
                    wceVar.R0(objO1);
                }
                o7l o7lVarF7 = eo1.F(o7lVarE4, (Function1) objO1);
                mx8 mx8Var3 = zfx.a;
                Function1 function10 = function6;
                o7l o7lVarN2 = yg8.n(o7lVarF7, py8.d.d(wceVar), bb20.k);
                zfx.b.getClass();
                o7l o7lVarG1 = ut3.G0(o7lVarN2, y29.G, y29.C);
                x05 x05VarA4 = v05.a(g42Var2, ia3Var2, wceVar, 0);
                int iHashCode4 = Long.hashCode(wceVar.T);
                q2q q2qVarP4 = wceVar.p();
                o7l o7lVarF8 = e78.F(wceVar, o7lVarG1);
                wceVar.J0();
                if (wceVar.S) {
                    wceVar.o(vuhVar);
                } else {
                    wceVar.U0();
                }
                h7z.f(wceVar, x05VarA4, wa1Var5);
                h7z.f(wceVar, q2qVarP4, wa1Var6);
                u.A(iHashCode4, wceVar, wa1Var7, wceVar, qa0Var2);
                h7z.f(wceVar, o7lVarF8, wa1Var8);
                vlf vlfVar2 = vlf.j;
                if ((i3 & SyslogConstants.LOG_ALERT) == 32) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                objO2 = wceVar.o0();
                if (z4) {
                    function8 = function7;
                    z5 = true;
                    z6 = false;
                    vau vauVar2 = new vau(0, kpuVar, kpu.class, "onBackClick", "onBackClick()V", 0, (byte) 25);
                    wceVar.R0(vauVar2);
                    objO2 = vauVar2;
                } else {
                    function8 = function7;
                    z5 = true;
                    z6 = false;
                    vau vauVar3 = new vau(0, kpuVar, kpu.class, "onBackClick", "onBackClick()V", 0, (byte) 25);
                    wceVar.R0(vauVar3);
                    objO2 = vauVar3;
                }
                zfx.a.getClass();
                mx8 mx8Var4 = mx8.a;
                vlfVar2.O(bx8.l, uq50.d0(wceVar, R.string.button_back_content_description), uq50.d0(wceVar, R.string.button_back_on_click_label), null, false, a8g.SMALL, null, (Function0) ((dfh) objO2), wceVar, 196608, 88);
                wceVar.w(z5);
                if (f5 > 0.0f) {
                    wceVar.F0(2119885681);
                    f6 = f5;
                    t(lpuVar, kpuVar, f6, vmdVar6, wceVar, i3 & 1022);
                    wceVar.w(z6);
                } else {
                    f6 = f5;
                    wceVar.F0(2120100945);
                    wceVar.w(z6);
                }
                wceVar.w(z5);
                f3 = f6;
                function4 = function10;
                function5 = function8;
                vmdVar3 = vmdVar4;
            } else {
                wceVar.w0();
                f3 = f2;
                function4 = function3;
                vmdVar3 = vmdVar2;
                function5 = function2;
            }
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new i2r(lpuVar, kpuVar, f3, function4, function5, vmdVar3, i, i2, (byte) 1);
            }
        }
        i3 |= 3072;
        function3 = function1;
        i4 = i2 & 16;
        if (i4 != 0) {
            if ((i & 24576) == 0) {
                if (wceVar.j(function2)) {
                    i5 = 16384;
                } else {
                    i5 = 8192;
                }
                i3 |= i5;
            }
            i6 = i2 & 32;
            if (i6 != 0) {
                i3 |= 196608;
                vmdVar2 = vmdVar;
            } else {
                vmdVar2 = vmdVar;
                if ((i & 196608) == 0) {
                    if (wceVar.h(vmdVar2)) {
                        i7 = 131072;
                    } else {
                        i7 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
                    }
                    i3 |= i7;
                }
            }
            if ((i3 & 74899) != 74898) {
                z = true;
            } else {
                z = false;
            }
            if (wceVar.t0(i3 & 1, z)) {
                if (i9 != 0) {
                    f4 = 1.0f;
                } else {
                    f4 = f2;
                }
                pk5Var = qk5.a;
                if (i10 != 0) {
                    objO5 = wceVar.o0();
                    if (objO5 == pk5Var) {
                        objO5 = new fmt((byte) 26);
                        wceVar.R0(objO5);
                    }
                    function6 = (Function1) objO5;
                } else {
                    function6 = function3;
                }
                if (i4 != 0) {
                    objO4 = wceVar.o0();
                    if (objO4 == pk5Var) {
                        objO4 = new fmt((byte) 27);
                        wceVar.R0(objO4);
                    }
                    function7 = (Function1) objO4;
                } else {
                    function7 = function2;
                }
                if (i6 != 0) {
                    vmdVar2 = null;
                }
                vmdVar4 = vmdVar2;
                if (vmdVar4 == null) {
                    wceVar.F0(-384500290);
                    objO3 = wceVar.o0();
                    if (objO3 == pk5Var) {
                        objO3 = new vmd();
                        wceVar.R0(objO3);
                    }
                    vmdVar5 = (vmd) objO3;
                    wceVar.w(false);
                } else {
                    wceVar.F0(-843687786);
                    wceVar.w(false);
                    vmdVar5 = vmdVar4;
                }
                l7l l7lVar3 = l7l.b;
                o7l o7lVarE5 = phw.e(l7lVar3, 1.0f);
                if ((57344 & i3) == 16384) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                objO0 = wceVar.o0();
                if (z2) {
                    objO0 = new dep(function7, (byte) 15);
                    wceVar.R0(objO0);
                } else {
                    objO0 = new dep(function7, (byte) 15);
                    wceVar.R0(objO0);
                }
                o7l o7lVarF9 = eo1.F(o7lVarE5, (Function1) objO0);
                g42 g42Var3 = al6.d;
                ia3 ia3Var3 = jy9.o;
                x05 x05VarA5 = v05.a(g42Var3, ia3Var3, wceVar, 0);
                int iHashCode5 = Long.hashCode(wceVar.T);
                q2q q2qVarP5 = wceVar.p();
                o7l o7lVarF10 = e78.F(wceVar, o7lVarF9);
                jk5.j0.getClass();
                vuhVar = ik5.b;
                wceVar.J0();
                f5 = f4;
                if (wceVar.S) {
                    wceVar.o(vuhVar);
                } else {
                    wceVar.U0();
                }
                wa1 wa1Var9 = ik5.g;
                h7z.f(wceVar, x05VarA5, wa1Var9);
                wa1 wa1Var10 = ik5.f;
                h7z.f(wceVar, q2qVarP5, wa1Var10);
                Integer numValueOf3 = Integer.valueOf(iHashCode5);
                wa1 wa1Var11 = ik5.j;
                h7z.b(wceVar, numValueOf3, wa1Var11);
                qa0 qa0Var3 = ik5.k;
                h7z.e(wceVar, qa0Var3);
                vmdVar6 = vmdVar5;
                wa1 wa1Var12 = ik5.d;
                h7z.f(wceVar, o7lVarF10, wa1Var12);
                o7l o7lVarE6 = phw.e(l7lVar3, 1.0f);
                if ((i3 & 7168) == 2048) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                objO1 = wceVar.o0();
                if (z3) {
                    objO1 = new dep(function6, (byte) 16);
                    wceVar.R0(objO1);
                } else {
                    objO1 = new dep(function6, (byte) 16);
                    wceVar.R0(objO1);
                }
                o7l o7lVarF11 = eo1.F(o7lVarE6, (Function1) objO1);
                mx8 mx8Var5 = zfx.a;
                Function1 function11 = function6;
                o7l o7lVarN3 = yg8.n(o7lVarF11, py8.d.d(wceVar), bb20.k);
                zfx.b.getClass();
                o7l o7lVarG2 = ut3.G0(o7lVarN3, y29.G, y29.C);
                x05 x05VarA6 = v05.a(g42Var3, ia3Var3, wceVar, 0);
                int iHashCode6 = Long.hashCode(wceVar.T);
                q2q q2qVarP6 = wceVar.p();
                o7l o7lVarF12 = e78.F(wceVar, o7lVarG2);
                wceVar.J0();
                if (wceVar.S) {
                    wceVar.o(vuhVar);
                } else {
                    wceVar.U0();
                }
                h7z.f(wceVar, x05VarA6, wa1Var9);
                h7z.f(wceVar, q2qVarP6, wa1Var10);
                u.A(iHashCode6, wceVar, wa1Var11, wceVar, qa0Var3);
                h7z.f(wceVar, o7lVarF12, wa1Var12);
                vlf vlfVar3 = vlf.j;
                if ((i3 & SyslogConstants.LOG_ALERT) == 32) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                objO2 = wceVar.o0();
                if (z4) {
                    function8 = function7;
                    z5 = true;
                    z6 = false;
                    vau vauVar4 = new vau(0, kpuVar, kpu.class, "onBackClick", "onBackClick()V", 0, (byte) 25);
                    wceVar.R0(vauVar4);
                    objO2 = vauVar4;
                } else {
                    function8 = function7;
                    z5 = true;
                    z6 = false;
                    vau vauVar5 = new vau(0, kpuVar, kpu.class, "onBackClick", "onBackClick()V", 0, (byte) 25);
                    wceVar.R0(vauVar5);
                    objO2 = vauVar5;
                }
                zfx.a.getClass();
                mx8 mx8Var6 = mx8.a;
                vlfVar3.O(bx8.l, uq50.d0(wceVar, R.string.button_back_content_description), uq50.d0(wceVar, R.string.button_back_on_click_label), null, false, a8g.SMALL, null, (Function0) ((dfh) objO2), wceVar, 196608, 88);
                wceVar.w(z5);
                if (f5 > 0.0f) {
                    wceVar.F0(2119885681);
                    f6 = f5;
                    t(lpuVar, kpuVar, f6, vmdVar6, wceVar, i3 & 1022);
                    wceVar.w(z6);
                } else {
                    f6 = f5;
                    wceVar.F0(2120100945);
                    wceVar.w(z6);
                }
                wceVar.w(z5);
                f3 = f6;
                function4 = function11;
                function5 = function8;
                vmdVar3 = vmdVar4;
            } else {
                wceVar.w0();
                f3 = f2;
                function4 = function3;
                vmdVar3 = vmdVar2;
                function5 = function2;
            }
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new i2r(lpuVar, kpuVar, f3, function4, function5, vmdVar3, i, i2, (byte) 1);
            }
        }
        i3 |= 24576;
        i6 = i2 & 32;
        if (i6 != 0) {
            i3 |= 196608;
            vmdVar2 = vmdVar;
        } else {
            vmdVar2 = vmdVar;
            if ((i & 196608) == 0) {
                if (wceVar.h(vmdVar2)) {
                    i7 = 131072;
                } else {
                    i7 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
                }
                i3 |= i7;
            }
        }
        if ((i3 & 74899) != 74898) {
            z = true;
        } else {
            z = false;
        }
        if (wceVar.t0(i3 & 1, z)) {
            if (i9 != 0) {
                f4 = 1.0f;
            } else {
                f4 = f2;
            }
            pk5Var = qk5.a;
            if (i10 != 0) {
                objO5 = wceVar.o0();
                if (objO5 == pk5Var) {
                    objO5 = new fmt((byte) 26);
                    wceVar.R0(objO5);
                }
                function6 = (Function1) objO5;
            } else {
                function6 = function3;
            }
            if (i4 != 0) {
                objO4 = wceVar.o0();
                if (objO4 == pk5Var) {
                    objO4 = new fmt((byte) 27);
                    wceVar.R0(objO4);
                }
                function7 = (Function1) objO4;
            } else {
                function7 = function2;
            }
            if (i6 != 0) {
                vmdVar2 = null;
            }
            vmdVar4 = vmdVar2;
            if (vmdVar4 == null) {
                wceVar.F0(-384500290);
                objO3 = wceVar.o0();
                if (objO3 == pk5Var) {
                    objO3 = new vmd();
                    wceVar.R0(objO3);
                }
                vmdVar5 = (vmd) objO3;
                wceVar.w(false);
            } else {
                wceVar.F0(-843687786);
                wceVar.w(false);
                vmdVar5 = vmdVar4;
            }
            l7l l7lVar4 = l7l.b;
            o7l o7lVarE7 = phw.e(l7lVar4, 1.0f);
            if ((57344 & i3) == 16384) {
                z2 = true;
            } else {
                z2 = false;
            }
            objO0 = wceVar.o0();
            if (z2) {
                objO0 = new dep(function7, (byte) 15);
                wceVar.R0(objO0);
            } else {
                objO0 = new dep(function7, (byte) 15);
                wceVar.R0(objO0);
            }
            o7l o7lVarF13 = eo1.F(o7lVarE7, (Function1) objO0);
            g42 g42Var4 = al6.d;
            ia3 ia3Var4 = jy9.o;
            x05 x05VarA7 = v05.a(g42Var4, ia3Var4, wceVar, 0);
            int iHashCode7 = Long.hashCode(wceVar.T);
            q2q q2qVarP7 = wceVar.p();
            o7l o7lVarF14 = e78.F(wceVar, o7lVarF13);
            jk5.j0.getClass();
            vuhVar = ik5.b;
            wceVar.J0();
            f5 = f4;
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            wa1 wa1Var13 = ik5.g;
            h7z.f(wceVar, x05VarA7, wa1Var13);
            wa1 wa1Var14 = ik5.f;
            h7z.f(wceVar, q2qVarP7, wa1Var14);
            Integer numValueOf4 = Integer.valueOf(iHashCode7);
            wa1 wa1Var15 = ik5.j;
            h7z.b(wceVar, numValueOf4, wa1Var15);
            qa0 qa0Var4 = ik5.k;
            h7z.e(wceVar, qa0Var4);
            vmdVar6 = vmdVar5;
            wa1 wa1Var16 = ik5.d;
            h7z.f(wceVar, o7lVarF14, wa1Var16);
            o7l o7lVarE8 = phw.e(l7lVar4, 1.0f);
            if ((i3 & 7168) == 2048) {
                z3 = true;
            } else {
                z3 = false;
            }
            objO1 = wceVar.o0();
            if (z3) {
                objO1 = new dep(function6, (byte) 16);
                wceVar.R0(objO1);
            } else {
                objO1 = new dep(function6, (byte) 16);
                wceVar.R0(objO1);
            }
            o7l o7lVarF15 = eo1.F(o7lVarE8, (Function1) objO1);
            mx8 mx8Var7 = zfx.a;
            Function1 function12 = function6;
            o7l o7lVarN4 = yg8.n(o7lVarF15, py8.d.d(wceVar), bb20.k);
            zfx.b.getClass();
            o7l o7lVarG3 = ut3.G0(o7lVarN4, y29.G, y29.C);
            x05 x05VarA8 = v05.a(g42Var4, ia3Var4, wceVar, 0);
            int iHashCode8 = Long.hashCode(wceVar.T);
            q2q q2qVarP8 = wceVar.p();
            o7l o7lVarF16 = e78.F(wceVar, o7lVarG3);
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, x05VarA8, wa1Var13);
            h7z.f(wceVar, q2qVarP8, wa1Var14);
            u.A(iHashCode8, wceVar, wa1Var15, wceVar, qa0Var4);
            h7z.f(wceVar, o7lVarF16, wa1Var16);
            vlf vlfVar4 = vlf.j;
            if ((i3 & SyslogConstants.LOG_ALERT) == 32) {
                z4 = true;
            } else {
                z4 = false;
            }
            objO2 = wceVar.o0();
            if (z4) {
                function8 = function7;
                z5 = true;
                z6 = false;
                vau vauVar6 = new vau(0, kpuVar, kpu.class, "onBackClick", "onBackClick()V", 0, (byte) 25);
                wceVar.R0(vauVar6);
                objO2 = vauVar6;
            } else {
                function8 = function7;
                z5 = true;
                z6 = false;
                vau vauVar7 = new vau(0, kpuVar, kpu.class, "onBackClick", "onBackClick()V", 0, (byte) 25);
                wceVar.R0(vauVar7);
                objO2 = vauVar7;
            }
            zfx.a.getClass();
            mx8 mx8Var8 = mx8.a;
            vlfVar4.O(bx8.l, uq50.d0(wceVar, R.string.button_back_content_description), uq50.d0(wceVar, R.string.button_back_on_click_label), null, false, a8g.SMALL, null, (Function0) ((dfh) objO2), wceVar, 196608, 88);
            wceVar.w(z5);
            if (f5 > 0.0f) {
                wceVar.F0(2119885681);
                f6 = f5;
                t(lpuVar, kpuVar, f6, vmdVar6, wceVar, i3 & 1022);
                wceVar.w(z6);
            } else {
                f6 = f5;
                wceVar.F0(2120100945);
                wceVar.w(z6);
            }
            wceVar.w(z5);
            f3 = f6;
            function4 = function12;
            function5 = function8;
            vmdVar3 = vmdVar4;
        } else {
            wceVar.w0();
            f3 = f2;
            function4 = function3;
            vmdVar3 = vmdVar2;
            function5 = function2;
        }
        f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new i2r(lpuVar, kpuVar, f3, function4, function5, vmdVar3, i, i2, (byte) 1);
        }
    }

    public static final void t(lpu lpuVar, kpu kpuVar, float f, vmd vmdVar, rk5 rk5Var, int i) {
        int i2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1418185157);
        if ((i & 6) == 0) {
            i2 = (wceVar.h(lpuVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar.h(kpuVar) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= wceVar.e(f) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= wceVar.h(vmdVar) ? 2048 : 1024;
        }
        if (wceVar.t0(i2 & 1, (i2 & 1171) != 1170)) {
            boolean z = (i2 & 896) == 256;
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (z || objO0 == pk5Var) {
                objO0 = new x48(f, (byte) 7);
                wceVar.R0(objO0);
            }
            l7l l7lVar = l7l.b;
            o7l o7lVarZ = ln1.Z(l7lVar, (Function1) objO0);
            Unit unit = Unit.a;
            Object objO1 = wceVar.o0();
            if (objO1 == pk5Var) {
                objO1 = es6.k;
                wceVar.R0(objO1);
            }
            o7l o7lVarA = owx.a(o7lVarZ, unit, (PointerInputEventHandler) objO1);
            g42 g42Var = al6.d;
            ia3 ia3Var = jy9.o;
            x05 x05VarA = v05.a(g42Var, ia3Var, wceVar, 0);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarA);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            wa1 wa1Var = ik5.g;
            h7z.f(wceVar, x05VarA, wa1Var);
            wa1 wa1Var2 = ik5.f;
            h7z.f(wceVar, q2qVarP, wa1Var2);
            Integer numValueOf = Integer.valueOf(iHashCode);
            wa1 wa1Var3 = ik5.j;
            h7z.b(wceVar, numValueOf, wa1Var3);
            qa0 qa0Var = ik5.k;
            h7z.e(wceVar, qa0Var);
            int i3 = i2;
            wa1 wa1Var4 = ik5.d;
            h7z.f(wceVar, o7lVarF, wa1Var4);
            mx8 mx8Var = zfx.a;
            o7l o7lVarN = yg8.n(l7lVar, py8.d.d(wceVar), bb20.k);
            zfx.b.getClass();
            o7l o7lVarH0 = ut3.H0(o7lVarN, y29.G, 0.0f, 2);
            x05 x05VarA2 = v05.a(g42Var, ia3Var, wceVar, 0);
            int iHashCode2 = Long.hashCode(wceVar.T);
            q2q q2qVarP2 = wceVar.p();
            o7l o7lVarF2 = e78.F(wceVar, o7lVarH0);
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, x05VarA2, wa1Var);
            h7z.f(wceVar, q2qVarP2, wa1Var2);
            u.A(iHashCode2, wceVar, wa1Var3, wceVar, qa0Var);
            h7z.f(wceVar, o7lVarF2, wa1Var4);
            e0t.r.z(new p2v(lpuVar.b, lpuVar.a, new bpy(R.string.saved_parks_search_parks_content_description), new bpy(R.string.saved_parks_search_parks_content_description), null, SyslogConstants.LOG_ALERT), kpuVar, vmdVar, wceVar, (i3 & SyslogConstants.LOG_ALERT) | ((i3 >> 3) & 896), 0);
            jwo.t(l7lVar, y29.E, wceVar, true);
            rj3.a(yg8.m(phw.g(phw.e(l7lVar, 1.0f), 20.0f), ofj.M(iz4.j(new vz4(y19.d.d(wceVar)), new vz4(d19.d.d(wceVar))), 0.0f, 0.0f, 14), null, 0.2f, 2), wceVar, 0);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ov1((Object) lpuVar, (Object) kpuVar, f, (Object) vmdVar, i, (byte) 6);
        }
    }

    public static final void u(String str, boolean z, Function0 function0, x8g x8gVar, rk5 rk5Var, int i) {
        float f;
        ofj ofjVar;
        bx8 bx8Var;
        ofj ofjVar2 = ofj.p;
        str.getClass();
        function0.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1789968089);
        int i2 = i | (wceVar.h(str) ? 4 : 2) | (wceVar.i(z) ? 32 : 16) | (wceVar.j(function0) ? 256 : 128) | 3072 | (wceVar.h(x8gVar) ? 16384 : 8192);
        if (wceVar.t0(i2 & 1, (i2 & 9363) != 9362)) {
            l7l l7lVar = l7l.b;
            o7l o7lVarE = phw.e(l7lVar, 1.0f);
            zfx.b.getClass();
            o7l o7lVarF0 = ut3.F0(o7lVarE, y29.C);
            boolean z2 = (i2 & 896) == 256;
            Object objO0 = wceVar.o0();
            if (z2 || objO0 == qk5.a) {
                objO0 = new zyp(function0, (byte) 27);
                wceVar.R0(objO0);
            }
            o7l o7lVarC = androidx.compose.foundation.b.c(o7lVarF0, false, null, null, (Function0) objO0, 15);
            idu iduVarA = hdu.a(al6.b, jy9.m, wceVar, 48);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarC);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, iduVarA, ik5.g);
            h7z.f(wceVar, q2qVarP, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF, ik5.d);
            if (x8gVar == null) {
                wceVar.F0(1829172698);
                wceVar.w(false);
                ofjVar = ofjVar2;
                f = 1.0f;
            } else {
                wceVar.F0(1829172699);
                f = 1.0f;
                ofjVar2.o(x8gVar, null, phw.n(l7lVar, 20.0f), m8g.Small, null, wceVar, 3504, 16);
                ofjVar = ofjVar2;
                e78.d(wceVar, phw.r(l7lVar, y29.A));
                wceVar.w(false);
            }
            vlf.u.J(new apy(str), new uvh(f, true), null, null, null, 0, 2, null, null, null, wceVar, 1572864, 956);
            wceVar = wceVar;
            wceVar.F0(1829662808);
            wceVar.w(false);
            e78.d(wceVar, l7lVar);
            if (z) {
                zfx.a.getClass();
                mx8 mx8Var = mx8.a;
                bx8Var = bx8.u;
            } else {
                zfx.a.getClass();
                mx8 mx8Var2 = mx8.a;
                bx8Var = bx8.w;
            }
            ofjVar.o(bx8Var, z ? "Collapse" : "Expand", null, null, null, wceVar, 0, 28);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new bj((Object) str, z, (Object) function0, (Object) x8gVar, i, (byte) 29);
        }
    }

    public static final void v(p3w p3wVar, o7l o7lVar, rk5 rk5Var, int i) {
        int i2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1178895498);
        if ((i & 6) == 0) {
            i2 = (wceVar.h(p3wVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar.h(o7lVar) ? 32 : 16;
        }
        if (wceVar.t0(i2 & 1, (i2 & 19) != 18)) {
            o7l o7lVarE = phw.e(o7lVar, 1.0f);
            zfx.b.getClass();
            o7l o7lVarN = yg8.n(hzg.i(o7lVarE, pwt.b(y29.m)), a09.d.d(wceVar), bb20.k);
            g42 g42Var = al6.d;
            ia3 ia3Var = jy9.o;
            x05 x05VarA = v05.a(g42Var, ia3Var, wceVar, 0);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarN);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            wa1 wa1Var = ik5.g;
            h7z.f(wceVar, x05VarA, wa1Var);
            wa1 wa1Var2 = ik5.f;
            h7z.f(wceVar, q2qVarP, wa1Var2);
            Integer numValueOf = Integer.valueOf(iHashCode);
            wa1 wa1Var3 = ik5.j;
            h7z.b(wceVar, numValueOf, wa1Var3);
            qa0 qa0Var = ik5.k;
            h7z.e(wceVar, qa0Var);
            wa1 wa1Var4 = ik5.d;
            h7z.f(wceVar, o7lVarF, wa1Var4);
            w(0, wceVar, null, p3wVar.c);
            l7l l7lVar = l7l.b;
            o7l o7lVarF0 = ut3.F0(phw.i(l7lVar, 70.0f, 0.0f, 2), y29.E);
            x05 x05VarA2 = v05.a(g42Var, ia3Var, wceVar, 0);
            int iHashCode2 = Long.hashCode(wceVar.T);
            q2q q2qVarP2 = wceVar.p();
            o7l o7lVarF2 = e78.F(wceVar, o7lVarF0);
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, x05VarA2, wa1Var);
            h7z.f(wceVar, q2qVarP2, wa1Var2);
            u.A(iHashCode2, wceVar, wa1Var3, wceVar, qa0Var);
            h7z.f(wceVar, o7lVarF2, wa1Var4);
            vlf vlfVar = vlf.u;
            vlfVar.y(dpy.f(p3wVar.a), null, null, f29.d, riy.Size200, null, null, 0, 0, null, wceVar, 24576, 0, 998);
            vlfVar.I(new apy(p3wVar.b), ut3.J0(l7lVar, 0.0f, y29.A, 0.0f, 0.0f, 13), null, g29.d, uiy.Size50, 0, 0, null, null, null, wceVar, 24576, 0, 996);
            wceVar.w(true);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new nko(p3wVar, o7lVar, i, (byte) 21);
        }
    }

    public static final void w(int i, rk5 rk5Var, o7l o7lVar, String str) {
        Unit unit;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-902692476);
        int i2 = (wceVar.h(str) ? 4 : 2) | i | 48;
        if (wceVar.t0(i2 & 1, (i2 & 19) != 18)) {
            o7lVar = l7l.b;
            o7l o7lVarN = jq6.n(1.8666667f, phw.e(o7lVar, 1.0f), false);
            if (str == null) {
                wceVar.F0(-1321077248);
                wceVar.w(false);
                unit = null;
            } else {
                wceVar.F0(-1321077247);
                pcg pcgVar = new pcg((Context) wceVar.n(AndroidCompositionLocals_androidKt.b));
                pcgVar.c = str;
                pcgVar.m = Boolean.FALSE;
                p45.c(pcgVar.a(), null, o7lVarN, null, ofj.g, wceVar, 1572912, 4024);
                wceVar.w(false);
                unit = Unit.a;
            }
            if (unit == null) {
                wceVar.F0(95941924);
                e78.d(wceVar, o7lVarN);
            } else {
                wceVar.F0(95931663);
            }
            wceVar.w(false);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new fe4(str, o7lVar, i, (byte) 8);
        }
    }

    public static final void x(o3x o3xVar, o7l o7lVar, rk5 rk5Var, int i) {
        wce wceVar;
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(-983158815);
        int i2 = (wceVar2.h(o3xVar) ? 4 : 2) | i | (wceVar2.h(o7lVar) ? 32 : 16);
        byte b = 1;
        if (!wceVar2.t0(i2 & 1, (i2 & 19) != 18)) {
            wceVar = wceVar2;
            wceVar.w0();
        } else if (o3xVar instanceof n3x) {
            wceVar2.F0(-1902109565);
            wceVar = wceVar2;
            oo3.h(cn3.o0(((n3x) o3xVar).a, wceVar2, 0), null, o7lVar, null, ofj.g, 0.0f, null, wceVar, 24632 | ((i2 << 3) & 896), SyslogConstants.LOG_AUDIT);
            wceVar.w(false);
        } else {
            wceVar = wceVar2;
            if (o3xVar instanceof l3x) {
                wceVar.F0(77196470);
                mok mokVarC = rj3.c(jy9.g, false);
                int iHashCode = Long.hashCode(wceVar.T);
                q2q q2qVarP = wceVar.p();
                o7l o7lVarF = e78.F(wceVar, o7lVar);
                jk5.j0.getClass();
                vuh vuhVar = ik5.b;
                wceVar.J0();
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
                ofj.p.o(((l3x) o3xVar).a, null, null, m8g.Medium, null, wceVar, 3120, 20);
                wceVar = wceVar;
                wceVar.w(true);
                wceVar.w(false);
            } else {
                if (!Intrinsics.f(o3xVar, m3x.a)) {
                    throw yjx.p(wceVar, 77187270, false);
                }
                wceVar.F0(77206329);
                rj3.a(o7lVar, wceVar, (i2 >> 3) & 14);
                wceVar.w(false);
            }
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new cth(o3xVar, o7lVar, i, b);
        }
    }

    public static final void y(qfz qfzVar, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1474116273);
        int i2 = (wceVar.h(qfzVar) ? 4 : 2) | i;
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            l7l l7lVar = l7l.b;
            o7l o7lVarD = phw.d(l7lVar, 1.0f);
            x05 x05VarA = v05.a(al6.f, jy9.p, wceVar, 54);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarD);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, x05VarA, ik5.g);
            h7z.f(wceVar, q2qVarP, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF, ik5.d);
            b39.a(sao.z((Context) wceVar.n(AndroidCompositionLocals_androidKt.b)), false, null, szr.K(1929808975, wceVar, new pfz(qfzVar)), wceVar, 3120, 4);
            zfx.b.getClass();
            e78.d(wceVar, phw.n(l7lVar, y29.E));
            tsi.B(6, 0, wceVar, phw.e(l7lVar, 1.0f));
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new pfz(qfzVar, i);
        }
    }

    public static final void z(ryk rykVar, o7l o7lVar, rk5 rk5Var, int i) {
        byte b;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(677755038);
        int i2 = (wceVar.h(rykVar) ? 4 : 2) | i | (wceVar.h(o7lVar) ? 32 : 16);
        if (wceVar.t0(i2 & 1, (i2 & 19) != 18)) {
            x05 x05VarA = v05.a(al6.d, jy9.p, wceVar, 48);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVar);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, x05VarA, ik5.g);
            h7z.f(wceVar, q2qVarP, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF, ik5.d);
            vlf vlfVar = vlf.u;
            qf1 qf1Var = rykVar.b;
            viy viyVar = viy.Size100;
            toy toyVarT = p9q.T(qf1Var, viyVar, wceVar, 48);
            mx8 mx8Var = zfx.a;
            b = 1;
            vlfVar.t(toyVarT, viyVar, null, false, null, null, null, l29.d, null, null, 0, 1, null, 0, wceVar, 48, 384, 28412);
            wceVar = wceVar;
            vlfVar.I(rykVar.a, null, new uhy(3), o29.d, uiy.Size50, 0, 0, null, null, null, wceVar, 24576, 0, 994);
            wceVar.w(true);
        } else {
            b = 1;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new z0a(rykVar, o7lVar, i, b);
        }
    }
}
