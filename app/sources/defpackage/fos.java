package defpackage;

import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.media.MediaMetadataRetriever;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.text.format.DateFormat;
import android.view.View;
import android.widget.EdgeEffect;
import android.widget.TextView;
import androidx.compose.foundation.b;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.media3.common.ParserException;
import ch.qos.logback.classic.Level;
import ch.qos.logback.core.net.SyslogConstants;
import com.alltrails.alltrails.R;
import com.alltrails.alltrails.ui.guides.GuideActivity;
import com.alltrails.cmty.collab.lists.ui.collaboratorsdrawer.CollaboratorsDrawerFragment;
import com.google.android.material.appbar.MaterialToolbar;
import io.netty.channel.AdaptiveRecvByteBufAllocator;
import io.netty.handler.codec.http.HttpConstants;
import java.lang.reflect.Array;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public abstract class fos {
    public static final gh5 c;
    public static final i650 k;
    public static final gh5 a = new gh5(false, 1119199531, new xx4((byte) 23));
    public static final gh5 b = new gh5(false, 799791436, new xh5(14));
    public static final gh5 d = new gh5(false, 2099666205, new gi5(10));
    public static final gh5 e = new gh5(false, -1536094857, new qi5((byte) 3));
    public static final int[] f = {1, 10, 100, 1000, 10000, 100000, 1000000, 10000000, 100000000, 1000000000};
    public static final int[] g = {1, 2, 4, 5, 7, 8, 10, 11, 13, 14};
    public static final int[] h = {3, 6};
    public static final int[] i = {1, 2, 4, 5, 7, 8};
    public static final lsw j = new lsw(8);

    static {
        byte b2 = 15;
        c = new gh5(false, -1820361604, new xh5(b2));
        k = new i650(b2);
    }

    public static int A(int i2) {
        if (i2 == 20) {
            return 63750;
        }
        if (i2 == 30) {
            return 2250000;
        }
        switch (i2) {
            case 5:
                return 80000;
            case 6:
                return 768000;
            case 7:
                return 192000;
            case 8:
                return 2250000;
            case 9:
                return Level.ERROR_INT;
            case 10:
                return 100000;
            case 11:
                return 16000;
            case 12:
                return 7000;
            default:
                switch (i2) {
                    case 14:
                        return 3062500;
                    case 15:
                        return 8000;
                    case 16:
                        return 256000;
                    case 17:
                        return 336000;
                    case 18:
                        return 768000;
                    default:
                        return -2147483647;
                }
        }
    }

    public static z36 B() {
        return z36.c;
    }

    public static ArrayList C(MaterialToolbar materialToolbar, CharSequence charSequence) {
        ArrayList arrayList = new ArrayList();
        for (int i2 = 0; i2 < materialToolbar.getChildCount(); i2++) {
            View childAt = materialToolbar.getChildAt(i2);
            if (childAt instanceof TextView) {
                TextView textView = (TextView) childAt;
                if (TextUtils.equals(textView.getText(), charSequence)) {
                    arrayList.add(textView);
                }
            }
        }
        return arrayList;
    }

    public static final boolean D(int i2) {
        return i2 == 1 || i2 == 2;
    }

    public static final boolean E(ios iosVar) {
        if (iosVar instanceof ofh) {
            Field fieldK = d3j.K(iosVar);
            if (!(fieldK != null ? fieldK.isAccessible() : true)) {
                return false;
            }
            Method methodL = d3j.L(iosVar.getGetter());
            if (!(methodL != null ? methodL.isAccessible() : true)) {
                return false;
            }
            Method methodL2 = d3j.L(((ofh) iosVar).getSetter());
            if (!(methodL2 != null ? methodL2.isAccessible() : true)) {
                return false;
            }
        } else {
            Field fieldK2 = d3j.K(iosVar);
            if (!(fieldK2 != null ? fieldK2.isAccessible() : true)) {
                return false;
            }
            Method methodL3 = d3j.L(iosVar.getGetter());
            if (!(methodL3 != null ? methodL3.isAccessible() : true)) {
                return false;
            }
        }
        return true;
    }

    public static final boolean F(dos dosVar) {
        dosVar.getClass();
        return I(dosVar) && dosVar.B().s().isAnnotation();
    }

    public static boolean G(int i2) {
        if (i2 == 8 || i2 == 7) {
            return true;
        }
        int i3 = Build.VERSION.SDK_INT;
        if (i3 < 31 || !(i2 == 26 || i2 == 27)) {
            return i3 >= 33 && i2 == 30;
        }
        return true;
    }

    public static final boolean H(dos dosVar) {
        dosVar.getClass();
        return dosVar.F() != hw3.NO_RECEIVER;
    }

    public static final boolean I(dos dosVar) {
        dosVar.getClass();
        return Intrinsics.f(dosVar.getName(), "<init>");
    }

    public static CollaboratorsDrawerFragment J(pw4 pw4Var) {
        pw4Var.getClass();
        CollaboratorsDrawerFragment collaboratorsDrawerFragment = new CollaboratorsDrawerFragment();
        collaboratorsDrawerFragment.setArguments(ut3.X(new Pair("MODE_TYPE", pw4Var)));
        return collaboratorsDrawerFragment;
    }

    public static float K(EdgeEffect edgeEffect, float f2, float f3) {
        if (Build.VERSION.SDK_INT >= 31) {
            return yx9.c(edgeEffect, f2, f3);
        }
        edgeEffect.onPull(f2, f3);
        return f2;
    }

    public static final ssg L(String str, String str2, int i2, Function1 function1) {
        char cCharAt = str.charAt(i2);
        if (((Boolean) function1.invoke(Character.valueOf(cCharAt))).booleanValue()) {
            return null;
        }
        return M(str, "Expected " + str2 + ", but got '" + cCharAt + "' at position " + i2);
    }

    public static final ssg M(String str, String str2) {
        StringBuilder sbV = d6e.v(str2, " when parsing an Instant from \"");
        sbV.append(T(64, str));
        sbV.append('\"');
        return new ssg(sbV.toString(), str);
    }

    public static final int N(int i2, String str) {
        return (str.charAt(i2 + 1) - '0') + ((str.charAt(i2) - '0') * 10);
    }

    public static final ygk O(x6d x6dVar, rk5 rk5Var, int i2) {
        boolean z = (((i2 & 14) ^ 6) > 4 && ((wce) rk5Var).h(x6dVar)) || (i2 & 6) == 4;
        wce wceVar = (wce) rk5Var;
        Object objO0 = wceVar.o0();
        if (z || objO0 == qk5.a) {
            objO0 = f6j.b0(x6dVar);
            wceVar.R0(objO0);
        }
        return (ygk) objO0;
    }

    public static void P(MediaMetadataRetriever mediaMetadataRetriever, d1b d1bVar) {
        mediaMetadataRetriever.setDataSource(d1bVar);
    }

    public static final fgh Q(dos dosVar, fgh fghVar) {
        dosVar.getClass();
        fghVar.getClass();
        return ((eos) dosVar).b.b(dosVar.getName(), dosVar.getTypeParameters()).c(fghVar, dosVar.getName());
    }

    public static final int R(yg2 yg2Var) {
        if (yg2Var.equals(tg2.a)) {
            return R.string.error_log_in_failed_wrong_password_length;
        }
        if (yg2Var.equals(sg2.a)) {
            return R.string.error_log_in_failed_registration_already_registered;
        }
        if (yg2Var.equals(rg2.a)) {
            return R.string.error_log_in_failed;
        }
        if (yg2Var.equals(ug2.a)) {
            return R.string.error_facebook_log_in_issue_no_email;
        }
        if (yg2Var.equals(wg2.a)) {
            return R.string.error_facebook_log_in_issue_permissions;
        }
        if (yg2Var.equals(vg2.a)) {
            return R.string.error_facebook_log_in_issue;
        }
        if (yg2Var.equals(xg2.a)) {
            return R.string.google_sign_in_failed;
        }
        if (yg2Var.equals(qg2.a)) {
            return R.string.error_general_log_in_failure;
        }
        k530.a();
        return 0;
    }

    public static final r7g S(t7g t7gVar) {
        if (Intrinsics.f(t7gVar, t7g.g)) {
            return r7g.e;
        }
        if (Intrinsics.f(t7gVar, t7g.i)) {
            return r7g.g;
        }
        if (Intrinsics.f(t7gVar, t7g.j)) {
            return r7g.h;
        }
        if (Intrinsics.f(t7gVar, t7g.h)) {
            return r7g.f;
        }
        if (Intrinsics.f(t7gVar, t7g.k)) {
            return r7g.i;
        }
        if (Intrinsics.f(t7gVar, t7g.l)) {
            return r7g.j;
        }
        if (Intrinsics.f(t7gVar, t7g.e)) {
            return r7g.c;
        }
        if (Intrinsics.f(t7gVar, t7g.f)) {
            return r7g.d;
        }
        Intrinsics.f(t7gVar, t7g.d);
        return r7g.b;
    }

    public static final String T(int i2, String str) {
        if (str.length() <= i2) {
            return str.toString();
        }
        return str.subSequence(0, i2).toString() + "...";
    }

    public static final dos U(dos dosVar) {
        return !H(dosVar) ? dosVar : dosVar.y(dosVar.B(), ((eos) dosVar).b);
    }

    public static final void a(rk5 rk5Var, int i2) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1850803170);
        byte b2 = 0;
        if (wceVar.t0(i2 & 1, i2 != 0)) {
            o7l o7lVarE0 = ut3.E0(phw.d(l7l.b, 1.0f), new cso(16.0f, 16.0f, 16.0f, 16.0f));
            x05 x05VarA = v05.a(al6.f, jy9.p, wceVar, 54);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarE0);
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
            b39.b(sao.z((Context) wceVar.n(AndroidCompositionLocals_androidKt.b)), false, null, oie.a, wceVar, 3120, 4);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new kb(i2, b2);
        }
    }

    public static final void b(ex exVar, cpy cpyVar, o7l o7lVar, rk5 rk5Var, int i2) {
        o7l o7lVar2;
        x8g x8gVar;
        exVar.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(86547720);
        int i3 = i2 | (wceVar.f(exVar.ordinal()) ? 4 : 2) | (wceVar.h(cpyVar) ? 32 : 16) | 384;
        if (wceVar.t0(i3 & 1, (i3 & 147) != 146)) {
            int[] iArr = dx.a;
            int i4 = iArr[exVar.ordinal()];
            if (i4 == 1) {
                zfx.a.getClass();
                mx8 mx8Var = mx8.a;
                x8gVar = bx8.I;
            } else if (i4 == 2) {
                zfx.a.getClass();
                mx8 mx8Var2 = mx8.a;
                x8gVar = bx8.E;
            } else if (i4 == 3) {
                zfx.a.getClass();
                mx8 mx8Var3 = mx8.a;
                x8gVar = bx8.r;
            } else if (i4 != 4) {
                k530.a();
                return;
            } else {
                zfx.a.getClass();
                mx8 mx8Var4 = mx8.a;
                x8gVar = ex8.i;
            }
            int i5 = iArr[exVar.ordinal()];
            w8x w8xVar = t8x.a;
            if (i5 != 1 && i5 != 2) {
                if (i5 == 3) {
                    w8xVar = p8x.a;
                } else {
                    if (i5 != 4) {
                        k530.a();
                        return;
                    }
                    w8xVar = r8x.a;
                }
            }
            w8x w8xVar2 = w8xVar;
            l7l l7lVar = l7l.b;
            y8x.a.a(cpyVar, w8xVar2, l7lVar, j8x.Mid, m8x.Md, x8gVar, false, wceVar, ((i3 >> 3) & 14) | 28032, 192);
            o7lVar2 = l7lVar;
        } else {
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new me((Object) exVar, (Object) cpyVar, (Object) o7lVar2, i2, (byte) 5);
        }
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0041  */
    /* JADX WARN: Code duplicated, block: B:25:0x0047  */
    /* JADX WARN: Code duplicated, block: B:26:0x004a  */
    /* JADX WARN: Code duplicated, block: B:30:0x0055  */
    /* JADX WARN: Code duplicated, block: B:31:0x0057  */
    /* JADX WARN: Code duplicated, block: B:34:0x0060  */
    /* JADX WARN: Code duplicated, block: B:36:0x0064  */
    /* JADX WARN: Code duplicated, block: B:37:0x0066  */
    /* JADX WARN: Code duplicated, block: B:40:0x006f  */
    /* JADX WARN: Code duplicated, block: B:43:0x0086  */
    /* JADX WARN: Code duplicated, block: B:45:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:46:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:48:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:50:0x0113  */
    /* JADX WARN: Code duplicated, block: B:51:0x0117  */
    /* JADX WARN: Code duplicated, block: B:54:0x0157  */
    /* JADX WARN: Code duplicated, block: B:55:0x015b  */
    /* JADX WARN: Code duplicated, block: B:58:0x01a7  */
    /* JADX WARN: Code duplicated, block: B:61:0x01b1  */
    /* JADX WARN: Code duplicated, block: B:63:? A[RETURN, SYNTHETIC] */
    public static final void c(float f2, o7l o7lVar, final gh5 gh5Var, rk5 rk5Var, final int i2, final int i3) {
        int i4;
        o7l o7lVar2;
        boolean z;
        final o7l o7lVar3;
        f6s f6sVarE;
        l7l l7lVar;
        o7l o7lVar4;
        Object objO0;
        o7l o7lVarB;
        vuh vuhVar;
        vuh vuhVar2;
        int i5;
        final float f3 = f2;
        ka3 ka3Var = jy9.c;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1214503494);
        if ((i2 & 6) == 0) {
            i4 = (wceVar.e(f3) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        int i6 = i3 & 2;
        if (i6 == 0) {
            if ((i2 & 48) == 0) {
                o7lVar2 = o7lVar;
                i4 |= wceVar.h(o7lVar2) ? 32 : 16;
            }
            if ((i2 & 384) == 0) {
                if (wceVar.j(gh5Var)) {
                    i5 = 256;
                } else {
                    i5 = 128;
                }
                i4 |= i5;
            }
            if ((i4 & 147) != 146) {
                z = true;
            } else {
                z = false;
            }
            if (wceVar.t0(i4 & 1, z)) {
                l7lVar = l7l.b;
                if (i6 != 0) {
                    o7lVar4 = l7lVar;
                } else {
                    o7lVar4 = o7lVar2;
                }
                objO0 = wceVar.o0();
                if (objO0 == qk5.a) {
                    objO0 = new y92((byte) 15);
                    wceVar.R0(objO0);
                }
                o7lVarB = yhv.b(o7lVar4, (Function1) objO0);
                if (Build.VERSION.SDK_INT >= 31) {
                    wceVar.F0(469364524);
                    o7l o7lVarB2 = mwr.B(o7lVarB, f3, f3, null);
                    mok mokVarC = rj3.c(ka3Var, false);
                    int iHashCode = Long.hashCode(wceVar.T);
                    q2q q2qVarP = wceVar.p();
                    o7l o7lVarF = e78.F(wceVar, o7lVarB2);
                    jk5.j0.getClass();
                    vuhVar2 = ik5.b;
                    wceVar.J0();
                    if (wceVar.S) {
                        wceVar.o(vuhVar2);
                    } else {
                        wceVar.U0();
                    }
                    h7z.f(wceVar, mokVarC, ik5.g);
                    h7z.f(wceVar, q2qVarP, ik5.f);
                    h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
                    h7z.e(wceVar, ik5.k);
                    h7z.f(wceVar, o7lVarF, ik5.d);
                    gh5Var.invoke(wceVar, Integer.valueOf((i4 >> 6) & 14));
                    wceVar.w(true);
                    wceVar.w(false);
                } else {
                    wceVar.F0(469564412);
                    fc3 fc3VarU = sao.U(false, true, wceVar, 54, 0);
                    mok mokVarC2 = rj3.c(ka3Var, false);
                    int iHashCode2 = Long.hashCode(wceVar.T);
                    q2q q2qVarP2 = wceVar.p();
                    o7l o7lVarF2 = e78.F(wceVar, o7lVarB);
                    jk5.j0.getClass();
                    vuhVar = ik5.b;
                    wceVar.J0();
                    if (wceVar.S) {
                        wceVar.o(vuhVar);
                    } else {
                        wceVar.U0();
                    }
                    wa1 wa1Var = ik5.g;
                    h7z.f(wceVar, mokVarC2, wa1Var);
                    wa1 wa1Var2 = ik5.f;
                    h7z.f(wceVar, q2qVarP2, wa1Var2);
                    Integer numValueOf = Integer.valueOf(iHashCode2);
                    wa1 wa1Var3 = ik5.j;
                    h7z.b(wceVar, numValueOf, wa1Var3);
                    qa0 qa0Var = ik5.k;
                    h7z.e(wceVar, qa0Var);
                    wa1 wa1Var4 = ik5.d;
                    h7z.f(wceVar, o7lVarF2, wa1Var4);
                    o7l o7lVarV = u8o.v(l7lVar, fc3VarU);
                    int i7 = i4;
                    mok mokVarC3 = rj3.c(ka3Var, false);
                    int iHashCode3 = Long.hashCode(wceVar.T);
                    q2q q2qVarP3 = wceVar.p();
                    o7l o7lVarF3 = e78.F(wceVar, o7lVarV);
                    wceVar.J0();
                    if (wceVar.S) {
                        wceVar.o(vuhVar);
                    } else {
                        wceVar.U0();
                    }
                    h7z.f(wceVar, mokVarC3, wa1Var);
                    h7z.f(wceVar, q2qVarP3, wa1Var2);
                    u.A(iHashCode3, wceVar, wa1Var3, wceVar, qa0Var);
                    h7z.f(wceVar, o7lVarF3, wa1Var4);
                    hza.i((i7 >> 6) & 14, gh5Var, wceVar, true);
                    f3 = f2;
                    nat.b((Bitmap) ((nqw) fc3VarU.b).getValue(), fk3.a.b(l7lVar), null, new fp9(f3), new pf3(null), wceVar, (i7 << 12) & 57344, 12);
                    wceVar.w(true);
                    wceVar.w(false);
                }
                o7lVar3 = o7lVar4;
            } else {
                wceVar.w0();
                o7lVar3 = o7lVar2;
            }
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new Function2() { // from class: of3
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        fos.c(f3, o7lVar3, gh5Var, (rk5) obj, p45.i0(i2 | 1), i3);
                        return Unit.a;
                    }
                };
            }
        }
        i4 |= 48;
        o7lVar2 = o7lVar;
        if ((i2 & 384) == 0) {
            if (wceVar.j(gh5Var)) {
                i5 = 256;
            } else {
                i5 = 128;
            }
            i4 |= i5;
        }
        if ((i4 & 147) != 146) {
            z = true;
        } else {
            z = false;
        }
        if (wceVar.t0(i4 & 1, z)) {
            l7lVar = l7l.b;
            if (i6 != 0) {
                o7lVar4 = l7lVar;
            } else {
                o7lVar4 = o7lVar2;
            }
            objO0 = wceVar.o0();
            if (objO0 == qk5.a) {
                objO0 = new y92((byte) 15);
                wceVar.R0(objO0);
            }
            o7lVarB = yhv.b(o7lVar4, (Function1) objO0);
            if (Build.VERSION.SDK_INT >= 31) {
                wceVar.F0(469364524);
                o7l o7lVarB3 = mwr.B(o7lVarB, f3, f3, null);
                mok mokVarC4 = rj3.c(ka3Var, false);
                int iHashCode4 = Long.hashCode(wceVar.T);
                q2q q2qVarP4 = wceVar.p();
                o7l o7lVarF4 = e78.F(wceVar, o7lVarB3);
                jk5.j0.getClass();
                vuhVar2 = ik5.b;
                wceVar.J0();
                if (wceVar.S) {
                    wceVar.o(vuhVar2);
                } else {
                    wceVar.U0();
                }
                h7z.f(wceVar, mokVarC4, ik5.g);
                h7z.f(wceVar, q2qVarP4, ik5.f);
                h7z.b(wceVar, Integer.valueOf(iHashCode4), ik5.j);
                h7z.e(wceVar, ik5.k);
                h7z.f(wceVar, o7lVarF4, ik5.d);
                gh5Var.invoke(wceVar, Integer.valueOf((i4 >> 6) & 14));
                wceVar.w(true);
                wceVar.w(false);
            } else {
                wceVar.F0(469564412);
                fc3 fc3VarU2 = sao.U(false, true, wceVar, 54, 0);
                mok mokVarC5 = rj3.c(ka3Var, false);
                int iHashCode5 = Long.hashCode(wceVar.T);
                q2q q2qVarP5 = wceVar.p();
                o7l o7lVarF5 = e78.F(wceVar, o7lVarB);
                jk5.j0.getClass();
                vuhVar = ik5.b;
                wceVar.J0();
                if (wceVar.S) {
                    wceVar.o(vuhVar);
                } else {
                    wceVar.U0();
                }
                wa1 wa1Var5 = ik5.g;
                h7z.f(wceVar, mokVarC5, wa1Var5);
                wa1 wa1Var6 = ik5.f;
                h7z.f(wceVar, q2qVarP5, wa1Var6);
                Integer numValueOf2 = Integer.valueOf(iHashCode5);
                wa1 wa1Var7 = ik5.j;
                h7z.b(wceVar, numValueOf2, wa1Var7);
                qa0 qa0Var2 = ik5.k;
                h7z.e(wceVar, qa0Var2);
                wa1 wa1Var8 = ik5.d;
                h7z.f(wceVar, o7lVarF5, wa1Var8);
                o7l o7lVarV2 = u8o.v(l7lVar, fc3VarU2);
                int i8 = i4;
                mok mokVarC6 = rj3.c(ka3Var, false);
                int iHashCode6 = Long.hashCode(wceVar.T);
                q2q q2qVarP6 = wceVar.p();
                o7l o7lVarF6 = e78.F(wceVar, o7lVarV2);
                wceVar.J0();
                if (wceVar.S) {
                    wceVar.o(vuhVar);
                } else {
                    wceVar.U0();
                }
                h7z.f(wceVar, mokVarC6, wa1Var5);
                h7z.f(wceVar, q2qVarP6, wa1Var6);
                u.A(iHashCode6, wceVar, wa1Var7, wceVar, qa0Var2);
                h7z.f(wceVar, o7lVarF6, wa1Var8);
                hza.i((i8 >> 6) & 14, gh5Var, wceVar, true);
                f3 = f2;
                nat.b((Bitmap) ((nqw) fc3VarU2.b).getValue(), fk3.a.b(l7lVar), null, new fp9(f3), new pf3(null), wceVar, (i8 << 12) & 57344, 12);
                wceVar.w(true);
                wceVar.w(false);
            }
            o7lVar3 = o7lVar4;
        } else {
            wceVar.w0();
            o7lVar3 = o7lVar2;
        }
        f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new Function2() { // from class: of3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    fos.c(f3, o7lVar3, gh5Var, (rk5) obj, p45.i0(i2 | 1), i3);
                    return Unit.a;
                }
            };
        }
    }

    public static final void d(tfg tfgVar, Function2 function2, o7l o7lVar, rk5 rk5Var, int i2) {
        o7l o7lVar2;
        function2.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-5483868);
        int i3 = i2 | (wceVar.h(tfgVar) ? 4 : 2) | (wceVar.j(function2) ? 32 : 16) | 384;
        if (wceVar.t0(i3 & 1, (i3 & 147) != 146)) {
            cso csoVarM = ut3.M(2, y29.G, 0.0f);
            j42 j42Var = new j42(y29.E, true, new b31((byte) 25));
            boolean z = ((i3 & 14) == 4) | ((i3 & SyslogConstants.LOG_ALERT) == 32);
            Object objO0 = wceVar.o0();
            if (z || objO0 == qk5.a) {
                objO0 = new o1(tfgVar, function2, (byte) 29);
                wceVar.R0(objO0);
            }
            Function1 function1 = (Function1) objO0;
            o7lVar2 = l7l.b;
            p45.f(o7lVar2, null, csoVarM, j42Var, null, null, false, null, function1, wceVar, 6, 490);
        } else {
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new me((Object) tfgVar, (Object) function2, (Object) o7lVar2, i2, (byte) 16);
        }
    }

    public static final void e(String str, String str2, String str3, Function0 function0, o7l o7lVar, rk5 rk5Var, int i2) {
        o7l o7lVar2;
        boolean z;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(24310438);
        int i3 = i2 | (wceVar.h(str) ? 4 : 2) | (wceVar.h(str2) ? 32 : 16) | (wceVar.h(str3) ? 256 : 128) | (wceVar.j(function0) ? 2048 : 1024) | 24576;
        if (wceVar.t0(i3 & 1, (i3 & 9363) != 9362)) {
            j42 j42Var = new j42(y29.C, true, new b31((byte) 25));
            l7l l7lVar = l7l.b;
            o7l o7lVarC = b.c(phw.r(l7lVar, 150.0f), false, null, null, function0, 15);
            x05 x05VarA = v05.a(j42Var, jy9.o, wceVar, 0);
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
            h7z.f(wceVar, x05VarA, ik5.g);
            h7z.f(wceVar, q2qVarP, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF, ik5.d);
            o7l o7lVarI = hzg.i(jq6.n(1.0f, phw.e(l7lVar, 1.0f), false), pwt.b(y29.m));
            mx8 mx8Var = zfx.a;
            thj.s(str3, str, yg8.n(o7lVarI, ry8.d.d(wceVar), bb20.k), iym.b, iym.c, iym.d, null, null, null, null, wceVar, ((i3 << 3) & SyslogConstants.LOG_ALERT) | ((i3 >> 6) & 14) | 1794048, 0, 130952);
            vlf vlfVar = vlf.u;
            vlfVar.y(new apy(str), null, null, null, riy.Size200, null, null, 2, 2, null, wceVar, 113270784, 0, 622);
            if (str2 == null || StringsKt.T(str2)) {
                z = true;
                wceVar.F0(-1630663694);
                wceVar.w(false);
            } else {
                z = true;
                vlfVar.C(jg3.d(wceVar, -1630934045, str2), tiy.Size200, null, null, null, o29.d, 2, 1, null, wceVar, 14155824, 0, 796);
                wceVar.w(false);
            }
            wceVar.w(z);
            o7lVar2 = l7lVar;
        } else {
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new k94(str, str2, str3, function0, o7lVar2, i2, (byte) 0);
        }
    }

    public static final void f(o7l o7lVar, rk5 rk5Var, int i2) {
        o7l o7lVar2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(177661716);
        int i3 = i2 | 6;
        if (wceVar.t0(i3 & 1, (i3 & 3) != 2)) {
            float f2 = y29.A;
            o7lVar2 = l7l.b;
            o7l o7lVarJ0 = ut3.J0(o7lVar2, 0.0f, f2, 0.0f, 0.0f, 13);
            x05 x05VarA = v05.a(al6.d, jy9.o, wceVar, 0);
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
            h7z.f(wceVar, x05VarA, ik5.g);
            h7z.f(wceVar, q2qVarP, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF, ik5.d);
            bx9 bx9Var = biw.a;
            jy9 jy9Var = jy9.G;
            zfx.b.getClass();
            float f3 = y29.C;
            jy9Var.F(phw.g(phw.e(ut3.J0(o7lVar2, 0.0f, 0.0f, 0.0f, f3, 7), 1.0f), 12.0f), 0.0f, false, wceVar, 0, 6);
            jy9Var.F(phw.g(phw.e(ut3.J0(o7lVar2, 0.0f, 0.0f, 0.0f, f3, 7), 1.0f), 12.0f), 0.0f, false, wceVar, 0, 6);
            jy9Var.F(phw.g(phw.e(o7lVar2, 0.7f), 12.0f), 0.0f, false, wceVar, 6, 6);
            wceVar.w(true);
        } else {
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new mg(o7lVar2, i2, (byte) 17);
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
    public static final void g(p87 p87Var, o7l o7lVar, Function0 function0, rk5 rk5Var, int i2) {
        boolean z;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1529832246);
        int i3 = i2 | (wceVar.h(p87Var) ? 4 : 2) | (wceVar.h(o7lVar) ? 32 : 16) | (wceVar.j(function0) ? 256 : 128);
        if (wceVar.t0(i3 & 1, (i3 & 147) != 146)) {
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
            float f2 = y29.G;
            l7l l7lVar = l7l.b;
            e78.d(wceVar, phw.g(l7lVar, f2));
            s2j.A(p87Var.b, null, 0, null, wceVar, 0, 14);
            cpy cpyVar = p87Var.a;
            if (cpyVar == null) {
                wceVar.F0(1558174525);
                wceVar.w(false);
                z = true;
            } else {
                wceVar.F0(1558174526);
                Object[] objArr = new Object[0];
                Object objO0 = wceVar.o0();
                pk5 pk5Var = qk5.a;
                if (objO0 == pk5Var) {
                    objO0 = new nj5((byte) 29);
                    wceVar.R0(objO0);
                }
                uhl uhlVar = (uhl) al6.M0(objArr, (Function0) objO0, wceVar, 48);
                e78.d(wceVar, phw.g(l7lVar, y29.H));
                gjk gjkVar = gjk.g;
                bpy bpyVar = new bpy(R.string.expandable_text_more_2);
                boolean zBooleanValue = ((Boolean) uhlVar.getValue()).booleanValue();
                mx8 mx8Var = zfx.a;
                ufx ufxVar = l29.d;
                yiy yiyVar = tiy.Size200;
                yiy yiyVar2 = viy.Size200;
                o7l o7lVarE = phw.e(l7lVar, 1.0f);
                boolean zH = ((i3 & 896) == 256) | wceVar.h(uhlVar);
                Object objO1 = wceVar.o0();
                if (zH || objO1 == pk5Var) {
                    z = true;
                    objO1 = new kw1(function0, uhlVar, (byte) (1 == true ? 1 : 0));
                    wceVar.R0(objO1);
                } else {
                    z = true;
                }
                gjkVar.T0(cpyVar, bpyVar, zBooleanValue, (Function0) objO1, yiyVar, yiyVar2, o7lVarE, ufxVar, null, null, 3, null, wceVar, 1794048, 2816);
                wceVar = wceVar;
                wceVar.w(false);
            }
            wceVar.w(z);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new me((byte) 29, i2, o7lVar, (Object) p87Var, (Object) function0);
        }
    }

    public static final void h(o7l o7lVar, rk5 rk5Var, int i2) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-11479505);
        int i3 = i2 | 6;
        if (wceVar.t0(i3 & 1, (i3 & 3) != 2)) {
            float f2 = y29.G;
            l7l l7lVar = l7l.b;
            o7l o7lVarH0 = ut3.H0(l7lVar, f2, 0.0f, 2);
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
            t2j.d(wceVar, 0);
            t2j.d(wceVar, 0);
            f(null, wceVar, 0);
            wceVar.w(true);
            o7lVar = l7lVar;
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new mg(o7lVar, i2, (byte) 16);
        }
    }

    public static final void i(cso csoVar, o7l o7lVar, rk5 rk5Var, int i2) {
        int i3;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1658964196);
        if ((i2 & 6) == 0) {
            i3 = (wceVar.h(csoVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= wceVar.h(o7lVar) ? 32 : 16;
        }
        byte b2 = 0;
        byte b3 = 18;
        if (wceVar.t0(i3 & 1, (i3 & 19) != 18)) {
            ofj ofjVar = al6.h;
            Object objO0 = wceVar.o0();
            if (objO0 == qk5.a) {
                objO0 = new xb8(b3);
                wceVar.R0(objO0);
            }
            p45.f(o7lVar, null, csoVar, ofjVar, null, null, false, null, (Function1) objO0, wceVar, ((i3 >> 3) & 14) | 805330944 | ((i3 << 6) & 896), 490);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ge8(csoVar, o7lVar, i2, b2);
        }
    }

    public static final void j(cpy cpyVar, bpy bpyVar, i1r i1rVar, Function0 function0, o7l o7lVar, mce mceVar, rk5 rk5Var, int i2, int i3) {
        int i4;
        mce mceVar2;
        cpyVar.getClass();
        i1rVar.getClass();
        function0.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1962800906);
        if ((i2 & 6) == 0) {
            i4 = (wceVar.h(cpyVar) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= wceVar.h(bpyVar) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i4 |= wceVar.f(i1rVar.ordinal()) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i4 |= wceVar.j(function0) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i4 |= wceVar.h(o7lVar) ? 16384 : 8192;
        }
        int i5 = i3 & 32;
        int i6 = 196608;
        if (i5 != 0) {
            i4 |= i6;
        } else if ((196608 & i2) == 0) {
            i6 = wceVar.f(mceVar == null ? -1 : mceVar.ordinal()) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
            i4 |= i6;
        }
        if (wceVar.t0(i4 & 1, (74899 & i4) != 74898)) {
            mce mceVar3 = i5 != 0 ? mce.Accent : mceVar;
            b39.a(sao.z((Context) wceVar.n(AndroidCompositionLocals_androidKt.b)), false, null, szr.K(1219181056, wceVar, new fm(o7lVar, cpyVar, mceVar3, bpyVar, function0, i1rVar, (byte) 7)), wceVar, 3120, 4);
            mceVar2 = mceVar3;
        } else {
            wceVar.w0();
            mceVar2 = mceVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new zr(cpyVar, bpyVar, i1rVar, function0, o7lVar, mceVar2, i2, i3, (byte) 5);
        }
    }

    public static final void k(rsf rsfVar, boolean z, Function0 function0, o7l o7lVar, rk5 rk5Var, int i2) {
        o7l o7lVar2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-2014503533);
        int i3 = i2 | (wceVar.h(rsfVar) ? 4 : 2) | (wceVar.i(z) ? 32 : 16) | (wceVar.j(function0) ? 256 : 128) | 3072;
        if (wceVar.t0(i3 & 1, (i3 & 1171) != 1170)) {
            boolean zIs24HourFormat = DateFormat.is24HourFormat((Context) wceVar.n(AndroidCompositionLocals_androidKt.b));
            zfx.b.getClass();
            float f2 = y29.D;
            j42 j42Var = new j42(f2, true, new b31((byte) 25));
            ja3 ja3Var = jy9.m;
            l7l l7lVar = l7l.b;
            o7l o7lVarH0 = ut3.H0(b.c(a930.k(phw.e(l7lVar, 1.0f), z ? 0.4f : 1.0f), false, null, null, function0, 15), 0.0f, f2, 1);
            idu iduVarA = hdu.a(j42Var, ja3Var, wceVar, 48);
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
            String str = rsfVar.f;
            tfg tfgVar = rsfVar.g;
            LocalDate localDate = rsfVar.c;
            p45.c(str, null, yg8.n(hzg.i(phw.n(l7lVar, y29.J), pwt.b(y29.l)), ry8.d.d(wceVar), bb20.k), null, ofj.g, wceVar, 1572912, 4024);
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
            vlfVar.J(dpy.f(rsfVar.b), null, null, null, viy.Size200, 2, 1, null, null, null, wceVar, 1794048, 910);
            apy apyVarF = dpy.f(uq50.c0(R.string.hike_together_event_schedule, new Object[]{p9q.w(localDate), p9q.x(rsfVar.d, localDate, rsfVar.e, zIs24HourFormat)}, wceVar));
            uiy uiyVar = uiy.Size100;
            o29 o29Var = o29.d;
            vlfVar.I(apyVarF, null, null, o29Var, uiyVar, 2, 1, null, null, null, wceVar, 1794048, 0, 902);
            idu iduVarA2 = hdu.a(new j42(y29.C, true, new b31((byte) 25)), ja3Var, wceVar, 48);
            int iHashCode3 = Long.hashCode(wceVar.T);
            q2q q2qVarP3 = wceVar.p();
            o7l o7lVarF3 = e78.F(wceVar, l7lVar);
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, iduVarA2, wa1Var);
            h7z.f(wceVar, q2qVarP3, wa1Var2);
            u.A(iHashCode3, wceVar, wa1Var3, wceVar, qa0Var);
            h7z.f(wceVar, o7lVarF3, wa1Var4);
            if (tfgVar.b.isEmpty()) {
                wceVar.F0(-264197203);
                wceVar.w(false);
            } else {
                wceVar.F0(-264432648);
                e3o.c.k(tfgVar, null, function0, qw2.XSmall, wceVar, (i3 & 896) | 27648, 2);
                wceVar.w(false);
            }
            int i4 = rsfVar.h;
            vlfVar.I(dpy.f(uq50.V(R.plurals.hike_together_attending, i4, new Object[]{Integer.valueOf(i4)}, wceVar)), null, null, o29Var, uiy.Size150, 0, 0, null, null, null, wceVar, 24576, 0, 998);
            wceVar.w(true);
            wceVar.w(true);
            ofj ofjVar = ofj.p;
            zfx.a.getClass();
            mx8 mx8Var = mx8.a;
            ofjVar.o(bx8.z, null, null, m8g.Medium, null, wceVar, 3120, 20);
            wceVar.w(true);
            o7lVar2 = l7lVar;
        } else {
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new bj((Object) rsfVar, z, (Object) function0, (Object) o7lVar2, i2, (byte) 12);
        }
    }

    public static final void l(ysf ysfVar, Function1 function1, Function0 function0, o7l o7lVar, e1i e1iVar, rk5 rk5Var, int i2) {
        int i3;
        Function0 function2;
        wce wceVar;
        Object sncVar;
        pk5 pk5Var;
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(1445898583);
        if ((i2 & 6) == 0) {
            i3 = (wceVar2.h(ysfVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= wceVar2.j(function1) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            function2 = function0;
            i3 |= wceVar2.j(function2) ? 256 : 128;
        } else {
            function2 = function0;
        }
        if ((i2 & 3072) == 0) {
            i3 |= wceVar2.h(o7lVar) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i3 |= wceVar2.h(e1iVar) ? 16384 : 8192;
        }
        int i4 = i3;
        if (wceVar2.t0(i4 & 1, (i4 & 9363) != 9362)) {
            wceVar2.y0();
            if ((i2 & 1) != 0 && !wceVar2.R()) {
                wceVar2.w0();
            }
            wceVar2.x();
            Object objO0 = wceVar2.o0();
            pk5 pk5Var2 = qk5.a;
            if (objO0 == pk5Var2) {
                objO0 = pqw.b(new sd1(e1iVar, (byte) 10));
                wceVar2.R0(objO0);
            }
            w5x w5xVar = (w5x) objO0;
            int size = ysfVar.b.b.size() + ysfVar.a.b.size();
            Boolean bool = (Boolean) w5xVar.getValue();
            bool.getClass();
            Boolean boolValueOf = Boolean.valueOf(ysfVar.c);
            Integer numValueOf = Integer.valueOf(size);
            int i5 = i4 & 14;
            boolean z = (i5 == 4) | ((i4 & 896) == 256);
            Object objO1 = wceVar2.o0();
            if (z || objO1 == pk5Var2) {
                pk5Var = pk5Var2;
                sncVar = new snc(ysfVar, function2, w5xVar, null, (byte) 11);
                wceVar2.R0(sncVar);
            } else {
                pk5Var = pk5Var2;
                sncVar = objO1;
            }
            isg.l(bool, boolValueOf, numValueOf, (Function2) sncVar, wceVar2);
            o7l o7lVarD = phw.d(o7lVar, 1.0f);
            zfx.b.getClass();
            float f2 = y29.G;
            float f3 = y29.E;
            cso csoVar = new cso(f2, f3, f2, f3);
            boolean z2 = (i5 == 4) | ((i4 & SyslogConstants.LOG_ALERT) == 32);
            Object objO2 = wceVar2.o0();
            if (z2 || objO2 == pk5Var) {
                objO2 = new uxd(ysfVar, function1, HttpConstants.CR);
                wceVar2.R0(objO2);
            }
            wceVar = wceVar2;
            p45.d(o7lVarD, e1iVar, csoVar, null, null, null, false, null, (Function1) objO2, wceVar, (i4 >> 9) & SyslogConstants.LOG_ALERT, 504);
        } else {
            wceVar = wceVar2;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ob(ysfVar, function1, function0, o7lVar, e1iVar, i2);
        }
    }

    public static final void m(usf usfVar, Function1 function1, Function0 function0, o7l o7lVar, e1i e1iVar, rk5 rk5Var, int i2) {
        o7l o7lVar2;
        o7l o7lVar3;
        ysf ysfVar;
        o7l o7lVar4;
        function1.getClass();
        function0.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1144421462);
        int i3 = i2 | (wceVar.j(usfVar) ? 4 : 2) | (wceVar.j(function1) ? 32 : 16) | (wceVar.j(function0) ? 256 : 128) | 3072 | (wceVar.h(e1iVar) ? 16384 : 8192);
        boolean z = true;
        if (wceVar.t0(i3 & 1, (i3 & 9363) != 9362)) {
            wceVar.y0();
            if ((i2 & 1) == 0 || wceVar.R()) {
                o7lVar3 = l7l.b;
            } else {
                wceVar.w0();
                o7lVar3 = o7lVar;
            }
            wceVar.x();
            zsf zsfVar = (zsf) hvo.u(usfVar.h, wceVar, 0).getValue();
            Unit unit = Unit.a;
            int i4 = i3 & 14;
            boolean z2 = i4 == 4 || wceVar.j(usfVar);
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (z2 || objO0 == pk5Var) {
                objO0 = new q1d(usfVar, null, (byte) 6);
                wceVar.R0(objO0);
            }
            isg.k(wceVar, unit, (Function2) objO0);
            if (Intrinsics.f(zsfVar, xsf.a)) {
                wceVar.F0(9822592);
                o7l o7lVarD = phw.d(o7lVar3, 1.0f);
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
                hct hctVar = hct.k;
                mx8 mx8Var = zfx.a;
                hctVar.g(0, 2, wceVar, null, l29.d);
                wceVar.w(true);
                wceVar.w(false);
                o7lVar4 = o7lVar3;
            } else if (Intrinsics.f(zsfVar, wsf.a)) {
                wceVar.F0(10067182);
                if (i4 != 4 && !wceVar.j(usfVar)) {
                    z = false;
                }
                Object objO1 = wceVar.o0();
                if (z || objO1 == pk5Var) {
                    objO1 = new q2e(0, usfVar, usf.class, "refresh", "refresh()V", 0, (byte) 24);
                    wceVar.R0(objO1);
                }
                o7lVar4 = o7lVar3;
                dl5.m((Function0) ((dfh) objO1), o7lVar4, null, null, null, null, 0L, null, wceVar, 48, 252);
                wceVar.w(false);
            } else {
                if (!(zsfVar instanceof ysf)) {
                    throw yjx.p(wceVar, 277410711, false);
                }
                wceVar.F0(10234520);
                ysf ysfVar2 = (ysf) zsfVar;
                if (ysfVar2.a.b.isEmpty() && ysfVar2.b.b.isEmpty()) {
                    f6j.i(2131231259, yjx.h(10306843, R.string.hike_together_empty_invites_title, wceVar), new bpy(R.string.hike_together_empty_invites_body), new bpy(R.string.explore_trails), phw.d(o7lVar3, 1.0f), function0, null, 160.0f, wceVar, ((i3 << 9) & 458752) | 12582912, 64);
                    wceVar = wceVar;
                    wceVar.w(false);
                    o7lVar4 = o7lVar3;
                } else {
                    wceVar.F0(10830557);
                    if (i4 != 4 && !wceVar.j(usfVar)) {
                        z = false;
                    }
                    Object objO2 = wceVar.o0();
                    if (z || objO2 == pk5Var) {
                        ysfVar = ysfVar2;
                        q2e q2eVar = new q2e(0, usfVar, usf.class, "loadMore", "loadMore()V", 0, (byte) 25);
                        wceVar.R0(q2eVar);
                        objO2 = q2eVar;
                    } else {
                        ysfVar = ysfVar2;
                    }
                    o7l o7lVar5 = o7lVar3;
                    l(ysfVar, function1, (Function0) ((dfh) objO2), o7lVar5, e1iVar, wceVar, i3 & 64624);
                    o7lVar4 = o7lVar5;
                    wceVar.w(false);
                }
                wceVar.w(false);
            }
            o7lVar2 = o7lVar4;
        } else {
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new mb(usfVar, function1, function0, o7lVar2, e1iVar, i2);
        }
    }

    public static final void n(l6a l6aVar, rk5 rk5Var, int i2) {
        int i3;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1390390270);
        if ((i2 & 6) == 0) {
            i3 = i2 | (wceVar.h(l6aVar) ? 4 : 2);
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= wceVar.f(5) ? 32 : 16;
        }
        int i4 = i3;
        if (wceVar.t0(i4 & 1, (i4 & 19) != 18)) {
            l7l l7lVar = l7l.b;
            o7l o7lVarE = phw.e(l7lVar, 1.0f);
            zfx.b.getClass();
            x05 x05VarA = v05.a(new j42(y29.C, true, new b31((byte) 25)), jy9.o, wceVar, 0);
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
            h7z.f(wceVar, x05VarA, ik5.g);
            h7z.f(wceVar, q2qVarP, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF, ik5.d);
            vlf vlfVar = vlf.u;
            vlfVar.y(l6aVar.b, phw.e(l7lVar, 1.0f), new uhy(5), l29.d, riy.Size300, null, null, 0, 0, null, wceVar, ((i4 << 3) & 896) | 24624, 0, 992);
            bpy bpyVar = l6aVar.c;
            wceVar.F0(28164333);
            vlfVar.C(bpyVar, tiy.Size200, phw.e(l7lVar, 1.0f), null, new uhy(5), o29.d, 0, 0, null, wceVar, ((i4 << 9) & 57344) | 432, 0, 968);
            wceVar = wceVar;
            wceVar.w(false);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new jr(l6aVar, i2, (byte) 15);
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
    public static final void o(l6a l6aVar, xp3 xp3Var, Function0 function0, rk5 rk5Var, int i2) {
        int i3;
        wce wceVar;
        jy9 jy9Var = jy9.r;
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(1824290392);
        if ((i2 & 6) == 0) {
            i3 = (wceVar2.h(l6aVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= wceVar2.f(xp3Var.ordinal()) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= wceVar2.j(function0) ? 256 : 128;
        }
        if (wceVar2.t0(i3 & 1, (i3 & 147) != 146)) {
            bpy bpyVar = l6aVar.d;
            if (l6aVar.a.equals(new n6a(mnx.INSTANCE))) {
                wceVar2.F0(-1080801847);
                jy9Var.t(bpyVar, null, function0, null, xp3Var, false, false, null, null, 0, 0, wceVar2, (i3 & 896) | 48 | ((i3 << 9) & 57344), 0, 4072);
                wceVar = wceVar2;
                wceVar.w(false);
            } else {
                wceVar = wceVar2;
                wceVar.F0(-1080597464);
                jy9Var.E(bpyVar, null, function0, null, xp3Var, false, false, null, null, 0, 0, wceVar, (i3 & 896) | 48 | ((i3 << 9) & 57344), 4072);
                wceVar.w(false);
            }
        } else {
            wceVar = wceVar2;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new x0a((Object) l6aVar, (Object) xp3Var, function0, i2, (byte) 15);
        }
    }

    public static final void p(jph jphVar, o7l o7lVar, Function0 function0, Function0 function1, rk5 rk5Var, int i2) {
        jphVar.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1706432529);
        int i3 = i2 | (wceVar.h(jphVar) ? 4 : 2) | (wceVar.h(o7lVar) ? 32 : 16) | (wceVar.j(function0) ? 256 : 128) | (wceVar.j(function1) ? 2048 : 1024);
        if (wceVar.t0(i3 & 1, (i3 & 1171) != 1170)) {
            iph iphVar = jphVar.d;
            w2l w2lVar = w2l.n;
            o7l o7lVarI = phw.i(o7lVar, 208.0f, 0.0f, 2);
            int title = iphVar.getTitle();
            int details = iphVar.getDetails();
            int i4 = jphVar.a;
            int i5 = jphVar.c;
            xx8 xx8Var = new xx8(i4, i5);
            int i6 = i4 == i5 - 1 ? R.string.button_done : R.string.next_button_label;
            Integer numValueOf = Integer.valueOf(title);
            Integer numValueOf2 = Integer.valueOf(details);
            Integer numValueOf3 = Integer.valueOf(i6);
            boolean z = (i3 & 7168) == 2048;
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (z || objO0 == pk5Var) {
                objO0 = new hua(function1, (byte) 18);
                wceVar.R0(objO0);
            }
            Function0 function2 = (Function0) objO0;
            boolean z2 = (i3 & 896) == 256;
            Object objO1 = wceVar.o0();
            if (z2 || objO1 == pk5Var) {
                objO1 = new hua(function0, (byte) 19);
                wceVar.R0(objO1);
            }
            w2lVar.H0(o7lVarI, null, null, numValueOf, numValueOf2, numValueOf3, xx8Var, function2, (Function0) objO1, wceVar, 3072, 118);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new iqf((Object) jphVar, o7lVar, (Object) function0, (Object) function1, i2, (byte) 9);
        }
    }

    /* JADX WARN: Code duplicated, block: B:33:0x0057  */
    /* JADX WARN: Code duplicated, block: B:34:0x005a  */
    /* JADX WARN: Code duplicated, block: B:36:0x005e  */
    /* JADX WARN: Code duplicated, block: B:38:0x0065  */
    /* JADX WARN: Code duplicated, block: B:39:0x0068  */
    /* JADX WARN: Code duplicated, block: B:43:0x0072  */
    /* JADX WARN: Code duplicated, block: B:44:0x0074  */
    /* JADX WARN: Code duplicated, block: B:47:0x007d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:48:0x007f  */
    /* JADX WARN: Code duplicated, block: B:51:0x0084  */
    /* JADX WARN: Code duplicated, block: B:53:0x0087  */
    /* JADX WARN: Code duplicated, block: B:55:0x008b  */
    /* JADX WARN: Code duplicated, block: B:57:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:60:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:62:? A[RETURN, SYNTHETIC] */
    public static final void q(x8g x8gVar, o7l o7lVar, e9g e9gVar, fp9 fp9Var, rk5 rk5Var, int i2, int i3) {
        int i4;
        fp9 fp9Var2;
        int i5;
        boolean z;
        e9g e9gVar2;
        o7l o7lVar2;
        fp9 fp9Var3;
        f6s f6sVarE;
        float f2;
        x8gVar.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(770550680);
        if ((i2 & 6) == 0) {
            i4 = (wceVar.h(x8gVar) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        int i6 = i3 & 2;
        if (i6 != 0) {
            i4 |= 48;
        } else if ((i2 & 48) == 0) {
            i4 |= wceVar.h(o7lVar) ? 32 : 16;
        }
        int i7 = i4 | 384;
        int i8 = i3 & 8;
        if (i8 == 0) {
            if ((i2 & 3072) == 0) {
                fp9Var2 = fp9Var;
                i7 |= wceVar.h(fp9Var2) ? 2048 : 1024;
            }
            if ((i3 & 16) != 0) {
                i7 |= 24576;
            } else if ((i2 & 24576) == 0) {
                if (wceVar.h(null)) {
                    i5 = 16384;
                } else {
                    i5 = 8192;
                }
                i7 |= i5;
            }
            if ((i7 & 9363) != 9362) {
                z = true;
            } else {
                z = false;
            }
            if (wceVar.t0(i7 & 1, z)) {
                if (i6 != 0) {
                    o7lVar = l7l.b;
                }
                if (i8 != 0) {
                    fp9Var2 = null;
                }
                if (fp9Var2 != null) {
                    f2 = fp9Var2.b;
                } else {
                    zfx.b.getClass();
                    f2 = y29.l;
                }
                int i9 = i7;
                ofj ofjVar = ofj.p;
                o7l o7lVarI = hzg.i(o7lVar, pwt.b(f2));
                mx8 mx8Var = zfx.a;
                o7l o7lVarN = yg8.n(o7lVarI, ry8.d.d(wceVar), bb20.k);
                zfx.b.getClass();
                o7l o7lVarT = e78.T(ut3.F0(o7lVarN, y29.D), "ListItemImage.StaticIcon");
                l29 l29Var = l29.d;
                wceVar.F0(-1124155624);
                wceVar.w(false);
                int i10 = (i9 & 14) | ((i9 >> 3) & SyslogConstants.LOG_ALERT);
                c9g c9gVar = c9g.b;
                ofjVar.a(x8gVar, c9gVar, null, o7lVarT, null, l29Var, wceVar, i10, 16);
                e9gVar2 = c9gVar;
                fp9Var3 = fp9Var2;
                o7lVar2 = o7lVar;
            } else {
                wceVar.w0();
                e9gVar2 = e9gVar;
                o7lVar2 = o7lVar;
                fp9Var3 = fp9Var2;
            }
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new oq4((byte) 5, i2, i3, (Object) x8gVar, (Object) o7lVar2, (Object) e9gVar2, (Object) fp9Var3);
            }
        }
        i7 = i4 | 3456;
        fp9Var2 = fp9Var;
        if ((i3 & 16) != 0) {
            i7 |= 24576;
        } else if ((i2 & 24576) == 0) {
            if (wceVar.h(null)) {
                i5 = 16384;
            } else {
                i5 = 8192;
            }
            i7 |= i5;
        }
        if ((i7 & 9363) != 9362) {
            z = true;
        } else {
            z = false;
        }
        if (wceVar.t0(i7 & 1, z)) {
            if (i6 != 0) {
                o7lVar = l7l.b;
            }
            if (i8 != 0) {
                fp9Var2 = null;
            }
            if (fp9Var2 != null) {
                f2 = fp9Var2.b;
            } else {
                zfx.b.getClass();
                f2 = y29.l;
            }
            int i11 = i7;
            ofj ofjVar2 = ofj.p;
            o7l o7lVarI2 = hzg.i(o7lVar, pwt.b(f2));
            mx8 mx8Var2 = zfx.a;
            o7l o7lVarN2 = yg8.n(o7lVarI2, ry8.d.d(wceVar), bb20.k);
            zfx.b.getClass();
            o7l o7lVarT2 = e78.T(ut3.F0(o7lVarN2, y29.D), "ListItemImage.StaticIcon");
            l29 l29Var2 = l29.d;
            wceVar.F0(-1124155624);
            wceVar.w(false);
            int i12 = (i11 & 14) | ((i11 >> 3) & SyslogConstants.LOG_ALERT);
            c9g c9gVar2 = c9g.b;
            ofjVar2.a(x8gVar, c9gVar2, null, o7lVarT2, null, l29Var2, wceVar, i12, 16);
            e9gVar2 = c9gVar2;
            fp9Var3 = fp9Var2;
            o7lVar2 = o7lVar;
        } else {
            wceVar.w0();
            e9gVar2 = e9gVar;
            o7lVar2 = o7lVar;
            fp9Var3 = fp9Var2;
        }
        f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new oq4((byte) 5, i2, i3, (Object) x8gVar, (Object) o7lVar2, (Object) e9gVar2, (Object) fp9Var3);
        }
    }

    public static final void r(int i2, int i3, rk5 rk5Var, o7l o7lVar) {
        int i4;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(142863161);
        if ((i3 & 6) == 0) {
            i4 = (wceVar.f(i2) ? 4 : 2) | i3;
        } else {
            i4 = i3;
        }
        if ((i3 & 48) == 0) {
            i4 |= wceVar.h(null) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            i4 |= wceVar.h(o7lVar) ? 256 : 128;
        }
        byte b2 = 1;
        if (wceVar.t0(i4 & 1, (i4 & 147) != 146)) {
            zfx.b.getClass();
            o7l o7lVarT = e78.T(jq6.n(1.0f, yg8.n(phw.g(hzg.i(o7lVar, pwt.b(y29.l)), y29.J), ry8.d.d(wceVar), bb20.k), true), "ListItemImage.StaticImage");
            b2p b2pVarO0 = cn3.o0(i2, wceVar, i4 & 14);
            wceVar.F0(-275611881);
            wceVar.w(false);
            oo3.h(b2pVarO0, null, o7lVarT, null, ofj.g, 0.0f, null, wceVar, 24584, SyslogConstants.LOG_AUDIT);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new a1e(b2, i2, i3, o7lVar);
        }
    }

    public static void s(String str, boolean z) throws ParserException {
        if (!z) {
            throw ParserException.a(str, null);
        }
    }

    public static Intent t(long j2, Context context, String str) {
        context.getClass();
        Intent intent = new Intent(context, (Class<?>) GuideActivity.class);
        Bundle bundle = new Bundle();
        bundle.putLong("GuideIdKey", j2);
        if (str != null) {
            bundle.putString("GuideBackgroundColorHexStringKey", str);
        }
        intent.putExtras(bundle);
        return intent;
    }

    public static final Object u(fgh fghVar) {
        Class clsE = vbh.E(kf60.E(fghVar));
        if (clsE.isArray()) {
            Object objNewInstance = Array.newInstance(clsE.getComponentType(), 0);
            objNewInstance.getClass();
            return objNewInstance;
        }
        throw new zo6("Cannot instantiate the default empty array of type " + clsE.getSimpleName() + ", because it is not an array type");
    }

    public static final void v(m0i m0iVar, int i2, tfg tfgVar, boolean z, Function1 function1) {
        List list = tfgVar.b;
        if (list.isEmpty()) {
            return;
        }
        m0i.e(m0iVar, fbu.f(i2, "section-"), null, new gh5(true, -1697682665, new vu1(i2, (byte) 3)), 2);
        m0iVar.f(list.size(), new z5(new bxe((byte) 27), tfgVar, (byte) 14), new sk(tfgVar, (byte) 16), new gh5(true, 802480018, new ssf(tfgVar, z, function1)));
    }

    public static final void w(StringBuilder sb, StringBuilder sb2, int i2) {
        if (i2 < 10) {
            sb.append('0');
        }
        sb2.append(i2);
    }

    public static z36 x(y36 y36Var) {
        i16 g16Var;
        dvg status;
        i16 g16Var2;
        dvg status2;
        y36Var.getClass();
        l36 facebook = y36Var.getFacebook();
        i16 i16Var = null;
        if (facebook == null || (status2 = facebook.getStatus()) == null) {
            g16Var = null;
        } else {
            a16 a16Var = a16.FACEBOOK;
            a16Var.getClass();
            int i2 = f16.a[status2.ordinal()];
            if (i2 == 1) {
                g16Var = new g16(a16Var);
            } else if (i2 == 2) {
                g16Var = new h16(a16Var);
            } else {
                if (i2 != 3 && i2 != 4) {
                    k530.a();
                    return null;
                }
                g16Var = new e16(a16Var);
            }
        }
        l36 contactBook = y36Var.getContactBook();
        if (contactBook != null && (status = contactBook.getStatus()) != null) {
            a16 a16Var2 = a16.CONTACT_BOOK;
            a16Var2.getClass();
            int i3 = f16.a[status.ordinal()];
            if (i3 == 1) {
                g16Var2 = new g16(a16Var2);
            } else if (i3 == 2) {
                g16Var2 = new h16(a16Var2);
            } else {
                if (i3 != 3 && i3 != 4) {
                    k530.a();
                    return null;
                }
                g16Var2 = new e16(a16Var2);
            }
            i16Var = g16Var2;
        }
        return new z36(g16Var, i16Var);
    }

    public static final Object y(dos dosVar) {
        Class clsN;
        dosVar.getClass();
        Object objF = dosVar.F();
        if (!(dosVar instanceof ios) || !iyi.z((ios) dosVar)) {
            Iterator it = dosVar.a().iterator();
            boolean z = false;
            Object obj = null;
            while (true) {
                if (!it.hasNext()) {
                    if (!z) {
                        break;
                    }
                    break;
                }
                Object next = it.next();
                if (((vfh) next).b() != ufh.VALUE) {
                    if (!z) {
                        z = true;
                        obj = next;
                    }
                }
                obj = null;
                break;
            }
            vfh vfhVar = (vfh) obj;
            fgh type = vfhVar != null ? vfhVar.getType() : null;
            if (type != null && (clsN = iyi.N(type)) != null) {
                return iyi.v(clsN, dosVar).invoke(objF, null);
            }
        }
        return objF;
    }

    public static float z(EdgeEffect edgeEffect) {
        if (Build.VERSION.SDK_INT >= 31) {
            return yx9.b(edgeEffect);
        }
        return 0.0f;
    }
}
