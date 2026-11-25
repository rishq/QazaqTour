package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Rect;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.util.Log;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Magnifier;
import android.widget.PopupMenu;
import androidx.compose.foundation.b;
import ch.qos.logback.classic.Level;
import ch.qos.logback.core.net.SyslogConstants;
import com.qazaqtour.qazaqtour.R;
import com.qazaqtour.qazaqtour.ui.user.CalorieInfoFragment;
import com.qazaqtour.shared.premium.upsell.ui.embedded.TrailDetailsInlineUpsell$Type;
import com.google.android.gms.internal.ads.zzgwz;
import io.ktor.utils.io.ByteChannelKt;
import io.netty.channel.AdaptiveRecvByteBufAllocator;
import io.netty.handler.codec.http.HttpConstants;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Executor;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public class evg implements jj3, uff, aj6, hfq, tl6, nfy, vs30, tgu {
    public static boolean c;
    public static boolean d;
    public static final evg b = new evg();
    public static final evg e = new evg();
    public static final evg f = new evg();
    public static final evg g = new evg();
    public static final vie h = new vie(Double.MIN_VALUE, Double.MIN_VALUE, (n3l) null);
    public static final evg i = new evg();
    public static final evg j = new evg();
    public static final evg k = new evg();
    public static final evg l = new evg();
    public static final evg m = new evg();
    public static final evg n = new evg();
    public static final evg o = new evg();
    public static final j4o p = new j4o();
    public static final evg q = new evg();
    public static final evg r = new evg();
    public static final String[] s = {"android:visibilityPropagation:visibility", "android:visibilityPropagation:center"};
    public static final evg t = new evg();
    public static final evg u = new evg();
    public static final evg v = new evg();
    public static final evg w = new evg();
    public static final evg x = new evg();
    public static final evg y = new evg();

    public static vei N() {
        vei veiVarB = a.b();
        veiVarB.add(tee.b);
        veiVarB.add(tfe.b);
        veiVarB.add(ree.b);
        veiVarB.add(ife.b);
        veiVarB.add(afe.b);
        veiVarB.add(mee.b);
        veiVarB.add(hfe.b);
        veiVarB.add(age.b);
        veiVarB.add(ufe.b);
        nfe nfeVar = nfe.b;
        veiVarB.add(ofe.b);
        veiVarB.add(zee.b);
        veiVarB.add(jfe.b);
        veiVarB.add(lee.b);
        veiVarB.add(z0e.SaveLists);
        veiVarB.add(z0e.Navigate);
        return a.a(veiVarB);
    }

    public static CalorieInfoFragment R() {
        CalorieInfoFragment calorieInfoFragment = new CalorieInfoFragment();
        calorieInfoFragment.setArguments(ut3.X(new Pair("arg:show_own_chrome", false)));
        return calorieInfoFragment;
    }

    public static void U(View view, int i2, Function0 function0) {
        SpannableStringBuilder spannableStringBuilder;
        view.getClass();
        PopupMenu popupMenu = new PopupMenu(view.getContext(), view);
        popupMenu.inflate(R.menu.report_and_block_popup_menu);
        MenuItem menuItemFindItem = popupMenu.getMenu().findItem(R.id.report_post);
        menuItemFindItem.getClass();
        Context context = view.getContext();
        context.getClass();
        CharSequence title = menuItemFindItem.getTitle();
        if (title != null) {
            spannableStringBuilder = new SpannableStringBuilder(menuItemFindItem.getTitle());
            spannableStringBuilder.setSpan(new ForegroundColorSpan(new m05(R.attr.denaliColorTextError).a(context)), 0, title.length(), 17);
        } else {
            spannableStringBuilder = null;
        }
        menuItemFindItem.setTitle(spannableStringBuilder);
        popupMenu.setOnMenuItemClickListener(new kpd(function0, (byte) 2));
        popupMenu.setGravity(i2);
        popupMenu.show();
    }

    public static zi60 V(Object obj) {
        rh60 rh60Var = (rh60) obj;
        zi60 zi60Var = rh60Var.zzt;
        if (zi60Var != zi60.f) {
            return zi60Var;
        }
        zi60 zi60VarB = zi60.b();
        rh60Var.zzt = zi60VarB;
        return zi60VarB;
    }

    public static boolean W(int i2, m13 m13Var, Object obj) throws zzgwz {
        zq3 zq3Var = (zq3) m13Var.d;
        int i3 = m13Var.a;
        int i4 = i3 >>> 3;
        int i5 = i3 & 7;
        if (i5 == 0) {
            m13Var.y(0);
            ((zi60) obj).c(i4 << 3, Long.valueOf(zq3Var.t()));
            return true;
        }
        if (i5 == 1) {
            m13Var.y(1);
            ((zi60) obj).c((i4 << 3) | 1, Long.valueOf(zq3Var.s()));
            return true;
        }
        if (i5 == 2) {
            ((zi60) obj).c((i4 << 3) | 2, m13Var.D());
            return true;
        }
        if (i5 != 3) {
            if (i5 == 4) {
                if (i2 != 0) {
                    return false;
                }
                vf30.j("Protocol message end-group tag did not match expected tag.");
                return false;
            }
            if (i5 != 5) {
                vf30.c();
                return false;
            }
            m13Var.y(5);
            ((zi60) obj).c(5 | (i4 << 3), Integer.valueOf(zq3Var.m()));
            return true;
        }
        zi60 zi60VarB = zi60.b();
        int i6 = i4 << 3;
        int i7 = i2 + 1;
        if (i7 >= 100) {
            vf30.j("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
            return false;
        }
        while (m13Var.C() != Integer.MAX_VALUE && W(i7, m13Var, zi60VarB)) {
        }
        if ((i6 | 4) != m13Var.a) {
            vf30.j("Protocol message end-group tag did not match expected tag.");
            return false;
        }
        if (zi60VarB.e) {
            zi60VarB.e = false;
        }
        ((zi60) obj).c(i6 | 3, zi60VarB);
        return true;
    }

    public void A(int i2, rk5 rk5Var, jm9 jm9Var, m8g m8gVar, o7l o7lVar, boolean z) {
        int i3;
        m8g m8gVar2;
        o7l o7lVar2;
        ufx ufxVar;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(455708265);
        if ((i2 & 6) == 0) {
            i3 = ((i2 & 8) == 0 ? wceVar.h(jm9Var) : wceVar.j(jm9Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= wceVar.f(m8gVar.ordinal()) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= wceVar.h(o7lVar) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= wceVar.i(z) ? 2048 : 1024;
        }
        if (wceVar.t0(i3 & 1, (i3 & 1171) != 1170)) {
            ofj ofjVar = ofj.p;
            zfx.a.getClass();
            mx8 mx8Var = mx8.a;
            dx8 dx8Var = dx8.r;
            if (!z) {
                ufxVar = c29.d;
            } else if (jm9Var instanceof im9) {
                ufxVar = l29.d;
            } else {
                if (!(jm9Var instanceof hm9)) {
                    k530.a();
                    return;
                }
                ufxVar = m29.d;
            }
            m8gVar2 = m8gVar;
            ofjVar.o(dx8Var, "", o7lVar, m8gVar2, ufxVar, wceVar, (i3 & 896) | 48 | ((i3 << 6) & 7168), 0);
            o7lVar2 = o7lVar;
        } else {
            m8gVar2 = m8gVar;
            o7lVar2 = o7lVar;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new em9(this, jm9Var, m8gVar2, o7lVar2, z, i2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:37:0x006e  */
    /* JADX WARN: Code duplicated, block: B:39:0x0074  */
    /* JADX WARN: Code duplicated, block: B:40:0x0077  */
    /* JADX WARN: Code duplicated, block: B:44:0x0080  */
    /* JADX WARN: Code duplicated, block: B:45:0x0082  */
    /* JADX WARN: Code duplicated, block: B:48:0x008b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:49:0x008d  */
    /* JADX WARN: Code duplicated, block: B:50:0x0090  */
    /* JADX WARN: Code duplicated, block: B:52:0x00af  */
    /* JADX WARN: Code duplicated, block: B:55:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:57:? A[RETURN, SYNTHETIC] */
    public void B(pm9 pm9Var, Function0 function0, m8g m8gVar, o7l o7lVar, rk5 rk5Var, int i2, int i3) {
        int i4;
        o7l o7lVar2;
        boolean z;
        o7l o7lVar3;
        f6s f6sVarE;
        o7l o7lVar4;
        int i5;
        pm9Var.getClass();
        function0.getClass();
        m8gVar.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(614005245);
        if ((i2 & 6) == 0) {
            i4 = (wceVar.h(pm9Var) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= wceVar.j(function0) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i4 |= wceVar.f(m8gVar.ordinal()) ? 256 : 128;
        }
        int i6 = i3 & 8;
        if (i6 == 0) {
            if ((i2 & 3072) == 0) {
                o7lVar2 = o7lVar;
                i4 |= wceVar.h(o7lVar2) ? 2048 : 1024;
            }
            if ((i2 & 24576) == 0) {
                if (wceVar.h(this)) {
                    i5 = 16384;
                } else {
                    i5 = 8192;
                }
                i4 |= i5;
            }
            if ((i4 & 9363) != 9362) {
                z = true;
            } else {
                z = false;
            }
            if (wceVar.t0(i4 & 1, z)) {
                if (i6 != 0) {
                    o7lVar4 = l7l.b;
                } else {
                    o7lVar4 = o7lVar2;
                }
                n(pm9Var, im9.a, m8gVar, yg8.p(o7lVar4, function0, wceVar), null, wceVar, (i4 & 14) | 48 | (i4 & 896) | ((i4 << 3) & 458752), 16);
                o7lVar3 = o7lVar4;
            } else {
                wceVar.w0();
                o7lVar3 = o7lVar2;
            }
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new bi(this, pm9Var, function0, m8gVar, o7lVar3, i2, i3);
            }
        }
        i4 |= 3072;
        o7lVar2 = o7lVar;
        if ((i2 & 24576) == 0) {
            if (wceVar.h(this)) {
                i5 = 16384;
            } else {
                i5 = 8192;
            }
            i4 |= i5;
        }
        if ((i4 & 9363) != 9362) {
            z = true;
        } else {
            z = false;
        }
        if (wceVar.t0(i4 & 1, z)) {
            if (i6 != 0) {
                o7lVar4 = l7l.b;
            } else {
                o7lVar4 = o7lVar2;
            }
            n(pm9Var, im9.a, m8gVar, yg8.p(o7lVar4, function0, wceVar), null, wceVar, (i4 & 14) | 48 | (i4 & 896) | ((i4 << 3) & 458752), 16);
            o7lVar3 = o7lVar4;
        } else {
            wceVar.w0();
            o7lVar3 = o7lVar2;
        }
        f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new bi(this, pm9Var, function0, m8gVar, o7lVar3, i2, i3);
        }
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0057  */
    /* JADX WARN: Code duplicated, block: B:32:0x005d  */
    /* JADX WARN: Code duplicated, block: B:33:0x0060  */
    /* JADX WARN: Code duplicated, block: B:37:0x0069  */
    /* JADX WARN: Code duplicated, block: B:38:0x006b  */
    /* JADX WARN: Code duplicated, block: B:41:0x0074 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:42:0x0076  */
    /* JADX WARN: Code duplicated, block: B:43:0x0079  */
    /* JADX WARN: Code duplicated, block: B:45:0x009c  */
    /* JADX WARN: Code duplicated, block: B:48:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:50:? A[RETURN, SYNTHETIC] */
    public void C(pm9 pm9Var, m8g m8gVar, o7l o7lVar, Boolean bool, rk5 rk5Var, int i2, int i3) {
        int i4;
        Boolean bool2;
        boolean z;
        o7l o7lVar2;
        Boolean bool3;
        f6s f6sVarE;
        int i5;
        pm9Var.getClass();
        m8gVar.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-965294145);
        if ((i2 & 6) == 0) {
            i4 = (wceVar.h(pm9Var) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= wceVar.f(m8gVar.ordinal()) ? 32 : 16;
        }
        int i6 = i4 | 384;
        int i7 = i3 & 8;
        if (i7 == 0) {
            if ((i2 & 3072) == 0) {
                bool2 = bool;
                i6 |= wceVar.h(bool2) ? 2048 : 1024;
            }
            if ((i2 & 24576) == 0) {
                if (wceVar.h(this)) {
                    i5 = 16384;
                } else {
                    i5 = 8192;
                }
                i6 |= i5;
            }
            if ((i6 & 9363) != 9362) {
                z = true;
            } else {
                z = false;
            }
            if (wceVar.t0(i6 & 1, z)) {
                if (i7 != 0) {
                    bool3 = null;
                } else {
                    bool3 = bool2;
                }
                int i8 = i6 << 3;
                jm9 jm9Var = im9.a;
                o7lVar2 = l7l.b;
                n(pm9Var, jm9Var, m8gVar, o7lVar2, bool3, wceVar, (i6 & 14) | 48 | (i8 & 896) | (i8 & 7168) | (57344 & i8) | (i8 & 458752), 0);
            } else {
                wceVar.w0();
                o7lVar2 = o7lVar;
                bool3 = bool2;
            }
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new bi((byte) 8, i2, i3, (Object) this, (Object) pm9Var, (Object) m8gVar, (Object) o7lVar2, (Object) bool3);
            }
        }
        i6 = i4 | 3456;
        bool2 = bool;
        if ((i2 & 24576) == 0) {
            if (wceVar.h(this)) {
                i5 = 16384;
            } else {
                i5 = 8192;
            }
            i6 |= i5;
        }
        if ((i6 & 9363) != 9362) {
            z = true;
        } else {
            z = false;
        }
        if (wceVar.t0(i6 & 1, z)) {
            if (i7 != 0) {
                bool3 = null;
            } else {
                bool3 = bool2;
            }
            int i9 = i6 << 3;
            jm9 jm9Var2 = im9.a;
            o7lVar2 = l7l.b;
            n(pm9Var, jm9Var2, m8gVar, o7lVar2, bool3, wceVar, (i6 & 14) | 48 | (i9 & 896) | (i9 & 7168) | (57344 & i9) | (i9 & 458752), 0);
        } else {
            wceVar.w0();
            o7lVar2 = o7lVar;
            bool3 = bool2;
        }
        f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new bi((byte) 8, i2, i3, (Object) this, (Object) pm9Var, (Object) m8gVar, (Object) o7lVar2, (Object) bool3);
        }
    }

    public void D(vfx vfxVar, gh5 gh5Var, gh5 gh5Var2, o7l o7lVar, rk5 rk5Var, int i2) {
        int i3;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-327083366);
        if ((i2 & 6) == 0) {
            i3 = (wceVar.h(vfxVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= wceVar.j(gh5Var) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= wceVar.j(gh5Var2) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= wceVar.h(o7lVar) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i3 |= wceVar.h(this) ? 16384 : 8192;
        }
        if (wceVar.t0(i3 & 1, (i3 & 9363) != 9362)) {
            wceVar.y0();
            if ((i2 & 1) != 0 && !wceVar.R()) {
                wceVar.w0();
            }
            wceVar.x();
            i(new wf20(u94.None, vfxVar, gh5Var, gh5Var2), o7lVar, wceVar, (i3 >> 6) & 1008);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new s6p((Object) this, (Object) vfxVar, (Object) gh5Var, (Object) gh5Var2, (Object) o7lVar, i2, (byte) 14);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object E(y20 y20Var, boolean z, Function2 function2, yk6 yk6Var) {
        ofc ofcVar;
        nnx nnxVar;
        if (yk6Var instanceof ofc) {
            ofcVar = (ofc) yk6Var;
            int i2 = ofcVar.l;
            if ((i2 & Level.ALL_INT) != 0) {
                ofcVar.l = i2 - Level.ALL_INT;
            } else {
                ofcVar = new ofc(this, yk6Var);
            }
        } else {
            ofcVar = new ofc(this, yk6Var);
        }
        Object objK = ofcVar.j;
        Object obj = vo6.COROUTINE_SUSPENDED;
        int i3 = ofcVar.l;
        if (i3 == 0) {
            hzg.W(objK);
            y20.Companion.getClass();
            nnx nnxVarA = b20.a(y20Var);
            ofcVar.h = nnxVarA;
            ofcVar.i = z;
            ofcVar.l = 1;
            objK = K(z, function2, ofcVar);
            if (objK == obj) {
                return obj;
            }
            nnxVar = nnxVarA;
        } else {
            if (i3 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            z = ofcVar.i;
            nnxVar = ofcVar.h;
            hzg.W(objK);
        }
        return new wl10(nnxVar, (tfg) objK, z ? iz4.j(jnx.INSTANCE, mnx.INSTANCE) : iz4.j(jnx.INSTANCE, mnx.INSTANCE, lnx.INSTANCE));
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0077  */
    /* JADX WARN: Code duplicated, block: B:21:0x0081 A[LOOP:0: B:17:0x0071->B:21:0x0081, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:24:0x0089  */
    /* JADX WARN: Code duplicated, block: B:27:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:30:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:31:0x00b5 A[PHI: r1 r4 r5 r6 r10
  0x00b5: PHI (r1v7 java.util.List) = (r1v3 java.util.List), (r1v4 java.util.List), (r1v8 java.util.List), (r1v8 java.util.List) binds: [B:34:0x00bc, B:30:0x00b2, B:39:0x00e1, B:40:0x00e3] A[DONT_GENERATE, DONT_INLINE]
  0x00b5: PHI (r4v6 java.util.List) = (r4v2 java.util.List), (r4v3 java.util.List), (r4v7 java.util.List), (r4v7 java.util.List) binds: [B:34:0x00bc, B:30:0x00b2, B:39:0x00e1, B:40:0x00e3] A[DONT_GENERATE, DONT_INLINE]
  0x00b5: PHI (r5v7 java.util.List) = (r5v3 java.util.List), (r5v4 java.util.List), (r5v8 java.util.List), (r5v8 java.util.List) binds: [B:34:0x00bc, B:30:0x00b2, B:39:0x00e1, B:40:0x00e3] A[DONT_GENERATE, DONT_INLINE]
  0x00b5: PHI (r6v15 kotlin.jvm.functions.Function2) = 
  (r6v0 kotlin.jvm.functions.Function2)
  (r6v1 kotlin.jvm.functions.Function2)
  (r6v16 kotlin.jvm.functions.Function2)
  (r6v16 kotlin.jvm.functions.Function2)
 binds: [B:34:0x00bc, B:30:0x00b2, B:39:0x00e1, B:40:0x00e3] A[DONT_GENERATE, DONT_INLINE]
  0x00b5: PHI (r10v5 java.util.Iterator) = (r10v2 java.util.Iterator), (r10v3 java.util.Iterator), (r10v6 java.util.Iterator), (r10v6 java.util.Iterator) binds: [B:34:0x00bc, B:30:0x00b2, B:39:0x00e1, B:40:0x00e3] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:32:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:33:0x00b9 A[PHI: r1 r4 r5 r6 r9 r10
  0x00b9: PHI (r1v3 java.util.List) = (r1v4 java.util.List), (r1v5 java.util.List) binds: [B:29:0x00b0, B:32:0x00b7] A[DONT_GENERATE, DONT_INLINE]
  0x00b9: PHI (r4v2 java.util.List) = (r4v3 java.util.List), (r4v4 java.util.List) binds: [B:29:0x00b0, B:32:0x00b7] A[DONT_GENERATE, DONT_INLINE]
  0x00b9: PHI (r5v3 java.util.List) = (r5v4 java.util.List), (r5v5 java.util.List) binds: [B:29:0x00b0, B:32:0x00b7] A[DONT_GENERATE, DONT_INLINE]
  0x00b9: PHI (r6v0 kotlin.jvm.functions.Function2) = (r6v1 kotlin.jvm.functions.Function2), (r6v4 kotlin.jvm.functions.Function2) binds: [B:29:0x00b0, B:32:0x00b7] A[DONT_GENERATE, DONT_INLINE]
  0x00b9: PHI (r9v1 ko1) = (r9v2 ko1), (r9v4 ko1) binds: [B:29:0x00b0, B:32:0x00b7] A[DONT_GENERATE, DONT_INLINE]
  0x00b9: PHI (r10v2 java.util.Iterator) = (r10v3 java.util.Iterator), (r10v4 java.util.Iterator) binds: [B:29:0x00b0, B:32:0x00b7] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:35:0x00be  */
    /* JADX WARN: Code duplicated, block: B:44:0x0085 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:30:0x00b2 -> B:31:0x00b5). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:34:0x00bc -> B:31:0x00b5). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:36:0x00dc -> B:38:0x00df). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:31:0x00b5
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public java.io.Serializable F(kotlin.jvm.functions.Function2 r9, defpackage.vei r10, defpackage.yk6 r11) {
        /*
            Method dump skipped, instruction units count: 246
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.evg.F(kotlin.jvm.functions.Function2, vei, yk6):java.io.Serializable");
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0051  */
    /* JADX WARN: Code duplicated, block: B:24:0x007e A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:25:0x007f  */
    /* JADX WARN: Code duplicated, block: B:28:0x0087  */
    /* JADX WARN: Code duplicated, block: B:33:0x005f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:35:0x0063 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x007f -> B:26:0x0083). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public java.io.Serializable G(kotlin.jvm.functions.Function2 r7, defpackage.vei r8, defpackage.yk6 r9) {
        /*
            r6 = this;
            boolean r0 = r9 instanceof defpackage.qfc
            if (r0 == 0) goto L13
            r0 = r9
            qfc r0 = (defpackage.qfc) r0
            int r1 = r0.o
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.o = r1
            goto L18
        L13:
            qfc r0 = new qfc
            r0.<init>(r6, r9)
        L18:
            java.lang.Object r6 = r0.m
            vo6 r9 = defpackage.vo6.COROUTINE_SUSPENDED
            int r1 = r0.o
            r2 = 1
            if (r1 == 0) goto L3c
            if (r1 != r2) goto L35
            bge r7 = r0.l
            java.util.Iterator r8 = r0.k
            java.util.List r1 = r0.j
            java.util.List r1 = (java.util.List) r1
            java.util.List r3 = r0.i
            java.util.List r3 = (java.util.List) r3
            kotlin.jvm.functions.Function2 r4 = r0.h
            defpackage.hzg.W(r6)
            goto L83
        L35:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r6)
            r6 = 0
            return r6
        L3c:
            java.util.ArrayList r6 = defpackage.rr4.y(r6)
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            r3 = 0
            java.util.ListIterator r8 = r8.listIterator(r3)
            r3 = r6
        L4b:
            boolean r6 = r8.hasNext()
            if (r6 == 0) goto L8c
            java.lang.Object r6 = r8.next()
            ko1 r6 = (defpackage.ko1) r6
            boolean r4 = r6 instanceof defpackage.z0e
            if (r4 == 0) goto L5f
            r3.add(r6)
            goto L4b
        L5f:
            boolean r4 = r6 instanceof defpackage.bge
            if (r4 == 0) goto L4b
            r0.h = r7
            r4 = r3
            java.util.List r4 = (java.util.List) r4
            r0.i = r4
            r4 = r1
            java.util.List r4 = (java.util.List) r4
            r0.j = r4
            r0.k = r8
            r4 = r6
            bge r4 = (defpackage.bge) r4
            r0.l = r4
            r0.o = r2
            java.lang.Object r4 = r7.invoke(r6, r0)
            if (r4 != r9) goto L7f
            return r9
        L7f:
            r5 = r7
            r7 = r6
            r6 = r4
            r4 = r5
        L83:
            boolean r6 = r6 instanceof defpackage.mnx
            if (r6 == 0) goto L8a
            r1.add(r7)
        L8a:
            r7 = r4
            goto L4b
        L8c:
            java.lang.Iterable r3 = (java.lang.Iterable) r3
            java.util.List r6 = kotlin.collections.CollectionsKt.v0(r3)
            java.util.Collection r6 = (java.util.Collection) r6
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            java.util.ArrayList r6 = kotlin.collections.CollectionsKt.s0(r6, r1)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.evg.G(kotlin.jvm.functions.Function2, vei, yk6):java.io.Serializable");
    }

    public void H(fq00 fq00Var) {
        View view = fq00Var.b;
        HashMap map = fq00Var.a;
        Integer numValueOf = (Integer) map.get("android:visibility:visibility");
        if (numValueOf == null) {
            numValueOf = Integer.valueOf(view.getVisibility());
        }
        map.put("android:visibilityPropagation:visibility", numValueOf);
        int[] iArr = {iRound, 0};
        view.getLocationOnScreen(iArr);
        int iRound = Math.round(view.getTranslationX()) + iArr[0];
        iArr[0] = (view.getWidth() / 2) + iRound;
        int iRound2 = Math.round(view.getTranslationY()) + iArr[1];
        iArr[1] = iRound2;
        iArr[1] = (view.getHeight() / 2) + iRound2;
        map.put("android:visibilityPropagation:center", iArr);
    }

    public List I(Executor executor) {
        return Collections.singletonList(new ul8(executor));
    }

    public List J() {
        return Collections.EMPTY_LIST;
    }

    /* JADX WARN: Code duplicated, block: B:136:0x02f4  */
    /* JADX WARN: Code duplicated, block: B:139:0x031f  */
    /* JADX WARN: Code duplicated, block: B:141:0x033b  */
    /* JADX WARN: Code duplicated, block: B:142:0x0344  */
    /* JADX WARN: Code duplicated, block: B:33:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:35:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:36:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:38:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:39:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:41:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:42:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:44:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:45:0x0100  */
    /* JADX WARN: Code duplicated, block: B:47:0x0108  */
    /* JADX WARN: Code duplicated, block: B:48:0x0122  */
    /* JADX WARN: Code duplicated, block: B:50:0x012a  */
    /* JADX WARN: Code duplicated, block: B:51:0x0138  */
    /* JADX WARN: Code duplicated, block: B:53:0x0140  */
    /* JADX WARN: Code duplicated, block: B:54:0x014e  */
    /* JADX WARN: Code duplicated, block: B:56:0x0156  */
    /* JADX WARN: Code duplicated, block: B:57:0x0164  */
    /* JADX WARN: Code duplicated, block: B:59:0x016c  */
    /* JADX WARN: Code duplicated, block: B:60:0x017a  */
    /* JADX WARN: Code duplicated, block: B:62:0x0182  */
    /* JADX WARN: Code duplicated, block: B:63:0x0190  */
    /* JADX WARN: Code duplicated, block: B:65:0x0198  */
    /* JADX WARN: Code duplicated, block: B:66:0x01a6  */
    /* JADX WARN: Code duplicated, block: B:68:0x01ae  */
    /* JADX WARN: Code duplicated, block: B:69:0x01bc  */
    /* JADX WARN: Code duplicated, block: B:71:0x01c4  */
    /* JADX WARN: Code duplicated, block: B:72:0x01d2  */
    /* JADX WARN: Code duplicated, block: B:74:0x01da  */
    /* JADX WARN: Code duplicated, block: B:75:0x01e8  */
    /* JADX WARN: Code duplicated, block: B:77:0x01f0  */
    /* JADX WARN: Code duplicated, block: B:78:0x01fe  */
    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    /* JADX WARN: Code duplicated, block: B:80:0x0206  */
    /* JADX WARN: Code duplicated, block: B:81:0x0214  */
    /* JADX WARN: Code duplicated, block: B:83:0x021c  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:133:0x02db -> B:134:0x02ed). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:139:0x031f -> B:140:0x0326). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public java.lang.Object K(boolean r17, kotlin.jvm.functions.Function2 r18, defpackage.yk6 r19) {
        /*
            Method dump skipped, instruction units count: 845
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.evg.K(boolean, kotlin.jvm.functions.Function2, yk6):java.lang.Object");
    }

    public List L(String str) {
        str.getClass();
        t8h t8hVar = u8h.d;
        t8hVar.getClass();
        return ((i010) t8hVar.b(i010.Companion.serializer(), str)).a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object M(ko1 ko1Var, Function2 function2, yk6 yk6Var) {
        sfc sfcVar;
        if (yk6Var instanceof sfc) {
            sfcVar = (sfc) yk6Var;
            int i2 = sfcVar.j;
            if ((i2 & Level.ALL_INT) != 0) {
                sfcVar.j = i2 - Level.ALL_INT;
            } else {
                sfcVar = new sfc(this, yk6Var);
            }
        } else {
            sfcVar = new sfc(this, yk6Var);
        }
        Object objInvoke = sfcVar.h;
        Object obj = vo6.COROUTINE_SUSPENDED;
        int i3 = sfcVar.j;
        if (i3 == 0) {
            hzg.W(objInvoke);
            if (ko1Var != null) {
                if (ko1Var instanceof bge) {
                    sfcVar.j = 1;
                    objInvoke = function2.invoke(ko1Var, sfcVar);
                    if (objInvoke == obj) {
                        return obj;
                    }
                } else if (ko1Var instanceof z0e) {
                    return new nfc(true, true);
                }
            }
            k530.a();
            return null;
        }
        if (i3 != 1) {
            k530.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        hzg.W(objInvoke);
        nnx nnxVar = (nnx) objInvoke;
        if (nnxVar != null) {
            if (nnxVar instanceof lnx) {
                return new nfc(false, false);
            }
            if (nnxVar instanceof mnx) {
                return new nfc(true, false);
            }
        }
        k530.a();
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0040  */
    public long O(ViewGroup viewGroup, lp00 lp00Var, fq00 fq00Var, fq00 fq00Var2) {
        int i2;
        int iCenterX;
        int[] iArr;
        int[] iArr2;
        Integer num;
        Rect rect;
        if (fq00Var == null && fq00Var2 == null) {
            return 0L;
        }
        vzd vzdVar = lp00Var.x;
        Rect rect2 = null;
        if (vzdVar != null) {
            switch (vzdVar.a) {
                case 0:
                    rect = vzdVar.b;
                    rect2 = rect;
                    break;
                default:
                    rect = vzdVar.b;
                    if (!rect.isEmpty()) {
                        rect2 = rect;
                    }
                    break;
            }
        }
        int i3 = -1;
        if (fq00Var2 != null) {
            int iIntValue = 8;
            if (fq00Var != null && (num = (Integer) fq00Var.a.get("android:visibilityPropagation:visibility")) != null) {
                iIntValue = num.intValue();
            }
            if (iIntValue == 0) {
                i2 = -1;
            } else {
                fq00Var = fq00Var2;
                i2 = 1;
            }
        } else {
            i2 = -1;
        }
        int i4 = (fq00Var == null || (iArr2 = (int[]) fq00Var.a.get("android:visibilityPropagation:center")) == null) ? -1 : iArr2[0];
        if (fq00Var != null && (iArr = (int[]) fq00Var.a.get("android:visibilityPropagation:center")) != null) {
            i3 = iArr[1];
        }
        int[] iArr3 = new int[2];
        viewGroup.getLocationOnScreen(iArr3);
        int iRound = Math.round(viewGroup.getTranslationX()) + iArr3[0];
        int iRound2 = Math.round(viewGroup.getTranslationY()) + iArr3[1];
        int width = viewGroup.getWidth() + iRound;
        viewGroup.getHeight();
        if (rect2 != null) {
            iCenterX = rect2.centerX();
            rect2.centerY();
        } else {
            iCenterX = (iRound + width) / 2;
        }
        float fAbs = (Math.abs(iCenterX - i4) + (i3 - iRound2)) / viewGroup.getHeight();
        long jN = lp00Var.n();
        if (jN < 0) {
            jN = 300;
        }
        return Math.round(((jN * ((long) i2)) / 3.0f) * fAbs);
    }

    public void P(int i2, int i3, rk5 rk5Var, o7l o7lVar, Function0 function0) {
        o7l o7lVar2;
        function0.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1385915094);
        int i4 = i3 | (wceVar.j(function0) ? 4 : 2) | 48 | (wceVar.f(i2) ? 256 : 128);
        if (wceVar.t0(i4 & 1, (i4 & 147) != 146)) {
            owt owtVar = pwt.a;
            o7lVar2 = l7l.b;
            o7l o7lVarN = phw.n(b.c(isg.X(o7lVar2, 8.0f, owtVar, false, 28), false, uq50.d0(wceVar, R.string.compass_button), new put(0), function0, 9), a8g.MEDIUM.m10getAccessibleSizeD9Ej5fM());
            mx8 mx8Var = zfx.a;
            o7l o7lVarC = u2j.C(yg8.n(o7lVarN, py8.d.d(wceVar), owtVar), "compass_button", wceVar);
            mok mokVarC = rj3.c(jy9.g, false);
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
            h7z.f(wceVar, mokVarC, ik5.g);
            h7z.f(wceVar, q2qVarP, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF, ik5.d);
            oo3.h(cn3.o0(R.drawable.compass_arrow, wceVar, 0), uq50.d0(wceVar, R.string.compass_button_content_description), a930.P(ut3.F0(phw.d(o7lVar2, 1.0f), 4.0f), i2), null, null, 0.0f, null, wceVar, 8, SyslogConstants.LOG_CLOCK);
            wceVar.w(true);
        } else {
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new fe(this, function0, o7lVar2, i2, i3);
        }
    }

    @Override // defpackage.tl6
    public Object Q(Object obj) {
        return Short.valueOf(((pbt) obj).string());
    }

    public String S(List list) {
        t8h t8hVar = u8h.d;
        i010 i010Var = new i010(list);
        t8hVar.getClass();
        return t8hVar.c(i010.Companion.serializer(), i010Var);
    }

    public boolean T(String str) {
        Set set = qp6.a;
        if (set.contains(this)) {
            return false;
        }
        try {
            String str2 = null;
            if (!set.contains(this)) {
                try {
                    float[] fArr = new float[30];
                    for (int i2 = 0; i2 < 30; i2++) {
                        fArr[i2] = 0.0f;
                    }
                    b7l b7lVar = b7l.a;
                    String[] strArrG = b7l.g(y6l.MTML_INTEGRITY_DETECT, new float[][]{fArr}, new String[]{str});
                    if (strArrG == null || (str2 = strArrG[0]) == null) {
                        str2 = "none";
                    }
                } catch (Throwable th) {
                    qp6.a(this, th);
                }
            }
            return !"none".equals(str2);
        } catch (Throwable th2) {
            qp6.a(this, th2);
            return false;
        }
    }

    @Override // defpackage.jj3
    public Rect a(Activity activity) throws Exception {
        Configuration configuration = activity.getResources().getConfiguration();
        try {
            Field declaredField = Configuration.class.getDeclaredField("windowConfiguration");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(configuration);
            Object objInvoke = obj.getClass().getDeclaredMethod("getBounds", null).invoke(obj, null);
            objInvoke.getClass();
            return new Rect((Rect) objInvoke);
        } catch (Exception e2) {
            if (!(e2 instanceof NoSuchFieldException) && !(e2 instanceof NoSuchMethodException) && !(e2 instanceof IllegalAccessException) && !(e2 instanceof InvocationTargetException)) {
                throw e2;
            }
            jj3.c0.getClass();
            Log.w(ij3.b, e2);
            return chg.e.a(activity);
        }
    }

    @Override // defpackage.hfq
    public boolean b() {
        return false;
    }

    @Override // defpackage.hfq
    public c6j c(View view, boolean z, long j2, float f2, float f3, boolean z2, j39 j39Var, float f4) {
        return new c6j((Object) new Magnifier(view), (byte) 8);
    }

    @Override // defpackage.aj6
    public qi6 d() {
        return q5n.a;
    }

    @Override // defpackage.tgu
    public mxt e(qi6 qi6Var, String str, String str2, suw suwVar, ub2 ub2Var, List list) {
        qi6Var.getClass();
        suwVar.getClass();
        list.getClass();
        return new mxt(vgu.RECORD_AND_SAMPLE, new ub2(0, (LinkedHashMap) null, 7), qi6Var.d().a().b());
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0057  */
    /* JADX WARN: Code duplicated, block: B:24:0x005a  */
    /* JADX WARN: Code duplicated, block: B:27:0x0061  */
    /* JADX WARN: Code duplicated, block: B:28:0x0067  */
    /* JADX WARN: Code duplicated, block: B:30:0x006f  */
    /* JADX WARN: Code duplicated, block: B:31:0x0072  */
    /* JADX WARN: Code duplicated, block: B:35:0x007b  */
    /* JADX WARN: Code duplicated, block: B:36:0x007e  */
    /* JADX WARN: Code duplicated, block: B:39:0x008c  */
    /* JADX WARN: Code duplicated, block: B:40:0x008e  */
    /* JADX WARN: Code duplicated, block: B:43:0x0097  */
    /* JADX WARN: Code duplicated, block: B:52:0x00b7 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:53:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:56:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:57:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:60:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:62:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:64:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:67:0x012c  */
    /* JADX WARN: Code duplicated, block: B:68:0x0130  */
    /* JADX WARN: Code duplicated, block: B:70:0x0188  */
    /* JADX WARN: Code duplicated, block: B:73:0x0195  */
    /* JADX WARN: Code duplicated, block: B:75:? A[RETURN, SYNTHETIC] */
    public void f(ks ksVar, o7l o7lVar, y3e y3eVar, ufx ufxVar, Function1 function1, Function0 function0, Function1 function2, rk5 rk5Var, int i2, int i3) {
        y3e y3eVarK;
        int i4;
        ufx ufxVar2;
        int i5;
        int i6;
        int i7;
        Function0 function3;
        int i8;
        int i9;
        int i10;
        int i11;
        byte b2;
        boolean z;
        o7l o7lVar2;
        ufx ufxVar3;
        y3e y3eVar2;
        f6s f6sVarE;
        byte b3;
        ufx ufxVar4;
        l7l l7lVar;
        o7l o7lVar3;
        ufx ufxVar5;
        Function0 function4;
        Object objO0;
        vuh vuhVar;
        ksVar.getClass();
        function2.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1421164988);
        int i12 = i2 | (wceVar.h(ksVar) ? 4 : 2);
        int i13 = i12 | 48;
        int i14 = i3 & 4;
        if (i14 != 0) {
            i4 = i12 | 432;
            y3eVarK = y3eVar;
        } else {
            y3eVarK = y3eVar;
            i4 = i13 | (wceVar.j(y3eVarK) ? 256 : 128);
        }
        int i15 = i4 | 3072;
        if ((i3 & 16) == 0) {
            ufxVar2 = ufxVar;
            int i16 = wceVar.h(ufxVar2) ? 16384 : 8192;
            int i17 = i15 | i16;
            if (wceVar.j(function1)) {
                i5 = 131072;
            } else {
                i5 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
            }
            i6 = i17 | i5;
            i7 = i3 & 64;
            if (i7 != 0) {
                i9 = i6 | 1572864;
                function3 = function0;
            } else {
                function3 = function0;
                if (wceVar.j(function3)) {
                    i8 = ByteChannelKt.CHANNEL_MAX_SIZE;
                } else {
                    i8 = 524288;
                }
                i9 = i6 | i8;
            }
            if (wceVar.j(function2)) {
                i10 = 8388608;
            } else {
                i10 = 4194304;
            }
            i11 = i9 | i10;
            b2 = 1;
            if ((4793491 & i11) != 4793490) {
                z = true;
            } else {
                z = false;
            }
            if (wceVar.t0(i11 & 1, z)) {
                wceVar.y0();
                b3 = 6;
                if ((i2 & 1) != 0 || wceVar.R()) {
                    if (i14 != 0) {
                        y3eVarK = szr.K(246539240, wceVar, new jq(ksVar, b2));
                    }
                    if ((i3 & 16) != 0) {
                        mx8 mx8Var = zfx.a;
                        ufxVar4 = py8.d;
                        i11 &= -57345;
                    } else {
                        ufxVar4 = ufxVar2;
                    }
                    l7lVar = l7l.b;
                    if (i7 != 0) {
                        objO0 = wceVar.o0();
                        if (objO0 == qk5.a) {
                            objO0 = new u6(b3);
                            wceVar.R0(objO0);
                        }
                        y3eVar2 = y3eVarK;
                        o7lVar3 = l7lVar;
                        ufxVar5 = ufxVar4;
                        function4 = (Function0) objO0;
                    } else {
                        y3eVar2 = y3eVarK;
                        o7lVar3 = l7lVar;
                        ufxVar5 = ufxVar4;
                        function4 = function3;
                    }
                } else {
                    wceVar.w0();
                    if ((i3 & 16) != 0) {
                        i11 &= -57345;
                    }
                    ufxVar5 = ufxVar2;
                    function4 = function3;
                    y3eVar2 = y3eVarK;
                    o7lVar3 = o7lVar;
                }
                wceVar.x();
                xr xrVar = new xr();
                function2.invoke(xrVar);
                int i18 = i11 & 14;
                keh.s(ksVar, wceVar, i18);
                o7l o7lVarD = phw.d(o7lVar3, 1.0f);
                mok mokVarC = rj3.c(jy9.j, false);
                int iHashCode = Long.hashCode(wceVar.T);
                q2q q2qVarP = wceVar.p();
                o7l o7lVarF = e78.F(wceVar, o7lVarD);
                jk5.j0.getClass();
                vuhVar = ik5.b;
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
                int i19 = i11 << 6;
                keh.r(ksVar, new d7w(null, xrVar.a), null, null, y3eVar2, null, ufxVar5, function1, function4, false, null, wceVar, (57344 & i19) | i18 | 196608 | (3670016 & i19) | (29360128 & i19) | (i19 & 234881024), 0, 1548);
                wceVar.w(true);
                ufxVar3 = ufxVar5;
                function3 = function4;
                o7lVar2 = o7lVar3;
            } else {
                wceVar.w0();
                o7lVar2 = o7lVar;
                ufxVar3 = ufxVar2;
                y3eVar2 = y3eVarK;
            }
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new oq(this, ksVar, o7lVar2, y3eVar2, ufxVar3, function1, function3, function2, i2, i3, (byte) 0);
            }
        }
        ufxVar2 = ufxVar;
        int i110 = i15 | i16;
        if (wceVar.j(function1)) {
            i5 = 131072;
        } else {
            i5 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
        }
        i6 = i110 | i5;
        i7 = i3 & 64;
        if (i7 != 0) {
            i9 = i6 | 1572864;
            function3 = function0;
        } else {
            function3 = function0;
            if (wceVar.j(function3)) {
                i8 = ByteChannelKt.CHANNEL_MAX_SIZE;
            } else {
                i8 = 524288;
            }
            i9 = i6 | i8;
        }
        if (wceVar.j(function2)) {
            i10 = 8388608;
        } else {
            i10 = 4194304;
        }
        i11 = i9 | i10;
        b2 = 1;
        if ((4793491 & i11) != 4793490) {
            z = true;
        } else {
            z = false;
        }
        if (wceVar.t0(i11 & 1, z)) {
            wceVar.y0();
            b3 = 6;
            if ((i2 & 1) != 0) {
                if (i14 != 0) {
                    y3eVarK = szr.K(246539240, wceVar, new jq(ksVar, b2));
                }
                if ((i3 & 16) != 0) {
                    mx8 mx8Var2 = zfx.a;
                    ufxVar4 = py8.d;
                    i11 &= -57345;
                } else {
                    ufxVar4 = ufxVar2;
                }
                l7lVar = l7l.b;
                if (i7 != 0) {
                    objO0 = wceVar.o0();
                    if (objO0 == qk5.a) {
                        objO0 = new u6(b3);
                        wceVar.R0(objO0);
                    }
                    y3eVar2 = y3eVarK;
                    o7lVar3 = l7lVar;
                    ufxVar5 = ufxVar4;
                    function4 = (Function0) objO0;
                } else {
                    y3eVar2 = y3eVarK;
                    o7lVar3 = l7lVar;
                    ufxVar5 = ufxVar4;
                    function4 = function3;
                }
            } else {
                if (i14 != 0) {
                    y3eVarK = szr.K(246539240, wceVar, new jq(ksVar, b2));
                }
                if ((i3 & 16) != 0) {
                    mx8 mx8Var3 = zfx.a;
                    ufxVar4 = py8.d;
                    i11 &= -57345;
                } else {
                    ufxVar4 = ufxVar2;
                }
                l7lVar = l7l.b;
                if (i7 != 0) {
                    objO0 = wceVar.o0();
                    if (objO0 == qk5.a) {
                        objO0 = new u6(b3);
                        wceVar.R0(objO0);
                    }
                    y3eVar2 = y3eVarK;
                    o7lVar3 = l7lVar;
                    ufxVar5 = ufxVar4;
                    function4 = (Function0) objO0;
                } else {
                    y3eVar2 = y3eVarK;
                    o7lVar3 = l7lVar;
                    ufxVar5 = ufxVar4;
                    function4 = function3;
                }
            }
            wceVar.x();
            xr xrVar2 = new xr();
            function2.invoke(xrVar2);
            int i111 = i11 & 14;
            keh.s(ksVar, wceVar, i111);
            o7l o7lVarD2 = phw.d(o7lVar3, 1.0f);
            mok mokVarC2 = rj3.c(jy9.j, false);
            int iHashCode2 = Long.hashCode(wceVar.T);
            q2q q2qVarP2 = wceVar.p();
            o7l o7lVarF2 = e78.F(wceVar, o7lVarD2);
            jk5.j0.getClass();
            vuhVar = ik5.b;
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, mokVarC2, ik5.g);
            h7z.f(wceVar, q2qVarP2, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode2), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF2, ik5.d);
            int i112 = i11 << 6;
            keh.r(ksVar, new d7w(null, xrVar2.a), null, null, y3eVar2, null, ufxVar5, function1, function4, false, null, wceVar, (57344 & i112) | i111 | 196608 | (3670016 & i112) | (29360128 & i112) | (i112 & 234881024), 0, 1548);
            wceVar.w(true);
            ufxVar3 = ufxVar5;
            function3 = function4;
            o7lVar2 = o7lVar3;
        } else {
            wceVar.w0();
            o7lVar2 = o7lVar;
            ufxVar3 = ufxVar2;
            y3eVar2 = y3eVarK;
        }
        f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new oq(this, ksVar, o7lVar2, y3eVar2, ufxVar3, function1, function3, function2, i2, i3, (byte) 0);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void g(final float f2, final int i2, rk5 rk5Var, final o7l o7lVar) {
        f6s f6sVarE;
        Function2 function2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-2019766278);
        int i3 = i2 | (wceVar.e(24.0f) ? 4 : 2) | (wceVar.h(o7lVar) ? 32 : 16);
        if (wceVar.t0(i3 & 1, (i3 & 147) != 146)) {
            fhv fhvVarC = c6a.c(tos.a.b(TrailDetailsInlineUpsell$Type.class), wceVar);
            if (fhvVarC == null) {
                f6sVarE = wceVar.E();
                if (f6sVarE == null) {
                    return;
                }
                final byte b2 = 0;
                function2 = new Function2(this, o7lVar, f2, i2, b2) { // from class: nvz
                    public final /* synthetic */ byte b;
                    public final /* synthetic */ evg c;
                    public final /* synthetic */ o7l d;
                    public final /* synthetic */ float e;

                    {
                        this.b = b2;
                        this.c = this;
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        byte b3 = this.b;
                        float f3 = this.e;
                        o7l o7lVar2 = this.d;
                        evg evgVar = this.c;
                        rk5 rk5Var2 = (rk5) obj;
                        ((Integer) obj2).getClass();
                        switch (b3) {
                            case 0:
                                evgVar.g(f3, p45.i0(3457), rk5Var2, o7lVar2);
                                break;
                            default:
                                evgVar.g(f3, p45.i0(3457), rk5Var2, o7lVar2);
                                break;
                        }
                        return Unit.a;
                    }
                };
            } else {
                vvz vvzVar = (vvz) ((y5a) fhvVarC.b.getValue());
                jhv jhvVar = fhvVarC.a;
                boolean zJ = wceVar.j(jhvVar);
                Object objO0 = wceVar.o0();
                Object[] objArr = 0;
                pk5 pk5Var = qk5.a;
                if (zJ || objO0 == pk5Var) {
                    objO0 = new sno(jhvVar, objArr == true ? 1 : 0, (byte) 27);
                    wceVar.R0(objO0);
                }
                int i4 = jhv.n;
                isg.k(wceVar, jhvVar, (Function2) objO0);
                uvz uvzVar = vvzVar instanceof uvz ? (uvz) vvzVar : null;
                if (uvzVar == null) {
                    wceVar.F0(1634988043);
                    wceVar.w(false);
                } else {
                    wceVar.F0(1634988044);
                    boolean zJ2 = wceVar.j(jhvVar);
                    Object objO1 = wceVar.o0();
                    if (zJ2 || objO1 == pk5Var) {
                        ux4 ux4Var = new ux4(1, jhvVar, zvz.class, "onTdpInlineAction", "onTdpInlineAction(Lcom/qazaqtour/shared/premium/upsell/ui/embedded/infra/SelfManagedEmbeddedViewModel;Lcom/qazaqtour/shared/premium/upsell/ui/embedded/TrailDetailsInlineUpsell$Action;)Lkotlinx/coroutines/Job;", 9, (byte) 18);
                        wceVar.R0(ux4Var);
                        objO1 = ux4Var;
                    }
                    awz.a(uvzVar, (Function1) objO1, o7lVar, f2, wceVar, (i3 << 6) & 65408);
                    wceVar.w(false);
                }
            }
            f6sVarE.d = function2;
        }
        wceVar.w0();
        f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            final byte b3 = 1;
            function2 = new Function2(this, o7lVar, f2, i2, b3) { // from class: nvz
                public final /* synthetic */ byte b;
                public final /* synthetic */ evg c;
                public final /* synthetic */ o7l d;
                public final /* synthetic */ float e;

                {
                    this.b = b3;
                    this.c = this;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    byte b4 = this.b;
                    float f3 = this.e;
                    o7l o7lVar2 = this.d;
                    evg evgVar = this.c;
                    rk5 rk5Var2 = (rk5) obj;
                    ((Integer) obj2).getClass();
                    switch (b4) {
                        case 0:
                            evgVar.g(f3, p45.i0(3457), rk5Var2, o7lVar2);
                            break;
                        default:
                            evgVar.g(f3, p45.i0(3457), rk5Var2, o7lVar2);
                            break;
                    }
                    return Unit.a;
                }
            };
            f6sVarE.d = function2;
        }
    }

    @Override // defpackage.tgu
    public String getDescription() {
        return "AlwaysOnSampler";
    }

    @Override // defpackage.nfy
    public String getName() {
        return "FirebasePerformanceLogger";
    }

    /* JADX WARN: Code duplicated, block: B:100:0x012f  */
    /* JADX WARN: Code duplicated, block: B:102:0x0133  */
    /* JADX WARN: Code duplicated, block: B:104:0x013d  */
    /* JADX WARN: Code duplicated, block: B:105:0x0140  */
    /* JADX WARN: Code duplicated, block: B:107:0x0145  */
    /* JADX WARN: Code duplicated, block: B:110:0x0150  */
    /* JADX WARN: Code duplicated, block: B:111:0x0153  */
    /* JADX WARN: Code duplicated, block: B:113:0x0157  */
    /* JADX WARN: Code duplicated, block: B:115:0x015f  */
    /* JADX WARN: Code duplicated, block: B:116:0x0162  */
    /* JADX WARN: Code duplicated, block: B:119:0x0169  */
    /* JADX WARN: Code duplicated, block: B:122:0x0172  */
    /* JADX WARN: Code duplicated, block: B:124:0x0179  */
    /* JADX WARN: Code duplicated, block: B:126:0x017f  */
    /* JADX WARN: Code duplicated, block: B:128:0x0187  */
    /* JADX WARN: Code duplicated, block: B:129:0x018a  */
    /* JADX WARN: Code duplicated, block: B:133:0x0192  */
    /* JADX WARN: Code duplicated, block: B:136:0x019b  */
    /* JADX WARN: Code duplicated, block: B:139:0x01a2  */
    /* JADX WARN: Code duplicated, block: B:142:0x01b1  */
    /* JADX WARN: Code duplicated, block: B:146:0x01bb  */
    /* JADX WARN: Code duplicated, block: B:149:0x01c4 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:150:0x01c6  */
    /* JADX WARN: Code duplicated, block: B:151:0x01ce  */
    /* JADX WARN: Code duplicated, block: B:154:0x01d3  */
    /* JADX WARN: Code duplicated, block: B:155:0x01d5  */
    /* JADX WARN: Code duplicated, block: B:157:0x01d8  */
    /* JADX WARN: Code duplicated, block: B:159:0x01db  */
    /* JADX WARN: Code duplicated, block: B:162:0x01df  */
    /* JADX WARN: Code duplicated, block: B:165:0x01e4  */
    /* JADX WARN: Code duplicated, block: B:166:0x01e7  */
    /* JADX WARN: Code duplicated, block: B:168:0x01eb  */
    /* JADX WARN: Code duplicated, block: B:169:0x01ee  */
    /* JADX WARN: Code duplicated, block: B:172:0x01f4  */
    /* JADX WARN: Code duplicated, block: B:173:0x01fc  */
    /* JADX WARN: Code duplicated, block: B:175:0x0201  */
    /* JADX WARN: Code duplicated, block: B:176:0x0209  */
    /* JADX WARN: Code duplicated, block: B:178:0x0275  */
    /* JADX WARN: Code duplicated, block: B:181:0x028f  */
    /* JADX WARN: Code duplicated, block: B:183:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:39:0x0078  */
    /* JADX WARN: Code duplicated, block: B:41:0x0080  */
    /* JADX WARN: Code duplicated, block: B:42:0x0083  */
    /* JADX WARN: Code duplicated, block: B:44:0x0088  */
    /* JADX WARN: Code duplicated, block: B:47:0x0090  */
    /* JADX WARN: Code duplicated, block: B:48:0x0095  */
    /* JADX WARN: Code duplicated, block: B:50:0x009b  */
    /* JADX WARN: Code duplicated, block: B:52:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:53:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:57:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:58:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:60:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:62:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:63:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:67:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:68:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:70:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:72:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:73:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:77:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:78:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:80:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:82:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:83:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:87:0x0108  */
    /* JADX WARN: Code duplicated, block: B:89:0x010f  */
    /* JADX WARN: Code duplicated, block: B:91:0x0113  */
    /* JADX WARN: Code duplicated, block: B:93:0x011d  */
    /* JADX WARN: Code duplicated, block: B:94:0x0120  */
    /* JADX WARN: Code duplicated, block: B:98:0x0128  */
    public void h(final cpy cpyVar, final x8g x8gVar, final Function0 function0, o7l o7lVar, final cpy cpyVar2, cpy cpyVar3, String str, String str2, cpy cpyVar4, boolean z, y3e y3eVar, y3e y3eVar2, y3e y3eVar3, y3e y3eVar4, rk5 rk5Var, final int i2, final int i3, final int i4) {
        int i5;
        x8g x8gVar2;
        o7l o7lVar2;
        cpy cpyVar5;
        int i6;
        cpy cpyVar6;
        int i7;
        int i8;
        String str3;
        int i9;
        int i10;
        String str4;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        int i23;
        int i24;
        int i25;
        int i26;
        int i27;
        boolean z2;
        final cpy cpyVar7;
        final boolean z3;
        final y3e y3eVar5;
        final cpy cpyVar8;
        final String str5;
        final String str6;
        final o7l o7lVar3;
        final y3e y3eVar6;
        final y3e y3eVar7;
        final y3e y3eVar8;
        f6s f6sVarE;
        int i28;
        o7l o7lVar4;
        cpy cpyVar9;
        boolean z4;
        y3e y3eVar9;
        y3e y3eVar10;
        String str7;
        y3e y3eVar11;
        int i29;
        cpyVar.getClass();
        function0.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(358058852);
        if ((i2 & 6) == 0) {
            i5 = (wceVar.h(cpyVar) ? 4 : 2) | i2;
        } else {
            i5 = i2;
        }
        if ((i2 & 48) == 0) {
            x8gVar2 = x8gVar;
            i5 |= wceVar.h(x8gVar2) ? 32 : 16;
        } else {
            x8gVar2 = x8gVar;
        }
        if ((i2 & 384) == 0) {
            i5 |= wceVar.j(function0) ? 256 : 128;
        }
        int i30 = i4 & 8;
        if (i30 == 0) {
            if ((i2 & 3072) == 0) {
                o7lVar2 = o7lVar;
                i5 |= wceVar.h(o7lVar2) ? 2048 : 1024;
            }
            if ((i2 & 24576) == 0) {
                cpyVar5 = cpyVar2;
                if (wceVar.h(cpyVar5)) {
                    i29 = 16384;
                } else {
                    i29 = 8192;
                }
                i5 |= i29;
            } else {
                cpyVar5 = cpyVar2;
            }
            i6 = i4 & 32;
            if (i6 != 0) {
                i5 |= 196608;
                cpyVar6 = cpyVar3;
            } else {
                cpyVar6 = cpyVar3;
                if ((i2 & 196608) == 0) {
                    if (wceVar.h(cpyVar6)) {
                        i7 = 131072;
                    } else {
                        i7 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
                    }
                    i5 |= i7;
                }
            }
            i8 = i4 & 64;
            if (i8 != 0) {
                i5 |= 1572864;
                str3 = str;
            } else {
                str3 = str;
                if ((i2 & 1572864) == 0) {
                    if (wceVar.h(str3)) {
                        i9 = ByteChannelKt.CHANNEL_MAX_SIZE;
                    } else {
                        i9 = 524288;
                    }
                    i5 |= i9;
                }
            }
            i10 = i4 & 128;
            if (i10 != 0) {
                i5 |= 12582912;
                str4 = str2;
            } else {
                str4 = str2;
                if ((i2 & 12582912) == 0) {
                    if (wceVar.h(str4)) {
                        i11 = 8388608;
                    } else {
                        i11 = 4194304;
                    }
                    i5 |= i11;
                }
            }
            i12 = i4 & 256;
            if (i12 != 0) {
                i5 |= 100663296;
            } else if ((i2 & 100663296) == 0) {
                if (wceVar.h(cpyVar4)) {
                    i13 = 67108864;
                } else {
                    i13 = 33554432;
                }
                i5 |= i13;
            }
            i14 = i4 & 512;
            if (i14 != 0) {
                if ((i2 & 805306368) == 0) {
                    if (wceVar.i(z)) {
                        i15 = 536870912;
                    } else {
                        i15 = 268435456;
                    }
                    i5 |= i15;
                }
                i16 = i4 & 1024;
                if (i16 != 0) {
                    if ((i3 & 6) == 0) {
                        if (wceVar.j(y3eVar)) {
                            i18 = 4;
                        } else {
                            i18 = 2;
                        }
                        i19 = i3 | i18;
                    } else {
                        i16 = i16;
                        i17 = i3;
                    }
                    i20 = i17 | 48;
                    i21 = i4 & 4096;
                    if (i21 != 0) {
                        i22 = i17 | 432;
                    } else {
                        if ((i3 & 384) != 0) {
                            if (wceVar.j(y3eVar3)) {
                                i23 = 256;
                            } else {
                                i23 = 128;
                            }
                            i20 |= i23;
                        }
                        i22 = i20;
                    }
                    i24 = i4 & 8192;
                    if (i24 != 0) {
                        i25 = i22;
                        if ((i3 & 3072) == 0) {
                            if (wceVar.j(y3eVar4)) {
                                i26 = 2048;
                            } else {
                                i26 = 1024;
                            }
                            i25 |= i26;
                        }
                        if ((i3 & 24576) != 0) {
                            i25 |= wceVar.h(this) ? 16384 : 8192;
                        }
                        i27 = i25;
                        if ((i5 & 306783379) == 306783378 || (i27 & 9363) != 9362) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if (wceVar.t0(i5 & 1, z2)) {
                            if (i30 != 0) {
                                int i31 = i5;
                                o7lVar4 = l7l.b;
                                i28 = i31;
                            } else {
                                i28 = i5;
                                o7lVar4 = o7lVar2;
                            }
                            if (i6 != 0) {
                                cpyVar9 = null;
                            } else {
                                cpyVar9 = cpyVar6;
                            }
                            if (i8 != 0) {
                                str3 = null;
                            }
                            if (i10 != 0) {
                                str4 = null;
                            }
                            cpy cpyVar10 = i12 == 0 ? cpyVar4 : null;
                            String str8 = str3;
                            if (i14 != 0) {
                                z4 = false;
                            } else {
                                z4 = z;
                            }
                            if (i16 != 0) {
                                y3eVar9 = z0v.f;
                            } else {
                                y3eVar9 = y3eVar;
                            }
                            y3e y3eVar12 = z0v.g;
                            if (i21 != 0) {
                                y3eVar10 = z0v.h;
                            } else {
                                y3eVar10 = y3eVar3;
                            }
                            if (i24 != 0) {
                                y3eVar11 = z0v.i;
                                str7 = str4;
                            } else {
                                str7 = str4;
                                y3eVar11 = y3eVar4;
                            }
                            cpy cpyVar11 = cpyVar10;
                            String str9 = str7;
                            gh5 gh5VarK = szr.K(-128221113, wceVar, new kzh((Object) str8, (Object) str9, (Object) x8gVar2, (Object) cpyVar11, (byte) 16));
                            int i32 = i28 >> 3;
                            int i33 = i27 << 18;
                            y(cpyVar, function0, o7lVar4, cpyVar5, cpyVar9, z4, y3eVar9, y3eVar12, y3eVar10, y3eVar11, gh5VarK, wceVar, ((i28 >> 12) & 458752) | (i28 & 14) | (i32 & SyslogConstants.LOG_ALERT) | (i32 & 896) | (i32 & 7168) | (i32 & 57344) | (3670016 & i33) | 12582912 | (234881024 & i33) | (i33 & 1879048192), ((i27 >> 9) & SyslogConstants.LOG_ALERT) | 6);
                            o7lVar3 = o7lVar4;
                            cpyVar8 = cpyVar9;
                            y3eVar7 = y3eVar10;
                            str5 = str8;
                            y3eVar6 = y3eVar9;
                            y3eVar8 = y3eVar11;
                            cpyVar7 = cpyVar11;
                            y3eVar5 = y3eVar12;
                            z3 = z4;
                            str6 = str9;
                        } else {
                            wceVar.w0();
                            cpyVar7 = cpyVar4;
                            z3 = z;
                            y3eVar5 = y3eVar2;
                            cpyVar8 = cpyVar6;
                            str5 = str3;
                            str6 = str4;
                            o7lVar3 = o7lVar2;
                            y3eVar6 = y3eVar;
                            y3eVar7 = y3eVar3;
                            y3eVar8 = y3eVar4;
                        }
                        f6sVarE = wceVar.E();
                        if (f6sVarE != null) {
                            f6sVarE.d = new Function2() { // from class: aoi
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    ((Integer) obj2).getClass();
                                    int iI0 = p45.i0(i2 | 1);
                                    int iI1 = p45.i0(i3);
                                    this.b.h(cpyVar, x8gVar, function0, o7lVar3, cpyVar2, cpyVar8, str5, str6, cpyVar7, z3, y3eVar6, y3eVar5, y3eVar7, y3eVar8, (rk5) obj, iI0, iI1, i4);
                                    return Unit.a;
                                }
                            };
                        }
                    }
                    i25 = i22 | 3072;
                    if ((i3 & 24576) != 0) {
                        i25 |= wceVar.h(this) ? 16384 : 8192;
                    }
                    i27 = i25;
                    if ((i5 & 306783379) == 306783378) {
                        z2 = true;
                    } else {
                        z2 = true;
                    }
                    if (wceVar.t0(i5 & 1, z2)) {
                        if (i30 != 0) {
                            int i34 = i5;
                            o7lVar4 = l7l.b;
                            i28 = i34;
                        } else {
                            i28 = i5;
                            o7lVar4 = o7lVar2;
                        }
                        if (i6 != 0) {
                            cpyVar9 = null;
                        } else {
                            cpyVar9 = cpyVar6;
                        }
                        if (i8 != 0) {
                            str3 = null;
                        }
                        if (i10 != 0) {
                            str4 = null;
                        }
                        if (i12 == 0) {
                        }
                        String str10 = str3;
                        if (i14 != 0) {
                            z4 = false;
                        } else {
                            z4 = z;
                        }
                        if (i16 != 0) {
                            y3eVar9 = z0v.f;
                        } else {
                            y3eVar9 = y3eVar;
                        }
                        y3e y3eVar13 = z0v.g;
                        if (i21 != 0) {
                            y3eVar10 = z0v.h;
                        } else {
                            y3eVar10 = y3eVar3;
                        }
                        if (i24 != 0) {
                            y3eVar11 = z0v.i;
                            str7 = str4;
                        } else {
                            str7 = str4;
                            y3eVar11 = y3eVar4;
                        }
                        cpy cpyVar12 = cpyVar10;
                        String str11 = str7;
                        gh5 gh5VarK2 = szr.K(-128221113, wceVar, new kzh((Object) str10, (Object) str11, (Object) x8gVar2, (Object) cpyVar12, (byte) 16));
                        int i35 = i28 >> 3;
                        int i36 = i27 << 18;
                        y(cpyVar, function0, o7lVar4, cpyVar5, cpyVar9, z4, y3eVar9, y3eVar13, y3eVar10, y3eVar11, gh5VarK2, wceVar, ((i28 >> 12) & 458752) | (i28 & 14) | (i35 & SyslogConstants.LOG_ALERT) | (i35 & 896) | (i35 & 7168) | (i35 & 57344) | (3670016 & i36) | 12582912 | (234881024 & i36) | (i36 & 1879048192), ((i27 >> 9) & SyslogConstants.LOG_ALERT) | 6);
                        o7lVar3 = o7lVar4;
                        cpyVar8 = cpyVar9;
                        y3eVar7 = y3eVar10;
                        str5 = str10;
                        y3eVar6 = y3eVar9;
                        y3eVar8 = y3eVar11;
                        cpyVar7 = cpyVar12;
                        y3eVar5 = y3eVar13;
                        z3 = z4;
                        str6 = str11;
                    } else {
                        wceVar.w0();
                        cpyVar7 = cpyVar4;
                        z3 = z;
                        y3eVar5 = y3eVar2;
                        cpyVar8 = cpyVar6;
                        str5 = str3;
                        str6 = str4;
                        o7lVar3 = o7lVar2;
                        y3eVar6 = y3eVar;
                        y3eVar7 = y3eVar3;
                        y3eVar8 = y3eVar4;
                    }
                    f6sVarE = wceVar.E();
                    if (f6sVarE != null) {
                        f6sVarE.d = new Function2() { // from class: aoi
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                int iI0 = p45.i0(i2 | 1);
                                int iI1 = p45.i0(i3);
                                this.b.h(cpyVar, x8gVar, function0, o7lVar3, cpyVar2, cpyVar8, str5, str6, cpyVar7, z3, y3eVar6, y3eVar5, y3eVar7, y3eVar8, (rk5) obj, iI0, iI1, i4);
                                return Unit.a;
                            }
                        };
                    }
                }
                i19 = i3 | 6;
                i17 = i19;
                i20 = i17 | 48;
                i21 = i4 & 4096;
                if (i21 != 0) {
                    i22 = i17 | 432;
                } else {
                    if ((i3 & 384) != 0) {
                        if (wceVar.j(y3eVar3)) {
                            i23 = 256;
                        } else {
                            i23 = 128;
                        }
                        i20 |= i23;
                    }
                    i22 = i20;
                }
                i24 = i4 & 8192;
                if (i24 != 0) {
                    i25 = i22;
                    if ((i3 & 3072) == 0) {
                        if (wceVar.j(y3eVar4)) {
                            i26 = 2048;
                        } else {
                            i26 = 1024;
                        }
                        i25 |= i26;
                    }
                    if ((i3 & 24576) != 0) {
                        i25 |= wceVar.h(this) ? 16384 : 8192;
                    }
                    i27 = i25;
                    if ((i5 & 306783379) == 306783378) {
                        z2 = true;
                    } else {
                        z2 = true;
                    }
                    if (wceVar.t0(i5 & 1, z2)) {
                        if (i30 != 0) {
                            int i37 = i5;
                            o7lVar4 = l7l.b;
                            i28 = i37;
                        } else {
                            i28 = i5;
                            o7lVar4 = o7lVar2;
                        }
                        if (i6 != 0) {
                            cpyVar9 = null;
                        } else {
                            cpyVar9 = cpyVar6;
                        }
                        if (i8 != 0) {
                            str3 = null;
                        }
                        if (i10 != 0) {
                            str4 = null;
                        }
                        if (i12 == 0) {
                        }
                        String str12 = str3;
                        if (i14 != 0) {
                            z4 = false;
                        } else {
                            z4 = z;
                        }
                        if (i16 != 0) {
                            y3eVar9 = z0v.f;
                        } else {
                            y3eVar9 = y3eVar;
                        }
                        y3e y3eVar14 = z0v.g;
                        if (i21 != 0) {
                            y3eVar10 = z0v.h;
                        } else {
                            y3eVar10 = y3eVar3;
                        }
                        if (i24 != 0) {
                            y3eVar11 = z0v.i;
                            str7 = str4;
                        } else {
                            str7 = str4;
                            y3eVar11 = y3eVar4;
                        }
                        cpy cpyVar13 = cpyVar10;
                        String str13 = str7;
                        gh5 gh5VarK3 = szr.K(-128221113, wceVar, new kzh((Object) str12, (Object) str13, (Object) x8gVar2, (Object) cpyVar13, (byte) 16));
                        int i38 = i28 >> 3;
                        int i39 = i27 << 18;
                        y(cpyVar, function0, o7lVar4, cpyVar5, cpyVar9, z4, y3eVar9, y3eVar14, y3eVar10, y3eVar11, gh5VarK3, wceVar, ((i28 >> 12) & 458752) | (i28 & 14) | (i38 & SyslogConstants.LOG_ALERT) | (i38 & 896) | (i38 & 7168) | (i38 & 57344) | (3670016 & i39) | 12582912 | (234881024 & i39) | (i39 & 1879048192), ((i27 >> 9) & SyslogConstants.LOG_ALERT) | 6);
                        o7lVar3 = o7lVar4;
                        cpyVar8 = cpyVar9;
                        y3eVar7 = y3eVar10;
                        str5 = str12;
                        y3eVar6 = y3eVar9;
                        y3eVar8 = y3eVar11;
                        cpyVar7 = cpyVar13;
                        y3eVar5 = y3eVar14;
                        z3 = z4;
                        str6 = str13;
                    } else {
                        wceVar.w0();
                        cpyVar7 = cpyVar4;
                        z3 = z;
                        y3eVar5 = y3eVar2;
                        cpyVar8 = cpyVar6;
                        str5 = str3;
                        str6 = str4;
                        o7lVar3 = o7lVar2;
                        y3eVar6 = y3eVar;
                        y3eVar7 = y3eVar3;
                        y3eVar8 = y3eVar4;
                    }
                    f6sVarE = wceVar.E();
                    if (f6sVarE != null) {
                        f6sVarE.d = new Function2() { // from class: aoi
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                int iI0 = p45.i0(i2 | 1);
                                int iI1 = p45.i0(i3);
                                this.b.h(cpyVar, x8gVar, function0, o7lVar3, cpyVar2, cpyVar8, str5, str6, cpyVar7, z3, y3eVar6, y3eVar5, y3eVar7, y3eVar8, (rk5) obj, iI0, iI1, i4);
                                return Unit.a;
                            }
                        };
                    }
                }
                i25 = i22 | 3072;
                if ((i3 & 24576) != 0) {
                    i25 |= wceVar.h(this) ? 16384 : 8192;
                }
                i27 = i25;
                if ((i5 & 306783379) == 306783378) {
                    z2 = true;
                } else {
                    z2 = true;
                }
                if (wceVar.t0(i5 & 1, z2)) {
                    if (i30 != 0) {
                        int i310 = i5;
                        o7lVar4 = l7l.b;
                        i28 = i310;
                    } else {
                        i28 = i5;
                        o7lVar4 = o7lVar2;
                    }
                    if (i6 != 0) {
                        cpyVar9 = null;
                    } else {
                        cpyVar9 = cpyVar6;
                    }
                    if (i8 != 0) {
                        str3 = null;
                    }
                    if (i10 != 0) {
                        str4 = null;
                    }
                    if (i12 == 0) {
                    }
                    String str14 = str3;
                    if (i14 != 0) {
                        z4 = false;
                    } else {
                        z4 = z;
                    }
                    if (i16 != 0) {
                        y3eVar9 = z0v.f;
                    } else {
                        y3eVar9 = y3eVar;
                    }
                    y3e y3eVar15 = z0v.g;
                    if (i21 != 0) {
                        y3eVar10 = z0v.h;
                    } else {
                        y3eVar10 = y3eVar3;
                    }
                    if (i24 != 0) {
                        y3eVar11 = z0v.i;
                        str7 = str4;
                    } else {
                        str7 = str4;
                        y3eVar11 = y3eVar4;
                    }
                    cpy cpyVar14 = cpyVar10;
                    String str15 = str7;
                    gh5 gh5VarK4 = szr.K(-128221113, wceVar, new kzh((Object) str14, (Object) str15, (Object) x8gVar2, (Object) cpyVar14, (byte) 16));
                    int i311 = i28 >> 3;
                    int i312 = i27 << 18;
                    y(cpyVar, function0, o7lVar4, cpyVar5, cpyVar9, z4, y3eVar9, y3eVar15, y3eVar10, y3eVar11, gh5VarK4, wceVar, ((i28 >> 12) & 458752) | (i28 & 14) | (i311 & SyslogConstants.LOG_ALERT) | (i311 & 896) | (i311 & 7168) | (i311 & 57344) | (3670016 & i312) | 12582912 | (234881024 & i312) | (i312 & 1879048192), ((i27 >> 9) & SyslogConstants.LOG_ALERT) | 6);
                    o7lVar3 = o7lVar4;
                    cpyVar8 = cpyVar9;
                    y3eVar7 = y3eVar10;
                    str5 = str14;
                    y3eVar6 = y3eVar9;
                    y3eVar8 = y3eVar11;
                    cpyVar7 = cpyVar14;
                    y3eVar5 = y3eVar15;
                    z3 = z4;
                    str6 = str15;
                } else {
                    wceVar.w0();
                    cpyVar7 = cpyVar4;
                    z3 = z;
                    y3eVar5 = y3eVar2;
                    cpyVar8 = cpyVar6;
                    str5 = str3;
                    str6 = str4;
                    o7lVar3 = o7lVar2;
                    y3eVar6 = y3eVar;
                    y3eVar7 = y3eVar3;
                    y3eVar8 = y3eVar4;
                }
                f6sVarE = wceVar.E();
                if (f6sVarE != null) {
                    f6sVarE.d = new Function2() { // from class: aoi
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iI0 = p45.i0(i2 | 1);
                            int iI1 = p45.i0(i3);
                            this.b.h(cpyVar, x8gVar, function0, o7lVar3, cpyVar2, cpyVar8, str5, str6, cpyVar7, z3, y3eVar6, y3eVar5, y3eVar7, y3eVar8, (rk5) obj, iI0, iI1, i4);
                            return Unit.a;
                        }
                    };
                }
            }
            i5 |= 805306368;
            i16 = i4 & 1024;
            if (i16 != 0) {
                if ((i3 & 6) == 0) {
                    if (wceVar.j(y3eVar)) {
                        i18 = 4;
                    } else {
                        i18 = 2;
                    }
                    i19 = i3 | i18;
                } else {
                    i16 = i16;
                    i17 = i3;
                }
                i20 = i17 | 48;
                i21 = i4 & 4096;
                if (i21 != 0) {
                    i22 = i17 | 432;
                } else {
                    if ((i3 & 384) != 0) {
                        if (wceVar.j(y3eVar3)) {
                            i23 = 256;
                        } else {
                            i23 = 128;
                        }
                        i20 |= i23;
                    }
                    i22 = i20;
                }
                i24 = i4 & 8192;
                if (i24 != 0) {
                    i25 = i22;
                    if ((i3 & 3072) == 0) {
                        if (wceVar.j(y3eVar4)) {
                            i26 = 2048;
                        } else {
                            i26 = 1024;
                        }
                        i25 |= i26;
                    }
                    if ((i3 & 24576) != 0) {
                        i25 |= wceVar.h(this) ? 16384 : 8192;
                    }
                    i27 = i25;
                    if ((i5 & 306783379) == 306783378) {
                        z2 = true;
                    } else {
                        z2 = true;
                    }
                    if (wceVar.t0(i5 & 1, z2)) {
                        if (i30 != 0) {
                            int i313 = i5;
                            o7lVar4 = l7l.b;
                            i28 = i313;
                        } else {
                            i28 = i5;
                            o7lVar4 = o7lVar2;
                        }
                        if (i6 != 0) {
                            cpyVar9 = null;
                        } else {
                            cpyVar9 = cpyVar6;
                        }
                        if (i8 != 0) {
                            str3 = null;
                        }
                        if (i10 != 0) {
                            str4 = null;
                        }
                        if (i12 == 0) {
                        }
                        String str16 = str3;
                        if (i14 != 0) {
                            z4 = false;
                        } else {
                            z4 = z;
                        }
                        if (i16 != 0) {
                            y3eVar9 = z0v.f;
                        } else {
                            y3eVar9 = y3eVar;
                        }
                        y3e y3eVar16 = z0v.g;
                        if (i21 != 0) {
                            y3eVar10 = z0v.h;
                        } else {
                            y3eVar10 = y3eVar3;
                        }
                        if (i24 != 0) {
                            y3eVar11 = z0v.i;
                            str7 = str4;
                        } else {
                            str7 = str4;
                            y3eVar11 = y3eVar4;
                        }
                        cpy cpyVar15 = cpyVar10;
                        String str17 = str7;
                        gh5 gh5VarK5 = szr.K(-128221113, wceVar, new kzh((Object) str16, (Object) str17, (Object) x8gVar2, (Object) cpyVar15, (byte) 16));
                        int i314 = i28 >> 3;
                        int i315 = i27 << 18;
                        y(cpyVar, function0, o7lVar4, cpyVar5, cpyVar9, z4, y3eVar9, y3eVar16, y3eVar10, y3eVar11, gh5VarK5, wceVar, ((i28 >> 12) & 458752) | (i28 & 14) | (i314 & SyslogConstants.LOG_ALERT) | (i314 & 896) | (i314 & 7168) | (i314 & 57344) | (3670016 & i315) | 12582912 | (234881024 & i315) | (i315 & 1879048192), ((i27 >> 9) & SyslogConstants.LOG_ALERT) | 6);
                        o7lVar3 = o7lVar4;
                        cpyVar8 = cpyVar9;
                        y3eVar7 = y3eVar10;
                        str5 = str16;
                        y3eVar6 = y3eVar9;
                        y3eVar8 = y3eVar11;
                        cpyVar7 = cpyVar15;
                        y3eVar5 = y3eVar16;
                        z3 = z4;
                        str6 = str17;
                    } else {
                        wceVar.w0();
                        cpyVar7 = cpyVar4;
                        z3 = z;
                        y3eVar5 = y3eVar2;
                        cpyVar8 = cpyVar6;
                        str5 = str3;
                        str6 = str4;
                        o7lVar3 = o7lVar2;
                        y3eVar6 = y3eVar;
                        y3eVar7 = y3eVar3;
                        y3eVar8 = y3eVar4;
                    }
                    f6sVarE = wceVar.E();
                    if (f6sVarE != null) {
                        f6sVarE.d = new Function2() { // from class: aoi
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                int iI0 = p45.i0(i2 | 1);
                                int iI1 = p45.i0(i3);
                                this.b.h(cpyVar, x8gVar, function0, o7lVar3, cpyVar2, cpyVar8, str5, str6, cpyVar7, z3, y3eVar6, y3eVar5, y3eVar7, y3eVar8, (rk5) obj, iI0, iI1, i4);
                                return Unit.a;
                            }
                        };
                    }
                }
                i25 = i22 | 3072;
                if ((i3 & 24576) != 0) {
                    i25 |= wceVar.h(this) ? 16384 : 8192;
                }
                i27 = i25;
                if ((i5 & 306783379) == 306783378) {
                    z2 = true;
                } else {
                    z2 = true;
                }
                if (wceVar.t0(i5 & 1, z2)) {
                    if (i30 != 0) {
                        int i316 = i5;
                        o7lVar4 = l7l.b;
                        i28 = i316;
                    } else {
                        i28 = i5;
                        o7lVar4 = o7lVar2;
                    }
                    if (i6 != 0) {
                        cpyVar9 = null;
                    } else {
                        cpyVar9 = cpyVar6;
                    }
                    if (i8 != 0) {
                        str3 = null;
                    }
                    if (i10 != 0) {
                        str4 = null;
                    }
                    if (i12 == 0) {
                    }
                    String str18 = str3;
                    if (i14 != 0) {
                        z4 = false;
                    } else {
                        z4 = z;
                    }
                    if (i16 != 0) {
                        y3eVar9 = z0v.f;
                    } else {
                        y3eVar9 = y3eVar;
                    }
                    y3e y3eVar17 = z0v.g;
                    if (i21 != 0) {
                        y3eVar10 = z0v.h;
                    } else {
                        y3eVar10 = y3eVar3;
                    }
                    if (i24 != 0) {
                        y3eVar11 = z0v.i;
                        str7 = str4;
                    } else {
                        str7 = str4;
                        y3eVar11 = y3eVar4;
                    }
                    cpy cpyVar16 = cpyVar10;
                    String str19 = str7;
                    gh5 gh5VarK6 = szr.K(-128221113, wceVar, new kzh((Object) str18, (Object) str19, (Object) x8gVar2, (Object) cpyVar16, (byte) 16));
                    int i317 = i28 >> 3;
                    int i318 = i27 << 18;
                    y(cpyVar, function0, o7lVar4, cpyVar5, cpyVar9, z4, y3eVar9, y3eVar17, y3eVar10, y3eVar11, gh5VarK6, wceVar, ((i28 >> 12) & 458752) | (i28 & 14) | (i317 & SyslogConstants.LOG_ALERT) | (i317 & 896) | (i317 & 7168) | (i317 & 57344) | (3670016 & i318) | 12582912 | (234881024 & i318) | (i318 & 1879048192), ((i27 >> 9) & SyslogConstants.LOG_ALERT) | 6);
                    o7lVar3 = o7lVar4;
                    cpyVar8 = cpyVar9;
                    y3eVar7 = y3eVar10;
                    str5 = str18;
                    y3eVar6 = y3eVar9;
                    y3eVar8 = y3eVar11;
                    cpyVar7 = cpyVar16;
                    y3eVar5 = y3eVar17;
                    z3 = z4;
                    str6 = str19;
                } else {
                    wceVar.w0();
                    cpyVar7 = cpyVar4;
                    z3 = z;
                    y3eVar5 = y3eVar2;
                    cpyVar8 = cpyVar6;
                    str5 = str3;
                    str6 = str4;
                    o7lVar3 = o7lVar2;
                    y3eVar6 = y3eVar;
                    y3eVar7 = y3eVar3;
                    y3eVar8 = y3eVar4;
                }
                f6sVarE = wceVar.E();
                if (f6sVarE != null) {
                    f6sVarE.d = new Function2() { // from class: aoi
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iI0 = p45.i0(i2 | 1);
                            int iI1 = p45.i0(i3);
                            this.b.h(cpyVar, x8gVar, function0, o7lVar3, cpyVar2, cpyVar8, str5, str6, cpyVar7, z3, y3eVar6, y3eVar5, y3eVar7, y3eVar8, (rk5) obj, iI0, iI1, i4);
                            return Unit.a;
                        }
                    };
                }
            }
            i19 = i3 | 6;
            i17 = i19;
            i20 = i17 | 48;
            i21 = i4 & 4096;
            if (i21 != 0) {
                i22 = i17 | 432;
            } else {
                if ((i3 & 384) != 0) {
                    if (wceVar.j(y3eVar3)) {
                        i23 = 256;
                    } else {
                        i23 = 128;
                    }
                    i20 |= i23;
                }
                i22 = i20;
            }
            i24 = i4 & 8192;
            if (i24 != 0) {
                i25 = i22;
                if ((i3 & 3072) == 0) {
                    if (wceVar.j(y3eVar4)) {
                        i26 = 2048;
                    } else {
                        i26 = 1024;
                    }
                    i25 |= i26;
                }
                if ((i3 & 24576) != 0) {
                    i25 |= wceVar.h(this) ? 16384 : 8192;
                }
                i27 = i25;
                if ((i5 & 306783379) == 306783378) {
                    z2 = true;
                } else {
                    z2 = true;
                }
                if (wceVar.t0(i5 & 1, z2)) {
                    if (i30 != 0) {
                        int i319 = i5;
                        o7lVar4 = l7l.b;
                        i28 = i319;
                    } else {
                        i28 = i5;
                        o7lVar4 = o7lVar2;
                    }
                    if (i6 != 0) {
                        cpyVar9 = null;
                    } else {
                        cpyVar9 = cpyVar6;
                    }
                    if (i8 != 0) {
                        str3 = null;
                    }
                    if (i10 != 0) {
                        str4 = null;
                    }
                    if (i12 == 0) {
                    }
                    String str110 = str3;
                    if (i14 != 0) {
                        z4 = false;
                    } else {
                        z4 = z;
                    }
                    if (i16 != 0) {
                        y3eVar9 = z0v.f;
                    } else {
                        y3eVar9 = y3eVar;
                    }
                    y3e y3eVar18 = z0v.g;
                    if (i21 != 0) {
                        y3eVar10 = z0v.h;
                    } else {
                        y3eVar10 = y3eVar3;
                    }
                    if (i24 != 0) {
                        y3eVar11 = z0v.i;
                        str7 = str4;
                    } else {
                        str7 = str4;
                        y3eVar11 = y3eVar4;
                    }
                    cpy cpyVar17 = cpyVar10;
                    String str111 = str7;
                    gh5 gh5VarK7 = szr.K(-128221113, wceVar, new kzh((Object) str110, (Object) str111, (Object) x8gVar2, (Object) cpyVar17, (byte) 16));
                    int i3110 = i28 >> 3;
                    int i3111 = i27 << 18;
                    y(cpyVar, function0, o7lVar4, cpyVar5, cpyVar9, z4, y3eVar9, y3eVar18, y3eVar10, y3eVar11, gh5VarK7, wceVar, ((i28 >> 12) & 458752) | (i28 & 14) | (i3110 & SyslogConstants.LOG_ALERT) | (i3110 & 896) | (i3110 & 7168) | (i3110 & 57344) | (3670016 & i3111) | 12582912 | (234881024 & i3111) | (i3111 & 1879048192), ((i27 >> 9) & SyslogConstants.LOG_ALERT) | 6);
                    o7lVar3 = o7lVar4;
                    cpyVar8 = cpyVar9;
                    y3eVar7 = y3eVar10;
                    str5 = str110;
                    y3eVar6 = y3eVar9;
                    y3eVar8 = y3eVar11;
                    cpyVar7 = cpyVar17;
                    y3eVar5 = y3eVar18;
                    z3 = z4;
                    str6 = str111;
                } else {
                    wceVar.w0();
                    cpyVar7 = cpyVar4;
                    z3 = z;
                    y3eVar5 = y3eVar2;
                    cpyVar8 = cpyVar6;
                    str5 = str3;
                    str6 = str4;
                    o7lVar3 = o7lVar2;
                    y3eVar6 = y3eVar;
                    y3eVar7 = y3eVar3;
                    y3eVar8 = y3eVar4;
                }
                f6sVarE = wceVar.E();
                if (f6sVarE != null) {
                    f6sVarE.d = new Function2() { // from class: aoi
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iI0 = p45.i0(i2 | 1);
                            int iI1 = p45.i0(i3);
                            this.b.h(cpyVar, x8gVar, function0, o7lVar3, cpyVar2, cpyVar8, str5, str6, cpyVar7, z3, y3eVar6, y3eVar5, y3eVar7, y3eVar8, (rk5) obj, iI0, iI1, i4);
                            return Unit.a;
                        }
                    };
                }
            }
            i25 = i22 | 3072;
            if ((i3 & 24576) != 0) {
                i25 |= wceVar.h(this) ? 16384 : 8192;
            }
            i27 = i25;
            if ((i5 & 306783379) == 306783378) {
                z2 = true;
            } else {
                z2 = true;
            }
            if (wceVar.t0(i5 & 1, z2)) {
                if (i30 != 0) {
                    int i3112 = i5;
                    o7lVar4 = l7l.b;
                    i28 = i3112;
                } else {
                    i28 = i5;
                    o7lVar4 = o7lVar2;
                }
                if (i6 != 0) {
                    cpyVar9 = null;
                } else {
                    cpyVar9 = cpyVar6;
                }
                if (i8 != 0) {
                    str3 = null;
                }
                if (i10 != 0) {
                    str4 = null;
                }
                if (i12 == 0) {
                }
                String str112 = str3;
                if (i14 != 0) {
                    z4 = false;
                } else {
                    z4 = z;
                }
                if (i16 != 0) {
                    y3eVar9 = z0v.f;
                } else {
                    y3eVar9 = y3eVar;
                }
                y3e y3eVar19 = z0v.g;
                if (i21 != 0) {
                    y3eVar10 = z0v.h;
                } else {
                    y3eVar10 = y3eVar3;
                }
                if (i24 != 0) {
                    y3eVar11 = z0v.i;
                    str7 = str4;
                } else {
                    str7 = str4;
                    y3eVar11 = y3eVar4;
                }
                cpy cpyVar18 = cpyVar10;
                String str113 = str7;
                gh5 gh5VarK8 = szr.K(-128221113, wceVar, new kzh((Object) str112, (Object) str113, (Object) x8gVar2, (Object) cpyVar18, (byte) 16));
                int i3113 = i28 >> 3;
                int i3114 = i27 << 18;
                y(cpyVar, function0, o7lVar4, cpyVar5, cpyVar9, z4, y3eVar9, y3eVar19, y3eVar10, y3eVar11, gh5VarK8, wceVar, ((i28 >> 12) & 458752) | (i28 & 14) | (i3113 & SyslogConstants.LOG_ALERT) | (i3113 & 896) | (i3113 & 7168) | (i3113 & 57344) | (3670016 & i3114) | 12582912 | (234881024 & i3114) | (i3114 & 1879048192), ((i27 >> 9) & SyslogConstants.LOG_ALERT) | 6);
                o7lVar3 = o7lVar4;
                cpyVar8 = cpyVar9;
                y3eVar7 = y3eVar10;
                str5 = str112;
                y3eVar6 = y3eVar9;
                y3eVar8 = y3eVar11;
                cpyVar7 = cpyVar18;
                y3eVar5 = y3eVar19;
                z3 = z4;
                str6 = str113;
            } else {
                wceVar.w0();
                cpyVar7 = cpyVar4;
                z3 = z;
                y3eVar5 = y3eVar2;
                cpyVar8 = cpyVar6;
                str5 = str3;
                str6 = str4;
                o7lVar3 = o7lVar2;
                y3eVar6 = y3eVar;
                y3eVar7 = y3eVar3;
                y3eVar8 = y3eVar4;
            }
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new Function2() { // from class: aoi
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iI0 = p45.i0(i2 | 1);
                        int iI1 = p45.i0(i3);
                        this.b.h(cpyVar, x8gVar, function0, o7lVar3, cpyVar2, cpyVar8, str5, str6, cpyVar7, z3, y3eVar6, y3eVar5, y3eVar7, y3eVar8, (rk5) obj, iI0, iI1, i4);
                        return Unit.a;
                    }
                };
            }
        }
        i5 |= 3072;
        o7lVar2 = o7lVar;
        if ((i2 & 24576) == 0) {
            cpyVar5 = cpyVar2;
            if (wceVar.h(cpyVar5)) {
                i29 = 16384;
            } else {
                i29 = 8192;
            }
            i5 |= i29;
        } else {
            cpyVar5 = cpyVar2;
        }
        i6 = i4 & 32;
        if (i6 != 0) {
            i5 |= 196608;
            cpyVar6 = cpyVar3;
        } else {
            cpyVar6 = cpyVar3;
            if ((i2 & 196608) == 0) {
                if (wceVar.h(cpyVar6)) {
                    i7 = 131072;
                } else {
                    i7 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
                }
                i5 |= i7;
            }
        }
        i8 = i4 & 64;
        if (i8 != 0) {
            i5 |= 1572864;
            str3 = str;
        } else {
            str3 = str;
            if ((i2 & 1572864) == 0) {
                if (wceVar.h(str3)) {
                    i9 = ByteChannelKt.CHANNEL_MAX_SIZE;
                } else {
                    i9 = 524288;
                }
                i5 |= i9;
            }
        }
        i10 = i4 & 128;
        if (i10 != 0) {
            i5 |= 12582912;
            str4 = str2;
        } else {
            str4 = str2;
            if ((i2 & 12582912) == 0) {
                if (wceVar.h(str4)) {
                    i11 = 8388608;
                } else {
                    i11 = 4194304;
                }
                i5 |= i11;
            }
        }
        i12 = i4 & 256;
        if (i12 != 0) {
            i5 |= 100663296;
        } else if ((i2 & 100663296) == 0) {
            if (wceVar.h(cpyVar4)) {
                i13 = 67108864;
            } else {
                i13 = 33554432;
            }
            i5 |= i13;
        }
        i14 = i4 & 512;
        if (i14 != 0) {
            if ((i2 & 805306368) == 0) {
                if (wceVar.i(z)) {
                    i15 = 536870912;
                } else {
                    i15 = 268435456;
                }
                i5 |= i15;
            }
            i16 = i4 & 1024;
            if (i16 != 0) {
                if ((i3 & 6) == 0) {
                    if (wceVar.j(y3eVar)) {
                        i18 = 4;
                    } else {
                        i18 = 2;
                    }
                    i19 = i3 | i18;
                } else {
                    i16 = i16;
                    i17 = i3;
                }
                i20 = i17 | 48;
                i21 = i4 & 4096;
                if (i21 != 0) {
                    i22 = i17 | 432;
                } else {
                    if ((i3 & 384) != 0) {
                        if (wceVar.j(y3eVar3)) {
                            i23 = 256;
                        } else {
                            i23 = 128;
                        }
                        i20 |= i23;
                    }
                    i22 = i20;
                }
                i24 = i4 & 8192;
                if (i24 != 0) {
                    i25 = i22;
                    if ((i3 & 3072) == 0) {
                        if (wceVar.j(y3eVar4)) {
                            i26 = 2048;
                        } else {
                            i26 = 1024;
                        }
                        i25 |= i26;
                    }
                    if ((i3 & 24576) != 0) {
                        i25 |= wceVar.h(this) ? 16384 : 8192;
                    }
                    i27 = i25;
                    if ((i5 & 306783379) == 306783378) {
                        z2 = true;
                    } else {
                        z2 = true;
                    }
                    if (wceVar.t0(i5 & 1, z2)) {
                        if (i30 != 0) {
                            int i3115 = i5;
                            o7lVar4 = l7l.b;
                            i28 = i3115;
                        } else {
                            i28 = i5;
                            o7lVar4 = o7lVar2;
                        }
                        if (i6 != 0) {
                            cpyVar9 = null;
                        } else {
                            cpyVar9 = cpyVar6;
                        }
                        if (i8 != 0) {
                            str3 = null;
                        }
                        if (i10 != 0) {
                            str4 = null;
                        }
                        if (i12 == 0) {
                        }
                        String str114 = str3;
                        if (i14 != 0) {
                            z4 = false;
                        } else {
                            z4 = z;
                        }
                        if (i16 != 0) {
                            y3eVar9 = z0v.f;
                        } else {
                            y3eVar9 = y3eVar;
                        }
                        y3e y3eVar110 = z0v.g;
                        if (i21 != 0) {
                            y3eVar10 = z0v.h;
                        } else {
                            y3eVar10 = y3eVar3;
                        }
                        if (i24 != 0) {
                            y3eVar11 = z0v.i;
                            str7 = str4;
                        } else {
                            str7 = str4;
                            y3eVar11 = y3eVar4;
                        }
                        cpy cpyVar19 = cpyVar10;
                        String str115 = str7;
                        gh5 gh5VarK9 = szr.K(-128221113, wceVar, new kzh((Object) str114, (Object) str115, (Object) x8gVar2, (Object) cpyVar19, (byte) 16));
                        int i3116 = i28 >> 3;
                        int i3117 = i27 << 18;
                        y(cpyVar, function0, o7lVar4, cpyVar5, cpyVar9, z4, y3eVar9, y3eVar110, y3eVar10, y3eVar11, gh5VarK9, wceVar, ((i28 >> 12) & 458752) | (i28 & 14) | (i3116 & SyslogConstants.LOG_ALERT) | (i3116 & 896) | (i3116 & 7168) | (i3116 & 57344) | (3670016 & i3117) | 12582912 | (234881024 & i3117) | (i3117 & 1879048192), ((i27 >> 9) & SyslogConstants.LOG_ALERT) | 6);
                        o7lVar3 = o7lVar4;
                        cpyVar8 = cpyVar9;
                        y3eVar7 = y3eVar10;
                        str5 = str114;
                        y3eVar6 = y3eVar9;
                        y3eVar8 = y3eVar11;
                        cpyVar7 = cpyVar19;
                        y3eVar5 = y3eVar110;
                        z3 = z4;
                        str6 = str115;
                    } else {
                        wceVar.w0();
                        cpyVar7 = cpyVar4;
                        z3 = z;
                        y3eVar5 = y3eVar2;
                        cpyVar8 = cpyVar6;
                        str5 = str3;
                        str6 = str4;
                        o7lVar3 = o7lVar2;
                        y3eVar6 = y3eVar;
                        y3eVar7 = y3eVar3;
                        y3eVar8 = y3eVar4;
                    }
                    f6sVarE = wceVar.E();
                    if (f6sVarE != null) {
                        f6sVarE.d = new Function2() { // from class: aoi
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                int iI0 = p45.i0(i2 | 1);
                                int iI1 = p45.i0(i3);
                                this.b.h(cpyVar, x8gVar, function0, o7lVar3, cpyVar2, cpyVar8, str5, str6, cpyVar7, z3, y3eVar6, y3eVar5, y3eVar7, y3eVar8, (rk5) obj, iI0, iI1, i4);
                                return Unit.a;
                            }
                        };
                    }
                }
                i25 = i22 | 3072;
                if ((i3 & 24576) != 0) {
                    i25 |= wceVar.h(this) ? 16384 : 8192;
                }
                i27 = i25;
                if ((i5 & 306783379) == 306783378) {
                    z2 = true;
                } else {
                    z2 = true;
                }
                if (wceVar.t0(i5 & 1, z2)) {
                    if (i30 != 0) {
                        int i3118 = i5;
                        o7lVar4 = l7l.b;
                        i28 = i3118;
                    } else {
                        i28 = i5;
                        o7lVar4 = o7lVar2;
                    }
                    if (i6 != 0) {
                        cpyVar9 = null;
                    } else {
                        cpyVar9 = cpyVar6;
                    }
                    if (i8 != 0) {
                        str3 = null;
                    }
                    if (i10 != 0) {
                        str4 = null;
                    }
                    if (i12 == 0) {
                    }
                    String str116 = str3;
                    if (i14 != 0) {
                        z4 = false;
                    } else {
                        z4 = z;
                    }
                    if (i16 != 0) {
                        y3eVar9 = z0v.f;
                    } else {
                        y3eVar9 = y3eVar;
                    }
                    y3e y3eVar111 = z0v.g;
                    if (i21 != 0) {
                        y3eVar10 = z0v.h;
                    } else {
                        y3eVar10 = y3eVar3;
                    }
                    if (i24 != 0) {
                        y3eVar11 = z0v.i;
                        str7 = str4;
                    } else {
                        str7 = str4;
                        y3eVar11 = y3eVar4;
                    }
                    cpy cpyVar110 = cpyVar10;
                    String str117 = str7;
                    gh5 gh5VarK10 = szr.K(-128221113, wceVar, new kzh((Object) str116, (Object) str117, (Object) x8gVar2, (Object) cpyVar110, (byte) 16));
                    int i3119 = i28 >> 3;
                    int i31110 = i27 << 18;
                    y(cpyVar, function0, o7lVar4, cpyVar5, cpyVar9, z4, y3eVar9, y3eVar111, y3eVar10, y3eVar11, gh5VarK10, wceVar, ((i28 >> 12) & 458752) | (i28 & 14) | (i3119 & SyslogConstants.LOG_ALERT) | (i3119 & 896) | (i3119 & 7168) | (i3119 & 57344) | (3670016 & i31110) | 12582912 | (234881024 & i31110) | (i31110 & 1879048192), ((i27 >> 9) & SyslogConstants.LOG_ALERT) | 6);
                    o7lVar3 = o7lVar4;
                    cpyVar8 = cpyVar9;
                    y3eVar7 = y3eVar10;
                    str5 = str116;
                    y3eVar6 = y3eVar9;
                    y3eVar8 = y3eVar11;
                    cpyVar7 = cpyVar110;
                    y3eVar5 = y3eVar111;
                    z3 = z4;
                    str6 = str117;
                } else {
                    wceVar.w0();
                    cpyVar7 = cpyVar4;
                    z3 = z;
                    y3eVar5 = y3eVar2;
                    cpyVar8 = cpyVar6;
                    str5 = str3;
                    str6 = str4;
                    o7lVar3 = o7lVar2;
                    y3eVar6 = y3eVar;
                    y3eVar7 = y3eVar3;
                    y3eVar8 = y3eVar4;
                }
                f6sVarE = wceVar.E();
                if (f6sVarE != null) {
                    f6sVarE.d = new Function2() { // from class: aoi
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iI0 = p45.i0(i2 | 1);
                            int iI1 = p45.i0(i3);
                            this.b.h(cpyVar, x8gVar, function0, o7lVar3, cpyVar2, cpyVar8, str5, str6, cpyVar7, z3, y3eVar6, y3eVar5, y3eVar7, y3eVar8, (rk5) obj, iI0, iI1, i4);
                            return Unit.a;
                        }
                    };
                }
            }
            i19 = i3 | 6;
            i17 = i19;
            i20 = i17 | 48;
            i21 = i4 & 4096;
            if (i21 != 0) {
                i22 = i17 | 432;
            } else {
                if ((i3 & 384) != 0) {
                    if (wceVar.j(y3eVar3)) {
                        i23 = 256;
                    } else {
                        i23 = 128;
                    }
                    i20 |= i23;
                }
                i22 = i20;
            }
            i24 = i4 & 8192;
            if (i24 != 0) {
                i25 = i22;
                if ((i3 & 3072) == 0) {
                    if (wceVar.j(y3eVar4)) {
                        i26 = 2048;
                    } else {
                        i26 = 1024;
                    }
                    i25 |= i26;
                }
                if ((i3 & 24576) != 0) {
                    i25 |= wceVar.h(this) ? 16384 : 8192;
                }
                i27 = i25;
                if ((i5 & 306783379) == 306783378) {
                    z2 = true;
                } else {
                    z2 = true;
                }
                if (wceVar.t0(i5 & 1, z2)) {
                    if (i30 != 0) {
                        int i31111 = i5;
                        o7lVar4 = l7l.b;
                        i28 = i31111;
                    } else {
                        i28 = i5;
                        o7lVar4 = o7lVar2;
                    }
                    if (i6 != 0) {
                        cpyVar9 = null;
                    } else {
                        cpyVar9 = cpyVar6;
                    }
                    if (i8 != 0) {
                        str3 = null;
                    }
                    if (i10 != 0) {
                        str4 = null;
                    }
                    if (i12 == 0) {
                    }
                    String str118 = str3;
                    if (i14 != 0) {
                        z4 = false;
                    } else {
                        z4 = z;
                    }
                    if (i16 != 0) {
                        y3eVar9 = z0v.f;
                    } else {
                        y3eVar9 = y3eVar;
                    }
                    y3e y3eVar112 = z0v.g;
                    if (i21 != 0) {
                        y3eVar10 = z0v.h;
                    } else {
                        y3eVar10 = y3eVar3;
                    }
                    if (i24 != 0) {
                        y3eVar11 = z0v.i;
                        str7 = str4;
                    } else {
                        str7 = str4;
                        y3eVar11 = y3eVar4;
                    }
                    cpy cpyVar111 = cpyVar10;
                    String str119 = str7;
                    gh5 gh5VarK11 = szr.K(-128221113, wceVar, new kzh((Object) str118, (Object) str119, (Object) x8gVar2, (Object) cpyVar111, (byte) 16));
                    int i31112 = i28 >> 3;
                    int i31113 = i27 << 18;
                    y(cpyVar, function0, o7lVar4, cpyVar5, cpyVar9, z4, y3eVar9, y3eVar112, y3eVar10, y3eVar11, gh5VarK11, wceVar, ((i28 >> 12) & 458752) | (i28 & 14) | (i31112 & SyslogConstants.LOG_ALERT) | (i31112 & 896) | (i31112 & 7168) | (i31112 & 57344) | (3670016 & i31113) | 12582912 | (234881024 & i31113) | (i31113 & 1879048192), ((i27 >> 9) & SyslogConstants.LOG_ALERT) | 6);
                    o7lVar3 = o7lVar4;
                    cpyVar8 = cpyVar9;
                    y3eVar7 = y3eVar10;
                    str5 = str118;
                    y3eVar6 = y3eVar9;
                    y3eVar8 = y3eVar11;
                    cpyVar7 = cpyVar111;
                    y3eVar5 = y3eVar112;
                    z3 = z4;
                    str6 = str119;
                } else {
                    wceVar.w0();
                    cpyVar7 = cpyVar4;
                    z3 = z;
                    y3eVar5 = y3eVar2;
                    cpyVar8 = cpyVar6;
                    str5 = str3;
                    str6 = str4;
                    o7lVar3 = o7lVar2;
                    y3eVar6 = y3eVar;
                    y3eVar7 = y3eVar3;
                    y3eVar8 = y3eVar4;
                }
                f6sVarE = wceVar.E();
                if (f6sVarE != null) {
                    f6sVarE.d = new Function2() { // from class: aoi
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iI0 = p45.i0(i2 | 1);
                            int iI1 = p45.i0(i3);
                            this.b.h(cpyVar, x8gVar, function0, o7lVar3, cpyVar2, cpyVar8, str5, str6, cpyVar7, z3, y3eVar6, y3eVar5, y3eVar7, y3eVar8, (rk5) obj, iI0, iI1, i4);
                            return Unit.a;
                        }
                    };
                }
            }
            i25 = i22 | 3072;
            if ((i3 & 24576) != 0) {
                i25 |= wceVar.h(this) ? 16384 : 8192;
            }
            i27 = i25;
            if ((i5 & 306783379) == 306783378) {
                z2 = true;
            } else {
                z2 = true;
            }
            if (wceVar.t0(i5 & 1, z2)) {
                if (i30 != 0) {
                    int i31114 = i5;
                    o7lVar4 = l7l.b;
                    i28 = i31114;
                } else {
                    i28 = i5;
                    o7lVar4 = o7lVar2;
                }
                if (i6 != 0) {
                    cpyVar9 = null;
                } else {
                    cpyVar9 = cpyVar6;
                }
                if (i8 != 0) {
                    str3 = null;
                }
                if (i10 != 0) {
                    str4 = null;
                }
                if (i12 == 0) {
                }
                String str1110 = str3;
                if (i14 != 0) {
                    z4 = false;
                } else {
                    z4 = z;
                }
                if (i16 != 0) {
                    y3eVar9 = z0v.f;
                } else {
                    y3eVar9 = y3eVar;
                }
                y3e y3eVar113 = z0v.g;
                if (i21 != 0) {
                    y3eVar10 = z0v.h;
                } else {
                    y3eVar10 = y3eVar3;
                }
                if (i24 != 0) {
                    y3eVar11 = z0v.i;
                    str7 = str4;
                } else {
                    str7 = str4;
                    y3eVar11 = y3eVar4;
                }
                cpy cpyVar112 = cpyVar10;
                String str1111 = str7;
                gh5 gh5VarK12 = szr.K(-128221113, wceVar, new kzh((Object) str1110, (Object) str1111, (Object) x8gVar2, (Object) cpyVar112, (byte) 16));
                int i31115 = i28 >> 3;
                int i31116 = i27 << 18;
                y(cpyVar, function0, o7lVar4, cpyVar5, cpyVar9, z4, y3eVar9, y3eVar113, y3eVar10, y3eVar11, gh5VarK12, wceVar, ((i28 >> 12) & 458752) | (i28 & 14) | (i31115 & SyslogConstants.LOG_ALERT) | (i31115 & 896) | (i31115 & 7168) | (i31115 & 57344) | (3670016 & i31116) | 12582912 | (234881024 & i31116) | (i31116 & 1879048192), ((i27 >> 9) & SyslogConstants.LOG_ALERT) | 6);
                o7lVar3 = o7lVar4;
                cpyVar8 = cpyVar9;
                y3eVar7 = y3eVar10;
                str5 = str1110;
                y3eVar6 = y3eVar9;
                y3eVar8 = y3eVar11;
                cpyVar7 = cpyVar112;
                y3eVar5 = y3eVar113;
                z3 = z4;
                str6 = str1111;
            } else {
                wceVar.w0();
                cpyVar7 = cpyVar4;
                z3 = z;
                y3eVar5 = y3eVar2;
                cpyVar8 = cpyVar6;
                str5 = str3;
                str6 = str4;
                o7lVar3 = o7lVar2;
                y3eVar6 = y3eVar;
                y3eVar7 = y3eVar3;
                y3eVar8 = y3eVar4;
            }
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new Function2() { // from class: aoi
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iI0 = p45.i0(i2 | 1);
                        int iI1 = p45.i0(i3);
                        this.b.h(cpyVar, x8gVar, function0, o7lVar3, cpyVar2, cpyVar8, str5, str6, cpyVar7, z3, y3eVar6, y3eVar5, y3eVar7, y3eVar8, (rk5) obj, iI0, iI1, i4);
                        return Unit.a;
                    }
                };
            }
        }
        i5 |= 805306368;
        i16 = i4 & 1024;
        if (i16 != 0) {
            if ((i3 & 6) == 0) {
                if (wceVar.j(y3eVar)) {
                    i18 = 4;
                } else {
                    i18 = 2;
                }
                i19 = i3 | i18;
            } else {
                i16 = i16;
                i17 = i3;
            }
            i20 = i17 | 48;
            i21 = i4 & 4096;
            if (i21 != 0) {
                i22 = i17 | 432;
            } else {
                if ((i3 & 384) != 0) {
                    if (wceVar.j(y3eVar3)) {
                        i23 = 256;
                    } else {
                        i23 = 128;
                    }
                    i20 |= i23;
                }
                i22 = i20;
            }
            i24 = i4 & 8192;
            if (i24 != 0) {
                i25 = i22;
                if ((i3 & 3072) == 0) {
                    if (wceVar.j(y3eVar4)) {
                        i26 = 2048;
                    } else {
                        i26 = 1024;
                    }
                    i25 |= i26;
                }
                if ((i3 & 24576) != 0) {
                    i25 |= wceVar.h(this) ? 16384 : 8192;
                }
                i27 = i25;
                if ((i5 & 306783379) == 306783378) {
                    z2 = true;
                } else {
                    z2 = true;
                }
                if (wceVar.t0(i5 & 1, z2)) {
                    if (i30 != 0) {
                        int i31117 = i5;
                        o7lVar4 = l7l.b;
                        i28 = i31117;
                    } else {
                        i28 = i5;
                        o7lVar4 = o7lVar2;
                    }
                    if (i6 != 0) {
                        cpyVar9 = null;
                    } else {
                        cpyVar9 = cpyVar6;
                    }
                    if (i8 != 0) {
                        str3 = null;
                    }
                    if (i10 != 0) {
                        str4 = null;
                    }
                    if (i12 == 0) {
                    }
                    String str1112 = str3;
                    if (i14 != 0) {
                        z4 = false;
                    } else {
                        z4 = z;
                    }
                    if (i16 != 0) {
                        y3eVar9 = z0v.f;
                    } else {
                        y3eVar9 = y3eVar;
                    }
                    y3e y3eVar114 = z0v.g;
                    if (i21 != 0) {
                        y3eVar10 = z0v.h;
                    } else {
                        y3eVar10 = y3eVar3;
                    }
                    if (i24 != 0) {
                        y3eVar11 = z0v.i;
                        str7 = str4;
                    } else {
                        str7 = str4;
                        y3eVar11 = y3eVar4;
                    }
                    cpy cpyVar113 = cpyVar10;
                    String str1113 = str7;
                    gh5 gh5VarK13 = szr.K(-128221113, wceVar, new kzh((Object) str1112, (Object) str1113, (Object) x8gVar2, (Object) cpyVar113, (byte) 16));
                    int i31118 = i28 >> 3;
                    int i31119 = i27 << 18;
                    y(cpyVar, function0, o7lVar4, cpyVar5, cpyVar9, z4, y3eVar9, y3eVar114, y3eVar10, y3eVar11, gh5VarK13, wceVar, ((i28 >> 12) & 458752) | (i28 & 14) | (i31118 & SyslogConstants.LOG_ALERT) | (i31118 & 896) | (i31118 & 7168) | (i31118 & 57344) | (3670016 & i31119) | 12582912 | (234881024 & i31119) | (i31119 & 1879048192), ((i27 >> 9) & SyslogConstants.LOG_ALERT) | 6);
                    o7lVar3 = o7lVar4;
                    cpyVar8 = cpyVar9;
                    y3eVar7 = y3eVar10;
                    str5 = str1112;
                    y3eVar6 = y3eVar9;
                    y3eVar8 = y3eVar11;
                    cpyVar7 = cpyVar113;
                    y3eVar5 = y3eVar114;
                    z3 = z4;
                    str6 = str1113;
                } else {
                    wceVar.w0();
                    cpyVar7 = cpyVar4;
                    z3 = z;
                    y3eVar5 = y3eVar2;
                    cpyVar8 = cpyVar6;
                    str5 = str3;
                    str6 = str4;
                    o7lVar3 = o7lVar2;
                    y3eVar6 = y3eVar;
                    y3eVar7 = y3eVar3;
                    y3eVar8 = y3eVar4;
                }
                f6sVarE = wceVar.E();
                if (f6sVarE != null) {
                    f6sVarE.d = new Function2() { // from class: aoi
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iI0 = p45.i0(i2 | 1);
                            int iI1 = p45.i0(i3);
                            this.b.h(cpyVar, x8gVar, function0, o7lVar3, cpyVar2, cpyVar8, str5, str6, cpyVar7, z3, y3eVar6, y3eVar5, y3eVar7, y3eVar8, (rk5) obj, iI0, iI1, i4);
                            return Unit.a;
                        }
                    };
                }
            }
            i25 = i22 | 3072;
            if ((i3 & 24576) != 0) {
                i25 |= wceVar.h(this) ? 16384 : 8192;
            }
            i27 = i25;
            if ((i5 & 306783379) == 306783378) {
                z2 = true;
            } else {
                z2 = true;
            }
            if (wceVar.t0(i5 & 1, z2)) {
                if (i30 != 0) {
                    int i311110 = i5;
                    o7lVar4 = l7l.b;
                    i28 = i311110;
                } else {
                    i28 = i5;
                    o7lVar4 = o7lVar2;
                }
                if (i6 != 0) {
                    cpyVar9 = null;
                } else {
                    cpyVar9 = cpyVar6;
                }
                if (i8 != 0) {
                    str3 = null;
                }
                if (i10 != 0) {
                    str4 = null;
                }
                if (i12 == 0) {
                }
                String str1114 = str3;
                if (i14 != 0) {
                    z4 = false;
                } else {
                    z4 = z;
                }
                if (i16 != 0) {
                    y3eVar9 = z0v.f;
                } else {
                    y3eVar9 = y3eVar;
                }
                y3e y3eVar115 = z0v.g;
                if (i21 != 0) {
                    y3eVar10 = z0v.h;
                } else {
                    y3eVar10 = y3eVar3;
                }
                if (i24 != 0) {
                    y3eVar11 = z0v.i;
                    str7 = str4;
                } else {
                    str7 = str4;
                    y3eVar11 = y3eVar4;
                }
                cpy cpyVar114 = cpyVar10;
                String str1115 = str7;
                gh5 gh5VarK14 = szr.K(-128221113, wceVar, new kzh((Object) str1114, (Object) str1115, (Object) x8gVar2, (Object) cpyVar114, (byte) 16));
                int i311111 = i28 >> 3;
                int i311112 = i27 << 18;
                y(cpyVar, function0, o7lVar4, cpyVar5, cpyVar9, z4, y3eVar9, y3eVar115, y3eVar10, y3eVar11, gh5VarK14, wceVar, ((i28 >> 12) & 458752) | (i28 & 14) | (i311111 & SyslogConstants.LOG_ALERT) | (i311111 & 896) | (i311111 & 7168) | (i311111 & 57344) | (3670016 & i311112) | 12582912 | (234881024 & i311112) | (i311112 & 1879048192), ((i27 >> 9) & SyslogConstants.LOG_ALERT) | 6);
                o7lVar3 = o7lVar4;
                cpyVar8 = cpyVar9;
                y3eVar7 = y3eVar10;
                str5 = str1114;
                y3eVar6 = y3eVar9;
                y3eVar8 = y3eVar11;
                cpyVar7 = cpyVar114;
                y3eVar5 = y3eVar115;
                z3 = z4;
                str6 = str1115;
            } else {
                wceVar.w0();
                cpyVar7 = cpyVar4;
                z3 = z;
                y3eVar5 = y3eVar2;
                cpyVar8 = cpyVar6;
                str5 = str3;
                str6 = str4;
                o7lVar3 = o7lVar2;
                y3eVar6 = y3eVar;
                y3eVar7 = y3eVar3;
                y3eVar8 = y3eVar4;
            }
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new Function2() { // from class: aoi
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iI0 = p45.i0(i2 | 1);
                        int iI1 = p45.i0(i3);
                        this.b.h(cpyVar, x8gVar, function0, o7lVar3, cpyVar2, cpyVar8, str5, str6, cpyVar7, z3, y3eVar6, y3eVar5, y3eVar7, y3eVar8, (rk5) obj, iI0, iI1, i4);
                        return Unit.a;
                    }
                };
            }
        }
        i19 = i3 | 6;
        i17 = i19;
        i20 = i17 | 48;
        i21 = i4 & 4096;
        if (i21 != 0) {
            i22 = i17 | 432;
        } else {
            if ((i3 & 384) != 0) {
                if (wceVar.j(y3eVar3)) {
                    i23 = 256;
                } else {
                    i23 = 128;
                }
                i20 |= i23;
            }
            i22 = i20;
        }
        i24 = i4 & 8192;
        if (i24 != 0) {
            i25 = i22;
            if ((i3 & 3072) == 0) {
                if (wceVar.j(y3eVar4)) {
                    i26 = 2048;
                } else {
                    i26 = 1024;
                }
                i25 |= i26;
            }
            if ((i3 & 24576) != 0) {
                i25 |= wceVar.h(this) ? 16384 : 8192;
            }
            i27 = i25;
            if ((i5 & 306783379) == 306783378) {
                z2 = true;
            } else {
                z2 = true;
            }
            if (wceVar.t0(i5 & 1, z2)) {
                if (i30 != 0) {
                    int i311113 = i5;
                    o7lVar4 = l7l.b;
                    i28 = i311113;
                } else {
                    i28 = i5;
                    o7lVar4 = o7lVar2;
                }
                if (i6 != 0) {
                    cpyVar9 = null;
                } else {
                    cpyVar9 = cpyVar6;
                }
                if (i8 != 0) {
                    str3 = null;
                }
                if (i10 != 0) {
                    str4 = null;
                }
                if (i12 == 0) {
                }
                String str1116 = str3;
                if (i14 != 0) {
                    z4 = false;
                } else {
                    z4 = z;
                }
                if (i16 != 0) {
                    y3eVar9 = z0v.f;
                } else {
                    y3eVar9 = y3eVar;
                }
                y3e y3eVar116 = z0v.g;
                if (i21 != 0) {
                    y3eVar10 = z0v.h;
                } else {
                    y3eVar10 = y3eVar3;
                }
                if (i24 != 0) {
                    y3eVar11 = z0v.i;
                    str7 = str4;
                } else {
                    str7 = str4;
                    y3eVar11 = y3eVar4;
                }
                cpy cpyVar115 = cpyVar10;
                String str1117 = str7;
                gh5 gh5VarK15 = szr.K(-128221113, wceVar, new kzh((Object) str1116, (Object) str1117, (Object) x8gVar2, (Object) cpyVar115, (byte) 16));
                int i311114 = i28 >> 3;
                int i311115 = i27 << 18;
                y(cpyVar, function0, o7lVar4, cpyVar5, cpyVar9, z4, y3eVar9, y3eVar116, y3eVar10, y3eVar11, gh5VarK15, wceVar, ((i28 >> 12) & 458752) | (i28 & 14) | (i311114 & SyslogConstants.LOG_ALERT) | (i311114 & 896) | (i311114 & 7168) | (i311114 & 57344) | (3670016 & i311115) | 12582912 | (234881024 & i311115) | (i311115 & 1879048192), ((i27 >> 9) & SyslogConstants.LOG_ALERT) | 6);
                o7lVar3 = o7lVar4;
                cpyVar8 = cpyVar9;
                y3eVar7 = y3eVar10;
                str5 = str1116;
                y3eVar6 = y3eVar9;
                y3eVar8 = y3eVar11;
                cpyVar7 = cpyVar115;
                y3eVar5 = y3eVar116;
                z3 = z4;
                str6 = str1117;
            } else {
                wceVar.w0();
                cpyVar7 = cpyVar4;
                z3 = z;
                y3eVar5 = y3eVar2;
                cpyVar8 = cpyVar6;
                str5 = str3;
                str6 = str4;
                o7lVar3 = o7lVar2;
                y3eVar6 = y3eVar;
                y3eVar7 = y3eVar3;
                y3eVar8 = y3eVar4;
            }
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new Function2() { // from class: aoi
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iI0 = p45.i0(i2 | 1);
                        int iI1 = p45.i0(i3);
                        this.b.h(cpyVar, x8gVar, function0, o7lVar3, cpyVar2, cpyVar8, str5, str6, cpyVar7, z3, y3eVar6, y3eVar5, y3eVar7, y3eVar8, (rk5) obj, iI0, iI1, i4);
                        return Unit.a;
                    }
                };
            }
        }
        i25 = i22 | 3072;
        if ((i3 & 24576) != 0) {
            i25 |= wceVar.h(this) ? 16384 : 8192;
        }
        i27 = i25;
        if ((i5 & 306783379) == 306783378) {
            z2 = true;
        } else {
            z2 = true;
        }
        if (wceVar.t0(i5 & 1, z2)) {
            if (i30 != 0) {
                int i311116 = i5;
                o7lVar4 = l7l.b;
                i28 = i311116;
            } else {
                i28 = i5;
                o7lVar4 = o7lVar2;
            }
            if (i6 != 0) {
                cpyVar9 = null;
            } else {
                cpyVar9 = cpyVar6;
            }
            if (i8 != 0) {
                str3 = null;
            }
            if (i10 != 0) {
                str4 = null;
            }
            if (i12 == 0) {
            }
            String str1118 = str3;
            if (i14 != 0) {
                z4 = false;
            } else {
                z4 = z;
            }
            if (i16 != 0) {
                y3eVar9 = z0v.f;
            } else {
                y3eVar9 = y3eVar;
            }
            y3e y3eVar117 = z0v.g;
            if (i21 != 0) {
                y3eVar10 = z0v.h;
            } else {
                y3eVar10 = y3eVar3;
            }
            if (i24 != 0) {
                y3eVar11 = z0v.i;
                str7 = str4;
            } else {
                str7 = str4;
                y3eVar11 = y3eVar4;
            }
            cpy cpyVar116 = cpyVar10;
            String str1119 = str7;
            gh5 gh5VarK16 = szr.K(-128221113, wceVar, new kzh((Object) str1118, (Object) str1119, (Object) x8gVar2, (Object) cpyVar116, (byte) 16));
            int i311117 = i28 >> 3;
            int i311118 = i27 << 18;
            y(cpyVar, function0, o7lVar4, cpyVar5, cpyVar9, z4, y3eVar9, y3eVar117, y3eVar10, y3eVar11, gh5VarK16, wceVar, ((i28 >> 12) & 458752) | (i28 & 14) | (i311117 & SyslogConstants.LOG_ALERT) | (i311117 & 896) | (i311117 & 7168) | (i311117 & 57344) | (3670016 & i311118) | 12582912 | (234881024 & i311118) | (i311118 & 1879048192), ((i27 >> 9) & SyslogConstants.LOG_ALERT) | 6);
            o7lVar3 = o7lVar4;
            cpyVar8 = cpyVar9;
            y3eVar7 = y3eVar10;
            str5 = str1118;
            y3eVar6 = y3eVar9;
            y3eVar8 = y3eVar11;
            cpyVar7 = cpyVar116;
            y3eVar5 = y3eVar117;
            z3 = z4;
            str6 = str1119;
        } else {
            wceVar.w0();
            cpyVar7 = cpyVar4;
            z3 = z;
            y3eVar5 = y3eVar2;
            cpyVar8 = cpyVar6;
            str5 = str3;
            str6 = str4;
            o7lVar3 = o7lVar2;
            y3eVar6 = y3eVar;
            y3eVar7 = y3eVar3;
            y3eVar8 = y3eVar4;
        }
        f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new Function2() { // from class: aoi
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iI0 = p45.i0(i2 | 1);
                    int iI1 = p45.i0(i3);
                    this.b.h(cpyVar, x8gVar, function0, o7lVar3, cpyVar2, cpyVar8, str5, str6, cpyVar7, z3, y3eVar6, y3eVar5, y3eVar7, y3eVar8, (rk5) obj, iI0, iI1, i4);
                    return Unit.a;
                }
            };
        }
    }

    public void i(wf20 wf20Var, o7l o7lVar, rk5 rk5Var, int i2) {
        int i3;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1741823257);
        if ((i2 & 6) == 0) {
            i3 = i2 | (wceVar.h(wf20Var) ? 4 : 2);
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= wceVar.h(o7lVar) ? 32 : 16;
        }
        if (wceVar.t0(i3 & 1, (i3 & 19) != 18)) {
            o7l o7lVarN = yg8.n(hzg.i(phw.e(o7lVar, 1.0f), pwt.b(wf20Var.a.m648getRadiusD9Ej5fM())), wf20Var.b.a(wceVar, 0).a, bb20.k);
            x05 x05VarA = v05.a(al6.d, jy9.o, wceVar, 0);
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
            ka3 ka3Var = jy9.c;
            mok mokVarC = rj3.c(ka3Var, false);
            int iHashCode2 = Long.hashCode(wceVar.T);
            q2q q2qVarP2 = wceVar.p();
            l7l l7lVar = l7l.b;
            o7l o7lVarF2 = e78.F(wceVar, l7lVar);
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
            wf20Var.c.invoke(wceVar, 0);
            wceVar.w(true);
            mok mokVarC2 = rj3.c(ka3Var, false);
            int iHashCode3 = Long.hashCode(wceVar.T);
            q2q q2qVarP3 = wceVar.p();
            o7l o7lVarF3 = e78.F(wceVar, l7lVar);
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, mokVarC2, wa1Var);
            h7z.f(wceVar, q2qVarP3, wa1Var2);
            u.A(iHashCode3, wceVar, wa1Var3, wceVar, qa0Var);
            h7z.f(wceVar, o7lVarF3, wa1Var4);
            wf20Var.d.invoke(wceVar, 0);
            wceVar.w(true);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new vyz(this, wf20Var, o7lVar, i2, (byte) 11);
        }
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0059  */
    /* JADX WARN: Code duplicated, block: B:32:0x005b  */
    /* JADX WARN: Code duplicated, block: B:35:0x0064 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:36:0x0066  */
    /* JADX WARN: Code duplicated, block: B:37:0x006a  */
    /* JADX WARN: Code duplicated, block: B:40:0x008b  */
    /* JADX WARN: Code duplicated, block: B:41:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:44:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:47:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:49:0x00be  */
    /* JADX WARN: Code duplicated, block: B:52:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:55:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:56:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:59:0x011e  */
    /* JADX WARN: Code duplicated, block: B:61:0x0125  */
    /* JADX WARN: Code duplicated, block: B:64:0x0151  */
    /* JADX WARN: Code duplicated, block: B:66:0x0158  */
    /* JADX WARN: Code duplicated, block: B:69:0x0184  */
    /* JADX WARN: Code duplicated, block: B:71:0x018b  */
    /* JADX WARN: Code duplicated, block: B:73:0x01cd  */
    /* JADX WARN: Code duplicated, block: B:76:0x01d7  */
    /* JADX WARN: Code duplicated, block: B:78:? A[RETURN, SYNTHETIC] */
    public void j(boolean z, Function1 function1, o7l o7lVar, rk5 rk5Var, int i2, int i3) {
        int i4;
        o7l o7lVar2;
        boolean z2;
        o7l o7lVar3;
        f6s f6sVarE;
        o7l o7lVar4;
        long jD;
        long jD2;
        long j2;
        long jF;
        long j3;
        bx9 bx9Var;
        long j4;
        long j5;
        long j6;
        function1.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(524171572);
        if ((i2 & 6) == 0) {
            i4 = (wceVar.i(z) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= wceVar.j(function1) ? 32 : 16;
        }
        int i5 = i3 & 4;
        if (i5 == 0) {
            if ((i2 & 384) == 0) {
                o7lVar2 = o7lVar;
                i4 |= wceVar.h(o7lVar2) ? 256 : 128;
            }
            if ((i4 & 147) != 146) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (wceVar.t0(i4 & 1, z2)) {
                if (i5 != 0) {
                    o7lVar4 = l7l.b;
                } else {
                    o7lVar4 = o7lVar2;
                }
                mx8 mx8Var = zfx.a;
                jD = c09.d.d(wceVar);
                jD2 = s09.d.d(wceVar);
                o7l o7lVarB = u2j.B(e78.w(o7lVar4), new vxx(), wceVar, 0);
                if ((1 & 996) != 0) {
                    j2 = ((vz4) ((nqw) ((t05) wceVar.n(u05.a)).d).getValue()).a;
                } else {
                    j2 = jD;
                }
                if ((996 & 2) != 0) {
                    jD = j2;
                }
                if ((996 & 8) != 0) {
                    jF = ((t05) wceVar.n(u05.a)).f();
                } else {
                    jF = jD2;
                }
                if ((996 & 16) != 0) {
                    jD2 = ((t05) wceVar.n(u05.a)).c();
                }
                bx9 bx9Var2 = wa6.a;
                j3 = ((vz4) wceVar.n(bx9Var2)).a;
                int i6 = i4;
                bx9Var = u05.a;
                if (((t05) wceVar.n(bx9Var)).g()) {
                    uq50.R(j3);
                } else {
                    uq50.R(j3);
                }
                o7l o7lVar5 = o7lVar4;
                long jU = uq50.u(vz4.c(j2, 0.38f), ((t05) wceVar.n(bx9Var)).f());
                j4 = ((vz4) wceVar.n(bx9Var2)).a;
                if (((t05) wceVar.n(bx9Var)).g()) {
                    uq50.R(j4);
                } else {
                    uq50.R(j4);
                }
                long j7 = j2;
                long jU2 = uq50.u(vz4.c(jD, 0.38f), ((t05) wceVar.n(bx9Var)).f());
                j5 = ((vz4) wceVar.n(bx9Var2)).a;
                if (((t05) wceVar.n(bx9Var)).g()) {
                    uq50.R(j5);
                } else {
                    uq50.R(j5);
                }
                long j8 = jF;
                long jU3 = uq50.u(vz4.c(jF, 0.38f), ((t05) wceVar.n(bx9Var)).f());
                j6 = ((vz4) wceVar.n(bx9Var2)).a;
                if (((t05) wceVar.n(bx9Var)).g()) {
                    uq50.R(j6);
                } else {
                    uq50.R(j6);
                }
                wxx.a(z, function1, o7lVarB, false, new hr8(j7, vz4.c(jD, 0.54f), j8, vz4.c(jD2, 0.38f), jU, vz4.c(jU2, 0.54f), jU3, vz4.c(uq50.u(vz4.c(jD2, 0.38f), ((t05) wceVar.n(bx9Var)).f()), 0.38f)), wceVar, i6 & 126);
                o7lVar3 = o7lVar5;
            } else {
                wceVar.w0();
                o7lVar3 = o7lVar2;
            }
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new gk3((Object) this, z, function1, o7lVar3, i2, i3, (byte) 7);
            }
        }
        i4 |= 384;
        o7lVar2 = o7lVar;
        if ((i4 & 147) != 146) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (wceVar.t0(i4 & 1, z2)) {
            if (i5 != 0) {
                o7lVar4 = l7l.b;
            } else {
                o7lVar4 = o7lVar2;
            }
            mx8 mx8Var2 = zfx.a;
            jD = c09.d.d(wceVar);
            jD2 = s09.d.d(wceVar);
            o7l o7lVarB2 = u2j.B(e78.w(o7lVar4), new vxx(), wceVar, 0);
            if ((1 & 996) != 0) {
                j2 = ((vz4) ((nqw) ((t05) wceVar.n(u05.a)).d).getValue()).a;
            } else {
                j2 = jD;
            }
            if ((996 & 2) != 0) {
                jD = j2;
            }
            if ((996 & 8) != 0) {
                jF = ((t05) wceVar.n(u05.a)).f();
            } else {
                jF = jD2;
            }
            if ((996 & 16) != 0) {
                jD2 = ((t05) wceVar.n(u05.a)).c();
            }
            bx9 bx9Var3 = wa6.a;
            j3 = ((vz4) wceVar.n(bx9Var3)).a;
            int i7 = i4;
            bx9Var = u05.a;
            if (((t05) wceVar.n(bx9Var)).g()) {
                uq50.R(j3);
            } else {
                uq50.R(j3);
            }
            o7l o7lVar6 = o7lVar4;
            long jU4 = uq50.u(vz4.c(j2, 0.38f), ((t05) wceVar.n(bx9Var)).f());
            j4 = ((vz4) wceVar.n(bx9Var3)).a;
            if (((t05) wceVar.n(bx9Var)).g()) {
                uq50.R(j4);
            } else {
                uq50.R(j4);
            }
            long j9 = j2;
            long jU5 = uq50.u(vz4.c(jD, 0.38f), ((t05) wceVar.n(bx9Var)).f());
            j5 = ((vz4) wceVar.n(bx9Var3)).a;
            if (((t05) wceVar.n(bx9Var)).g()) {
                uq50.R(j5);
            } else {
                uq50.R(j5);
            }
            long j10 = jF;
            long jU6 = uq50.u(vz4.c(jF, 0.38f), ((t05) wceVar.n(bx9Var)).f());
            j6 = ((vz4) wceVar.n(bx9Var3)).a;
            if (((t05) wceVar.n(bx9Var)).g()) {
                uq50.R(j6);
            } else {
                uq50.R(j6);
            }
            wxx.a(z, function1, o7lVarB2, false, new hr8(j9, vz4.c(jD, 0.54f), j10, vz4.c(jD2, 0.38f), jU4, vz4.c(jU5, 0.54f), jU6, vz4.c(uq50.u(vz4.c(jD2, 0.38f), ((t05) wceVar.n(bx9Var)).f()), 0.38f)), wceVar, i7 & 126);
            o7lVar3 = o7lVar6;
        } else {
            wceVar.w0();
            o7lVar3 = o7lVar2;
        }
        f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new gk3((Object) this, z, function1, o7lVar3, i2, i3, (byte) 7);
        }
    }

    @Override // defpackage.aj6
    public ej6 k() {
        return new r5n();
    }

    /* JADX WARN: Code duplicated, block: B:83:0x0142  */
    /* JADX WARN: Code duplicated, block: B:98:0x017f  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v1, types: [rk5, wce] */
    /* JADX WARN: Type inference failed for: r22v0, types: [evg, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v9, types: [evg] */
    /* JADX WARN: Type inference failed for: r4v16, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v37 */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v7 */
    public void l(pm9 pm9Var, jm9 jm9Var, m8g m8gVar, boolean z, o7l o7lVar, rk5 rk5Var, int i2) {
        int i3;
        ?? r4;
        o7l o7lVar2;
        int i4;
        int i5;
        int i6;
        float f2;
        ?? r15 = (wce) rk5Var;
        r15.H0(-425446888);
        if ((i2 & 6) == 0) {
            i3 = (r15.h(pm9Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= (i2 & 64) == 0 ? r15.h(jm9Var) : r15.j(jm9Var) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= r15.f(m8gVar.ordinal()) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= r15.i(z) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i3 |= r15.h(o7lVar) ? 16384 : 8192;
        }
        if ((196608 & i2) == 0) {
            ?? r5 = this;
            i3 |= r15.h(r5) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
            r4 = r5;
        } else {
            r4 = this;
        }
        if (r15.t0(i3 & 1, (74899 & i3) != 74898)) {
            Object[] objArr = new Object[0];
            Object objO0 = r15.o0();
            Object obj = qk5.a;
            if (objO0 == obj) {
                objO0 = new ga9(HttpConstants.CR);
                r15.R0(objO0);
            }
            uhl uhlVar = (uhl) al6.M0(objArr, (Function0) objO0, r15, 48);
            im9 im9Var = im9.a;
            boolean zEquals = jm9Var.equals(im9Var);
            hm9 hm9Var = hm9.a;
            if (zEquals) {
                i4 = R.raw.denali_download_arrow_down;
            } else {
                if (!jm9Var.equals(hm9Var)) {
                    k530.a();
                    return;
                }
                i4 = R.raw.denali_download_arrow_down_inverse;
            }
            elj eljVarV = shj.V(i4, r15, 0);
            rkj rkjVarM = a930.m(eljVarV, false, null, 0, r15, 1022);
            if (jm9Var.equals(im9Var)) {
                i5 = R.raw.denali_spinner_loading;
            } else {
                if (!jm9Var.equals(hm9Var)) {
                    k530.a();
                    return;
                }
                i5 = R.raw.denali_spinner_loading_inverse;
            }
            elj eljVarV2 = shj.V(i5, r15, 0);
            rkj rkjVarM2 = a930.m(eljVarV2, false, null, Integer.MAX_VALUE, r15, 958);
            if (jm9Var.equals(im9Var)) {
                i6 = R.raw.denali_download_success;
            } else {
                if (!jm9Var.equals(hm9Var)) {
                    k530.a();
                    return;
                }
                i6 = R.raw.denali_download_success_inverse;
            }
            elj eljVarV3 = shj.V(i6, r15, 0);
            vn9 vn9Var = pm9Var.b;
            float f3 = 0.12931034f;
            if (vn9Var != null) {
                if (vn9Var instanceof rn9) {
                    f3 = 0.12931034f + (((rn9) vn9Var).a * 0.5258621f);
                    if (f3 >= 0.6551724f) {
                        f3 = 1.0f;
                    }
                } else if (vn9Var instanceof pn9) {
                    f3 = 1.0f;
                }
            }
            rkj rkjVarM3 = a930.m(eljVarV3, false, new clj(f3), 0, r15, 750);
            float fMo568getMeasurementD9Ej5fM = m8gVar.mo568getMeasurementD9Ej5fM() + 2.0f;
            boolean z2 = pm9Var.b instanceof pn9;
            if (z2) {
                vn9 vn9Var2 = pm9Var.a;
                f2 = 1.0f;
                if ((vn9Var2 instanceof un9) || (vn9Var2 instanceof pn9)) {
                    r15.F0(-37778031);
                    r4.p((i3 >> 3) & 65534, r15, jm9Var, m8gVar, o7lVar, z);
                    o7lVar2 = o7lVar;
                    r15.w(false);
                }
            } else {
                f2 = 1.0f;
            }
            if (z2 && ((Boolean) uhlVar.getValue()).booleanValue()) {
                r15.F0(-37778031);
                r4.p((i3 >> 3) & 65534, r15, jm9Var, m8gVar, o7lVar, z);
                o7lVar2 = o7lVar;
                r15.w(false);
            } else {
                o7lVar2 = o7lVar;
                if (((Number) rkjVarM.getValue()).floatValue() >= f2) {
                    r15.F0(-37553250);
                    uhlVar.setValue(Boolean.FALSE);
                    float fFloatValue = ((Number) rkjVarM2.getValue()).floatValue();
                    float fFloatValue2 = ((Number) rkjVarM3.getValue()).floatValue();
                    boolean zH = r15.h(uhlVar);
                    Object objO1 = r15.o0();
                    if (zH || objO1 == obj) {
                        objO1 = new ki7(uhlVar, (byte) 4);
                        r15.R0(objO1);
                    }
                    m(pm9Var, eljVarV2, fFloatValue, eljVarV3, fFloatValue2, (Function0) objO1, phw.n(o7lVar2, fMo568getMeasurementD9Ej5fM), r15, ((i3 << 6) & 29360128) | (i3 & 14));
                    r15.w(false);
                } else {
                    r15.F0(-37035705);
                    uhlVar.setValue(Boolean.FALSE);
                    o(eljVarV, ((Number) rkjVarM.getValue()).floatValue(), phw.n(o7lVar2, fMo568getMeasurementD9Ej5fM), r15, (i3 >> 6) & 7168);
                    r15.w(false);
                }
            }
        } else {
            o7lVar2 = o7lVar;
            r15.w0();
        }
        f6s f6sVarE = r15.E();
        if (f6sVarE != null) {
            f6sVarE.d = new vq((Object) this, (Object) pm9Var, (Object) jm9Var, (Object) m8gVar, z, o7lVar2, i2, (byte) 5);
        }
    }

    public void m(final pm9 pm9Var, final elj eljVar, final float f2, final elj eljVar2, final float f3, Function0 function0, final o7l o7lVar, rk5 rk5Var, final int i2) {
        int i3;
        elj eljVar3;
        final Function0 function1;
        wce wceVar;
        boolean z;
        yh6 yh6Var = ofj.h;
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(-1405046642);
        if ((i2 & 6) == 0) {
            i3 = (wceVar2.h(pm9Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= wceVar2.j(eljVar) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= wceVar2.e(f2) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            eljVar3 = eljVar2;
            i3 |= wceVar2.j(eljVar3) ? 2048 : 1024;
        } else {
            eljVar3 = eljVar2;
        }
        if ((i2 & 24576) == 0) {
            i3 |= wceVar2.e(f3) ? 16384 : 8192;
        }
        if ((196608 & i2) == 0) {
            function1 = function0;
            i3 |= wceVar2.j(function1) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
        } else {
            function1 = function0;
        }
        if ((1572864 & i2) == 0) {
            i3 |= wceVar2.h(o7lVar) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288;
        }
        if (wceVar2.t0(i3 & 1, (599187 & i3) != 599186)) {
            vn9 vn9Var = pm9Var.b;
            if (vn9Var == null) {
                wceVar = wceVar2;
                z = false;
            } else {
                boolean z2 = vn9Var instanceof sn9;
                pk5 pk5Var = qk5.a;
                if (z2) {
                    wceVar2.F0(1007207286);
                    boolean z3 = (i3 & 896) == 256;
                    Object objO0 = wceVar2.o0();
                    if (z3 || objO0 == pk5Var) {
                        objO0 = new fm9(f2, (byte) 0);
                        wceVar2.R0(objO0);
                    }
                    e78.c(eljVar, (Function0) objO0, o7lVar, false, false, false, false, null, false, null, null, yh6Var, false, false, null, null, false, wceVar2, ((i3 >> 3) & 14) | ((i3 >> 12) & 896), 48, 129016);
                    wceVar = wceVar2;
                    wceVar.w(false);
                } else {
                    wceVar = wceVar2;
                    z = false;
                    if ((vn9Var instanceof rn9) || (vn9Var instanceof pn9)) {
                        wceVar.F0(1007592833);
                        boolean z4 = (57344 & i3) == 16384;
                        Object objO1 = wceVar.o0();
                        if (z4 || objO1 == pk5Var) {
                            objO1 = new fm9(f3, (byte) 0);
                            wceVar.R0(objO1);
                        }
                        e78.c(eljVar3, (Function0) objO1, o7lVar, false, false, false, false, null, false, null, null, yh6Var, false, false, null, null, false, wceVar, ((i3 >> 9) & 14) | ((i3 >> 12) & 896), 48, 129016);
                        if (f3 >= 1.0f) {
                            function1.invoke();
                        }
                        wceVar.w(false);
                    }
                }
            }
            wceVar.F0(1007971250);
            wceVar.w(z);
        } else {
            wceVar = wceVar2;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new Function2() { // from class: gm9
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    this.b.m(pm9Var, eljVar, f2, eljVar2, f3, function1, o7lVar, (rk5) obj, p45.i0(i2 | 1));
                    return Unit.a;
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:47:0x007b  */
    /* JADX WARN: Code duplicated, block: B:49:0x0081  */
    /* JADX WARN: Code duplicated, block: B:50:0x0084  */
    /* JADX WARN: Code duplicated, block: B:54:0x0091  */
    /* JADX WARN: Code duplicated, block: B:55:0x0093  */
    /* JADX WARN: Code duplicated, block: B:58:0x009c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:59:0x009e  */
    /* JADX WARN: Code duplicated, block: B:60:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:62:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:64:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:67:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:72:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:81:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:84:0x0127  */
    /* JADX WARN: Code duplicated, block: B:85:0x013d  */
    /* JADX WARN: Code duplicated, block: B:88:0x0146  */
    /* JADX WARN: Code duplicated, block: B:91:0x0151  */
    /* JADX WARN: Code duplicated, block: B:93:? A[RETURN, SYNTHETIC] */
    public void n(pm9 pm9Var, jm9 jm9Var, m8g m8gVar, o7l o7lVar, Boolean bool, rk5 rk5Var, int i2, int i3) {
        int i4;
        Boolean bool2;
        boolean z;
        wce wceVar;
        Boolean bool3;
        f6s f6sVarE;
        boolean zBooleanValue;
        boolean z2;
        vn9 vn9Var;
        int i5;
        o7l o7lVar2 = o7lVar;
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(732386352);
        if ((i2 & 6) == 0) {
            i4 = (wceVar2.h(pm9Var) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= (i2 & 64) == 0 ? wceVar2.h(jm9Var) : wceVar2.j(jm9Var) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i4 |= wceVar2.f(m8gVar.ordinal()) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i4 |= wceVar2.h(o7lVar2) ? 2048 : 1024;
        }
        int i6 = i3 & 16;
        if (i6 == 0) {
            if ((i2 & 24576) == 0) {
                bool2 = bool;
                i4 |= wceVar2.h(bool2) ? 16384 : 8192;
            }
            if ((196608 & i2) == 0) {
                if (wceVar2.h(this)) {
                    i5 = 131072;
                } else {
                    i5 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
                }
                i4 |= i5;
            }
            if ((74899 & i4) != 74898) {
                z = true;
            } else {
                z = false;
            }
            if (wceVar2.t0(i4 & 1, z)) {
                if (i6 != 0) {
                    bool3 = null;
                } else {
                    bool3 = bool2;
                }
                if (bool3 == null) {
                    wceVar2.F0(-551342590);
                    zBooleanValue = ((lxm) wceVar2.n(rwm.a)).b();
                    wceVar2.w(false);
                } else {
                    wceVar2.F0(-551344078);
                    wceVar2.w(false);
                    zBooleanValue = bool3.booleanValue();
                }
                z2 = zBooleanValue;
                vn9Var = pm9Var.b;
                if (vn9Var != null) {
                    wceVar = wceVar2;
                } else if (!(vn9Var instanceof tn9) || (vn9Var instanceof un9)) {
                    wceVar2.F0(-551336836);
                    A(58366 & (i4 >> 3), wceVar2, jm9Var, m8gVar, o7lVar2, z2);
                    wceVar2.w(false);
                    o7lVar2 = o7lVar;
                    wceVar = wceVar2;
                } else if (!(vn9Var instanceof rn9) || (vn9Var instanceof sn9) || (vn9Var instanceof pn9)) {
                    wceVar2.F0(-551325954);
                    o7lVar2 = o7lVar;
                    wceVar = wceVar2;
                    l(pm9Var, jm9Var, m8gVar, z2, o7lVar2, wceVar, (i4 & 1022) | ((i4 << 3) & 57344) | (i4 & 458752));
                    wceVar.w(false);
                } else {
                    o7lVar2 = o7lVar;
                    wceVar = wceVar2;
                    if (vn9Var instanceof qn9) {
                        wceVar.F0(-551317978);
                        q(m8gVar, o7lVar2, wceVar, ((i4 >> 9) & 896) | ((i4 >> 6) & 126));
                        wceVar.w(false);
                    }
                }
                throw yjx.p(wceVar, -551340877, false);
            }
            wceVar = wceVar2;
            wceVar.w0();
            bool3 = bool2;
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new zr(this, pm9Var, jm9Var, m8gVar, o7lVar2, bool3, i2, i3, (byte) 4);
            }
        }
        i4 |= 24576;
        bool2 = bool;
        if ((196608 & i2) == 0) {
            if (wceVar2.h(this)) {
                i5 = 131072;
            } else {
                i5 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
            }
            i4 |= i5;
        }
        if ((74899 & i4) != 74898) {
            z = true;
        } else {
            z = false;
        }
        if (wceVar2.t0(i4 & 1, z)) {
            if (i6 != 0) {
                bool3 = null;
            } else {
                bool3 = bool2;
            }
            if (bool3 == null) {
                wceVar2.F0(-551342590);
                zBooleanValue = ((lxm) wceVar2.n(rwm.a)).b();
                wceVar2.w(false);
            } else {
                wceVar2.F0(-551344078);
                wceVar2.w(false);
                zBooleanValue = bool3.booleanValue();
            }
            z2 = zBooleanValue;
            vn9Var = pm9Var.b;
            if (vn9Var != null) {
                wceVar = wceVar2;
            } else if (!(vn9Var instanceof tn9)) {
                wceVar2.F0(-551336836);
                A(58366 & (i4 >> 3), wceVar2, jm9Var, m8gVar, o7lVar2, z2);
                wceVar2.w(false);
                o7lVar2 = o7lVar;
                wceVar = wceVar2;
            } else if (!(vn9Var instanceof rn9)) {
                wceVar2.F0(-551325954);
                o7lVar2 = o7lVar;
                wceVar = wceVar2;
                l(pm9Var, jm9Var, m8gVar, z2, o7lVar2, wceVar, (i4 & 1022) | ((i4 << 3) & 57344) | (i4 & 458752));
                wceVar.w(false);
            } else {
                o7lVar2 = o7lVar;
                wceVar = wceVar2;
                if (vn9Var instanceof qn9) {
                    wceVar.F0(-551317978);
                    q(m8gVar, o7lVar2, wceVar, ((i4 >> 9) & 896) | ((i4 >> 6) & 126));
                    wceVar.w(false);
                }
            }
            throw yjx.p(wceVar, -551340877, false);
        }
        wceVar = wceVar2;
        wceVar.w0();
        bool3 = bool2;
        f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new zr(this, pm9Var, jm9Var, m8gVar, o7lVar2, bool3, i2, i3, (byte) 4);
        }
    }

    public void o(elj eljVar, float f2, o7l o7lVar, rk5 rk5Var, int i2) {
        int i3;
        o7l o7lVar2;
        wce wceVar;
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(-1369283628);
        if ((i2 & 6) == 0) {
            i3 = (wceVar2.j(eljVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= wceVar2.e(f2) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            o7lVar2 = o7lVar;
            i3 |= wceVar2.h(o7lVar2) ? 256 : 128;
        } else {
            o7lVar2 = o7lVar;
        }
        if (wceVar2.t0(i3 & 1, (i3 & 147) != 146)) {
            yh6 yh6Var = ofj.h;
            boolean z = (i3 & SyslogConstants.LOG_ALERT) == 32;
            Object objO0 = wceVar2.o0();
            if (z || objO0 == qk5.a) {
                objO0 = new fm9(f2, (byte) 0);
                wceVar2.R0(objO0);
            }
            wceVar = wceVar2;
            e78.c(eljVar, (Function0) objO0, o7lVar2, false, false, false, false, null, false, null, null, yh6Var, false, false, null, null, false, wceVar, i3 & 910, 48, 129016);
        } else {
            wceVar = wceVar2;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ov1((Object) this, (Object) eljVar, f2, (Object) o7lVar, i2, (byte) 2);
        }
    }

    public void p(int i2, rk5 rk5Var, jm9 jm9Var, m8g m8gVar, o7l o7lVar, boolean z) {
        int i3;
        m8g m8gVar2;
        ufx ufxVar;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-719274278);
        if ((i2 & 6) == 0) {
            i3 = ((i2 & 8) == 0 ? wceVar.h(jm9Var) : wceVar.j(jm9Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= wceVar.f(m8gVar.ordinal()) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= wceVar.i(z) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= wceVar.h(o7lVar) ? 2048 : 1024;
        }
        if (wceVar.t0(i3 & 1, (i3 & 1171) != 1170)) {
            ofj ofjVar = ofj.p;
            zfx.a.getClass();
            mx8 mx8Var = mx8.a;
            dx8 dx8Var = dx8.r;
            if (!z) {
                ufxVar = c29.d;
            } else if (jm9Var instanceof im9) {
                ufxVar = l29.d;
            } else {
                if (!(jm9Var instanceof hm9)) {
                    k530.a();
                    return;
                }
                ufxVar = m29.d;
            }
            m8gVar2 = m8gVar;
            ofjVar.h(dx8Var, "", o7lVar, m8gVar2, ufxVar, wceVar, ((i3 >> 3) & 896) | 48 | ((i3 << 6) & 7168), 0);
        } else {
            m8gVar2 = m8gVar;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new em9(this, jm9Var, m8gVar2, z, o7lVar, i2);
        }
    }

    public void q(m8g m8gVar, o7l o7lVar, rk5 rk5Var, int i2) {
        int i3;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1068371798);
        if ((i2 & 6) == 0) {
            i3 = i2 | (wceVar.f(m8gVar.ordinal()) ? 4 : 2);
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= wceVar.h(o7lVar) ? 32 : 16;
        }
        if (wceVar.t0(i3 & 1, (i3 & 19) != 18)) {
            int i4 = i3;
            ofj ofjVar = ofj.p;
            zfx.a.getClass();
            mx8 mx8Var = mx8.a;
            ofjVar.o(bx8.I, "", o7lVar, m8gVar, l29.d, wceVar, ((i4 << 3) & 896) | 48 | ((i4 << 9) & 7168), 0);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new fe((Object) this, (Object) m8gVar, (Object) o7lVar, i2, (byte) 29);
        }
    }

    public void r(final apy apyVar, final Function0 function0, final String str, final String str2, final String str3, final String str4, o7l o7lVar, x8g x8gVar, final cpy cpyVar, cpy cpyVar2, final cpy cpyVar3, y3e y3eVar, y3e y3eVar2, y3e y3eVar3, y3e y3eVar4, rk5 rk5Var, final int i2, final int i3, final int i4) {
        cpy cpyVar4;
        int i5;
        Function0 function1;
        String str5;
        o7l o7lVar2;
        x8g x8gVar2;
        final cpy cpyVar5;
        final y3e y3eVar5;
        final y3e y3eVar6;
        final y3e y3eVar7;
        final o7l o7lVar3;
        final x8g x8gVar3;
        final y3e y3eVar8;
        int i6;
        o7l o7lVar4;
        function0.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(379018347);
        if ((i2 & 6) == 0) {
            cpyVar4 = apyVar;
            i5 = (wceVar.h(cpyVar4) ? 4 : 2) | i2;
        } else {
            cpyVar4 = apyVar;
            i5 = i2;
        }
        if ((i2 & 48) == 0) {
            function1 = function0;
            i5 |= wceVar.j(function1) ? 32 : 16;
        } else {
            function1 = function0;
        }
        if ((i2 & 384) == 0) {
            i5 |= wceVar.h(str) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            str5 = str2;
            i5 |= wceVar.h(str5) ? 2048 : 1024;
        } else {
            str5 = str2;
        }
        if ((i2 & 24576) == 0) {
            i5 |= wceVar.h(str3) ? 16384 : 8192;
        }
        if ((196608 & i2) == 0) {
            i5 |= wceVar.h(str4) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
        }
        int i7 = i4 & 64;
        if (i7 != 0) {
            i5 |= 1572864;
            o7lVar2 = o7lVar;
        } else {
            o7lVar2 = o7lVar;
            if ((i2 & 1572864) == 0) {
                i5 |= wceVar.h(o7lVar2) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288;
            }
        }
        int i8 = i4 & 128;
        if (i8 != 0) {
            i5 |= 12582912;
            x8gVar2 = x8gVar;
        } else {
            x8gVar2 = x8gVar;
            if ((i2 & 12582912) == 0) {
                i5 |= wceVar.h(x8gVar2) ? 8388608 : 4194304;
            }
        }
        if ((i2 & 100663296) == 0) {
            i5 |= wceVar.h(cpyVar) ? 67108864 : 33554432;
        }
        int i9 = i4 & 512;
        int i10 = 805306368;
        if (i9 != 0) {
            i5 |= i10;
        } else if ((i2 & 805306368) == 0) {
            i10 = wceVar.h(cpyVar2) ? 536870912 : 268435456;
            i5 |= i10;
        }
        int i11 = i3 | (wceVar.h(cpyVar3) ? 4 : 2) | 224688;
        if ((i3 & 1572864) == 0) {
            i11 |= wceVar.h(this) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288;
        }
        int i12 = i11;
        if (wceVar.t0(i5 & 1, ((i5 & 306783379) == 306783378 && (i12 & 599187) == 599186) ? false : true)) {
            if (i7 != 0) {
                int i13 = i5;
                o7lVar4 = l7l.b;
                i6 = i13;
            } else {
                i6 = i5;
                o7lVar4 = o7lVar2;
            }
            x8g x8gVar4 = i8 != 0 ? null : x8gVar2;
            cpy cpyVar6 = i9 != 0 ? null : cpyVar2;
            y3e y3eVar9 = z0v.j;
            y3e y3eVar10 = z0v.k;
            y3e y3eVar11 = z0v.l;
            y3e y3eVar12 = z0v.m;
            int i14 = (i6 & 126) | ((i6 >> 12) & 896);
            int i15 = i6 >> 15;
            y(cpyVar4, function1, o7lVar4, cpyVar, cpyVar6, false, y3eVar9, y3eVar10, y3eVar11, y3eVar12, szr.K(-1831507480, wceVar, new dl4(str, str5, str3, str4, x8gVar4, cpyVar3)), wceVar, (i15 & 57344) | i14 | (i15 & 7168) | 920322048, ((i12 >> 15) & SyslogConstants.LOG_ALERT) | 6);
            o7lVar3 = o7lVar4;
            y3eVar5 = y3eVar9;
            y3eVar6 = y3eVar11;
            y3eVar7 = y3eVar12;
            x8gVar3 = x8gVar4;
            cpyVar5 = cpyVar6;
            y3eVar8 = y3eVar10;
        } else {
            wceVar.w0();
            cpyVar5 = cpyVar2;
            y3eVar5 = y3eVar;
            y3eVar6 = y3eVar3;
            y3eVar7 = y3eVar4;
            o7lVar3 = o7lVar2;
            x8gVar3 = x8gVar2;
            y3eVar8 = y3eVar2;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new Function2() { // from class: boi
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iI0 = p45.i0(i2 | 1);
                    int iI1 = p45.i0(i3);
                    this.b.r(apyVar, function0, str, str2, str3, str4, o7lVar3, x8gVar3, cpyVar, cpyVar5, cpyVar3, y3eVar5, y3eVar8, y3eVar6, y3eVar7, (rk5) obj, iI0, iI1, i4);
                    return Unit.a;
                }
            };
        }
    }

    @Override // defpackage.aj6
    public qi6 root() {
        return q5n.a;
    }

    public void s(pm9 pm9Var, Function0 function0, m8g m8gVar, o7l o7lVar, rk5 rk5Var, int i2) {
        Function0 function1;
        o7l o7lVar2;
        function0.getClass();
        m8gVar.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1936936591);
        int i3 = i2 | (wceVar.h(pm9Var) ? 4 : 2) | 3072;
        if (wceVar.t0(i3 & 1, (i3 & 9363) != 9362)) {
            l7l l7lVar = l7l.b;
            function1 = function0;
            n(pm9Var, hm9.a, m8gVar, yg8.p(l7lVar, function1, wceVar), null, wceVar, (i3 & 14) | 197040, 16);
            o7lVar2 = l7lVar;
        } else {
            function1 = function0;
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new mb(this, pm9Var, function1, m8gVar, o7lVar2, i2, (byte) 9);
        }
    }

    public void t(x8g x8gVar, o7l o7lVar, rk5 rk5Var, int i2) {
        int i3;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-620604828);
        if ((i2 & 6) == 0) {
            i3 = (wceVar.h(x8gVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= wceVar.h(o7lVar) ? 32 : 16;
        }
        if (wceVar.t0(i3 & 1, (i3 & 19) != 18)) {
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
            if (x8gVar == null) {
                wceVar.F0(-553868264);
                wceVar.w(false);
            } else {
                wceVar.F0(-553868263);
                int i4 = i3;
                ofj ofjVar = ofj.p;
                m8g m8gVar = m8g.Small;
                mx8 mx8Var = zfx.a;
                ofjVar.o(x8gVar, null, null, m8gVar, l29.d, wceVar, (i4 & 14) | 3120, 4);
                wceVar.w(false);
            }
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new x0a((Object) this, (Object) x8gVar, (Object) o7lVar, i2, (byte) 25);
        }
    }

    public void u(String str, String str2, String str3, String str4, x8g x8gVar, cpy cpyVar, rk5 rk5Var, int i2) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-431930377);
        int i3 = i2 | (wceVar.h(str) ? 4 : 2) | (wceVar.h(str2) ? 32 : 16) | (wceVar.h(str3) ? 256 : 128) | (wceVar.h(str4) ? 2048 : 1024) | (wceVar.h(x8gVar) ? 16384 : 8192) | (wceVar.h(cpyVar) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM);
        if (wceVar.t0(i3 & 1, (599187 & i3) != 599186)) {
            l7l l7lVar = l7l.b;
            o7l o7lVarD = phw.d(l7lVar, 1.0f);
            zfx.b.getClass();
            o7l o7lVarI = hzg.i(o7lVarD, pwt.b(y29.l));
            x05 x05VarA = v05.a(new j42(2.0f, true, new b31((byte) 25)), jy9.o, wceVar, 0);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarI);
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
            o7l o7lVarE = phw.e(l7lVar, 1.0f);
            if (1.0f <= 0.0d) {
                emg.a("invalid weight; must be greater than zero");
            }
            o7l o7lVarD2 = o7lVarE.d(new uvh(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true));
            j42 j42Var = new j42(2.0f, true, new b31((byte) 25));
            ja3 ja3Var = jy9.l;
            idu iduVarA = hdu.a(j42Var, ja3Var, wceVar, 6);
            int iHashCode2 = Long.hashCode(wceVar.T);
            q2q q2qVarP2 = wceVar.p();
            o7l o7lVarF2 = e78.F(wceVar, o7lVarD2);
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
            int i4 = i3 >> 3;
            int i5 = i4 & 7168;
            int i6 = i4 & 57344;
            int i7 = ((i3 << 3) & SyslogConstants.LOG_ALERT) | 196998 | i5 | i6;
            evg evgVar = m;
            evgVar.w(str, x8gVar, cpyVar, wceVar, i7);
            evgVar.w(str2, x8gVar, cpyVar, wceVar, 196998 | (i3 & SyslogConstants.LOG_ALERT) | i5 | i6);
            wceVar.w(true);
            o7l o7lVarE2 = phw.e(l7lVar, 1.0f);
            if (1.0f <= 0.0d) {
                emg.a("invalid weight; must be greater than zero");
            }
            o7l o7lVarD3 = o7lVarE2.d(new uvh(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true));
            idu iduVarA2 = hdu.a(new j42(2.0f, true, new b31((byte) 25)), ja3Var, wceVar, 6);
            int iHashCode3 = Long.hashCode(wceVar.T);
            q2q q2qVarP3 = wceVar.p();
            o7l o7lVarF3 = e78.F(wceVar, o7lVarD3);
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
            evgVar.w(str3, x8gVar, cpyVar, wceVar, 196998 | (i4 & SyslogConstants.LOG_ALERT) | i5 | i6);
            evgVar.w(str4, x8gVar, cpyVar, wceVar, 196998 | ((i3 >> 6) & SyslogConstants.LOG_ALERT) | i5 | i6);
            wceVar.w(true);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new yf(this, str, str2, str3, str4, x8gVar, cpyVar, i2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:44:0x0078  */
    /* JADX WARN: Code duplicated, block: B:46:0x007e  */
    /* JADX WARN: Code duplicated, block: B:47:0x0081  */
    /* JADX WARN: Code duplicated, block: B:51:0x008f  */
    /* JADX WARN: Code duplicated, block: B:52:0x0091  */
    /* JADX WARN: Code duplicated, block: B:55:0x009a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:56:0x009c  */
    /* JADX WARN: Code duplicated, block: B:57:0x009f  */
    /* JADX WARN: Code duplicated, block: B:60:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:90:0x0195  */
    /* JADX WARN: Code duplicated, block: B:93:0x01a8  */
    /* JADX WARN: Code duplicated, block: B:96:0x01b3  */
    /* JADX WARN: Code duplicated, block: B:97:0x01c8 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Code duplicated, block: B:98:? A[RETURN, SYNTHETIC] */
    public void v(final String str, final String str2, final x8g x8gVar, final cpy cpyVar, boolean z, rk5 rk5Var, final int i2, final int i3) {
        int i4;
        boolean z2;
        boolean z3;
        wce wceVar;
        final boolean z4;
        f6s f6sVarE;
        Function2 function2;
        boolean z5;
        o7l o7lVarI;
        o7l o7lVarD;
        String strC;
        int i5;
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(-1934261677);
        byte b2 = 4;
        if ((i2 & 6) == 0) {
            i4 = (wceVar2.h(str) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= wceVar2.h(str2) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i4 |= wceVar2.h(x8gVar) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i4 |= wceVar2.h(cpyVar) ? 2048 : 1024;
        }
        int i6 = i3 & 16;
        if (i6 == 0) {
            if ((i2 & 24576) == 0) {
                z2 = z;
                i4 |= wceVar2.i(z2) ? 16384 : 8192;
            }
            if ((196608 & i2) == 0) {
                if (wceVar2.h(this)) {
                    i5 = 131072;
                } else {
                    i5 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
                }
                i4 |= i5;
            }
            if ((74899 & i4) != 74898) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (wceVar2.t0(i4 & 1, z3)) {
                if (i6 != 0) {
                    z5 = true;
                } else {
                    z5 = z2;
                }
                o7lVarI = l7l.b;
                if (z5) {
                    zfx.b.getClass();
                    o7lVarI = hzg.i(o7lVarI, pwt.b(y29.l));
                }
                mx8 mx8Var = zfx.a;
                o7lVarD = phw.d(yg8.n(o7lVarI, ry8.d.d(wceVar2), bb20.k), 1.0f);
                if ((str != null || StringsKt.T(str)) && (str2 == null || StringsKt.T(str2))) {
                    wceVar2.F0(1987252126);
                    t(x8gVar, o7lVarD, wceVar2, ((i4 >> 9) & 896) | ((i4 >> 6) & 14));
                    wceVar2.w(false);
                    f6sVarE = wceVar2.E();
                    if (f6sVarE == null) {
                        return;
                    }
                    final byte b3 = 1;
                    final boolean z6 = z5;
                    function2 = new Function2(this) { // from class: zni
                        public final /* synthetic */ evg c;

                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            this.c = this;
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            byte b4 = b3;
                            int i7 = i2;
                            switch (b4) {
                                case 0:
                                    ((Integer) obj2).getClass();
                                    this.c.v(str, str2, x8gVar, cpyVar, z6, (rk5) obj, p45.i0(i7 | 1), i3);
                                    break;
                                default:
                                    ((Integer) obj2).getClass();
                                    this.c.v(str, str2, x8gVar, cpyVar, z6, (rk5) obj, p45.i0(i7 | 1), i3);
                                    break;
                            }
                            return Unit.a;
                        }
                    };
                } else {
                    wceVar2.F0(1987422223);
                    wceVar2.w(false);
                    boolean z7 = ((i4 & 14) == 4) | ((i4 & SyslogConstants.LOG_ALERT) == 32);
                    Object objO0 = wceVar2.o0();
                    if (z7 || objO0 == qk5.a) {
                        objO0 = androidx.compose.runtime.b.d(str, vlf.t);
                        wceVar2.R0(objO0);
                    }
                    uhl uhlVar = (uhl) objO0;
                    String str3 = (String) uhlVar.getValue();
                    if (cpyVar == null) {
                        wceVar2.F0(1987665789);
                        wceVar2.w(false);
                        strC = null;
                    } else {
                        wceVar2.F0(895402244);
                        strC = cpyVar.c(wceVar2, (i4 >> 9) & 14);
                        wceVar2.w(false);
                    }
                    thj.s(str3, strC, o7lVarD, szr.K(-618605990, wceVar2, new mw2(o7lVarD, (byte) 3)), szr.K(485472692, wceVar2, new mw2(o7lVarD, b2)), szr.K(-975282416, wceVar2, new fv1((Object) str2, (Object) x8gVar, (Object) o7lVarD, (Object) uhlVar, (byte) 10)), null, null, null, ofj.g, wceVar2, 1794048, 48, 128904);
                    wceVar = wceVar2;
                    z4 = z5;
                }
                f6sVarE.d = function2;
            }
            wceVar = wceVar2;
            wceVar.w0();
            z4 = z2;
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                final byte b4 = 0;
                function2 = new Function2(this) { // from class: zni
                    public final /* synthetic */ evg c;

                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        this.c = this;
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        byte b5 = b4;
                        int i7 = i2;
                        switch (b5) {
                            case 0:
                                ((Integer) obj2).getClass();
                                this.c.v(str, str2, x8gVar, cpyVar, z4, (rk5) obj, p45.i0(i7 | 1), i3);
                                break;
                            default:
                                ((Integer) obj2).getClass();
                                this.c.v(str, str2, x8gVar, cpyVar, z4, (rk5) obj, p45.i0(i7 | 1), i3);
                                break;
                        }
                        return Unit.a;
                    }
                };
                f6sVarE.d = function2;
            }
        }
        i4 |= 24576;
        z2 = z;
        if ((196608 & i2) == 0) {
            if (wceVar2.h(this)) {
                i5 = 131072;
            } else {
                i5 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
            }
            i4 |= i5;
        }
        if ((74899 & i4) != 74898) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (wceVar2.t0(i4 & 1, z3)) {
            if (i6 != 0) {
                z5 = true;
            } else {
                z5 = z2;
            }
            o7lVarI = l7l.b;
            if (z5) {
                zfx.b.getClass();
                o7lVarI = hzg.i(o7lVarI, pwt.b(y29.l));
            }
            mx8 mx8Var2 = zfx.a;
            o7lVarD = phw.d(yg8.n(o7lVarI, ry8.d.d(wceVar2), bb20.k), 1.0f);
            if (str != null) {
                wceVar2.F0(1987252126);
                t(x8gVar, o7lVarD, wceVar2, ((i4 >> 9) & 896) | ((i4 >> 6) & 14));
                wceVar2.w(false);
                f6sVarE = wceVar2.E();
                if (f6sVarE == null) {
                    return;
                }
                final byte b5 = 1;
                final boolean z8 = z5;
                function2 = new Function2(this) { // from class: zni
                    public final /* synthetic */ evg c;

                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        this.c = this;
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        byte b6 = b5;
                        int i7 = i2;
                        switch (b6) {
                            case 0:
                                ((Integer) obj2).getClass();
                                this.c.v(str, str2, x8gVar, cpyVar, z8, (rk5) obj, p45.i0(i7 | 1), i3);
                                break;
                            default:
                                ((Integer) obj2).getClass();
                                this.c.v(str, str2, x8gVar, cpyVar, z8, (rk5) obj, p45.i0(i7 | 1), i3);
                                break;
                        }
                        return Unit.a;
                    }
                };
            } else {
                wceVar2.F0(1987252126);
                t(x8gVar, o7lVarD, wceVar2, ((i4 >> 9) & 896) | ((i4 >> 6) & 14));
                wceVar2.w(false);
                f6sVarE = wceVar2.E();
                if (f6sVarE == null) {
                    return;
                }
                final byte b6 = 1;
                final boolean z9 = z5;
                function2 = new Function2(this) { // from class: zni
                    public final /* synthetic */ evg c;

                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        this.c = this;
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        byte b7 = b6;
                        int i7 = i2;
                        switch (b7) {
                            case 0:
                                ((Integer) obj2).getClass();
                                this.c.v(str, str2, x8gVar, cpyVar, z9, (rk5) obj, p45.i0(i7 | 1), i3);
                                break;
                            default:
                                ((Integer) obj2).getClass();
                                this.c.v(str, str2, x8gVar, cpyVar, z9, (rk5) obj, p45.i0(i7 | 1), i3);
                                break;
                        }
                        return Unit.a;
                    }
                };
            }
            f6sVarE.d = function2;
        }
        wceVar = wceVar2;
        wceVar.w0();
        z4 = z2;
        f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            final byte b7 = 0;
            function2 = new Function2(this) { // from class: zni
                public final /* synthetic */ evg c;

                /* JADX WARN: Multi-variable type inference failed */
                {
                    this.c = this;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    byte b8 = b7;
                    int i7 = i2;
                    switch (b8) {
                        case 0:
                            ((Integer) obj2).getClass();
                            this.c.v(str, str2, x8gVar, cpyVar, z4, (rk5) obj, p45.i0(i7 | 1), i3);
                            break;
                        default:
                            ((Integer) obj2).getClass();
                            this.c.v(str, str2, x8gVar, cpyVar, z4, (rk5) obj, p45.i0(i7 | 1), i3);
                            break;
                    }
                    return Unit.a;
                }
            };
            f6sVarE.d = function2;
        }
    }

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
    public void w(String str, x8g x8gVar, cpy cpyVar, rk5 rk5Var, int i2) {
        int i3;
        String str2;
        x8g x8gVar2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1560136157);
        int i4 = i2 & 6;
        kdu kduVar = kdu.a;
        if (i4 == 0) {
            i3 = (wceVar.h(kduVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            str2 = str;
            i3 |= wceVar.h(str2) ? 32 : 16;
        } else {
            str2 = str;
        }
        if ((i2 & 384) == 0) {
            i3 |= wceVar.h(null) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            x8gVar2 = x8gVar;
            i3 |= wceVar.h(x8gVar2) ? 2048 : 1024;
        } else {
            x8gVar2 = x8gVar;
        }
        if ((i2 & 24576) == 0) {
            i3 |= wceVar.h(cpyVar) ? 16384 : 8192;
        }
        if (wceVar.t0(i3 & 1, (i3 & 9363) != 9362)) {
            o7l o7lVarA = kduVar.a(1.0f, phw.d(l7l.b, 1.0f), true);
            mok mokVarC = rj3.c(jy9.c, false);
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
            h7z.f(wceVar, mokVarC, ik5.g);
            h7z.f(wceVar, q2qVarP, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF, ik5.d);
            int i5 = i3 >> 3;
            m.v(str2, null, x8gVar2, cpyVar, false, wceVar, (i5 & 14) | 221184 | (i5 & SyslogConstants.LOG_ALERT) | (i5 & 896) | (i5 & 7168), 0);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new omg((Object) this, (Object) str, (Object) x8gVar, (Object) cpyVar, i2, (byte) 8);
        }
    }

    public void x(o7l o7lVar, rk5 rk5Var, int i2) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1380454687);
        int i3 = (wceVar.h(o7lVar) ? 4 : 2) | i2;
        if (wceVar.t0(i3 & 1, (i3 & 3) != 2)) {
            bx9 bx9Var = biw.a;
            vlf.c.s(false, szr.K(-1340384428, wceVar, new zrd(o7lVar, (byte) 16)), wceVar, 48, 1);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new voh(this, o7lVar, i2, (byte) 9);
        }
    }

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
    public void y(cpy cpyVar, Function0 function0, o7l o7lVar, cpy cpyVar2, cpy cpyVar3, boolean z, y3e y3eVar, y3e y3eVar2, y3e y3eVar3, y3e y3eVar4, gh5 gh5Var, rk5 rk5Var, int i2, int i3) {
        int i4;
        int i5;
        wce wceVar;
        boolean z2;
        l7l l7lVar;
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(952872633);
        if ((i2 & 6) == 0) {
            i4 = (wceVar2.h(cpyVar) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= wceVar2.j(function0) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i4 |= wceVar2.h(o7lVar) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i4 |= wceVar2.h(cpyVar2) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i4 |= wceVar2.h(cpyVar3) ? 16384 : 8192;
        }
        if ((196608 & i2) == 0) {
            i4 |= wceVar2.i(z) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
        }
        if ((1572864 & i2) == 0) {
            i4 |= wceVar2.j(y3eVar) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288;
        }
        if ((12582912 & i2) == 0) {
            i4 |= wceVar2.j(y3eVar2) ? 8388608 : 4194304;
        }
        if ((100663296 & i2) == 0) {
            i4 |= wceVar2.j(y3eVar3) ? 67108864 : 33554432;
        }
        if ((805306368 & i2) == 0) {
            i4 |= wceVar2.j(y3eVar4) ? 536870912 : 268435456;
        }
        if ((i3 & 6) == 0) {
            i5 = i3 | (wceVar2.j(gh5Var) ? 4 : 2);
        } else {
            i5 = i3;
        }
        int i6 = i5;
        if (wceVar2.t0(i4 & 1, ((i4 & 306783379) == 306783378 && (i6 & 3) == 2) ? false : true)) {
            Object objO0 = wceVar2.o0();
            pk5 pk5Var = qk5.a;
            if (objO0 == pk5Var) {
                objO0 = u.d(wceVar2);
            }
            lgl lglVar = (lgl) objO0;
            o7l o7lVarE = phw.e(o7lVar, 1.0f);
            ka3 ka3Var = jy9.c;
            mok mokVarC = rj3.c(ka3Var, false);
            int iHashCode = Long.hashCode(wceVar2.T);
            q2q q2qVarP = wceVar2.p();
            o7l o7lVarF = e78.F(wceVar2, o7lVarE);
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
            wa1 wa1Var4 = ik5.d;
            h7z.f(wceVar2, o7lVarF, wa1Var4);
            l7l l7lVar2 = l7l.b;
            int i7 = i4;
            o7l o7lVarE2 = phw.e(l7lVar2, 1.0f);
            zfx.b.getClass();
            float f2 = y29.l;
            o7l o7lVarB = b.b(yg8.n(hzg.i(o7lVarE2, pwt.d(f2, f2, 0.0f, 0.0f, 12)), py8.d.d(wceVar2), bb20.k), lglVar, null, false, null, null, function0, 28);
            x05 x05VarA = v05.a(al6.d, jy9.o, wceVar2, 0);
            int iHashCode2 = Long.hashCode(wceVar2.T);
            q2q q2qVarP2 = wceVar2.p();
            o7l o7lVarF2 = e78.F(wceVar2, o7lVarB);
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
            o7l o7lVarN = jq6.n(1.0f, phw.e(l7lVar2, 1.0f), false);
            mok mokVarC2 = rj3.c(ka3Var, false);
            int iHashCode3 = Long.hashCode(wceVar2.T);
            q2q q2qVarP3 = wceVar2.p();
            o7l o7lVarF3 = e78.F(wceVar2, o7lVarN);
            wceVar2.J0();
            if (wceVar2.S) {
                wceVar2.o(vuhVar);
            } else {
                wceVar2.U0();
            }
            h7z.f(wceVar2, mokVarC2, wa1Var);
            h7z.f(wceVar2, q2qVarP3, wa1Var2);
            u.A(iHashCode3, wceVar2, wa1Var3, wceVar2, qa0Var);
            h7z.f(wceVar2, o7lVarF3, wa1Var4);
            byte b2 = 3;
            Object objValueOf = Integer.valueOf(((i6 << 3) & SyslogConstants.LOG_ALERT) | 6);
            fk3 fk3Var = fk3.a;
            gh5Var.invoke(fk3Var, wceVar2, objValueOf);
            if (z) {
                wceVar2.F0(1672455061);
                List listJ = iz4.j(new vz4(vz4.i), new vz4(vz4.c(c19.d.d(wceVar2), 0.7f)));
                boolean zH = wceVar2.h(listJ);
                Object objO1 = wceVar2.o0();
                if (zH || objO1 == pk5Var) {
                    objO1 = new w94(listJ, b2);
                    wceVar2.R0(objO1);
                }
                z2 = false;
                rj3.a(yg8.x(l7lVar2, (Function1) objO1), wceVar2, 0);
                wceVar2.w(false);
            } else {
                z2 = false;
                wceVar2.F0(1673214251);
                wceVar2.w(false);
            }
            o7l o7lVarA = fk3Var.a(l7lVar2, ka3Var);
            float f3 = y29.C;
            o7l o7lVarF0 = ut3.F0(o7lVarA, f3);
            int i8 = (i7 >> 9) & 7168;
            mok mokVarC3 = rj3.c(ka3Var, z2);
            int iHashCode4 = Long.hashCode(wceVar2.T);
            q2q q2qVarP4 = wceVar2.p();
            o7l o7lVarF4 = e78.F(wceVar2, o7lVarF0);
            wceVar2.J0();
            if (wceVar2.S) {
                wceVar2.o(vuhVar);
            } else {
                wceVar2.U0();
            }
            h7z.f(wceVar2, mokVarC3, wa1Var);
            h7z.f(wceVar2, q2qVarP4, wa1Var2);
            u.A(iHashCode4, wceVar2, wa1Var3, wceVar2, qa0Var);
            h7z.f(wceVar2, o7lVarF4, wa1Var4);
            y3eVar.invoke(fk3Var, wceVar2, Integer.valueOf(((i8 >> 6) & SyslogConstants.LOG_ALERT) | 6));
            wceVar2.w(true);
            o7l o7lVarF1 = ut3.F0(fk3Var.a(l7lVar2, jy9.e), f3);
            int i9 = (i7 >> 12) & 7168;
            mok mokVarC4 = rj3.c(ka3Var, false);
            int iHashCode5 = Long.hashCode(wceVar2.T);
            q2q q2qVarP5 = wceVar2.p();
            o7l o7lVarF5 = e78.F(wceVar2, o7lVarF1);
            wceVar2.J0();
            if (wceVar2.S) {
                wceVar2.o(vuhVar);
            } else {
                wceVar2.U0();
            }
            h7z.f(wceVar2, mokVarC4, wa1Var);
            h7z.f(wceVar2, q2qVarP5, wa1Var2);
            u.A(iHashCode5, wceVar2, wa1Var3, wceVar2, qa0Var);
            h7z.f(wceVar2, o7lVarF5, wa1Var4);
            y3eVar2.invoke(fk3Var, wceVar2, Integer.valueOf(((i9 >> 6) & SyslogConstants.LOG_ALERT) | 6));
            wceVar2.w(true);
            o7l o7lVarF6 = ut3.F0(fk3Var.a(l7lVar2, jy9.i), f3);
            int i10 = (i7 >> 15) & 7168;
            mok mokVarC5 = rj3.c(ka3Var, false);
            int iHashCode6 = Long.hashCode(wceVar2.T);
            q2q q2qVarP6 = wceVar2.p();
            o7l o7lVarF7 = e78.F(wceVar2, o7lVarF6);
            wceVar2.J0();
            if (wceVar2.S) {
                wceVar2.o(vuhVar);
            } else {
                wceVar2.U0();
            }
            h7z.f(wceVar2, mokVarC5, wa1Var);
            h7z.f(wceVar2, q2qVarP6, wa1Var2);
            u.A(iHashCode6, wceVar2, wa1Var3, wceVar2, qa0Var);
            h7z.f(wceVar2, o7lVarF7, wa1Var4);
            y3eVar3.invoke(fk3Var, wceVar2, Integer.valueOf(((i10 >> 6) & SyslogConstants.LOG_ALERT) | 6));
            wceVar2.w(true);
            o7l o7lVarF8 = ut3.F0(fk3Var.a(l7lVar2, jy9.k), f3);
            int i11 = (i7 >> 18) & 7168;
            mok mokVarC6 = rj3.c(ka3Var, false);
            int iHashCode7 = Long.hashCode(wceVar2.T);
            q2q q2qVarP7 = wceVar2.p();
            o7l o7lVarF9 = e78.F(wceVar2, o7lVarF8);
            wceVar2.J0();
            if (wceVar2.S) {
                wceVar2.o(vuhVar);
            } else {
                wceVar2.U0();
            }
            h7z.f(wceVar2, mokVarC6, wa1Var);
            h7z.f(wceVar2, q2qVarP7, wa1Var2);
            u.A(iHashCode7, wceVar2, wa1Var3, wceVar2, qa0Var);
            h7z.f(wceVar2, o7lVarF9, wa1Var4);
            y3eVar4.invoke(fk3Var, wceVar2, Integer.valueOf(((i11 >> 6) & SyslogConstants.LOG_ALERT) | 6));
            wceVar2.w(true);
            wceVar2.w(true);
            e78.d(wceVar2, phw.g(l7lVar2, f3));
            vlf vlfVar = vlf.u;
            vlfVar.I(cpyVar, null, null, l29.d, uiy.Size200, 2, 2, null, null, null, wceVar2, (i7 & 14) | 1794048, 0, 902);
            if (cpyVar2 == null) {
                wceVar2.F0(1334706435);
                wceVar2.w(false);
                wceVar = wceVar2;
                l7lVar = l7lVar2;
            } else {
                wceVar2.F0(1334706436);
                l7lVar = l7lVar2;
                vlfVar.I(cpyVar2, ut3.J0(l7lVar2, 0.0f, y29.A, 0.0f, 0.0f, 13), null, o29.d, uiy.Size150, 2, 1, null, null, null, wceVar2, 1794048, 0, 900);
                wceVar = wceVar2;
                Unit unit = Unit.a;
                wceVar.w(false);
            }
            if (cpyVar3 == null) {
                wceVar.F0(1335182068);
                wceVar.w(false);
            } else {
                wceVar.F0(1335182069);
                wce wceVar3 = wceVar;
                vlfVar.I(cpyVar3, null, null, o29.d, uiy.Size150, 2, 1, null, null, null, wceVar3, 1794048, 0, 902);
                wceVar = wceVar3;
                Unit unit2 = Unit.a;
                wceVar.w(false);
            }
            wceVar.w(true);
            rj3.a(tig.a(hzg.i(fk3Var.b(l7lVar), pwt.b(f2)), lglVar, (sig) wceVar.n(tig.a)), wceVar, 0);
            wceVar.w(true);
        } else {
            wceVar = wceVar2;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new v7g(this, cpyVar, function0, o7lVar, cpyVar2, cpyVar3, z, y3eVar, y3eVar2, y3eVar3, y3eVar4, gh5Var, i2, i3);
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0153  */
    /* JADX WARN: Code duplicated, block: B:102:0x015c  */
    /* JADX WARN: Code duplicated, block: B:104:0x0160  */
    /* JADX WARN: Code duplicated, block: B:106:0x0166  */
    /* JADX WARN: Code duplicated, block: B:108:0x0173  */
    /* JADX WARN: Code duplicated, block: B:110:0x0177  */
    /* JADX WARN: Code duplicated, block: B:112:0x017d  */
    /* JADX WARN: Code duplicated, block: B:115:0x018b  */
    /* JADX WARN: Code duplicated, block: B:119:0x01e5  */
    /* JADX WARN: Code duplicated, block: B:121:0x01f7  */
    /* JADX WARN: Code duplicated, block: B:125:0x0259  */
    /* JADX WARN: Code duplicated, block: B:126:0x025d  */
    /* JADX WARN: Code duplicated, block: B:129:0x028b  */
    /* JADX WARN: Code duplicated, block: B:131:0x02eb  */
    /* JADX WARN: Code duplicated, block: B:133:0x030b  */
    /* JADX WARN: Code duplicated, block: B:136:0x031f  */
    /* JADX WARN: Code duplicated, block: B:140:0x01ff A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:141:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:45:0x0089  */
    /* JADX WARN: Code duplicated, block: B:46:0x008f  */
    /* JADX WARN: Code duplicated, block: B:48:0x0097  */
    /* JADX WARN: Code duplicated, block: B:49:0x009a  */
    /* JADX WARN: Code duplicated, block: B:60:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:61:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:63:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:64:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:68:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:69:0x00db  */
    /* JADX WARN: Code duplicated, block: B:71:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:72:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:76:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:77:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:80:0x0104  */
    /* JADX WARN: Code duplicated, block: B:90:0x0133 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:91:0x0135  */
    /* JADX WARN: Code duplicated, block: B:92:0x0138  */
    /* JADX WARN: Code duplicated, block: B:94:0x013b  */
    /* JADX WARN: Code duplicated, block: B:95:0x0148  */
    /* JADX WARN: Code duplicated, block: B:97:0x014b  */
    /* JADX WARN: Code duplicated, block: B:98:0x014d  */
    public void z(final ks ksVar, final Object obj, o7l o7lVar, final ipa ipaVar, final w1b w1bVar, y3e y3eVar, t6w t6wVar, ufx ufxVar, Function1 function1, Function0 function0, final gh5 gh5Var, rk5 rk5Var, final int i2, final int i3, final int i4) {
        o7l o7lVar2;
        int i5;
        y3e y3eVar2;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        byte b2;
        boolean z;
        final ufx ufxVar2;
        final o7l o7lVar3;
        final y3e y3eVar3;
        final t6w t6wVar2;
        final Function1 function2;
        final Function0 function3;
        f6s f6sVarE;
        int i17;
        pk5 pk5Var;
        o7l o7lVar4;
        y3e y3eVarK;
        t6w t6wVar3;
        ufx ufxVar3;
        Function0 function4;
        y3e y3eVar4;
        Object objO0;
        Object objO1;
        int i18;
        int i19;
        pp00 pp00VarF0;
        uhl uhlVar;
        df1 df1Var;
        y3e y3eVar5;
        ufx ufxVar4;
        ArrayList arrayList;
        Function1 function5;
        Iterator it;
        df1 df1Var2;
        vuh vuhVar;
        t6w t6wVar4;
        y3e y3eVar6;
        ufx ufxVar5;
        Function1 function6;
        t6w t6wVar5;
        Function0 function7;
        Object objO2;
        ksVar.getClass();
        obj.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-335551197);
        int i20 = (wceVar.h(ksVar) ? 4 : 2) | i2 | (wceVar.h(obj) ? 32 : 16);
        int i21 = i4 & 4;
        if (i21 != 0) {
            i5 = i20 | 384;
            o7lVar2 = o7lVar;
        } else {
            o7lVar2 = o7lVar;
            i5 = i20 | (wceVar.h(o7lVar2) ? 256 : 128);
        }
        if ((i2 & 3072) == 0) {
            i5 |= wceVar.h(ipaVar) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i5 |= wceVar.h(w1bVar) ? 16384 : 8192;
        }
        int i22 = i4 & 32;
        if (i22 == 0) {
            if ((196608 & i2) == 0) {
                y3eVar2 = y3eVar;
                i5 |= wceVar.j(y3eVar2) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
            }
            i6 = i4 & 64;
            if (i6 != 0) {
                i8 = i5 | 1572864;
            } else {
                if (wceVar.h(t6wVar)) {
                    i7 = ByteChannelKt.CHANNEL_MAX_SIZE;
                } else {
                    i7 = 524288;
                }
                i8 = i5 | i7;
            }
            i9 = i8 | (((i4 & 128) == 0 || !wceVar.h(ufxVar)) ? 4194304 : 8388608);
            i10 = i4 & 256;
            if (i10 != 0) {
                i12 = i9 | 100663296;
            } else {
                if (wceVar.j(function1)) {
                    i11 = 67108864;
                } else {
                    i11 = 33554432;
                }
                i12 = i9 | i11;
            }
            i13 = i4 & 512;
            if (i13 != 0) {
                i15 = i12 | 805306368;
            } else {
                if (wceVar.j(function0)) {
                    i14 = 536870912;
                } else {
                    i14 = 268435456;
                }
                i15 = i12 | i14;
            }
            i16 = i15;
            b2 = 0;
            if ((i15 & 306783379) == 306783378) {
                z = false;
            } else {
                z = true;
            }
            if (wceVar.t0(i16 & 1, z)) {
                wceVar.y0();
                i17 = i2 & 1;
                pk5Var = qk5.a;
                if (i17 != 0 || wceVar.R()) {
                    if (i21 != 0) {
                        o7lVar4 = l7l.b;
                    } else {
                        o7lVar4 = o7lVar2;
                    }
                    if (i22 != 0) {
                        y3eVarK = szr.K(791167175, wceVar, new jq(ksVar, b2));
                    } else {
                        y3eVarK = y3eVar2;
                    }
                    if (i6 != 0) {
                        t6wVar3 = null;
                    } else {
                        t6wVar3 = t6wVar;
                    }
                    if ((i4 & 128) != 0) {
                        mx8 mx8Var = zfx.a;
                        ufxVar3 = py8.d;
                        i16 &= -29360129;
                    } else {
                        ufxVar3 = ufxVar;
                    }
                    if (i10 != 0) {
                        objO1 = wceVar.o0();
                        if (objO1 == pk5Var) {
                            objO1 = new z9((byte) 12);
                            wceVar.R0(objO1);
                        }
                        function1 = (Function1) objO1;
                    } else {
                        function1 = function1;
                    }
                    if (i13 != 0) {
                        objO0 = wceVar.o0();
                        if (objO0 == pk5Var) {
                            objO0 = new u6((byte) 5);
                            wceVar.R0(objO0);
                        }
                        function4 = (Function0) objO0;
                    } else {
                        function4 = function0;
                    }
                    y3eVar4 = y3eVarK;
                    ufxVar = ufxVar3;
                } else {
                    wceVar.w0();
                    if ((i4 & 128) != 0) {
                        i16 &= -29360129;
                    }
                    o7lVar4 = o7lVar2;
                    y3eVar4 = y3eVar2;
                    t6wVar3 = t6wVar;
                    function4 = function0;
                }
                wceVar.x();
                i18 = i16 & 14;
                keh.s(ksVar, wceVar, i18);
                i19 = i16 >> 3;
                pp00VarF0 = hzg.f0(obj, "AdaptiveSheetNavAdapter", wceVar, 48 | (i19 & 14), 0);
                uhlVar = pp00VarF0.d;
                df1Var = pp00VarF0.a;
                y3eVar5 = y3eVar4;
                wceVar.F0(-342124917);
                ufxVar4 = ufxVar;
                List listP = CollectionsKt.P(iz4.j(df1Var.j0(), ((nqw) uhlVar).getValue()));
                function5 = function1;
                arrayList = new ArrayList(jz4.q(10, listP));
                it = listP.iterator();
                while (it.hasNext()) {
                    Object next = it.next();
                    Iterator it2 = it;
                    wceVar.A0(1336022461, next);
                    objO2 = wceVar.o0();
                    if (objO2 == pk5Var) {
                        objO2 = new bs();
                        wceVar.R0(objO2);
                    }
                    bs bsVar = (bs) objO2;
                    pk5 pk5Var2 = pk5Var;
                    gh5Var.invoke(bsVar, next, wceVar, 384);
                    d7w d7wVar = new d7w(next, bsVar.a);
                    wceVar.w(false);
                    arrayList.add(d7wVar);
                    it = it2;
                    df1Var = df1Var;
                    pk5Var = pk5Var2;
                }
                df1Var2 = df1Var;
                wceVar.w(false);
                o7l o7lVarD = phw.d(o7lVar4, 1.0f);
                mok mokVarC = rj3.c(jy9.j, false);
                o7l o7lVar5 = o7lVar4;
                int iHashCode = Long.hashCode(wceVar.T);
                q2q q2qVarP = wceVar.p();
                o7l o7lVarF = e78.F(wceVar, o7lVarD);
                jk5.j0.getClass();
                vuhVar = ik5.b;
                wceVar.J0();
                t6wVar4 = t6wVar3;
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
                if (((d7w) CollectionsKt.d0(arrayList)).b.isEmpty()) {
                    y3eVar6 = y3eVar5;
                    ufxVar5 = ufxVar4;
                    function6 = function5;
                    t6wVar5 = t6wVar4;
                    function7 = function4;
                    wceVar.F0(-720183067);
                    wceVar.w(false);
                } else {
                    wceVar.F0(-721066226);
                    y3eVar6 = y3eVar5;
                    function6 = function5;
                    function7 = function4;
                    ufxVar5 = ufxVar4;
                    t6wVar5 = t6wVar4;
                    keh.r(ksVar, (d7w) CollectionsKt.U(arrayList), null, (d7w) CollectionsKt.W(1, arrayList), y3eVar6, t6wVar5, ufxVar5, function6, function7, !Intrinsics.f(df1Var2.j0(), ((nqw) uhlVar).getValue()), szr.K(1668376142, wceVar, new kq(pp00VarF0, ipaVar, w1bVar, (byte) 0)), wceVar, (57344 & i19) | i18 | (458752 & i19) | (3670016 & i19) | (29360128 & i19) | (234881024 & i19), 6, 4);
                    wceVar.w(false);
                }
                wceVar.w(true);
                ufxVar2 = ufxVar5;
                function2 = function6;
                y3eVar3 = y3eVar6;
                function3 = function7;
                o7lVar3 = o7lVar5;
                t6wVar2 = t6wVar5;
            } else {
                wceVar.w0();
                ufxVar2 = ufxVar;
                o7lVar3 = o7lVar2;
                y3eVar3 = y3eVar2;
                t6wVar2 = t6wVar;
                function2 = function1;
                function3 = function0;
            }
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new Function2() { // from class: lq
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj2, Object obj3) {
                        ((Integer) obj3).getClass();
                        int iI0 = p45.i0(i2 | 1);
                        int iI1 = p45.i0(i3);
                        this.b.z(ksVar, obj, o7lVar3, ipaVar, w1bVar, y3eVar3, t6wVar2, ufxVar2, function2, function3, gh5Var, (rk5) obj2, iI0, iI1, i4);
                        return Unit.a;
                    }
                };
            }
        }
        i5 |= 196608;
        y3eVar2 = y3eVar;
        i6 = i4 & 64;
        if (i6 != 0) {
            i8 = i5 | 1572864;
        } else {
            if (wceVar.h(t6wVar)) {
                i7 = ByteChannelKt.CHANNEL_MAX_SIZE;
            } else {
                i7 = 524288;
            }
            i8 = i5 | i7;
        }
        i9 = i8 | (((i4 & 128) == 0 || !wceVar.h(ufxVar)) ? 4194304 : 8388608);
        i10 = i4 & 256;
        if (i10 != 0) {
            i12 = i9 | 100663296;
        } else {
            if (wceVar.j(function1)) {
                i11 = 67108864;
            } else {
                i11 = 33554432;
            }
            i12 = i9 | i11;
        }
        i13 = i4 & 512;
        if (i13 != 0) {
            i15 = i12 | 805306368;
        } else {
            if (wceVar.j(function0)) {
                i14 = 536870912;
            } else {
                i14 = 268435456;
            }
            i15 = i12 | i14;
        }
        i16 = i15;
        b2 = 0;
        if ((i15 & 306783379) == 306783378) {
            z = false;
        } else {
            z = true;
        }
        if (wceVar.t0(i16 & 1, z)) {
            wceVar.y0();
            i17 = i2 & 1;
            pk5Var = qk5.a;
            if (i17 != 0) {
                if (i21 != 0) {
                    o7lVar4 = l7l.b;
                } else {
                    o7lVar4 = o7lVar2;
                }
                if (i22 != 0) {
                    y3eVarK = szr.K(791167175, wceVar, new jq(ksVar, b2));
                } else {
                    y3eVarK = y3eVar2;
                }
                if (i6 != 0) {
                    t6wVar3 = null;
                } else {
                    t6wVar3 = t6wVar;
                }
                if ((i4 & 128) != 0) {
                    mx8 mx8Var2 = zfx.a;
                    ufxVar3 = py8.d;
                    i16 &= -29360129;
                } else {
                    ufxVar3 = ufxVar;
                }
                if (i10 != 0) {
                    objO1 = wceVar.o0();
                    if (objO1 == pk5Var) {
                        objO1 = new z9((byte) 12);
                        wceVar.R0(objO1);
                    }
                    function1 = (Function1) objO1;
                } else {
                    function1 = function1;
                }
                if (i13 != 0) {
                    objO0 = wceVar.o0();
                    if (objO0 == pk5Var) {
                        objO0 = new u6((byte) 5);
                        wceVar.R0(objO0);
                    }
                    function4 = (Function0) objO0;
                } else {
                    function4 = function0;
                }
                y3eVar4 = y3eVarK;
                ufxVar = ufxVar3;
            } else {
                if (i21 != 0) {
                    o7lVar4 = l7l.b;
                } else {
                    o7lVar4 = o7lVar2;
                }
                if (i22 != 0) {
                    y3eVarK = szr.K(791167175, wceVar, new jq(ksVar, b2));
                } else {
                    y3eVarK = y3eVar2;
                }
                if (i6 != 0) {
                    t6wVar3 = null;
                } else {
                    t6wVar3 = t6wVar;
                }
                if ((i4 & 128) != 0) {
                    mx8 mx8Var3 = zfx.a;
                    ufxVar3 = py8.d;
                    i16 &= -29360129;
                } else {
                    ufxVar3 = ufxVar;
                }
                if (i10 != 0) {
                    objO1 = wceVar.o0();
                    if (objO1 == pk5Var) {
                        objO1 = new z9((byte) 12);
                        wceVar.R0(objO1);
                    }
                    function1 = (Function1) objO1;
                } else {
                    function1 = function1;
                }
                if (i13 != 0) {
                    objO0 = wceVar.o0();
                    if (objO0 == pk5Var) {
                        objO0 = new u6((byte) 5);
                        wceVar.R0(objO0);
                    }
                    function4 = (Function0) objO0;
                } else {
                    function4 = function0;
                }
                y3eVar4 = y3eVarK;
                ufxVar = ufxVar3;
            }
            wceVar.x();
            i18 = i16 & 14;
            keh.s(ksVar, wceVar, i18);
            i19 = i16 >> 3;
            pp00VarF0 = hzg.f0(obj, "AdaptiveSheetNavAdapter", wceVar, 48 | (i19 & 14), 0);
            uhlVar = pp00VarF0.d;
            df1Var = pp00VarF0.a;
            y3eVar5 = y3eVar4;
            wceVar.F0(-342124917);
            ufxVar4 = ufxVar;
            List listP2 = CollectionsKt.P(iz4.j(df1Var.j0(), ((nqw) uhlVar).getValue()));
            function5 = function1;
            arrayList = new ArrayList(jz4.q(10, listP2));
            it = listP2.iterator();
            while (it.hasNext()) {
                Object next2 = it.next();
                Iterator it3 = it;
                wceVar.A0(1336022461, next2);
                objO2 = wceVar.o0();
                if (objO2 == pk5Var) {
                    objO2 = new bs();
                    wceVar.R0(objO2);
                }
                bs bsVar2 = (bs) objO2;
                pk5 pk5Var3 = pk5Var;
                gh5Var.invoke(bsVar2, next2, wceVar, 384);
                d7w d7wVar2 = new d7w(next2, bsVar2.a);
                wceVar.w(false);
                arrayList.add(d7wVar2);
                it = it3;
                df1Var = df1Var;
                pk5Var = pk5Var3;
            }
            df1Var2 = df1Var;
            wceVar.w(false);
            o7l o7lVarD2 = phw.d(o7lVar4, 1.0f);
            mok mokVarC2 = rj3.c(jy9.j, false);
            o7l o7lVar6 = o7lVar4;
            int iHashCode2 = Long.hashCode(wceVar.T);
            q2q q2qVarP2 = wceVar.p();
            o7l o7lVarF2 = e78.F(wceVar, o7lVarD2);
            jk5.j0.getClass();
            vuhVar = ik5.b;
            wceVar.J0();
            t6wVar4 = t6wVar3;
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, mokVarC2, ik5.g);
            h7z.f(wceVar, q2qVarP2, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode2), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF2, ik5.d);
            if (((d7w) CollectionsKt.d0(arrayList)).b.isEmpty()) {
                wceVar.F0(-721066226);
                y3eVar6 = y3eVar5;
                function6 = function5;
                function7 = function4;
                ufxVar5 = ufxVar4;
                t6wVar5 = t6wVar4;
                keh.r(ksVar, (d7w) CollectionsKt.U(arrayList), null, (d7w) CollectionsKt.W(1, arrayList), y3eVar6, t6wVar5, ufxVar5, function6, function7, !Intrinsics.f(df1Var2.j0(), ((nqw) uhlVar).getValue()), szr.K(1668376142, wceVar, new kq(pp00VarF0, ipaVar, w1bVar, (byte) 0)), wceVar, (57344 & i19) | i18 | (458752 & i19) | (3670016 & i19) | (29360128 & i19) | (234881024 & i19), 6, 4);
                wceVar.w(false);
            } else {
                y3eVar6 = y3eVar5;
                ufxVar5 = ufxVar4;
                function6 = function5;
                t6wVar5 = t6wVar4;
                function7 = function4;
                wceVar.F0(-720183067);
                wceVar.w(false);
            }
            wceVar.w(true);
            ufxVar2 = ufxVar5;
            function2 = function6;
            y3eVar3 = y3eVar6;
            function3 = function7;
            o7lVar3 = o7lVar6;
            t6wVar2 = t6wVar5;
        } else {
            wceVar.w0();
            ufxVar2 = ufxVar;
            o7lVar3 = o7lVar2;
            y3eVar3 = y3eVar2;
            t6wVar2 = t6wVar;
            function2 = function1;
            function3 = function0;
        }
        f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new Function2() { // from class: lq
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    ((Integer) obj3).getClass();
                    int iI0 = p45.i0(i2 | 1);
                    int iI1 = p45.i0(i3);
                    this.b.z(ksVar, obj, o7lVar3, ipaVar, w1bVar, y3eVar3, t6wVar2, ufxVar2, function2, function3, gh5Var, (rk5) obj2, iI0, iI1, i4);
                    return Unit.a;
                }
            };
        }
    }
}
