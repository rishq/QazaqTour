package defpackage;

import android.app.Activity;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.Log;
import android.view.DragEvent;
import android.view.accessibility.AccessibilityManager;
import androidx.compose.foundation.b;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import ch.qos.logback.core.net.SyslogConstants;
import com.alltrails.alltrails.R;
import io.ktor.utils.io.ByteChannelKt;
import io.netty.channel.AdaptiveRecvByteBufAllocator;
import io.netty.handler.codec.http.HttpConstants;
import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import java.util.WeakHashMap;
import kotlin.Pair;
import kotlin.Unit;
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
public abstract class e250 {
    public static final gh5 a = new gh5(false, -457676927, new rh5(7));
    public static final gh5 b;
    public static final gh5 c;
    public static final gh5 d;
    public static final dbu e;
    public static final lq50 f;

    static {
        new gh5(false, -2097954665, new qh5((byte) 2));
        new gh5(false, -964563110, new qh5((byte) 3));
        b = new gh5(false, 1370218537, new kh5((byte) 17));
        c = new gh5(false, 672532662, new hi5((byte) 10));
        d = new gh5(false, -280303411, new qi5((byte) 9));
        e = new dbu((byte) 10);
        f = new lq50((byte) 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v2 */
    /* JADX WARN: Type inference failed for: r13v3, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r13v4 */
    public static final void A(final long j, final Function0 function0, final boolean z, rk5 rk5Var, final int i) {
        int i2;
        o7l o7lVarC;
        ?? r13;
        Object obj;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-526532668);
        byte b2 = 2;
        if ((i & 6) == 0) {
            i2 = (wceVar.g(j) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar.j(function0) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= wceVar.i(z) ? 256 : 128;
        }
        byte b3 = 1;
        if (!wceVar.t0(i2 & 1, (i2 & 147) != 146)) {
            wceVar.w0();
        } else if (j != 16) {
            wceVar.F0(-714029408);
            w5x w5xVarB = ub1.b(z ? 1.0f : 0.0f, new j210(0, (ux9) null, 7), null, wceVar, 48, 28);
            String strG = o41.G(wceVar, 2);
            l7l l7lVar = l7l.b;
            pk5 pk5Var = qk5.a;
            if (z) {
                wceVar.F0(-713811509);
                int i3 = i2 & SyslogConstants.LOG_ALERT;
                boolean z2 = i3 == 32;
                Object objO0 = wceVar.o0();
                Object obj2 = objO0;
                if (z2 || objO0 == pk5Var) {
                    v80 v80Var = new v80(function0, b2);
                    wceVar.R0(v80Var);
                    obj2 = v80Var;
                }
                o7l o7lVarA = owx.a(l7lVar, function0, (PointerInputEventHandler) obj2);
                boolean zH = (i3 == 32) | wceVar.h(strG);
                Object objO1 = wceVar.o0();
                Object obj3 = objO1;
                if (zH || objO1 == pk5Var) {
                    sp3 sp3Var = new sp3(strG, function0, b3);
                    wceVar.R0(sp3Var);
                    obj3 = sp3Var;
                }
                o7lVarC = yhv.c(o7lVarA, true, (Function1) obj3);
                wceVar.w(false);
            } else {
                wceVar.F0(-713447786);
                wceVar.w(false);
                o7lVarC = l7lVar;
            }
            o7l o7lVarD = phw.d(l7lVar, 1.0f).d(o7lVarC);
            int i4 = (wceVar.h(w5xVarB) ? 1 : 0) | ((i2 & 14) != 4 ? (byte) 0 : (byte) 1);
            Object objO2 = wceVar.o0();
            if (i4 != 0 || objO2 == pk5Var) {
                r13 = 0;
                u5l u5lVar = new u5l(j, w5xVarB, false ? 1 : 0);
                wceVar.R0(u5lVar);
                obj = u5lVar;
            } else {
                r13 = 0;
                obj = objO2;
            }
            o41.a(r13, wceVar, o7lVarD, (Function1) obj);
            wceVar.w(r13);
        } else {
            wceVar.F0(-713262530);
            wceVar.w(false);
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new Function2() { // from class: v5l
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj4, Object obj5) {
                    ((Integer) obj5).intValue();
                    e250.A(j, function0, z, (rk5) obj4, p45.i0(i | 1));
                    return Unit.a;
                }
            };
        }
    }

    public static final void B(bpy bpyVar, cpy cpyVar, rk5 rk5Var, int i) {
        int i2;
        byte b2;
        cpy cpyVar2 = cpyVar;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1690762674);
        if ((i & 6) == 0) {
            i2 = i | (wceVar.h(bpyVar) ? 4 : 2);
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar.h(cpyVar2) ? 32 : 16;
        }
        int i3 = i2;
        if (wceVar.t0(i3 & 1, (i3 & 19) != 18)) {
            x05 x05VarA = v05.a(al6.d, jy9.o, wceVar, 0);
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
            vlf vlfVar = vlf.u;
            uiy uiyVar = uiy.Size100;
            mx8 mx8Var = zfx.a;
            b2 = 3;
            vlfVar.I(bpyVar, null, null, o29.d, uiyVar, 0, 0, null, null, null, wceVar, (i3 & 14) | 24576, 0, 998);
            zfx.b.getClass();
            e78.d(wceVar, phw.n(l7lVar, y29.A));
            vlfVar.J(cpyVar, null, null, null, viy.Size100, 0, 0, null, null, null, wceVar, ((i3 >> 3) & 14) | 24576, 1006);
            cpyVar2 = cpyVar;
            wceVar.w(true);
        } else {
            b2 = 3;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new s0(bpyVar, cpyVar2, i, b2);
        }
    }

    public static final void C(int i, rk5 rk5Var, o7l o7lVar, cpy cpyVar, cpy cpyVar2) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1251371365);
        int i2 = (wceVar.h(cpyVar) ? 4 : 2) | i | (wceVar.h(cpyVar2) ? 32 : 16) | 384;
        if (wceVar.t0(i2 & 1, (i2 & 147) != 146)) {
            o7lVar = l7l.b;
            o7l o7lVarV = phw.v(o7lVar, 3);
            idu iduVarA = hdu.a(al6.f, jy9.m, wceVar, 54);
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
            B(cy3.f(wceVar, o7lVarF, ik5.d, R.string.stats_distance), cpyVar, wceVar, (i2 << 3) & SyslogConstants.LOG_ALERT);
            o7l o7lVarO = phw.o(ut3.E0(o7lVar, new cso(16.0f, 4.0f, 16.0f, 4.0f)), 1.0f, 32.0f);
            mx8 mx8Var = zfx.a;
            rj3.a(yg8.n(o7lVarO, hz8.d.d(wceVar), bb20.k), wceVar, 0);
            B(new bpy(R.string.bottom_sheet_stat_elevation), cpyVar2, wceVar, i2 & SyslogConstants.LOG_ALERT);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        o7l o7lVar2 = o7lVar;
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new cj(cpyVar, cpyVar2, o7lVar2, i, (byte) 0);
        }
    }

    public static final void D(int i, rk5 rk5Var, o7l o7lVar, String str, String str2) {
        o7l o7lVar2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(284013989);
        int i2 = i | 6 | (wceVar.h(str) ? 32 : 16) | (wceVar.h(str2) ? 256 : 128);
        if (wceVar.t0(i2 & 1, (i2 & 147) != 146)) {
            x05 x05VarA = v05.a(al6.d, jy9.o, wceVar, 0);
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
            vlf vlfVar = vlf.u;
            apy apyVarF = dpy.f(str);
            uiy uiyVar = uiy.Size100;
            mx8 mx8Var = zfx.a;
            vlfVar.I(apyVarF, null, null, o29.d, uiyVar, 2, 2, null, null, null, wceVar, 1794048, 0, 902);
            vlfVar.y(dpy.f(str2), null, null, null, riy.Size200, null, null, 0, 0, null, wceVar, 24576, 0, 1006);
            wceVar.w(true);
            o7lVar2 = l7lVar;
        } else {
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new rsd(o7lVar2, str, str2, i);
        }
    }

    public static final void E(o7l o7lVar, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-734012978);
        int i2 = i | 6;
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            l7l l7lVar = l7l.b;
            o7l o7lVarR = phw.r(phw.g(l7lVar, 44.0f), 1.0f);
            mx8 mx8Var = zfx.a;
            rj3.a(yg8.n(o7lVarR, hz8.d.d(wceVar), bb20.k), wceVar, 0);
            o7lVar = l7lVar;
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new zrd(o7lVar, i, (byte) 8);
        }
    }

    public static final boolean F(fgh fghVar, fgh fghVar2) {
        fghVar.getClass();
        fghVar2.getClass();
        return cb60.E(fghVar, fghVar2) && cb60.E(fghVar2, fghVar);
    }

    public static final long G() {
        return uq50.b(1308617531);
    }

    public static float[] H() {
        return new float[]{1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f};
    }

    public static final cso I(rk5 rk5Var) {
        WeakHashMap weakHashMap = p530.x;
        return ut3.N(0.0f, 0.0f, 0.0f, uq50.j(wsy.a(rk5Var).e, rk5Var).a() + 56.0f + y29.E, 7);
    }

    public static String J() {
        return UUID.randomUUID().toString() + 'R';
    }

    public static final nke K(v1 v1Var) {
        return new nke(v1Var);
    }

    public static final ike L(du8 du8Var) {
        fr00 fr00VarA = gr00.a(du8Var, nke.q);
        nke nkeVar = fr00VarA instanceof nke ? (nke) fr00VarA : null;
        if (nkeVar != null) {
            return nkeVar.p;
        }
        return null;
    }

    public static boolean M(nl1 nl1Var, DragEvent dragEvent) {
        Activity activity;
        if (Build.VERSION.SDK_INT < 31 && dragEvent.getLocalState() == null && tj20.f(nl1Var) != null) {
            Context context = nl1Var.getContext();
            while (true) {
                if (!(context instanceof ContextWrapper)) {
                    activity = null;
                    break;
                }
                if (context instanceof Activity) {
                    activity = (Activity) context;
                    break;
                }
                context = ((ContextWrapper) context).getBaseContext();
            }
            if (activity == null) {
                Log.i("ReceiveContent", "Can't handle drop: no activity: view=" + nl1Var);
                return false;
            }
            if (dragEvent.getAction() != 1 && dragEvent.getAction() == 3) {
                return tl1.a(dragEvent, nl1Var, activity);
            }
        }
        return false;
    }

    public static boolean N(nl1 nl1Var, int i) {
        tb6 sb6Var;
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 31 || tj20.f(nl1Var) == null || !(i == 16908322 || i == 16908337)) {
            return false;
        }
        ClipboardManager clipboardManager = (ClipboardManager) nl1Var.getContext().getSystemService("clipboard");
        ClipData primaryClip = clipboardManager == null ? null : clipboardManager.getPrimaryClip();
        if (primaryClip != null && primaryClip.getItemCount() > 0) {
            if (i2 >= 31) {
                sb6Var = new sb6(primaryClip, 1);
            } else {
                ub6 ub6Var = new ub6();
                ub6Var.b = primaryClip;
                ub6Var.c = (byte) 1;
                sb6Var = ub6Var;
            }
            sb6Var.f(i != 16908322 ? 1 : 0);
            tj20.j(nl1Var, sb6Var.build());
        }
        return true;
    }

    public static final d6l O(e6l e6lVar, Function1 function1, rk5 rk5Var, int i, int i2) {
        j210 j210Var = r5l.a;
        int i3 = i2 & 4;
        pk5 pk5Var = qk5.a;
        if (i3 != 0) {
            wce wceVar = (wce) rk5Var;
            Object objO0 = wceVar.o0();
            if (objO0 == pk5Var) {
                objO0 = new bek((byte) 26);
                wceVar.R0(objO0);
            }
            function1 = (Function1) objO0;
        }
        Function1 function2 = function1;
        int i4 = i2 & 8;
        boolean z = true;
        boolean z2 = i4 == 0;
        wce wceVar2 = (wce) rk5Var;
        j39 j39Var = (j39) wceVar2.n(lm5.h);
        wceVar2.A0(-1222944377, e6lVar);
        Object[] objArr = {e6lVar, j210Var, Boolean.valueOf(z2), function2, j39Var};
        fzq fzqVar = new fzq(new gsj((byte) 15), new u81((Object) j39Var, (Object) function2, (Object) j210Var, z2, (byte) 5), (byte) 19);
        boolean zH = wceVar2.h(j39Var) | ((((i & 896) ^ 384) > 256 && wceVar2.h(function2)) || (i & 384) == 256) | wceVar2.j(j210Var);
        if ((((i & 7168) ^ 3072) <= 2048 || !wceVar2.i(z2)) && (i & 3072) != 2048) {
            z = false;
        }
        boolean z3 = zH | z;
        Object objO1 = wceVar2.o0();
        if (z3 || objO1 == pk5Var) {
            qd1 qd1Var = new qd1(e6lVar, j39Var, function2, j210Var, z2);
            wceVar2.R0(qd1Var);
            objO1 = qd1Var;
        }
        d6l d6lVar = (d6l) al6.L0(objArr, fzqVar, (Function0) objO1, wceVar2, 0);
        wceVar2.w(false);
        return d6lVar;
    }

    public static final void P(float[] fArr) {
        if (fArr.length < 20) {
            return;
        }
        fArr[0] = 1.0f;
        fArr[1] = 0.0f;
        fArr[2] = 0.0f;
        fArr[3] = 0.0f;
        fArr[4] = 0.0f;
        fArr[5] = 0.0f;
        fArr[6] = 1.0f;
        fArr[7] = 0.0f;
        fArr[8] = 0.0f;
        fArr[9] = 0.0f;
        fArr[10] = 0.0f;
        fArr[11] = 0.0f;
        fArr[12] = 1.0f;
        fArr[13] = 0.0f;
        fArr[14] = 0.0f;
        fArr[15] = 0.0f;
        fArr[16] = 0.0f;
        fArr[17] = 0.0f;
        fArr[18] = 1.0f;
        fArr[19] = 0.0f;
        fArr[0] = 0.213f;
        fArr[1] = 0.715f;
        fArr[2] = 0.072f;
        fArr[5] = 0.213f;
        fArr[6] = 0.715f;
        fArr[7] = 0.072f;
        fArr[10] = 0.213f;
        fArr[11] = 0.715f;
        fArr[12] = 0.072f;
    }

    public static String Q(String str) {
        return d6e.B("Name(value=", str, ")");
    }

    public static String R(String str) {
        return d6e.B("Url(value=", str, ")");
    }

    public static final vli S(nsw nswVar) {
        nswVar.getClass();
        int i = nqi.a[nswVar.ordinal()];
        if (i == 1) {
            return null;
        }
        if (i == 2) {
            return vli.LastUpdated;
        }
        if (i == 3) {
            return vli.Name;
        }
        k530.a();
        return null;
    }

    public static final void T(v1 v1Var, Function1 function1) {
        gr00.d(v1Var, nke.q, new k5a(function1, (byte) 9));
    }

    public static void U(Parcel parcel, Parcelable parcelable) {
        if (parcelable == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcelable.writeToParcel(parcel, 0);
        }
    }

    /* JADX WARN: Code duplicated, block: B:37:0x0067  */
    /* JADX WARN: Code duplicated, block: B:39:0x006c  */
    /* JADX WARN: Code duplicated, block: B:41:0x0070  */
    /* JADX WARN: Code duplicated, block: B:43:0x0078  */
    /* JADX WARN: Code duplicated, block: B:44:0x007b  */
    /* JADX WARN: Code duplicated, block: B:48:0x0085  */
    /* JADX WARN: Code duplicated, block: B:49:0x0087  */
    /* JADX WARN: Code duplicated, block: B:52:0x008f  */
    /* JADX WARN: Code duplicated, block: B:54:0x0092  */
    /* JADX WARN: Code duplicated, block: B:55:0x0094  */
    /* JADX WARN: Code duplicated, block: B:57:0x0097  */
    /* JADX WARN: Code duplicated, block: B:58:0x0099  */
    /* JADX WARN: Code duplicated, block: B:60:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:63:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:65:? A[RETURN, SYNTHETIC] */
    public static final void a(fj fjVar, Function1 function1, o7l o7lVar, Function1 function2, Function1 function3, rk5 rk5Var, int i, int i2) {
        int i3;
        Function1 function4;
        int i4;
        Function1 function5;
        int i5;
        boolean z;
        Function1 function6;
        Function1 function7;
        f6s f6sVarE;
        Function1 function8;
        Function1 function9;
        fjVar.getClass();
        function1.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(913904787);
        if ((i & 6) == 0) {
            i3 = (wceVar.h(fjVar) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= wceVar.j(function1) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= wceVar.h(o7lVar) ? 256 : 128;
        }
        int i6 = i2 & 8;
        if (i6 == 0) {
            if ((i & 3072) == 0) {
                function4 = function2;
                i3 |= wceVar.j(function4) ? 2048 : 1024;
            }
            i4 = i2 & 16;
            if (i4 != 0) {
                if ((i & 24576) == 0) {
                    function5 = function3;
                    if (wceVar.j(function5)) {
                        i5 = 16384;
                    } else {
                        i5 = 8192;
                    }
                    i3 |= i5;
                }
                if ((i3 & 9363) != 9362) {
                    z = true;
                } else {
                    z = false;
                }
                if (wceVar.t0(i3 & 1, z)) {
                    if (i6 != 0) {
                        function8 = null;
                    } else {
                        function8 = function4;
                    }
                    if (i4 != 0) {
                        function9 = null;
                    } else {
                        function9 = function5;
                    }
                    o7l o7lVarU0 = ut3.u0(phw.e(o7lVar, 1.0f), czg.Min);
                    owt owtVarB = pwt.b(16.0f);
                    mx8 mx8Var = zfx.a;
                    eo1.b(o7lVarU0, owtVarB, py8.d.d(wceVar), 0L, null, 20.0f, szr.K(-1214360880, wceVar, new oa((Object) function1, (Object) fjVar, (Object) function9, (Object) function8, (byte) 1)), wceVar, 1769472, 24);
                    function6 = function8;
                    function7 = function9;
                } else {
                    wceVar.w0();
                    function6 = function4;
                    function7 = function5;
                }
                f6sVarE = wceVar.E();
                if (f6sVarE != null) {
                    f6sVarE.d = new bi((byte) 1, i, i2, (b4e) function7, o7lVar, (Object) fjVar, (Object) function1, (Object) function6);
                }
            }
            i3 |= 24576;
            function5 = function3;
            if ((i3 & 9363) != 9362) {
                z = true;
            } else {
                z = false;
            }
            if (wceVar.t0(i3 & 1, z)) {
                if (i6 != 0) {
                    function8 = null;
                } else {
                    function8 = function4;
                }
                if (i4 != 0) {
                    function9 = null;
                } else {
                    function9 = function5;
                }
                o7l o7lVarU1 = ut3.u0(phw.e(o7lVar, 1.0f), czg.Min);
                owt owtVarB2 = pwt.b(16.0f);
                mx8 mx8Var2 = zfx.a;
                eo1.b(o7lVarU1, owtVarB2, py8.d.d(wceVar), 0L, null, 20.0f, szr.K(-1214360880, wceVar, new oa((Object) function1, (Object) fjVar, (Object) function9, (Object) function8, (byte) 1)), wceVar, 1769472, 24);
                function6 = function8;
                function7 = function9;
            } else {
                wceVar.w0();
                function6 = function4;
                function7 = function5;
            }
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new bi((byte) 1, i, i2, (b4e) function7, o7lVar, (Object) fjVar, (Object) function1, (Object) function6);
            }
        }
        i3 |= 3072;
        function4 = function2;
        i4 = i2 & 16;
        if (i4 != 0) {
            if ((i & 24576) == 0) {
                function5 = function3;
                if (wceVar.j(function5)) {
                    i5 = 16384;
                } else {
                    i5 = 8192;
                }
                i3 |= i5;
            }
            if ((i3 & 9363) != 9362) {
                z = true;
            } else {
                z = false;
            }
            if (wceVar.t0(i3 & 1, z)) {
                if (i6 != 0) {
                    function8 = null;
                } else {
                    function8 = function4;
                }
                if (i4 != 0) {
                    function9 = null;
                } else {
                    function9 = function5;
                }
                o7l o7lVarU2 = ut3.u0(phw.e(o7lVar, 1.0f), czg.Min);
                owt owtVarB3 = pwt.b(16.0f);
                mx8 mx8Var3 = zfx.a;
                eo1.b(o7lVarU2, owtVarB3, py8.d.d(wceVar), 0L, null, 20.0f, szr.K(-1214360880, wceVar, new oa((Object) function1, (Object) fjVar, (Object) function9, (Object) function8, (byte) 1)), wceVar, 1769472, 24);
                function6 = function8;
                function7 = function9;
            } else {
                wceVar.w0();
                function6 = function4;
                function7 = function5;
            }
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new bi((byte) 1, i, i2, (b4e) function7, o7lVar, (Object) fjVar, (Object) function1, (Object) function6);
            }
        }
        i3 |= 24576;
        function5 = function3;
        if ((i3 & 9363) != 9362) {
            z = true;
        } else {
            z = false;
        }
        if (wceVar.t0(i3 & 1, z)) {
            if (i6 != 0) {
                function8 = null;
            } else {
                function8 = function4;
            }
            if (i4 != 0) {
                function9 = null;
            } else {
                function9 = function5;
            }
            o7l o7lVarU3 = ut3.u0(phw.e(o7lVar, 1.0f), czg.Min);
            owt owtVarB4 = pwt.b(16.0f);
            mx8 mx8Var4 = zfx.a;
            eo1.b(o7lVarU3, owtVarB4, py8.d.d(wceVar), 0L, null, 20.0f, szr.K(-1214360880, wceVar, new oa((Object) function1, (Object) fjVar, (Object) function9, (Object) function8, (byte) 1)), wceVar, 1769472, 24);
            function6 = function8;
            function7 = function9;
        } else {
            wceVar.w0();
            function6 = function4;
            function7 = function5;
        }
        f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new bi((byte) 1, i, i2, (b4e) function7, o7lVar, (Object) fjVar, (Object) function1, (Object) function6);
        }
    }

    public static final void b(rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1293293819);
        if (wceVar.t0(i & 1, (i & 3) != 2)) {
            rj3.a(ga20.m(yg8.m(phw.e(phw.g(fk3.a.a(l7l.b, jy9.j), 160.0f), 1.0f), ofj.M(iz4.j(new vz4(vz4.i), new vz4(vz4.c(vz4.b, 0.8f))), 0.0f, u84.Q(160.0f, wceVar), 8), null, 0.0f, 6), 1.0f), wceVar, 0);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new iqc(i, (byte) 21);
        }
    }

    /* JADX WARN: Code duplicated, block: B:36:0x005d  */
    /* JADX WARN: Code duplicated, block: B:38:0x0063  */
    /* JADX WARN: Code duplicated, block: B:39:0x0065  */
    /* JADX WARN: Code duplicated, block: B:43:0x0070  */
    /* JADX WARN: Code duplicated, block: B:44:0x0072  */
    /* JADX WARN: Code duplicated, block: B:47:0x007b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:48:0x007d  */
    /* JADX WARN: Code duplicated, block: B:50:0x0081  */
    /* JADX WARN: Code duplicated, block: B:51:0x0084  */
    /* JADX WARN: Code duplicated, block: B:53:0x0087  */
    /* JADX WARN: Code duplicated, block: B:57:0x0091  */
    /* JADX WARN: Code duplicated, block: B:62:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:64:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:67:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:69:? A[RETURN, SYNTHETIC] */
    public static final void c(o7l o7lVar, zy zyVar, boolean z, gh5 gh5Var, rk5 rk5Var, int i, int i2) {
        int i3;
        boolean z2;
        boolean z3;
        zy zyVar2;
        o7l o7lVar2;
        boolean z4;
        f6s f6sVarE;
        zy zyVar3;
        mok mokVarC;
        boolean zH;
        Object objO0;
        int i4;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(380139498);
        int i5 = i2 & 1;
        if (i5 != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (wceVar.h(o7lVar) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i6 = i2 & 2;
        if (i6 != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= wceVar.h(zyVar) ? 32 : 16;
        }
        int i7 = i2 & 4;
        if (i7 == 0) {
            if ((i & 384) == 0) {
                z2 = z;
                i3 |= wceVar.i(z2) ? 256 : 128;
            }
            if ((i & 3072) == 0) {
                if (wceVar.j(gh5Var)) {
                    i4 = 2048;
                } else {
                    i4 = 1024;
                }
                i3 |= i4;
            }
            if ((i3 & 1171) != 1170) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (wceVar.t0(i3 & 1, z3)) {
                if (i5 != 0) {
                    o7lVar = l7l.b;
                }
                if (i6 != 0) {
                    zyVar3 = jy9.c;
                } else {
                    zyVar3 = zyVar;
                }
                if (i7 != 0) {
                    z2 = false;
                }
                mokVarC = rj3.c(zyVar3, z2);
                zH = wceVar.h(mokVarC) | ((i3 & 7168) == 2048);
                objO0 = wceVar.o0();
                if (zH || objO0 == qk5.a) {
                    objO0 = new vc(mokVarC, gh5Var, (byte) 29);
                    wceVar.R0(objO0);
                }
                jq6.k(o7lVar, (Function2) objO0, wceVar, i3 & 14, 0);
                zyVar2 = zyVar3;
                z4 = z2;
                o7lVar2 = o7lVar;
            } else {
                wceVar.w0();
                zyVar2 = zyVar;
                o7lVar2 = o7lVar;
                z4 = z2;
            }
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new gk3((Object) o7lVar2, (Object) zyVar2, z4, (Object) gh5Var, i, i2, (byte) 0);
            }
        }
        i3 |= 384;
        z2 = z;
        if ((i & 3072) == 0) {
            if (wceVar.j(gh5Var)) {
                i4 = 2048;
            } else {
                i4 = 1024;
            }
            i3 |= i4;
        }
        if ((i3 & 1171) != 1170) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (wceVar.t0(i3 & 1, z3)) {
            if (i5 != 0) {
                o7lVar = l7l.b;
            }
            if (i6 != 0) {
                zyVar3 = jy9.c;
            } else {
                zyVar3 = zyVar;
            }
            if (i7 != 0) {
                z2 = false;
            }
            mokVarC = rj3.c(zyVar3, z2);
            zH = wceVar.h(mokVarC) | ((i3 & 7168) == 2048);
            objO0 = wceVar.o0();
            if (zH) {
                objO0 = new vc(mokVarC, gh5Var, (byte) 29);
                wceVar.R0(objO0);
            } else {
                objO0 = new vc(mokVarC, gh5Var, (byte) 29);
                wceVar.R0(objO0);
            }
            jq6.k(o7lVar, (Function2) objO0, wceVar, i3 & 14, 0);
            zyVar2 = zyVar3;
            z4 = z2;
            o7lVar2 = o7lVar;
        } else {
            wceVar.w0();
            zyVar2 = zyVar;
            o7lVar2 = o7lVar;
            z4 = z2;
        }
        f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new gk3((Object) o7lVar2, (Object) zyVar2, z4, (Object) gh5Var, i, i2, (byte) 0);
        }
    }

    public static final void d(int i, rk5 rk5Var, Function0 function0, boolean z, boolean z2) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-481360559);
        int i2 = (wceVar.j(function0) ? 4 : 2) | i | (wceVar.i(z) ? 32 : 16) | (wceVar.i(z2) ? 256 : 128);
        if (wceVar.t0(i2 & 1, (i2 & 147) != 146)) {
            jy9.r.E(new bpy(R.string.auth_continue_cta), null, function0, phw.e(l7l.b, 1.0f), null, z2, z, null, null, 0, 0, wceVar, ((i2 << 6) & 896) | 3120 | ((i2 << 9) & 458752) | ((i2 << 15) & 3670016), 3984);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new v3a((byte) 0, i, function0, z, z2);
        }
    }

    public static final void e(boolean z, pm9 pm9Var, Function0 function0, Function0 function1, rk5 rk5Var, int i) {
        boolean z2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-524902944);
        int i2 = i | (wceVar.i(z) ? 4 : 2) | (wceVar.h(pm9Var) ? 32 : 16) | (wceVar.j(function0) ? 256 : 128) | (wceVar.j(function1) ? 2048 : 1024);
        if (wceVar.t0(i2 & 1, (i2 & 1171) != 1170)) {
            l7l l7lVar = l7l.b;
            o7l o7lVarC = phw.c(l7lVar, 1.0f);
            ia3 ia3Var = jy9.q;
            x05 x05VarA = v05.a(al6.d, ia3Var, wceVar, 48);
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
            vlf vlfVar = vlf.j;
            mx8 mx8Var = mx8.a;
            fx8 fx8Var = fx8.i;
            a8g a8gVar = a8g.SMALL;
            x7g x7gVar = x7g.b;
            e9g e9gVar = z ? a9g.b : c9g.b;
            String strD = z ? hza.d(wceVar, 63485742, R.string.saved, wceVar, false) : hza.d(wceVar, 63553477, R.string.save_to_a_list, wceVar, false);
            zfx.b.getClass();
            float f2 = y29.C;
            vlfVar.x(fx8Var, strD, null, ut3.J0(l7lVar, 0.0f, f2, f2, 0.0f, 9).d(new e0g(ia3Var)), false, a8gVar, e9gVar, x7gVar, function0, wceVar, ((i2 << 18) & 234881024) | 12779904, 16);
            if (1.0f <= 0.0d) {
                emg.a("invalid weight; must be greater than zero");
            }
            e78.d(wceVar, new uvh(1.0f <= Float.MAX_VALUE ? 1.0f : Float.MAX_VALUE, true));
            o7l o7lVarM = yg8.m(hzg.i(wq4.a(phw.k(l7lVar, a8gVar.m10getAccessibleSizeD9Ej5fM()), 0.0f), pwt.a), new wrw(py8.d.d(wceVar)), null, 1.0f, 2);
            boolean z3 = (i2 & 7168) == 2048;
            Object objO0 = wceVar.o0();
            if (z3 || objO0 == qk5.a) {
                z2 = false;
                objO0 = new aj(function1, (byte) 0);
                wceVar.R0(objO0);
            } else {
                z2 = false;
            }
            o7l o7lVarJ0 = ut3.J0(b.c(o7lVarM, false, null, null, (Function0) objO0, 15), 0.0f, 0.0f, y29.A, 0.0f, 11);
            mok mokVarC = rj3.c(jy9.g, z2);
            int iHashCode2 = Long.hashCode(wceVar.T);
            q2q q2qVarP2 = wceVar.p();
            o7l o7lVarF2 = e78.F(wceVar, o7lVarJ0);
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, mokVarC, wa1Var);
            h7z.f(wceVar, q2qVarP2, wa1Var2);
            u.A(iHashCode2, wceVar, wa1Var3, wceVar, qa0Var);
            h7z.f(wceVar, o7lVarF2, wa1Var4);
            evg.i.B(pm9Var, function1, m8g.Small, null, wceVar, ((i2 >> 3) & 14) | 24960 | ((i2 >> 6) & SyslogConstants.LOG_ALERT), 8);
            wceVar.w(true);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new bj(z, (Object) pm9Var, (Object) function0, (Object) function1, i, (byte) 0);
        }
    }

    public static final void f(final dol dolVar, final w5x w5xVar, final rj7 rj7Var, final ii7 ii7Var, final w5x w5xVar2, final w5x w5xVar3, final w5x w5xVar4, final w5x w5xVar5, final w5x w5xVar6, final w5x w5xVar7, final w5x w5xVar8, final foq foqVar, final du20 du20Var, final lf7 lf7Var, final uad uadVar, final br7 br7Var, final w5x w5xVar9, final w5x w5xVar10, final boolean z, final w5x w5xVar11, final ejo ejoVar, final yho yhoVar, final Function1 function1, final w5x w5xVar12, final Function0 function0, final boolean z2, final boolean z3, final boolean z4, final vh7 vh7Var, final wf7 wf7Var, final oh7 oh7Var, final zd8 zd8Var, final Function0 function2, final Function0 function3, final Function0 function4, final Function0 function5, final Function1 function6, final boolean z5, final e2v e2vVar, final o6v o6vVar, final Function0 function7, final Function1 function8, final xq1 xq1Var, final boolean z6, rk5 rk5Var, final int i) {
        wce wceVar;
        dolVar.getClass();
        w5xVar.getClass();
        rj7Var.getClass();
        ii7Var.getClass();
        w5xVar2.getClass();
        w5xVar3.getClass();
        w5xVar4.getClass();
        w5xVar5.getClass();
        w5xVar6.getClass();
        w5xVar7.getClass();
        w5xVar8.getClass();
        foqVar.getClass();
        du20Var.getClass();
        lf7Var.getClass();
        uadVar.getClass();
        br7Var.getClass();
        w5xVar9.getClass();
        w5xVar10.getClass();
        w5xVar11.getClass();
        function1.getClass();
        w5xVar12.getClass();
        function0.getClass();
        vh7Var.getClass();
        wf7Var.getClass();
        oh7Var.getClass();
        zd8Var.getClass();
        function2.getClass();
        function3.getClass();
        function4.getClass();
        function5.getClass();
        function6.getClass();
        e2vVar.getClass();
        o6vVar.getClass();
        function7.getClass();
        function8.getClass();
        xq1Var.getClass();
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(-573088926);
        int i2 = i | (wceVar2.j(dolVar) ? 4 : 2) | (wceVar2.h(w5xVar) ? 32 : 16) | (wceVar2.h(rj7Var) ? 256 : 128) | (wceVar2.h(ii7Var) ? 2048 : 1024) | (wceVar2.h(w5xVar2) ? 16384 : 8192) | (wceVar2.h(w5xVar3) ? 131072 : 65536) | (wceVar2.h(w5xVar4) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288) | (wceVar2.h(w5xVar5) ? 8388608 : 4194304) | (wceVar2.h(w5xVar6) ? 67108864 : 33554432) | (wceVar2.h(w5xVar7) ? 536870912 : 268435456);
        int i3 = 35840 | (wceVar2.h(w5xVar8) ? (char) 4 : (char) 2) | (wceVar2.h(foqVar) ? 32 : 16) | (wceVar2.h(du20Var) ? 256 : 128) | (wceVar2.j(uadVar) ? 16384 : 8192) | (wceVar2.h(br7Var) ? 131072 : 65536) | (wceVar2.h(w5xVar9) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288) | (wceVar2.h(w5xVar10) ? 8388608 : 4194304) | (wceVar2.i(z) ? 67108864 : 33554432) | (wceVar2.h(w5xVar11) ? 536870912 : 268435456);
        int i4 = '\b' | (wceVar2.j(ejoVar) ? (char) 4 : (char) 2) | (wceVar2.h(yhoVar) ? 32 : 16) | (wceVar2.j(function1) ? 256 : 128) | (wceVar2.h(w5xVar12) ? 2048 : 1024) | (wceVar2.j(function0) ? 16384 : 8192) | (wceVar2.i(z2) ? 131072 : 65536) | (wceVar2.i(z3) ? (char) 0 : (char) 0) | (wceVar2.i(z4) ? 8388608 : 4194304) | (wceVar2.h(vh7Var) ? 67108864 : 33554432) | (wceVar2.h(wf7Var) ? 536870912 : 268435456);
        int i5 = 0 | (wceVar2.h(oh7Var) ? (char) 4 : (char) 2) | (wceVar2.j(zd8Var) ? 32 : 16) | (wceVar2.j(function2) ? 256 : 128) | (wceVar2.j(function3) ? 2048 : 1024) | (wceVar2.j(function4) ? (char) 16384 : (char) 8192) | (wceVar2.j(function5) ? (char) 0 : (char) 0) | (wceVar2.i(z5) ? (char) 0 : (char) 0) | (wceVar2.j(e2vVar) ? (char) 0 : (char) 0) | (wceVar2.j(o6vVar) ? (char) 0 : (char) 0);
        int i6 = '0' | (wceVar2.j(function7) ? (char) 4 : (char) 2) | (wceVar2.h(xq1Var) ? 256 : 128) | (wceVar2.i(z6) ? (char) 2048 : (char) 1024);
        if (wceVar2.t0(i2 & 1, ((i2 & 306783379) == 306783378 && (i3 & 306783379) == 306783378 && (i4 & 306783379) == 306783378 && (i5 & 306783379) == 306783378 && (i6 & 1171) == 1170) ? false : true)) {
            nf7 nf7Var = nf7.INSTANCE;
            o7l o7lVarD = phw.d(l7l.b, 1.0f);
            Object objO0 = wceVar2.o0();
            pk5 pk5Var = qk5.a;
            if (objO0 == pk5Var) {
                objO0 = new ys6((byte) 16);
                wceVar2.R0(objO0);
            }
            Function1 function9 = (Function1) objO0;
            Object objO1 = wceVar2.o0();
            if (objO1 == pk5Var) {
                objO1 = new ys6((byte) 17);
                wceVar2.R0(objO1);
            }
            Function1 function10 = (Function1) objO1;
            Object objO2 = wceVar2.o0();
            if (objO2 == pk5Var) {
                objO2 = new ys6((byte) 18);
                wceVar2.R0(objO2);
            }
            Function1 function11 = (Function1) objO2;
            Object objO3 = wceVar2.o0();
            if (objO3 == pk5Var) {
                objO3 = new ys6((byte) 19);
                wceVar2.R0(objO3);
            }
            Function1 function12 = (Function1) objO3;
            boolean zJ = ((i3 & 1879048192) == 536870912) | ((i2 & 7168) == 2048) | ((i2 & SyslogConstants.LOG_ALERT) == 32) | ((i2 & 896) == 256) | ((i2 & 57344) == 16384) | ((i2 & 458752) == 131072) | ((i2 & 3670016) == 1048576) | ((i2 & 29360128) == 8388608) | ((i2 & 234881024) == 67108864) | ((i2 & 1879048192) == 536870912) | ((i3 & 14) == 4) | ((i3 & SyslogConstants.LOG_ALERT) == 32) | ((i3 & 896) == 256) | ((i3 & 57344) == 16384 || wceVar2.j(uadVar)) | ((i3 & 458752) == 131072) | ((i3 & 3670016) == 1048576) | ((i4 & 14) == 4 || wceVar2.j(ejoVar)) | ((i4 & SyslogConstants.LOG_ALERT) == 32) | ((i4 & 896) == 256) | ((i4 & 7168) == 2048) | ((i4 & 57344) == 16384) | ((i3 & 29360128) == 8388608) | ((i3 & 234881024) == 67108864) | ((i4 & 458752) == 131072) | ((i4 & 3670016) == 1048576) | ((i4 & 29360128) == 8388608) | ((i4 & 234881024) == 67108864) | ((i4 & 1879048192) == 536870912) | ((i5 & 14) == 4) | ((i5 & 896) == 256) | ((i5 & 7168) == 2048) | ((i5 & 57344) == 16384) | ((i5 & 29360128) == 8388608) | ((i5 & 234881024) == 67108864 || wceVar2.j(e2vVar)) | ((i5 & 1879048192) == 536870912 || wceVar2.j(o6vVar)) | ((i6 & 14) == 4) | ((i6 & 896) == 256) | ((i6 & 7168) == 2048) | wceVar2.j(zd8Var) | ((i5 & 458752) == 131072);
            Object objO4 = wceVar2.o0();
            if (zJ || objO4 == pk5Var) {
                Function1 function13 = new Function1() { // from class: gg7
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        vnl vnlVar = (vnl) obj;
                        vnlVar.getClass();
                        final w5x w5xVar13 = w5xVar;
                        final rj7 rj7Var2 = rj7Var;
                        final ii7 ii7Var2 = ii7Var;
                        final w5x w5xVar14 = w5xVar2;
                        final w5x w5xVar15 = w5xVar3;
                        final w5x w5xVar16 = w5xVar4;
                        final w5x w5xVar17 = w5xVar5;
                        final w5x w5xVar18 = w5xVar6;
                        final w5x w5xVar19 = w5xVar7;
                        final w5x w5xVar20 = w5xVar8;
                        final foq foqVar2 = foqVar;
                        final du20 du20Var2 = du20Var;
                        final lf7 lf7Var2 = lf7Var;
                        final uad uadVar2 = uadVar;
                        final br7 br7Var2 = br7Var;
                        final w5x w5xVar21 = w5xVar9;
                        final ejo ejoVar2 = ejoVar;
                        final yho yhoVar2 = yhoVar;
                        final Function1 function14 = function1;
                        final w5x w5xVar22 = w5xVar12;
                        final Function0 function15 = function0;
                        final w5x w5xVar23 = w5xVar10;
                        final boolean z7 = z;
                        final w5x w5xVar24 = w5xVar11;
                        final boolean z8 = z2;
                        final boolean z9 = z3;
                        final boolean z10 = z4;
                        final vh7 vh7Var2 = vh7Var;
                        final wf7 wf7Var2 = wf7Var;
                        final oh7 oh7Var2 = oh7Var;
                        final Function0 function16 = function2;
                        final Function0 function17 = function3;
                        final Function0 function18 = function4;
                        final boolean z11 = z5;
                        final e2v e2vVar2 = e2vVar;
                        final o6v o6vVar2 = o6vVar;
                        final Function0 function19 = function7;
                        final Function1 function20 = function8;
                        final xq1 xq1Var2 = xq1Var;
                        final boolean z12 = z6;
                        gh5 gh5Var = new gh5(true, -809778559, new a4e() { // from class: ig7
                            @Override // defpackage.a4e
                            public final Object invoke(Object obj2, Object obj3, Object obj4, Object obj5) {
                                sh5.v((Integer) obj5, (ic1) obj2, (nml) obj3);
                                int i7 = uad.t;
                                r6v r6vVar = o6v.m;
                                sm30.d(w5xVar13, rj7Var2, ii7Var2, w5xVar14, w5xVar15, w5xVar16, w5xVar17, w5xVar18, w5xVar19, w5xVar20, foqVar2, du20Var2, lf7Var2, uadVar2, br7Var2, w5xVar21, ejoVar2, yhoVar2, function14, w5xVar22, function15, w5xVar23, z7, w5xVar24, z8, z9, z10, vh7Var2, wf7Var2, oh7Var2, function16, function17, function18, z11, e2vVar2, o6vVar2, function19, function20, xq1Var2, z12, (rk5) obj4, 0);
                                return Unit.a;
                            }
                        });
                        aaa aaaVar = aaa.b;
                        aaaVar.getClass();
                        y9a y9aVar = y9a.b;
                        uos uosVar = tos.a;
                        uq50.s(vnlVar, uosVar.b(nf7.class), aaaVar, y9aVar, null, null, null, null, gh5Var);
                        uq50.s(vnlVar, uosVar.b(of7.class), aaaVar, y9aVar, null, null, null, null, new gh5(true, -1090458326, new fv1(foqVar2, zd8Var, function5, function6)));
                        return Unit.a;
                    }
                };
                wceVar = wceVar2;
                wceVar.R0(function13);
                objO4 = function13;
            } else {
                wceVar = wceVar2;
            }
            p45.h(dolVar, nf7Var, o7lVarD, null, null, function9, function10, function11, function12, (Function1) objO4, wceVar, (i2 & 14) | 920125872, 1080);
        } else {
            wceVar = wceVar2;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new Function2(w5xVar, rj7Var, ii7Var, w5xVar2, w5xVar3, w5xVar4, w5xVar5, w5xVar6, w5xVar7, w5xVar8, foqVar, du20Var, lf7Var, uadVar, br7Var, w5xVar9, w5xVar10, z, w5xVar11, ejoVar, yhoVar, function1, w5xVar12, function0, z2, z3, z4, vh7Var, wf7Var, oh7Var, zd8Var, function2, function3, function4, function5, function6, z5, e2vVar, o6vVar, function7, function8, xq1Var, z6, i) { // from class: hg7
                public final /* synthetic */ boolean A;
                public final /* synthetic */ boolean B;
                public final /* synthetic */ boolean C;
                public final /* synthetic */ vh7 D;
                public final /* synthetic */ wf7 E;
                public final /* synthetic */ oh7 F;
                public final /* synthetic */ zd8 G;
                public final /* synthetic */ Function0 H;
                public final /* synthetic */ Function0 I;
                public final /* synthetic */ Function0 J;
                public final /* synthetic */ Function0 K;
                public final /* synthetic */ Function1 L;
                public final /* synthetic */ boolean M;
                public final /* synthetic */ e2v N;
                public final /* synthetic */ o6v O;
                public final /* synthetic */ Function0 P;
                public final /* synthetic */ Function1 Q;
                public final /* synthetic */ xq1 R;
                public final /* synthetic */ boolean S;
                public final /* synthetic */ w5x c;
                public final /* synthetic */ rj7 d;
                public final /* synthetic */ ii7 e;
                public final /* synthetic */ w5x f;
                public final /* synthetic */ w5x g;
                public final /* synthetic */ w5x h;
                public final /* synthetic */ w5x i;
                public final /* synthetic */ w5x j;
                public final /* synthetic */ w5x k;
                public final /* synthetic */ w5x l;
                public final /* synthetic */ foq m;
                public final /* synthetic */ du20 n;
                public final /* synthetic */ lf7 o;
                public final /* synthetic */ uad p;
                public final /* synthetic */ br7 q;
                public final /* synthetic */ w5x r;
                public final /* synthetic */ w5x s;
                public final /* synthetic */ boolean t;
                public final /* synthetic */ w5x u;
                public final /* synthetic */ ejo v;
                public final /* synthetic */ yho w;
                public final /* synthetic */ Function1 x;
                public final /* synthetic */ w5x y;
                public final /* synthetic */ Function0 z;

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iI0 = p45.i0(1);
                    e250.f(this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.p, this.q, this.r, this.s, this.t, this.u, this.v, this.w, this.x, this.y, this.z, this.A, this.B, this.C, this.D, this.E, this.F, this.G, this.H, this.I, this.J, this.K, this.L, this.M, this.N, this.O, this.P, this.Q, this.R, this.S, (rk5) obj, iI0);
                    return Unit.a;
                }
            };
        }
    }

    public static final void g(tfg tfgVar, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-409054414);
        byte b2 = 2;
        int i2 = (wceVar.h(tfgVar) ? 4 : 2) | i;
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            boolean z = (i2 & 14) == 4;
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            Object obj = objO0;
            if (z || objO0 == pk5Var) {
                ArrayList arrayList = new ArrayList(jz4.q(10, tfgVar));
                Iterator<E> it = tfgVar.iterator();
                while (it.hasNext()) {
                    arrayList.add(s7j.P(tsi.R((vie) it.next())));
                }
                wceVar.R0(arrayList);
                obj = arrayList;
            }
            List list = (List) obj;
            Object objO1 = wceVar.o0();
            if (objO1 == pk5Var) {
                objO1 = jg3.f(d6e.t("COMPOSE_SOURCE_ID_geojson", '_'), wceVar);
            }
            String str = (String) objO1;
            boolean zH = wceVar.h(null);
            Object objO2 = wceVar.o0();
            if (zH || objO2 == pk5Var) {
                objO2 = new xje(str);
                Unit unit = Unit.a;
                wceVar.R0(objO2);
            }
            xje xjeVar = (xje) objO2;
            xjeVar.j(new lje(gfj.m0(list)));
            uex uexVarR = wgj.R("debug_trail_pin_target", R.drawable.icon_map_debug_pin_target, null, null, null, null, wceVar, 6, 124);
            String id = fsh.TrailPinTarget.getId();
            wceVar.G0(830656548);
            wceVar.G0(-492369756);
            Object objO3 = wceVar.o0();
            if (objO3 == pk5Var) {
                objO3 = new cyx();
                wceVar.R0(objO3);
            }
            wceVar.w(false);
            cyx cyxVar = (cyx) objO3;
            ((nqw) cyxVar.e).setValue(new peg(uexVarR));
            cyxVar.b(t7g.d);
            ((nqw) cyxVar.b).setValue(new lg3(true));
            ((nqw) cyxVar.d).setValue(new lg3(true));
            Unit unit2 = Unit.a;
            e9j.z(xjeVar, id, cyxVar, wceVar, 8);
            wceVar.w(false);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new wu1(tfgVar, i, b2);
        }
    }

    public static final void h(Pair pair, rk5 rk5Var, int i) {
        pair.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1191377686);
        int i2 = i | (wceVar.j(pair) ? 4 : 2);
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            l7l l7lVar = l7l.b;
            o7l o7lVarE = phw.e(l7lVar, 1.0f);
            ja3 ja3Var = jy9.m;
            h42 h42Var = al6.b;
            idu iduVarA = hdu.a(h42Var, ja3Var, wceVar, 48);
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
            o7l o7lVarR = phw.r(l7lVar, 130.0f);
            idu iduVarA2 = hdu.a(h42Var, ja3Var, wceVar, 48);
            int iHashCode2 = Long.hashCode(wceVar.T);
            q2q q2qVarP2 = wceVar.p();
            o7l o7lVarF2 = e78.F(wceVar, o7lVarR);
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
            vlf vlfVar = vlf.u;
            Object obj = pair.b;
            Object obj2 = pair.c;
            vlfVar.J(dpy.f((CharSequence) obj), null, null, null, null, 0, 0, null, null, null, wceVar, 0, 1022);
            e78.d(wceVar, phw.r(l7lVar, 4.0f));
            we9 we9Var = (we9) obj2;
            String str = NumberFormat.getNumberInstance().format(Integer.valueOf(we9Var.a));
            str.getClass();
            vlfVar.I(new apy(d6e.B("(", str, ")")), null, null, null, uiy.Size100, 0, 1, null, null, null, wceVar, 1597440, 0, 942);
            wceVar.w(true);
            e78.d(wceVar, phw.r(l7lVar, 4.0f));
            o7l o7lVarG = phw.g(new uvh(1.0f, true), y29.C);
            float f2 = y29.k;
            o7l o7lVarI = hzg.i(o7lVarG, pwt.b(f2));
            mx8 mx8Var = zfx.a;
            long jD = py8.d.d(wceVar);
            ejs ejsVar = bb20.k;
            o7l o7lVarN = yg8.n(o7lVarI, jD, ejsVar);
            mok mokVarC = rj3.c(jy9.c, false);
            int iHashCode3 = Long.hashCode(wceVar.T);
            q2q q2qVarP3 = wceVar.p();
            o7l o7lVarF3 = e78.F(wceVar, o7lVarN);
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, mokVarC, wa1Var);
            h7z.f(wceVar, q2qVarP3, wa1Var2);
            u.A(iHashCode3, wceVar, wa1Var3, wceVar, qa0Var);
            h7z.f(wceVar, o7lVarF3, wa1Var4);
            rj3.a(yg8.n(hzg.i(phw.e(phw.c(l7lVar, 1.0f), (float) we9Var.b), pwt.b(f2)), l29.d.d(wceVar), ejsVar), wceVar, 0);
            wceVar.w(true);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new r07(pair, i, (byte) 6);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v9 */
    /* JADX WARN: Type inference failed for: r11v5 */
    /* JADX WARN: Type inference failed for: r11v6, types: [boolean] */
    /* JADX WARN: Type inference failed for: r11v7 */
    /* JADX WARN: Type inference failed for: r2v23 */
    /* JADX WARN: Type inference failed for: r3v13 */
    /* JADX WARN: Type inference failed for: r3v14, types: [boolean, byte, int] */
    /* JADX WARN: Type inference failed for: r3v16 */
    /* JADX WARN: Type inference failed for: r8v20, types: [rk5, wce] */
    /* JADX WARN: Type inference failed for: r8v25 */
    /* JADX WARN: Type inference failed for: r8v26 */
    /* JADX WARN: Type inference failed for: r8v3, types: [wce] */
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
    public static final void i(final dk2 dk2Var, final Function1 function1, rk5 rk5Var, final int i) {
        int i2;
        final byte b2;
        ?? r8;
        f6s f6sVarE;
        Function2 function2;
        final ?? r3;
        Object obj;
        ?? r11;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(769543969);
        if ((i & 6) == 0) {
            i2 = (wceVar.h(dk2Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar.j(function1) ? 32 : 16;
        }
        byte b3 = 0;
        if (wceVar.t0(i2 & 1, (i2 & 19) != 18)) {
            String str = dk2Var.c;
            boolean z = dk2Var.b;
            Object[] objArr = {str};
            int i3 = i2 & 14;
            boolean z2 = i3 == 4;
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            Object obj2 = objO0;
            if (z2 || objO0 == pk5Var) {
                r3a r3aVar = new r3a(dk2Var, b3);
                wceVar.R0(r3aVar);
                obj2 = r3aVar;
            }
            uhl uhlVar = (uhl) al6.M0(objArr, (Function0) obj2, wceVar, 0);
            Object objO1 = wceVar.o0();
            Object obj3 = objO1;
            if (objO1 == pk5Var) {
                kqw kqwVarD = androidx.compose.runtime.b.d(Boolean.FALSE, vlf.t);
                wceVar.R0(kqwVarD);
                obj3 = kqwVarD;
            }
            uhl uhlVar2 = (uhl) obj3;
            cpy cpyVar = dk2Var.d;
            Continuation continuation = null;
            if (((Boolean) uhlVar2.getValue()).booleanValue()) {
                cpyVar = null;
            }
            boolean z3 = cpyVar == null && !z;
            boolean zH = ((i2 & SyslogConstants.LOG_ALERT) == 32) | wceVar.h(uhlVar);
            Object objO2 = wceVar.o0();
            Object obj4 = objO2;
            if (zH || objO2 == pk5Var) {
                s3a s3aVar = new s3a(function1, uhlVar2, uhlVar, b3);
                wceVar.R0(s3aVar);
                obj4 = s3aVar;
            }
            Function0 function0 = (Function0) obj4;
            Object objO3 = wceVar.o0();
            Object obj5 = objO3;
            if (objO3 == pk5Var) {
                vmd vmdVar = new vmd();
                wceVar.R0(vmdVar);
                obj5 = vmdVar;
            }
            vmd vmdVar2 = (vmd) obj5;
            String strD0 = uq50.d0(wceVar, R.string.auth_email_header);
            String strD1 = uq50.d0(wceVar, R.string.auth_enter_email_a11y_action);
            vlf vlfVar = vlf.v;
            zfx.b.getClass();
            o7l o7lVarJ0 = ut3.J0(l7l.b, 0.0f, 0.0f, 0.0f, y29.E, 7);
            boolean zH2 = wceVar.h(strD0) | wceVar.h(strD1);
            Object objO4 = wceVar.o0();
            byte b4 = 6;
            Object obj6 = objO4;
            if (zH2 || objO4 == pk5Var) {
                gd8 gd8Var = new gd8(strD0, strD1, vmdVar2, b4);
                wceVar.R0(gd8Var);
                obj6 = gd8Var;
            }
            o7l o7lVarT = e78.T(p45.H(yhv.c(o7lVarJ0, true, (Function1) obj6), vmdVar2), "email_input");
            String str2 = (String) uhlVar.getValue();
            bpy bpyVar = new bpy(R.string.auth_email_input_label);
            boolean z4 = z3;
            boolean z5 = !z;
            mxt mxtVar = cpyVar != null ? new mxt(cpyVar, cpyVar, 4) : null;
            fih fihVar = new fih(0, 6, 6, 115);
            boolean zH3 = wceVar.h(function0);
            Object objO5 = wceVar.o0();
            Object obj7 = objO5;
            if (zH3 || objO5 == pk5Var) {
                qk qkVar = new qk(function0, (byte) 14);
                wceVar.R0(qkVar);
                obj7 = qkVar;
            }
            dih dihVar = new dih(null, null, (Function1) obj7, null, 59);
            List listJ = iz4.j(gw2.Username, gw2.EmailAddress);
            boolean zH4 = wceVar.h(uhlVar);
            Object objO6 = wceVar.o0();
            if (zH4 || objO6 == pk5Var) {
                r3 = 0;
                t3a t3aVar = new t3a(uhlVar, uhlVar2, false ? 1 : 0);
                wceVar.R0(t3aVar);
                obj = t3aVar;
            } else {
                r3 = 0;
                obj = objO6;
            }
            vlfVar.M(o7lVarT, str2, bpyVar, mxtVar, null, null, z5, null, fihVar, dihVar, null, (Function1) obj, listJ, null, wceVar, 0, 384, 9392);
            ?? r9 = wceVar;
            d(r3, r9, function0, z, z4);
            AccessibilityManager accessibilityManager = (AccessibilityManager) ((Context) r9.n(AndroidCompositionLocals_androidKt.b)).getSystemService(AccessibilityManager.class);
            trw trwVar = (trw) r9.n(lm5.q);
            if (accessibilityManager == null || !accessibilityManager.isTouchExplorationEnabled()) {
                r9.F0(-1048159529);
                Boolean boolValueOf = Boolean.valueOf(z);
                int i4 = (i3 == 4 ? 1 : r3) | (r9.h(trwVar) ? 1 : 0);
                Object objO7 = r9.o0();
                if (i4 != 0 || objO7 == pk5Var) {
                    r11 = r3 == true ? 1 : 0;
                    b2 = 1;
                    w3a w3aVar = new w3a(dk2Var, vmdVar2, trwVar, continuation, (byte) 0);
                    r9.R0(w3aVar);
                    objO7 = w3aVar;
                } else {
                    r11 = r3;
                    b2 = 1;
                }
                isg.k(r9, boolValueOf, (Function2) objO7);
                r9.w(r11);
                r8 = r9;
            } else {
                r9.F0(-1048246763);
                r9.w(r3);
                f6sVarE = r9.E();
                if (f6sVarE == null) {
                    return;
                } else {
                    function2 = new Function2() { // from class: u3a
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj8, Object obj9) {
                            byte b5 = r3;
                            rk5 rk5Var2 = (rk5) obj8;
                            ((Integer) obj9).intValue();
                            switch (b5) {
                                case 0:
                                    e250.i(dk2Var, function1, rk5Var2, p45.i0(i | 1));
                                    break;
                                default:
                                    e250.i(dk2Var, function1, rk5Var2, p45.i0(i | 1));
                                    break;
                            }
                            return Unit.a;
                        }
                    };
                }
            }
            f6sVarE.d = function2;
        }
        wce wceVar2 = wceVar;
        b2 = 1;
        wceVar2.w0();
        r8 = wceVar2;
        f6sVarE = r8.E();
        if (f6sVarE != null) {
            function2 = new Function2() { // from class: u3a
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj8, Object obj9) {
                    byte b5 = b2;
                    rk5 rk5Var2 = (rk5) obj8;
                    ((Integer) obj9).intValue();
                    switch (b5) {
                        case 0:
                            e250.i(dk2Var, function1, rk5Var2, p45.i0(i | 1));
                            break;
                        default:
                            e250.i(dk2Var, function1, rk5Var2, p45.i0(i | 1));
                            break;
                    }
                    return Unit.a;
                }
            };
            f6sVarE.d = function2;
        }
    }

    public static final void j(int i, dk2 dk2Var, rk5 rk5Var, o7l o7lVar, Function1 function1) {
        dk2Var.getClass();
        function1.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-117083935);
        int i2 = (wceVar.h(dk2Var) ? 4 : 2) | i | (wceVar.j(function1) ? 32 : 16) | (wceVar.h(o7lVar) ? 256 : 128);
        if (wceVar.t0(i2 & 1, (i2 & 147) != 146)) {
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
            i(dk2Var, function1, wceVar, i2 & 126);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new q3a(dk2Var, function1, o7lVar, i);
        }
    }

    public static final void k(r3c r3cVar, acb acbVar, Function2 function2, Function0 function0, rk5 rk5Var, int i) {
        int i2;
        r3cVar.getClass();
        svb svbVar = r3cVar.n;
        function2.getClass();
        function0.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(831637619);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? wceVar.h(r3cVar) : wceVar.j(r3cVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar.j(acbVar) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= wceVar.j(function2) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= wceVar.j(function0) ? 2048 : 1024;
        }
        if (!wceVar.t0(i2 & 1, (i2 & 1171) != 1170)) {
            wceVar.w0();
        } else if (svbVar.d()) {
            wceVar.F0(1945233564);
            boolean z = ((i2 & SyslogConstants.LOG_ALERT) == 32) | ((i2 & 896) == 256);
            Object objO0 = wceVar.o0();
            if (z || objO0 == qk5.a) {
                objO0 = new b6a((Object) acbVar, (Object) function2, (byte) 7);
                wceVar.R0(objO0);
            }
            u84.j((i2 >> 3) & 896, wceVar, function0, (Function1) objO0, svbVar.f());
            wceVar.w(false);
        } else {
            wceVar.F0(1945590095);
            wceVar.w(false);
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ee((Object) r3cVar, (Object) acbVar, (Object) function2, (b4e) function0, i, (byte) 17);
        }
    }

    public static final void l(int i, rk5 rk5Var, o7l o7lVar, boolean z) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-261918444);
        int i2 = (wceVar.i(z) ? 4 : 2) | i | (wceVar.h(o7lVar) ? 32 : 16);
        if (wceVar.t0(i2 & 1, (i2 & 19) != 18)) {
            ofj ofjVar = ofj.p;
            o7l o7lVarT = phw.t(o7lVar, 44.0f, 0.0f, 2);
            w8g w8gVar = new w8g(R.drawable.ic_denali_check_sm);
            mx8 mx8Var = zfx.a;
            ofjVar.o(w8gVar, null, o7lVarT, null, z ? l29.d : o29.d, wceVar, 48, 8);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new e51(z, o7lVar, i);
        }
    }

    public static final void m(List list, onx onxVar, List list2, rk5 rk5Var, int i) {
        list.getClass();
        onxVar.getClass();
        list2.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1493713962);
        int i2 = i | (wceVar.h(list) ? 4 : 2) | (wceVar.h(onxVar) ? 32 : 16) | (wceVar.h(list2) ? 256 : 128);
        if (wceVar.t0(i2 & 1, (i2 & 147) != 146)) {
            long jM = eg4.M(onxVar, list2, wceVar);
            czg czgVar = czg.Min;
            l7l l7lVar = l7l.b;
            o7l o7lVarU0 = ut3.u0(l7lVar, czgVar);
            mok mokVarC = rj3.c(jy9.c, false);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarU0);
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
            boolean zG = wceVar.g(jM);
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (zG || objO0 == pk5Var) {
                objO0 = new jc8(jM, HttpConstants.CR);
                wceVar.R0(objO0);
            }
            egj.F(onxVar, hzg.i(phw.c(ln1.o0(l7lVar, (Function1) objO0), 1.0f), pwt.d(0.0f, 0.0f, 4.0f, 4.0f, 3)), 0.0f, wceVar, (i2 & SyslogConstants.LOG_ALERT) | 6);
            Object objO1 = wceVar.o0();
            if (objO1 == pk5Var) {
                objO1 = new rjb((byte) 21);
                wceVar.R0(objO1);
            }
            o7l o7lVarC = yhv.c(l7lVar, false, (Function1) objO1);
            x05 x05VarA = v05.a(al6.d, jy9.o, wceVar, 0);
            int iHashCode2 = Long.hashCode(wceVar.T);
            q2q q2qVarP2 = wceVar.p();
            o7l o7lVarF2 = e78.F(wceVar, o7lVarC);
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
            wceVar.F0(-692005024);
            Iterator it = list.iterator();
            while (it.hasNext()) {
                n((agc) it.next(), onxVar, list2, wceVar, i2 & 1008);
            }
            jwo.r(wceVar, false, true, true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new x87(list, onxVar, list2, i, (byte) 29);
        }
    }

    public static final void n(agc agcVar, onx onxVar, List list, rk5 rk5Var, int i) {
        boolean z;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(692493661);
        int i2 = i | (wceVar.h(agcVar) ? 4 : 2) | (wceVar.h(onxVar) ? 32 : 16) | (wceVar.h(list) ? 256 : 128);
        if (wceVar.t0(i2 & 1, (i2 & 147) != 146)) {
            l7l l7lVar = l7l.b;
            o7l o7lVarG = phw.g(phw.e(l7lVar, 1.0f), 1.0f);
            mx8 mx8Var = zfx.a;
            rj3.a(yg8.n(o7lVarG, hz8.d.d(wceVar), bb20.k), wceVar, 0);
            o7l o7lVarB = phw.b(phw.e(l7lVar, 1.0f), 0.0f, 40.0f, 1);
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (objO0 == pk5Var) {
                objO0 = new rjb((byte) 22);
                wceVar.R0(objO0);
            }
            o7l o7lVarC = yhv.c(o7lVarB, true, (Function1) objO0);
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
            vlf.u.I(agcVar.a, ut3.H0(new uvh(1.0f, true), 0.0f, 8.0f, 1), null, l29.d, uiy.Size100, 0, 0, null, null, null, wceVar, 24576, 0, 996);
            wceVar.F0(1515036718);
            wceVar.F0(1515038041);
            Iterator it = list.iterator();
            while (it.hasNext()) {
                onx onxVar2 = (onx) it.next();
                if (Intrinsics.f(onxVar2, jnx.INSTANCE)) {
                    z = agcVar.b;
                } else if (Intrinsics.f(onxVar2, mnx.INSTANCE)) {
                    z = agcVar.c;
                } else {
                    if (!Intrinsics.f(onxVar2, lnx.INSTANCE)) {
                        k530.a();
                        return;
                    }
                    z = true;
                }
                if (z) {
                    wceVar.F0(1275908939);
                    boolean zF = Intrinsics.f(onxVar, onxVar2);
                    boolean zJ = wceVar.j(onxVar2);
                    Object objO1 = wceVar.o0();
                    if (zJ || objO1 == pk5Var) {
                        objO1 = new oq9((Object) onxVar2, (byte) 23);
                        wceVar.R0(objO1);
                    }
                    l(0, wceVar, yhv.c(l7lVar, false, (Function1) objO1), zF);
                    wceVar.w(false);
                } else {
                    wceVar.F0(1276198851);
                    e78.d(wceVar, phw.t(l7lVar, 44.0f, 0.0f, 2));
                    wceVar.w(false);
                }
            }
            jwo.r(wceVar, false, false, true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new zfc(agcVar, onxVar, list, i, (byte) 0);
        }
    }

    public static final void o(xtd xtdVar, p8v p8vVar, osd osdVar, Function0 function0, Function0 function1, Function1 function2, Function0 function3, Function0 function4, o7l o7lVar, rk5 rk5Var, int i) {
        o7l o7lVar2;
        boolean z;
        xtdVar.getClass();
        p8vVar.getClass();
        osdVar.getClass();
        function0.getClass();
        function1.getClass();
        function2.getClass();
        function3.getClass();
        function4.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1801135212);
        int i2 = i | (wceVar.h(xtdVar) ? 4 : 2) | (wceVar.h(p8vVar) ? 32 : 16) | (wceVar.h(osdVar) ? 256 : 128) | (wceVar.j(function0) ? 2048 : 1024) | (wceVar.j(function1) ? 16384 : 8192) | (wceVar.j(function2) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM) | (wceVar.j(function3) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288) | (wceVar.j(function4) ? 8388608 : 4194304) | 100663296;
        if (wceVar.t0(i2 & 1, (38347923 & i2) != 38347922)) {
            final e1i e1iVarA = h1i.a(0, 0, wceVar, 3);
            final wtd wtdVar = xtdVar.a;
            pur purVarE0 = mcj.e0(wceVar);
            boolean zH = wceVar.h(purVarE0);
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (zH || objO0 == pk5Var) {
                objO0 = mcj.E(purVarE0);
                wceVar.R0(objO0);
            }
            nvm nvmVar = (nvm) objO0;
            boolean zH2 = wceVar.h(e1iVarA) | wceVar.h(wtdVar);
            Object objO1 = wceVar.o0();
            if (zH2 || objO1 == pk5Var) {
                final byte b2 = 0;
                objO1 = pqw.b(new Function0() { // from class: lsd
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        byte b3 = b2;
                        boolean z2 = false;
                        e1i e1iVar = e1iVarA;
                        wtd wtdVar2 = wtdVar;
                        switch (b3) {
                            case 0:
                                if ((wtdVar2 instanceof ttd) && (e1iVar.e.d() > 0 || e1iVar.e.e() > 0)) {
                                    z2 = true;
                                }
                                return Boolean.valueOf(z2);
                            default:
                                if ((wtdVar2 instanceof ttd) && e1iVar.e.d() == 0 && e1iVar.e.e() == 0) {
                                    z2 = true;
                                }
                                return Boolean.valueOf(z2);
                        }
                    }
                });
                wceVar.R0(objO1);
            }
            w5x w5xVar = (w5x) objO1;
            boolean zJ = wceVar.j(wtdVar) | wceVar.h(purVarE0);
            Object objO2 = wceVar.o0();
            Continuation continuation = null;
            if (zJ || objO2 == pk5Var) {
                objO2 = new hkd(wtdVar, purVarE0, continuation, (byte) 2);
                wceVar.R0(objO2);
            }
            isg.k(wceVar, wtdVar, (Function2) objO2);
            boolean zH3 = wceVar.h(e1iVarA) | wceVar.h(wtdVar);
            Object objO3 = wceVar.o0();
            if (zH3 || objO3 == pk5Var) {
                final byte b3 = 1;
                objO3 = pqw.b(new Function0() { // from class: lsd
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        byte b4 = b3;
                        boolean z2 = false;
                        e1i e1iVar = e1iVarA;
                        wtd wtdVar2 = wtdVar;
                        switch (b4) {
                            case 0:
                                if ((wtdVar2 instanceof ttd) && (e1iVar.e.d() > 0 || e1iVar.e.e() > 0)) {
                                    z2 = true;
                                }
                                return Boolean.valueOf(z2);
                            default:
                                if ((wtdVar2 instanceof ttd) && e1iVar.e.d() == 0 && e1iVar.e.e() == 0) {
                                    z2 = true;
                                }
                                return Boolean.valueOf(z2);
                        }
                    }
                });
                wceVar.R0(objO3);
            }
            mcj.p(purVarE0, ((Boolean) ((w5x) objO3).getValue()).booleanValue(), e1iVarA.j.b(), wceVar, 0);
            l7l l7lVar = l7l.b;
            o7l o7lVarD = phw.d(l7lVar, 1.0f);
            mok mokVarC = rj3.c(jy9.c, false);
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
            o7l o7lVarX = p45.X(ut3.J0(o41.Y(phw.d(l7lVar, 1.0f)), 0.0f, y29.E, 0.0f, 0.0f, 13), nvmVar, null);
            x05 x05VarA = v05.a(al6.d, jy9.o, wceVar, 0);
            int iHashCode2 = Long.hashCode(wceVar.T);
            q2q q2qVarP2 = wceVar.p();
            o7l o7lVarF2 = e78.F(wceVar, o7lVarX);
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
            int i3 = i2 >> 9;
            yrd.a(xtdVar.b, function1, ((Boolean) w5xVar.getValue()).booleanValue(), mcj.d0(purVarE0), wceVar, i3 & SyslogConstants.LOG_ALERT);
            boolean zEquals = wtdVar.equals(vtd.a);
            y05 y05Var = y05.a;
            if (zEquals) {
                wceVar.F0(1152974371);
                eg4.j(y05Var.b(1.0f, l7lVar, true), wceVar, 0);
                wceVar.w(false);
                z = true;
            } else if (wtdVar instanceof ttd) {
                wceVar.F0(1152979462);
                int i4 = i2 << 3;
                int i5 = i2 >> 3;
                z = true;
                sm30.i((ttd) wtdVar, e1iVarA, p8vVar, osdVar, function2, function3, y05Var.b(1.0f, l7lVar, true), wceVar, (i4 & 7168) | (i4 & 896) | 8 | (57344 & i5) | (i5 & 458752));
                wceVar = wceVar;
                wceVar.w(false);
            } else {
                z = true;
                if (!wtdVar.equals(utd.a)) {
                    throw yjx.p(wceVar, 1152972847, false);
                }
                wceVar.F0(1152994130);
                uf30.k(i3 & 14, wceVar, y05Var.b(1.0f, l7lVar, true), function0);
                wceVar.w(false);
            }
            wceVar.w(z);
            hj30.n((i2 >> 18) & SyslogConstants.LOG_ALERT, wceVar, fk3.a.a(l7lVar, jy9.j), function4, xtdVar.c);
            wceVar.w(z);
            o7lVar2 = l7lVar;
        } else {
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new rq(xtdVar, p8vVar, osdVar, function0, function1, function2, function3, function4, o7lVar2, i);
        }
    }

    public static final void p(ncf ncfVar, boolean z, c6x c6xVar, mbf mbfVar, nbf nbfVar, mbf mbfVar2, o7l o7lVar, rk5 rk5Var, int i) {
        nbf nbfVar2;
        o7l o7lVar2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1268854867);
        int i2 = (wceVar.j(ncfVar) ? 4 : 2) | i;
        if ((i & 48) == 0) {
            i2 |= wceVar.i(z) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= (i & 512) == 0 ? wceVar.h(c6xVar) : wceVar.j(c6xVar) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= wceVar.j(mbfVar) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            nbfVar2 = nbfVar;
            i2 |= wceVar.j(nbfVar2) ? 16384 : 8192;
        } else {
            nbfVar2 = nbfVar;
        }
        if ((196608 & i) == 0) {
            i2 |= wceVar.j(mbfVar2) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
        }
        int i3 = i2 | 1572864;
        if (wceVar.t0(i3 & 1, (599187 & i3) != 599186)) {
            uhl uhlVarD0 = ut3.d0(c6xVar, wceVar, (i3 >> 6) & 14);
            idu iduVarA = hdu.a(al6.b, jy9.l, wceVar, 0);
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
            h7z.f(wceVar, iduVarA, ik5.g);
            h7z.f(wceVar, q2qVarP, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF, ik5.d);
            jy9 jy9Var = jy9.r;
            o7l o7lVarT = e78.T(l7lVar, "GuideTrailsSection.TrailDetailsButton");
            bpy bpyVar = new bpy(R.string.guide_trail_details_button_text);
            boolean zJ = ((i3 & 7168) == 2048) | wceVar.j(ncfVar);
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (zJ || objO0 == pk5Var) {
                objO0 = new y2e((Object) mbfVar, (Object) ncfVar, (byte) 7);
                wceVar.R0(objO0);
            }
            jy9Var.E(bpyVar, null, (Function0) objO0, o7lVarT, null, false, false, null, null, 0, 0, wceVar, 3120, 4080);
            wceVar = wceVar;
            e78.d(wceVar, phw.r(l7lVar, 8.0f));
            pm9 pm9Var = (pm9) uhlVarD0.getValue();
            mx8 mx8Var = zfx.a;
            yg8.f(pm9Var, m09.d, a8g.MEDIUM, nbfVar2, l7lVar, false, wceVar, ((i3 >> 3) & 7168) | 24960, 32);
            e78.d(wceVar, phw.r(l7lVar, 8.0f));
            w8g w8gVar = new w8g(z ? R.drawable.ic_denali_heart_filled : R.drawable.ic_denali_heart);
            boolean zJ2 = wceVar.j(ncfVar) | ((i3 & 458752) == 131072);
            Object objO1 = wceVar.o0();
            if (zJ2 || objO1 == pk5Var) {
                objO1 = new y2e((Object) mbfVar2, (Object) ncfVar, (byte) 8);
                wceVar.R0(objO1);
            }
            t(null, (Function0) objO1, w8gVar, wceVar, 0);
            wceVar.w(true);
            o7lVar2 = l7lVar;
        } else {
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new sz5(ncfVar, z, c6xVar, mbfVar, nbfVar, mbfVar2, o7lVar2, i);
        }
    }

    public static final void q(scf scfVar, int i, SnapshotStateList snapshotStateList, mbf mbfVar, nbf nbfVar, mbf mbfVar2, mbf mbfVar3, nbf nbfVar2, boolean z, uxd uxdVar, o7l o7lVar, rk5 rk5Var, int i2) {
        o7l o7lVar2;
        snapshotStateList.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1919088979);
        int i3 = i2 | (wceVar.h(scfVar) ? 4 : 2) | (wceVar.f(i) ? 32 : 16) | (wceVar.h(snapshotStateList) ? 256 : 128) | (wceVar.j(mbfVar) ? 2048 : 1024) | (wceVar.j(nbfVar) ? 16384 : 8192) | (wceVar.j(mbfVar2) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM) | (wceVar.j(mbfVar3) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288) | (wceVar.j(nbfVar2) ? 8388608 : 4194304) | (wceVar.i(z) ? 67108864 : 33554432) | (wceVar.j(uxdVar) ? 536870912 : 268435456);
        if (wceVar.t0(i3 & 1, (306783379 & i3) != 306783378)) {
            b39.a(sao.z((Context) wceVar.n(AndroidCompositionLocals_androidKt.b)), false, null, szr.K(1885101065, wceVar, new mp3(i, uxdVar, mbfVar3, mbfVar, mbfVar2, nbfVar2, nbfVar, scfVar, snapshotStateList, z)), wceVar, 3120, 4);
            o7lVar2 = l7l.b;
        } else {
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new vg4(scfVar, i, snapshotStateList, mbfVar, nbfVar, mbfVar2, mbfVar3, nbfVar2, z, uxdVar, o7lVar2, i2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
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
    public static final void r(ncf ncfVar, int i, boolean z, int i2, mbf mbfVar, nbf nbfVar, mbf mbfVar2, boolean z2, c6x c6xVar, uxd uxdVar, o7l o7lVar, rk5 rk5Var, int i3) {
        o7l o7lVar2;
        wce wceVar;
        byte b2;
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(-472048242);
        int i4 = i3 | (wceVar2.j(ncfVar) ? 4 : 2) | (wceVar2.f(i) ? 32 : 16) | (wceVar2.i(z) ? 256 : 128) | (wceVar2.f(i2) ? 2048 : 1024) | (wceVar2.j(mbfVar) ? 16384 : 8192) | (wceVar2.j(nbfVar) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM) | (wceVar2.j(mbfVar2) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288) | (wceVar2.i(z2) ? 8388608 : 4194304) | (wceVar2.h(c6xVar) ? 67108864 : 33554432) | (wceVar2.j(uxdVar) ? 536870912 : 268435456);
        if (wceVar2.t0(i4 & 1, (306783379 & i4) != 306783378)) {
            l7l l7lVar = l7l.b;
            o7l o7lVarE = phw.e(ut3.H0(l7lVar, 24.0f, 0.0f, 2), 1.0f);
            x05 x05VarA = v05.a(al6.d, jy9.o, wceVar2, 0);
            int iHashCode = Long.hashCode(wceVar2.T);
            q2q q2qVarP = wceVar2.p();
            o7l o7lVarF = e78.F(wceVar2, o7lVarE);
            jk5.j0.getClass();
            Function0 function0 = ik5.b;
            wceVar2.J0();
            if (wceVar2.S) {
                wceVar2.o(function0);
            } else {
                wceVar2.U0();
            }
            h7z.f(wceVar2, x05VarA, ik5.g);
            h7z.f(wceVar2, q2qVarP, ik5.f);
            h7z.b(wceVar2, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar2, ik5.k);
            h7z.f(wceVar2, o7lVarF, ik5.d);
            vlf vlfVar = vlf.u;
            uoy uoyVarE = dpy.e(R.string.guide_trail_order_subtext, dpy.f(String.valueOf(i)), dpy.f(String.valueOf(i2)));
            uiy uiyVar = uiy.Size100;
            mx8 mx8Var = zfx.a;
            vlfVar.I(uoyVarE, null, null, o29.d, uiyVar, 0, 0, null, null, null, wceVar2, 24576, 0, 998);
            e78.d(wceVar2, phw.g(l7lVar, 16.0f));
            vlfVar.y(new apy(ncfVar.e), null, null, null, ((Configuration) wceVar2.n(AndroidCompositionLocals_androidKt.a)).screenWidthDp < 300 ? riy.Size400 : riy.Size500, null, null, 0, 0, null, wceVar2, 0, 0, 1006);
            e78.d(wceVar2, phw.g(l7lVar, 24.0f));
            int i5 = i4 & 14;
            int i6 = i4 >> 18;
            u(ncfVar, z2, null, wceVar2, (i6 & SyslogConstants.LOG_ALERT) | i5);
            e78.d(wceVar2, phw.g(l7lVar, 32.0f));
            String str = ncfVar.c;
            long jD = l29.d.d(wceVar2);
            boolean z3 = (i4 & 1879048192) == 536870912;
            Object objO0 = wceVar2.o0();
            if (z3 || objO0 == qk5.a) {
                b2 = 1;
                objO0 = new pbf(uxdVar, b2);
                wceVar2.R0(objO0);
            } else {
                b2 = 1;
            }
            eg4.k(str, jD, (Function2) objO0, null, R.color.color_neutral_800, 0, wceVar2, 0, 40);
            e78.d(wceVar2, phw.g(l7lVar, 16.0f));
            int i7 = i4 >> 3;
            int i8 = (i6 & 896) | i5 | (i7 & SyslogConstants.LOG_ALERT) | (i7 & 7168) | (57344 & i7) | (458752 & i7);
            wce wceVar3 = wceVar2;
            p(ncfVar, z, c6xVar, mbfVar, nbfVar, mbfVar2, null, wceVar3, i8);
            wceVar3.w(b2);
            o7lVar2 = l7lVar;
            wceVar = wceVar3;
        } else {
            wceVar2.w0();
            o7lVar2 = o7lVar;
            wceVar = wceVar2;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new nl(ncfVar, i, z, i2, mbfVar, nbfVar, mbfVar2, z2, c6xVar, uxdVar, o7lVar2, i3);
        }
    }

    public static final void s(scf scfVar, SnapshotStateList snapshotStateList, mbf mbfVar, nbf nbfVar, o7l o7lVar, rk5 rk5Var, int i) {
        o7l o7lVar2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1220723207);
        int i2 = i | (wceVar.h(scfVar) ? 4 : 2) | (wceVar.h(snapshotStateList) ? 32 : 16) | (wceVar.j(mbfVar) ? 256 : 128) | (wceVar.j(nbfVar) ? 2048 : 1024) | 24576;
        if (wceVar.t0(i2 & 1, (i2 & 9363) != 9362)) {
            int i3 = ((Configuration) wceVar.n(AndroidCompositionLocals_androidKt.a)).screenWidthDp;
            float fA = gmk.a((((double) i3) / 3.0d) * 4.0d);
            l7l l7lVar = l7l.b;
            float f2 = i3;
            o7l o7lVarD = phw.j(l7lVar, fA).d(new nhw(f2, 0.0f, f2, 0.0f, 10, false));
            mok mokVarC = rj3.c(jy9.g, false);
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
            h7z.f(wceVar, mokVarC, ik5.g);
            h7z.f(wceVar, q2qVarP, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF, ik5.d);
            bx9 bx9Var = AndroidCompositionLocals_androidKt.b;
            pcg pcgVar = new pcg((Context) wceVar.n(bx9Var));
            pcgVar.c = scfVar.c.invoke(wceVar.n(bx9Var));
            rcg rcgVarA = pcgVar.a();
            o7l o7lVarM = ga20.m(phw.d(l7lVar, 1.0f), 0.0f);
            yh6 yh6Var = ofj.g;
            p45.c(rcgVarA, null, o7lVarM, null, yh6Var, wceVar, 1573296, 4024);
            b(wceVar, 6);
            o7l o7lVarJ0 = ut3.J0(l7lVar, 24.0f, 24.0f, 0.0f, 0.0f, 12);
            ka3 ka3Var = jy9.c;
            fk3 fk3Var = fk3.a;
            oo3.c(scfVar.b, snapshotStateList, scfVar.f, ga20.m(fk3Var.a(o7lVarJ0, ka3Var), 2.0f), wceVar, i2 & SyslogConstants.LOG_ALERT);
            pcg pcgVar2 = new pcg((Context) wceVar.n(bx9Var));
            pcgVar2.c = scfVar.d.invoke(wceVar.n(bx9Var));
            rcg rcgVarA2 = pcgVar2.a();
            o7l o7lVarA = fk3Var.a(hzg.i(phw.k(ut3.J0(e78.T(l7lVar, "GuideTrailsSection.StaticMapThumbnail"), 24.0f, 0.0f, 0.0f, 24.0f, 6), 64.0f), pwt.b(8.0f)), jy9.i);
            boolean z = ((i2 & 14) == 4) | ((i2 & 896) == 256);
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (z || objO0 == pk5Var) {
                objO0 = new y2e((Object) mbfVar, (Object) scfVar, (byte) 9);
                wceVar.R0(objO0);
            }
            p45.c(rcgVarA2, null, ga20.m(b.c(o7lVarA, false, null, null, (Function0) objO0, 15), 2.0f), null, yh6Var, wceVar, 1572912, 4024);
            vlf vlfVar = vlf.j;
            o7l o7lVarM2 = ga20.m(ut3.J0(fk3Var.a(l7lVar, jy9.k), 0.0f, 0.0f, 24.0f, 24.0f, 3), 2.0f);
            mx8 mx8Var = mx8.a;
            ex8 ex8Var = ex8.g;
            a8g a8gVar = a8g.SMALL;
            boolean z2 = (i2 & 7168) == 2048;
            Object objO1 = wceVar.o0();
            if (z2 || objO1 == pk5Var) {
                objO1 = new s7c(nbfVar, (byte) 18);
                wceVar.R0(objO1);
            }
            vlfVar.O(ex8Var, "Gallery", null, o7lVarM2, false, a8gVar, null, (Function0) objO1, wceVar, 197040, 80);
            wceVar = wceVar;
            wceVar.w(true);
            o7lVar2 = l7lVar;
        } else {
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new mb(scfVar, snapshotStateList, mbfVar, nbfVar, o7lVar2, i, (byte) 19);
        }
    }

    public static final void t(o7l o7lVar, Function0 function0, w8g w8gVar, rk5 rk5Var, int i) {
        o7l o7lVar2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-82146304);
        int i2 = i | 6 | (wceVar.j(function0) ? 32 : 16) | (wceVar.h(w8gVar) ? 256 : 128);
        if (wceVar.t0(i2 & 1, (i2 & 147) != 146)) {
            l7l l7lVar = l7l.b;
            vlf.j.r(w8gVar, "", null, l7lVar, true, a8g.MEDIUM, c9g.b, x7g.b, function0, wceVar, ((i2 >> 6) & 14) | 14380464 | ((i2 << 21) & 234881024), 0);
            o7lVar2 = l7lVar;
        } else {
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new zfc(o7lVar2, function0, w8gVar, i, (byte) 3);
        }
    }

    /* JADX WARN: Code duplicated, block: B:50:0x0116  */
    /* JADX WARN: Code duplicated, block: B:51:0x0118  */
    /* JADX WARN: Code duplicated, block: B:54:0x014f  */
    /* JADX WARN: Code duplicated, block: B:55:0x0152  */
    public static final void u(ncf ncfVar, boolean z, o7l o7lVar, rk5 rk5Var, int i) {
        o7l o7lVar2;
        int i2;
        int i3;
        String strD;
        ggg gggVar;
        q3l q3lVar;
        cc10 cc10Var;
        cc10 cc10Var2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1319123908);
        int i4 = (wceVar.j(ncfVar) ? 4 : 2) | i;
        if ((i & 48) == 0) {
            i4 |= wceVar.i(z) ? 32 : 16;
        }
        int i5 = i4 | 384;
        if (wceVar.t0(i5 & 1, (i5 & 147) != 146)) {
            idu iduVarA = hdu.a(al6.b, jy9.l, wceVar, 0);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7lVar2 = l7l.b;
            o7l o7lVarF = e78.F(wceVar, o7lVar2);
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
            String strD0 = uq50.d0(wceVar, R.string.difficulty_guide_card);
            String strQ = StringsKt.L(strD0, "-", false) ? c.q(strD0, "-", "-\n", false) : c.q(strD0, "‑", "-\n", false);
            String str = ncfVar.a;
            int iHashCode2 = str.hashCode();
            if (iHashCode2 != -618857213) {
                if (iHashCode2 != 3105794) {
                    int i6 = (iHashCode2 == 3195115 && str.equals("hard")) ? -1567396846 : -1567395374;
                    strD = hza.d(wceVar, i6, R.string.hard, wceVar, false);
                    D(0, wceVar, null, strQ, strD);
                    e78.d(wceVar, phw.r(o7lVar2, 24.0f));
                    E(null, wceVar, 0);
                    e78.d(wceVar, phw.r(o7lVar2, 24.0f));
                    String strD1 = uq50.d0(wceVar, R.string.stats_length);
                    gggVar = ggg.a;
                    q3lVar = q3l.a;
                    if (z) {
                        cc10Var = q3lVar;
                    } else {
                        cc10Var = gggVar;
                    }
                    bx9 bx9Var = AndroidCompositionLocals_androidKt.b;
                    Resources resources = ((Context) wceVar.n(bx9Var)).getResources();
                    resources.getClass();
                    D(0, wceVar, null, strD1, cc10Var.j(resources, ncfVar.d));
                    e78.d(wceVar, phw.r(o7lVar2, 24.0f));
                    E(null, wceVar, 0);
                    e78.d(wceVar, phw.r(o7lVar2, 24.0f));
                    String strD2 = uq50.d0(wceVar, R.string.elevation_gain_label_short);
                    if (z) {
                        cc10Var2 = q3lVar;
                    } else {
                        cc10Var2 = gggVar;
                    }
                    Resources resources2 = ((Context) wceVar.n(bx9Var)).getResources();
                    resources2.getClass();
                    D(0, wceVar, null, strD2, cc10Var2.c(resources2, ncfVar.b));
                    wceVar.w(true);
                } else if (str.equals("easy")) {
                    i2 = -1567400174;
                    i3 = R.string.easy;
                    strD = hza.d(wceVar, i2, i3, wceVar, false);
                    D(0, wceVar, null, strQ, strD);
                    e78.d(wceVar, phw.r(o7lVar2, 24.0f));
                    E(null, wceVar, 0);
                    e78.d(wceVar, phw.r(o7lVar2, 24.0f));
                    String strD3 = uq50.d0(wceVar, R.string.stats_length);
                    gggVar = ggg.a;
                    q3lVar = q3l.a;
                    if (z) {
                        cc10Var = q3lVar;
                    } else {
                        cc10Var = gggVar;
                    }
                    bx9 bx9Var2 = AndroidCompositionLocals_androidKt.b;
                    Resources resources3 = ((Context) wceVar.n(bx9Var2)).getResources();
                    resources3.getClass();
                    D(0, wceVar, null, strD3, cc10Var.j(resources3, ncfVar.d));
                    e78.d(wceVar, phw.r(o7lVar2, 24.0f));
                    E(null, wceVar, 0);
                    e78.d(wceVar, phw.r(o7lVar2, 24.0f));
                    String strD4 = uq50.d0(wceVar, R.string.elevation_gain_label_short);
                    if (z) {
                        cc10Var2 = q3lVar;
                    } else {
                        cc10Var2 = gggVar;
                    }
                    Resources resources4 = ((Context) wceVar.n(bx9Var2)).getResources();
                    resources4.getClass();
                    D(0, wceVar, null, strD4, cc10Var2.c(resources4, ncfVar.b));
                    wceVar.w(true);
                }
                strD = hza.d(wceVar, i6, R.string.hard, wceVar, false);
                D(0, wceVar, null, strQ, strD);
                e78.d(wceVar, phw.r(o7lVar2, 24.0f));
                E(null, wceVar, 0);
                e78.d(wceVar, phw.r(o7lVar2, 24.0f));
                String strD5 = uq50.d0(wceVar, R.string.stats_length);
                gggVar = ggg.a;
                q3lVar = q3l.a;
                if (z) {
                    cc10Var = q3lVar;
                } else {
                    cc10Var = gggVar;
                }
                bx9 bx9Var3 = AndroidCompositionLocals_androidKt.b;
                Resources resources5 = ((Context) wceVar.n(bx9Var3)).getResources();
                resources5.getClass();
                D(0, wceVar, null, strD5, cc10Var.j(resources5, ncfVar.d));
                e78.d(wceVar, phw.r(o7lVar2, 24.0f));
                E(null, wceVar, 0);
                e78.d(wceVar, phw.r(o7lVar2, 24.0f));
                String strD6 = uq50.d0(wceVar, R.string.elevation_gain_label_short);
                if (z) {
                    cc10Var2 = q3lVar;
                } else {
                    cc10Var2 = gggVar;
                }
                Resources resources6 = ((Context) wceVar.n(bx9Var3)).getResources();
                resources6.getClass();
                D(0, wceVar, null, strD6, cc10Var2.c(resources6, ncfVar.b));
                wceVar.w(true);
            } else {
                if (str.equals("moderate")) {
                    i2 = -1567398506;
                    i3 = R.string.moderate;
                    strD = hza.d(wceVar, i2, i3, wceVar, false);
                    D(0, wceVar, null, strQ, strD);
                    e78.d(wceVar, phw.r(o7lVar2, 24.0f));
                    E(null, wceVar, 0);
                    e78.d(wceVar, phw.r(o7lVar2, 24.0f));
                    String strD7 = uq50.d0(wceVar, R.string.stats_length);
                    gggVar = ggg.a;
                    q3lVar = q3l.a;
                    if (z) {
                        cc10Var = q3lVar;
                    } else {
                        cc10Var = gggVar;
                    }
                    bx9 bx9Var4 = AndroidCompositionLocals_androidKt.b;
                    Resources resources7 = ((Context) wceVar.n(bx9Var4)).getResources();
                    resources7.getClass();
                    D(0, wceVar, null, strD7, cc10Var.j(resources7, ncfVar.d));
                    e78.d(wceVar, phw.r(o7lVar2, 24.0f));
                    E(null, wceVar, 0);
                    e78.d(wceVar, phw.r(o7lVar2, 24.0f));
                    String strD8 = uq50.d0(wceVar, R.string.elevation_gain_label_short);
                    if (z) {
                        cc10Var2 = q3lVar;
                    } else {
                        cc10Var2 = gggVar;
                    }
                    Resources resources8 = ((Context) wceVar.n(bx9Var4)).getResources();
                    resources8.getClass();
                    D(0, wceVar, null, strD8, cc10Var2.c(resources8, ncfVar.b));
                    wceVar.w(true);
                }
                strD = hza.d(wceVar, i6, R.string.hard, wceVar, false);
                D(0, wceVar, null, strQ, strD);
                e78.d(wceVar, phw.r(o7lVar2, 24.0f));
                E(null, wceVar, 0);
                e78.d(wceVar, phw.r(o7lVar2, 24.0f));
                String strD9 = uq50.d0(wceVar, R.string.stats_length);
                gggVar = ggg.a;
                q3lVar = q3l.a;
                if (z) {
                    cc10Var = q3lVar;
                } else {
                    cc10Var = gggVar;
                }
                bx9 bx9Var5 = AndroidCompositionLocals_androidKt.b;
                Resources resources9 = ((Context) wceVar.n(bx9Var5)).getResources();
                resources9.getClass();
                D(0, wceVar, null, strD9, cc10Var.j(resources9, ncfVar.d));
                e78.d(wceVar, phw.r(o7lVar2, 24.0f));
                E(null, wceVar, 0);
                e78.d(wceVar, phw.r(o7lVar2, 24.0f));
                String strD10 = uq50.d0(wceVar, R.string.elevation_gain_label_short);
                if (z) {
                    cc10Var2 = q3lVar;
                } else {
                    cc10Var2 = gggVar;
                }
                Resources resources10 = ((Context) wceVar.n(bx9Var5)).getResources();
                resources10.getClass();
                D(0, wceVar, null, strD10, cc10Var2.c(resources10, ncfVar.b));
                wceVar.w(true);
            }
        } else {
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ce1(ncfVar, z, o7lVar2, i);
        }
    }

    public static final void v(rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-487311545);
        if (wceVar.t0(i & 1, i != 0)) {
            b39.a(sao.z((Context) wceVar.n(AndroidCompositionLocals_androidKt.b)), false, null, keh.b, wceVar, 3120, 4);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new iqc(i, (byte) 20);
        }
    }

    public static final void w(cpy cpyVar, cpy cpyVar2, rk5 rk5Var, int i) {
        cpy cpyVar3 = cpyVar2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1771875029);
        int i2 = (wceVar.h(cpyVar) ? 4 : 2) | i | (wceVar.h(cpyVar3) ? 32 : 16);
        if (wceVar.t0(i2 & 1, (i2 & 19) != 18)) {
            x05 x05VarA = v05.a(al6.d, jy9.o, wceVar, 0);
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
            vlf vlfVar = vlf.u;
            vlfVar.J(cpyVar, null, null, null, null, 2, 1, null, null, null, wceVar, (i2 & 14) | 1769472, 926);
            zfx.b.getClass();
            e78.d(wceVar, phw.n(l7lVar, y29.A));
            vlfVar.I(cpyVar2, null, null, o29.d, uiy.Size100, 0, 0, null, null, null, wceVar, ((i2 >> 3) & 14) | 24576, 0, 998);
            cpyVar3 = cpyVar2;
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new dj(cpyVar, cpyVar3, i, (byte) 0);
        }
    }

    public static final void x(c6x c6xVar, Function0 function0, Function0 function1, pog pogVar, o7l o7lVar, rk5 rk5Var, int i) {
        o7l o7lVar2;
        Function0 function2 = function1;
        c6xVar.getClass();
        function0.getClass();
        function2.getClass();
        pogVar.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(508791570);
        int i2 = i | (wceVar.h(c6xVar) ? 4 : 2) | (wceVar.j(function0) ? 32 : 16) | (wceVar.j(function2) ? 256 : 128) | (wceVar.j(pogVar) ? 2048 : 1024) | 24576;
        if (wceVar.t0(i2 & 1, (i2 & 9363) != 9362)) {
            uhl uhlVarD0 = ut3.d0(c6xVar, wceVar, i2 & 14);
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
            yrg yrgVar = (yrg) uhlVarD0.getValue();
            if (yrgVar != null) {
                if (yrgVar instanceof nrg) {
                    wceVar.F0(200721092);
                    uf30.n((i2 >> 6) & 14, wceVar, null, function2);
                    wceVar.w(false);
                } else if (yrgVar instanceof org) {
                    wceVar.F0(200908115);
                    hj30.w(function2, function0, null, wceVar, (i2 & SyslogConstants.LOG_ALERT) | ((i2 >> 6) & 14));
                    wceVar.w(false);
                } else if (yrgVar instanceof prg) {
                    wceVar.F0(201142847);
                    yrg yrgVar2 = (yrg) uhlVarD0.getValue();
                    yrgVar2.getClass();
                    int i3 = i2 >> 3;
                    eg4.m((prg) yrgVar2, function2, pogVar, null, wceVar, (i3 & SyslogConstants.LOG_ALERT) | 8 | (i3 & 896));
                    function2 = function2;
                    wceVar.w(false);
                } else if (yrgVar instanceof mrg) {
                    wceVar.F0(201455637);
                    hj30.v(function2, function0, null, wceVar, (i2 & SyslogConstants.LOG_ALERT) | ((i2 >> 6) & 14));
                    wceVar.w(false);
                }
                wceVar.w(true);
                o7lVar2 = l7lVar;
            }
            throw yjx.p(wceVar, 145020677, false);
        }
        wceVar.w0();
        o7lVar2 = o7lVar;
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new mb(c6xVar, function0, function2, pogVar, o7lVar2, i, (byte) 26);
        }
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0043  */
    /* JADX WARN: Code duplicated, block: B:24:0x0045  */
    /* JADX WARN: Code duplicated, block: B:27:0x004d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:28:0x004f  */
    /* JADX WARN: Code duplicated, block: B:29:0x0052  */
    /* JADX WARN: Code duplicated, block: B:31:0x0055  */
    /* JADX WARN: Code duplicated, block: B:35:0x008b  */
    /* JADX WARN: Code duplicated, block: B:37:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:39:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:42:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:44:? A[RETURN, SYNTHETIC] */
    public static final void y(final int i, final int i2, final int i3, rk5 rk5Var, o7l o7lVar) {
        int i4;
        final o7l o7lVar2;
        boolean z;
        f6s f6sVarE;
        o7l o7lVar3;
        o7l o7lVar4;
        long jD;
        long jD2;
        boolean zG;
        Object objO0;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(636887276);
        if ((i2 & 6) == 0) {
            i4 = (wceVar.f(i) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        int i5 = i3 & 2;
        if (i5 == 0) {
            if ((i2 & 48) == 0) {
                o7lVar2 = o7lVar;
                i4 |= wceVar.h(o7lVar2) ? 32 : 16;
            }
            if ((i4 & 19) != 18) {
                z = true;
            } else {
                z = false;
            }
            if (wceVar.t0(i4 & 1, z)) {
                if (i5 != 0) {
                    o7lVar3 = l7l.b;
                } else {
                    o7lVar3 = o7lVar2;
                }
                if (i > 0) {
                    wceVar.F0(-1656526881);
                    mx8 mx8Var = zfx.a;
                    jD = yx8.d.d(wceVar);
                    jD2 = py8.d.d(wceVar);
                    vlf vlfVar = vlf.u;
                    apy apyVarF = dpy.f(String.valueOf(i));
                    viy viyVar = viy.Size100;
                    b29 b29Var = b29.d;
                    zG = wceVar.g(jD2) | wceVar.g(jD);
                    objO0 = wceVar.o0();
                    if (zG || objO0 == qk5.a) {
                        objO0 = new lb8((byte) 2, jD2, jD);
                        wceVar.R0(objO0);
                    }
                    o7lVar4 = o7lVar3;
                    vlfVar.J(apyVarF, yg8.x(o7lVar3, (Function1) objO0), null, b29Var, viyVar, 0, 0, null, null, null, wceVar, 24576, 996);
                    wceVar.w(false);
                } else {
                    o7lVar4 = o7lVar3;
                    wceVar.F0(-1655766730);
                    wceVar.w(false);
                }
                o7lVar2 = o7lVar4;
            } else {
                wceVar.w0();
            }
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new Function2() { // from class: buh
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iI0 = p45.i0(i2 | 1);
                        e250.y(i, iI0, i3, (rk5) obj, o7lVar2);
                        return Unit.a;
                    }
                };
            }
        }
        i4 |= 48;
        o7lVar2 = o7lVar;
        if ((i4 & 19) != 18) {
            z = true;
        } else {
            z = false;
        }
        if (wceVar.t0(i4 & 1, z)) {
            if (i5 != 0) {
                o7lVar3 = l7l.b;
            } else {
                o7lVar3 = o7lVar2;
            }
            if (i > 0) {
                wceVar.F0(-1656526881);
                mx8 mx8Var2 = zfx.a;
                jD = yx8.d.d(wceVar);
                jD2 = py8.d.d(wceVar);
                vlf vlfVar2 = vlf.u;
                apy apyVarF2 = dpy.f(String.valueOf(i));
                viy viyVar2 = viy.Size100;
                b29 b29Var2 = b29.d;
                zG = wceVar.g(jD2) | wceVar.g(jD);
                objO0 = wceVar.o0();
                if (zG) {
                    objO0 = new lb8((byte) 2, jD2, jD);
                    wceVar.R0(objO0);
                } else {
                    objO0 = new lb8((byte) 2, jD2, jD);
                    wceVar.R0(objO0);
                }
                o7lVar4 = o7lVar3;
                vlfVar2.J(apyVarF2, yg8.x(o7lVar3, (Function1) objO0), null, b29Var2, viyVar2, 0, 0, null, null, null, wceVar, 24576, 996);
                wceVar.w(false);
            } else {
                o7lVar4 = o7lVar3;
                wceVar.F0(-1655766730);
                wceVar.w(false);
            }
            o7lVar2 = o7lVar4;
        } else {
            wceVar.w0();
        }
        f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new Function2() { // from class: buh
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iI0 = p45.i0(i2 | 1);
                    e250.y(i, iI0, i3, (rk5) obj, o7lVar2);
                    return Unit.a;
                }
            };
        }
    }

    public static final void z(gh5 gh5Var, final o7l o7lVar, final d6l d6lVar, boolean z, final rwv rwvVar, final float f2, final long j, final long j2, final long j3, final gh5 gh5Var2, rk5 rk5Var, final int i) {
        int i2;
        gh5 gh5Var3;
        final boolean z2;
        boolean z3;
        lbo lboVar;
        byte b2;
        o7l o7lVarX;
        o7l o7lVarC;
        d21 d21Var = d6lVar.b;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-336264970);
        if ((i & 6) == 0) {
            i2 = (wceVar.j(gh5Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar.h(o7lVar) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= wceVar.j(d6lVar) ? 256 : 128;
        }
        int i3 = i2 | 3072;
        if ((i & 24576) == 0) {
            i3 |= wceVar.h(rwvVar) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i3 |= wceVar.e(f2) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
        }
        if ((i & 1572864) == 0) {
            i3 |= wceVar.g(j) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288;
        }
        if ((12582912 & i) == 0) {
            i3 |= wceVar.g(j2) ? 8388608 : 4194304;
        }
        if ((100663296 & i) == 0) {
            i3 |= wceVar.g(j3) ? 67108864 : 33554432;
        }
        if ((805306368 & i) == 0) {
            i3 |= wceVar.j(gh5Var2) ? 536870912 : 268435456;
        }
        int i4 = i3;
        if (wceVar.t0(i4 & 1, (306783379 & i3) != 306783378)) {
            wceVar.y0();
            if ((i & 1) == 0 || wceVar.R()) {
                z3 = true;
            } else {
                wceVar.w0();
                z3 = z;
            }
            wceVar.x();
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (objO0 == pk5Var) {
                objO0 = isg.y(h.b, wceVar);
                wceVar.R0(objO0);
            }
            to6 to6Var = (to6) objO0;
            lbo lboVar2 = lbo.Vertical;
            ka3 ka3Var = jy9.c;
            mok mokVarC = rj3.c(ka3Var, false);
            int iQ0 = al6.q0(wceVar);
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
            wa1 wa1Var = ik5.g;
            h7z.f(wceVar, mokVarC, wa1Var);
            wa1 wa1Var2 = ik5.f;
            h7z.f(wceVar, q2qVarP, wa1Var2);
            wa1 wa1Var3 = ik5.j;
            if (wceVar.S || !Intrinsics.f(wceVar.o0(), Integer.valueOf(iQ0))) {
                u.z(iQ0, wceVar, iQ0, wa1Var3);
            }
            wa1 wa1Var4 = ik5.d;
            h7z.f(wceVar, o7lVarF, wa1Var4);
            l7l l7lVar = l7l.b;
            o7l o7lVarD = phw.d(l7lVar, 1.0f);
            mok mokVarC2 = rj3.c(ka3Var, false);
            int iQ1 = al6.q0(wceVar);
            q2q q2qVarP2 = wceVar.p();
            o7l o7lVarF2 = e78.F(wceVar, o7lVarD);
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, mokVarC2, wa1Var);
            h7z.f(wceVar, q2qVarP2, wa1Var2);
            if (wceVar.S || !Intrinsics.f(wceVar.o0(), Integer.valueOf(iQ1))) {
                u.z(iQ1, wceVar, iQ1, wa1Var3);
            }
            h7z.f(wceVar, o7lVarF2, wa1Var4);
            byte b3 = 14;
            gh5Var2.invoke(wceVar, Integer.valueOf((i4 >> 27) & 14));
            boolean zJ = wceVar.j(d6lVar) | wceVar.j(to6Var);
            Object objO1 = wceVar.o0();
            if (zJ || objO1 == pk5Var) {
                objO1 = new s5l(d6lVar, to6Var, (byte) 0);
                wceVar.R0(objO1);
            }
            Function0 function0 = (Function0) objO1;
            Object value = d21Var.h.getValue();
            e6l e6lVar = e6l.Hidden;
            A(j3, function0, value != e6lVar, wceVar, (i4 >> 24) & 14);
            wceVar.w(true);
            o7l o7lVarE = phw.e(phw.t(fk3.a.a(l7lVar, jy9.d), 0.0f, 640.0f, 1), 1.0f);
            if (z3) {
                wceVar.F0(351375666);
                boolean zH = wceVar.h(d21Var);
                Object objO2 = wceVar.o0();
                if (zH || objO2 == pk5Var) {
                    lboVar = lboVar2;
                    objO2 = new z5l(d21Var, lboVar);
                    wceVar.R0(objO2);
                } else {
                    lboVar = lboVar2;
                }
                o7lVarX = p45.X(l7lVar, (nvm) objO2, null);
                b2 = 0;
                wceVar.w(false);
            } else {
                lboVar = lboVar2;
                b2 = 0;
                wceVar.F0(1258275768);
                wceVar.w(false);
                o7lVarX = l7lVar;
            }
            o7l o7lVarJ = p45.j(o7lVarE.d(o7lVarX).d(new jr9(d21Var, new w5l(d6lVar, b2), lboVar)), d21Var, lboVar, z3 && ((nqw) d21Var.g).getValue() != e6lVar, false, 56);
            if (z3) {
                wceVar.F0(352377090);
                boolean zJ2 = wceVar.j(d6lVar) | wceVar.j(to6Var);
                Object objO3 = wceVar.o0();
                if (zJ2 || objO3 == pk5Var) {
                    objO3 = new v5k(d6lVar, to6Var, b3);
                    wceVar.R0(objO3);
                }
                o7lVarC = yhv.c(l7lVar, false, (Function1) objO3);
                wceVar.w(false);
            } else {
                wceVar.F0(1258354200);
                wceVar.w(false);
                o7lVarC = l7lVar;
            }
            gh5Var3 = gh5Var;
            int i5 = i4 >> 12;
            eo1.h(o7lVarJ.d(o7lVarC), rwvVar, j, j2, null, f2, szr.K(-1557535116, wceVar, new ux(gh5Var3, (byte) 24)), wceVar, ((i4 >> 9) & SyslogConstants.LOG_ALERT) | 1572864 | (i5 & 896) | (i5 & 7168) | (i4 & 458752), 16);
            wceVar.w(true);
            z2 = z3;
        } else {
            gh5Var3 = gh5Var;
            wceVar.w0();
            z2 = z;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            final gh5 gh5Var4 = gh5Var3;
            f6sVarE.d = new Function2() { // from class: t5l
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iI0 = p45.i0(i | 1);
                    e250.z(gh5Var4, o7lVar, d6lVar, z2, rwvVar, f2, j, j2, j3, gh5Var2, (rk5) obj, iI0);
                    return Unit.a;
                }
            };
        }
    }
}
