package defpackage;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.DisplayCutout;
import android.view.View;
import androidx.compose.runtime.b;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import ch.qos.logback.classic.Level;
import ch.qos.logback.core.net.SyslogConstants;
import com.qazaqtour.qazaqtour.R;
import com.google.android.material.internal.CheckableImageButton;
import com.google.android.material.textfield.TextInputLayout;
import io.ktor.utils.io.ByteChannelKt;
import io.netty.channel.AdaptiveRecvByteBufAllocator;
import io.netty.handler.codec.http.HttpConstants;
import java.io.File;
import java.lang.reflect.InvocationTargetException;
import java.time.Instant;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.chrono.ChronoZonedDateTime;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.ServiceConfigurationError;
import java.util.SimpleTimeZone;
import java.util.WeakHashMap;
import java.util.logging.Logger;
import kotlin.Unit;
import kotlin.coroutines.h;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.text.c;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public abstract class wq60 {
    public static final gh5 a = new gh5(false, 304027202, new qh5(6));
    public static final gh5 b = new gh5(false, -1654693502, new qh5(7));
    public static final gh5 c = new gh5(false, 498844236, new qh5(8));
    public static final gh5 d = new gh5(false, -1421617413, new zh5(10));
    public static final gh5 e = new gh5(false, 1677105055, new zh5(11));
    public static final gh5 f = new gh5(false, -1026868887, new zh5(12));
    public static final gh5 g = new gh5(false, -886132516, new hi5(11));
    public static final gh5 h = new gh5(false, -1259996310, new ji5((byte) 20));
    public static final gh5 i = new gh5(false, 451282057, new ji5((byte) 21));
    public static final int[][] j = {new int[]{27, 917}, new int[]{522, 568, 723, 809}, new int[]{237, 308, 436, 284, 646, 653, 428, 379}, new int[]{274, 562, 232, 755, 599, 524, 801, 132, 295, 116, 442, 428, 295, 42, SyslogConstants.LOG_LOCAL6, 65}, new int[]{361, 575, 922, 525, SyslogConstants.LOG_LOCAL6, 586, 640, 321, 536, 742, 677, 742, 687, 284, 193, 517, 273, 494, 263, 147, 593, 800, 571, 320, 803, 133, 231, 390, 685, 330, 63, 410}, new int[]{539, 422, 6, 93, 862, 771, 453, 106, 610, 287, 107, 505, 733, 877, 381, 612, 723, 476, 462, 172, 430, 609, 858, 822, 543, 376, 511, 400, 672, 762, 283, SyslogConstants.LOG_LOCAL7, 440, 35, 519, 31, 460, 594, 225, 535, 517, 352, 605, 158, 651, 201, 488, 502, 648, 733, 717, 83, 404, 97, 280, 771, 840, 629, 4, 381, 843, 623, 264, 543}, new int[]{521, 310, 864, 547, 858, 580, 296, 379, 53, 779, 897, 444, 400, 925, 749, 415, 822, 93, 217, 208, 928, 244, 583, 620, 246, 148, 447, 631, 292, 908, 490, 704, 516, 258, 457, 907, 594, 723, 674, 292, 272, 96, 684, 432, 686, 606, 860, 569, 193, 219, 129, 186, 236, 287, 192, 775, 278, 173, 40, 379, 712, 463, 646, 776, 171, 491, 297, 763, 156, 732, 95, 270, 447, 90, 507, 48, 228, 821, 808, 898, 784, 663, 627, 378, 382, 262, 380, 602, 754, 336, 89, 614, 87, 432, 670, 616, 157, 374, 242, 726, 600, 269, 375, 898, 845, 454, 354, 130, 814, 587, 804, 34, 211, 330, 539, 297, 827, 865, 37, 517, 834, 315, 550, 86, 801, 4, 108, 539}, new int[]{524, 894, 75, 766, 882, 857, 74, 204, 82, 586, 708, 250, 905, 786, 138, 720, 858, 194, 311, 913, 275, 190, 375, 850, 438, 733, 194, 280, 201, 280, 828, 757, 710, 814, 919, 89, 68, 569, 11, 204, 796, 605, 540, 913, 801, 700, 799, 137, 439, 418, 592, 668, 353, 859, 370, 694, 325, 240, 216, 257, 284, 549, 209, 884, 315, 70, 329, 793, 490, 274, 877, 162, 749, 812, 684, 461, 334, 376, 849, 521, 307, 291, 803, 712, 19, 358, 399, 908, 103, 511, 51, 8, 517, 225, 289, 470, 637, 731, 66, 255, 917, 269, 463, 830, 730, 433, 848, 585, SyslogConstants.LOG_LOCAL1, 538, 906, 90, 2, 290, 743, 199, 655, 903, 329, 49, 802, 580, 355, 588, 188, 462, 10, 134, 628, 320, 479, 130, 739, 71, 263, 318, 374, 601, 192, 605, 142, 673, 687, 234, 722, 384, 177, 752, 607, 640, 455, 193, 689, 707, 805, 641, 48, 60, 732, 621, 895, 544, 261, 852, 655, 309, 697, 755, 756, 60, 231, 773, 434, 421, 726, 528, 503, 118, 49, 795, 32, SyslogConstants.LOG_LOCAL2, 500, 238, 836, 394, 280, 566, 319, 9, 647, 550, 73, 914, 342, 126, 32, 681, 331, 792, 620, 60, 609, 441, 180, 791, 893, 754, 605, 383, 228, 749, 760, 213, 54, 297, 134, 54, 834, 299, 922, 191, 910, 532, 609, 829, 189, 20, 167, 29, 872, 449, 83, 402, 41, 656, 505, 579, 481, 173, 404, 251, 688, 95, 497, 555, 642, 543, 307, 159, 924, 558, 648, 55, 497, 10}, new int[]{352, 77, 373, 504, 35, 599, 428, 207, 409, 574, 118, 498, 285, 380, 350, 492, 197, 265, 920, 155, 914, 299, 229, 643, 294, 871, 306, 88, 87, 193, 352, 781, 846, 75, 327, 520, 435, 543, 203, 666, 249, 346, 781, 621, 640, 268, 794, 534, 539, 781, 408, 390, 644, 102, 476, 499, 290, 632, 545, 37, 858, 916, 552, 41, 542, 289, 122, 272, 383, 800, 485, 98, 752, 472, 761, 107, 784, 860, 658, 741, 290, 204, 681, 407, 855, 85, 99, 62, 482, 180, 20, 297, 451, 593, 913, 142, 808, 684, 287, 536, 561, 76, 653, 899, 729, 567, 744, 390, 513, 192, 516, 258, 240, 518, 794, 395, 768, 848, 51, 610, 384, SyslogConstants.LOG_LOCAL5, 190, 826, 328, 596, 786, 303, 570, 381, 415, 641, 156, 237, 151, 429, 531, 207, 676, 710, 89, SyslogConstants.LOG_LOCAL5, 304, 402, 40, 708, 575, 162, 864, 229, 65, 861, 841, 512, 164, 477, 221, 92, 358, 785, 288, 357, 850, 836, 827, 736, 707, 94, 8, 494, 114, 521, 2, 499, 851, 543, SyslogConstants.LOG_LOCAL3, 729, 771, 95, 248, 361, 578, 323, 856, 797, 289, 51, 684, 466, 533, 820, 669, 45, 902, 452, 167, 342, 244, 173, 35, 463, 651, 51, 699, 591, 452, 578, 37, 124, 298, 332, 552, 43, 427, 119, 662, 777, 475, 850, 764, 364, 578, 911, 283, 711, 472, 420, 245, 288, 594, 394, 511, 327, 589, 777, 699, 688, 43, 408, 842, 383, 721, 521, 560, 644, 714, 559, 62, 145, 873, 663, 713, 159, 672, 729, 624, 59, 193, 417, 158, 209, 563, 564, 343, 693, 109, 608, 563, 365, 181, 772, 677, 310, 248, 353, 708, 410, 579, 870, 617, 841, 632, 860, 289, 536, 35, 777, 618, 586, 424, 833, 77, 597, 346, 269, 757, 632, 695, 751, 331, 247, SyslogConstants.LOG_LOCAL7, 45, 787, 680, 18, 66, 407, 369, 54, 492, 228, 613, 830, 922, 437, 519, 644, 905, 789, 420, 305, 441, 207, 300, 892, 827, 141, 537, 381, 662, 513, 56, 252, 341, 242, 797, 838, 837, 720, 224, 307, 631, 61, 87, 560, 310, 756, 665, 397, 808, 851, 309, 473, 795, 378, 31, 647, 915, 459, 806, 590, 731, 425, 216, 548, 249, 321, 881, 699, 535, 673, 782, 210, 815, 905, 303, 843, 922, 281, 73, 469, 791, 660, 162, 498, 308, 155, 422, 907, 817, 187, 62, 16, 425, 535, 336, 286, 437, 375, 273, 610, 296, 183, 923, 116, 667, 751, 353, 62, 366, 691, 379, 687, 842, 37, 357, 720, 742, 330, 5, 39, 923, 311, 424, 242, 749, 321, 54, 669, 316, 342, 299, 534, 105, 667, 488, 640, 672, 576, 540, 316, 486, 721, 610, 46, 656, 447, 171, 616, 464, 190, 531, 297, 321, 762, 752, 533, 175, 134, 14, 381, 433, 717, 45, 111, 20, 596, 284, 736, 138, 646, 411, 877, 669, 141, 919, 45, 780, 407, 164, 332, 899, 165, 726, 600, 325, 498, 655, 357, 752, 768, 223, 849, 647, 63, 310, 863, 251, 366, 304, 282, 738, 675, 410, 389, 244, 31, 121, 303, 263}};
    public static final String[] k = {"audio/mpeg-L1", "audio/mpeg-L2", "audio/mpeg"};
    public static final int[] l = {44100, 48000, 32000};
    public static final int[] m = {32000, 64000, 96000, 128000, 160000, 192000, 224000, 256000, 288000, 320000, 352000, 384000, 416000, 448000};
    public static final int[] n = {32000, 48000, 56000, 64000, 80000, 96000, 112000, 128000, 144000, 160000, 176000, 192000, 224000, 256000};
    public static final int[] o = {32000, 48000, 56000, 64000, 80000, 96000, 112000, 128000, 160000, 192000, 224000, 256000, 320000, 384000};
    public static final int[] p = {32000, Level.ERROR_INT, 48000, 56000, 64000, 80000, 96000, 112000, 128000, 160000, 192000, 224000, 256000, 320000};
    public static final int[] q = {8000, 16000, 24000, 32000, Level.ERROR_INT, 48000, 56000, 64000, 80000, 96000, 112000, 128000, 144000, 160000};
    public static final lq50 r = new lq50(4);
    public static final /* synthetic */ int s = 0;

    public static long A() {
        return xgh.t;
    }

    public static long B() {
        return xgh.G;
    }

    public static long C() {
        return xgh.F;
    }

    public static long D() {
        return xgh.E;
    }

    public static int E(DisplayCutout displayCutout) {
        return displayCutout.getSafeInsetBottom();
    }

    public static int F(DisplayCutout displayCutout) {
        return displayCutout.getSafeInsetLeft();
    }

    public static int G(DisplayCutout displayCutout) {
        return displayCutout.getSafeInsetRight();
    }

    public static int H(DisplayCutout displayCutout) {
        return displayCutout.getSafeInsetTop();
    }

    public static long I() {
        return xgh.s;
    }

    public static final boolean J(jri jriVar) {
        jriVar.getClass();
        ZonedDateTime zonedDateTimeAtZone = null;
        try {
            String strD = jriVar.d();
            if (strD != null) {
                SimpleTimeZone simpleTimeZone = hyg.c;
                zonedDateTimeAtZone = Instant.parse(strD).atZone(ZoneId.systemDefault());
            }
        } catch (DateTimeParseException unused) {
        }
        return zonedDateTimeAtZone != null && zonedDateTimeAtZone.compareTo((ChronoZonedDateTime<?>) ZonedDateTime.now()) < 0;
    }

    public static final jtg K(File file) {
        htg htgVar;
        file.getClass();
        jtg jtgVar = new jtg();
        String name = file.getName();
        name.getClass();
        jtgVar.a = name;
        if (c.t(name, "crash_log_", false)) {
            htgVar = htg.CrashReport;
        } else if (c.t(name, "shield_log_", false)) {
            htgVar = htg.CrashShield;
        } else if (c.t(name, "thread_check_log_", false)) {
            htgVar = htg.ThreadCheck;
        } else if (c.t(name, "analysis_log_", false)) {
            htgVar = htg.Analysis;
        } else {
            htgVar = c.t(name, "anr_log_", false) ? htg.AnrReport : htg.Unknown;
        }
        jtgVar.b = htgVar;
        JSONObject jSONObjectR = pjf.R(name);
        if (jSONObjectR != null) {
            jtgVar.g = Long.valueOf(jSONObjectR.optLong("timestamp", 0L));
            jtgVar.d = jSONObjectR.optString("app_version", null);
            jtgVar.e = jSONObjectR.optString("reason", null);
            jtgVar.f = jSONObjectR.optString("callstack", null);
            jtgVar.c = jSONObjectR.optJSONArray("feature_names");
        }
        return jtgVar;
    }

    public static final int L(bfn bfnVar, int i2) {
        bfnVar.getClass();
        xeq xeqVar = bfnVar.b[i2];
        xeqVar.getClass();
        Rect rect = bfnVar.c;
        int i3 = xeqVar.a;
        int i4 = rect.left;
        int i5 = rect.top;
        return i2 == 0 ? (i3 * i5) + i4 : (i3 * (i5 >> 1)) + (i4 & (-2));
    }

    public static final Map M(oj8 oj8Var, Function1 function1) {
        si8 si8Var = new si8();
        function1.invoke(si8Var);
        return sjk.m(si8Var.a);
    }

    public static void N(TextInputLayout textInputLayout, CheckableImageButton checkableImageButton, ColorStateList colorStateList) {
        Drawable drawable = checkableImageButton.getDrawable();
        if (checkableImageButton.getDrawable() == null || colorStateList == null || !colorStateList.isStateful()) {
            return;
        }
        int[] drawableState = textInputLayout.getDrawableState();
        int[] drawableState2 = checkableImageButton.getDrawableState();
        int length = drawableState.length;
        int[] iArrCopyOf = Arrays.copyOf(drawableState, drawableState.length + drawableState2.length);
        System.arraycopy(drawableState2, 0, iArrCopyOf, length, drawableState2.length);
        int colorForState = colorStateList.getColorForState(iArrCopyOf, colorStateList.getDefaultColor());
        Drawable drawableMutate = drawable.mutate();
        drawableMutate.setTintList(ColorStateList.valueOf(colorForState));
        checkableImageButton.setImageDrawable(drawableMutate);
    }

    public static void O(CheckableImageButton checkableImageButton, View.OnLongClickListener onLongClickListener) {
        WeakHashMap weakHashMap = tj20.a;
        boolean zHasOnClickListeners = checkableImageButton.hasOnClickListeners();
        boolean z = onLongClickListener != null;
        boolean z2 = zHasOnClickListeners || z;
        checkableImageButton.setFocusable(z2);
        checkableImageButton.setClickable(zHasOnClickListeners);
        checkableImageButton.setPressable(zHasOnClickListeners);
        checkableImageButton.setLongClickable(z);
        checkableImageButton.setImportantForAccessibility(z2 ? 1 : 2);
    }

    public static final y60 P(long j2) {
        return new y60(-1L, j2, new x60(null, null), 0L);
    }

    public static final joq Q(ilq ilqVar, boolean z) {
        return new joq(0.0d, ilqVar.a, ilqVar.g, ilqVar.d, ilqVar.b, z, ilqVar.i);
    }

    public static cq60 R() {
        String strJ;
        ClassLoader classLoader = wq60.class.getClassLoader();
        if (cq60.class.equals(cq60.class)) {
            strJ = "com.google.protobuf.BlazeGeneratedExtensionRegistryLiteLoader";
        } else {
            if (!cq60.class.getPackage().equals(wq60.class.getPackage())) {
                k530.l(cq60.class.getName());
                return null;
            }
            strJ = fbu.j(cq60.class.getPackage().getName(), ".BlazeGenerated", cq60.class.getSimpleName(), "Loader");
        }
        try {
            try {
                try {
                    fbu.u(Class.forName(strJ, true, classLoader).getConstructor(null).newInstance(null));
                    throw null;
                } catch (IllegalAccessException e2) {
                    throw new IllegalStateException(e2);
                } catch (InstantiationException e3) {
                    throw new IllegalStateException(e3);
                }
            } catch (NoSuchMethodException e4) {
                throw new IllegalStateException(e4);
            } catch (InvocationTargetException e5) {
                throw new IllegalStateException(e5);
            }
        } catch (ClassNotFoundException unused) {
            try {
                Iterator it = Arrays.asList(new wq60[0]).iterator();
                ArrayList arrayList = new ArrayList();
                while (it.hasNext()) {
                    try {
                        if (it.next() == null) {
                            throw null;
                        }
                        throw new ClassCastException();
                    } catch (ServiceConfigurationError e6) {
                        Logger.getLogger(rp60.class.getName()).logp(java.util.logging.Level.SEVERE, "com.google.protobuf.GeneratedExtensionRegistryLoader", "load", "Unable to load ".concat(cq60.class.getSimpleName()), (Throwable) e6);
                    }
                }
                if (arrayList.size() == 1) {
                    return (cq60) arrayList.get(0);
                }
                if (arrayList.size() == 0) {
                    return null;
                }
                try {
                    return (cq60) cq60.class.getMethod("combine", Collection.class).invoke(null, arrayList);
                } catch (IllegalAccessException e7) {
                    bwm.r(e7);
                    return null;
                } catch (NoSuchMethodException e8) {
                    bwm.r(e8);
                    return null;
                } catch (InvocationTargetException e9) {
                    bwm.r(e9);
                    return null;
                }
            } catch (Throwable th) {
                throw new ServiceConfigurationError(th.getMessage(), th);
            }
        }
    }

    public static int S(int i2) {
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        if ((i2 & (-2097152)) != -2097152 || (i3 = (i2 >>> 19) & 3) == 1 || (i4 = (i2 >>> 17) & 3) == 0 || (i5 = (i2 >>> 12) & 15) == 0 || i5 == 15 || (i6 = (i2 >>> 10) & 3) == 3) {
            return -1;
        }
        int i8 = i5 - 1;
        int i9 = l[i6];
        if (i3 == 2) {
            i9 /= 2;
        } else if (i3 == 0) {
            i9 /= 4;
        }
        int i10 = (i2 >>> 9) & 1;
        if (i4 == 3) {
            return ((((i3 == 3 ? m[i8] : n[i8]) * 12) / i9) + i10) * 4;
        }
        if (i3 == 3) {
            i7 = i4 == 2 ? o[i8] : p[i8];
        } else {
            i7 = q[i8];
        }
        int i11 = SyslogConstants.LOG_LOCAL2;
        if (i3 == 3) {
            return d6e.D(i7, SyslogConstants.LOG_LOCAL2, i9, i10);
        }
        if (i4 == 1) {
            i11 = 72;
        }
        return d6e.D(i11, i7, i9, i10);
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
    public static final void a(apy apyVar, x8g x8gVar, boolean z, Function0 function0, o7l o7lVar, rk5 rk5Var, int i2) {
        boolean z2;
        Object obj;
        x8gVar.getClass();
        function0.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1015027821);
        int i3 = i2 | (wceVar.h(apyVar) ? 4 : 2) | (wceVar.h(x8gVar) ? 32 : 16) | (wceVar.i(z) ? 256 : 128) | (wceVar.j(function0) ? 2048 : 1024) | (wceVar.h(o7lVar) ? 16384 : 8192);
        if (wceVar.t0(i3 & 1, (i3 & 9363) != 9362)) {
            String strD0 = uq50.d0(wceVar, R.string.accessibility_activity_selector_content_description);
            String string = apyVar.b(wceVar).toString();
            o7l o7lVarV = a930.v(phw.e(o7lVar, 1.0f), strD0, function0, 1);
            idu iduVarA = hdu.a(new j42(16.0f, true, new b31((byte) 25)), jy9.m, wceVar, 54);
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
            ofj ofjVar = ofj.p;
            l7l l7lVar = l7l.b;
            ofjVar.o(x8gVar, string, phw.n(l7lVar, 24.0f), null, null, wceVar, ((i3 >> 3) & 14) | 384, 24);
            fb20 fb20Var = fb20.n;
            o7l o7lVarJ0 = ut3.J0(l7lVar, 0.0f, 0.0f, 24.0f, 0.0f, 11);
            boolean zH = wceVar.h(strD0);
            Object objO0 = wceVar.o0();
            if (zH || objO0 == qk5.a) {
                z2 = false;
                uk ukVar = new uk(strD0, (byte) (false ? 1 : 0));
                wceVar.R0(ukVar);
                obj = ukVar;
            } else {
                z2 = false;
                obj = objO0;
            }
            int i4 = i3 >> 6;
            fb20Var.w(z, function0, yhv.c(o7lVarJ0, z2, (Function1) obj), false, null, null, false, szr.K(-458058015, wceVar, new vk(apyVar)), wceVar, (i4 & 14) | 113246208 | (i4 & SyslogConstants.LOG_ALERT), SyslogConstants.LOG_CLOCK);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new wk((Object) apyVar, (Object) x8gVar, z, (b4e) function0, (Object) o7lVar, i2, (byte) 0);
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
    public static final void b(xq1 xq1Var, o7l o7lVar, rk5 rk5Var, int i2) {
        o7l o7lVar2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1305289854);
        int i3 = (wceVar.h(xq1Var) ? 4 : 2) | i2 | 48;
        byte b2 = 18;
        if (wceVar.t0(i3 & 1, (i3 & 19) != 18)) {
            cr1 cr1Var = xq1Var.b;
            boolean zIsEmpty = cr1Var.a.isEmpty();
            List list = cr1Var.a;
            if (zIsEmpty) {
                f6s f6sVarE = wceVar.E();
                if (f6sVarE != null) {
                    f6sVarE.d = new br1(xq1Var, i2);
                    return;
                }
                return;
            }
            fb20 fb20Var = fb20.j;
            wceVar.F0(-253092022);
            List<qlo> list2 = list;
            ArrayList arrayList = new ArrayList(jz4.q(10, list2));
            for (qlo qloVar : list2) {
                String strD0 = uq50.d0(wceVar, mcj.U(qloVar));
                Integer numP = qej.P(qloVar);
                if (numP == null) {
                    k530.l("Required value was null.");
                    return;
                }
                arrayList.add(new b0x(strD0, cn3.o0(numP.intValue(), wceVar, 0)));
            }
            wceVar.w(false);
            tfg tfgVarC0 = isg.c0(arrayList);
            boolean z = cr1Var.c;
            qlo qloVar2 = cr1Var.b;
            Integer num = null;
            if (qloVar2 != null) {
                int iIndexOf = list.indexOf(qloVar2);
                Integer numValueOf = Integer.valueOf(iIndexOf);
                if (iIndexOf >= 0) {
                    num = numValueOf;
                }
            }
            zq1 zq1Var = xq1Var.c;
            boolean zJ = wceVar.j(zq1Var);
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (zJ || objO0 == pk5Var) {
                objO0 = new ha(0, zq1Var, zq1.class, "onAppliedOverlaysExpandClick", "onAppliedOverlaysExpandClick()V", 0, (byte) 16);
                wceVar.R0(objO0);
            }
            Function0 function0 = (Function0) ((dfh) objO0);
            int i4 = i3 & 14;
            boolean zJ2 = (i4 == 4) | wceVar.j(cr1Var);
            Object objO1 = wceVar.o0();
            if (zJ2 || objO1 == pk5Var) {
                objO1 = new o1(xq1Var, cr1Var, HttpConstants.CR);
                wceVar.R0(objO1);
            }
            Function1 function1 = (Function1) objO1;
            boolean zJ3 = (i4 == 4) | wceVar.j(cr1Var);
            Object objO2 = wceVar.o0();
            if (zJ3 || objO2 == pk5Var) {
                objO2 = new vc(xq1Var, cr1Var, b2);
                wceVar.R0(objO2);
            }
            Function2 function2 = (Function2) objO2;
            boolean z2 = i4 == 4;
            Object objO3 = wceVar.o0();
            if (z2 || objO3 == pk5Var) {
                objO3 = new u8(xq1Var, (byte) 16);
                wceVar.R0(objO3);
            }
            o7lVar2 = l7l.b;
            fb20Var.z(tfgVarC0, z, num, function0, function1, function2, (Function0) objO3, o7lVar2, wceVar, 113246208);
        } else {
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE2 = wceVar.E();
        if (f6sVarE2 != null) {
            f6sVarE2.d = new vc(xq1Var, o7lVar2, i2, (byte) 19);
        }
    }

    public static final void c(o7l o7lVar, rk5 rk5Var, int i2) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1874809940);
        int i3 = (wceVar.h(o7lVar) ? 4 : 2) | i2;
        if (wceVar.t0(i3 & 1, (i3 & 3) != 2)) {
            bx9 bx9Var = biw.a;
            vlf.c.s(false, szr.K(952320791, wceVar, new mg(o7lVar, (byte) 10)), wceVar, 48, 1);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new mg(o7lVar, i2, (byte) 11);
        }
    }

    /* JADX WARN: Code duplicated, block: B:53:0x0159  */
    /* JADX WARN: Code duplicated, block: B:59:0x0166  */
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
    public static final void d(String str, tfg tfgVar, Function2 function2, o7l o7lVar, rk5 rk5Var, int i2) {
        pk5 pk5Var;
        Object objO0;
        boolean z;
        function2.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1582107517);
        int i3 = i2 | (wceVar.h(str) ? 4 : 2) | (wceVar.h(tfgVar) ? 32 : 16) | (wceVar.j(function2) ? 256 : 128) | (wceVar.h(o7lVar) ? 2048 : 1024);
        byte b2 = 1;
        if (wceVar.t0(i3 & 1, (i3 & 1171) != 1170)) {
            int i4 = i3 & SyslogConstants.LOG_ALERT;
            Object[] objArr = i4 == 32;
            Object objO1 = wceVar.o0();
            pk5 pk5Var2 = qk5.a;
            if (objArr != false || objO1 == pk5Var2) {
                objO1 = new vl(tfgVar, b2);
                wceVar.R0(objO1);
            }
            h0p h0pVarB = k0p.b(0, 0, 3, wceVar, (Function0) objO1);
            Object[] objArr2 = i4 == 32;
            Object objO2 = wceVar.o0();
            if (objArr2 != false || objO2 == pk5Var2) {
                objO2 = b.b(0);
                wceVar.R0(objO2);
            }
            hqw hqwVar = (hqw) objO2;
            o7l o7lVarE = phw.e(o7lVar, 1.0f);
            x05 x05VarA = v05.a(al6.d, jy9.o, wceVar, 0);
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
            cpy apyVar = new apy(str);
            riy riyVar = riy.Size200;
            float f2 = y29.G;
            float f3 = y29.E;
            l7l l7lVar = l7l.b;
            boolean z2 = false;
            byte b3 = 2;
            vlfVar.y(apyVar, ut3.J0(l7lVar, f2, 0.0f, f2, f3, 2), null, null, riyVar, null, null, 0, 0, null, wceVar, 24576, 0, 1004);
            cso csoVarM = ut3.M(2, f2, 0.0f);
            int iM = h0pVarB.m();
            o7l o7lVarE2 = phw.e(l7lVar, 1.0f);
            boolean zH = wceVar.h(hqwVar);
            Object objO3 = wceVar.o0();
            if (zH) {
                pk5Var = pk5Var2;
            } else {
                pk5Var = pk5Var2;
                if (objO3 == pk5Var) {
                }
                o7l o7lVarN0 = cn3.n0(o7lVarE2, (Function1) objO3);
                if (i4 == 32) {
                    z2 = true;
                }
                objO0 = wceVar.o0();
                if (!z2 || objO0 == pk5Var) {
                    z = true;
                    objO0 = new wl(tfgVar, 1 == true ? 1 : 0);
                    wceVar.R0(objO0);
                } else {
                    z = true;
                }
                ln1.c(h0pVarB, o7lVarN0, csoVarM, null, iM, f3, null, null, false, (Function1) objO0, null, null, null, szr.K(458651898, wceVar, new nb(tfgVar, function2, hqwVar, b3)), wceVar, 0, 24576, 15304);
                wceVar = wceVar;
                ofj.v.k(h0pVarB, ut3.J0(new e0g(jy9.p), 0.0f, y29.C, 0.0f, 0.0f, 13), 0, null, null, 0.0f, 0.0f, wceVar, 0, 124);
                wceVar.w(z);
            }
            objO3 = new g32(hqwVar, (byte) 3);
            wceVar.R0(objO3);
            o7l o7lVarN1 = cn3.n0(o7lVarE2, (Function1) objO3);
            if (i4 == 32) {
                z2 = true;
            }
            objO0 = wceVar.o0();
            if (z2) {
                z = true;
                objO0 = new wl(tfgVar, 1 == true ? 1 : 0);
                wceVar.R0(objO0);
            } else {
                z = true;
                objO0 = new wl(tfgVar, 1 == true ? 1 : 0);
                wceVar.R0(objO0);
            }
            ln1.c(h0pVarB, o7lVarN1, csoVarM, null, iM, f3, null, null, false, (Function1) objO0, null, null, null, szr.K(458651898, wceVar, new nb(tfgVar, function2, hqwVar, b3)), wceVar, 0, 24576, 15304);
            wceVar = wceVar;
            ofj.v.k(h0pVarB, ut3.J0(new e0g(jy9.p), 0.0f, y29.C, 0.0f, 0.0f, 13), 0, null, null, 0.0f, 0.0f, wceVar, 0, 124);
            wceVar.w(z);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new oa((Object) str, (Object) tfgVar, (Object) function2, (Object) o7lVar, i2, (byte) 11);
        }
    }

    public static final void e(final bgg bggVar, final String str, final w5x w5xVar, final boolean z, final lf7 lf7Var, rk5 rk5Var, final int i2) {
        f6s f6sVarE;
        Function2 function2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1113619574);
        int i3 = i2 | (wceVar.h(bggVar) ? 4 : 2) | (wceVar.h(str) ? 32 : 16) | (wceVar.h(w5xVar) ? 256 : 128) | (wceVar.i(z) ? 2048 : 1024) | (wceVar.h(lf7Var) ? 16384 : 8192);
        if (wceVar.t0(i3 & 1, (i3 & 9363) != 9362)) {
            if (z) {
                if (bggVar.b.contains(qlo.CommunityWaypointsOverlay)) {
                    boolean zH = wceVar.h(((qv20) w5xVar.getValue()).e);
                    Object objO0 = wceVar.o0();
                    pk5 pk5Var = qk5.a;
                    if (zH || objO0 == pk5Var) {
                        tfg tfgVar = ((qv20) w5xVar.getValue()).e;
                        ArrayList arrayList = new ArrayList(jz4.q(10, tfgVar));
                        Iterator it = tfgVar.b.iterator();
                        while (it.hasNext()) {
                            arrayList.add(Long.valueOf(((h50) it.next()).b));
                        }
                        objO0 = isg.d0(arrayList);
                        wceVar.R0(objO0);
                    }
                    bgg bggVar2 = (bgg) objO0;
                    boolean z2 = (i3 & 14) == 4;
                    Object objO1 = wceVar.o0();
                    if (z2 || objO1 == pk5Var) {
                        objO1 = ec5.c(bggVar);
                        wceVar.R0(objO1);
                    }
                    bgg bggVar3 = (bgg) objO1;
                    boolean z3 = (57344 & i3) == 16384;
                    Object objO2 = wceVar.o0();
                    if (z3 || objO2 == pk5Var) {
                        ft4 ft4Var = new ft4(1, lf7Var, lf7.class, "onCommunityWaypointClick", "onCommunityWaypointClick(Lcom/qazaqtour/flexmap/ui/providers/mapbox/waypoints/CommunityWaypointFeatureData;)V", 0, (byte) 26);
                        wceVar.R0(ft4Var);
                        objO2 = ft4Var;
                    }
                    ec5.a(str, false, bggVar2, bggVar3, (Function1) ((dfh) objO2), wceVar, ((i3 >> 3) & 14) | 48);
                }
                f6sVarE.d = function2;
            }
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                final byte b2 = 0;
                function2 = new Function2(bggVar, str, w5xVar, z, lf7Var, i2, b2) { // from class: ri7
                    public final /* synthetic */ byte b;
                    public final /* synthetic */ bgg c;
                    public final /* synthetic */ String d;
                    public final /* synthetic */ w5x e;
                    public final /* synthetic */ boolean f;
                    public final /* synthetic */ lf7 g;

                    {
                        this.b = b2;
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        switch (this.b) {
                            case 0:
                                ((Integer) obj2).getClass();
                                int iI0 = p45.i0(1);
                                wq60.e(this.c, this.d, this.e, this.f, this.g, (rk5) obj, iI0);
                                break;
                            default:
                                ((Integer) obj2).getClass();
                                int iI1 = p45.i0(1);
                                wq60.e(this.c, this.d, this.e, this.f, this.g, (rk5) obj, iI1);
                                break;
                        }
                        return Unit.a;
                    }
                };
                f6sVarE.d = function2;
            }
            return;
        }
        wceVar.w0();
        f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            final byte b3 = 1;
            function2 = new Function2(bggVar, str, w5xVar, z, lf7Var, i2, b3) { // from class: ri7
                public final /* synthetic */ byte b;
                public final /* synthetic */ bgg c;
                public final /* synthetic */ String d;
                public final /* synthetic */ w5x e;
                public final /* synthetic */ boolean f;
                public final /* synthetic */ lf7 g;

                {
                    this.b = b3;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    switch (this.b) {
                        case 0:
                            ((Integer) obj2).getClass();
                            int iI0 = p45.i0(1);
                            wq60.e(this.c, this.d, this.e, this.f, this.g, (rk5) obj, iI0);
                            break;
                        default:
                            ((Integer) obj2).getClass();
                            int iI1 = p45.i0(1);
                            wq60.e(this.c, this.d, this.e, this.f, this.g, (rk5) obj, iI1);
                            break;
                    }
                    return Unit.a;
                }
            };
            f6sVarE.d = function2;
        }
    }

    public static final void f(final uad uadVar, final br7 br7Var, final boolean z, final boolean z2, final boolean z3, final vh7 vh7Var, final Function0 function0, final Function0 function1, final Function0 function2, final Function0 function3, final w5x w5xVar, final lf7 lf7Var, final w5x w5xVar2, final w5x w5xVar3, final boolean z4, final w5x w5xVar4, final boolean z5, final Function1 function4, final ejo ejoVar, final w5x w5xVar5, final w5x w5xVar6, final boolean z6, final Function1 function5, final boolean z7, final xq1 xq1Var, rk5 rk5Var, final int i2) {
        uadVar.getClass();
        br7Var.getClass();
        vh7Var.getClass();
        function0.getClass();
        function1.getClass();
        function2.getClass();
        function3.getClass();
        w5xVar.getClass();
        lf7Var.getClass();
        w5xVar2.getClass();
        w5xVar3.getClass();
        w5xVar4.getClass();
        function4.getClass();
        w5xVar5.getClass();
        w5xVar6.getClass();
        function5.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-2031933542);
        int i3 = i2 | (wceVar.j(uadVar) ? 4 : 2) | (wceVar.h(br7Var) ? 32 : 16) | (wceVar.i(z) ? 256 : 128) | (wceVar.i(z2) ? 2048 : 1024) | (wceVar.i(z3) ? 16384 : 8192) | (wceVar.h(vh7Var) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM) | (wceVar.j(function1) ? 8388608 : 4194304) | (wceVar.j(function2) ? 67108864 : 33554432) | (wceVar.j(function3) ? 536870912 : 268435456);
        int i4 = 146997248 | (wceVar.h(w5xVar) ? 4 : 2) | (wceVar.h(lf7Var) ? 32 : 16) | (wceVar.h(w5xVar2) ? 256 : 128) | (wceVar.h(w5xVar3) ? 2048 : 1024) | (wceVar.i(z4) ? 16384 : 8192) | (wceVar.i(z5) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288) | (wceVar.j(ejoVar) ? 67108864 : 33554432) | (wceVar.h(w5xVar5) ? 536870912 : 268435456);
        if (wceVar.t0(i3 & 1, ((i3 & 306783379) == 306783378 && (i4 & 306783379) == 306783378 && ((((((wceVar.h(w5xVar6) ? (char) 4 : (char) 2) | (wceVar.i(z6) ? ' ' : (char) 16)) | (wceVar.j(function5) ? 256 : 128)) | (wceVar.i(z7) ? 2048 : 1024)) | (wceVar.h(xq1Var) ? (char) 16384 : (char) 8192)) & 9363) == 9362) ? false : true)) {
            int i5 = i4 & SyslogConstants.LOG_ALERT;
            boolean z8 = i5 == 32;
            Object objO0 = wceVar.o0();
            boolean z9 = z8;
            pk5 pk5Var = qk5.a;
            if (z9 || objO0 == pk5Var) {
                objO0 = new h87(0, lf7Var, lf7.class, "onContextualActionMenuDismissRequest", "onContextualActionMenuDismissRequest()V", 0, (byte) 27);
                wceVar.R0(objO0);
            }
            Function0 function6 = (Function0) ((dfh) objO0);
            boolean z10 = i5 == 32;
            Object objO1 = wceVar.o0();
            if (z10 || objO1 == pk5Var) {
                objO1 = new ft4(1, lf7Var, lf7.class, "onContextActionMenuItemClick", "onContextActionMenuItemClick(Lcom/qazaqtour/byot/ui/model/contextualactionmenu/CustomRouteEditorActionMenuItem;)V", 0, (byte) 27);
                wceVar.R0(objO1);
            }
            hj30.f(w5xVar, function6, (Function1) ((dfh) objO1), szr.K(-683762377, wceVar, new Function2() { // from class: si7
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Object vi7Var;
                    cik cikVar;
                    zng zngVarI;
                    rk5 rk5Var2 = (rk5) obj;
                    int iIntValue = ((Integer) obj2).intValue();
                    wce wceVar2 = (wce) rk5Var2;
                    if (wceVar2.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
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
                        View view = (View) wceVar2.n(AndroidCompositionLocals_androidKt.f);
                        final kif kifVar = (kif) wceVar2.n(lm5.l);
                        uad uadVar2 = uadVar;
                        v9d v9dVar = uadVar2.c;
                        bad badVar = uadVar2.h;
                        uhl uhlVarU = hvo.u(v9dVar.a, wceVar2, 0);
                        uhl uhlVarT = hvo.t(badVar.g, "", null, null, null, wceVar2, 48, 14);
                        float fB0 = cn1.b0(wceVar2, dpy.c(view));
                        Object objO2 = wceVar2.o0();
                        pk5 pk5Var2 = qk5.a;
                        if (objO2 == pk5Var2) {
                            objO2 = pqw.b(new rd1(uhlVarU, (byte) 11));
                            wceVar2.R0(objO2);
                        }
                        w5x w5xVar7 = (w5x) objO2;
                        Object objO3 = wceVar2.o0();
                        if (objO3 == pk5Var2) {
                            objO3 = b.d(puq.e, vlf.t);
                            wceVar2.R0(objO3);
                        }
                        uhl uhlVar = (uhl) objO3;
                        nfd nfdVar = badVar.h;
                        Object objO4 = wceVar2.o0();
                        if (objO4 == pk5Var2) {
                            objO4 = new vf(uhlVar, (byte) 17);
                            wceVar2.R0(objO4);
                        }
                        o2o.s(nfdVar, (Function1) objO4, wceVar2, 48);
                        l8i l8iVar = (l8i) wceVar2.n(s5j.a);
                        o7l o7lVarD = phw.d(l7lVar, 1.0f);
                        WeakHashMap weakHashMap = tj20.a;
                        i530 i530VarA = mj20.a(view);
                        o7l o7lVarJ0 = ut3.J0(o7lVarD, 0.0f, 0.0f, 0.0f, cn1.b0(wceVar2, (i530VarA == null || (zngVarI = i530VarA.a.i(2)) == null) ? 0 : zngVarI.d), 7);
                        String str = (String) uhlVarT.getValue();
                        final lf7 lf7Var2 = lf7Var;
                        boolean zH = wceVar2.h(lf7Var2);
                        Object objO5 = wceVar2.o0();
                        if (zH || objO5 == pk5Var2) {
                            objO5 = new ft4(1, lf7Var2, lf7.class, "onMapPinSelected", "onMapPinSelected(Lcom/qazaqtour/shared/flexmap/android/models/layers/MapPin;)V", 0, (byte) 29);
                            wceVar2.R0(objO5);
                        }
                        dfh dfhVar = (dfh) objO5;
                        boolean zH2 = wceVar2.h(lf7Var2);
                        Object objO6 = wceVar2.o0();
                        if (zH2 || objO6 == pk5Var2) {
                            vi7 vi7Var2 = new vi7(1, lf7Var2, lf7.class, "onNewPathDrawCoordinateLine", "onNewPathDrawCoordinateLine(Ljava/util/List;)V", 0, (byte) 0);
                            wceVar2.R0(vi7Var2);
                            objO6 = vi7Var2;
                        }
                        dfh dfhVar2 = (dfh) objO6;
                        cik cikVar2 = uadVar2.p;
                        boolean zH3 = wceVar2.h(lf7Var2);
                        Object objO7 = wceVar2.o0();
                        if (zH3 || objO7 == pk5Var2) {
                            cikVar = cikVar2;
                            vi7Var = new vi7(1, lf7Var2, lf7.class, "onFeaturePinClick", "onFeaturePinClick(Lcom/qazaqtour/shared/flexmap/ui/model/FeatureData;)V", 0, (byte) 1);
                            wceVar2.R0(vi7Var);
                        } else {
                            vi7Var = objO7;
                            cikVar = cikVar2;
                        }
                        dfh dfhVar3 = (dfh) vi7Var;
                        Object objO8 = wceVar2.o0();
                        if (objO8 == pk5Var2) {
                            objO8 = new ki7(uhlVar, (byte) 0);
                            wceVar2.R0(objO8);
                        }
                        Function0 function7 = (Function0) objO8;
                        boolean zJ = wceVar2.j(uadVar2) | wceVar2.j(l8iVar) | wceVar2.e(fB0);
                        Object objO9 = wceVar2.o0();
                        if (zJ || objO9 == pk5Var2) {
                            objO9 = new li7(uadVar2, l8iVar, fB0);
                            wceVar2.R0(objO9);
                        }
                        Function0 function8 = (Function0) objO9;
                        boolean zH4 = wceVar2.h(lf7Var2) | wceVar2.j(kifVar);
                        Object objO10 = wceVar2.o0();
                        if (zH4 || objO10 == pk5Var2) {
                            final byte b2 = 0;
                            objO10 = new Function1() { // from class: mi7
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj3) {
                                    byte b3 = b2;
                                    kif kifVar2 = kifVar;
                                    lf7 lf7Var3 = lf7Var2;
                                    switch (b3) {
                                        case 0:
                                            vie vieVar = (vie) obj3;
                                            vieVar.getClass();
                                            lf7Var3.l6(vieVar);
                                            ((dfq) kifVar2).a(9);
                                            break;
                                        case 1:
                                            ztq ztqVar = (ztq) obj3;
                                            ztqVar.getClass();
                                            lf7Var3.T5(ztqVar);
                                            ((dfq) kifVar2).a(9);
                                            break;
                                        default:
                                            vie vieVar2 = (vie) obj3;
                                            vieVar2.getClass();
                                            lf7Var3.m6(vieVar2);
                                            ((dfq) kifVar2).a(0);
                                            break;
                                    }
                                    return Unit.a;
                                }
                            };
                            wceVar2.R0(objO10);
                        }
                        Function1 function9 = (Function1) objO10;
                        Function1 function10 = (Function1) dfhVar;
                        Function1 function11 = (Function1) dfhVar2;
                        Function1 function12 = (Function1) dfhVar3;
                        boolean z11 = z6;
                        boolean zI = wceVar2.i(z11);
                        Function1 function13 = function5;
                        boolean zH5 = zI | wceVar2.h(function13);
                        Object objO11 = wceVar2.o0();
                        if (zH5 || objO11 == pk5Var2) {
                            objO11 = new ni7((byte) 0, function13, z11);
                            wceVar2.R0(objO11);
                        }
                        Function1 function14 = (Function1) objO11;
                        boolean zH6 = wceVar2.h(lf7Var2) | wceVar2.j(kifVar);
                        Object objO12 = wceVar2.o0();
                        if (zH6 || objO12 == pk5Var2) {
                            final byte b3 = 1;
                            objO12 = new Function1() { // from class: mi7
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj3) {
                                    byte b4 = b3;
                                    kif kifVar2 = kifVar;
                                    lf7 lf7Var3 = lf7Var2;
                                    switch (b4) {
                                        case 0:
                                            vie vieVar = (vie) obj3;
                                            vieVar.getClass();
                                            lf7Var3.l6(vieVar);
                                            ((dfq) kifVar2).a(9);
                                            break;
                                        case 1:
                                            ztq ztqVar = (ztq) obj3;
                                            ztqVar.getClass();
                                            lf7Var3.T5(ztqVar);
                                            ((dfq) kifVar2).a(9);
                                            break;
                                        default:
                                            vie vieVar2 = (vie) obj3;
                                            vieVar2.getClass();
                                            lf7Var3.m6(vieVar2);
                                            ((dfq) kifVar2).a(0);
                                            break;
                                    }
                                    return Unit.a;
                                }
                            };
                            wceVar2.R0(objO12);
                        }
                        Function1 function15 = (Function1) objO12;
                        boolean zH7 = wceVar2.h(lf7Var2) | wceVar2.j(kifVar);
                        Object objO13 = wceVar2.o0();
                        if (zH7 || objO13 == pk5Var2) {
                            final byte b4 = 2;
                            objO13 = new Function1() { // from class: mi7
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj3) {
                                    byte b5 = b4;
                                    kif kifVar2 = kifVar;
                                    lf7 lf7Var3 = lf7Var2;
                                    switch (b5) {
                                        case 0:
                                            vie vieVar = (vie) obj3;
                                            vieVar.getClass();
                                            lf7Var3.l6(vieVar);
                                            ((dfq) kifVar2).a(9);
                                            break;
                                        case 1:
                                            ztq ztqVar = (ztq) obj3;
                                            ztqVar.getClass();
                                            lf7Var3.T5(ztqVar);
                                            ((dfq) kifVar2).a(9);
                                            break;
                                        default:
                                            vie vieVar2 = (vie) obj3;
                                            vieVar2.getClass();
                                            lf7Var3.m6(vieVar2);
                                            ((dfq) kifVar2).a(0);
                                            break;
                                    }
                                    return Unit.a;
                                }
                            };
                            wceVar2.R0(objO13);
                        }
                        gh5 gh5VarK = szr.K(-528790591, wceVar2, new oi7((byte) 0, function4, z5));
                        boolean z12 = z;
                        w5x w5xVar8 = w5xVar5;
                        w5x w5xVar9 = w5xVar6;
                        ejo ejoVar2 = ejoVar;
                        gh5 gh5VarK2 = szr.K(1443675653, wceVar2, new pi7(z12, w5xVar8, w5xVar9, lf7Var2, ejoVar2, z2, z3, vh7Var, uadVar2, z7, xq1Var, w5xVar7));
                        gh5 gh5VarK3 = szr.K(1351121380, wceVar2, new n14(br7Var, lf7Var2, kifVar, w5xVar2, ejoVar2, w5xVar3, z4, uhlVarU));
                        int i6 = uad.t;
                        bti.r(uhlVarU, function7, function1, function3, w5xVar4, str, uadVar2, function0, function8, function9, function10, function11, function12, function14, ejoVar2, o7lVarJ0, function15, (Function1) objO13, cikVar, null, null, function2, gh5VarK, gh5VarK2, gh5VarK3, wceVar2, 16777600);
                        wceVar2.w(true);
                    } else {
                        wceVar2.w0();
                    }
                    return Unit.a;
                }
            }), wceVar, (i4 & 14) | 3072);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new Function2(br7Var, z, z2, z3, vh7Var, function0, function1, function2, function3, w5xVar, lf7Var, w5xVar2, w5xVar3, z4, w5xVar4, z5, function4, ejoVar, w5xVar5, w5xVar6, z6, function5, z7, xq1Var, i2) { // from class: ti7
                public final /* synthetic */ br7 c;
                public final /* synthetic */ boolean d;
                public final /* synthetic */ boolean e;
                public final /* synthetic */ boolean f;
                public final /* synthetic */ vh7 g;
                public final /* synthetic */ Function0 h;
                public final /* synthetic */ Function0 i;
                public final /* synthetic */ Function0 j;
                public final /* synthetic */ Function0 k;
                public final /* synthetic */ w5x l;
                public final /* synthetic */ lf7 m;
                public final /* synthetic */ w5x n;
                public final /* synthetic */ w5x o;
                public final /* synthetic */ boolean p;
                public final /* synthetic */ w5x q;
                public final /* synthetic */ boolean r;
                public final /* synthetic */ Function1 s;
                public final /* synthetic */ ejo t;
                public final /* synthetic */ w5x u;
                public final /* synthetic */ w5x v;
                public final /* synthetic */ boolean w;
                public final /* synthetic */ Function1 x;
                public final /* synthetic */ boolean y;
                public final /* synthetic */ xq1 z;

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iI0 = p45.i0(1572873);
                    wq60.f(this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.p, this.q, this.r, this.s, this.t, this.u, this.v, this.w, this.x, this.y, this.z, (rk5) obj, iI0);
                    return Unit.a;
                }
            };
        }
    }

    public static final void g(rk5 rk5Var, int i2) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(2103819823);
        if (wceVar.t0(i2 & 1, i2 != 0)) {
            mx8 mx8Var = zfx.a;
            long jD = ry8.d.d(wceVar);
            zfx.b.getClass();
            owt owtVarB = pwt.b(y29.n);
            l7l l7lVar = l7l.b;
            o7l o7lVarN = yg8.n(l7lVar, jD, owtVarB);
            float f2 = y29.G;
            o7l o7lVarG0 = ut3.G0(o7lVarN, f2, y29.K);
            x05 x05VarA = v05.a(al6.d, jy9.p, wceVar, 48);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarG0);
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
            oo3.h(cn3.o0(2131231209, wceVar, 0), null, null, null, null, 0.0f, null, wceVar, 56, 124);
            e78.d(wceVar, phw.g(l7lVar, f2));
            vlf vlfVar = vlf.u;
            vlfVar.y(new bpy(R.string.explore_offline_empty_downloads_header), null, new uhy(3), null, riy.Size300, null, null, 0, 0, null, wceVar, 24576, 0, 1002);
            vlfVar.C(jwo.g(l7lVar, 8.0f, wceVar, R.string.explore_offline_empty_downloads_body), tiy.Size200, null, null, new uhy(3), null, 0, 0, null, wceVar, 48, 0, 1004);
            wceVar = wceVar;
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new l07(i2, (byte) 10);
        }
    }

    public static final void h(boolean z, boolean z2, Function1 function1, rk5 rk5Var, int i2) {
        int i3;
        function1.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-725432159);
        if ((i2 & 6) == 0) {
            i3 = (wceVar.i(z) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= wceVar.i(z2) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= wceVar.f(300) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= wceVar.j(function1) ? 2048 : 1024;
        }
        byte b2 = 1;
        if (wceVar.t0(i3 & 1, (i3 & 1171) != 1170)) {
            boolean z3 = ((i3 & SyslogConstants.LOG_ALERT) == 32) | ((i3 & 14) == 4);
            Object objO0 = wceVar.o0();
            if (z3 || objO0 == qk5.a) {
                objO0 = Boolean.valueOf(z && !z2);
                wceVar.R0(objO0);
            }
            boolean zBooleanValue = ((Boolean) objO0).booleanValue();
            j740.g(zBooleanValue, null, bpa.f(null, 3), bpa.g(uq50.o0(300, 0, null, 6), 2), null, szr.K(1447534281, wceVar, new oi7(b2, function1, zBooleanValue)), wceVar, 196992, 18);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new meb((byte) 0, i2, function1, z, z2);
        }
    }

    public static final void i(List list, rk5 rk5Var, int i2) {
        list.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-595152963);
        byte b2 = 2;
        int i3 = (wceVar.h(list) ? 4 : 2) | i2;
        if (wceVar.t0(i3 & 1, (i3 & 3) != 2)) {
            wv7.m(list, wceVar, i3 & 14);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new d01(list, i2, b2);
        }
    }

    public static final void j(rk5 rk5Var, int i2) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(171346134);
        if (wceVar.t0(i2 & 1, i2 != 0)) {
            l7l l7lVar = l7l.b;
            o7l o7lVarF0 = ut3.F0(l7lVar, 16.0f);
            idu iduVarA = hdu.a(al6.b, jy9.l, wceVar, 0);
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
            chg chgVar = chg.v;
            chgVar.f(phw.n(l7lVar, 48.0f).d(new tf20(jy9.m)), wceVar, 0);
            e78.d(wceVar, phw.r(l7lVar, 16.0f));
            x05 x05VarA = v05.a(al6.d, jy9.o, wceVar, 0);
            int iHashCode2 = Long.hashCode(wceVar.T);
            q2q q2qVarP2 = wceVar.p();
            o7l o7lVarF2 = e78.F(wceVar, l7lVar);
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
            chgVar.p(phw.g(phw.e(l7lVar, 0.6f), 24.0f), wceVar, 6);
            chgVar.p(phw.g(jwo.e(l7lVar, 8.0f, wceVar, l7lVar, 0.5f), 20.0f), wceVar, 6);
            wceVar.w(true);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new iqc(i2, (byte) 22);
        }
    }

    /* JADX WARN: Code duplicated, block: B:177:0x0278  */
    public static final void k(final o7l o7lVar, ywh ywhVar, final i6f i6fVar, final aso asoVar, final nbd nbdVar, final boolean z, final t51 t51Var, final l42 l42Var, final i42 i42Var, final Function1 function1, rk5 rk5Var, final int i2, final int i3) {
        int i4;
        int i5;
        ywh ywhVar2;
        wce wceVar;
        boolean z2;
        Object mwhVar;
        ywh ywhVar3;
        boolean z3;
        boolean z4;
        zfh zfhVar;
        o7l o7lVarE;
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(708740370);
        if ((i2 & 6) == 0) {
            i4 = (wceVar2.h(o7lVar) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= wceVar2.h(ywhVar) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i4 |= (i2 & 512) == 0 ? wceVar2.h(i6fVar) : wceVar2.j(i6fVar) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i4 |= wceVar2.h(asoVar) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i4 |= wceVar2.i(false) ? 16384 : 8192;
        }
        if ((i2 & 196608) == 0) {
            i4 |= wceVar2.i(true) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
        }
        if ((i2 & 1572864) == 0) {
            i4 |= wceVar2.h(nbdVar) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288;
        }
        if ((i2 & 12582912) == 0) {
            i4 |= wceVar2.i(z) ? 8388608 : 4194304;
        }
        if ((i2 & 100663296) == 0) {
            i4 |= wceVar2.h(t51Var) ? 67108864 : 33554432;
        }
        if ((i2 & 805306368) == 0) {
            i4 |= wceVar2.h(l42Var) ? 536870912 : 268435456;
        }
        if ((i3 & 6) == 0) {
            i5 = i3 | (wceVar2.h(i42Var) ? 4 : 2);
        } else {
            i5 = i3;
        }
        if ((i3 & 48) == 0) {
            i5 |= wceVar2.j(function1) ? 32 : 16;
        }
        if (wceVar2.t0(i4 & 1, ((i4 & 306783379) == 306783378 && (i5 & 19) == 18) ? false : true)) {
            wceVar2.y0();
            if ((i2 & 1) != 0 && !wceVar2.R()) {
                wceVar2.w0();
            }
            wceVar2.x();
            int i6 = i4 >> 3;
            int i7 = i6 & 14;
            int i8 = i7 | (i5 & SyslogConstants.LOG_ALERT);
            uhl uhlVarN0 = al6.N0(function1, wceVar2);
            int i9 = i4;
            boolean z5 = (((i8 & 14) ^ 6) > 4 && wceVar2.h(ywhVar)) || (i8 & 6) == 4;
            Object objO0 = wceVar2.o0();
            pk5 pk5Var = qk5.a;
            if (z5 || objO0 == pk5Var) {
                ofj ofjVar = ofj.w;
                dmf dmfVar = new dmf(uhlVarN0, (byte) 9);
                mxt mxtVar = pqw.a;
                objO0 = new af7(new k49(new y2e((Object) new k49(dmfVar, ofjVar), (Object) ywhVar, (byte) 28), ofjVar), w5x.class, "value", "getValue()Ljava/lang/Object;", 0, (byte) 2);
                wceVar2.R0(objO0);
            }
            zfh zfhVar2 = (zfh) objO0;
            int i10 = i7 | ((i9 >> 9) & SyslogConstants.LOG_ALERT);
            boolean z6 = ((((i10 & 14) ^ 6) > 4 && wceVar2.h(ywhVar)) || (i10 & 6) == 4) | ((((i10 & SyslogConstants.LOG_ALERT) ^ 48) > 32 && wceVar2.i(false)) || (i10 & 48) == 32);
            Object objO1 = wceVar2.o0();
            if (z6 || objO1 == pk5Var) {
                objO1 = new t1i(ywhVar);
                wceVar2.R0(objO1);
            }
            t1i t1iVar = (t1i) objO1;
            Object objO2 = wceVar2.o0();
            if (objO2 == pk5Var) {
                objO2 = isg.y(h.b, wceVar2);
                wceVar2.R0(objO2);
            }
            to6 to6Var = (to6) objO2;
            l4f l4fVar = (l4f) wceVar2.n(lm5.g);
            u4u u4uVar = !((Boolean) wceVar2.n(lm5.w)).booleanValue() ? s9x.a : null;
            int i11 = (i9 & 524272) | ((i5 << 18) & 3670016) | ((i9 >> 6) & 29360128);
            boolean z7 = ((((i11 & 896) ^ 384) > 256 && wceVar2.h(i6fVar)) || (i11 & 384) == 256) | ((((i11 & SyslogConstants.LOG_ALERT) ^ 48) > 32 && wceVar2.h(ywhVar)) || (i11 & 48) == 32) | ((((i11 & 7168) ^ 3072) > 2048 && wceVar2.h(asoVar)) || (i11 & 3072) == 2048);
            if (((57344 & i11) ^ 24576) > 16384 && wceVar2.i(false)) {
                z2 = true;
            } else if ((i11 & 24576) == 16384) {
                z2 = true;
            } else {
                z2 = false;
            }
            boolean zH = ((((i11 & 29360128) ^ 12582912) > 8388608 && wceVar2.h(l42Var)) || (i11 & 12582912) == 8388608) | z7 | z2 | ((((458752 & i11) ^ 196608) > 131072 && wceVar2.i(true)) || (i11 & 196608) == 131072) | ((((i11 & 3670016) ^ 1572864) > 1048576 && wceVar2.h(i42Var)) || (i11 & 1572864) == 1048576) | wceVar2.h(l4fVar);
            Object objO3 = wceVar2.o0();
            if (zH || objO3 == pk5Var) {
                ywhVar3 = ywhVar;
                z3 = false;
                z4 = true;
                mwhVar = new mwh(ywhVar3, asoVar, zfhVar2, i6fVar, l42Var, i42Var, to6Var, l4fVar, u4uVar);
                zfhVar = zfhVar2;
                wceVar2.R0(mwhVar);
            } else {
                mwhVar = objO3;
                zfhVar = zfhVar2;
                z3 = false;
                z4 = true;
                ywhVar3 = ywhVar;
            }
            lzh lzhVar = (lzh) mwhVar;
            lbo lboVar = lbo.Vertical;
            if (z) {
                wceVar2.F0(27281635);
                if (((i7 ^ 6) <= 4 || !wceVar2.h(ywhVar3)) && (i6 & 6) != 4) {
                    z4 = z3;
                }
                Object objO4 = wceVar2.o0();
                if (z4 || objO4 == pk5Var) {
                    objO4 = new dwh(ywhVar3);
                    wceVar2.R0(objO4);
                }
                o7lVarE = szr.E((dwh) objO4, ywhVar3.n, lboVar);
                wceVar2.w(z3);
            } else {
                wceVar2.F0(27577840);
                wceVar2.w(z3);
                o7lVarE = l7l.b;
            }
            ywhVar2 = ywhVar3;
            wceVar = wceVar2;
            oo3.j(zfhVar, nie.G(bb20.g0(o7lVar.d(ywhVar3.k).d(ywhVar3.l), zfhVar, t1iVar, lboVar, z).d(o7lVarE).d(ywhVar3.m.k), ywhVar3, lboVar, t51Var, z, nbdVar, ywhVar3.f, null), ywhVar2.o, lzhVar, wceVar, 0);
        } else {
            ywhVar2 = ywhVar;
            wceVar = wceVar2;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            final ywh ywhVar4 = ywhVar2;
            f6sVarE.d = new Function2() { // from class: jwh
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    wq60.k(o7lVar, ywhVar4, i6fVar, asoVar, nbdVar, z, t51Var, l42Var, i42Var, function1, (rk5) obj, p45.i0(i2 | 1), p45.i0(i3));
                    return Unit.a;
                }
            };
        }
    }

    public static final void l(bti btiVar, Function0 function0, o7l o7lVar, Function0 function1, rk5 rk5Var, int i2, int i3) {
        Function0 function2;
        int i4;
        o7l o7lVar2;
        btiVar.getClass();
        function0.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(965569839);
        int i5 = i2 | (wceVar.h(btiVar) ? 4 : 2) | (wceVar.j(function0) ? 32 : 16);
        int i6 = i5 | 384;
        int i7 = i3 & 8;
        if (i7 != 0) {
            i4 = i5 | 3456;
            function2 = function1;
        } else {
            function2 = function1;
            i4 = i6 | (wceVar.j(function2) ? 2048 : 1024);
        }
        if (wceVar.t0(i4 & 1, (i4 & 1171) != 1170)) {
            if (i7 != 0) {
                Object objO0 = wceVar.o0();
                if (objO0 == qk5.a) {
                    objO0 = new nei((byte) 10);
                    wceVar.R0(objO0);
                }
                function2 = (Function0) objO0;
            }
            l7l l7lVar = l7l.b;
            o7l o7lVarV = phw.v(phw.e(l7lVar, 1.0f), 3);
            owt owtVarB = pwt.b(16.0f);
            mx8 mx8Var = zfx.a;
            eo1.b(o7lVarV, owtVarB, b19.d.d(wceVar), d19.d.d(wceVar), null, 16.0f, szr.K(175352364, wceVar, new zfc(btiVar, function2, function0, (byte) 29)), wceVar, 1769472, 16);
            o7lVar2 = l7lVar;
        } else {
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        Function0 function3 = function2;
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new n49(btiVar, function0, o7lVar2, function3, i2, i3);
        }
    }

    public static final void m(w5x w5xVar, rie rieVar, lf7 lf7Var, rk5 rk5Var, int i2) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-949847798);
        int i3 = (wceVar.h(w5xVar) ? 4 : 2) | i2 | (wceVar.j(rieVar) ? 32 : 16) | (wceVar.h(lf7Var) ? 256 : 128);
        if (wceVar.t0(i3 & 1, (i3 & 147) != 146)) {
            boolean zH = wceVar.h(((qv20) w5xVar.getValue()).g) | wceVar.h(rieVar);
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (zH || objO0 == pk5Var) {
                tfg tfgVar = ((qv20) w5xVar.getValue()).g;
                ArrayList arrayList = new ArrayList();
                for (Object obj : tfgVar.b) {
                    it20 it20Var = (it20) obj;
                    if (!it20Var.e) {
                        if (rieVar != null ? rieVar.b(it20Var.b) : true) {
                        }
                    }
                    arrayList.add(obj);
                }
                ArrayList arrayList2 = new ArrayList(jz4.q(10, arrayList));
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    arrayList2.add(isi.X((it20) it.next()));
                }
                objO0 = isg.c0(arrayList2);
                wceVar.R0(objO0);
            }
            tfg tfgVar2 = (tfg) objO0;
            boolean zH2 = wceVar.h(((qv20) w5xVar.getValue()).h);
            Object objO1 = wceVar.o0();
            if (zH2 || objO1 == pk5Var) {
                it20 it20Var2 = ((qv20) w5xVar.getValue()).h;
                objO1 = it20Var2 != null ? new n9g(isi.X(it20Var2).i) : null;
                wceVar.R0(objO1);
            }
            swi.r(tfgVar2, (n9g) objO1, lf7Var, wceVar, (i3 & 896) | 3072);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new x87(w5xVar, rieVar, lf7Var, i2, (byte) 1);
        }
    }

    public static final void n(si8 si8Var) {
        oi8 oi8Var = oi8.a;
        si8Var.a("tooltip", "Dynamic tooltip ID", oi8Var);
        si8Var.a("gtm-campaign", "GTM campaign tooltip ID", oi8Var);
    }

    public static final void o(si8 si8Var) {
        si8Var.a("iam", "", oi8.a);
    }

    public static void p(TextInputLayout textInputLayout, CheckableImageButton checkableImageButton, ColorStateList colorStateList, PorterDuff.Mode mode) {
        Drawable drawable = checkableImageButton.getDrawable();
        if (drawable != null) {
            drawable = drawable.mutate();
            if (colorStateList == null || !colorStateList.isStateful()) {
                drawable.setTintList(colorStateList);
            } else {
                int[] drawableState = textInputLayout.getDrawableState();
                int[] drawableState2 = checkableImageButton.getDrawableState();
                int length = drawableState.length;
                int[] iArrCopyOf = Arrays.copyOf(drawableState, drawableState.length + drawableState2.length);
                System.arraycopy(drawableState2, 0, iArrCopyOf, length, drawableState2.length);
                drawable.setTintList(ColorStateList.valueOf(colorStateList.getColorForState(iArrCopyOf, colorStateList.getDefaultColor())));
            }
            if (mode != null) {
                drawable.setTintMode(mode);
            }
        }
        if (checkableImageButton.getDrawable() != drawable) {
            checkableImageButton.setImageDrawable(drawable);
        }
    }

    public static final pi8 q(si8 si8Var) {
        si8Var.getClass();
        return si8.b("true", "false");
    }

    public static final jtg r(String str, String str2) {
        jtg jtgVar = new jtg();
        jtgVar.b = htg.AnrReport;
        Context contextA = y8c.a();
        String str3 = null;
        try {
            PackageInfo packageInfo = contextA.getPackageManager().getPackageInfo(contextA.getPackageName(), 0);
            if (packageInfo != null) {
                str3 = packageInfo.versionName;
            }
        } catch (PackageManager.NameNotFoundException unused) {
        }
        jtgVar.d = str3;
        jtgVar.e = str;
        jtgVar.f = str2;
        Long lValueOf = Long.valueOf(System.currentTimeMillis() / 1000);
        jtgVar.g = lValueOf;
        StringBuffer stringBuffer = new StringBuffer("anr_log_");
        stringBuffer.append(String.valueOf(lValueOf));
        stringBuffer.append(".json");
        String string = stringBuffer.toString();
        string.getClass();
        jtgVar.a = string;
        return jtgVar;
    }

    public static final jtg s(Throwable th, htg htgVar) {
        String str;
        String string;
        htgVar.getClass();
        jtg jtgVar = new jtg();
        jtgVar.b = htgVar;
        Context contextA = y8c.a();
        String string2 = null;
        Throwable th2 = null;
        try {
            PackageInfo packageInfo = contextA.getPackageManager().getPackageInfo(contextA.getPackageName(), 0);
            str = packageInfo == null ? null : packageInfo.versionName;
        } catch (PackageManager.NameNotFoundException unused) {
        }
        jtgVar.d = str;
        if (th == null) {
            string = null;
        } else {
            string = th.getCause() == null ? th.toString() : String.valueOf(th.getCause());
        }
        jtgVar.e = string;
        if (th != null) {
            JSONArray jSONArray = new JSONArray();
            while (th != null && th != th2) {
                StackTraceElement[] stackTrace = th.getStackTrace();
                stackTrace.getClass();
                int length = stackTrace.length;
                int i2 = 0;
                while (i2 < length) {
                    StackTraceElement stackTraceElement = stackTrace[i2];
                    i2++;
                    jSONArray.put(stackTraceElement.toString());
                }
                th2 = th;
                th = th.getCause();
            }
            string2 = jSONArray.toString();
        }
        jtgVar.f = string2;
        Long lValueOf = Long.valueOf(System.currentTimeMillis() / 1000);
        jtgVar.g = lValueOf;
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(htgVar.getLogPrefix());
        stringBuffer.append(String.valueOf(lValueOf));
        stringBuffer.append(".json");
        String string3 = stringBuffer.toString();
        string3.getClass();
        jtgVar.a = string3;
        return jtgVar;
    }

    public static long t() {
        return xgh.u;
    }

    public static long u() {
        return xgh.h;
    }

    public static long v() {
        return xgh.e;
    }

    public static long w() {
        return xgh.f;
    }

    public static long x() {
        return xgh.g;
    }

    public static long y() {
        return xgh.d;
    }

    public static final String z(ji8 ji8Var) {
        LinkedHashMap linkedHashMap = ji8Var.c;
        String str = (String) linkedHashMap.get("gtm-campaign");
        return str == null ? (String) linkedHashMap.get("tooltip") : str;
    }
}
