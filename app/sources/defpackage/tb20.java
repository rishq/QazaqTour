package defpackage;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.res.Resources;
import android.net.Uri;
import android.util.DisplayMetrics;
import android.view.View;
import androidx.cardview.widget.CardView;
import androidx.compose.runtime.b;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import ch.qos.logback.core.net.SyslogConstants;
import com.qazaqtour.qazaqtour.R;
import com.qazaqtour.qazaqtour.ui.foryou.ForYouActivity;
import com.facebook.AuthenticationToken;
import com.facebook.AuthenticationTokenManager$CurrentAuthenticationTokenChangedBroadcastReceiver;
import io.ktor.sse.ServerSentEventKt;
import io.ktor.utils.io.ByteChannelKt;
import io.netty.channel.AdaptiveRecvByteBufAllocator;
import io.netty.handler.codec.http.HttpConstants;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.WeakHashMap;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.h;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.text.StringsKt;
import org.json.JSONException;
import org.jsoup.helper.ValidationException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public abstract class tb20 {
    public static final gh5 a = new gh5(false, 221432731, new rh5(0));
    public static final gh5 b = new gh5(false, 132024128, new yh5(2));
    public static final gh5 c = new gh5(false, -986340938, new hi5(7));
    public static final gh5 d = new gh5(false, 728628444, new li5(24));
    public static final zyh[] e = new zyh[0];
    public static final sh20 f = new sh20(27);
    public static final sh20 g = new sh20(28);
    public static final i650 h = new i650(21);

    public static final void A(View view) {
        List listJ = iz4.j(Integer.valueOf(view.getPaddingTop()), Integer.valueOf(view.getPaddingBottom()));
        e2b e2bVar = new e2b(((Number) listJ.get(0)).intValue(), ((Number) listJ.get(1)).intValue());
        WeakHashMap weakHashMap = tj20.a;
        lj20.c(view, e2bVar);
    }

    public static final mdg B(String str, Function1 function1) {
        oxr oxrVar = new oxr(str);
        function1.invoke(oxrVar);
        oxrVar.c.put("tile-requests-delay", new skr("tile-requests-delay", uny.e(Double.valueOf(500.0d))));
        Unit unit = Unit.a;
        return oxrVar.a();
    }

    public static final Object C(Context context, Uri uri, String str) {
        context.getClass();
        uri.getClass();
        str.getClass();
        try {
            ect ectVar = gct.c;
            Object systemService = context.getSystemService("clipboard");
            systemService.getClass();
            ((ClipboardManager) systemService).setPrimaryClip(ClipData.newUri(context.getContentResolver(), str, uri));
            return Unit.a;
        } catch (Throwable th) {
            ect ectVar2 = gct.c;
            return new fct(th);
        }
    }

    public static final Object D(Context context, String str, String str2) {
        context.getClass();
        str.getClass();
        str2.getClass();
        try {
            ect ectVar = gct.c;
            Object systemService = context.getSystemService("clipboard");
            systemService.getClass();
            ((ClipboardManager) systemService).setPrimaryClip(ClipData.newPlainText(str2, str));
            return Unit.a;
        } catch (Throwable th) {
            ect ectVar2 = gct.c;
            return new fct(th);
        }
    }

    public static hbc E() {
        return hbc.f;
    }

    public static Intent F(Context context) {
        context.getClass();
        return new Intent(context, (Class<?>) ForYouActivity.class);
    }

    public static final StackTraceElement G(x23 x23Var) {
        int iIntValue;
        String string;
        Method method;
        Object objInvoke;
        Method method2;
        Object objInvoke2;
        pf8 pf8Var = (pf8) x23Var.getClass().getAnnotation(pf8.class);
        String str = null;
        if (pf8Var == null || pf8Var.v() < 1) {
            return null;
        }
        try {
            Field declaredField = x23Var.getClass().getDeclaredField(onh.MAP_MARKER_TYPE);
            declaredField.setAccessible(true);
            Object obj = declaredField.get(x23Var);
            Integer num = obj instanceof Integer ? (Integer) obj : null;
            iIntValue = (num != null ? num.intValue() : 0) - 1;
        } catch (Exception unused) {
            iIntValue = -1;
        }
        int i = iIntValue >= 0 ? pf8Var.l()[iIntValue] : -1;
        eal.a.getClass();
        dal dalVar = eal.c;
        dal dalVar2 = eal.b;
        if (dalVar == null) {
            try {
                dal dalVar3 = new dal(Class.class.getDeclaredMethod("getModule", null), x23Var.getClass().getClassLoader().loadClass("java.lang.Module").getDeclaredMethod("getDescriptor", null), x23Var.getClass().getClassLoader().loadClass("java.lang.module.ModuleDescriptor").getDeclaredMethod("name", null));
                eal.c = dalVar3;
                dalVar = dalVar3;
            } catch (Exception unused2) {
                eal.c = dalVar2;
                dalVar = dalVar2;
            }
        }
        if (dalVar != dalVar2 && (method = dalVar.a) != null && (objInvoke = method.invoke(x23Var.getClass(), null)) != null && (method2 = dalVar.b) != null && (objInvoke2 = method2.invoke(objInvoke, null)) != null) {
            Method method3 = dalVar.c;
            Object objInvoke3 = method3 != null ? method3.invoke(objInvoke2, null) : null;
            if (objInvoke3 instanceof String) {
                str = (String) objInvoke3;
            }
        }
        if (str == null) {
            string = pf8Var.c();
        } else {
            StringBuilder sbT = d6e.t(str, '/');
            sbT.append(pf8Var.c());
            string = sbT.toString();
        }
        return new StackTraceElement(string, pf8Var.m(), pf8Var.f(), i);
    }

    public static void H(boolean z) {
        if (!z) {
            throw new ValidationException("Must be true");
        }
    }

    public static void I(String str) {
        if (str == null || str.length() == 0) {
            throw new ValidationException("String must not be empty");
        }
    }

    public static void J(String str, String str2) {
        if (str.length() == 0) {
            throw new ValidationException(str2);
        }
    }

    public static void K(Object obj) {
        if (obj == null) {
            throw new ValidationException("Object must not be null");
        }
    }

    public static void L(AuthenticationToken authenticationToken) {
        boolean zEquals;
        egc egcVar = pl40.g;
        pl40 pl40Var = pl40.h;
        if (pl40Var == null) {
            synchronized (egcVar) {
                pl40Var = pl40.h;
                if (pl40Var == null) {
                    pl40 pl40Var2 = new pl40(g7.j(y8c.a()), new z340((byte) 6));
                    pl40.h = pl40Var2;
                    pl40Var = pl40Var2;
                }
            }
        }
        AuthenticationToken authenticationToken2 = (AuthenticationToken) pl40Var.e;
        pl40Var.e = authenticationToken;
        z340 z340Var = (z340) pl40Var.d;
        if (authenticationToken != null) {
            try {
                ((SharedPreferences) z340Var.c).edit().putString("com.facebook.AuthenticationManager.CachedAuthenticationToken", authenticationToken.a().toString()).apply();
            } catch (JSONException unused) {
            }
        } else {
            ((SharedPreferences) z340Var.c).edit().remove("com.facebook.AuthenticationManager.CachedAuthenticationToken").apply();
            bb20.p(y8c.a());
        }
        if (authenticationToken2 == null) {
            zEquals = authenticationToken == null;
        } else {
            zEquals = authenticationToken2.equals(authenticationToken);
        }
        if (zEquals) {
            return;
        }
        Intent intent = new Intent(y8c.a(), (Class<?>) AuthenticationTokenManager$CurrentAuthenticationTokenChangedBroadcastReceiver.class);
        intent.setAction("com.facebook.sdk.ACTION_CURRENT_AUTHENTICATION_TOKEN_CHANGED");
        intent.putExtra("com.facebook.sdk.EXTRA_OLD_AUTHENTICATION_TOKEN", authenticationToken2);
        intent.putExtra("com.facebook.sdk.EXTRA_NEW_AUTHENTICATION_TOKEN", authenticationToken);
        ((g7) pl40Var.c).s(intent);
    }

    public static void M(i550 i550Var, float f2) {
        kwt kwtVar = (kwt) i550Var.c;
        CardView cardView = (CardView) i550Var.d;
        boolean useCompatPadding = cardView.getUseCompatPadding();
        boolean preventCornerOverlap = cardView.getPreventCornerOverlap();
        if (f2 != kwtVar.e || kwtVar.f != useCompatPadding || kwtVar.g != preventCornerOverlap) {
            kwtVar.e = f2;
            kwtVar.f = useCompatPadding;
            kwtVar.g = preventCornerOverlap;
            kwtVar.b(null);
            kwtVar.invalidateSelf();
        }
        if (!cardView.getUseCompatPadding()) {
            i550Var.C(0, 0, 0, 0);
            return;
        }
        kwt kwtVar2 = (kwt) i550Var.c;
        float f3 = kwtVar2.e;
        float f4 = kwtVar2.a;
        int iCeil = (int) Math.ceil(lwt.a(f3, f4, cardView.getPreventCornerOverlap()));
        int iCeil2 = (int) Math.ceil(lwt.b(f3, f4, cardView.getPreventCornerOverlap()));
        i550Var.C(iCeil, iCeil2, iCeil, iCeil2);
    }

    public static m0a N(tmm tmmVar) {
        int i = q1a.a[tmmVar.ordinal()];
        if (i == 1) {
            return m0a.Moderate;
        }
        if (i == 2) {
            return m0a.Difficult;
        }
        if (i == 3) {
            return m0a.Difficult;
        }
        k530.a();
        return null;
    }

    public static void O(List list) {
        for (ocn ocnVar : ocn.values()) {
            List list2 = list;
            if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                Iterator it = list2.iterator();
                while (it.hasNext() && ((mcn) it.next()).a != ocnVar) {
                }
            }
        }
    }

    public static final o7l P(o7l o7lVar, ab1 ab1Var) {
        return o7lVar.d(new f49(ab1Var, g));
    }

    public static final o7l Q(o7l o7lVar, ab1 ab1Var) {
        return o7lVar.d(new f49(ab1Var, f));
    }

    public static final void a(rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(974816855);
        if (wceVar.t0(i & 1, i != 0)) {
            vlf vlfVar = vlf.u;
            apy apyVar = new apy(" ⚠");
            mx8 mx8Var = zfx.a;
            vlfVar.I(apyVar, ut3.J0(l7l.b, 4.0f, 0.0f, 0.0f, 0.0f, 14), null, g19.d, null, 0, 0, null, null, null, wceVar, 48, 0, 1012);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new l07(i, (byte) 14);
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x01c6  */
    /* JADX WARN: Code duplicated, block: B:103:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x0052  */
    /* JADX WARN: Code duplicated, block: B:28:0x0056  */
    /* JADX WARN: Code duplicated, block: B:30:0x005e  */
    /* JADX WARN: Code duplicated, block: B:31:0x0061  */
    /* JADX WARN: Code duplicated, block: B:34:0x0067  */
    /* JADX WARN: Code duplicated, block: B:37:0x006d  */
    /* JADX WARN: Code duplicated, block: B:40:0x0074  */
    /* JADX WARN: Code duplicated, block: B:42:0x007a  */
    /* JADX WARN: Code duplicated, block: B:43:0x007d  */
    /* JADX WARN: Code duplicated, block: B:47:0x0085  */
    /* JADX WARN: Code duplicated, block: B:50:0x008d  */
    /* JADX WARN: Code duplicated, block: B:52:0x0093  */
    /* JADX WARN: Code duplicated, block: B:53:0x0096  */
    /* JADX WARN: Code duplicated, block: B:57:0x009e  */
    /* JADX WARN: Code duplicated, block: B:59:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:60:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:64:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:65:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:68:0x00be  */
    /* JADX WARN: Code duplicated, block: B:77:0x00e6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:78:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:79:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:81:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:84:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:85:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:88:0x0105  */
    /* JADX WARN: Code duplicated, block: B:92:0x0125  */
    /* JADX WARN: Code duplicated, block: B:96:0x014d  */
    /* JADX WARN: Code duplicated, block: B:98:0x01b2  */
    public static final void b(o7l o7lVar, rwv rwvVar, float f2, ufx ufxVar, to6 to6Var, final boolean z, ufx ufxVar2, final gh5 gh5Var, final gh5 gh5Var2, rk5 rk5Var, final int i, final int i2) {
        o7l o7lVar2;
        int i3;
        rwv rwvVar2;
        int i4;
        ufx ufxVar3;
        boolean z2;
        wce wceVar;
        final to6 to6Var2;
        final o7l o7lVar3;
        final rwv rwvVar3;
        final ufx ufxVar4;
        final float f3;
        final ufx ufxVar5;
        f6s f6sVarE;
        int i5;
        pk5 pk5Var;
        o7l o7lVar4;
        ufx ufxVar6;
        Object objO0;
        int i6;
        float f4;
        ufx ufxVar7;
        o7l o7lVar5;
        to6 to6Var3;
        Object objO1;
        d6l d6lVarO;
        boolean zH;
        Object objO2;
        int i7;
        int i8;
        int i9;
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(-1810276448);
        int i10 = i2 & 1;
        if (i10 != 0) {
            i3 = i | 6;
            o7lVar2 = o7lVar;
        } else if ((i & 6) == 0) {
            o7lVar2 = o7lVar;
            i3 = (wceVar2.h(o7lVar2) ? 4 : 2) | i;
        } else {
            o7lVar2 = o7lVar;
            i3 = i;
        }
        int i11 = i2 & 2;
        if (i11 == 0) {
            if ((i & 48) == 0) {
                rwvVar2 = rwvVar;
                i3 |= wceVar2.h(rwvVar2) ? 32 : 16;
            }
            i4 = i3 | 384;
            if ((i & 3072) == 0) {
                if ((i2 & 8) == 0) {
                    ufxVar3 = ufxVar;
                    int i12 = wceVar2.h(ufxVar3) ? 2048 : 1024;
                    i4 |= i12;
                } else {
                    ufxVar3 = ufxVar;
                }
                i4 |= i12;
            } else {
                ufxVar3 = ufxVar;
            }
            if ((i & 24576) == 0) {
                i4 |= 8192;
            }
            if ((196608 & i) == 0) {
                if (wceVar2.i(z)) {
                    i9 = 131072;
                } else {
                    i9 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
                }
                i4 |= i9;
            }
            if ((1572864 & i) == 0) {
                i4 |= 524288;
            }
            if ((12582912 & i) == 0) {
                if (wceVar2.j(gh5Var)) {
                    i8 = 8388608;
                } else {
                    i8 = 4194304;
                }
                i4 |= i8;
            }
            if ((100663296 & i) == 0) {
                if (wceVar2.j(gh5Var2)) {
                    i7 = 67108864;
                } else {
                    i7 = 33554432;
                }
                i4 |= i7;
            }
            if ((38347923 & i4) != 38347922) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (wceVar2.t0(i4 & 1, z2)) {
                wceVar2.y0();
                i5 = i & 1;
                pk5Var = qk5.a;
                if (i5 != 0 || wceVar2.R()) {
                    if (i10 != 0) {
                        o7lVar4 = l7l.b;
                    } else {
                        o7lVar4 = o7lVar2;
                    }
                    if (i11 != 0) {
                        rwvVar2 = uh3.a;
                    }
                    float f5 = uh3.b;
                    if ((i2 & 8) != 0) {
                        mx8 mx8Var = zfx.a;
                        ufxVar6 = x19.d;
                        i4 &= -7169;
                    } else {
                        ufxVar6 = ufxVar3;
                    }
                    objO0 = wceVar2.o0();
                    if (objO0 == pk5Var) {
                        objO0 = isg.y(h.b, wceVar2);
                        wceVar2.R0(objO0);
                    }
                    mx8 mx8Var2 = zfx.a;
                    i6 = i4 & (-3727361);
                    f4 = f5;
                    ufxVar7 = py8.d;
                    o7lVar5 = o7lVar4;
                    to6Var3 = (to6) objO0;
                } else {
                    wceVar2.w0();
                    if ((i2 & 8) != 0) {
                        i4 &= -7169;
                    }
                    f4 = f2;
                    i6 = i4 & (-3727361);
                    o7lVar5 = o7lVar2;
                    ufxVar6 = ufxVar3;
                    to6Var3 = to6Var;
                    ufxVar7 = ufxVar2;
                }
                wceVar2.x();
                e6l e6lVar = e6l.Hidden;
                objO1 = wceVar2.o0();
                if (objO1 == pk5Var) {
                    objO1 = new y92((byte) 18);
                    wceVar2.R0(objO1);
                }
                d6lVarO = e250.O(e6lVar, (Function1) objO1, wceVar2, 3462, 2);
                int i13 = i6 >> 9;
                d6lVarO.getClass();
                zH = wceVar2.h(d6lVarO) | wceVar2.h(to6Var3);
                objO2 = wceVar2.o0();
                if (zH || objO2 == pk5Var) {
                    objO2 = new th3(d6lVarO, to6Var3);
                    wceVar2.R0(objO2);
                }
                th3 th3Var = (th3) objO2;
                o7l o7lVar6 = o7lVar5;
                long j = ufxVar7.a(wceVar2, 0).a;
                to6 to6Var4 = to6Var3;
                long j2 = ufxVar6.a(wceVar2, i13 & 14).a;
                gh5 gh5VarK = szr.K(967885390, wceVar2, new gi3(z, (Object) th3Var, (Object) gh5Var2, (byte) 0));
                gh5 gh5VarK2 = szr.K(1154231431, wceVar2, new vc(gh5Var, th3Var, (byte) 27));
                int i14 = ((i6 << 3) & SyslogConstants.LOG_ALERT) | 805306886;
                int i15 = i6 << 9;
                wceVar = wceVar2;
                rwv rwvVar4 = rwvVar2;
                e250.z(gh5VarK, o7lVar6, d6lVarO, false, rwvVar4, f4, j, j, j2, gh5VarK2, wceVar, i14 | (57344 & i15) | (i15 & 458752));
                ufxVar5 = ufxVar7;
                ufxVar4 = ufxVar6;
                o7lVar3 = o7lVar6;
                rwvVar3 = rwvVar4;
                f3 = f4;
                to6Var2 = to6Var4;
            } else {
                wceVar = wceVar2;
                wceVar.w0();
                to6Var2 = to6Var;
                o7lVar3 = o7lVar2;
                rwvVar3 = rwvVar2;
                ufxVar4 = ufxVar3;
                f3 = f2;
                ufxVar5 = ufxVar2;
            }
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new Function2() { // from class: hi3
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        tb20.b(o7lVar3, rwvVar3, f3, ufxVar4, to6Var2, z, ufxVar5, gh5Var, gh5Var2, (rk5) obj, p45.i0(i | 1), i2);
                        return Unit.a;
                    }
                };
            }
        }
        i3 |= 48;
        rwvVar2 = rwvVar;
        i4 = i3 | 384;
        if ((i & 3072) == 0) {
            if ((i2 & 8) == 0) {
                ufxVar3 = ufxVar;
                if (wceVar2.h(ufxVar3)) {
                }
                i4 |= i12;
            } else {
                ufxVar3 = ufxVar;
            }
            i4 |= i12;
        } else {
            ufxVar3 = ufxVar;
        }
        if ((i & 24576) == 0) {
            i4 |= 8192;
        }
        if ((196608 & i) == 0) {
            if (wceVar2.i(z)) {
                i9 = 131072;
            } else {
                i9 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
            }
            i4 |= i9;
        }
        if ((1572864 & i) == 0) {
            i4 |= 524288;
        }
        if ((12582912 & i) == 0) {
            if (wceVar2.j(gh5Var)) {
                i8 = 8388608;
            } else {
                i8 = 4194304;
            }
            i4 |= i8;
        }
        if ((100663296 & i) == 0) {
            if (wceVar2.j(gh5Var2)) {
                i7 = 67108864;
            } else {
                i7 = 33554432;
            }
            i4 |= i7;
        }
        if ((38347923 & i4) != 38347922) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (wceVar2.t0(i4 & 1, z2)) {
            wceVar2.y0();
            i5 = i & 1;
            pk5Var = qk5.a;
            if (i5 != 0) {
                if (i10 != 0) {
                    o7lVar4 = l7l.b;
                } else {
                    o7lVar4 = o7lVar2;
                }
                if (i11 != 0) {
                    rwvVar2 = uh3.a;
                }
                float f6 = uh3.b;
                if ((i2 & 8) != 0) {
                    mx8 mx8Var3 = zfx.a;
                    ufxVar6 = x19.d;
                    i4 &= -7169;
                } else {
                    ufxVar6 = ufxVar3;
                }
                objO0 = wceVar2.o0();
                if (objO0 == pk5Var) {
                    objO0 = isg.y(h.b, wceVar2);
                    wceVar2.R0(objO0);
                }
                mx8 mx8Var4 = zfx.a;
                i6 = i4 & (-3727361);
                f4 = f6;
                ufxVar7 = py8.d;
                o7lVar5 = o7lVar4;
                to6Var3 = (to6) objO0;
            } else {
                if (i10 != 0) {
                    o7lVar4 = l7l.b;
                } else {
                    o7lVar4 = o7lVar2;
                }
                if (i11 != 0) {
                    rwvVar2 = uh3.a;
                }
                float f7 = uh3.b;
                if ((i2 & 8) != 0) {
                    mx8 mx8Var5 = zfx.a;
                    ufxVar6 = x19.d;
                    i4 &= -7169;
                } else {
                    ufxVar6 = ufxVar3;
                }
                objO0 = wceVar2.o0();
                if (objO0 == pk5Var) {
                    objO0 = isg.y(h.b, wceVar2);
                    wceVar2.R0(objO0);
                }
                mx8 mx8Var6 = zfx.a;
                i6 = i4 & (-3727361);
                f4 = f7;
                ufxVar7 = py8.d;
                o7lVar5 = o7lVar4;
                to6Var3 = (to6) objO0;
            }
            wceVar2.x();
            e6l e6lVar2 = e6l.Hidden;
            objO1 = wceVar2.o0();
            if (objO1 == pk5Var) {
                objO1 = new y92((byte) 18);
                wceVar2.R0(objO1);
            }
            d6lVarO = e250.O(e6lVar2, (Function1) objO1, wceVar2, 3462, 2);
            int i16 = i6 >> 9;
            d6lVarO.getClass();
            zH = wceVar2.h(d6lVarO) | wceVar2.h(to6Var3);
            objO2 = wceVar2.o0();
            if (zH) {
                objO2 = new th3(d6lVarO, to6Var3);
                wceVar2.R0(objO2);
            } else {
                objO2 = new th3(d6lVarO, to6Var3);
                wceVar2.R0(objO2);
            }
            th3 th3Var2 = (th3) objO2;
            o7l o7lVar7 = o7lVar5;
            long j3 = ufxVar7.a(wceVar2, 0).a;
            to6 to6Var5 = to6Var3;
            long j4 = ufxVar6.a(wceVar2, i16 & 14).a;
            gh5 gh5VarK3 = szr.K(967885390, wceVar2, new gi3(z, (Object) th3Var2, (Object) gh5Var2, (byte) 0));
            gh5 gh5VarK4 = szr.K(1154231431, wceVar2, new vc(gh5Var, th3Var2, (byte) 27));
            int i17 = ((i6 << 3) & SyslogConstants.LOG_ALERT) | 805306886;
            int i18 = i6 << 9;
            wceVar = wceVar2;
            rwv rwvVar5 = rwvVar2;
            e250.z(gh5VarK3, o7lVar7, d6lVarO, false, rwvVar5, f4, j3, j3, j4, gh5VarK4, wceVar, i17 | (57344 & i18) | (i18 & 458752));
            ufxVar5 = ufxVar7;
            ufxVar4 = ufxVar6;
            o7lVar3 = o7lVar7;
            rwvVar3 = rwvVar5;
            f3 = f4;
            to6Var2 = to6Var5;
        } else {
            wceVar = wceVar2;
            wceVar.w0();
            to6Var2 = to6Var;
            o7lVar3 = o7lVar2;
            rwvVar3 = rwvVar2;
            ufxVar4 = ufxVar3;
            f3 = f2;
            ufxVar5 = ufxVar2;
        }
        f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new Function2() { // from class: hi3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    tb20.b(o7lVar3, rwvVar3, f3, ufxVar4, to6Var2, z, ufxVar5, gh5Var, gh5Var2, (rk5) obj, p45.i0(i | 1), i2);
                    return Unit.a;
                }
            };
        }
    }

    public static final void c(boolean z, th3 th3Var, gh5 gh5Var, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1901214979);
        int i2 = (wceVar.i(z) ? 4 : 2) | i | (wceVar.h(th3Var) ? 32 : 16) | (wceVar.j(gh5Var) ? 256 : 128);
        if (wceVar.t0(i2 & 1, (i2 & 147) != 146)) {
            x05 x05VarA = v05.a(al6.d, jy9.p, wceVar, 48);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            l7l l7lVar = l7l.b;
            o7l o7lVarF = e78.F(wceVar, l7lVar);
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
            if (z) {
                wceVar.F0(-438388027);
                p510.e(ut3.F0(l7lVar, 6.0f), wceVar, 6);
                wceVar.w(false);
            } else {
                wceVar.F0(-438261175);
                wceVar.w(false);
            }
            gh5Var.invoke(th3Var, wceVar, Integer.valueOf((i2 >> 3) & 126));
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new dy(z, (Object) th3Var, (b4e) gh5Var, i, (byte) 4);
        }
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0051  */
    /* JADX WARN: Code duplicated, block: B:32:0x0055  */
    /* JADX WARN: Code duplicated, block: B:34:0x005d  */
    /* JADX WARN: Code duplicated, block: B:35:0x0060  */
    /* JADX WARN: Code duplicated, block: B:38:0x0066  */
    /* JADX WARN: Code duplicated, block: B:41:0x006c  */
    /* JADX WARN: Code duplicated, block: B:43:0x0071  */
    /* JADX WARN: Code duplicated, block: B:45:0x0075  */
    /* JADX WARN: Code duplicated, block: B:47:0x007d  */
    /* JADX WARN: Code duplicated, block: B:48:0x0080  */
    /* JADX WARN: Code duplicated, block: B:52:0x008a  */
    /* JADX WARN: Code duplicated, block: B:53:0x008c  */
    /* JADX WARN: Code duplicated, block: B:56:0x0095  */
    /* JADX WARN: Code duplicated, block: B:58:0x009e  */
    /* JADX WARN: Code duplicated, block: B:65:0x00af A[PHI: r3 r4 r5
  0x00af: PHI (r3v17 int) = (r3v10 int), (r3v19 int) binds: [B:72:0x00c1, B:64:0x00ae] A[DONT_GENERATE, DONT_INLINE]
  0x00af: PHI (r4v21 ufx) = (r4v6 ufx), (r4v23 ufx) binds: [B:72:0x00c1, B:64:0x00ae] A[DONT_GENERATE, DONT_INLINE]
  0x00af: PHI (r5v14 o7l) = (r5v4 o7l), (r5v2 o7l) binds: [B:72:0x00c1, B:64:0x00ae] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:66:0x00b2 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:67:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:70:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:71:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:73:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:77:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:80:0x0137  */
    /* JADX WARN: Code duplicated, block: B:81:0x013b  */
    /* JADX WARN: Code duplicated, block: B:84:0x017a  */
    /* JADX WARN: Code duplicated, block: B:86:0x017e  */
    /* JADX WARN: Code duplicated, block: B:89:0x01ea  */
    /* JADX WARN: Code duplicated, block: B:90:0x01ee  */
    /* JADX WARN: Code duplicated, block: B:93:0x021c  */
    /* JADX WARN: Code duplicated, block: B:96:0x0228  */
    /* JADX WARN: Code duplicated, block: B:98:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static final void d(cpy cpyVar, boolean z, o7l o7lVar, ufx ufxVar, y3e y3eVar, rk5 rk5Var, int i, int i2) {
        int i3;
        o7l o7lVar2;
        ufx ufxVar2;
        int i4;
        y3e y3eVar2;
        int i5;
        y3e y3eVar3;
        boolean z2;
        o7l o7lVar3;
        ufx ufxVar3;
        wce wceVar;
        y3e y3eVar4;
        y3e y3eVar5;
        f6s f6sVarE;
        int i6;
        l7l l7lVar;
        ufx ufxVar4;
        int i7;
        y3e y3eVar6;
        float fW;
        w5x w5xVarB;
        vuh vuhVar;
        boolean zH;
        Object objO0;
        wce wceVar2;
        wce wceVar3 = (wce) rk5Var;
        wceVar3.H0(-33331246);
        if ((i & 6) == 0) {
            i3 = (wceVar3.h(cpyVar) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= wceVar3.i(z) ? 32 : 16;
        }
        int i8 = i2 & 4;
        if (i8 == 0) {
            if ((i & 384) == 0) {
                o7lVar2 = o7lVar;
                i3 |= wceVar3.h(o7lVar2) ? 256 : 128;
            }
            if ((i & 3072) == 0) {
                if ((i2 & 8) == 0) {
                    ufxVar2 = ufxVar;
                    int i9 = wceVar3.h(ufxVar2) ? 2048 : 1024;
                    i3 |= i9;
                } else {
                    ufxVar2 = ufxVar;
                }
                i3 |= i9;
            } else {
                ufxVar2 = ufxVar;
            }
            i4 = i2 & 16;
            if (i4 != 0) {
                if ((i & 24576) == 0) {
                    y3eVar2 = y3eVar;
                    if (wceVar3.j(y3eVar2)) {
                        i5 = 16384;
                    } else {
                        i5 = 8192;
                    }
                    i3 |= i5;
                    y3eVar3 = y3eVar2;
                }
                if ((i3 & 9363) != 9362) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (wceVar3.t0(i3 & 1, z2)) {
                    wceVar3.y0();
                    i6 = i & 1;
                    l7lVar = l7l.b;
                    if (i6 != 0 || wceVar3.R()) {
                        if (i8 != 0) {
                            o7lVar2 = l7lVar;
                        }
                        if ((i2 & 8) != 0) {
                            mx8 mx8Var = zfx.a;
                            ufxVar4 = l29.d;
                            i3 &= -7169;
                        } else {
                            ufxVar4 = ufxVar2;
                        }
                        if (i4 != 0) {
                            i7 = i3;
                            y3eVar6 = mwr.a;
                        }
                        wceVar3.x();
                        float fW2 = yg8.w(wceVar3, riy.Size200.getSize());
                        riy riyVar = riy.Size400;
                        fW = fW2 / yg8.w(wceVar3, riyVar.getSize());
                        if (!z) {
                            fW = 1.0f;
                        }
                        int i10 = i7;
                        w5xVarB = ub1.b(fW, uq50.o0(200, 0, null, 6), "collapsingTitleScale", wceVar3, 3120, 20);
                        o7l o7lVarG0 = ut3.G0(phw.e(o7lVar2, 1.0f), y29.G, y29.A);
                        ofj ofjVar = al6.h;
                        ja3 ja3Var = jy9.m;
                        idu iduVarA = hdu.a(ofjVar, ja3Var, wceVar3, 54);
                        int iHashCode = Long.hashCode(wceVar3.T);
                        q2q q2qVarP = wceVar3.p();
                        o7l o7lVarF = e78.F(wceVar3, o7lVarG0);
                        jk5.j0.getClass();
                        vuhVar = ik5.b;
                        wceVar3.J0();
                        if (wceVar3.S) {
                            wceVar3.o(vuhVar);
                        } else {
                            wceVar3.U0();
                        }
                        wa1 wa1Var = ik5.g;
                        h7z.f(wceVar3, iduVarA, wa1Var);
                        wa1 wa1Var2 = ik5.f;
                        h7z.f(wceVar3, q2qVarP, wa1Var2);
                        Integer numValueOf = Integer.valueOf(iHashCode);
                        wa1 wa1Var3 = ik5.j;
                        h7z.b(wceVar3, numValueOf, wa1Var3);
                        qa0 qa0Var = ik5.k;
                        h7z.e(wceVar3, qa0Var);
                        wa1 wa1Var4 = ik5.d;
                        h7z.f(wceVar3, o7lVarF, wa1Var4);
                        vlf vlfVar = vlf.u;
                        kdu kduVar = kdu.a;
                        ufx ufxVar5 = ufxVar4;
                        o7l o7lVarA = kduVar.a(1.0f, l7lVar, false);
                        zH = wceVar3.h(w5xVarB);
                        objO0 = wceVar3.o0();
                        o7l o7lVar4 = o7lVar2;
                        if (zH || objO0 == qk5.a) {
                            objO0 = new u03(w5xVarB, (byte) 2);
                            wceVar3.R0(objO0);
                        }
                        y3e y3eVar7 = y3eVar6;
                        vlfVar.y(cpyVar, ln1.Z(o7lVarA, (Function1) objO0), null, ufxVar5, riyVar, null, null, 2, 1, null, wceVar3, (i10 & 14) | 113270784 | (i10 & 7168), 0, 612);
                        wceVar2 = wceVar3;
                        int i11 = ((i10 >> 3) & 7168) | 384;
                        idu iduVarA2 = hdu.a(al6.b, ja3Var, wceVar2, 48);
                        int iHashCode2 = Long.hashCode(wceVar2.T);
                        q2q q2qVarP2 = wceVar2.p();
                        o7l o7lVarF2 = e78.F(wceVar2, l7lVar);
                        wceVar2.J0();
                        if (wceVar2.S) {
                            wceVar2.o(vuhVar);
                        } else {
                            wceVar2.U0();
                        }
                        h7z.f(wceVar2, iduVarA2, wa1Var);
                        h7z.f(wceVar2, q2qVarP2, wa1Var2);
                        u.A(iHashCode2, wceVar2, wa1Var3, wceVar2, qa0Var);
                        h7z.f(wceVar2, o7lVarF2, wa1Var4);
                        y3e y3eVar8 = y3eVar7;
                        y3eVar8.invoke(kduVar, wceVar2, Integer.valueOf(((i11 >> 6) & SyslogConstants.LOG_ALERT) | 6));
                        wceVar2.w(true);
                        wceVar2.w(true);
                        ufxVar3 = ufxVar5;
                        o7lVar3 = o7lVar4;
                        y3eVar4 = y3eVar8;
                        wceVar = wceVar2;
                    } else {
                        wceVar3.w0();
                        if ((i2 & 8) != 0) {
                            i3 &= -7169;
                        }
                        ufxVar4 = ufxVar2;
                    }
                    i7 = i3;
                    y3eVar6 = y3eVar3;
                    wceVar3.x();
                    float fW3 = yg8.w(wceVar3, riy.Size200.getSize());
                    riy riyVar2 = riy.Size400;
                    fW = fW3 / yg8.w(wceVar3, riyVar2.getSize());
                    if (!z) {
                        fW = 1.0f;
                    }
                    int i12 = i7;
                    w5xVarB = ub1.b(fW, uq50.o0(200, 0, null, 6), "collapsingTitleScale", wceVar3, 3120, 20);
                    o7l o7lVarG1 = ut3.G0(phw.e(o7lVar2, 1.0f), y29.G, y29.A);
                    ofj ofjVar2 = al6.h;
                    ja3 ja3Var2 = jy9.m;
                    idu iduVarA3 = hdu.a(ofjVar2, ja3Var2, wceVar3, 54);
                    int iHashCode3 = Long.hashCode(wceVar3.T);
                    q2q q2qVarP3 = wceVar3.p();
                    o7l o7lVarF3 = e78.F(wceVar3, o7lVarG1);
                    jk5.j0.getClass();
                    vuhVar = ik5.b;
                    wceVar3.J0();
                    if (wceVar3.S) {
                        wceVar3.o(vuhVar);
                    } else {
                        wceVar3.U0();
                    }
                    wa1 wa1Var5 = ik5.g;
                    h7z.f(wceVar3, iduVarA3, wa1Var5);
                    wa1 wa1Var6 = ik5.f;
                    h7z.f(wceVar3, q2qVarP3, wa1Var6);
                    Integer numValueOf2 = Integer.valueOf(iHashCode3);
                    wa1 wa1Var7 = ik5.j;
                    h7z.b(wceVar3, numValueOf2, wa1Var7);
                    qa0 qa0Var2 = ik5.k;
                    h7z.e(wceVar3, qa0Var2);
                    wa1 wa1Var8 = ik5.d;
                    h7z.f(wceVar3, o7lVarF3, wa1Var8);
                    vlf vlfVar2 = vlf.u;
                    kdu kduVar2 = kdu.a;
                    ufx ufxVar6 = ufxVar4;
                    o7l o7lVarA2 = kduVar2.a(1.0f, l7lVar, false);
                    zH = wceVar3.h(w5xVarB);
                    objO0 = wceVar3.o0();
                    o7l o7lVar5 = o7lVar2;
                    if (zH) {
                        objO0 = new u03(w5xVarB, (byte) 2);
                        wceVar3.R0(objO0);
                    } else {
                        objO0 = new u03(w5xVarB, (byte) 2);
                        wceVar3.R0(objO0);
                    }
                    y3e y3eVar9 = y3eVar6;
                    vlfVar2.y(cpyVar, ln1.Z(o7lVarA2, (Function1) objO0), null, ufxVar6, riyVar2, null, null, 2, 1, null, wceVar3, (i12 & 14) | 113270784 | (i12 & 7168), 0, 612);
                    wceVar2 = wceVar3;
                    int i13 = ((i12 >> 3) & 7168) | 384;
                    idu iduVarA4 = hdu.a(al6.b, ja3Var2, wceVar2, 48);
                    int iHashCode4 = Long.hashCode(wceVar2.T);
                    q2q q2qVarP4 = wceVar2.p();
                    o7l o7lVarF4 = e78.F(wceVar2, l7lVar);
                    wceVar2.J0();
                    if (wceVar2.S) {
                        wceVar2.o(vuhVar);
                    } else {
                        wceVar2.U0();
                    }
                    h7z.f(wceVar2, iduVarA4, wa1Var5);
                    h7z.f(wceVar2, q2qVarP4, wa1Var6);
                    u.A(iHashCode4, wceVar2, wa1Var7, wceVar2, qa0Var2);
                    h7z.f(wceVar2, o7lVarF4, wa1Var8);
                    y3e y3eVar10 = y3eVar9;
                    y3eVar10.invoke(kduVar2, wceVar2, Integer.valueOf(((i13 >> 6) & SyslogConstants.LOG_ALERT) | 6));
                    wceVar2.w(true);
                    wceVar2.w(true);
                    ufxVar3 = ufxVar6;
                    o7lVar3 = o7lVar5;
                    y3eVar4 = y3eVar10;
                    wceVar = wceVar2;
                } else {
                    wceVar3.w0();
                    o7lVar3 = o7lVar2;
                    ufxVar3 = ufxVar2;
                    y3eVar4 = y3eVar3;
                    wceVar = wceVar3;
                }
                y3eVar5 = y3eVar4;
                f6sVarE = wceVar.E();
                if (f6sVarE != null) {
                    f6sVarE.d = new v73(cpyVar, z, o7lVar3, ufxVar3, y3eVar5, i, i2);
                }
            }
            i3 |= 24576;
            y3eVar3 = y3eVar;
            if ((i3 & 9363) != 9362) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (wceVar3.t0(i3 & 1, z2)) {
                wceVar3.y0();
                i6 = i & 1;
                l7lVar = l7l.b;
                if (i6 != 0) {
                    if (i8 != 0) {
                        o7lVar2 = l7lVar;
                    }
                    if ((i2 & 8) != 0) {
                        mx8 mx8Var2 = zfx.a;
                        ufxVar4 = l29.d;
                        i3 &= -7169;
                    } else {
                        ufxVar4 = ufxVar2;
                    }
                    if (i4 != 0) {
                        i7 = i3;
                        y3eVar6 = mwr.a;
                    } else {
                        i7 = i3;
                        y3eVar6 = y3eVar3;
                    }
                } else {
                    if (i8 != 0) {
                        o7lVar2 = l7lVar;
                    }
                    if ((i2 & 8) != 0) {
                        mx8 mx8Var3 = zfx.a;
                        ufxVar4 = l29.d;
                        i3 &= -7169;
                    } else {
                        ufxVar4 = ufxVar2;
                    }
                    if (i4 != 0) {
                        i7 = i3;
                        y3eVar6 = mwr.a;
                    } else {
                        i7 = i3;
                        y3eVar6 = y3eVar3;
                    }
                }
                wceVar3.x();
                float fW4 = yg8.w(wceVar3, riy.Size200.getSize());
                riy riyVar3 = riy.Size400;
                fW = fW4 / yg8.w(wceVar3, riyVar3.getSize());
                if (!z) {
                    fW = 1.0f;
                }
                int i14 = i7;
                w5xVarB = ub1.b(fW, uq50.o0(200, 0, null, 6), "collapsingTitleScale", wceVar3, 3120, 20);
                o7l o7lVarG2 = ut3.G0(phw.e(o7lVar2, 1.0f), y29.G, y29.A);
                ofj ofjVar3 = al6.h;
                ja3 ja3Var3 = jy9.m;
                idu iduVarA5 = hdu.a(ofjVar3, ja3Var3, wceVar3, 54);
                int iHashCode5 = Long.hashCode(wceVar3.T);
                q2q q2qVarP5 = wceVar3.p();
                o7l o7lVarF5 = e78.F(wceVar3, o7lVarG2);
                jk5.j0.getClass();
                vuhVar = ik5.b;
                wceVar3.J0();
                if (wceVar3.S) {
                    wceVar3.o(vuhVar);
                } else {
                    wceVar3.U0();
                }
                wa1 wa1Var9 = ik5.g;
                h7z.f(wceVar3, iduVarA5, wa1Var9);
                wa1 wa1Var10 = ik5.f;
                h7z.f(wceVar3, q2qVarP5, wa1Var10);
                Integer numValueOf3 = Integer.valueOf(iHashCode5);
                wa1 wa1Var11 = ik5.j;
                h7z.b(wceVar3, numValueOf3, wa1Var11);
                qa0 qa0Var3 = ik5.k;
                h7z.e(wceVar3, qa0Var3);
                wa1 wa1Var12 = ik5.d;
                h7z.f(wceVar3, o7lVarF5, wa1Var12);
                vlf vlfVar3 = vlf.u;
                kdu kduVar3 = kdu.a;
                ufx ufxVar7 = ufxVar4;
                o7l o7lVarA3 = kduVar3.a(1.0f, l7lVar, false);
                zH = wceVar3.h(w5xVarB);
                objO0 = wceVar3.o0();
                o7l o7lVar6 = o7lVar2;
                if (zH) {
                    objO0 = new u03(w5xVarB, (byte) 2);
                    wceVar3.R0(objO0);
                } else {
                    objO0 = new u03(w5xVarB, (byte) 2);
                    wceVar3.R0(objO0);
                }
                y3e y3eVar11 = y3eVar6;
                vlfVar3.y(cpyVar, ln1.Z(o7lVarA3, (Function1) objO0), null, ufxVar7, riyVar3, null, null, 2, 1, null, wceVar3, (i14 & 14) | 113270784 | (i14 & 7168), 0, 612);
                wceVar2 = wceVar3;
                int i15 = ((i14 >> 3) & 7168) | 384;
                idu iduVarA6 = hdu.a(al6.b, ja3Var3, wceVar2, 48);
                int iHashCode6 = Long.hashCode(wceVar2.T);
                q2q q2qVarP6 = wceVar2.p();
                o7l o7lVarF6 = e78.F(wceVar2, l7lVar);
                wceVar2.J0();
                if (wceVar2.S) {
                    wceVar2.o(vuhVar);
                } else {
                    wceVar2.U0();
                }
                h7z.f(wceVar2, iduVarA6, wa1Var9);
                h7z.f(wceVar2, q2qVarP6, wa1Var10);
                u.A(iHashCode6, wceVar2, wa1Var11, wceVar2, qa0Var3);
                h7z.f(wceVar2, o7lVarF6, wa1Var12);
                y3e y3eVar12 = y3eVar11;
                y3eVar12.invoke(kduVar3, wceVar2, Integer.valueOf(((i15 >> 6) & SyslogConstants.LOG_ALERT) | 6));
                wceVar2.w(true);
                wceVar2.w(true);
                ufxVar3 = ufxVar7;
                o7lVar3 = o7lVar6;
                y3eVar4 = y3eVar12;
                wceVar = wceVar2;
            } else {
                wceVar3.w0();
                o7lVar3 = o7lVar2;
                ufxVar3 = ufxVar2;
                y3eVar4 = y3eVar3;
                wceVar = wceVar3;
            }
            y3eVar5 = y3eVar4;
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new v73(cpyVar, z, o7lVar3, ufxVar3, y3eVar5, i, i2);
            }
        }
        i3 |= 384;
        o7lVar2 = o7lVar;
        if ((i & 3072) == 0) {
            if ((i2 & 8) == 0) {
                ufxVar2 = ufxVar;
                if (wceVar3.h(ufxVar2)) {
                }
                i3 |= i9;
            } else {
                ufxVar2 = ufxVar;
            }
            i3 |= i9;
        } else {
            ufxVar2 = ufxVar;
        }
        i4 = i2 & 16;
        if (i4 != 0) {
            if ((i & 24576) == 0) {
                y3eVar2 = y3eVar;
                if (wceVar3.j(y3eVar2)) {
                    i5 = 16384;
                } else {
                    i5 = 8192;
                }
                i3 |= i5;
                y3eVar3 = y3eVar2;
            }
            if ((i3 & 9363) != 9362) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (wceVar3.t0(i3 & 1, z2)) {
                wceVar3.y0();
                i6 = i & 1;
                l7lVar = l7l.b;
                if (i6 != 0) {
                    if (i8 != 0) {
                        o7lVar2 = l7lVar;
                    }
                    if ((i2 & 8) != 0) {
                        mx8 mx8Var4 = zfx.a;
                        ufxVar4 = l29.d;
                        i3 &= -7169;
                    } else {
                        ufxVar4 = ufxVar2;
                    }
                    if (i4 != 0) {
                        i7 = i3;
                        y3eVar6 = mwr.a;
                    } else {
                        i7 = i3;
                        y3eVar6 = y3eVar3;
                    }
                } else {
                    if (i8 != 0) {
                        o7lVar2 = l7lVar;
                    }
                    if ((i2 & 8) != 0) {
                        mx8 mx8Var5 = zfx.a;
                        ufxVar4 = l29.d;
                        i3 &= -7169;
                    } else {
                        ufxVar4 = ufxVar2;
                    }
                    if (i4 != 0) {
                        i7 = i3;
                        y3eVar6 = mwr.a;
                    } else {
                        i7 = i3;
                        y3eVar6 = y3eVar3;
                    }
                }
                wceVar3.x();
                float fW5 = yg8.w(wceVar3, riy.Size200.getSize());
                riy riyVar4 = riy.Size400;
                fW = fW5 / yg8.w(wceVar3, riyVar4.getSize());
                if (!z) {
                    fW = 1.0f;
                }
                int i16 = i7;
                w5xVarB = ub1.b(fW, uq50.o0(200, 0, null, 6), "collapsingTitleScale", wceVar3, 3120, 20);
                o7l o7lVarG3 = ut3.G0(phw.e(o7lVar2, 1.0f), y29.G, y29.A);
                ofj ofjVar4 = al6.h;
                ja3 ja3Var4 = jy9.m;
                idu iduVarA7 = hdu.a(ofjVar4, ja3Var4, wceVar3, 54);
                int iHashCode7 = Long.hashCode(wceVar3.T);
                q2q q2qVarP7 = wceVar3.p();
                o7l o7lVarF7 = e78.F(wceVar3, o7lVarG3);
                jk5.j0.getClass();
                vuhVar = ik5.b;
                wceVar3.J0();
                if (wceVar3.S) {
                    wceVar3.o(vuhVar);
                } else {
                    wceVar3.U0();
                }
                wa1 wa1Var13 = ik5.g;
                h7z.f(wceVar3, iduVarA7, wa1Var13);
                wa1 wa1Var14 = ik5.f;
                h7z.f(wceVar3, q2qVarP7, wa1Var14);
                Integer numValueOf4 = Integer.valueOf(iHashCode7);
                wa1 wa1Var15 = ik5.j;
                h7z.b(wceVar3, numValueOf4, wa1Var15);
                qa0 qa0Var4 = ik5.k;
                h7z.e(wceVar3, qa0Var4);
                wa1 wa1Var16 = ik5.d;
                h7z.f(wceVar3, o7lVarF7, wa1Var16);
                vlf vlfVar4 = vlf.u;
                kdu kduVar4 = kdu.a;
                ufx ufxVar8 = ufxVar4;
                o7l o7lVarA4 = kduVar4.a(1.0f, l7lVar, false);
                zH = wceVar3.h(w5xVarB);
                objO0 = wceVar3.o0();
                o7l o7lVar7 = o7lVar2;
                if (zH) {
                    objO0 = new u03(w5xVarB, (byte) 2);
                    wceVar3.R0(objO0);
                } else {
                    objO0 = new u03(w5xVarB, (byte) 2);
                    wceVar3.R0(objO0);
                }
                y3e y3eVar13 = y3eVar6;
                vlfVar4.y(cpyVar, ln1.Z(o7lVarA4, (Function1) objO0), null, ufxVar8, riyVar4, null, null, 2, 1, null, wceVar3, (i16 & 14) | 113270784 | (i16 & 7168), 0, 612);
                wceVar2 = wceVar3;
                int i17 = ((i16 >> 3) & 7168) | 384;
                idu iduVarA8 = hdu.a(al6.b, ja3Var4, wceVar2, 48);
                int iHashCode8 = Long.hashCode(wceVar2.T);
                q2q q2qVarP8 = wceVar2.p();
                o7l o7lVarF8 = e78.F(wceVar2, l7lVar);
                wceVar2.J0();
                if (wceVar2.S) {
                    wceVar2.o(vuhVar);
                } else {
                    wceVar2.U0();
                }
                h7z.f(wceVar2, iduVarA8, wa1Var13);
                h7z.f(wceVar2, q2qVarP8, wa1Var14);
                u.A(iHashCode8, wceVar2, wa1Var15, wceVar2, qa0Var4);
                h7z.f(wceVar2, o7lVarF8, wa1Var16);
                y3e y3eVar14 = y3eVar13;
                y3eVar14.invoke(kduVar4, wceVar2, Integer.valueOf(((i17 >> 6) & SyslogConstants.LOG_ALERT) | 6));
                wceVar2.w(true);
                wceVar2.w(true);
                ufxVar3 = ufxVar8;
                o7lVar3 = o7lVar7;
                y3eVar4 = y3eVar14;
                wceVar = wceVar2;
            } else {
                wceVar3.w0();
                o7lVar3 = o7lVar2;
                ufxVar3 = ufxVar2;
                y3eVar4 = y3eVar3;
                wceVar = wceVar3;
            }
            y3eVar5 = y3eVar4;
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new v73(cpyVar, z, o7lVar3, ufxVar3, y3eVar5, i, i2);
            }
        }
        i3 |= 24576;
        y3eVar3 = y3eVar;
        if ((i3 & 9363) != 9362) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (wceVar3.t0(i3 & 1, z2)) {
            wceVar3.y0();
            i6 = i & 1;
            l7lVar = l7l.b;
            if (i6 != 0) {
                if (i8 != 0) {
                    o7lVar2 = l7lVar;
                }
                if ((i2 & 8) != 0) {
                    mx8 mx8Var6 = zfx.a;
                    ufxVar4 = l29.d;
                    i3 &= -7169;
                } else {
                    ufxVar4 = ufxVar2;
                }
                if (i4 != 0) {
                    i7 = i3;
                    y3eVar6 = mwr.a;
                } else {
                    i7 = i3;
                    y3eVar6 = y3eVar3;
                }
            } else {
                if (i8 != 0) {
                    o7lVar2 = l7lVar;
                }
                if ((i2 & 8) != 0) {
                    mx8 mx8Var7 = zfx.a;
                    ufxVar4 = l29.d;
                    i3 &= -7169;
                } else {
                    ufxVar4 = ufxVar2;
                }
                if (i4 != 0) {
                    i7 = i3;
                    y3eVar6 = mwr.a;
                } else {
                    i7 = i3;
                    y3eVar6 = y3eVar3;
                }
            }
            wceVar3.x();
            float fW6 = yg8.w(wceVar3, riy.Size200.getSize());
            riy riyVar5 = riy.Size400;
            fW = fW6 / yg8.w(wceVar3, riyVar5.getSize());
            if (!z) {
                fW = 1.0f;
            }
            int i18 = i7;
            w5xVarB = ub1.b(fW, uq50.o0(200, 0, null, 6), "collapsingTitleScale", wceVar3, 3120, 20);
            o7l o7lVarG4 = ut3.G0(phw.e(o7lVar2, 1.0f), y29.G, y29.A);
            ofj ofjVar5 = al6.h;
            ja3 ja3Var5 = jy9.m;
            idu iduVarA9 = hdu.a(ofjVar5, ja3Var5, wceVar3, 54);
            int iHashCode9 = Long.hashCode(wceVar3.T);
            q2q q2qVarP9 = wceVar3.p();
            o7l o7lVarF9 = e78.F(wceVar3, o7lVarG4);
            jk5.j0.getClass();
            vuhVar = ik5.b;
            wceVar3.J0();
            if (wceVar3.S) {
                wceVar3.o(vuhVar);
            } else {
                wceVar3.U0();
            }
            wa1 wa1Var17 = ik5.g;
            h7z.f(wceVar3, iduVarA9, wa1Var17);
            wa1 wa1Var18 = ik5.f;
            h7z.f(wceVar3, q2qVarP9, wa1Var18);
            Integer numValueOf5 = Integer.valueOf(iHashCode9);
            wa1 wa1Var19 = ik5.j;
            h7z.b(wceVar3, numValueOf5, wa1Var19);
            qa0 qa0Var5 = ik5.k;
            h7z.e(wceVar3, qa0Var5);
            wa1 wa1Var110 = ik5.d;
            h7z.f(wceVar3, o7lVarF9, wa1Var110);
            vlf vlfVar5 = vlf.u;
            kdu kduVar5 = kdu.a;
            ufx ufxVar9 = ufxVar4;
            o7l o7lVarA5 = kduVar5.a(1.0f, l7lVar, false);
            zH = wceVar3.h(w5xVarB);
            objO0 = wceVar3.o0();
            o7l o7lVar8 = o7lVar2;
            if (zH) {
                objO0 = new u03(w5xVarB, (byte) 2);
                wceVar3.R0(objO0);
            } else {
                objO0 = new u03(w5xVarB, (byte) 2);
                wceVar3.R0(objO0);
            }
            y3e y3eVar15 = y3eVar6;
            vlfVar5.y(cpyVar, ln1.Z(o7lVarA5, (Function1) objO0), null, ufxVar9, riyVar5, null, null, 2, 1, null, wceVar3, (i18 & 14) | 113270784 | (i18 & 7168), 0, 612);
            wceVar2 = wceVar3;
            int i19 = ((i18 >> 3) & 7168) | 384;
            idu iduVarA10 = hdu.a(al6.b, ja3Var5, wceVar2, 48);
            int iHashCode10 = Long.hashCode(wceVar2.T);
            q2q q2qVarP10 = wceVar2.p();
            o7l o7lVarF10 = e78.F(wceVar2, l7lVar);
            wceVar2.J0();
            if (wceVar2.S) {
                wceVar2.o(vuhVar);
            } else {
                wceVar2.U0();
            }
            h7z.f(wceVar2, iduVarA10, wa1Var17);
            h7z.f(wceVar2, q2qVarP10, wa1Var18);
            u.A(iHashCode10, wceVar2, wa1Var19, wceVar2, qa0Var5);
            h7z.f(wceVar2, o7lVarF10, wa1Var110);
            y3e y3eVar16 = y3eVar15;
            y3eVar16.invoke(kduVar5, wceVar2, Integer.valueOf(((i19 >> 6) & SyslogConstants.LOG_ALERT) | 6));
            wceVar2.w(true);
            wceVar2.w(true);
            ufxVar3 = ufxVar9;
            o7lVar3 = o7lVar8;
            y3eVar4 = y3eVar16;
            wceVar = wceVar2;
        } else {
            wceVar3.w0();
            o7lVar3 = o7lVar2;
            ufxVar3 = ufxVar2;
            y3eVar4 = y3eVar3;
            wceVar = wceVar3;
        }
        y3eVar5 = y3eVar4;
        f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new v73(cpyVar, z, o7lVar3, ufxVar3, y3eVar5, i, i2);
        }
    }

    public static final void e(t87 t87Var, i6r i6rVar, t77 t77Var, o7l o7lVar, rk5 rk5Var, int i) {
        i6rVar.getClass();
        t77Var.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(936128315);
        int i2 = i | (wceVar.h(t87Var) ? 4 : 2) | (wceVar.j(i6rVar) ? 32 : 16) | (wceVar.h(t77Var) ? 256 : 128) | (wceVar.h(o7lVar) ? 2048 : 1024);
        if (wceVar.t0(i2 & 1, (i2 & 1171) != 1170)) {
            mx8 mx8Var = zfx.a;
            o7l o7lVarN = yg8.n(o7lVar, ry8.d.d(wceVar), pwt.b(y29.m));
            float f2 = y29.D;
            o7l o7lVarG0 = ut3.G0(o7lVarN, y29.G, f2);
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (objO0 == pk5Var) {
                objO0 = new ys6((byte) 10);
                wceVar.R0(objO0);
            }
            o7l o7lVarC = yhv.c(o7lVarG0, false, (Function1) objO0);
            x05 x05VarA = v05.a(al6.d, jy9.o, wceVar, 0);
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
            ofj ofjVar = al6.h;
            ja3 ja3Var = jy9.m;
            l7l l7lVar = l7l.b;
            o7l o7lVarE = phw.e(l7lVar, 1.0f);
            idu iduVarA = hdu.a(ofjVar, ja3Var, wceVar, 54);
            int iHashCode2 = Long.hashCode(wceVar.T);
            q2q q2qVarP2 = wceVar.p();
            o7l o7lVarF2 = e78.F(wceVar, o7lVarE);
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, iduVarA, wa1Var);
            h7z.f(wceVar, q2qVarP2, wa1Var2);
            u.A(iHashCode2, wceVar, wa1Var3, wceVar, qa0Var);
            h7z.f(wceVar, o7lVarF2, wa1Var4);
            int i3 = i2 & 14;
            z(t87Var, wceVar, i3);
            boolean z = (i2 & 896) == 256;
            Object objO1 = wceVar.o0();
            if (z || objO1 == pk5Var) {
                objO1 = new h87(0, t77Var, t77.class, "onPrivacyLevelButtonClick", "onPrivacyLevelButtonClick()V", 0, (byte) 12);
                wceVar.R0(objO1);
            }
            t(i6rVar, t87Var, (Function0) ((dfh) objO1), wceVar, ((i2 << 3) & SyslogConstants.LOG_ALERT) | ((i2 >> 3) & 14) | 8);
            wceVar.w(true);
            zfx.b.getClass();
            e78.d(wceVar, phw.g(l7lVar, f2));
            y(t87Var, wceVar, i3);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new oa((Object) t87Var, (Object) i6rVar, (Object) t77Var, (Object) o7lVar, i, (byte) 23);
        }
    }

    public static final void f(o7l o7lVar, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1400406481);
        int i2 = i | 6;
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            bx9 bx9Var = biw.a;
            jy9 jy9Var = jy9.G;
            float f2 = y29.G;
            o7lVar = l7l.b;
            jy9Var.F(phw.e(phw.g(ut3.J0(ut3.F0(o7lVar, f2), 0.0f, f2, 0.0f, 0.0f, 13), 32.0f), 0.8f), 0.0f, false, wceVar, 0, 6);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new mg(o7lVar, i, (byte) 19);
        }
    }

    public static final void g(List list, xe9 xe9Var, qks qksVar, o7l o7lVar, rk5 rk5Var, int i) {
        jl4 jl4Var;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1206497295);
        int i2 = i | (wceVar.h(list) ? 4 : 2) | (wceVar.f(xe9Var == null ? -1 : xe9Var.ordinal()) ? 32 : 16) | (wceVar.j(qksVar) ? 256 : 128) | (wceVar.h(o7lVar) ? 2048 : 1024);
        if (wceVar.t0(i2 & 1, (i2 & 1171) != 1170)) {
            wceVar.F0(197276552);
            List<xe9> list2 = list;
            ArrayList arrayList = new ArrayList(jz4.q(10, list2));
            for (xe9 xe9Var2 : list2) {
                arrayList.add(new jl4(xe9Var2.toTextUnresolved().c(wceVar, 0), xe9Var2.getIconSource()));
            }
            wceVar.w(false);
            tfg tfgVarC0 = isg.c0(CollectionsKt.M0(arrayList));
            egc egcVar = egc.j;
            if (xe9Var == null) {
                wceVar.F0(1820921428);
                wceVar.w(false);
                jl4Var = null;
            } else {
                wceVar.F0(1820921429);
                jl4Var = new jl4(xe9Var.toTextUnresolved().c(wceVar, 0), xe9Var.getIconSource());
                wceVar.w(false);
            }
            egcVar.A(tfgVarC0, o7lVar, jl4Var, qksVar, c9g.b, wceVar, ((i2 >> 6) & SyslogConstants.LOG_ALERT) | 196608 | ((i2 << 6) & 57344), 4);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new kk7((Object) list, (Object) xe9Var, (Object) qksVar, (Object) o7lVar, i, (byte) 3);
        }
    }

    /* JADX WARN: Code duplicated, block: B:132:0x0408  */
    /* JADX WARN: Code duplicated, block: B:135:0x0430  */
    /* JADX WARN: Code duplicated, block: B:137:0x0434  */
    /* JADX WARN: Code duplicated, block: B:140:0x0451  */
    /* JADX WARN: Code duplicated, block: B:142:0x045f  */
    /* JADX WARN: Code duplicated, block: B:143:0x0461  */
    /* JADX WARN: Code duplicated, block: B:149:0x046e  */
    /* JADX WARN: Code duplicated, block: B:151:0x0484  */
    /* JADX WARN: Code duplicated, block: B:88:0x0216  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v10 */
    /* JADX WARN: Type inference failed for: r12v11 */
    /* JADX WARN: Type inference failed for: r12v12 */
    /* JADX WARN: Type inference failed for: r12v13, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r12v25 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static final void h(t5b t5bVar, Function1 function1, Function0 function0, Function1 function2, o7l o7lVar, rk5 rk5Var, int i, int i2) {
        o7l o7lVar2;
        int i3;
        Function1 function3;
        o7l o7lVar3;
        wce wceVar;
        l7l l7lVar;
        Object next;
        boolean z;
        boolean z2;
        long jD;
        ?? r12;
        String str;
        String str2;
        String str3;
        wce wceVar2;
        String str4;
        Object obj;
        Object obj2;
        boolean zJ;
        final uhl uhlVar;
        Object obj3;
        x8g x8gVar;
        boolean z3;
        Object obj4;
        Function0 function4 = function0;
        g42 g42Var = al6.d;
        ia3 ia3Var = jy9.p;
        t5bVar.getClass();
        function1.getClass();
        function4.getClass();
        function2.getClass();
        wce wceVar3 = (wce) rk5Var;
        wceVar3.H0(-1050707020);
        int i4 = (wceVar3.h(t5bVar) ? 4 : 2) | i | (wceVar3.j(function1) ? 32 : 16);
        if ((i & 384) == 0) {
            i4 |= wceVar3.j(function4) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i4 |= wceVar3.j(function2) ? 2048 : 1024;
        }
        int i5 = i2 & 16;
        if (i5 != 0) {
            i3 = i4 | 24576;
            o7lVar2 = o7lVar;
        } else {
            o7lVar2 = o7lVar;
            i3 = i4 | (wceVar3.h(o7lVar2) ? 16384 : 8192);
        }
        final byte b2 = 0;
        if (wceVar3.t0(i3 & 1, (i3 & 9363) != 9362)) {
            l7l l7lVar2 = l7l.b;
            o7l o7lVar4 = i5 != 0 ? l7lVar2 : o7lVar2;
            Object objO0 = wceVar3.o0();
            Object obj5 = qk5.a;
            Object obj6 = objO0;
            if (objO0 == obj5) {
                Object objD = b.d(Boolean.FALSE, vlf.t);
                wceVar3.R0(objD);
                obj6 = objD;
            }
            final uhl uhlVar2 = (uhl) obj6;
            final kmd kmdVar = (kmd) wceVar3.n(lm5.i);
            o7l o7lVarE = phw.e(o7lVar4, 1.0f);
            boolean zJ2 = wceVar3.j(kmdVar);
            Object objO1 = wceVar3.o0();
            Object obj7 = objO1;
            if (zJ2 || objO1 == obj5) {
                Object obj8 = new Function0() { // from class: x4b
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        byte b3 = b2;
                        uhl uhlVar3 = uhlVar2;
                        kmd kmdVar2 = kmdVar;
                        switch (b3) {
                            case 0:
                                kmd.a(kmdVar2);
                                uhlVar3.setValue(Boolean.valueOf(!((Boolean) uhlVar3.getValue()).booleanValue()));
                                break;
                            default:
                                kmd.a(kmdVar2);
                                uhlVar3.setValue(Boolean.valueOf(!((Boolean) uhlVar3.getValue()).booleanValue()));
                                break;
                        }
                        return Unit.a;
                    }
                };
                wceVar3.R0(obj8);
                obj7 = obj8;
            }
            int i6 = i3;
            o7l o7lVarH0 = ut3.H0(androidx.compose.foundation.b.c(o7lVarE, false, null, null, (Function0) obj7, 15), 0.0f, 12.0f, 1);
            idu iduVarA = hdu.a(al6.b, jy9.m, wceVar3, 54);
            o7l o7lVar5 = o7lVar4;
            int iHashCode = Long.hashCode(wceVar3.T);
            q2q q2qVarP = wceVar3.p();
            o7l o7lVarF = e78.F(wceVar3, o7lVarH0);
            jk5.j0.getClass();
            Function0 function5 = ik5.b;
            wceVar3.J0();
            if (wceVar3.S) {
                wceVar3.o(function5);
            } else {
                wceVar3.U0();
            }
            wa1 wa1Var = ik5.g;
            h7z.f(wceVar3, iduVarA, wa1Var);
            wa1 wa1Var2 = ik5.f;
            h7z.f(wceVar3, q2qVarP, wa1Var2);
            Integer numValueOf = Integer.valueOf(iHashCode);
            wa1 wa1Var3 = ik5.j;
            h7z.b(wceVar3, numValueOf, wa1Var3);
            qa0 qa0Var = ik5.k;
            h7z.e(wceVar3, qa0Var);
            wa1 wa1Var4 = ik5.d;
            h7z.f(wceVar3, o7lVarF, wa1Var4);
            o7l o7lVarR = phw.r(phw.c(l7lVar2, 1.0f), 32.0f);
            x05 x05VarA = v05.a(g42Var, ia3Var, wceVar3, 48);
            int iHashCode2 = Long.hashCode(wceVar3.T);
            q2q q2qVarP2 = wceVar3.p();
            o7l o7lVarF2 = e78.F(wceVar3, o7lVarR);
            wceVar3.J0();
            if (wceVar3.S) {
                wceVar3.o(function5);
            } else {
                wceVar3.U0();
            }
            h7z.f(wceVar3, x05VarA, wa1Var);
            h7z.f(wceVar3, q2qVarP2, wa1Var2);
            u.A(iHashCode2, wceVar3, wa1Var3, wceVar3, qa0Var);
            h7z.f(wceVar3, o7lVarF2, wa1Var4);
            boolean z4 = t5bVar.f;
            o5b o5bVar = t5bVar.a;
            if (z4) {
                wceVar3.F0(-440495328);
                hct hctVar = hct.k;
                mx8 mx8Var = zfx.a;
                wce wceVar4 = wceVar3;
                l7lVar = l7lVar2;
                hctVar.g(0, 2, wceVar4, null, l29.d);
                wceVar4.w(false);
                wceVar2 = wceVar4;
            } else {
                wce wceVar5 = wceVar3;
                l7lVar = l7lVar2;
                wceVar5.F0(-440379636);
                o7l o7lVarN = phw.n(l7lVar, 12.0f);
                Iterator it = t5bVar.d.iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (!((p5b) next).b);
                p5b p5bVar = (p5b) next;
                if (p5bVar == null || (str3 = p5bVar.a) == null) {
                    z = false;
                } else {
                    z = false;
                    r12 = 0;
                    if (StringsKt.L(str3, "Remote", false)) {
                        wceVar5.F0(-1118096715);
                        mx8 mx8Var2 = zfx.a;
                        jD = yy8.d.d(wceVar5);
                        wceVar5.w(false);
                    }
                    rj3.a(yg8.n(o7lVarN, jD, pwt.a), wceVar5, r12);
                    wceVar5.w(r12);
                    wceVar2 = wceVar5;
                }
                if (p5bVar == null || (str2 = p5bVar.a) == null) {
                    z2 = true;
                } else {
                    z2 = true;
                    if (StringsKt.L(str2, "control", z)) {
                        wceVar5.F0(-1118089848);
                        wceVar5.w(z);
                        jD = vz4.f;
                        r12 = 0;
                    }
                    rj3.a(yg8.n(o7lVarN, jD, pwt.a), wceVar5, r12);
                    wceVar5.w(r12);
                    wceVar2 = wceVar5;
                }
                if (p5bVar != null && (str = p5bVar.a) != null && StringsKt.L(str, "TOGGLE_OFF", z) == z2) {
                    wceVar5.F0(-1118089848);
                    wceVar5.w(z);
                    jD = vz4.f;
                    r12 = 0;
                } else if (p5bVar != null) {
                    wceVar5.F0(-1118087659);
                    mx8 mx8Var3 = zfx.a;
                    jD = g19.d.d(wceVar5);
                    r12 = 0;
                    wceVar5.w(false);
                } else {
                    r12 = 0;
                    wceVar5.F0(-1118085515);
                    mx8 mx8Var4 = zfx.a;
                    jD = o29.d.d(wceVar5);
                    wceVar5.w(false);
                }
                rj3.a(yg8.n(o7lVarN, jD, pwt.a), wceVar5, r12);
                wceVar5.w(r12);
                wceVar2 = wceVar5;
            }
            wceVar2.w(true);
            o7l o7lVarR2 = phw.r(phw.c(l7lVar, 1.0f), 32.0f);
            x05 x05VarA2 = v05.a(g42Var, ia3Var, wceVar2, 48);
            int iHashCode3 = Long.hashCode(wceVar2.T);
            q2q q2qVarP3 = wceVar2.p();
            o7l o7lVarF3 = e78.F(wceVar2, o7lVarR2);
            jk5.j0.getClass();
            Function0 function6 = ik5.b;
            wceVar2.J0();
            if (wceVar2.S) {
                wceVar2.o(function6);
            } else {
                wceVar2.U0();
            }
            wa1 wa1Var5 = ik5.g;
            h7z.f(wceVar2, x05VarA2, wa1Var5);
            wa1 wa1Var6 = ik5.f;
            h7z.f(wceVar2, q2qVarP3, wa1Var6);
            Integer numValueOf2 = Integer.valueOf(iHashCode3);
            wa1 wa1Var7 = ik5.j;
            h7z.b(wceVar2, numValueOf2, wa1Var7);
            qa0 qa0Var2 = ik5.k;
            h7z.e(wceVar2, qa0Var2);
            wa1 wa1Var8 = ik5.d;
            h7z.f(wceVar2, o7lVarF3, wa1Var8);
            vlf vlfVar = vlf.u;
            s5b s5bVar = t5bVar.e;
            if (s5bVar != null) {
                if (!(s5bVar instanceof q5b)) {
                    str4 = s5bVar instanceof r5b ? "🏁" : "🧪";
                }
                cpy apyVar = new apy(str4);
                riy riyVar = riy.Size200;
                l7l l7lVar3 = l7lVar;
                o7l o7lVarJ0 = ut3.J0(l7lVar3, 0.0f, 0.0f, 0.0f, 8.0f, 7);
                wce wceVar6 = wceVar2;
                final byte b3 = 1;
                vlfVar.y(apyVar, o7lVarJ0, null, null, riyVar, null, null, 0, 0, null, wceVar6, 24624, 0, 1004);
                wceVar6.w(true);
                o7l o7lVarJ1 = ut3.J0(new uvh(1.0f, true), 0.0f, 0.0f, 4.0f, 0.0f, 11);
                x05 x05VarA3 = v05.a(g42Var, jy9.o, wceVar6, 0);
                int iHashCode4 = Long.hashCode(wceVar6.T);
                q2q q2qVarP4 = wceVar6.p();
                o7l o7lVarF4 = e78.F(wceVar6, o7lVarJ1);
                wceVar6.J0();
                if (wceVar6.S) {
                    wceVar6.o(function6);
                } else {
                    wceVar6.U0();
                }
                h7z.f(wceVar6, x05VarA3, wa1Var5);
                h7z.f(wceVar6, q2qVarP4, wa1Var6);
                u.A(iHashCode4, wceVar6, wa1Var7, wceVar6, qa0Var2);
                h7z.f(wceVar6, o7lVarF4, wa1Var8);
                vlfVar.y(dpy.f(t5bVar.c), null, null, null, riyVar, null, null, 2, 0, null, wceVar6, 12607488, 0, 878);
                cpy cpyVarF = dpy.f(o5bVar.b);
                mx8 mx8Var5 = zfx.a;
                vlfVar.I(cpyVarF, null, null, l29.d, null, 0, 0, null, null, null, wceVar6, 0, 0, 1014);
                wce wceVar7 = wceVar6;
                wceVar7.w(true);
                ofj ofjVar = ofj.p;
                o7l o7lVarF0 = ut3.F0(l7lVar3, 8.0f);
                boolean z5 = ((i6 & 7168) == 2048) | ((i6 & 14) == 4);
                Object objO2 = wceVar7.o0();
                if (z5) {
                    obj = r23;
                } else {
                    obj = obj5;
                    if (objO2 != obj) {
                        obj2 = objO2;
                    }
                    o7l o7lVarC = androidx.compose.foundation.b.c(o7lVarF0, false, null, null, (Function0) obj2, 15);
                    zfx.a.getClass();
                    mx8 mx8Var6 = mx8.a;
                    ofjVar.o(ex8.i, "Experiment Details Icon", o7lVarC, m8g.Small, null, wceVar7, 3120, 16);
                    zJ = wceVar7.j(kmdVar);
                    Object objO3 = wceVar7.o0();
                    if (!zJ || objO3 == obj) {
                        uhlVar = uhlVar2;
                        Object obj9 = new Function0() { // from class: x4b
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                byte b4 = b3;
                                uhl uhlVar3 = uhlVar;
                                kmd kmdVar2 = kmdVar;
                                switch (b4) {
                                    case 0:
                                        kmd.a(kmdVar2);
                                        uhlVar3.setValue(Boolean.valueOf(!((Boolean) uhlVar3.getValue()).booleanValue()));
                                        break;
                                    default:
                                        kmd.a(kmdVar2);
                                        uhlVar3.setValue(Boolean.valueOf(!((Boolean) uhlVar3.getValue()).booleanValue()));
                                        break;
                                }
                                return Unit.a;
                            }
                        };
                        wceVar7.R0(obj9);
                        obj3 = obj9;
                    } else {
                        uhlVar = uhlVar2;
                        obj3 = objO3;
                    }
                    o7l o7lVarC2 = androidx.compose.foundation.b.c(l7lVar3, false, null, null, (Function0) obj3, 15);
                    if (((Boolean) uhlVar.getValue()).booleanValue()) {
                        x8gVar = bx8.B;
                    } else {
                        x8gVar = bx8.u;
                    }
                    ofjVar.o(x8gVar, "Expand Indicator", o7lVarC2, null, null, wceVar7, 48, 24);
                    wceVar7.w(true);
                    if (((Boolean) uhlVar.getValue()).booleanValue()) {
                        wceVar7.F0(112166043);
                        String str5 = o5bVar.b;
                        if ((i6 & 896) == 256) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        Object objO4 = wceVar7.o0();
                        if (!z3 || objO4 == obj) {
                            function4 = function0;
                            Object mc5Var = new mc5(function4, null, (byte) 2);
                            wceVar7.R0(mc5Var);
                            obj4 = mc5Var;
                        } else {
                            function4 = function0;
                            obj4 = objO4;
                        }
                        isg.k(wceVar7, str5, (Function2) obj4);
                        wceVar7.w(false);
                    } else {
                        function4 = function0;
                        wceVar7.F0(112276558);
                        wceVar7.w(false);
                    }
                    function3 = function1;
                    j740.g(((Boolean) uhlVar.getValue()).booleanValue(), null, bpa.e(null, null, 15), bpa.l(null, null, 15), null, szr.K(1030070748, wceVar7, new vr(t5bVar, function3, (byte) 19)), wceVar7, 200064, 18);
                    o7lVar3 = o7lVar5;
                    wceVar = wceVar7;
                }
                Object p2aVar = new p2a(function2, t5bVar, (byte) 3);
                wceVar7.R0(p2aVar);
                obj2 = p2aVar;
                o7l o7lVarC3 = androidx.compose.foundation.b.c(o7lVarF0, false, null, null, (Function0) obj2, 15);
                zfx.a.getClass();
                mx8 mx8Var7 = mx8.a;
                ofjVar.o(ex8.i, "Experiment Details Icon", o7lVarC3, m8g.Small, null, wceVar7, 3120, 16);
                zJ = wceVar7.j(kmdVar);
                Object objO5 = wceVar7.o0();
                if (zJ) {
                    uhlVar = uhlVar2;
                    Object obj10 = new Function0() { // from class: x4b
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            byte b4 = b3;
                            uhl uhlVar3 = uhlVar;
                            kmd kmdVar2 = kmdVar;
                            switch (b4) {
                                case 0:
                                    kmd.a(kmdVar2);
                                    uhlVar3.setValue(Boolean.valueOf(!((Boolean) uhlVar3.getValue()).booleanValue()));
                                    break;
                                default:
                                    kmd.a(kmdVar2);
                                    uhlVar3.setValue(Boolean.valueOf(!((Boolean) uhlVar3.getValue()).booleanValue()));
                                    break;
                            }
                            return Unit.a;
                        }
                    };
                    wceVar7.R0(obj10);
                    obj3 = obj10;
                } else {
                    uhlVar = uhlVar2;
                    Object obj11 = new Function0() { // from class: x4b
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            byte b4 = b3;
                            uhl uhlVar3 = uhlVar;
                            kmd kmdVar2 = kmdVar;
                            switch (b4) {
                                case 0:
                                    kmd.a(kmdVar2);
                                    uhlVar3.setValue(Boolean.valueOf(!((Boolean) uhlVar3.getValue()).booleanValue()));
                                    break;
                                default:
                                    kmd.a(kmdVar2);
                                    uhlVar3.setValue(Boolean.valueOf(!((Boolean) uhlVar3.getValue()).booleanValue()));
                                    break;
                            }
                            return Unit.a;
                        }
                    };
                    wceVar7.R0(obj11);
                    obj3 = obj11;
                }
                o7l o7lVarC4 = androidx.compose.foundation.b.c(l7lVar3, false, null, null, (Function0) obj3, 15);
                if (((Boolean) uhlVar.getValue()).booleanValue()) {
                    x8gVar = bx8.B;
                } else {
                    x8gVar = bx8.u;
                }
                ofjVar.o(x8gVar, "Expand Indicator", o7lVarC4, null, null, wceVar7, 48, 24);
                wceVar7.w(true);
                if (((Boolean) uhlVar.getValue()).booleanValue()) {
                    wceVar7.F0(112166043);
                    String str6 = o5bVar.b;
                    if ((i6 & 896) == 256) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    Object objO6 = wceVar7.o0();
                    if (z3) {
                        function4 = function0;
                        Object mc5Var2 = new mc5(function4, null, (byte) 2);
                        wceVar7.R0(mc5Var2);
                        obj4 = mc5Var2;
                    } else {
                        function4 = function0;
                        Object mc5Var3 = new mc5(function4, null, (byte) 2);
                        wceVar7.R0(mc5Var3);
                        obj4 = mc5Var3;
                    }
                    isg.k(wceVar7, str6, (Function2) obj4);
                    wceVar7.w(false);
                } else {
                    function4 = function0;
                    wceVar7.F0(112276558);
                    wceVar7.w(false);
                }
                function3 = function1;
                j740.g(((Boolean) uhlVar.getValue()).booleanValue(), null, bpa.e(null, null, 15), bpa.l(null, null, 15), null, szr.K(1030070748, wceVar7, new vr(t5bVar, function3, (byte) 19)), wceVar7, 200064, 18);
                o7lVar3 = o7lVar5;
                wceVar = wceVar7;
            }
            k530.a();
            return;
        }
        function3 = function1;
        wceVar3.w0();
        o7lVar3 = o7lVar2;
        wceVar = wceVar3;
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new y4b((Object) t5bVar, (Object) function3, function4, (b4e) function2, o7lVar3, i, i2, (byte) 0);
        }
    }

    public static final void i(wbf wbfVar, long j, Function1 function1, rk5 rk5Var, int i) {
        wbfVar.getClass();
        function1.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1006436172);
        int i2 = i | (wceVar.j(wbfVar) ? 4 : 2) | (wceVar.g(j) ? 32 : 16) | (wceVar.j(function1) ? 256 : 128);
        if (wceVar.t0(i2 & 1, (i2 & 147) != 146)) {
            o7l o7lVarJ0 = ut3.J0(l7l.b, yg8.w(wceVar, R.dimen.space_24), yg8.w(wceVar, R.dimen.space_8), yg8.w(wceVar, R.dimen.space_24), 0.0f, 8);
            String str = wbfVar.c;
            boolean zJ = wceVar.j(wbfVar) | ((i2 & 896) == 256);
            Object objO0 = wceVar.o0();
            if (zJ || objO0 == qk5.a) {
                objO0 = new ydc((Object) function1, (Object) wbfVar, (byte) 14);
                wceVar.R0(objO0);
            }
            eg4.k(str, j, (Function2) objO0, o7lVarJ0, 0, R.style.DenaliText_TextParagraph300, wceVar, i2 & SyslogConstants.LOG_ALERT, 16);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new d51(wbfVar, j, function1, i, (byte) 1);
        }
    }

    public static final void j(Function0 function0, Function0 function1, Function0 function2, o7l o7lVar, rk5 rk5Var, int i) {
        Function0 function3;
        int i2;
        int i3;
        boolean z;
        boolean z2;
        function0.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1471958293);
        if ((i & 6) == 0) {
            function3 = function0;
            i2 = (wceVar.j(function3) ? 4 : 2) | i;
        } else {
            function3 = function0;
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar.j(function1) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= wceVar.j(function2) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= wceVar.h(o7lVar) ? 2048 : 1024;
        }
        if (wceVar.t0(i2 & 1, (i2 & 1171) != 1170)) {
            ofj ofjVar = al6.h;
            o7l o7lVarE = phw.e(o7lVar, 1.0f);
            zfx.b.getClass();
            o7l o7lVarH0 = ut3.H0(o7lVarE, y29.G, 0.0f, 2);
            ja3 ja3Var = jy9.l;
            idu iduVarA = hdu.a(ofjVar, ja3Var, wceVar, 6);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarH0);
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
            vlf vlfVar = vlf.j;
            zfx.a.getClass();
            mx8 mx8Var = mx8.a;
            bx8 bx8Var = bx8.l;
            a8g a8gVar = a8g.SMALL;
            y7g y7gVar = y7g.b;
            vlfVar.x(bx8Var, uq50.d0(wceVar, R.string.button_back_content_description), uq50.d0(wceVar, R.string.button_back_on_click_label), null, false, a8gVar, null, y7gVar, function3, wceVar, ((i2 << 24) & 234881024) | 12779520, 88);
            idu iduVarA2 = hdu.a(new j42(y29.C, true, new b31((byte) 25)), ja3Var, wceVar, 0);
            int iHashCode2 = Long.hashCode(wceVar.T);
            q2q q2qVarP2 = wceVar.p();
            o7l o7lVarF2 = e78.F(wceVar, l7l.b);
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, iduVarA2, wa1Var);
            h7z.f(wceVar, q2qVarP2, wa1Var2);
            u.A(iHashCode2, wceVar, wa1Var3, wceVar, qa0Var);
            h7z.f(wceVar, o7lVarF2, wa1Var4);
            if (function2 != null) {
                wceVar.F0(1879670674);
                i3 = i2;
                z = false;
                z2 = true;
                vlfVar.x(ex8.i, uq50.d0(wceVar, R.string.button_more_info_content_description), uq50.d0(wceVar, R.string.button_more_info_click_label), null, false, a8gVar, null, y7gVar, function2, wceVar, ((i2 << 18) & 234881024) | 12779520, 88);
                wceVar = wceVar;
                vlfVar = vlfVar;
                wceVar.w(false);
            } else {
                i3 = i2;
                z = false;
                z2 = true;
                wceVar.F0(1880133349);
                wceVar.w(false);
            }
            if (function1 != null) {
                wceVar.F0(1880231836);
                int i4 = ((i3 << 21) & 234881024) | 12779520;
                vlfVar.x(ex8.u, uq50.d0(wceVar, R.string.button_share_content_description), uq50.d0(wceVar, R.string.button_share_click_label), null, false, a8gVar, null, y7gVar, function1, wceVar, i4, 88);
                wceVar.w(z);
            } else {
                wceVar.F0(1880684901);
                wceVar.w(z);
            }
            wceVar.w(z2);
            wceVar.w(z2);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new omg(function0, function1, function2, o7lVar, i);
        }
    }

    public static final void k(kpf kpfVar, e1i e1iVar, Function0 function0, Function0 function1, Function0 function2, Function0 function3, o7l o7lVar, rk5 rk5Var, int i) {
        o7l o7lVar2;
        l7l l7lVar;
        py8 py8Var;
        ejs ejsVar;
        int i2;
        float f2;
        kpfVar.getClass();
        e1iVar.getClass();
        function0.getClass();
        function1.getClass();
        function2.getClass();
        function3.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1146094135);
        int i3 = i | (wceVar.h(kpfVar) ? 4 : 2) | (wceVar.h(e1iVar) ? 32 : 16) | (wceVar.j(function0) ? 2048 : 1024) | (wceVar.j(function1) ? 16384 : 8192) | (wceVar.j(function2) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM) | (wceVar.j(function3) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288) | 12582912;
        if (wceVar.t0(i3 & 1, (4793491 & i3) != 4793490)) {
            DisplayMetrics displayMetrics = ((Resources) wceVar.n(AndroidCompositionLocals_androidKt.c)).getDisplayMetrics();
            float f3 = ((displayMetrics.heightPixels / displayMetrics.density) / 2.0f) + 32.0f;
            l7l l7lVar2 = l7l.b;
            o7l o7lVarG = phw.g(phw.e(l7lVar2, 1.0f), f3);
            mx8 mx8Var = zfx.a;
            py8 py8Var2 = py8.d;
            long jD = py8Var2.d(wceVar);
            ejs ejsVar2 = bb20.k;
            o7l o7lVarJ = hzg.j(yg8.n(o7lVarG, jD, ejsVar2));
            mok mokVarC = rj3.c(jy9.c, false);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarJ);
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
            if (kpfVar instanceof jpf) {
                wceVar.F0(-523442609);
                int i4 = i3 << 15;
                int i5 = i3 >> 15;
                int i6 = (i5 & 14) | 1572864 | (i5 & SyslogConstants.LOG_ALERT);
                l7lVar = l7lVar2;
                i2 = 0;
                wg20.a(((jpf) kpfVar).a, szr.K(-810258555, wceVar, new ydc((Object) e1iVar, (Object) kpfVar, (byte) 26)), x2t.ResetAndPause, false, false, null, null, null, function0, function1, function2, function3, null, null, false, 0L, phw.d(l7lVar2, 1.0f), wceVar, (i4 & 234881024) | 432 | (i4 & 1879048192), i6, 61688);
                wceVar = wceVar;
                wceVar.w(false);
                ejsVar = ejsVar2;
                py8Var = py8Var2;
                f2 = 1.0f;
            } else {
                l7lVar = l7lVar2;
                py8Var = py8Var2;
                ejsVar = ejsVar2;
                i2 = 0;
                f2 = 1.0f;
                if (!(kpfVar instanceof ipf)) {
                    throw yjx.p(wceVar, -523443878, false);
                }
                wceVar.F0(-523417910);
                ipf ipfVar = (ipf) kpfVar;
                l(e1iVar, ipfVar.a, ipfVar.b, null, wceVar, (i3 >> 3) & 126, 16);
                wceVar.w(false);
            }
            l7l l7lVar3 = l7lVar;
            rj3.a(fk3.a.a(yg8.n(hzg.i(phw.g(phw.e(l7lVar3, f2), 32.0f), pwt.d(32.0f, 32.0f, 0.0f, 0.0f, 12)), py8Var.d(wceVar), ejsVar), jy9.j), wceVar, i2);
            wceVar.w(true);
            o7lVar2 = l7lVar3;
        } else {
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new yf((Object) kpfVar, (Object) e1iVar, (Object) function0, (Object) function1, (Object) function2, (b4e) function3, (Object) o7lVar2, i, (byte) 4);
        }
    }

    /* JADX WARN: Code duplicated, block: B:44:0x0074  */
    /* JADX WARN: Code duplicated, block: B:45:0x0076  */
    /* JADX WARN: Code duplicated, block: B:48:0x007f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:49:0x0081  */
    /* JADX WARN: Code duplicated, block: B:52:0x0088  */
    /* JADX WARN: Code duplicated, block: B:57:0x0093 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:58:0x0095  */
    /* JADX WARN: Code duplicated, block: B:59:0x0098  */
    /* JADX WARN: Code duplicated, block: B:63:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:66:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:68:? A[RETURN, SYNTHETIC] */
    public static final void l(e1i e1iVar, String str, String str2, o7l o7lVar, rk5 rk5Var, int i, int i2) {
        int i3;
        o7l o7lVar2;
        boolean z;
        o7l o7lVar3;
        f6s f6sVarE;
        boolean z2;
        Object objO0;
        yof yofVar;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1132921926);
        if ((i & 6) == 0) {
            i3 = (wceVar.h(e1iVar) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= wceVar.f(0) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= wceVar.h(str) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= wceVar.h(str2) ? 2048 : 1024;
        }
        int i4 = i2 & 16;
        if (i4 == 0) {
            if ((i & 24576) == 0) {
                o7lVar2 = o7lVar;
                i3 |= wceVar.h(o7lVar2) ? 16384 : 8192;
            }
            if ((i3 & 9363) != 9362) {
                z = true;
            } else {
                z = false;
            }
            if (wceVar.t0(i3 & 1, z)) {
                if (i4 != 0) {
                    o7lVar2 = l7l.b;
                }
                z2 = (i3 & 896) == 256;
                objO0 = wceVar.o0();
                if (z2 || objO0 == qk5.a) {
                    if (str == null) {
                        yofVar = yof.Error;
                    } else {
                        yofVar = yof.Loading;
                    }
                    objO0 = b.d(yofVar, vlf.t);
                    wceVar.R0(objO0);
                }
                iyi.c(e1iVar, o7lVar2, 0.0f, 0.0f, 0.0f, szr.K(1970536407, wceVar, new zfc(str, (uhl) objO0, str2, (byte) 12)), wceVar, (i3 & 14) | 1572864 | (i3 & SyslogConstants.LOG_ALERT) | ((i3 >> 6) & 896), 56);
            } else {
                wceVar.w0();
            }
            o7lVar3 = o7lVar2;
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new oq4((Object) e1iVar, (Object) str, (Object) str2, o7lVar3, i, i2, (byte) 4);
            }
        }
        i3 |= 24576;
        o7lVar2 = o7lVar;
        if ((i3 & 9363) != 9362) {
            z = true;
        } else {
            z = false;
        }
        if (wceVar.t0(i3 & 1, z)) {
            if (i4 != 0) {
                o7lVar2 = l7l.b;
            }
            if ((i3 & 896) == 256) {
            }
            objO0 = wceVar.o0();
            if (z2) {
                if (str == null) {
                    yofVar = yof.Error;
                } else {
                    yofVar = yof.Loading;
                }
                objO0 = b.d(yofVar, vlf.t);
                wceVar.R0(objO0);
            } else {
                if (str == null) {
                    yofVar = yof.Error;
                } else {
                    yofVar = yof.Loading;
                }
                objO0 = b.d(yofVar, vlf.t);
                wceVar.R0(objO0);
            }
            iyi.c(e1iVar, o7lVar2, 0.0f, 0.0f, 0.0f, szr.K(1970536407, wceVar, new zfc(str, (uhl) objO0, str2, (byte) 12)), wceVar, (i3 & 14) | 1572864 | (i3 & SyslogConstants.LOG_ALERT) | ((i3 >> 6) & 896), 56);
        } else {
            wceVar.w0();
        }
        o7lVar3 = o7lVar2;
        f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new oq4((Object) e1iVar, (Object) str, (Object) str2, o7lVar3, i, i2, (byte) 4);
        }
    }

    public static final void m(iqg iqgVar, o7l o7lVar, rk5 rk5Var, int i) {
        String str;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1136212649);
        int i2 = (wceVar.h(iqgVar) ? 4 : 2) | i | (wceVar.h(o7lVar) ? 32 : 16);
        if (wceVar.t0(i2 & 1, (i2 & 19) != 18)) {
            o7l o7lVarE = phw.e(o7lVar, 1.0f);
            mx8 mx8Var = zfx.a;
            o7l o7lVarN = yg8.n(o7lVarE, py8.d.d(wceVar), bb20.k);
            zfx.b.getClass();
            float f2 = y29.G;
            o7l o7lVarH0 = ut3.H0(o7lVarN, f2, 0.0f, 2);
            x05 x05VarA = v05.a(al6.d, jy9.o, wceVar, 0);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarH0);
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
            String str2 = iqgVar.a;
            long jD = l29.d.d(wceVar);
            long jD2 = r29.d.d(wceVar);
            mcf mcfVar = mcf.Small;
            l7l l7lVar = l7l.b;
            eg4.l(str2, ut3.J0(l7lVar, 0.0f, 0.0f, f2, 0.0f, 11), mcfVar, jD, jD2, null, 255, wceVar, 1573248, 32);
            xyw xywVar = iqgVar.b;
            if (xywVar == null) {
                wceVar.F0(-697250911);
                wceVar.w(false);
            } else {
                String str3 = xywVar.a;
                wceVar.F0(-697250910);
                if (szr.D(wceVar) && (str = xywVar.b) != null) {
                    str3 = str;
                }
                if (str3 != null) {
                    wceVar.F0(1943948390);
                    w(str3, xywVar.d, xywVar.c, xywVar.e, wceVar, 0);
                    wceVar.w(false);
                } else {
                    wceVar.F0(1944283097);
                    x(xywVar.d, xywVar.c, xywVar.e, wceVar, 0);
                    wceVar.w(false);
                }
                wceVar.w(false);
            }
            String str4 = iqgVar.c;
            if (str4 == null) {
                wceVar.F0(-696195299);
                wceVar.w(false);
            } else {
                wceVar.F0(-696195298);
                vlf.u.C(new apy(str4), tiy.Size200, ut3.J0(l7lVar, 0.0f, f2, 0.0f, 0.0f, 13), null, null, null, 0, 0, null, wceVar, 48, 0, 1016);
                wceVar = wceVar;
                wceVar.w(false);
            }
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ydc(iqgVar, o7lVar, i, (byte) 25);
        }
    }

    public static final void n(String str, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-744463735);
        int i2 = (wceVar.h(str) ? 4 : 2) | i;
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            vlf vlfVar = vlf.u;
            apy apyVar = new apy(str);
            mx8 mx8Var = zfx.a;
            vlfVar.I(apyVar, ut3.I0(l7l.b, yg8.w(wceVar, R.dimen.space_300), yg8.w(wceVar, R.dimen.space_200), yg8.w(wceVar, R.dimen.space_300), yg8.w(wceVar, R.dimen.space_100)), null, o29.d, uiy.Size200, 0, 0, null, null, null, wceVar, 24576, 0, 996);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new v94(str, i, (byte) 8);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v11 */
    /* JADX WARN: Type inference failed for: r12v8 */
    /* JADX WARN: Type inference failed for: r12v9, types: [boolean, int] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static final void o(q0k q0kVar, Function0 function0, o7l o7lVar, rk5 rk5Var, int i) {
        wce wceVar;
        boolean z;
        l7l l7lVar;
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(171264874);
        int i2 = i | (wceVar2.h(q0kVar) ? 4 : 2) | (wceVar2.j(function0) ? 32 : 16) | (wceVar2.h(o7lVar) ? 256 : 128);
        if (wceVar2.t0(i2 & 1, (i2 & 147) != 146)) {
            o7l o7lVarV = szr.V(phw.e(o7lVar, 1.0f), szr.L(wceVar2), 14);
            zfx.b.getClass();
            float f2 = y29.E;
            o7l o7lVarF0 = ut3.F0(o7lVarV, f2);
            x05 x05VarA = v05.a(new j42(y29.D, true, new b31((byte) 25)), jy9.o, wceVar2, 0);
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
            idu iduVarA = hdu.a(al6.b, jy9.m, wceVar2, 48);
            int iHashCode2 = Long.hashCode(wceVar2.T);
            q2q q2qVarP2 = wceVar2.p();
            l7l l7lVar2 = l7l.b;
            o7l o7lVarF2 = e78.F(wceVar2, l7lVar2);
            wceVar2.J0();
            if (wceVar2.S) {
                wceVar2.o(vuhVar);
            } else {
                wceVar2.U0();
            }
            h7z.f(wceVar2, iduVarA, wa1Var);
            h7z.f(wceVar2, q2qVarP2, wa1Var2);
            u.A(iHashCode2, wceVar2, wa1Var3, wceVar2, qa0Var);
            h7z.f(wceVar2, o7lVarF2, wa1Var4);
            b2p b2pVar = q0kVar.b;
            String str = q0kVar.a;
            oo3.h(b2pVar, null, hzg.i(phw.n(l7lVar2, y29.G), pwt.a), null, ofj.g, 0.0f, null, wceVar2, 24632, SyslogConstants.LOG_AUDIT);
            vlf.u.y(dpy.f(str), ut3.H0(new uvh(1.0f, true), y29.C, 0.0f, 2), null, l29.d, riy.Size300, null, null, 0, 0, null, wceVar2, 24576, 0, 996);
            vlf vlfVar = vlf.j;
            mx8 mx8Var = mx8.a;
            vlfVar.r(bx8.D, uq50.d0(wceVar2, R.string.close_button_content_description), uq50.d0(wceVar2, R.string.close_button_content_description), null, false, a8g.MEDIUM, null, null, function0, wceVar2, ((i2 << 21) & 234881024) | 196608, 216);
            wceVar2.w(true);
            gh5 gh5Var = q0kVar.e;
            if (gh5Var == null) {
                wceVar2.F0(-2068269440);
                z = 0;
                wceVar2.w(false);
                l7lVar = l7lVar2;
            } else {
                z = 0;
                wceVar2.F0(-2068269439);
                gh5Var.invoke(wceVar2, 0);
                l7lVar = l7lVar2;
                jy9.t.C(phw.e(l7lVar, 1.0f), null, 0.0f, wceVar2, 6, 6);
                Unit unit = Unit.a;
                wceVar2.w(false);
            }
            k4k k4kVar = q0kVar.d;
            if (k4kVar == null) {
                wceVar2.F0(-2068119152);
            } else {
                wceVar2.F0(-2068119151);
                wceVar2.A0(1086379025, str);
                sm30.k(k4kVar, wceVar2, z);
                wceVar2.w(z);
                Unit unit2 = Unit.a;
            }
            wceVar2.w(z);
            jy9.r.y(new bpy(R.string.map_overlay_card_remove), null, q0kVar.c, ut3.J0(phw.e(l7lVar, 1.0f), 0.0f, f2, 0.0f, 0.0f, 13), null, false, false, null, null, 0, 0, wceVar2, 48, 4080);
            wce wceVar3 = wceVar2;
            wceVar3.F0(-2067718663);
            wceVar3.w(z);
            wceVar3.w(true);
            wceVar = wceVar3;
        } else {
            wceVar2.w0();
            wceVar = wceVar2;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new zfc(q0kVar, function0, o7lVar, i, (byte) 15);
        }
    }

    public static final void p(sli sliVar, Function0 function0, Function0 function1, o7l o7lVar, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1499278746);
        int i2 = i | (wceVar.h(sliVar) ? 4 : 2) | (wceVar.j(function0) ? 32 : 16) | (wceVar.j(function1) ? 256 : 128) | (wceVar.h(o7lVar) ? 2048 : 1024);
        if (wceVar.t0(i2 & 1, (i2 & 1171) != 1170)) {
            int i3 = i2 & 14;
            boolean zH = wceVar.h(sliVar);
            Object objO0 = wceVar.o0();
            byte b2 = 3;
            if (zH || objO0 == qk5.a) {
                objO0 = new kk6(function0, b2);
                wceVar.R0(objO0);
            }
            Function0 function2 = (Function0) objO0;
            if (sliVar instanceof nli) {
                wceVar.F0(1648519558);
                u((nli) sliVar, function2, o7lVar, wceVar, ((i2 >> 3) & 896) | i3);
                wceVar.w(false);
            } else if (Intrinsics.f(sliVar, oli.a)) {
                wceVar.F0(1648735845);
                v(o7lVar, wceVar, (i2 >> 9) & 14);
                wceVar.w(false);
            } else if (sliVar instanceof qli) {
                wceVar.F0(1648852436);
                s((qli) sliVar, function2, o7lVar, wceVar, ((i2 >> 3) & 896) | i3);
                wceVar.w(false);
            } else {
                if (!Intrinsics.f(sliVar, pli.a)) {
                    throw yjx.p(wceVar, 1992839270, false);
                }
                wceVar.F0(1649107070);
                jy9.r.y(new bpy(R.string.recommended_lists_show_more_button_text), new bpy(R.string.recommended_lists_show_more_button_click_label), function1, o7lVar, null, false, false, null, null, 0, 0, wceVar, i2 & 8064, 4080);
                wceVar.w(false);
            }
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new iqf((Object) sliVar, (Object) function0, (Object) function1, (Object) o7lVar, i, (byte) 14);
        }
    }

    public static final void q(tfg tfgVar, vli vliVar, Function0 function0, Function1 function1, Function0 function2, boolean z, Function0 function3, Function0 function4, o7l o7lVar, ywh ywhVar, rk5 rk5Var, int i) {
        int i2;
        Function1 function5;
        Function0 function6;
        boolean z2;
        wce wceVar;
        Object tliVar;
        j42 j42Var;
        function0.getClass();
        function1.getClass();
        function2.getClass();
        function3.getClass();
        function4.getClass();
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(-1103078382);
        if ((i & 6) == 0) {
            i2 = (wceVar2.h(tfgVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar2.f(vliVar == null ? -1 : vliVar.ordinal()) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= wceVar2.j(function0) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            function5 = function1;
            i2 |= wceVar2.j(function5) ? 2048 : 1024;
        } else {
            function5 = function1;
        }
        if ((i & 24576) == 0) {
            function6 = function2;
            i2 |= wceVar2.j(function6) ? 16384 : 8192;
        } else {
            function6 = function2;
        }
        if ((196608 & i) == 0) {
            z2 = z;
            i2 |= wceVar2.i(z2) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
        } else {
            z2 = z;
        }
        if ((i & 1572864) == 0) {
            i2 |= wceVar2.j(function3) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288;
        }
        if ((i & 12582912) == 0) {
            i2 |= wceVar2.j(function4) ? 8388608 : 4194304;
        }
        if ((i & 100663296) == 0) {
            i2 |= wceVar2.h(o7lVar) ? 67108864 : 33554432;
        }
        if ((i & 805306368) == 0) {
            i2 |= wceVar2.h(ywhVar) ? 536870912 : 268435456;
        }
        if (wceVar2.t0(i2 & 1, (i2 & 306783379) != 306783378)) {
            wceVar2.y0();
            if ((i & 1) != 0 && !wceVar2.R()) {
                wceVar2.w0();
            }
            wceVar2.x();
            b5f b5fVar = new b5f(2);
            zfx.b.getClass();
            float f2 = y29.E;
            j42 j42Var2 = new j42(f2, true, new b31((byte) 25));
            j42 j42Var3 = new j42(f2, true, new b31((byte) 25));
            cso csoVarN = ut3.N(0.0f, 0.0f, 0.0f, y29.I, 7);
            o7l o7lVarD = phw.d(o7lVar, 1.0f);
            boolean z3 = ((3670016 & i2) == 1048576) | ((458752 & i2) == 131072) | ((29360128 & i2) == 8388608) | ((i2 & SyslogConstants.LOG_ALERT) == 32) | ((i2 & 896) == 256) | ((i2 & 14) == 4) | ((i2 & 7168) == 2048) | ((57344 & i2) == 16384);
            Object objO0 = wceVar2.o0();
            if (z3 || objO0 == qk5.a) {
                j42Var = j42Var2;
                tliVar = new tli(z2, tfgVar, function3, function4, vliVar, function0, function5, function6);
                wceVar2.R0(tliVar);
            } else {
                j42Var = j42Var2;
                tliVar = objO0;
            }
            wceVar = wceVar2;
            cm60.o(b5fVar, o7lVarD, ywhVar, csoVarN, j42Var3, j42Var, null, false, null, (Function1) tliVar, wceVar, (i2 >> 21) & 896, 0, 912);
        } else {
            wceVar = wceVar2;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new vg4(tfgVar, vliVar, function0, function1, function2, z, function3, function4, o7lVar, ywhVar, i);
        }
    }

    public static final void r(vli vliVar, Function0 function0, o7l o7lVar, rk5 rk5Var, int i) {
        o7l o7lVar2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-2105489299);
        int i2 = i | (wceVar.f(vliVar == null ? -1 : vliVar.ordinal()) ? 4 : 2) | (wceVar.j(function0) ? 32 : 16) | 384;
        if (wceVar.t0(i2 & 1, (i2 & 147) != 146)) {
            mok mokVarC = rj3.c(jy9.c, false);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            l7l l7lVar = l7l.b;
            o7l o7lVarF = e78.F(wceVar, l7lVar);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            wa1 wa1Var = ik5.g;
            h7z.f(wceVar, mokVarC, wa1Var);
            wa1 wa1Var2 = ik5.f;
            h7z.f(wceVar, q2qVarP, wa1Var2);
            Integer numValueOf = Integer.valueOf(iHashCode);
            wa1 wa1Var3 = ik5.j;
            h7z.b(wceVar, numValueOf, wa1Var3);
            qa0 qa0Var = ik5.k;
            h7z.e(wceVar, qa0Var);
            wa1 wa1Var4 = ik5.d;
            h7z.f(wceVar, o7lVarF, wa1Var4);
            o7l o7lVarI = hzg.i(fk3.a.a(l7lVar, jy9.f), pwt.b(y29.m));
            mx8 mx8Var = zfx.a;
            o7l o7lVarC = androidx.compose.foundation.b.c(yg8.n(o7lVarI, ry8.d.d(wceVar), bb20.k), false, null, null, function0, 15);
            zfx.b.getClass();
            float f2 = y29.D;
            float f3 = y29.C;
            o7l o7lVarI0 = ut3.I0(o7lVarC, f2, f3, f3, f3);
            idu iduVarA = hdu.a(al6.h, jy9.m, wceVar, 54);
            int iHashCode2 = Long.hashCode(wceVar.T);
            q2q q2qVarP2 = wceVar.p();
            o7l o7lVarF2 = e78.F(wceVar, o7lVarI0);
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, iduVarA, wa1Var);
            h7z.f(wceVar, q2qVarP2, wa1Var2);
            u.A(iHashCode2, wceVar, wa1Var3, wceVar, qa0Var);
            h7z.f(wceVar, o7lVarF2, wa1Var4);
            vlf.u.J(vliVar != null ? cb60.J(vliVar) : new bpy(R.string.sort), null, null, null, viy.Size100, 0, 0, null, null, null, wceVar, 24576, 1006);
            ofj ofjVar = ofj.p;
            zfx.a.getClass();
            mx8 mx8Var2 = mx8.a;
            ofjVar.o(bx8.x, null, null, m8g.ExtraSmall, null, wceVar, 3120, 20);
            wceVar.w(true);
            wceVar.w(true);
            o7lVar2 = l7lVar;
        } else {
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new zfc(vliVar, function0, o7lVar2, i, (byte) 25);
        }
    }

    /* JADX WARN: Code duplicated, block: B:70:0x0100  */
    /* JADX WARN: Code duplicated, block: B:82:0x0129  */
    /* JADX WARN: Code duplicated, block: B:84:0x0130  */
    /* JADX WARN: Code duplicated, block: B:86:0x0165  */
    /* JADX WARN: Code duplicated, block: B:87:0x0167  */
    /* JADX WARN: Code duplicated, block: B:89:0x016b  */
    /* JADX WARN: Code duplicated, block: B:91:0x0172  */
    /* JADX WARN: Code duplicated, block: B:92:0x01a6  */
    public static final void s(qli qliVar, Function0 function0, o7l o7lVar, rk5 rk5Var, int i) {
        int i2;
        wce wceVar;
        boolean z;
        String strK;
        String str;
        tdg tdgVar;
        v30 v30Var;
        String str2;
        String str3;
        v30 v30Var2;
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(968869782);
        if ((i & 6) == 0) {
            i2 = (wceVar2.h(qliVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar2.j(function0) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= wceVar2.h(o7lVar) ? 256 : 128;
        }
        boolean z2 = false;
        if (wceVar2.t0(i2 & 1, (i2 & 147) != 146)) {
            Context context = (Context) wceVar2.n(AndroidCompositionLocals_androidKt.b);
            boolean z3 = (i2 & 14) == 4;
            Object objO0 = wceVar2.o0();
            if (z3 || objO0 == qk5.a) {
                rli rliVar = qliVar instanceof rli ? (rli) qliVar : null;
                if (rliVar != null && rliVar.d) {
                    z2 = true;
                }
                objO0 = Boolean.valueOf(z2);
                wceVar2.R0(objO0);
            }
            boolean zBooleanValue = ((Boolean) objO0).booleanValue();
            evg evgVar = evg.m;
            cpy title = qliVar.getTitle();
            cpy cpyVarA = qliVar.a();
            x8g x8gVar = ex8.j;
            boolean z4 = qliVar instanceof rli;
            if (z4) {
                zfx.a.getClass();
                mx8 mx8Var = mx8.a;
            } else if (qliVar instanceof kli) {
                zfx.a.getClass();
                mx8 mx8Var2 = mx8.a;
                x8gVar = dx8.s;
            } else if (qliVar instanceof mli) {
                zfx.a.getClass();
                mx8 mx8Var3 = mx8.a;
                x8gVar = fx8.i;
            } else if (qliVar instanceof nli) {
                zfx.a.getClass();
                mx8 mx8Var4 = mx8.a;
                x8gVar = gx8.h;
            } else if (!(qliVar instanceof lli)) {
                k530.a();
                return;
            } else {
                zfx.a.getClass();
                mx8 mx8Var5 = mx8.a;
            }
            if (z4) {
                rli rliVar2 = (rli) qliVar;
                z = z4;
                strK = hj30.K(context, rliVar2.e, rliVar2.g);
            } else {
                z = z4;
                if (qliVar instanceof kli) {
                    Long l = ((kli) qliVar).d;
                    if (l != null) {
                        strK = obq.d(l.longValue(), context);
                    } else {
                        str = null;
                    }
                } else if (qliVar instanceof mli) {
                    strK = hj30.K(context, 1000L, ((mli) qliVar).d);
                } else if (qliVar instanceof nli) {
                    str = null;
                } else {
                    if (!(qliVar instanceof lli)) {
                        k530.a();
                        return;
                    }
                    strK = ((lli) qliVar).d;
                }
                tdgVar = tdg.b;
                if (z) {
                    v30Var2 = ((rli) qliVar).i;
                    if (v30Var2 != null) {
                        long j = v30Var2.a;
                        ri1.a.getClass();
                        str2 = new oeg(ri1.a(context), d6e.j(j, "trails/", "/profile_photo"), beg.c, tdgVar, null, false, null, false, false, null, null, null, null, null, null, 65520).p;
                        str3 = str2;
                    } else {
                        str3 = null;
                    }
                } else {
                    if (qliVar instanceof mli) {
                        v30Var = ((mli) qliVar).e;
                        if (v30Var != null) {
                            long j2 = v30Var.a;
                            ri1.a.getClass();
                            str2 = new oeg(ri1.a(context), d6e.j(j2, "trails/", "/profile_photo"), beg.c, tdgVar, null, false, null, false, false, null, null, null, null, null, null, 65520).p;
                            str3 = str2;
                        }
                    } else if (!(qliVar instanceof nli) && !(qliVar instanceof kli) && !(qliVar instanceof lli)) {
                        k530.a();
                        return;
                    }
                    str3 = null;
                }
                wceVar = wceVar2;
                evgVar.h(title, x8gVar, function0, o7lVar, cpyVarA, null, str, str3, qliVar.c(), zBooleanValue, null, null, szr.K(-1248120670, wceVar2, new u6f(zBooleanValue, (byte) 2)), null, wceVar, (i2 << 3) & 8064, 384, 11296);
            }
            str = strK;
            tdgVar = tdg.b;
            if (z) {
                v30Var2 = ((rli) qliVar).i;
                if (v30Var2 != null) {
                    long j3 = v30Var2.a;
                    ri1.a.getClass();
                    str2 = new oeg(ri1.a(context), d6e.j(j3, "trails/", "/profile_photo"), beg.c, tdgVar, null, false, null, false, false, null, null, null, null, null, null, 65520).p;
                    str3 = str2;
                } else {
                    str3 = null;
                }
            } else {
                if (qliVar instanceof mli) {
                    v30Var = ((mli) qliVar).e;
                    if (v30Var != null) {
                        long j4 = v30Var.a;
                        ri1.a.getClass();
                        str2 = new oeg(ri1.a(context), d6e.j(j4, "trails/", "/profile_photo"), beg.c, tdgVar, null, false, null, false, false, null, null, null, null, null, null, 65520).p;
                        str3 = str2;
                    }
                } else if (!(qliVar instanceof nli)) {
                    k530.a();
                    return;
                }
                str3 = null;
            }
            wceVar = wceVar2;
            evgVar.h(title, x8gVar, function0, o7lVar, cpyVarA, null, str, str3, qliVar.c(), zBooleanValue, null, null, szr.K(-1248120670, wceVar2, new u6f(zBooleanValue, (byte) 2)), null, wceVar, (i2 << 3) & 8064, 384, 11296);
        } else {
            wceVar = wceVar2;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new x0a((Object) qliVar, (Object) function0, (Object) o7lVar, i, (byte) 23);
        }
    }

    public static final void t(i6r i6rVar, t87 t87Var, Function0 function0, rk5 rk5Var, int i) {
        int i2;
        Function0 function1;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1008114939);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? wceVar.h(i6rVar) : wceVar.j(i6rVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar.h(t87Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            function1 = function0;
            i2 |= wceVar.j(function1) ? 256 : 128;
        } else {
            function1 = function0;
        }
        if (wceVar.t0(i2 & 1, (i2 & 147) != 146)) {
            x8g x8gVar = i6rVar.d;
            String strD0 = null;
            if (x8gVar == null || !t87Var.d) {
                x8gVar = null;
            }
            if (x8gVar == null) {
                wceVar.F0(1954460483);
                wceVar.w(false);
            } else {
                wceVar.F0(1954460484);
                ja3 ja3Var = jy9.m;
                zfx.b.getClass();
                j42 j42Var = new j42(y29.A, true, new b31((byte) 25));
                o7l o7lVarC = androidx.compose.foundation.b.c(ut3.F0(yg8.n(l7l.b, vy8.d.d(wceVar), pwt.b(y29.l)), y29.C), false, uq50.d0(wceVar, R.string.privacy_preference_level_button_on_click_label), null, function1, 13);
                Object objO0 = wceVar.o0();
                if (objO0 == qk5.a) {
                    objO0 = new ys6(HttpConstants.CR);
                    wceVar.R0(objO0);
                }
                o7l o7lVarC2 = yhv.c(o7lVarC, false, (Function1) objO0);
                idu iduVarA = hdu.a(j42Var, ja3Var, wceVar, 48);
                int iHashCode = Long.hashCode(wceVar.T);
                q2q q2qVarP = wceVar.p();
                o7l o7lVarF = e78.F(wceVar, o7lVarC2);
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
                Integer num = i6rVar.e;
                if (num == null) {
                    wceVar.F0(-2078227197);
                } else {
                    wceVar.F0(-2078227196);
                    strD0 = uq50.d0(wceVar, num.intValue());
                }
                wceVar.w(false);
                if (strD0 == null) {
                    strD0 = hza.d(wceVar, 1041340699, R.string.privacy_preference_level_title, wceVar, false);
                } else {
                    wceVar.F0(1041337847);
                    wceVar.w(false);
                }
                String str = strD0;
                m8g m8gVar = m8g.ExtraSmall;
                ofjVar.o(x8gVar, str, null, m8gVar, null, wceVar, 3072, 20);
                zfx.a.getClass();
                mx8 mx8Var = mx8.a;
                ofjVar.o(bx8.u, null, null, m8gVar, null, wceVar, 3120, 20);
                wceVar.w(true);
                wceVar.w(false);
            }
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new fe((Object) i6rVar, (Object) t87Var, (Object) function0, i, (byte) 21);
        }
    }

    /* JADX WARN: Code duplicated, block: B:34:0x006e  */
    /* JADX WARN: Code duplicated, block: B:37:0x0089  */
    /* JADX WARN: Code duplicated, block: B:39:0x0098  */
    /* JADX WARN: Code duplicated, block: B:40:0x00d2  */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static final void u(nli nliVar, Function0 function0, o7l o7lVar, rk5 rk5Var, int i) {
        int i2;
        wce wceVar;
        ArrayList arrayList;
        Iterator it;
        yhz yhzVar;
        String str;
        Object obj;
        tfg tfgVar = nliVar.d;
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(-2063832343);
        if ((i & 6) == 0) {
            i2 = (wceVar2.h(nliVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar2.j(function0) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= wceVar2.h(o7lVar) ? 256 : 128;
        }
        if (wceVar2.t0(i2 & 1, (i2 & 147) != 146)) {
            Context context = (Context) wceVar2.n(AndroidCompositionLocals_androidKt.b);
            boolean zH = wceVar2.h(tfgVar);
            Object objO0 = wceVar2.o0();
            if (zH) {
                IntRange intRange = new IntRange(0, 3, 1);
                arrayList = new ArrayList(jz4.q(10, intRange));
                it = intRange.iterator();
                while (((oug) it).d) {
                    yhzVar = (yhz) CollectionsKt.W(((hug) it).nextInt(), tfgVar);
                    if (yhzVar != null) {
                        long j = yhzVar.a;
                        ri1.a.getClass();
                        str = new oeg(ri1.a(context), d6e.j(j, "trails/", "/profile_photo"), beg.c, tdg.b, null, false, null, false, false, null, null, null, null, null, null, 65520).p;
                    } else {
                        str = null;
                    }
                    arrayList.add(str);
                }
                wceVar2.R0(arrayList);
                obj = arrayList;
            } else {
                obj = objO0;
                if (objO0 == qk5.a) {
                    IntRange intRange2 = new IntRange(0, 3, 1);
                    arrayList = new ArrayList(jz4.q(10, intRange2));
                    it = intRange2.iterator();
                    while (((oug) it).d) {
                        yhzVar = (yhz) CollectionsKt.W(((hug) it).nextInt(), tfgVar);
                        if (yhzVar != null) {
                            long j2 = yhzVar.a;
                            ri1.a.getClass();
                            str = new oeg(ri1.a(context), d6e.j(j2, "trails/", "/profile_photo"), beg.c, tdg.b, null, false, null, false, false, null, null, null, null, null, null, 65520).p;
                        } else {
                            str = null;
                        }
                        arrayList.add(str);
                    }
                    wceVar2.R0(arrayList);
                    obj = arrayList;
                }
            }
            List list = (List) obj;
            wce wceVar3 = wceVar2;
            evg.m.r(nliVar.a, function0, (String) list.get(0), (String) list.get(1), (String) list.get(2), (String) list.get(3), o7lVar, null, nliVar.b, null, nliVar.c, null, null, null, null, wceVar3, (i2 & SyslogConstants.LOG_ALERT) | ((i2 << 12) & 3670016), 0, 64128);
            wceVar = wceVar3;
        } else {
            wce wceVar4 = wceVar2;
            wceVar4.w0();
            wceVar = wceVar4;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new x0a((Object) nliVar, (Object) function0, (Object) o7lVar, i, (byte) 24);
        }
    }

    public static final void v(o7l o7lVar, rk5 rk5Var, int i) {
        int i2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(342345496);
        if ((i & 6) == 0) {
            i2 = (wceVar.h(o7lVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            x05 x05VarA = v05.a(al6.d, jy9.o, wceVar, 0);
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
            jy9 jy9Var = jy9.t;
            o7l o7lVarE = phw.e(l7l.b, 1.0f);
            zfx.b.getClass();
            jy9Var.C(ut3.H0(o7lVarE, 0.0f, y29.H, 1), null, 0.0f, wceVar, 0, 6);
            vlf.u.y(new bpy(R.string.recommended_lists_header), null, null, l29.d, riy.Size200, null, null, 0, 0, null, wceVar, 24576, 0, 998);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new qk4(o7lVar, i, (byte) 5);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10, types: [boolean] */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v9 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static final void w(String str, String str2, String str3, String str4, rk5 rk5Var, int i) {
        wce wceVar;
        ?? r0;
        l7l l7lVar;
        wce wceVar2;
        wce wceVar3;
        vlf vlfVar = vlf.u;
        wce wceVar4 = (wce) rk5Var;
        wceVar4.H0(-1222856478);
        int i2 = i | (wceVar4.h(str) ? 4 : 2) | (wceVar4.h(str2) ? 32 : 16) | (wceVar4.h(str3) ? 256 : 128) | (wceVar4.h(str4) ? 2048 : 1024);
        if (wceVar4.t0(i2 & 1, (i2 & 1171) != 1170)) {
            zfx.b.getClass();
            idu iduVarA = hdu.a(new j42(y29.A, true, new b31((byte) 25)), jy9.m, wceVar4, 48);
            int iHashCode = Long.hashCode(wceVar4.T);
            q2q q2qVarP = wceVar4.p();
            l7l l7lVar2 = l7l.b;
            o7l o7lVarF = e78.F(wceVar4, l7lVar2);
            jk5.j0.getClass();
            Function0 function0 = ik5.b;
            wceVar4.J0();
            if (wceVar4.S) {
                wceVar4.o(function0);
            } else {
                wceVar4.U0();
            }
            h7z.f(wceVar4, iduVarA, ik5.g);
            h7z.f(wceVar4, q2qVarP, ik5.f);
            h7z.b(wceVar4, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar4, ik5.k);
            h7z.f(wceVar4, o7lVarF, ik5.d);
            if (str2 == null) {
                wceVar4.F0(-471063738);
                wceVar4.w(false);
                r0 = 0;
                l7lVar = l7lVar2;
                wceVar2 = wceVar4;
            } else {
                r0 = 0;
                l7lVar = l7lVar2;
                vlfVar.J(jg3.d(wceVar4, -471063737, str2), null, null, null, viy.Size150, 0, 0, null, null, null, wceVar4, 24576, 1006);
                wce wceVar5 = wceVar4;
                wceVar5.w(false);
                wceVar2 = wceVar5;
            }
            p45.c(str, str3, phw.g(l7lVar, 32.0f), null, ofj.h, wceVar2, (i2 & 14) | 1573248 | ((i2 >> 3) & SyslogConstants.LOG_ALERT), 4024);
            if (str4 == null) {
                wceVar2.F0(-470597126);
                wceVar2.w(r0);
                wceVar3 = wceVar2;
            } else {
                cpy[] cpyVarArr = new cpy[1];
                cpyVarArr[r0] = jg3.d(wceVar2, -470597125, str4);
                wce wceVar6 = wceVar2;
                vlfVar.J(dpy.e(R.string.sponsor_publish_date_text, cpyVarArr), null, null, null, viy.Size150, 0, 0, null, null, null, wceVar6, 24576, 1006);
                wce wceVar7 = wceVar6;
                wceVar7.w(r0);
                wceVar3 = wceVar7;
            }
            wceVar3.w(true);
            wceVar = wceVar3;
        } else {
            wceVar4.w0();
            wceVar = wceVar4;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new iqf((Object) str, (Object) str2, (Object) str3, (Object) str4, i, (byte) 5);
        }
    }

    public static final void x(String str, String str2, String str3, rk5 rk5Var, int i) {
        cpy apyVar;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(2073194921);
        int i2 = i | (wceVar.h(str) ? 4 : 2) | (wceVar.h(str2) ? 32 : 16) | (wceVar.h(str3) ? 256 : 128);
        if (wceVar.t0(i2 & 1, (i2 & 147) != 146)) {
            o7l o7lVarV = phw.v(l7l.b, 3);
            idu iduVarA = hdu.a(al6.b, jy9.l, wceVar, 0);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarV);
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
            String strB0 = CollectionsKt.b0(w52.v(new String[]{str, str2}), ServerSentEventKt.SPACE, null, null, null, 62);
            if (mbj.h0(str3)) {
                apyVar = dpy.e(R.string.sponsor_header_text, new apy(str == null ? "" : str), new apy(str2 != null ? str2 : ""), dpy.f(str3));
            } else {
                apyVar = new apy(strB0);
            }
            vlf vlfVar = vlf.u;
            viy viyVar = viy.Size150;
            tf20 tf20Var = new tf20(jy9.m);
            zfx.b.getClass();
            vlfVar.J(apyVar, ut3.J0(tf20Var, 0.0f, 0.0f, y29.C, 0.0f, 11), null, null, viyVar, 0, 0, null, null, null, wceVar, 24576, 1004);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new azb(str, str2, str3, i, (byte) 1);
        }
    }

    public static final void y(t87 t87Var, rk5 rk5Var, int i) {
        int i2;
        byte b2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1523610593);
        if ((i & 6) == 0) {
            i2 = i | (wceVar.h(t87Var) ? 4 : 2);
        } else {
            i2 = i;
        }
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            vlf vlfVar = vlf.u;
            riy riyVar = riy.Size300;
            cpy bpyVar = t87Var.d ? new bpy(R.string.custom_route_details_created_by_you) : dpy.e(R.string.custom_route_details_created_by, t87Var.a);
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (objO0 == pk5Var) {
                objO0 = new ys6((byte) 11);
                wceVar.R0(objO0);
            }
            l7l l7lVar = l7l.b;
            b2 = 0;
            vlfVar.y(bpyVar, yhv.c(l7lVar, false, (Function1) objO0), null, null, riyVar, null, null, 2, 2, null, wceVar, 113270784, 0, 620);
            cpy cpyVar = t87Var.c;
            if (cpyVar == null) {
                wceVar.F0(-668209165);
                wceVar.w(false);
            } else {
                wceVar.F0(-668209164);
                zfx.b.getClass();
                e78.d(wceVar, phw.g(l7lVar, y29.A));
                o29 o29Var = o29.d;
                tiy tiyVar = tiy.Size100;
                Object objO1 = wceVar.o0();
                if (objO1 == pk5Var) {
                    objO1 = new ys6((byte) 12);
                    wceVar.R0(objO1);
                }
                vlfVar.C(cpyVar, tiyVar, yhv.c(l7lVar, false, (Function1) objO1), null, null, o29Var, 0, 0, null, wceVar, 48, 0, 984);
                wceVar = wceVar;
                wceVar.w(false);
            }
        } else {
            b2 = 0;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new f97(t87Var, i, b2);
        }
    }

    public static final void z(t87 t87Var, rk5 rk5Var, int i) {
        int i2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(729017710);
        if ((i & 6) == 0) {
            i2 = (wceVar.h(t87Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        byte b2 = 1;
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            String str = t87Var.b;
            if (str == null) {
                wceVar.F0(-1482888611);
                wceVar.w(false);
            } else {
                wceVar.F0(-1482888610);
                p45.c(str, null, phw.r(phw.g(hzg.i(l7l.b, pwt.a), 42.0f), 42.0f), null, ofj.h, wceVar, 1572912, 4024);
                wceVar.w(false);
            }
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new f97(t87Var, i, b2);
        }
    }
}
