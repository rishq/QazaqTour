package defpackage;

import android.accessibilityservice.AccessibilityServiceInfo;
import android.content.res.Resources;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Region;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Parcelable;
import android.os.SystemClock;
import android.os.Trace;
import android.util.Log;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import ch.qos.logback.classic.Level;
import com.qazaqtour.qazaqtour.R;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class g41 extends m7 implements View.OnAttachStateChangeListener, AccessibilityManager.AccessibilityStateChangeListener, AccessibilityManager.TouchExplorationStateChangeListener {
    public static final igl O = iug.b(R.id.accessibility_custom_action_0, R.id.accessibility_custom_action_1, R.id.accessibility_custom_action_2, R.id.accessibility_custom_action_3, R.id.accessibility_custom_action_4, R.id.accessibility_custom_action_5, R.id.accessibility_custom_action_6, R.id.accessibility_custom_action_7, R.id.accessibility_custom_action_8, R.id.accessibility_custom_action_9, R.id.accessibility_custom_action_10, R.id.accessibility_custom_action_11, R.id.accessibility_custom_action_12, R.id.accessibility_custom_action_13, R.id.accessibility_custom_action_14, R.id.accessibility_custom_action_15, R.id.accessibility_custom_action_16, R.id.accessibility_custom_action_17, R.id.accessibility_custom_action_18, R.id.accessibility_custom_action_19, R.id.accessibility_custom_action_20, R.id.accessibility_custom_action_21, R.id.accessibility_custom_action_22, R.id.accessibility_custom_action_23, R.id.accessibility_custom_action_24, R.id.accessibility_custom_action_25, R.id.accessibility_custom_action_26, R.id.accessibility_custom_action_27, R.id.accessibility_custom_action_28, R.id.accessibility_custom_action_29, R.id.accessibility_custom_action_30, R.id.accessibility_custom_action_31);
    public jgl A;
    public final kgl B;
    public final hgl C;
    public final hgl D;
    public final String E;
    public final String F;
    public final c9j G;
    public final jgl H;
    public div I;
    public boolean J;
    public final hgl K;
    public final z1 L;
    public final ArrayList M;
    public final f41 N;
    public final a41 e;
    public int f = Level.ALL_INT;
    public final f41 g = new f41(this, 0);
    public final AccessibilityManager h;
    public long i;
    public List j;
    public final b41 k;
    public int l;
    public int m;
    public b8 n;
    public b8 o;
    public boolean p;
    public final jgl q;
    public final jgl r;
    public final yvw s;
    public final yvw t;
    public int u;
    public Integer v;
    public final o52 w;
    public final sm3 x;
    public boolean y;
    public c41 z;

    public g41(a41 a41Var) {
        this.e = a41Var;
        Object systemService = a41Var.getContext().getSystemService("accessibility");
        systemService.getClass();
        this.h = (AccessibilityManager) systemService;
        this.i = 100L;
        new Handler(Looper.getMainLooper());
        this.k = new b41(this);
        this.l = Level.ALL_INT;
        this.m = Level.ALL_INT;
        this.q = new jgl();
        this.r = new jgl();
        this.s = new yvw(0);
        this.t = new yvw(0);
        this.u = -1;
        this.w = new o52(0);
        byte b = 1;
        this.x = ut3.I(1, null, null, 6);
        this.y = true;
        jgl jglVar = lug.a;
        jglVar.getClass();
        this.A = jglVar;
        this.B = new kgl();
        this.C = new hgl();
        this.D = new hgl();
        this.E = "android.view.accessibility.extra.EXTRA_DATA_TEST_TRAVERSALBEFORE_VAL";
        this.F = "android.view.accessibility.extra.EXTRA_DATA_TEST_TRAVERSALAFTER_VAL";
        this.G = new c9j((byte) 18);
        this.H = new jgl();
        this.I = new div(a41Var.getSemanticsOwner().a(), jglVar);
        this.K = fug.a();
        a41Var.addOnAttachStateChangeListener(this);
        this.L = new z1(this, b);
        this.M = new ArrayList();
        this.N = new f41(this, b);
    }

    public static /* synthetic */ void E(g41 g41Var, int i, int i2, Integer num, int i3) {
        if ((i3 & 4) != 0) {
            num = null;
        }
        g41Var.D(i, i2, num, null);
    }

    public static Rect L(p45 p45Var, float f, float f2) {
        if (!(p45Var instanceof jeo) && !(p45Var instanceof keo)) {
            return null;
        }
        zis zisVarJ = p45Var.J();
        return new Rect((int) (zisVarJ.a + f), (int) (zisVarJ.b + f2), (int) (zisVarJ.c + f), (int) (zisVarJ.d + f2));
    }

    public static float[] N(p45 p45Var) {
        if (!(p45Var instanceof keo)) {
            return null;
        }
        jwt jwtVar = ((keo) p45Var).i;
        long j = jwtVar.h;
        long j2 = jwtVar.g;
        long j3 = jwtVar.f;
        long j4 = jwtVar.e;
        return new float[]{Float.intBitsToFloat((int) (j4 >> 32)), Float.intBitsToFloat((int) (j4 & 4294967295L)), Float.intBitsToFloat((int) (j3 >> 32)), Float.intBitsToFloat((int) (j3 & 4294967295L)), Float.intBitsToFloat((int) (j2 >> 32)), Float.intBitsToFloat((int) (j2 & 4294967295L)), Float.intBitsToFloat((int) (j >> 32)), Float.intBitsToFloat((int) (j & 4294967295L))};
    }

    public static Region O(p45 p45Var, float f, float f2) {
        if (p45Var instanceof ieo) {
            ieo ieoVar = (ieo) p45Var;
            zis zisVarI = ieoVar.J().i(f, f2);
            Region region = new Region(new Rect((int) (zisVarI.a + 0.0f), (int) (zisVarI.b + 0.0f), (int) (zisVarI.c + 0.0f), (int) (zisVarI.d + 0.0f)));
            Region region2 = new Region();
            v71 v71Var = ieoVar.i;
            if (v71Var instanceof v71) {
                Path path = v71Var.a;
                path.offset(f, f2);
                region2.setPath(path, region);
                return region2;
            }
            k530.o("Unable to obtain android.graphics.Path");
        }
        return null;
    }

    public static CharSequence P(CharSequence charSequence) {
        if (charSequence.length() != 0) {
            int i = 100000;
            if (charSequence.length() > 100000) {
                if (Character.isHighSurrogate(charSequence.charAt(99999)) && Character.isLowSurrogate(charSequence.charAt(100000))) {
                    i = 99999;
                }
                CharSequence charSequenceSubSequence = charSequence.subSequence(0, i);
                charSequenceSubSequence.getClass();
                return charSequenceSubSequence;
            }
        }
        return charSequence;
    }

    public static String t(civ civVar) {
        vf1 vf1Var;
        if (civVar != null) {
            whv whvVar = civVar.d;
            nhl nhlVar = whvVar.b;
            liv livVar = hiv.a;
            if (nhlVar.c(livVar)) {
                return ioi.b(62, ",", (List) whvVar.k(livVar), null);
            }
            liv livVar2 = hiv.G;
            if (nhlVar.c(livVar2)) {
                vf1 vf1Var2 = (vf1) eo1.y(whvVar, livVar2);
                if (vf1Var2 != null) {
                    return vf1Var2.c;
                }
            } else {
                Object objG = nhlVar.g(hiv.C);
                if (objG == null) {
                    objG = null;
                }
                List list = (List) objG;
                if (list != null && (vf1Var = (vf1) CollectionsKt.firstOrNull(list)) != null) {
                    return vf1Var.c;
                }
            }
        }
        return null;
    }

    public static final boolean x(byu byuVar, float f) {
        Function0 function0 = byuVar.a;
        if (f >= 0.0f || ((Number) function0.invoke()).floatValue() <= 0.0f) {
            return f > 0.0f && ((Number) function0.invoke()).floatValue() < ((Number) byuVar.b.invoke()).floatValue();
        }
        return true;
    }

    public static final boolean y(byu byuVar) {
        Function0 function0 = byuVar.a;
        if (((Number) function0.invoke()).floatValue() > 0.0f) {
            return true;
        }
        ((Number) function0.invoke()).floatValue();
        ((Number) byuVar.b.invoke()).floatValue();
        return false;
    }

    public static final boolean z(byu byuVar) {
        Function0 function0 = byuVar.a;
        if (((Number) function0.invoke()).floatValue() < ((Number) byuVar.b.invoke()).floatValue()) {
            return true;
        }
        ((Number) function0.invoke()).floatValue();
        return false;
    }

    public final int A(int i) {
        if (i == this.e.getSemanticsOwner().a().f) {
            return -1;
        }
        return i;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x008b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:28:0x008d A[LOOP:1: B:15:0x0051->B:28:0x008d, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:44:0x0090 A[EDGE_INSN: B:44:0x0090->B:29:0x0090 BREAK  A[LOOP:1: B:15:0x0051->B:28:0x008d], SYNTHETIC] */
    public final void B(civ civVar, div divVar) {
        int[] iArr = tug.a;
        kgl kglVar = new kgl();
        List listJ = civ.j(4, civVar);
        bvh bvhVar = civVar.c;
        int size = listJ.size();
        for (int i = 0; i < size; i++) {
            civ civVar2 = (civ) listJ.get(i);
            kug kugVarS = s();
            int i2 = civVar2.f;
            if (kugVarS.a(i2)) {
                if (!divVar.a().c(i2)) {
                    w(bvhVar);
                    return;
                }
                kglVar.a(i2);
            }
        }
        kgl kglVarA = divVar.a();
        int[] iArr2 = kglVarA.b;
        long[] jArr = kglVarA.a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i3 = 0;
            while (true) {
                long j = jArr[i3];
                if ((((~j) << 7) & j & (-9187201950435737472L)) == -9187201950435737472L) {
                    if (i3 != length) {
                        break;
                        break;
                    }
                    i3++;
                } else {
                    int i4 = 8 - ((~(i3 - length)) >>> 31);
                    for (int i5 = 0; i5 < i4; i5++) {
                        if ((255 & j) < 128 && !kglVar.c(iArr2[(i3 << 3) + i5])) {
                            w(bvhVar);
                            return;
                        }
                        j >>= 8;
                    }
                    if (i4 != 8) {
                        break;
                    } else if (i3 != length) {
                        break;
                    } else {
                        i3++;
                    }
                }
            }
        }
        List listJ2 = civ.j(4, civVar);
        int size2 = listJ2.size();
        for (int i6 = 0; i6 < size2; i6++) {
            civ civVar3 = (civ) listJ2.get(i6);
            div divVar2 = (div) this.H.b(civVar3.f);
            if (divVar2 != null && s().a(civVar3.f)) {
                B(civVar3, divVar2);
            }
        }
    }

    public final boolean C(AccessibilityEvent accessibilityEvent) {
        if (!v()) {
            return false;
        }
        if (accessibilityEvent.getEventType() == 2048 || accessibilityEvent.getEventType() == 32768) {
            this.p = true;
        }
        try {
            return ((Boolean) this.g.invoke(accessibilityEvent)).booleanValue();
        } finally {
            this.p = false;
        }
    }

    public final boolean D(int i, int i2, Integer num, List list) {
        if (i == Integer.MIN_VALUE || !v()) {
            return false;
        }
        AccessibilityEvent accessibilityEventO = o(i, i2);
        if (num != null) {
            accessibilityEventO.setContentChangeTypes(num.intValue());
        }
        if (list != null) {
            accessibilityEventO.setContentDescription(ioi.b(62, ",", list, null));
        }
        return C(accessibilityEventO);
    }

    public final void F(int i, int i2, String str) {
        AccessibilityEvent accessibilityEventO = o(A(i), 32);
        accessibilityEventO.setContentChangeTypes(i2);
        if (str != null) {
            accessibilityEventO.getText().add(str);
        }
        C(accessibilityEventO);
    }

    public final void G(int i) {
        c41 c41Var = this.z;
        if (c41Var != null) {
            if (i != c41Var.d().f) {
                return;
            }
            if (SystemClock.uptimeMillis() - c41Var.f() <= 1000) {
                AccessibilityEvent accessibilityEventO = o(A(c41Var.d().f), 131072);
                accessibilityEventO.setFromIndex(c41Var.b());
                accessibilityEventO.setToIndex(c41Var.e());
                accessibilityEventO.setAction(c41Var.a());
                accessibilityEventO.setMovementGranularity(c41Var.c());
                accessibilityEventO.getText().add(t(c41Var.d()));
                C(accessibilityEventO);
            }
        }
        this.z = null;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x024e  */
    /* JADX WARN: Code duplicated, block: B:105:0x0275  */
    /* JADX WARN: Code duplicated, block: B:107:0x0283  */
    /* JADX WARN: Code duplicated, block: B:108:0x0297  */
    /* JADX WARN: Code duplicated, block: B:110:0x02a6  */
    /* JADX WARN: Code duplicated, block: B:112:0x02ae  */
    /* JADX WARN: Code duplicated, block: B:115:0x02bb  */
    /* JADX WARN: Code duplicated, block: B:119:0x02c7  */
    /* JADX WARN: Code duplicated, block: B:122:0x02d8  */
    /* JADX WARN: Code duplicated, block: B:124:0x02dc  */
    /* JADX WARN: Code duplicated, block: B:128:0x02e5  */
    /* JADX WARN: Code duplicated, block: B:131:0x02f2 A[LOOP:4: B:126:0x02e1->B:131:0x02f2, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:136:0x0300  */
    /* JADX WARN: Code duplicated, block: B:139:0x0314 A[LOOP:5: B:134:0x02fc->B:139:0x0314, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:143:0x033f A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:146:0x0345  */
    /* JADX WARN: Code duplicated, block: B:148:0x0348 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:151:0x034e  */
    /* JADX WARN: Code duplicated, block: B:153:0x0351 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:156:0x0378  */
    /* JADX WARN: Code duplicated, block: B:159:0x0396 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:162:0x039c  */
    /* JADX WARN: Code duplicated, block: B:165:0x03c3  */
    /* JADX WARN: Code duplicated, block: B:166:0x03d9  */
    /* JADX WARN: Code duplicated, block: B:168:0x03eb  */
    /* JADX WARN: Code duplicated, block: B:170:0x03f3  */
    /* JADX WARN: Code duplicated, block: B:176:0x043b  */
    /* JADX WARN: Code duplicated, block: B:178:0x0445  */
    /* JADX WARN: Code duplicated, block: B:230:0x0558  */
    /* JADX WARN: Code duplicated, block: B:233:0x0566  */
    /* JADX WARN: Code duplicated, block: B:236:0x0574  */
    /* JADX WARN: Code duplicated, block: B:237:0x0576  */
    /* JADX WARN: Code duplicated, block: B:264:0x0648  */
    /* JADX WARN: Code duplicated, block: B:283:0x02fb A[EDGE_INSN: B:283:0x02fb->B:133:0x02fb BREAK  A[LOOP:4: B:126:0x02e1->B:131:0x02f2], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:284:0x02f9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:285:0x0317 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:286:0x0319 A[EDGE_INSN: B:286:0x0319->B:141:0x0319 BREAK  A[LOOP:5: B:134:0x02fc->B:139:0x0314], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:41:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:43:0x0104  */
    /* JADX WARN: Code duplicated, block: B:47:0x011c  */
    /* JADX WARN: Code duplicated, block: B:49:0x0124  */
    /* JADX WARN: Code duplicated, block: B:51:0x0137  */
    /* JADX WARN: Code duplicated, block: B:53:0x013d  */
    /* JADX WARN: Code duplicated, block: B:55:0x0145  */
    /* JADX WARN: Code duplicated, block: B:56:0x0158  */
    /* JADX WARN: Code duplicated, block: B:58:0x0164  */
    /* JADX WARN: Code duplicated, block: B:62:0x018a  */
    /* JADX WARN: Code duplicated, block: B:64:0x0192  */
    /* JADX WARN: Code duplicated, block: B:65:0x01a2  */
    /* JADX WARN: Code duplicated, block: B:67:0x01aa  */
    /* JADX WARN: Code duplicated, block: B:68:0x01bb  */
    /* JADX WARN: Code duplicated, block: B:70:0x01c6  */
    /* JADX WARN: Code duplicated, block: B:72:0x01ce  */
    /* JADX WARN: Code duplicated, block: B:75:0x01d3  */
    /* JADX WARN: Code duplicated, block: B:76:0x01dc  */
    /* JADX WARN: Code duplicated, block: B:80:0x01e6  */
    /* JADX WARN: Code duplicated, block: B:83:0x01ef  */
    /* JADX WARN: Code duplicated, block: B:85:0x020d  */
    /* JADX WARN: Code duplicated, block: B:88:0x0219  */
    /* JADX WARN: Code duplicated, block: B:91:0x022c  */
    /* JADX WARN: Code duplicated, block: B:94:0x0232  */
    /* JADX WARN: Code duplicated, block: B:95:0x0237  */
    /* JADX WARN: Code duplicated, block: B:97:0x023a  */
    /* JADX WARN: Code duplicated, block: B:99:0x0241  */
    public final void H(kug kugVar) {
        Integer num;
        Integer num2;
        ArrayList arrayList;
        int[] iArr;
        long[] jArr;
        int i;
        Integer num3;
        Integer num4;
        ArrayList arrayList2;
        int[] iArr2;
        long[] jArr2;
        int i2;
        int i3;
        civ civVar;
        boolean z;
        int i4;
        boolean z2;
        boolean z3;
        int i5;
        int i6;
        whv whvVar;
        long j;
        int i7;
        int i8;
        Integer num5;
        boolean z4;
        liv livVar;
        liv livVar2;
        liv livVar3;
        String str;
        Integer num6;
        liv livVar4;
        int i9;
        oyu oyuVarL;
        Object objG;
        Object objG2;
        b4e b4eVar;
        int i10;
        vf1 vf1Var;
        String str2;
        Integer num7;
        whv whvVar2;
        vf1 vf1Var2;
        CharSequence charSequence;
        whv whvVar3;
        CharSequence charSequenceP;
        int length;
        int length2;
        int i11;
        Integer num8;
        int i12;
        int i13;
        int i14;
        boolean zC;
        boolean z5;
        boolean z6;
        AccessibilityEvent accessibilityEventP;
        Object objG3;
        put putVar;
        Object objG4;
        Object obj;
        AccessibilityEvent accessibilityEventO;
        Object objG5;
        String strB;
        Object objG6;
        List list;
        String strB2;
        String str3;
        boolean zC2;
        int i15;
        Object objG7;
        kug kugVar2 = kugVar;
        Integer num9 = 64;
        ArrayList arrayList3 = this.M;
        ArrayList arrayList4 = new ArrayList(arrayList3);
        arrayList3.clear();
        int[] iArr3 = kugVar2.b;
        long[] jArr3 = kugVar2.a;
        int i16 = 2;
        int length3 = jArr3.length - 2;
        int i17 = 0;
        Integer num10 = 0;
        if (length3 < 0) {
            return;
        }
        int i18 = 0;
        while (true) {
            long j2 = jArr3[i18];
            int i19 = i16;
            int i20 = length3;
            if ((((~j2) << 7) & j2 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i21 = 8;
                int i22 = 8 - ((~(i18 - i20)) >>> 31);
                long j3 = j2;
                int i23 = i17;
                while (i23 < i22) {
                    if ((j3 & 255) < 128) {
                        int i24 = iArr3[(i18 << 3) + i23];
                        div divVar = (div) this.H.b(i24);
                        if (divVar == null) {
                            i = i23;
                            num3 = num10;
                            num4 = num9;
                            arrayList2 = arrayList4;
                            iArr2 = iArr3;
                            jArr2 = jArr3;
                            i2 = i21;
                            i3 = i22;
                        } else {
                            eiv eivVar = (eiv) kugVar2.b(i24);
                            civ civVarB = eivVar != null ? eivVar.b() : null;
                            if (civVarB == null) {
                                throw u.y("no value for specified key");
                            }
                            bvh bvhVar = civVarB.c;
                            whv whvVar4 = civVarB.d;
                            int i25 = i21;
                            int i26 = civVarB.f;
                            nhl nhlVar = whvVar4.b;
                            iArr2 = iArr3;
                            Object[] objArr = nhlVar.b;
                            Object[] objArr2 = nhlVar.c;
                            long[] jArr4 = nhlVar.a;
                            i = i23;
                            int length4 = jArr4.length - 2;
                            if (length4 >= 0) {
                                jArr2 = jArr3;
                                z2 = false;
                                int i27 = 0;
                                while (true) {
                                    long j4 = jArr4[i27];
                                    int i28 = i26;
                                    i3 = i22;
                                    if ((((~j4) << 7) & j4 & (-9187201950435737472L)) != -9187201950435737472L) {
                                        int i29 = 8 - ((~(i27 - length4)) >>> 31);
                                        int i30 = 0;
                                        while (i30 < i29) {
                                            if ((j4 & 255) < 128) {
                                                int i31 = (i27 << 3) + i30;
                                                Object obj2 = objArr[i31];
                                                i8 = length4;
                                                Object obj3 = objArr2[i31];
                                                j = j4;
                                                liv livVar5 = (liv) obj2;
                                                liv livVar6 = hiv.v;
                                                if (Intrinsics.f(livVar5, livVar6)) {
                                                    i7 = i30;
                                                } else {
                                                    i7 = i30;
                                                    if (!Intrinsics.f(livVar5, hiv.w)) {
                                                        z4 = false;
                                                    }
                                                    if (z4) {
                                                        livVar = hiv.d;
                                                        if (Intrinsics.f(livVar5, livVar)) {
                                                            obj3.getClass();
                                                            str3 = (String) obj3;
                                                            zC2 = divVar.b().b.c(livVar);
                                                            i15 = i25;
                                                            if (zC2) {
                                                                F(i24, i15, str3);
                                                            }
                                                            Unit unit = Unit.a;
                                                        } else if (Intrinsics.f(livVar5, hiv.b)) {
                                                            E(this, A(i24), 2048, num9, 8);
                                                            E(this, A(i24), 2048, num10, 8);
                                                        } else {
                                                            arrayList4 = arrayList4;
                                                            if (Intrinsics.f(livVar5, hiv.K)) {
                                                                E(this, A(i24), 2048, 8192, 8);
                                                                E(this, A(i24), 2048, num10, 8);
                                                            } else if (Intrinsics.f(livVar5, hiv.M)) {
                                                                E(this, A(i24), 2048, 3072, 8);
                                                            } else if (Intrinsics.f(livVar5, hiv.c)) {
                                                                E(this, A(i24), 2048, num9, 8);
                                                                E(this, A(i24), 2048, num10, 8);
                                                            } else {
                                                                livVar2 = hiv.J;
                                                                if (Intrinsics.f(livVar5, livVar2)) {
                                                                    objG3 = nhlVar.g(hiv.z);
                                                                    if (objG3 == null) {
                                                                        objG3 = null;
                                                                    }
                                                                    putVar = (put) objG3;
                                                                    if (putVar == null && putVar.a == 4) {
                                                                        objG4 = nhlVar.g(livVar2);
                                                                        if (objG4 == null) {
                                                                            objG4 = null;
                                                                        }
                                                                        if (Intrinsics.f(objG4, Boolean.TRUE)) {
                                                                            accessibilityEventO = o(A(i24), 4);
                                                                            civ civVar2 = new civ(civVarB.a, true, bvhVar, whvVar4);
                                                                            objG5 = civVar2.k().b.g(hiv.a);
                                                                            if (objG5 == null) {
                                                                                objG5 = null;
                                                                            }
                                                                            List list2 = (List) objG5;
                                                                            strB = list2 != null ? ioi.b(62, ",", list2, null) : null;
                                                                            objG6 = civVar2.k().b.g(hiv.C);
                                                                            if (objG6 == null) {
                                                                                objG6 = null;
                                                                            }
                                                                            list = (List) objG6;
                                                                            obj = null;
                                                                            if (list != null) {
                                                                                strB2 = ioi.b(62, ",", list, null);
                                                                            } else {
                                                                                strB2 = null;
                                                                            }
                                                                            if (strB != null) {
                                                                                accessibilityEventO.setContentDescription(strB);
                                                                                Unit unit2 = Unit.a;
                                                                            }
                                                                            if (strB2 != null) {
                                                                                accessibilityEventO.getText().add(strB2);
                                                                            }
                                                                            C(accessibilityEventO);
                                                                        } else {
                                                                            obj = null;
                                                                            E(this, A(i24), 2048, num10, 8);
                                                                        }
                                                                    } else {
                                                                        obj = null;
                                                                        E(this, A(i24), 2048, num9, 8);
                                                                        E(this, A(i24), 2048, num10, 8);
                                                                    }
                                                                } else {
                                                                    civVarB = civVarB;
                                                                    if (Intrinsics.f(livVar5, hiv.a)) {
                                                                        int iA = A(i24);
                                                                        obj3.getClass();
                                                                        D(iA, 2048, 4, (List) obj3);
                                                                    } else {
                                                                        livVar3 = hiv.G;
                                                                        str = "";
                                                                        if (Intrinsics.f(livVar5, livVar3)) {
                                                                            if (nhlVar.c(vhv.k)) {
                                                                                vf1Var2 = (vf1) eo1.y(divVar.b(), livVar3);
                                                                                if (vf1Var2 == null) {
                                                                                    vf1Var2 = "";
                                                                                }
                                                                                charSequence = (vf1) eo1.y(whvVar4, livVar3);
                                                                                if (charSequence == null) {
                                                                                    charSequence = "";
                                                                                }
                                                                                whvVar3 = whvVar4;
                                                                                charSequenceP = P(charSequence);
                                                                                length = vf1Var2.length();
                                                                                length2 = charSequence.length();
                                                                                if (length > length2) {
                                                                                    i11 = length2;
                                                                                } else {
                                                                                    i11 = length;
                                                                                }
                                                                                num8 = num10;
                                                                                i12 = 0;
                                                                                while (true) {
                                                                                    num9 = num9;
                                                                                    if (i12 < i11) {
                                                                                        whvVar2 = whvVar3;
                                                                                        break;
                                                                                    }
                                                                                    whvVar2 = whvVar3;
                                                                                    if (vf1Var2.charAt(i12) != charSequence.charAt(i12)) {
                                                                                        break;
                                                                                    }
                                                                                    i12++;
                                                                                    whvVar3 = whvVar2;
                                                                                    num9 = num9;
                                                                                }
                                                                                i13 = 0;
                                                                                while (true) {
                                                                                    if (i13 < i11 - i12) {
                                                                                        i14 = i13;
                                                                                        break;
                                                                                    }
                                                                                    i14 = i13;
                                                                                    if (vf1Var2.charAt((length - 1) - i13) != charSequence.charAt((length2 - 1) - i14)) {
                                                                                        break;
                                                                                    } else {
                                                                                        i13 = i14 + 1;
                                                                                    }
                                                                                }
                                                                                int i32 = (length - i14) - i12;
                                                                                int i33 = (length2 - i14) - i12;
                                                                                whv whvVarB = divVar.b();
                                                                                liv livVar7 = hiv.L;
                                                                                boolean zC3 = whvVarB.b.c(livVar7);
                                                                                boolean zC4 = nhlVar.c(livVar7);
                                                                                zC = divVar.b().b.c(hiv.G);
                                                                                if (zC || zC3 || !zC4) {
                                                                                    z5 = false;
                                                                                } else {
                                                                                    z5 = true;
                                                                                }
                                                                                if (zC || !zC3 || zC4) {
                                                                                    z6 = false;
                                                                                } else {
                                                                                    z6 = true;
                                                                                }
                                                                                if (!z5 || z6) {
                                                                                    i24 = i24;
                                                                                    num7 = num8;
                                                                                    accessibilityEventP = p(A(i24), num7, num8, Integer.valueOf(length2), charSequenceP);
                                                                                } else {
                                                                                    AccessibilityEvent accessibilityEventO2 = o(A(i24), 16);
                                                                                    accessibilityEventO2.setFromIndex(i12);
                                                                                    accessibilityEventO2.setRemovedCount(i32);
                                                                                    accessibilityEventO2.setAddedCount(i33);
                                                                                    accessibilityEventO2.setBeforeText(vf1Var2);
                                                                                    accessibilityEventO2.getText().add(charSequenceP);
                                                                                    accessibilityEventP = accessibilityEventO2;
                                                                                    num7 = num8;
                                                                                    i24 = i24;
                                                                                }
                                                                                accessibilityEventP.setClassName("android.widget.EditText");
                                                                                C(accessibilityEventP);
                                                                                if (z5 || z6) {
                                                                                    long j5 = ((tny) whvVar2.k(hiv.H)).a;
                                                                                    accessibilityEventP.setFromIndex((int) (j5 >> 32));
                                                                                    accessibilityEventP.setToIndex((int) (j5 & 4294967295L));
                                                                                    C(accessibilityEventP);
                                                                                }
                                                                                Unit unit3 = Unit.a;
                                                                            } else {
                                                                                num7 = num10;
                                                                                i24 = i24;
                                                                                whvVar2 = whvVar4;
                                                                                num9 = num9;
                                                                                E(this, A(i24), 2048, Integer.valueOf(i19), 8);
                                                                            }
                                                                            whvVar4 = whvVar2;
                                                                            i8 = i8;
                                                                            num5 = num7;
                                                                            i28 = i28;
                                                                        } else {
                                                                            num6 = num10;
                                                                            i24 = i24;
                                                                            num9 = num9;
                                                                            i8 = i8;
                                                                            whvVar4 = whvVar4;
                                                                            livVar4 = hiv.H;
                                                                            if (Intrinsics.f(livVar5, livVar4)) {
                                                                                vf1Var = (vf1) eo1.y(whvVar4, livVar3);
                                                                                if (vf1Var != null && (str2 = vf1Var.c) != null) {
                                                                                    str = str2;
                                                                                }
                                                                                long j6 = ((tny) whvVar4.k(livVar4)).a;
                                                                                C(p(A(i24), Integer.valueOf((int) (j6 >> 32)), Integer.valueOf((int) (j6 & 4294967295L)), Integer.valueOf(str.length()), P(str)));
                                                                                int i34 = i28;
                                                                                G(i34);
                                                                                Unit unit4 = Unit.a;
                                                                                i28 = i34;
                                                                                num5 = num6;
                                                                            } else {
                                                                                i9 = i28;
                                                                                num5 = num6;
                                                                                if (!Intrinsics.f(livVar5, livVar6) || Intrinsics.f(livVar5, hiv.w)) {
                                                                                    i28 = i9;
                                                                                    w(bvhVar);
                                                                                    oyuVarL = qri.L(i24, arrayList3);
                                                                                    oyuVarL.getClass();
                                                                                    objG = nhlVar.g(livVar6);
                                                                                    if (objG == null) {
                                                                                        objG = null;
                                                                                    }
                                                                                    oyuVarL.f = (byu) objG;
                                                                                    objG2 = nhlVar.g(hiv.w);
                                                                                    if (objG2 == null) {
                                                                                        objG2 = null;
                                                                                    }
                                                                                    oyuVarL.g = (byu) objG2;
                                                                                    if (!oyuVarL.c.contains(oyuVarL)) {
                                                                                        this.e.getSnapshotObserver().a.d(oyuVarL, this.N, new nc0(oyuVarL, this, (byte) 1));
                                                                                    }
                                                                                    Unit unit5 = Unit.a;
                                                                                } else if (Intrinsics.f(livVar5, hiv.l)) {
                                                                                    obj3.getClass();
                                                                                    if (((Boolean) obj3).booleanValue()) {
                                                                                        i10 = 8;
                                                                                        C(o(A(i9), 8));
                                                                                    } else {
                                                                                        i10 = 8;
                                                                                    }
                                                                                    E(this, A(i9), 2048, num5, i10);
                                                                                    i28 = i9;
                                                                                } else {
                                                                                    liv livVar8 = vhv.x;
                                                                                    if (Intrinsics.f(livVar5, livVar8)) {
                                                                                        List list3 = (List) whvVar4.k(livVar8);
                                                                                        Object objG8 = divVar.b().b.g(livVar8);
                                                                                        if (objG8 == null) {
                                                                                            objG8 = null;
                                                                                        }
                                                                                        List list4 = (List) objG8;
                                                                                        if (list4 != null) {
                                                                                            ohl ohlVar = kuu.a;
                                                                                            ohl ohlVar2 = new ohl();
                                                                                            int size = list3.size();
                                                                                            int i35 = 0;
                                                                                            while (i35 < size) {
                                                                                                ohlVar2.a(((r47) list3.get(i35)).a);
                                                                                                i35++;
                                                                                                list3 = list3;
                                                                                            }
                                                                                            ohl ohlVar3 = new ohl();
                                                                                            int size2 = list4.size();
                                                                                            int i36 = 0;
                                                                                            while (i36 < size2) {
                                                                                                ohlVar3.a(((r47) list4.get(i36)).a);
                                                                                                i36++;
                                                                                                i9 = i9;
                                                                                            }
                                                                                            i28 = i9;
                                                                                            z2 = !ohlVar2.equals(ohlVar3);
                                                                                        } else {
                                                                                            i28 = i9;
                                                                                            if (!list3.isEmpty()) {
                                                                                                z2 = true;
                                                                                            }
                                                                                        }
                                                                                        Unit unit6 = Unit.a;
                                                                                    } else {
                                                                                        i28 = i9;
                                                                                        if (obj3 instanceof j7) {
                                                                                            j7 j7Var = (j7) obj3;
                                                                                            Object objG9 = divVar.b().b.g(livVar5);
                                                                                            if (objG9 == null) {
                                                                                                objG9 = null;
                                                                                            }
                                                                                            if (j7Var != objG9) {
                                                                                                if (objG9 instanceof j7) {
                                                                                                    String str4 = j7Var.a;
                                                                                                    j7 j7Var2 = (j7) objG9;
                                                                                                    b4e b4eVar2 = j7Var2.b;
                                                                                                    if (Intrinsics.f(str4, j7Var2.a) && (((b4eVar = j7Var.b) != null || b4eVar2 == null) && (b4eVar == null || b4eVar2 != null))) {
                                                                                                    }
                                                                                                }
                                                                                                z2 = true;
                                                                                            }
                                                                                            z2 = false;
                                                                                        } else {
                                                                                            z2 = true;
                                                                                        }
                                                                                        Unit unit7 = Unit.a;
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                                num5 = num10;
                                                                whvVar4 = whvVar4;
                                                                i28 = i28;
                                                            }
                                                            i24 = i24;
                                                            civVarB = civVarB;
                                                            num9 = num9;
                                                            num5 = num10;
                                                            whvVar4 = whvVar4;
                                                            i28 = i28;
                                                        }
                                                        i8 = i8;
                                                    } else {
                                                        objG7 = divVar.b().b.g(livVar5);
                                                        if (objG7 == null) {
                                                            objG7 = null;
                                                        }
                                                        if (!Intrinsics.f(obj3, objG7)) {
                                                            livVar = hiv.d;
                                                            if (Intrinsics.f(livVar5, livVar)) {
                                                                obj3.getClass();
                                                                str3 = (String) obj3;
                                                                zC2 = divVar.b().b.c(livVar);
                                                                i15 = i25;
                                                                if (zC2) {
                                                                    F(i24, i15, str3);
                                                                }
                                                                Unit unit8 = Unit.a;
                                                            } else if (Intrinsics.f(livVar5, hiv.b)) {
                                                                E(this, A(i24), 2048, num9, 8);
                                                                E(this, A(i24), 2048, num10, 8);
                                                            } else {
                                                                arrayList4 = arrayList4;
                                                                if (Intrinsics.f(livVar5, hiv.K)) {
                                                                    E(this, A(i24), 2048, 8192, 8);
                                                                    E(this, A(i24), 2048, num10, 8);
                                                                } else if (Intrinsics.f(livVar5, hiv.M)) {
                                                                    E(this, A(i24), 2048, 3072, 8);
                                                                } else if (Intrinsics.f(livVar5, hiv.c)) {
                                                                    E(this, A(i24), 2048, num9, 8);
                                                                    E(this, A(i24), 2048, num10, 8);
                                                                } else {
                                                                    livVar2 = hiv.J;
                                                                    if (Intrinsics.f(livVar5, livVar2)) {
                                                                        objG3 = nhlVar.g(hiv.z);
                                                                        if (objG3 == null) {
                                                                            objG3 = null;
                                                                        }
                                                                        putVar = (put) objG3;
                                                                        if (putVar == null) {
                                                                            obj = null;
                                                                            E(this, A(i24), 2048, num9, 8);
                                                                            E(this, A(i24), 2048, num10, 8);
                                                                        } else {
                                                                            objG4 = nhlVar.g(livVar2);
                                                                            if (objG4 == null) {
                                                                                objG4 = null;
                                                                            }
                                                                            if (Intrinsics.f(objG4, Boolean.TRUE)) {
                                                                                accessibilityEventO = o(A(i24), 4);
                                                                                civ civVar3 = new civ(civVarB.a, true, bvhVar, whvVar4);
                                                                                objG5 = civVar3.k().b.g(hiv.a);
                                                                                if (objG5 == null) {
                                                                                    objG5 = null;
                                                                                }
                                                                                List list5 = (List) objG5;
                                                                                if (list5 != null) {
                                                                                }
                                                                                objG6 = civVar3.k().b.g(hiv.C);
                                                                                if (objG6 == null) {
                                                                                    objG6 = null;
                                                                                }
                                                                                list = (List) objG6;
                                                                                obj = null;
                                                                                if (list != null) {
                                                                                    strB2 = ioi.b(62, ",", list, null);
                                                                                } else {
                                                                                    strB2 = null;
                                                                                }
                                                                                if (strB != null) {
                                                                                    accessibilityEventO.setContentDescription(strB);
                                                                                    Unit unit9 = Unit.a;
                                                                                }
                                                                                if (strB2 != null) {
                                                                                    accessibilityEventO.getText().add(strB2);
                                                                                }
                                                                                C(accessibilityEventO);
                                                                            } else {
                                                                                obj = null;
                                                                                E(this, A(i24), 2048, num10, 8);
                                                                            }
                                                                        }
                                                                    } else {
                                                                        civVarB = civVarB;
                                                                        if (Intrinsics.f(livVar5, hiv.a)) {
                                                                            int iA2 = A(i24);
                                                                            obj3.getClass();
                                                                            D(iA2, 2048, 4, (List) obj3);
                                                                        } else {
                                                                            livVar3 = hiv.G;
                                                                            str = "";
                                                                            if (Intrinsics.f(livVar5, livVar3)) {
                                                                                if (nhlVar.c(vhv.k)) {
                                                                                    vf1Var2 = (vf1) eo1.y(divVar.b(), livVar3);
                                                                                    if (vf1Var2 == null) {
                                                                                        vf1Var2 = "";
                                                                                    }
                                                                                    charSequence = (vf1) eo1.y(whvVar4, livVar3);
                                                                                    if (charSequence == null) {
                                                                                        charSequence = "";
                                                                                    }
                                                                                    whvVar3 = whvVar4;
                                                                                    charSequenceP = P(charSequence);
                                                                                    length = vf1Var2.length();
                                                                                    length2 = charSequence.length();
                                                                                    if (length > length2) {
                                                                                        i11 = length2;
                                                                                    } else {
                                                                                        i11 = length;
                                                                                    }
                                                                                    num8 = num10;
                                                                                    i12 = 0;
                                                                                    while (true) {
                                                                                        num9 = num9;
                                                                                        if (i12 < i11) {
                                                                                            whvVar2 = whvVar3;
                                                                                            break;
                                                                                        }
                                                                                        whvVar2 = whvVar3;
                                                                                        if (vf1Var2.charAt(i12) != charSequence.charAt(i12)) {
                                                                                            break;
                                                                                            break;
                                                                                        } else {
                                                                                            i12++;
                                                                                            whvVar3 = whvVar2;
                                                                                            num9 = num9;
                                                                                        }
                                                                                    }
                                                                                    i13 = 0;
                                                                                    while (true) {
                                                                                        if (i13 < i11 - i12) {
                                                                                            i14 = i13;
                                                                                            break;
                                                                                        }
                                                                                        i14 = i13;
                                                                                        if (vf1Var2.charAt((length - 1) - i13) != charSequence.charAt((length2 - 1) - i14)) {
                                                                                            break;
                                                                                            break;
                                                                                        }
                                                                                        i13 = i14 + 1;
                                                                                    }
                                                                                    int i37 = (length - i14) - i12;
                                                                                    int i38 = (length2 - i14) - i12;
                                                                                    whv whvVarB2 = divVar.b();
                                                                                    liv livVar9 = hiv.L;
                                                                                    boolean zC5 = whvVarB2.b.c(livVar9);
                                                                                    boolean zC6 = nhlVar.c(livVar9);
                                                                                    zC = divVar.b().b.c(hiv.G);
                                                                                    if (zC) {
                                                                                        z5 = false;
                                                                                    } else {
                                                                                        z5 = false;
                                                                                    }
                                                                                    if (zC) {
                                                                                        z6 = false;
                                                                                    } else {
                                                                                        z6 = false;
                                                                                    }
                                                                                    if (z5) {
                                                                                        i24 = i24;
                                                                                        num7 = num8;
                                                                                        accessibilityEventP = p(A(i24), num7, num8, Integer.valueOf(length2), charSequenceP);
                                                                                    } else {
                                                                                        i24 = i24;
                                                                                        num7 = num8;
                                                                                        accessibilityEventP = p(A(i24), num7, num8, Integer.valueOf(length2), charSequenceP);
                                                                                    }
                                                                                    accessibilityEventP.setClassName("android.widget.EditText");
                                                                                    C(accessibilityEventP);
                                                                                    if (z5) {
                                                                                        long j7 = ((tny) whvVar2.k(hiv.H)).a;
                                                                                        accessibilityEventP.setFromIndex((int) (j7 >> 32));
                                                                                        accessibilityEventP.setToIndex((int) (j7 & 4294967295L));
                                                                                        C(accessibilityEventP);
                                                                                    } else {
                                                                                        long j8 = ((tny) whvVar2.k(hiv.H)).a;
                                                                                        accessibilityEventP.setFromIndex((int) (j8 >> 32));
                                                                                        accessibilityEventP.setToIndex((int) (j8 & 4294967295L));
                                                                                        C(accessibilityEventP);
                                                                                    }
                                                                                    Unit unit10 = Unit.a;
                                                                                } else {
                                                                                    num7 = num10;
                                                                                    i24 = i24;
                                                                                    whvVar2 = whvVar4;
                                                                                    num9 = num9;
                                                                                    E(this, A(i24), 2048, Integer.valueOf(i19), 8);
                                                                                }
                                                                                whvVar4 = whvVar2;
                                                                                i8 = i8;
                                                                                num5 = num7;
                                                                                i28 = i28;
                                                                            } else {
                                                                                num6 = num10;
                                                                                i24 = i24;
                                                                                num9 = num9;
                                                                                i8 = i8;
                                                                                whvVar4 = whvVar4;
                                                                                livVar4 = hiv.H;
                                                                                if (Intrinsics.f(livVar5, livVar4)) {
                                                                                    vf1Var = (vf1) eo1.y(whvVar4, livVar3);
                                                                                    if (vf1Var != null) {
                                                                                        str = str2;
                                                                                    }
                                                                                    long j9 = ((tny) whvVar4.k(livVar4)).a;
                                                                                    C(p(A(i24), Integer.valueOf((int) (j9 >> 32)), Integer.valueOf((int) (j9 & 4294967295L)), Integer.valueOf(str.length()), P(str)));
                                                                                    int i39 = i28;
                                                                                    G(i39);
                                                                                    Unit unit11 = Unit.a;
                                                                                    i28 = i39;
                                                                                    num5 = num6;
                                                                                } else {
                                                                                    i9 = i28;
                                                                                    num5 = num6;
                                                                                    if (Intrinsics.f(livVar5, livVar6)) {
                                                                                    }
                                                                                    i28 = i9;
                                                                                    w(bvhVar);
                                                                                    oyuVarL = qri.L(i24, arrayList3);
                                                                                    oyuVarL.getClass();
                                                                                    objG = nhlVar.g(livVar6);
                                                                                    if (objG == null) {
                                                                                        objG = null;
                                                                                    }
                                                                                    oyuVarL.f = (byu) objG;
                                                                                    objG2 = nhlVar.g(hiv.w);
                                                                                    if (objG2 == null) {
                                                                                        objG2 = null;
                                                                                    }
                                                                                    oyuVarL.g = (byu) objG2;
                                                                                    if (!oyuVarL.c.contains(oyuVarL)) {
                                                                                        this.e.getSnapshotObserver().a.d(oyuVarL, this.N, new nc0(oyuVarL, this, (byte) 1));
                                                                                    }
                                                                                    Unit unit12 = Unit.a;
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                    num5 = num10;
                                                                    whvVar4 = whvVar4;
                                                                    i28 = i28;
                                                                }
                                                                i24 = i24;
                                                                civVarB = civVarB;
                                                                num9 = num9;
                                                                num5 = num10;
                                                                whvVar4 = whvVar4;
                                                                i28 = i28;
                                                            }
                                                        }
                                                        i8 = i8;
                                                    }
                                                    whvVar4 = whvVar4;
                                                    i25 = 8;
                                                    i28 = i28;
                                                    num9 = num9;
                                                    j4 = j >> 8;
                                                    num10 = num5;
                                                    i24 = i24;
                                                    length4 = i8;
                                                    arrayList4 = arrayList4;
                                                    i30 = i7 + 1;
                                                    civVarB = civVarB;
                                                }
                                                oyu oyuVarL2 = qri.L(i24, arrayList4);
                                                if (oyuVarL2 != null) {
                                                    z4 = false;
                                                } else {
                                                    oyuVarL2 = new oyu(i24, arrayList3);
                                                    z4 = true;
                                                }
                                                arrayList3.add(oyuVarL2);
                                                if (z4) {
                                                    livVar = hiv.d;
                                                    if (Intrinsics.f(livVar5, livVar)) {
                                                        obj3.getClass();
                                                        str3 = (String) obj3;
                                                        zC2 = divVar.b().b.c(livVar);
                                                        i15 = i25;
                                                        if (zC2) {
                                                            F(i24, i15, str3);
                                                        }
                                                        Unit unit13 = Unit.a;
                                                    } else if (Intrinsics.f(livVar5, hiv.b)) {
                                                        E(this, A(i24), 2048, num9, 8);
                                                        E(this, A(i24), 2048, num10, 8);
                                                    } else {
                                                        arrayList4 = arrayList4;
                                                        if (Intrinsics.f(livVar5, hiv.K)) {
                                                            E(this, A(i24), 2048, 8192, 8);
                                                            E(this, A(i24), 2048, num10, 8);
                                                        } else if (Intrinsics.f(livVar5, hiv.M)) {
                                                            E(this, A(i24), 2048, 3072, 8);
                                                        } else if (Intrinsics.f(livVar5, hiv.c)) {
                                                            E(this, A(i24), 2048, num9, 8);
                                                            E(this, A(i24), 2048, num10, 8);
                                                        } else {
                                                            livVar2 = hiv.J;
                                                            if (Intrinsics.f(livVar5, livVar2)) {
                                                                objG3 = nhlVar.g(hiv.z);
                                                                if (objG3 == null) {
                                                                    objG3 = null;
                                                                }
                                                                putVar = (put) objG3;
                                                                if (putVar == null) {
                                                                    obj = null;
                                                                    E(this, A(i24), 2048, num9, 8);
                                                                    E(this, A(i24), 2048, num10, 8);
                                                                } else {
                                                                    objG4 = nhlVar.g(livVar2);
                                                                    if (objG4 == null) {
                                                                        objG4 = null;
                                                                    }
                                                                    if (Intrinsics.f(objG4, Boolean.TRUE)) {
                                                                        accessibilityEventO = o(A(i24), 4);
                                                                        civ civVar4 = new civ(civVarB.a, true, bvhVar, whvVar4);
                                                                        objG5 = civVar4.k().b.g(hiv.a);
                                                                        if (objG5 == null) {
                                                                            objG5 = null;
                                                                        }
                                                                        List list6 = (List) objG5;
                                                                        if (list6 != null) {
                                                                        }
                                                                        objG6 = civVar4.k().b.g(hiv.C);
                                                                        if (objG6 == null) {
                                                                            objG6 = null;
                                                                        }
                                                                        list = (List) objG6;
                                                                        obj = null;
                                                                        if (list != null) {
                                                                            strB2 = ioi.b(62, ",", list, null);
                                                                        } else {
                                                                            strB2 = null;
                                                                        }
                                                                        if (strB != null) {
                                                                            accessibilityEventO.setContentDescription(strB);
                                                                            Unit unit14 = Unit.a;
                                                                        }
                                                                        if (strB2 != null) {
                                                                            accessibilityEventO.getText().add(strB2);
                                                                        }
                                                                        C(accessibilityEventO);
                                                                    } else {
                                                                        obj = null;
                                                                        E(this, A(i24), 2048, num10, 8);
                                                                    }
                                                                }
                                                            } else {
                                                                civVarB = civVarB;
                                                                if (Intrinsics.f(livVar5, hiv.a)) {
                                                                    int iA3 = A(i24);
                                                                    obj3.getClass();
                                                                    D(iA3, 2048, 4, (List) obj3);
                                                                } else {
                                                                    livVar3 = hiv.G;
                                                                    str = "";
                                                                    if (Intrinsics.f(livVar5, livVar3)) {
                                                                        if (nhlVar.c(vhv.k)) {
                                                                            vf1Var2 = (vf1) eo1.y(divVar.b(), livVar3);
                                                                            if (vf1Var2 == null) {
                                                                                vf1Var2 = "";
                                                                            }
                                                                            charSequence = (vf1) eo1.y(whvVar4, livVar3);
                                                                            if (charSequence == null) {
                                                                                charSequence = "";
                                                                            }
                                                                            whvVar3 = whvVar4;
                                                                            charSequenceP = P(charSequence);
                                                                            length = vf1Var2.length();
                                                                            length2 = charSequence.length();
                                                                            if (length > length2) {
                                                                                i11 = length2;
                                                                            } else {
                                                                                i11 = length;
                                                                            }
                                                                            num8 = num10;
                                                                            i12 = 0;
                                                                            while (true) {
                                                                                num9 = num9;
                                                                                if (i12 < i11) {
                                                                                    whvVar2 = whvVar3;
                                                                                    break;
                                                                                }
                                                                                whvVar2 = whvVar3;
                                                                                if (vf1Var2.charAt(i12) != charSequence.charAt(i12)) {
                                                                                    break;
                                                                                    break;
                                                                                } else {
                                                                                    i12++;
                                                                                    whvVar3 = whvVar2;
                                                                                    num9 = num9;
                                                                                }
                                                                            }
                                                                            i13 = 0;
                                                                            while (true) {
                                                                                if (i13 < i11 - i12) {
                                                                                    i14 = i13;
                                                                                    break;
                                                                                }
                                                                                i14 = i13;
                                                                                if (vf1Var2.charAt((length - 1) - i13) != charSequence.charAt((length2 - 1) - i14)) {
                                                                                    break;
                                                                                    break;
                                                                                }
                                                                                i13 = i14 + 1;
                                                                            }
                                                                            int i310 = (length - i14) - i12;
                                                                            int i311 = (length2 - i14) - i12;
                                                                            whv whvVarB3 = divVar.b();
                                                                            liv livVar10 = hiv.L;
                                                                            boolean zC7 = whvVarB3.b.c(livVar10);
                                                                            boolean zC8 = nhlVar.c(livVar10);
                                                                            zC = divVar.b().b.c(hiv.G);
                                                                            if (zC) {
                                                                                z5 = false;
                                                                            } else {
                                                                                z5 = false;
                                                                            }
                                                                            if (zC) {
                                                                                z6 = false;
                                                                            } else {
                                                                                z6 = false;
                                                                            }
                                                                            if (z5) {
                                                                                i24 = i24;
                                                                                num7 = num8;
                                                                                accessibilityEventP = p(A(i24), num7, num8, Integer.valueOf(length2), charSequenceP);
                                                                            } else {
                                                                                i24 = i24;
                                                                                num7 = num8;
                                                                                accessibilityEventP = p(A(i24), num7, num8, Integer.valueOf(length2), charSequenceP);
                                                                            }
                                                                            accessibilityEventP.setClassName("android.widget.EditText");
                                                                            C(accessibilityEventP);
                                                                            if (z5) {
                                                                                long j10 = ((tny) whvVar2.k(hiv.H)).a;
                                                                                accessibilityEventP.setFromIndex((int) (j10 >> 32));
                                                                                accessibilityEventP.setToIndex((int) (j10 & 4294967295L));
                                                                                C(accessibilityEventP);
                                                                            } else {
                                                                                long j11 = ((tny) whvVar2.k(hiv.H)).a;
                                                                                accessibilityEventP.setFromIndex((int) (j11 >> 32));
                                                                                accessibilityEventP.setToIndex((int) (j11 & 4294967295L));
                                                                                C(accessibilityEventP);
                                                                            }
                                                                            Unit unit15 = Unit.a;
                                                                        } else {
                                                                            num7 = num10;
                                                                            i24 = i24;
                                                                            whvVar2 = whvVar4;
                                                                            num9 = num9;
                                                                            E(this, A(i24), 2048, Integer.valueOf(i19), 8);
                                                                        }
                                                                        whvVar4 = whvVar2;
                                                                        i8 = i8;
                                                                        num5 = num7;
                                                                        i28 = i28;
                                                                    } else {
                                                                        num6 = num10;
                                                                        i24 = i24;
                                                                        num9 = num9;
                                                                        i8 = i8;
                                                                        whvVar4 = whvVar4;
                                                                        livVar4 = hiv.H;
                                                                        if (Intrinsics.f(livVar5, livVar4)) {
                                                                            vf1Var = (vf1) eo1.y(whvVar4, livVar3);
                                                                            if (vf1Var != null) {
                                                                                str = str2;
                                                                            }
                                                                            long j12 = ((tny) whvVar4.k(livVar4)).a;
                                                                            C(p(A(i24), Integer.valueOf((int) (j12 >> 32)), Integer.valueOf((int) (j12 & 4294967295L)), Integer.valueOf(str.length()), P(str)));
                                                                            int i312 = i28;
                                                                            G(i312);
                                                                            Unit unit16 = Unit.a;
                                                                            i28 = i312;
                                                                            num5 = num6;
                                                                        } else {
                                                                            i9 = i28;
                                                                            num5 = num6;
                                                                            if (Intrinsics.f(livVar5, livVar6)) {
                                                                            }
                                                                            i28 = i9;
                                                                            w(bvhVar);
                                                                            oyuVarL = qri.L(i24, arrayList3);
                                                                            oyuVarL.getClass();
                                                                            objG = nhlVar.g(livVar6);
                                                                            if (objG == null) {
                                                                                objG = null;
                                                                            }
                                                                            oyuVarL.f = (byu) objG;
                                                                            objG2 = nhlVar.g(hiv.w);
                                                                            if (objG2 == null) {
                                                                                objG2 = null;
                                                                            }
                                                                            oyuVarL.g = (byu) objG2;
                                                                            if (!oyuVarL.c.contains(oyuVarL)) {
                                                                                this.e.getSnapshotObserver().a.d(oyuVarL, this.N, new nc0(oyuVarL, this, (byte) 1));
                                                                            }
                                                                            Unit unit17 = Unit.a;
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                            num5 = num10;
                                                            whvVar4 = whvVar4;
                                                            i28 = i28;
                                                        }
                                                        i24 = i24;
                                                        civVarB = civVarB;
                                                        num9 = num9;
                                                        num5 = num10;
                                                        whvVar4 = whvVar4;
                                                        i28 = i28;
                                                    }
                                                    i8 = i8;
                                                } else {
                                                    objG7 = divVar.b().b.g(livVar5);
                                                    if (objG7 == null) {
                                                        objG7 = null;
                                                    }
                                                    if (!Intrinsics.f(obj3, objG7)) {
                                                        livVar = hiv.d;
                                                        if (Intrinsics.f(livVar5, livVar)) {
                                                            obj3.getClass();
                                                            str3 = (String) obj3;
                                                            zC2 = divVar.b().b.c(livVar);
                                                            i15 = i25;
                                                            if (zC2) {
                                                                F(i24, i15, str3);
                                                            }
                                                            Unit unit18 = Unit.a;
                                                        } else if (Intrinsics.f(livVar5, hiv.b)) {
                                                            E(this, A(i24), 2048, num9, 8);
                                                            E(this, A(i24), 2048, num10, 8);
                                                        } else {
                                                            arrayList4 = arrayList4;
                                                            if (Intrinsics.f(livVar5, hiv.K)) {
                                                                E(this, A(i24), 2048, 8192, 8);
                                                                E(this, A(i24), 2048, num10, 8);
                                                            } else if (Intrinsics.f(livVar5, hiv.M)) {
                                                                E(this, A(i24), 2048, 3072, 8);
                                                            } else if (Intrinsics.f(livVar5, hiv.c)) {
                                                                E(this, A(i24), 2048, num9, 8);
                                                                E(this, A(i24), 2048, num10, 8);
                                                            } else {
                                                                livVar2 = hiv.J;
                                                                if (Intrinsics.f(livVar5, livVar2)) {
                                                                    objG3 = nhlVar.g(hiv.z);
                                                                    if (objG3 == null) {
                                                                        objG3 = null;
                                                                    }
                                                                    putVar = (put) objG3;
                                                                    if (putVar == null) {
                                                                        obj = null;
                                                                        E(this, A(i24), 2048, num9, 8);
                                                                        E(this, A(i24), 2048, num10, 8);
                                                                    } else {
                                                                        objG4 = nhlVar.g(livVar2);
                                                                        if (objG4 == null) {
                                                                            objG4 = null;
                                                                        }
                                                                        if (Intrinsics.f(objG4, Boolean.TRUE)) {
                                                                            accessibilityEventO = o(A(i24), 4);
                                                                            civ civVar5 = new civ(civVarB.a, true, bvhVar, whvVar4);
                                                                            objG5 = civVar5.k().b.g(hiv.a);
                                                                            if (objG5 == null) {
                                                                                objG5 = null;
                                                                            }
                                                                            List list7 = (List) objG5;
                                                                            if (list7 != null) {
                                                                            }
                                                                            objG6 = civVar5.k().b.g(hiv.C);
                                                                            if (objG6 == null) {
                                                                                objG6 = null;
                                                                            }
                                                                            list = (List) objG6;
                                                                            obj = null;
                                                                            if (list != null) {
                                                                                strB2 = ioi.b(62, ",", list, null);
                                                                            } else {
                                                                                strB2 = null;
                                                                            }
                                                                            if (strB != null) {
                                                                                accessibilityEventO.setContentDescription(strB);
                                                                                Unit unit19 = Unit.a;
                                                                            }
                                                                            if (strB2 != null) {
                                                                                accessibilityEventO.getText().add(strB2);
                                                                            }
                                                                            C(accessibilityEventO);
                                                                        } else {
                                                                            obj = null;
                                                                            E(this, A(i24), 2048, num10, 8);
                                                                        }
                                                                    }
                                                                } else {
                                                                    civVarB = civVarB;
                                                                    if (Intrinsics.f(livVar5, hiv.a)) {
                                                                        int iA4 = A(i24);
                                                                        obj3.getClass();
                                                                        D(iA4, 2048, 4, (List) obj3);
                                                                    } else {
                                                                        livVar3 = hiv.G;
                                                                        str = "";
                                                                        if (Intrinsics.f(livVar5, livVar3)) {
                                                                            if (nhlVar.c(vhv.k)) {
                                                                                vf1Var2 = (vf1) eo1.y(divVar.b(), livVar3);
                                                                                if (vf1Var2 == null) {
                                                                                    vf1Var2 = "";
                                                                                }
                                                                                charSequence = (vf1) eo1.y(whvVar4, livVar3);
                                                                                if (charSequence == null) {
                                                                                    charSequence = "";
                                                                                }
                                                                                whvVar3 = whvVar4;
                                                                                charSequenceP = P(charSequence);
                                                                                length = vf1Var2.length();
                                                                                length2 = charSequence.length();
                                                                                if (length > length2) {
                                                                                    i11 = length2;
                                                                                } else {
                                                                                    i11 = length;
                                                                                }
                                                                                num8 = num10;
                                                                                i12 = 0;
                                                                                while (true) {
                                                                                    num9 = num9;
                                                                                    if (i12 < i11) {
                                                                                        whvVar2 = whvVar3;
                                                                                        break;
                                                                                    }
                                                                                    whvVar2 = whvVar3;
                                                                                    if (vf1Var2.charAt(i12) != charSequence.charAt(i12)) {
                                                                                        break;
                                                                                        break;
                                                                                    } else {
                                                                                        i12++;
                                                                                        whvVar3 = whvVar2;
                                                                                        num9 = num9;
                                                                                    }
                                                                                }
                                                                                i13 = 0;
                                                                                while (true) {
                                                                                    if (i13 < i11 - i12) {
                                                                                        i14 = i13;
                                                                                        break;
                                                                                    }
                                                                                    i14 = i13;
                                                                                    if (vf1Var2.charAt((length - 1) - i13) != charSequence.charAt((length2 - 1) - i14)) {
                                                                                        break;
                                                                                        break;
                                                                                    }
                                                                                    i13 = i14 + 1;
                                                                                }
                                                                                int i313 = (length - i14) - i12;
                                                                                int i314 = (length2 - i14) - i12;
                                                                                whv whvVarB4 = divVar.b();
                                                                                liv livVar11 = hiv.L;
                                                                                boolean zC9 = whvVarB4.b.c(livVar11);
                                                                                boolean zC10 = nhlVar.c(livVar11);
                                                                                zC = divVar.b().b.c(hiv.G);
                                                                                if (zC) {
                                                                                    z5 = false;
                                                                                } else {
                                                                                    z5 = false;
                                                                                }
                                                                                if (zC) {
                                                                                    z6 = false;
                                                                                } else {
                                                                                    z6 = false;
                                                                                }
                                                                                if (z5) {
                                                                                    i24 = i24;
                                                                                    num7 = num8;
                                                                                    accessibilityEventP = p(A(i24), num7, num8, Integer.valueOf(length2), charSequenceP);
                                                                                } else {
                                                                                    i24 = i24;
                                                                                    num7 = num8;
                                                                                    accessibilityEventP = p(A(i24), num7, num8, Integer.valueOf(length2), charSequenceP);
                                                                                }
                                                                                accessibilityEventP.setClassName("android.widget.EditText");
                                                                                C(accessibilityEventP);
                                                                                if (z5) {
                                                                                    long j13 = ((tny) whvVar2.k(hiv.H)).a;
                                                                                    accessibilityEventP.setFromIndex((int) (j13 >> 32));
                                                                                    accessibilityEventP.setToIndex((int) (j13 & 4294967295L));
                                                                                    C(accessibilityEventP);
                                                                                } else {
                                                                                    long j14 = ((tny) whvVar2.k(hiv.H)).a;
                                                                                    accessibilityEventP.setFromIndex((int) (j14 >> 32));
                                                                                    accessibilityEventP.setToIndex((int) (j14 & 4294967295L));
                                                                                    C(accessibilityEventP);
                                                                                }
                                                                                Unit unit110 = Unit.a;
                                                                            } else {
                                                                                num7 = num10;
                                                                                i24 = i24;
                                                                                whvVar2 = whvVar4;
                                                                                num9 = num9;
                                                                                E(this, A(i24), 2048, Integer.valueOf(i19), 8);
                                                                            }
                                                                            whvVar4 = whvVar2;
                                                                            i8 = i8;
                                                                            num5 = num7;
                                                                            i28 = i28;
                                                                        } else {
                                                                            num6 = num10;
                                                                            i24 = i24;
                                                                            num9 = num9;
                                                                            i8 = i8;
                                                                            whvVar4 = whvVar4;
                                                                            livVar4 = hiv.H;
                                                                            if (Intrinsics.f(livVar5, livVar4)) {
                                                                                vf1Var = (vf1) eo1.y(whvVar4, livVar3);
                                                                                if (vf1Var != null) {
                                                                                    str = str2;
                                                                                }
                                                                                long j15 = ((tny) whvVar4.k(livVar4)).a;
                                                                                C(p(A(i24), Integer.valueOf((int) (j15 >> 32)), Integer.valueOf((int) (j15 & 4294967295L)), Integer.valueOf(str.length()), P(str)));
                                                                                int i315 = i28;
                                                                                G(i315);
                                                                                Unit unit111 = Unit.a;
                                                                                i28 = i315;
                                                                                num5 = num6;
                                                                            } else {
                                                                                i9 = i28;
                                                                                num5 = num6;
                                                                                if (Intrinsics.f(livVar5, livVar6)) {
                                                                                }
                                                                                i28 = i9;
                                                                                w(bvhVar);
                                                                                oyuVarL = qri.L(i24, arrayList3);
                                                                                oyuVarL.getClass();
                                                                                objG = nhlVar.g(livVar6);
                                                                                if (objG == null) {
                                                                                    objG = null;
                                                                                }
                                                                                oyuVarL.f = (byu) objG;
                                                                                objG2 = nhlVar.g(hiv.w);
                                                                                if (objG2 == null) {
                                                                                    objG2 = null;
                                                                                }
                                                                                oyuVarL.g = (byu) objG2;
                                                                                if (!oyuVarL.c.contains(oyuVarL)) {
                                                                                    this.e.getSnapshotObserver().a.d(oyuVarL, this.N, new nc0(oyuVarL, this, (byte) 1));
                                                                                }
                                                                                Unit unit112 = Unit.a;
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                                num5 = num10;
                                                                whvVar4 = whvVar4;
                                                                i28 = i28;
                                                            }
                                                            i24 = i24;
                                                            civVarB = civVarB;
                                                            num9 = num9;
                                                            num5 = num10;
                                                            whvVar4 = whvVar4;
                                                            i28 = i28;
                                                        }
                                                    }
                                                    i8 = i8;
                                                }
                                                whvVar4 = whvVar4;
                                                i25 = 8;
                                                i28 = i28;
                                                num9 = num9;
                                                j4 = j >> 8;
                                                num10 = num5;
                                                i24 = i24;
                                                length4 = i8;
                                                arrayList4 = arrayList4;
                                                i30 = i7 + 1;
                                                civVarB = civVarB;
                                            } else {
                                                j = j4;
                                                i7 = i30;
                                                i8 = length4;
                                            }
                                            num5 = num10;
                                            whvVar4 = whvVar4;
                                            i25 = 8;
                                            i28 = i28;
                                            num9 = num9;
                                            j4 = j >> 8;
                                            num10 = num5;
                                            i24 = i24;
                                            length4 = i8;
                                            arrayList4 = arrayList4;
                                            i30 = i7 + 1;
                                            civVarB = civVarB;
                                        }
                                        i5 = length4;
                                        civVar = civVarB;
                                        num4 = num9;
                                        arrayList2 = arrayList4;
                                        i6 = i28;
                                        z = true;
                                        i4 = i24;
                                        whvVar = whvVar4;
                                        num3 = num10;
                                        if (i29 != i25) {
                                            break;
                                        }
                                    } else {
                                        i5 = length4;
                                        civVar = civVarB;
                                        num4 = num9;
                                        arrayList2 = arrayList4;
                                        i6 = i28;
                                        z = true;
                                        i4 = i24;
                                        whvVar = whvVar4;
                                        num3 = num10;
                                    }
                                    int i40 = i27;
                                    if (i40 == i5) {
                                        break;
                                    }
                                    i27 = i40 + 1;
                                    num10 = num3;
                                    whvVar4 = whvVar;
                                    i24 = i4;
                                    length4 = i5;
                                    i22 = i3;
                                    arrayList4 = arrayList2;
                                    i26 = i6;
                                    civVarB = civVar;
                                    num9 = num4;
                                    i25 = 8;
                                }
                            } else {
                                civVar = civVarB;
                                num4 = num9;
                                arrayList2 = arrayList4;
                                jArr2 = jArr3;
                                i3 = i22;
                                z = true;
                                i4 = i24;
                                num3 = num10;
                                z2 = false;
                            }
                            if (!z2) {
                                Iterator it = divVar.b().iterator();
                                while (true) {
                                    if (!it.hasNext()) {
                                        z3 = false;
                                        break;
                                    }
                                    if (!civVar.k().b.c((liv) ((Map.Entry) it.next()).getKey())) {
                                        z3 = z;
                                        break;
                                    }
                                }
                                z2 = z3;
                            }
                            if (z2) {
                                i2 = 8;
                                E(this, A(i4), 2048, num3, 8);
                            } else {
                                i2 = 8;
                            }
                        }
                    } else {
                        i = i23;
                        num3 = num10;
                        num4 = num9;
                        arrayList2 = arrayList4;
                        iArr2 = iArr3;
                        jArr2 = jArr3;
                        i2 = i21;
                        i3 = i22;
                    }
                    j3 >>= i2;
                    i23 = i + 1;
                    kugVar2 = kugVar;
                    num10 = num3;
                    i21 = i2;
                    iArr3 = iArr2;
                    jArr3 = jArr2;
                    i22 = i3;
                    arrayList4 = arrayList2;
                    num9 = num4;
                }
                num = num10;
                num2 = num9;
                arrayList = arrayList4;
                iArr = iArr3;
                jArr = jArr3;
                if (i22 != i21) {
                    return;
                }
            } else {
                num = num10;
                num2 = num9;
                arrayList = arrayList4;
                iArr = iArr3;
                jArr = jArr3;
            }
            if (i18 == i20) {
                return;
            }
            i18++;
            kugVar2 = kugVar;
            length3 = i20;
            num10 = num;
            i16 = i19;
            iArr3 = iArr;
            jArr3 = jArr;
            arrayList4 = arrayList;
            num9 = num2;
            i17 = 0;
        }
    }

    public final void I(bvh bvhVar, kgl kglVar) {
        whv whvVarY;
        if (bvhVar.I() && !this.e.getAndroidViewsHandler$ui().getLayoutNodeToHolder().containsKey(bvhVar)) {
            bvh bvhVar2 = null;
            if (!bvhVar.G.e(8)) {
                bvhVar = bvhVar.w();
                while (true) {
                    if (bvhVar == null) {
                        bvhVar = null;
                        break;
                    } else if (bvhVar.G.e(8)) {
                        break;
                    } else {
                        bvhVar = bvhVar.w();
                    }
                }
            }
            if (bvhVar == null || (whvVarY = bvhVar.y()) == null) {
                return;
            }
            if (!whvVarY.d) {
                for (bvh bvhVarW = bvhVar.w(); bvhVarW != null; bvhVarW = bvhVarW.w()) {
                    whv whvVarY2 = bvhVarW.y();
                    if (whvVarY2 != null && whvVarY2.d) {
                        bvhVar2 = bvhVarW;
                        break;
                    }
                }
                if (bvhVar2 != null) {
                    bvhVar = bvhVar2;
                }
            }
            int i = bvhVar.c;
            if (kglVar.a(i)) {
                E(this, A(i), 2048, 1, 8);
            }
        }
    }

    public final void J(bvh bvhVar) {
        if (bvhVar.I() && !this.e.getAndroidViewsHandler$ui().getLayoutNodeToHolder().containsKey(bvhVar)) {
            int i = bvhVar.c;
            byu byuVar = (byu) this.q.b(i);
            byu byuVar2 = (byu) this.r.b(i);
            if (byuVar == null && byuVar2 == null) {
                return;
            }
            AccessibilityEvent accessibilityEventO = o(i, 4096);
            if (byuVar != null) {
                accessibilityEventO.setScrollX((int) ((Number) byuVar.a.invoke()).floatValue());
                accessibilityEventO.setMaxScrollX((int) ((Number) byuVar.b.invoke()).floatValue());
            }
            if (byuVar2 != null) {
                accessibilityEventO.setScrollY((int) ((Number) byuVar2.a.invoke()).floatValue());
                accessibilityEventO.setMaxScrollY((int) ((Number) byuVar2.b.invoke()).floatValue());
            }
            C(accessibilityEventO);
        }
    }

    public final boolean K(civ civVar, int i, int i2, boolean z) {
        String strT;
        whv whvVar = civVar.d;
        int i3 = civVar.f;
        liv livVar = vhv.j;
        if (whvVar.b.c(livVar) && ln1.N(civVar)) {
            y3e y3eVar = (y3e) ((j7) whvVar.k(livVar)).b;
            if (y3eVar != null) {
                return ((Boolean) y3eVar.invoke(Integer.valueOf(i), Integer.valueOf(i2), Boolean.valueOf(z))).booleanValue();
            }
        } else if ((i != i2 || i2 != this.u) && (strT = t(civVar)) != null) {
            if (i < 0 || i != i2 || i2 > strT.length()) {
                i = -1;
            }
            this.u = i;
            boolean z2 = strT.length() > 0;
            C(p(A(i3), z2 ? Integer.valueOf(this.u) : null, z2 ? Integer.valueOf(this.u) : null, z2 ? Integer.valueOf(strT.length()) : null, strT));
            G(i3);
            return true;
        }
        return false;
    }

    public final Rect M(float f, float f2, float f3, float f4) {
        long jFloatToRawIntBits = Float.floatToRawIntBits(f);
        long jFloatToRawIntBits2 = ((long) Float.floatToRawIntBits(f2)) & 4294967295L;
        a41 a41Var = this.e;
        long jS = a41Var.s(jFloatToRawIntBits2 | (jFloatToRawIntBits << 32));
        long jS2 = a41Var.s((((long) Float.floatToRawIntBits(f4)) & 4294967295L) | (Float.floatToRawIntBits(f3) << 32));
        int i = (int) (jS >> 32);
        int i2 = (int) (jS2 >> 32);
        int i3 = (int) (jS & 4294967295L);
        int i4 = (int) (jS2 & 4294967295L);
        return new Rect((int) Math.floor(Math.min(Float.intBitsToFloat(i), Float.intBitsToFloat(i2))), (int) Math.floor(Math.min(Float.intBitsToFloat(i3), Float.intBitsToFloat(i4))), (int) Math.ceil(Math.max(Float.intBitsToFloat(i), Float.intBitsToFloat(i2))), (int) Math.ceil(Math.max(Float.intBitsToFloat(i3), Float.intBitsToFloat(i4))));
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0066  */
    /* JADX WARN: Code duplicated, block: B:20:0x0071  */
    /* JADX WARN: Code duplicated, block: B:23:0x0080  */
    /* JADX WARN: Multi-variable type inference failed */
    public final void Q() {
        long j;
        long j2;
        long j3;
        char c;
        long[] jArr;
        long[] jArr2;
        long j4;
        int i;
        int iNumberOfTrailingZeros;
        char c2;
        div divVar;
        kgl kglVar = new kgl();
        kgl kglVar2 = this.B;
        int[] iArr = kglVar2.b;
        long[] jArr3 = kglVar2.a;
        int length = jArr3.length - 2;
        jgl jglVar = this.H;
        int i2 = 8;
        if (length >= 0) {
            int i3 = 0;
            j = 128;
            j2 = 255;
            while (true) {
                long j5 = jArr3[i3];
                char c3 = 7;
                j3 = -9187201950435737472L;
                if ((((~j5) << 7) & j5 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i4 = 8 - ((~(i3 - length)) >>> 31);
                    int i5 = 0;
                    while (i5 < i4) {
                        if ((j5 & 255) < 128) {
                            int i6 = iArr[(i3 << 3) + i5];
                            c2 = c3;
                            eiv eivVar = (eiv) s().b(i6);
                            Object obj = null;
                            civ civVarB = eivVar != null ? eivVar.b() : null;
                            if (civVarB != null) {
                                if (!civVarB.d.b.c(hiv.d)) {
                                    kglVar.a(i6);
                                    divVar = (div) jglVar.b(i6);
                                    if (divVar != null) {
                                        Object objG = divVar.b().b.g(hiv.d);
                                        obj = (String) (objG != null ? objG : null);
                                    }
                                    F(i6, 32, obj);
                                }
                            } else {
                                kglVar.a(i6);
                                divVar = (div) jglVar.b(i6);
                                if (divVar != null) {
                                    Object objG2 = divVar.b().b.g(hiv.d);
                                    obj = (String) (objG2 != null ? objG2 : null);
                                }
                                F(i6, 32, obj);
                            }
                        } else {
                            c2 = c3;
                        }
                        j5 >>= 8;
                        i5++;
                        c3 = c2;
                    }
                    c = c3;
                    if (i4 != 8) {
                        break;
                    }
                } else {
                    c = 7;
                }
                if (i3 == length) {
                    break;
                } else {
                    i3++;
                }
            }
        } else {
            j = 128;
            j2 = 255;
            j3 = -9187201950435737472L;
            c = 7;
        }
        int[] iArr2 = kglVar.b;
        long[] jArr4 = kglVar.a;
        int length2 = jArr4.length - 2;
        if (length2 >= 0) {
            int i7 = 0;
            while (true) {
                long j6 = jArr4[i7];
                if ((((~j6) << c) & j6 & j3) != j3) {
                    int i8 = 8 - ((~(i7 - length2)) >>> 31);
                    int i9 = 0;
                    while (i9 < i8) {
                        if ((j6 & j2) < j) {
                            int i10 = iArr2[(i7 << 3) + i9];
                            int iHashCode = Integer.hashCode(i10) * (-862048943);
                            int i11 = iHashCode ^ (iHashCode << 16);
                            int i12 = i11 & ModuleDescriptor.MODULE_VERSION;
                            int i13 = kglVar2.c;
                            int i14 = (i11 >>> 7) & i13;
                            i = i2;
                            int i15 = 0;
                            while (true) {
                                long[] jArr5 = kglVar2.a;
                                int i16 = i14 >> 3;
                                jArr2 = jArr4;
                                int i17 = (i14 & 7) << 3;
                                j4 = j6;
                                long j7 = (jArr5[i16] >>> i17) | ((jArr5[i16 + 1] << (64 - i17)) & ((-i17) >> 63));
                                int i18 = i13;
                                long j8 = (((long) i12) * 72340172838076673L) ^ j7;
                                long j9 = (j8 - 72340172838076673L) & (~j8) & j3;
                                while (j9 != 0) {
                                    iNumberOfTrailingZeros = (i14 + (Long.numberOfTrailingZeros(j9) >> 3)) & i18;
                                    int i19 = i18;
                                    if (kglVar2.b[iNumberOfTrailingZeros] == i10) {
                                        break;
                                    }
                                    j9 &= j9 - 1;
                                    i18 = i19;
                                }
                                int i20 = i18;
                                if ((j7 & ((~j7) << 6) & j3) != 0) {
                                    iNumberOfTrailingZeros = -1;
                                    break;
                                }
                                i15 += 8;
                                i14 = (i14 + i15) & i20;
                                jArr4 = jArr2;
                                i13 = i20;
                                j6 = j4;
                            }
                            int i21 = iNumberOfTrailingZeros;
                            if (i21 >= 0) {
                                kglVar2.g(i21);
                            }
                        } else {
                            jArr2 = jArr4;
                            j4 = j6;
                            i = i2;
                        }
                        j6 = j4 >> i;
                        i9++;
                        i2 = i;
                        jArr4 = jArr2;
                    }
                    jArr = jArr4;
                    if (i8 != i2) {
                        break;
                    }
                } else {
                    jArr = jArr4;
                }
                if (i7 == length2) {
                    break;
                }
                i7++;
                jArr4 = jArr;
                i2 = 8;
            }
        }
        jglVar.c();
        kug kugVarS = s();
        int[] iArr3 = kugVarS.b;
        Object[] objArr = kugVarS.c;
        long[] jArr6 = kugVarS.a;
        int length3 = jArr6.length - 2;
        if (length3 >= 0) {
            int i22 = 0;
            while (true) {
                long j10 = jArr6[i22];
                if ((((~j10) << c) & j10 & j3) != j3) {
                    int i23 = 8 - ((~(i22 - length3)) >>> 31);
                    for (int i24 = 0; i24 < i23; i24++) {
                        if ((j10 & j2) < j) {
                            int i25 = (i22 << 3) + i24;
                            int i26 = iArr3[i25];
                            eiv eivVar2 = (eiv) objArr[i25];
                            whv whvVar = eivVar2.b().d;
                            liv livVar = hiv.d;
                            if (whvVar.b.c(livVar) && kglVar2.a(i26)) {
                                F(i26, 16, (String) eivVar2.b().d.k(livVar));
                            }
                            jglVar.i(i26, new div(eivVar2.b(), s()));
                        }
                        j10 >>= 8;
                    }
                    if (i23 != 8) {
                        break;
                    }
                }
                if (i22 == length3) {
                    break;
                } else {
                    i22++;
                }
            }
        }
        this.I = new div(this.e.getSemanticsOwner().a(), s());
    }

    @Override // defpackage.m7
    public final s0f b(View view) {
        return this.k;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void j(int i, b8 b8Var, String str, Bundle bundle) {
        civ civVarB;
        a41 a41Var;
        RectF rectF;
        AccessibilityNodeInfo accessibilityNodeInfo = b8Var.a;
        eiv eivVar = (eiv) s().b(i);
        if (eivVar == null || (civVarB = eivVar.b()) == null) {
            return;
        }
        bvh bvhVar = civVarB.c;
        whv whvVar = civVarB.d;
        nhl nhlVar = whvVar.b;
        String strT = t(civVarB);
        if (Intrinsics.f(str, this.E)) {
            int iD = this.C.d(i);
            if (iD != -1) {
                accessibilityNodeInfo.getExtras().putInt(str, iD);
                return;
            }
            return;
        }
        if (Intrinsics.f(str, this.F)) {
            int iD2 = this.D.d(i);
            if (iD2 != -1) {
                accessibilityNodeInfo.getExtras().putInt(str, iD2);
                return;
            }
            return;
        }
        boolean zC = nhlVar.c(vhv.a);
        a41 a41Var2 = this.e;
        w4n w4nVar = null;
        if (zC && bundle != null && Intrinsics.f(str, "android.view.accessibility.extra.DATA_TEXT_CHARACTER_LOCATION_KEY")) {
            int i2 = bundle.getInt("android.view.accessibility.extra.DATA_TEXT_CHARACTER_LOCATION_ARG_START_INDEX", -1);
            int i3 = bundle.getInt("android.view.accessibility.extra.DATA_TEXT_CHARACTER_LOCATION_ARG_LENGTH", -1);
            if (i3 > 0 && i2 >= 0) {
                if (i2 < (strT != null ? strT.length() : Integer.MAX_VALUE)) {
                    eny enyVarO = qri.O(whvVar);
                    if (enyVarO == null) {
                        return;
                    }
                    ArrayList arrayList = new ArrayList();
                    int i4 = 0;
                    while (i4 < i3) {
                        int i5 = i2 + i4;
                        if (i5 >= enyVarO.a.a.c.length()) {
                            arrayList.add(w4nVar);
                            i2 = i2;
                            i3 = i3;
                            a41Var = a41Var2;
                        } else {
                            zis zisVarB = enyVarO.b(i5);
                            w4n w4nVarD = civVarB.d();
                            long jV = 0;
                            if (w4nVarD != null) {
                                if (!w4nVarD.i1().o) {
                                    w4nVarD = w4nVar;
                                }
                                if (w4nVarD != null) {
                                    jV = w4nVarD.V(0L);
                                }
                            }
                            zis zisVarJ = zisVarB.j(jV);
                            zis zisVarG = civVarB.g();
                            zis zisVarF = zisVarJ.h(zisVarG) ? zisVarJ.f(zisVarG) : w4nVar;
                            if (zisVarF != 0) {
                                long jS = a41Var2.s((((long) Float.floatToRawIntBits(zisVarF.b)) & 4294967295L) | (((long) Float.floatToRawIntBits(zisVarF.a)) << 32));
                                a41Var = a41Var2;
                                long jS2 = a41Var.s((((long) Float.floatToRawIntBits(zisVarF.d)) & 4294967295L) | (((long) Float.floatToRawIntBits(zisVarF.c)) << 32));
                                int i6 = (int) (jS >> 32);
                                int i7 = (int) (jS2 >> 32);
                                int i8 = (int) (jS & 4294967295L);
                                int i9 = (int) (jS2 & 4294967295L);
                                rectF = new RectF(Math.min(Float.intBitsToFloat(i6), Float.intBitsToFloat(i7)), Math.min(Float.intBitsToFloat(i8), Float.intBitsToFloat(i9)), Math.max(Float.intBitsToFloat(i6), Float.intBitsToFloat(i7)), Math.max(Float.intBitsToFloat(i8), Float.intBitsToFloat(i9)));
                            } else {
                                a41Var = a41Var2;
                                rectF = null;
                            }
                            arrayList.add(rectF);
                        }
                        i4++;
                        i3 = i3;
                        a41Var2 = a41Var;
                        i2 = i2;
                        w4nVar = null;
                    }
                    accessibilityNodeInfo.getExtras().putParcelableArray(str, (Parcelable[]) arrayList.toArray(new RectF[0]));
                    return;
                }
            }
            Log.e("AccessibilityDelegate", "Invalid arguments for accessibility character locations");
            return;
        }
        liv livVar = hiv.A;
        if (nhlVar.c(livVar) && bundle != null && Intrinsics.f(str, "androidx.compose.ui.semantics.testTag")) {
            Object objG = nhlVar.g(livVar);
            String str2 = (String) (objG == null ? null : objG);
            if (str2 != null) {
                accessibilityNodeInfo.getExtras().putCharSequence(str, str2);
                return;
            }
            return;
        }
        if (Intrinsics.f(str, "androidx.compose.ui.semantics.id")) {
            accessibilityNodeInfo.getExtras().putInt(str, civVarB.f);
            return;
        }
        if (Intrinsics.f(str, "androidx.compose.ui.semantics.shapeType")) {
            Object objG2 = nhlVar.g(hiv.Q);
            rwv rwvVar = (rwv) (objG2 == null ? null : objG2);
            if (rwvVar != null) {
                Rect rect = new Rect();
                accessibilityNodeInfo.getBoundsInScreen(rect);
                zis zisVarU = u(civVarB, rect, rwvVar);
                float f = zisVarU.b;
                float f2 = zisVarU.a;
                p45 p45VarA = rwvVar.a(zisVarU.d(), bvhVar.A, a41Var2.getDensity());
                if (p45VarA instanceof jeo) {
                    accessibilityNodeInfo.getExtras().putInt("androidx.compose.ui.semantics.shapeType", 0);
                    accessibilityNodeInfo.getExtras().putParcelable("androidx.compose.ui.semantics.shapeRect", L(p45VarA, f2, f));
                    return;
                } else if (p45VarA instanceof keo) {
                    accessibilityNodeInfo.getExtras().putInt("androidx.compose.ui.semantics.shapeType", 1);
                    accessibilityNodeInfo.getExtras().putParcelable("androidx.compose.ui.semantics.shapeRect", L(p45VarA, f2, f));
                    accessibilityNodeInfo.getExtras().putFloatArray("androidx.compose.ui.semantics.shapeCorners", N(p45VarA));
                    return;
                } else if (!(p45VarA instanceof ieo)) {
                    k530.a();
                    return;
                } else {
                    accessibilityNodeInfo.getExtras().putInt("androidx.compose.ui.semantics.shapeType", 2);
                    accessibilityNodeInfo.getExtras().putParcelable("androidx.compose.ui.semantics.shapeRegion", O(p45VarA, f2, f));
                    return;
                }
            }
            return;
        }
        if (Intrinsics.f(str, "androidx.compose.ui.semantics.shapeRect")) {
            Object objG3 = nhlVar.g(hiv.Q);
            rwv rwvVar2 = (rwv) (objG3 == null ? null : objG3);
            if (rwvVar2 != null) {
                Rect rect2 = new Rect();
                accessibilityNodeInfo.getBoundsInScreen(rect2);
                zis zisVarU2 = u(civVarB, rect2, rwvVar2);
                Rect rectL = L(rwvVar2.a(zisVarU2.d(), bvhVar.A, a41Var2.getDensity()), zisVarU2.a, zisVarU2.b);
                if (rectL != null) {
                    accessibilityNodeInfo.getExtras().putParcelable("androidx.compose.ui.semantics.shapeRect", rectL);
                    return;
                }
                return;
            }
            return;
        }
        if (Intrinsics.f(str, "androidx.compose.ui.semantics.shapeCorners")) {
            Object objG4 = nhlVar.g(hiv.Q);
            rwv rwvVar3 = (rwv) (objG4 == null ? null : objG4);
            if (rwvVar3 != null) {
                Rect rect3 = new Rect();
                accessibilityNodeInfo.getBoundsInScreen(rect3);
                float[] fArrN = N(rwvVar3.a(u(civVarB, rect3, rwvVar3).d(), bvhVar.A, a41Var2.getDensity()));
                if (fArrN != null) {
                    accessibilityNodeInfo.getExtras().putFloatArray("androidx.compose.ui.semantics.shapeCorners", fArrN);
                    return;
                }
                return;
            }
            return;
        }
        if (Intrinsics.f(str, "androidx.compose.ui.semantics.shapeRegion")) {
            Object objG5 = nhlVar.g(hiv.Q);
            rwv rwvVar4 = (rwv) (objG5 == null ? null : objG5);
            if (rwvVar4 != null) {
                Rect rect4 = new Rect();
                accessibilityNodeInfo.getBoundsInScreen(rect4);
                zis zisVarU3 = u(civVarB, rect4, rwvVar4);
                Region regionO = O(rwvVar4.a(zisVarU3.d(), bvhVar.A, a41Var2.getDensity()), zisVarU3.a, zisVarU3.b);
                if (regionO != null) {
                    accessibilityNodeInfo.getExtras().putParcelable("androidx.compose.ui.semantics.shapeRegion", regionO);
                }
            }
        }
    }

    public final Rect k(eiv eivVar) {
        qug qugVarA = eivVar.a();
        return M(qugVarA.c(), qugVarA.e(), qugVarA.d(), qugVarA.a());
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0062  */
    /* JADX WARN: Code duplicated, block: B:27:0x0063  */
    /* JADX WARN: Code duplicated, block: B:30:0x006f A[Catch: all -> 0x0032, TryCatch #0 {all -> 0x0032, blocks: (B:13:0x002c, B:24:0x0056, B:28:0x0067, B:30:0x006f, B:32:0x0078, B:34:0x007d, B:35:0x008c, B:38:0x009b, B:39:0x00a2, B:20:0x0040, B:23:0x0047), top: B:46:0x0022 }] */
    /* JADX WARN: Code duplicated, block: B:32:0x0078 A[Catch: all -> 0x0032, TryCatch #0 {all -> 0x0032, blocks: (B:13:0x002c, B:24:0x0056, B:28:0x0067, B:30:0x006f, B:32:0x0078, B:34:0x007d, B:35:0x008c, B:38:0x009b, B:39:0x00a2, B:20:0x0040, B:23:0x0047), top: B:46:0x0022 }] */
    /* JADX WARN: Code duplicated, block: B:34:0x007d A[Catch: all -> 0x0032, LOOP:0: B:33:0x007b->B:34:0x007d, LOOP_END, TryCatch #0 {all -> 0x0032, blocks: (B:13:0x002c, B:24:0x0056, B:28:0x0067, B:30:0x006f, B:32:0x0078, B:34:0x007d, B:35:0x008c, B:38:0x009b, B:39:0x00a2, B:20:0x0040, B:23:0x0047), top: B:46:0x0022 }] */
    /* JADX WARN: Code duplicated, block: B:37:0x0099 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:42:0x00be  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00bb, code lost:
    
        if (defpackage.cn1.I(r7, r0) == r1) goto L41;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:40:0x00bb -> B:14:0x002f). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object l(defpackage.yk6 r11) {
        /*
            r10 = this;
            boolean r0 = r11 instanceof defpackage.d41
            if (r0 == 0) goto L13
            r0 = r11
            d41 r0 = (defpackage.d41) r0
            int r1 = r0.l
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.l = r1
            goto L18
        L13:
            d41 r0 = new d41
            r0.<init>(r10, r11)
        L18:
            java.lang.Object r11 = r0.j
            vo6 r1 = defpackage.vo6.COROUTINE_SUSPENDED
            int r2 = r0.l
            r3 = 2
            o52 r4 = r10.w
            r5 = 1
            if (r2 == 0) goto L44
            if (r2 == r5) goto L3c
            if (r2 != r3) goto L35
            lm3 r2 = r0.i
            kgl r6 = r0.h
            defpackage.hzg.W(r11)     // Catch: java.lang.Throwable -> L32
        L2f:
            r11 = r6
            r6 = r2
            goto L56
        L32:
            r10 = move-exception
            goto Lc4
        L35:
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r10)
            r10 = 0
            return r10
        L3c:
            lm3 r2 = r0.i
            kgl r6 = r0.h
            defpackage.hzg.W(r11)     // Catch: java.lang.Throwable -> L32
            goto L67
        L44:
            defpackage.hzg.W(r11)
            kgl r11 = new kgl     // Catch: java.lang.Throwable -> L32
            r11.<init>()     // Catch: java.lang.Throwable -> L32
            sm3 r2 = r10.x     // Catch: java.lang.Throwable -> L32
            r2.getClass()     // Catch: java.lang.Throwable -> L32
            lm3 r6 = new lm3     // Catch: java.lang.Throwable -> L32
            r6.<init>(r2)     // Catch: java.lang.Throwable -> L32
        L56:
            r0.h = r11     // Catch: java.lang.Throwable -> L32
            r0.i = r6     // Catch: java.lang.Throwable -> L32
            r0.l = r5     // Catch: java.lang.Throwable -> L32
            java.lang.Object r2 = r6.a(r0)     // Catch: java.lang.Throwable -> L32
            if (r2 != r1) goto L63
            goto Lbd
        L63:
            r9 = r6
            r6 = r11
            r11 = r2
            r2 = r9
        L67:
            java.lang.Boolean r11 = (java.lang.Boolean) r11     // Catch: java.lang.Throwable -> L32
            boolean r11 = r11.booleanValue()     // Catch: java.lang.Throwable -> L32
            if (r11 == 0) goto Lbe
            r2.c()     // Catch: java.lang.Throwable -> L32
            boolean r11 = r10.v()     // Catch: java.lang.Throwable -> L32
            if (r11 == 0) goto La2
            int r11 = r4.d     // Catch: java.lang.Throwable -> L32
            r7 = 0
        L7b:
            if (r7 >= r11) goto L8c
            java.lang.Object[] r8 = r4.c     // Catch: java.lang.Throwable -> L32
            r8 = r8[r7]     // Catch: java.lang.Throwable -> L32
            bvh r8 = (defpackage.bvh) r8     // Catch: java.lang.Throwable -> L32
            r10.I(r8, r6)     // Catch: java.lang.Throwable -> L32
            r10.J(r8)     // Catch: java.lang.Throwable -> L32
            int r7 = r7 + 1
            goto L7b
        L8c:
            r6.b()     // Catch: java.lang.Throwable -> L32
            a41 r11 = r10.e     // Catch: java.lang.Throwable -> L32
            android.os.Handler r11 = r11.getHandler()     // Catch: java.lang.Throwable -> L32
            boolean r7 = r10.J     // Catch: java.lang.Throwable -> L32
            if (r7 != 0) goto La2
            if (r11 == 0) goto La2
            r10.J = r5     // Catch: java.lang.Throwable -> L32
            z1 r7 = r10.L     // Catch: java.lang.Throwable -> L32
            r11.post(r7)     // Catch: java.lang.Throwable -> L32
        La2:
            r4.clear()     // Catch: java.lang.Throwable -> L32
            jgl r11 = r10.q     // Catch: java.lang.Throwable -> L32
            r11.c()     // Catch: java.lang.Throwable -> L32
            jgl r11 = r10.r     // Catch: java.lang.Throwable -> L32
            r11.c()     // Catch: java.lang.Throwable -> L32
            long r7 = r10.i     // Catch: java.lang.Throwable -> L32
            r0.h = r6     // Catch: java.lang.Throwable -> L32
            r0.i = r2     // Catch: java.lang.Throwable -> L32
            r0.l = r3     // Catch: java.lang.Throwable -> L32
            java.lang.Object r11 = defpackage.cn1.I(r7, r0)     // Catch: java.lang.Throwable -> L32
            if (r11 != r1) goto L2f
        Lbd:
            return r1
        Lbe:
            r4.clear()
            kotlin.Unit r10 = kotlin.Unit.a
            return r10
        Lc4:
            r4.clear()
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.g41.l(yk6):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:36:0x00ba  */
    public final boolean m(int i, long j, boolean z) {
        liv livVar;
        if (Intrinsics.f(Looper.getMainLooper().getThread(), Thread.currentThread())) {
            kug kugVarS = s();
            if (!z1o.d(j, 9205357640488583168L) && (((9223372034707292159L & j) + 36028792732385279L) & (-9223372034707292160L)) == 0) {
                if (z) {
                    livVar = hiv.w;
                } else {
                    if (z) {
                        k530.a();
                        return false;
                    }
                    livVar = hiv.v;
                }
                Object[] objArr = kugVarS.c;
                long[] jArr = kugVarS.a;
                int length = jArr.length - 2;
                if (length >= 0) {
                    int i2 = 0;
                    boolean z2 = false;
                    while (true) {
                        long j2 = jArr[i2];
                        if ((((~j2) << 7) & j2 & (-9187201950435737472L)) != -9187201950435737472L) {
                            int i3 = 8 - ((~(i2 - length)) >>> 31);
                            for (int i4 = 0; i4 < i3; i4++) {
                                if ((255 & j2) < 128) {
                                    eiv eivVar = (eiv) objArr[(i2 << 3) + i4];
                                    if (gn1.Z(eivVar.a()).a(j)) {
                                        Object objG = eivVar.b().d.b.g(livVar);
                                        if (objG == null) {
                                            objG = null;
                                        }
                                        byu byuVar = (byu) objG;
                                        if (byuVar != null) {
                                            Function0 function0 = byuVar.a;
                                            if (i < 0) {
                                                if (((Number) function0.invoke()).floatValue() > 0.0f) {
                                                    z2 = true;
                                                }
                                            } else if (((Number) function0.invoke()).floatValue() < ((Number) byuVar.b.invoke()).floatValue()) {
                                                z2 = true;
                                            }
                                        }
                                    }
                                }
                                j2 >>= 8;
                            }
                            if (i3 != 8) {
                                return z2;
                            }
                        }
                        if (i2 == length) {
                            return z2;
                        }
                        i2++;
                    }
                }
            }
        }
        return false;
    }

    public final void n() {
        Trace.beginSection("sendAccessibilitySemanticsStructureChangeEvents");
        try {
            if (v()) {
                B(this.e.getSemanticsOwner().a(), this.I);
            }
            Unit unit = Unit.a;
            Trace.endSection();
            Trace.beginSection("sendSemanticsPropertyChangeEvents");
            try {
                H(s());
                Trace.endSection();
                Trace.beginSection("updateSemanticsNodesCopyAndPanes");
                try {
                    Q();
                } finally {
                    Trace.endSection();
                }
            } catch (Throwable th) {
                Trace.endSection();
                throw th;
            }
        } catch (Throwable th2) {
            Trace.endSection();
            throw th2;
        }
    }

    public final AccessibilityEvent o(int i, int i2) {
        eiv eivVar;
        AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain(i2);
        accessibilityEventObtain.setEnabled(true);
        accessibilityEventObtain.setClassName("android.view.View");
        a41 a41Var = this.e;
        accessibilityEventObtain.setPackageName(a41Var.getContext().getPackageName());
        accessibilityEventObtain.setSource(a41Var, i);
        if (v() && (eivVar = (eiv) s().b(i)) != null) {
            accessibilityEventObtain.setPassword(eivVar.b().d.b.c(hiv.L));
            Object objG = eivVar.b().d.b.g(hiv.o);
            if (objG == null) {
                objG = null;
            }
            boolean zF = Intrinsics.f(objG, Boolean.TRUE);
            if (Build.VERSION.SDK_INT >= 34) {
                n7.t(accessibilityEventObtain, zF);
            }
        }
        return accessibilityEventObtain;
    }

    @Override // android.view.accessibility.AccessibilityManager.AccessibilityStateChangeListener
    public final void onAccessibilityStateChanged(boolean z) {
        this.j = null;
    }

    @Override // android.view.accessibility.AccessibilityManager.TouchExplorationStateChangeListener
    public final void onTouchExplorationStateChanged(boolean z) {
        this.j = null;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        AccessibilityManager accessibilityManager = this.h;
        if (accessibilityManager.isEnabled()) {
            this.j = null;
        }
        accessibilityManager.addAccessibilityStateChangeListener(this);
        accessibilityManager.addTouchExplorationStateChangeListener(this);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        Handler handler = this.e.getHandler();
        handler.getClass();
        handler.removeCallbacks(this.L);
        AccessibilityManager accessibilityManager = this.h;
        accessibilityManager.removeAccessibilityStateChangeListener(this);
        accessibilityManager.removeTouchExplorationStateChangeListener(this);
    }

    public final AccessibilityEvent p(int i, Integer num, Integer num2, Integer num3, CharSequence charSequence) {
        AccessibilityEvent accessibilityEventO = o(i, 8192);
        if (num != null) {
            accessibilityEventO.setFromIndex(num.intValue());
        }
        if (num2 != null) {
            accessibilityEventO.setToIndex(num2.intValue());
        }
        if (num3 != null) {
            accessibilityEventO.setItemCount(num3.intValue());
        }
        if (charSequence != null) {
            accessibilityEventO.getText().add(charSequence);
        }
        return accessibilityEventO;
    }

    public final int q(civ civVar) {
        whv whvVar = civVar.d;
        if (!whvVar.b.c(hiv.a)) {
            liv livVar = hiv.H;
            if (whvVar.b.c(livVar)) {
                return (int) (((tny) whvVar.k(livVar)).a & 4294967295L);
            }
        }
        return this.u;
    }

    public final int r(civ civVar) {
        whv whvVar = civVar.d;
        if (!whvVar.b.c(hiv.a)) {
            liv livVar = hiv.H;
            if (whvVar.b.c(livVar)) {
                return (int) (((tny) whvVar.k(livVar)).a >> 32);
            }
        }
        return this.u;
    }

    public final kug s() {
        if (this.y) {
            this.y = false;
            a41 a41Var = this.e;
            this.A = b0f.n(a41Var.getSemanticsOwner(), qa0.l);
            if (v()) {
                jgl jglVar = this.A;
                Resources resources = a41Var.getContext().getResources();
                hgl hglVar = this.C;
                hglVar.a();
                hgl hglVar2 = this.D;
                hglVar2.a();
                eiv eivVar = (eiv) jglVar.b(-1);
                civ civVarB = eivVar != null ? eivVar.b() : null;
                civVarB.getClass();
                ArrayList arrayListB = niv.b(civVarB, new gp(jglVar, (byte) 5), new gp(resources, (byte) 6), a.c(civVarB));
                int i = 1;
                int size = arrayListB.size() - 1;
                if (1 <= size) {
                    while (true) {
                        int i2 = ((civ) arrayListB.get(i - 1)).f;
                        int i3 = ((civ) arrayListB.get(i)).f;
                        hglVar.f(i2, i3);
                        hglVar2.f(i3, i2);
                        if (i == size) {
                            break;
                        }
                        i++;
                    }
                }
            }
        }
        return this.A;
    }

    /* JADX WARN: Code duplicated, block: B:36:0x0077 A[LOOP:0: B:4:0x0016->B:36:0x0077, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:47:0x007a A[EDGE_INSN: B:47:0x007a->B:37:0x007a BREAK  A[LOOP:0: B:4:0x0016->B:36:0x0077], SYNTHETIC] */
    public final zis u(civ civVar, Rect rect, rwv rwvVar) {
        e41 e41Var = new e41(rwvVar);
        bvh bvhVar = civVar.c;
        n7l n7lVar = (n7l) bvhVar.G.g;
        wt8 wt8Var = null;
        if ((n7lVar.e & 8) != 0) {
            loop0: while (n7lVar != null) {
                if ((n7lVar.d & 8) == 0) {
                    if ((n7lVar.e & 8) != 0) {
                        break;
                        break;
                    }
                    n7lVar = n7lVar.g;
                } else {
                    n7l n7lVarT0 = n7lVar;
                    cil cilVar = null;
                    while (n7lVarT0 != null) {
                        if (n7lVarT0 instanceof zhv) {
                            ((zhv) n7lVarT0).T(e41Var);
                            if (e41Var.a()) {
                                wt8Var = n7lVarT0;
                                break loop0;
                            }
                        } else if ((n7lVarT0.d & 8) != 0 && (n7lVarT0 instanceof du8)) {
                            int i = 0;
                            for (n7l n7lVar2 = ((du8) n7lVarT0).q; n7lVar2 != null; n7lVar2 = n7lVar2.g) {
                                if ((n7lVar2.d & 8) != 0) {
                                    i++;
                                    if (i == 1) {
                                        n7lVarT0 = n7lVar2;
                                    } else {
                                        if (cilVar == null) {
                                            cilVar = new cil(new n7l[16]);
                                        }
                                        if (n7lVarT0 != null) {
                                            cilVar.c(n7lVarT0);
                                            n7lVarT0 = null;
                                        }
                                        cilVar.c(n7lVar2);
                                    }
                                }
                            }
                            if (i == 1) {
                            }
                        }
                        n7lVarT0 = ln1.t0(cilVar);
                    }
                    if ((n7lVar.e & 8) != 0) {
                        break;
                    }
                    n7lVar = n7lVar.g;
                }
            }
        }
        wt8 wt8Var2 = (zhv) wt8Var;
        if (wt8Var2 == null || !((n7l) wt8Var2).b.o) {
            return szr.k((w4n) bvhVar.G.e, false);
        }
        w4n w4nVarX0 = ln1.x0(wt8Var2);
        zis zisVarA = szr.t(w4nVarX0).A(w4nVarX0, false);
        Rect rectM = M(zisVarA.a, zisVarA.b, zisVarA.c, zisVarA.d);
        float f = rectM.left - rect.left;
        float f2 = rectM.top - rect.top;
        return new zis(f, f2, rectM.width() + f, rectM.height() + f2);
    }

    public final boolean v() {
        AccessibilityManager accessibilityManager = this.h;
        if (!accessibilityManager.isEnabled()) {
            return false;
        }
        List<AccessibilityServiceInfo> enabledAccessibilityServiceList = this.j;
        if (enabledAccessibilityServiceList == null) {
            enabledAccessibilityServiceList = accessibilityManager.getEnabledAccessibilityServiceList(-1);
            this.j = enabledAccessibilityServiceList;
        }
        return !enabledAccessibilityServiceList.isEmpty();
    }

    public final void w(bvh bvhVar) {
        if (this.w.add(bvhVar)) {
            this.x.mo44trySendJP2dKIU(Unit.a);
        }
    }
}
