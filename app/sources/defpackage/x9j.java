package defpackage;

import android.content.Context;
import android.location.LocationListener;
import android.location.LocationManager;
import android.location.LocationRequest;
import android.os.Build;
import android.os.Bundle;
import android.os.Looper;
import android.text.Spanned;
import android.text.TextWatcher;
import android.view.ViewStructure;
import android.view.autofill.AutofillId;
import android.view.autofill.AutofillValue;
import android.widget.TextView;
import androidx.compose.foundation.b;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import ch.qos.logback.classic.Level;
import ch.qos.logback.core.net.SyslogConstants;
import com.qazaqtour.qazaqtour.R;
import com.qazaqtour.qazaqtour.ui.trail.reviews.TrailAddReviewFragment;
import io.netty.handler.codec.http.HttpConstants;
import java.io.File;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public abstract class x9j {
    public static Class a;
    public static Method b;
    public static final /* synthetic */ int c = 0;

    public static final x8k A(List list, long j) {
        Object next;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            next = it.next();
            if (((x8k) next).c() == j) {
                return (x8k) next;
            }
        }
        next = null;
        return (x8k) next;
    }

    public static bqj B(f620 f620Var) {
        bqj bqjVar = new bqj();
        bqjVar.put("emb.user_session_start_ts", Long.valueOf(f620Var.g()));
        bqjVar.put("emb.user_session_id", f620Var.a());
        bqjVar.put("emb.user_session_number", Long.valueOf(f620Var.b()));
        bqjVar.put("emb.user_session_max_duration_seconds", Long.valueOf(f620Var.i()));
        bqjVar.put("emb.user_session_inactivity_timeout_seconds", Long.valueOf(f620Var.c()));
        if (Intrinsics.f(f620Var.d(), Boolean.TRUE)) {
            bqjVar.put("emb.is_background_only_part", "1");
        }
        return bqjVar.b();
    }

    public static final boolean C(Bundle bundle, String str) {
        str.getClass();
        boolean z = bundle.getBoolean(str, false);
        if (z || !bundle.getBoolean(str, true)) {
            return z;
        }
        baj.X(str);
        throw null;
    }

    public static final Boolean D(Bundle bundle) {
        boolean z = bundle.getBoolean("android-support-nav:controller:deepLinkHandled", false);
        if (z || !bundle.getBoolean("android-support-nav:controller:deepLinkHandled", true)) {
            return Boolean.valueOf(z);
        }
        return null;
    }

    public static final double E(Bundle bundle, String str) {
        str.getClass();
        double d = bundle.getDouble(str, Double.MIN_VALUE);
        if (d != Double.MIN_VALUE || bundle.getDouble(str, Double.MAX_VALUE) != Double.MAX_VALUE) {
            return d;
        }
        baj.X(str);
        throw null;
    }

    public static final float F(Bundle bundle, String str) {
        str.getClass();
        float f = bundle.getFloat(str, Float.MIN_VALUE);
        if (f != Float.MIN_VALUE || bundle.getFloat(str, Float.MAX_VALUE) != Float.MAX_VALUE) {
            return f;
        }
        baj.X(str);
        throw null;
    }

    public static final int G(Bundle bundle, String str) {
        str.getClass();
        int i = bundle.getInt(str, Level.ALL_INT);
        if (i != Integer.MIN_VALUE || bundle.getInt(str, Integer.MAX_VALUE) != Integer.MAX_VALUE) {
            return i;
        }
        baj.X(str);
        throw null;
    }

    public static final int[] H(Bundle bundle, String str) {
        str.getClass();
        int[] intArray = bundle.getIntArray(str);
        if (intArray != null) {
            return intArray;
        }
        baj.X(str);
        throw null;
    }

    public static final oqr I(pqr pqrVar) {
        pqrVar.getClass();
        switch (uqr.a[pqrVar.ordinal()]) {
            case 1:
                return new oqr("GenericError", 6);
            case 2:
                return new oqr("NetworkError", 12);
            case 3:
                return new oqr("ServiceDisconnected", -1);
            case 4:
                return new oqr("BillingUnavailable", 3);
            case 5:
                return new oqr("ItemAlreadyOwned", 7);
            case 6:
                return new oqr("ItemNotOwned", 8);
            case 7:
                return new oqr("FeatureNotSupported", -2);
            case 8:
                return new oqr("ItemUnavailable", 4);
            case 9:
                return new oqr("DeveloperError", 5);
            case 10:
                return new oqr("BadProductId", 999);
            case 11:
                return new oqr("NoActivityFound", 998);
            default:
                k530.a();
                return null;
        }
    }

    public static final long J(Bundle bundle, String str) {
        str.getClass();
        long j = bundle.getLong(str, Long.MIN_VALUE);
        if (j != Long.MIN_VALUE || bundle.getLong(str, Long.MAX_VALUE) != Long.MAX_VALUE) {
            return j;
        }
        baj.X(str);
        throw null;
    }

    public static final ArrayList K(Bundle bundle, String str, ceh cehVar) {
        str.getClass();
        cehVar.getClass();
        ArrayList arrayListH = Build.VERSION.SDK_INT >= 34 ? q6c.h(bundle, str, vbh.E(cehVar)) : bundle.getParcelableArrayList(str);
        if (arrayListH != null) {
            return arrayListH;
        }
        baj.X(str);
        throw null;
    }

    public static final Bundle L(Bundle bundle, String str) {
        str.getClass();
        Bundle bundle2 = bundle.getBundle(str);
        if (bundle2 != null) {
            return bundle2;
        }
        baj.X(str);
        throw null;
    }

    public static final Bundle M(Bundle bundle, String str) {
        return bundle.getBundle(str);
    }

    public static final String N(Bundle bundle, String str) {
        str.getClass();
        String string = bundle.getString(str);
        if (string != null) {
            return string;
        }
        baj.X(str);
        throw null;
    }

    public static final String[] O(Bundle bundle, String str) {
        str.getClass();
        String[] stringArray = bundle.getStringArray(str);
        if (stringArray != null) {
            return stringArray;
        }
        baj.X(str);
        throw null;
    }

    public static final ArrayList P(Bundle bundle, String str) {
        str.getClass();
        ArrayList<String> stringArrayList = bundle.getStringArrayList(str);
        if (stringArrayList != null) {
            return stringArrayList;
        }
        baj.X(str);
        throw null;
    }

    public static final ArrayList Q(Bundle bundle) {
        return bundle.getStringArrayList("classes_to_restore");
    }

    public static String R(TextView textView) {
        return textView.getText().toString();
    }

    public static final boolean S(Bundle bundle) {
        return bundle.isEmpty();
    }

    public static boolean T(f620 f620Var, cr4 cr4Var) {
        return cr4Var.d() - f620Var.k() > f620Var.c() * 1000;
    }

    public static final boolean U(Bundle bundle, String str) {
        str.getClass();
        return v(bundle, str) && bundle.get(str) == null;
    }

    public static boolean V(f620 f620Var, cr4 cr4Var) {
        return cr4Var.d() - f620Var.g() > f620Var.i() * 1000;
    }

    public static final UUID W(long j) {
        return new UUID(1L, j);
    }

    public static TrailAddReviewFragment X(long j, long j2, long j3, pjt pjtVar) {
        pjtVar.getClass();
        TrailAddReviewFragment trailAddReviewFragment = new TrailAddReviewFragment();
        Bundle bundle = new Bundle();
        bundle.putLong("KEY_TRAIL_ID", j);
        bundle.putLong("KEY_REVIEW_LOCAL_ID", j2);
        bundle.putLong("KEY_REVIEW_REMOTE_ID", j3);
        bundle.putString("KEY_REVIEW_SOURCE_NAME", pjtVar.name());
        trailAddReviewFragment.setArguments(bundle);
        return trailAddReviewFragment;
    }

    public static final List Y(lad ladVar, ejo ejoVar, rk5 rk5Var, int i) {
        ladVar.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.F0(-1965835971);
        if (!((p7k) hvo.u(ladVar.p4(), wceVar, 0).getValue()).e) {
            wceVar.w(false);
            return null;
        }
        bgg bggVar = ejoVar.a;
        tfg tfgVar = ejoVar.f;
        ArrayList arrayList = new ArrayList(jz4.q(10, tfgVar));
        Iterator it = tfgVar.b.iterator();
        while (it.hasNext()) {
            arrayList.add(((wor) it.next()).a);
        }
        Set setQ0 = CollectionsKt.Q0(arrayList);
        uac uacVar = ejoVar.g.a;
        i(new gko(bggVar, setQ0, uacVar != null ? Integer.valueOf(uacVar.a) : null, ejoVar.h), ladVar, wceVar, ((i << 3) & SyslogConstants.LOG_ALERT) | 8);
        List list = (List) hvo.t(ladVar.x(), y9a.b, null, null, null, wceVar, 48, 14).getValue();
        wceVar.w(false);
        return list;
    }

    /* JADX WARN: Code duplicated, block: B:112:0x0297  */
    /* JADX WARN: Code duplicated, block: B:168:0x036a  */
    /* JADX WARN: Code duplicated, block: B:173:0x0372  */
    /* JADX WARN: Code duplicated, block: B:177:0x0383  */
    /* JADX WARN: Code duplicated, block: B:180:0x0389  */
    /* JADX WARN: Code duplicated, block: B:182:0x0394 A[LOOP:5: B:181:0x0392->B:182:0x0394, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:191:0x03cd  */
    /* JADX WARN: Code duplicated, block: B:193:0x03d4  */
    /* JADX WARN: Code duplicated, block: B:195:0x03dd  */
    /* JADX WARN: Code duplicated, block: B:198:0x0195 A[EDGE_INSN: B:198:0x0195->B:68:0x0195 BREAK  A[LOOP:0: B:7:0x003c->B:66:0x0173], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:236:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:237:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:65:0x0171 A[DONT_INVERT, PHI: r6 r20 r21 r22 r23 r24 r25 r26 r27 r28 r29
  0x0171: PHI (r6v12 y41) = (r6v11 y41), (r6v13 y41) binds: [B:8:0x004b, B:64:0x016f] A[DONT_GENERATE, DONT_INLINE]
  0x0171: PHI (r20v6 boolean) = (r20v5 boolean), (r20v7 boolean) binds: [B:8:0x004b, B:64:0x016f] A[DONT_GENERATE, DONT_INLINE]
  0x0171: PHI (r21v7 bxy) = (r21v6 bxy), (r21v8 bxy) binds: [B:8:0x004b, B:64:0x016f] A[DONT_GENERATE, DONT_INLINE]
  0x0171: PHI (r22v5 vf1) = (r22v4 vf1), (r22v6 vf1) binds: [B:8:0x004b, B:64:0x016f] A[DONT_GENERATE, DONT_INLINE]
  0x0171: PHI (r23v5 x51) = (r23v4 x51), (r23v6 x51) binds: [B:8:0x004b, B:64:0x016f] A[DONT_GENERATE, DONT_INLINE]
  0x0171: PHI (r24v6 ii6) = (r24v5 ii6), (r24v7 ii6) binds: [B:8:0x004b, B:64:0x016f] A[DONT_GENERATE, DONT_INLINE]
  0x0171: PHI (r25v6 java.lang.Boolean) = (r25v5 java.lang.Boolean), (r25v7 java.lang.Boolean) binds: [B:8:0x004b, B:64:0x016f] A[DONT_GENERATE, DONT_INLINE]
  0x0171: PHI (r26v8 put) = (r26v7 put), (r26v9 put) binds: [B:8:0x004b, B:64:0x016f] A[DONT_GENERATE, DONT_INLINE]
  0x0171: PHI (r27v6 boolean) = (r27v5 boolean), (r27v7 boolean) binds: [B:8:0x004b, B:64:0x016f] A[DONT_GENERATE, DONT_INLINE]
  0x0171: PHI (r28v6 boolean) = (r28v5 boolean), (r28v7 boolean) binds: [B:8:0x004b, B:64:0x016f] A[DONT_GENERATE, DONT_INLINE]
  0x0171: PHI (r29v6 java.lang.Integer) = (r29v5 java.lang.Integer), (r29v7 java.lang.Integer) binds: [B:8:0x004b, B:64:0x016f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:66:0x0173 A[LOOP:0: B:7:0x003c->B:66:0x0173, LOOP_END] */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void Z(ViewStructure viewStructure, bvh bvhVar, AutofillId autofillId, String str, bjs bjsVar) {
        long j;
        long j2;
        char c2;
        long j3;
        boolean zBooleanValue;
        bxy bxyVar;
        vf1 vf1Var;
        x51 x51Var;
        put putVar;
        y41 y41Var;
        boolean z;
        ii6 ii6Var;
        Boolean bool;
        boolean z2;
        Integer num;
        int i;
        List list;
        Integer numValueOf;
        boolean z3;
        boolean z4;
        boolean z5;
        String strZ;
        int size;
        String strO;
        String[] strArrR;
        String[] strArrR2;
        long[] jArr;
        Object[] objArr;
        int i2;
        long[] jArr2;
        Object[] objArr2;
        bxy bxyVar2;
        vf1 vf1Var2;
        x51 x51Var2;
        put putVar2;
        liv livVar = hiv.a;
        liv livVar2 = vhv.a;
        whv whvVarY = bvhVar.y();
        int i3 = 8;
        if (whvVarY != null) {
            nhl nhlVar = whvVarY.b;
            Object[] objArr3 = nhlVar.b;
            j = 128;
            Object[] objArr4 = nhlVar.c;
            long[] jArr3 = nhlVar.a;
            int length = jArr3.length - 2;
            if (length >= 0) {
                zBooleanValue = true;
                int i4 = 0;
                y41Var = null;
                j2 = 255;
                z = false;
                bxyVar2 = null;
                vf1Var2 = null;
                x51Var2 = null;
                ii6Var = null;
                bool = null;
                putVar2 = null;
                z2 = false;
                num = null;
                c2 = 7;
                while (true) {
                    long j4 = jArr3[i4];
                    j3 = -9187201950435737472L;
                    if ((((~j4) << 7) & j4 & (-9187201950435737472L)) == -9187201950435737472L) {
                        if (i4 != length) {
                            break;
                            break;
                        }
                        i4++;
                    } else {
                        int i5 = 8 - ((~(i4 - length)) >>> 31);
                        for (int i6 = 0; i6 < i5; i6++) {
                            if ((j4 & 255) < 128) {
                                int i7 = (i4 << 3) + i6;
                                Object obj = objArr3[i7];
                                Object obj2 = objArr4[i7];
                                liv livVar3 = (liv) obj;
                                if (Intrinsics.f(livVar3, hiv.s)) {
                                    obj2.getClass();
                                    y41Var = (y41) obj2;
                                } else if (Intrinsics.f(livVar3, hiv.a)) {
                                    obj2.getClass();
                                    CharSequence charSequence = (String) CollectionsKt.firstOrNull((List) obj2);
                                    if (charSequence != null) {
                                        viewStructure.setContentDescription(charSequence);
                                    }
                                } else if (Intrinsics.f(livVar3, hiv.r)) {
                                    obj2.getClass();
                                    ii6Var = (ii6) obj2;
                                } else if (Intrinsics.f(livVar3, hiv.t)) {
                                    obj2.getClass();
                                    x51Var2 = (x51) obj2;
                                } else if (Intrinsics.f(livVar3, hiv.G)) {
                                    obj2.getClass();
                                    vf1Var2 = (vf1) obj2;
                                } else if (Intrinsics.f(livVar3, hiv.l)) {
                                    obj2.getClass();
                                    viewStructure.setFocused(((Boolean) obj2).booleanValue());
                                } else if (Intrinsics.f(livVar3, hiv.P)) {
                                    obj2.getClass();
                                    num = (Integer) obj2;
                                } else if (Intrinsics.f(livVar3, hiv.L)) {
                                    z2 = true;
                                } else if (Intrinsics.f(livVar3, hiv.o)) {
                                    obj2.getClass();
                                    zBooleanValue = ((Boolean) obj2).booleanValue();
                                } else if (Intrinsics.f(livVar3, hiv.z)) {
                                    obj2.getClass();
                                    putVar2 = (put) obj2;
                                } else if (Intrinsics.f(livVar3, hiv.J)) {
                                    obj2.getClass();
                                    bool = (Boolean) obj2;
                                } else if (Intrinsics.f(livVar3, hiv.K)) {
                                    obj2.getClass();
                                    bxyVar2 = (bxy) obj2;
                                } else if (Intrinsics.f(livVar3, vhv.b)) {
                                    viewStructure.setClickable(true);
                                } else if (Intrinsics.f(livVar3, vhv.c)) {
                                    viewStructure.setLongClickable(true);
                                } else if (Intrinsics.f(livVar3, vhv.w)) {
                                    viewStructure.setFocusable(true);
                                } else if (Intrinsics.f(livVar3, vhv.k)) {
                                    z = true;
                                }
                            }
                            j4 >>= 8;
                        }
                        if (i5 != 8) {
                            break;
                        } else if (i4 != length) {
                            break;
                        } else {
                            i4++;
                        }
                    }
                }
            } else {
                j2 = 255;
                c2 = 7;
                j3 = -9187201950435737472L;
                zBooleanValue = true;
                y41Var = null;
                z = false;
                bxyVar2 = null;
                vf1Var2 = null;
                x51Var2 = null;
                ii6Var = null;
                bool = null;
                putVar2 = null;
                z2 = false;
                num = null;
            }
            bxyVar = bxyVar2;
            vf1Var = vf1Var2;
            x51Var = x51Var2;
            putVar = putVar2;
        } else {
            j = 128;
            j2 = 255;
            c2 = 7;
            j3 = -9187201950435737472L;
            zBooleanValue = true;
            bxyVar = null;
            vf1Var = null;
            x51Var = null;
            putVar = null;
            y41Var = null;
            z = false;
            ii6Var = null;
            bool = null;
            z2 = false;
            num = null;
        }
        whv whvVarY2 = bvhVar.y();
        if (whvVarY2 != null && whvVarY2.d && !whvVarY2.e) {
            whvVarY2 = whvVarY2.f();
            ygl yglVar = new ygl(((ail) bvhVar.o()).b.d);
            yglVar.c(bvhVar.o());
            while (yglVar.k()) {
                bvh bvhVar2 = (bvh) yglVar.m(yglVar.b - 1);
                whv whvVarY3 = bvhVar2.y();
                if (whvVarY3 != null && !whvVarY3.d) {
                    whvVarY2.l(whvVarY3);
                    if (!whvVarY3.e) {
                        yglVar.c(bvhVar2.o());
                    }
                }
            }
        }
        if (whvVarY2 != null) {
            nhl nhlVar2 = whvVarY2.b;
            Object[] objArr5 = nhlVar2.b;
            Object[] objArr6 = nhlVar2.c;
            long[] jArr4 = nhlVar2.a;
            int length2 = jArr4.length - 2;
            if (length2 >= 0) {
                i = 1;
                int i8 = 0;
                list = null;
                while (true) {
                    long j5 = jArr4[i8];
                    int i9 = i3;
                    int i10 = i8;
                    if ((((~j5) << c2) & j5 & j3) != j3) {
                        int i11 = 8 - ((~(i10 - length2)) >>> 31);
                        int i12 = 0;
                        while (i12 < i11) {
                            if ((j5 & j2) < j) {
                                int i13 = (i10 << 3) + i12;
                                Object obj3 = objArr5[i13];
                                Object obj4 = objArr6[i13];
                                jArr2 = jArr4;
                                liv livVar4 = (liv) obj3;
                                objArr2 = objArr5;
                                if (Intrinsics.f(livVar4, hiv.j)) {
                                    viewStructure.setEnabled(false);
                                } else if (Intrinsics.f(livVar4, hiv.C)) {
                                    obj4.getClass();
                                    list = (List) obj4;
                                }
                            } else {
                                jArr2 = jArr4;
                                objArr2 = objArr5;
                            }
                            j5 >>= i9;
                            i12++;
                            objArr5 = objArr2;
                            jArr4 = jArr2;
                        }
                        jArr = jArr4;
                        objArr = objArr5;
                        i2 = i9;
                        if (i11 != i2) {
                            break;
                        }
                    } else {
                        jArr = jArr4;
                        objArr = objArr5;
                        i2 = i9;
                    }
                    if (i10 == length2) {
                        break;
                    }
                    i8 = i10 + 1;
                    i3 = i2;
                    objArr5 = objArr;
                    jArr4 = jArr;
                }
            } else {
                i = 1;
                list = null;
            }
        } else {
            i = 1;
            list = null;
        }
        Integer numValueOf2 = Integer.valueOf(bvhVar.c);
        if (bvhVar.w() == null) {
            numValueOf2 = null;
        }
        int iIntValue = numValueOf2 != null ? numValueOf2.intValue() : -1;
        viewStructure.setAutofillId(autofillId, iIntValue);
        viewStructure.setId(iIntValue, str, null, null);
        if (y41Var != null) {
            numValueOf = Integer.valueOf(y41Var.a);
        } else if (z) {
            numValueOf = Integer.valueOf(i);
        } else {
            numValueOf = bxyVar != null ? 2 : null;
        }
        if (numValueOf != null) {
            viewStructure.setAutofillType(numValueOf.intValue());
        }
        if (vf1Var != null) {
            viewStructure.setAutofillValue(AutofillValue.forText(cb60.t(vf1Var.c)));
        }
        if (x51Var != null) {
            viewStructure.setAutofillValue(x51Var.a);
        }
        if (ii6Var != null && (strArrR2 = p510.R(ii6Var)) != null) {
            viewStructure.setAutofillHints(strArrR2);
        }
        bjsVar.b.v(bvhVar.c, new yvq(viewStructure, null == true ? 1 : 0));
        if (bool != null) {
            viewStructure.setSelected(bool.booleanValue());
        }
        if (bxyVar != null) {
            viewStructure.setCheckable(i);
            viewStructure.setChecked(bxyVar == bxy.On);
        } else if (bool != null && (putVar == null || putVar.a != 4)) {
            viewStructure.setCheckable(true);
            viewStructure.setChecked(bool.booleanValue());
        }
        ii6.a.getClass();
        String str2 = (String) w52.w(p510.R(fi6.b));
        if (ii6Var != null && (strArrR = p510.R(ii6Var)) != null) {
            boolean zT = w52.t(str2, strArrR);
            z3 = true;
            Object[] objArr7 = zT;
            if (!z2 || objArr7 == true) {
                z4 = z3;
            } else {
                z4 = false;
            }
            if (!z4 || zBooleanValue) {
                z5 = z3;
            } else {
                z5 = false;
            }
            viewStructure.setDataIsSensitive(z5);
            viewStructure.setVisibility(((w4n) bvhVar.G.e).q1() ? 4 : 0);
            if (list != null) {
                size = list.size();
                strO = "";
                for (int i14 = 0; i14 < size; i14++) {
                    strO = u.o(new StringBuilder(strO), ((vf1) list.get(i14)).c, '\n');
                }
                viewStructure.setText(strO);
                viewStructure.setClassName("android.widget.TextView");
            }
            if (((ail) bvhVar.o()).isEmpty() && putVar != null && (strZ = qri.Z(putVar.a)) != null) {
                viewStructure.setClassName(strZ);
            }
            if (z) {
                viewStructure.setClassName("android.widget.EditText");
                if (num != null) {
                    viewStructure.setMaxTextLength(num.intValue());
                }
                if (z4) {
                    viewStructure.setInputType(129);
                }
            }
        }
        z3 = true;
        if (z2) {
            z4 = z3;
        } else {
            z4 = z3;
        }
        if (z4) {
            z5 = z3;
        } else {
            z5 = z3;
        }
        viewStructure.setDataIsSensitive(z5);
        viewStructure.setVisibility(((w4n) bvhVar.G.e).q1() ? 4 : 0);
        if (list != null) {
            size = list.size();
            strO = "";
            while (i14 < size) {
                strO = u.o(new StringBuilder(strO), ((vf1) list.get(i14)).c, '\n');
            }
            viewStructure.setText(strO);
            viewStructure.setClassName("android.widget.TextView");
        }
        if (((ail) bvhVar.o()).isEmpty()) {
            viewStructure.setClassName(strZ);
        }
        if (z) {
            viewStructure.setClassName("android.widget.EditText");
            if (num != null) {
                viewStructure.setMaxTextLength(num.intValue());
            }
            if (z4) {
                viewStructure.setInputType(129);
            }
        }
    }

    public static final void a(int i, rk5 rk5Var, o7l o7lVar, Function0 function0) {
        int i2;
        o7l o7lVar2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1368270427);
        if ((i & 6) == 0) {
            i2 = (wceVar.j(function0) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        int i3 = i2 | 48;
        if (wceVar.t0(i3 & 1, (i3 & 19) != 18)) {
            o7lVar2 = l7l.b;
            o7l o7lVarJ0 = ut3.J0(phw.e(o7lVar2, 1.0f), 0.0f, y29.E, 0.0f, 0.0f, 13);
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
            ofj ofjVar = ofj.p;
            tf20 tf20Var = new tf20(ja3Var);
            String strH = cy3.h(R.string.button_back_on_click_label, 0, wceVar);
            put putVar = new put(0);
            boolean z = (i3 & 14) == 4;
            Object objO0 = wceVar.o0();
            if (z || objO0 == qk5.a) {
                objO0 = new eaw(function0, (byte) 6);
                wceVar.R0(objO0);
            }
            o7l o7lVarC = b.c(tf20Var, false, strH, putVar, (Function0) objO0, 9);
            zfx.a.getClass();
            mx8 mx8Var = mx8.a;
            ofjVar.o(bx8.l, cy3.h(R.string.button_back_content_description, 0, wceVar), o7lVarC, m8g.Large, null, wceVar, 3072, 16);
            wceVar.w(true);
        } else {
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new st(function0, o7lVar2, i, (byte) 25);
        }
    }

    public static void a0(TextView textView, CharSequence charSequence) {
        CharSequence text = textView.getText();
        if (charSequence != text) {
            if (charSequence == null && text.length() == 0) {
                return;
            }
            if (!(charSequence instanceof Spanned)) {
                if ((charSequence == null) == (text == null)) {
                    if (charSequence == null) {
                        return;
                    }
                    int length = charSequence.length();
                    if (length == text.length()) {
                        for (int i = 0; i < length; i++) {
                            if (charSequence.charAt(i) == text.charAt(i)) {
                            }
                        }
                        return;
                    }
                }
            } else if (charSequence.equals(text)) {
                return;
            }
            textView.setText(charSequence);
        }
    }

    public static final void b(lsk lskVar, Function1 function1, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(2100934339);
        int i2 = (wceVar.j(lskVar) ? 4 : 2) | i | (wceVar.j(function1) ? 32 : 16);
        byte b2 = 18;
        if (wceVar.t0(i2 & 1, (i2 & 19) != 18)) {
            chg.y.C(new apy("Metadata Toolbox"), null, 0.0f, 0.0f, null, null, false, null, szr.K(1995247526, wceVar, new sbe(function1, lskVar, b2)), wceVar, 905969664, 254);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new voh(lskVar, function1, i, (byte) 22);
        }
    }

    public static void b0(TextView textView, yzg yzgVar) {
        TextWatcher xo4Var = yzgVar == null ? null : new xo4(yzgVar, (byte) 3);
        int i = ypi.a;
        Object tag = textView.getTag(R.id.textWatcher);
        textView.setTag(R.id.textWatcher, xo4Var);
        TextWatcher textWatcher = (TextWatcher) tag;
        if (textWatcher != null) {
            textView.removeTextChangedListener(textWatcher);
        }
        if (xo4Var != null) {
            textView.addTextChangedListener(xo4Var);
        }
    }

    public static final void c(z0y z0yVar, Function0 function0, rk5 rk5Var, int i) {
        int i2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(423380508);
        if ((i & 6) == 0) {
            i2 = i | (wceVar.h(z0yVar) ? 4 : 2);
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar.j(function0) ? 32 : 16;
        }
        if (wceVar.t0(i2 & 1, (i2 & 19) != 18)) {
            vlf vlfVar = vlf.u;
            bpy bpyVar = new bpy(z0yVar.a);
            mx8 mx8Var = zfx.a;
            vlfVar.I(bpyVar, null, null, l29.d, uiy.Size200, 0, 0, null, null, null, wceVar, 24576, 0, 998);
            wceVar = wceVar;
            float f = y29.C;
            l7l l7lVar = l7l.b;
            e78.d(wceVar, phw.g(l7lVar, f));
            e(R.string.sync_status_last_attempted_label, z0yVar.b, wceVar, 0);
            if (z0yVar.c) {
                wceVar.F0(-1389719426);
                e78.d(wceVar, phw.g(l7lVar, y29.G));
                jy9.r.E(new bpy(R.string.sync_status_rerun_list_button), new bpy(R.string.sync_status_rerun_list_button), function0, phw.e(l7lVar, 1.0f), null, false, false, null, null, 0, 0, wceVar, ((i2 << 3) & 896) | 3072, 4080);
                wceVar.w(false);
            } else {
                wceVar.F0(-1389373466);
                wceVar.w(false);
            }
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new lux(z0yVar, function0, i, (byte) 1);
        }
    }

    public static final int c0(Bundle bundle) {
        return bundle.size();
    }

    public static final void d(a1y a1yVar, rk5 rk5Var, int i) {
        int i2;
        byte b2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-178253384);
        if ((i & 6) == 0) {
            i2 = i | (wceVar.h(a1yVar) ? 4 : 2);
        } else {
            i2 = i;
        }
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            vlf vlfVar = vlf.u;
            bpy bpyVar = new bpy(R.string.sync_status_up_to_date);
            mx8 mx8Var = zfx.a;
            b2 = 0;
            vlfVar.I(bpyVar, null, null, l29.d, uiy.Size200, 0, 0, null, null, null, wceVar, 24576, 0, 998);
            e78.d(wceVar, phw.g(l7l.b, y29.C));
            e(R.string.sync_status_last_synced_label, a1yVar.a, wceVar, 0);
        } else {
            b2 = 0;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new y0y(a1yVar, i, b2);
        }
    }

    public static final cpy d0(String str) {
        String string;
        if (str != null && (string = StringsKt.r0(str).toString()) != null) {
            if (string.length() <= 0) {
                string = null;
            }
            if (string != null) {
                return new apy(string);
            }
        }
        return new bpy(R.string.trip_assistant_result_error_description);
    }

    public static final void e(int i, String str, rk5 rk5Var, int i2) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1195867468);
        int i3 = (wceVar.f(i) ? 4 : 2) | i2 | (wceVar.h(str) ? 32 : 16);
        if (wceVar.t0(i3 & 1, (i3 & 19) != 18)) {
            idu iduVarA = hdu.a(new j42(y29.A, true, new b31((byte) 25)), jy9.l, wceVar, 0);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, l7l.b);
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
            bpy bpyVar = new bpy(i);
            mx8 mx8Var = zfx.a;
            o29 o29Var = o29.d;
            uiy uiyVar = uiy.Size100;
            vlfVar.I(bpyVar, null, null, o29Var, uiyVar, 0, 0, null, null, null, wceVar, 24576, 0, 998);
            vlfVar.I(new apy(str), null, null, o29Var, uiyVar, 0, 0, null, null, null, wceVar, 24576, 0, 998);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new z94(i, str, i2, (byte) 4);
        }
    }

    public static final ufx e0(wbv wbvVar) {
        wbvVar.getClass();
        int i = xbv.a[wbvVar.ordinal()];
        if (i == 1) {
            mx8 mx8Var = zfx.a;
            return j09.d;
        }
        if (i == 2) {
            mx8 mx8Var2 = zfx.a;
            return f09.d;
        }
        if (i == 3) {
            mx8 mx8Var3 = zfx.a;
            return g09.d;
        }
        if (i == 4) {
            mx8 mx8Var4 = zfx.a;
            return h09.d;
        }
        if (i == 5) {
            mx8 mx8Var5 = zfx.a;
            return i09.d;
        }
        k530.a();
        return null;
    }

    public static final void f(rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1294134998);
        if (wceVar.t0(i & 1, i != 0)) {
            vlf vlfVar = vlf.u;
            bpy bpyVar = new bpy(R.string.sync_status_loading);
            mx8 mx8Var = zfx.a;
            vlfVar.I(bpyVar, null, null, o29.d, uiy.Size200, 0, 0, null, null, null, wceVar, 24576, 0, 998);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new xhw(i, (byte) 11);
        }
    }

    public static final upa f0(xz6 xz6Var) {
        vpa vpaVar;
        eqa eqaVar;
        vie vieVar = xz6Var.a;
        double d = vieVar.b;
        double d2 = vieVar.c;
        n3l n3lVar = vieVar.d;
        xpa xpaVar = new xpa(d, d2, n3lVar != null ? Double.valueOf(n3lVar.a) : null);
        String str = xz6Var.b;
        double d3 = xz6Var.c;
        h17 h17Var = xz6Var.d;
        if (h17Var instanceof e17) {
            switch (yzt.a[((e17) h17Var).a.ordinal()]) {
                case 1:
                    eqaVar = eqa.Start;
                    break;
                case 2:
                    eqaVar = eqa.End;
                    break;
                case 3:
                    eqaVar = eqa.Continue;
                    break;
                case 4:
                    eqaVar = eqa.SlightLeft;
                    break;
                case 5:
                    eqaVar = eqa.Left;
                    break;
                case 6:
                    eqaVar = eqa.SharpLeft;
                    break;
                case 7:
                    eqaVar = eqa.SlightRight;
                    break;
                case 8:
                    eqaVar = eqa.Right;
                    break;
                case 9:
                    eqaVar = eqa.SharpRight;
                    break;
                case 10:
                    eqaVar = eqa.UTurnLeft;
                    break;
                case 11:
                    eqaVar = eqa.UTurnRight;
                    break;
                case 12:
                    eqaVar = eqa.KeepLeft;
                    break;
                case 13:
                    eqaVar = eqa.KeepRight;
                    break;
                case 14:
                    eqaVar = eqa.RoundaboutLeft;
                    break;
                case 15:
                    eqaVar = eqa.RoundaboutRight;
                    break;
                case 16:
                    eqaVar = eqa.RoundaboutStraight;
                    break;
                default:
                    k530.a();
                    return null;
            }
            vpaVar = new vpa(eqaVar, null);
        } else if (h17Var instanceof f17) {
            vpaVar = new vpa(null, Long.valueOf(((f17) h17Var).a));
        } else {
            if (!(h17Var instanceof g17)) {
                k530.a();
                return null;
            }
            vpaVar = new vpa(null, null);
        }
        return new upa(xpaVar, str, d3, vpaVar);
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0331  */
    /* JADX WARN: Code duplicated, block: B:95:0x0323  */
    /* JADX WARN: Code duplicated, block: B:96:0x0325  */
    public static final void g(qlm qlmVar, Function1 function1, Function0 function0, o7l o7lVar, rk5 rk5Var, int i) {
        pk5 pk5Var;
        boolean z;
        Object objO0;
        qlmVar.getClass();
        function1.getClass();
        function0.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-845480304);
        int i2 = (i & 6) == 0 ? (wceVar.h(qlmVar) ? 4 : 2) | i : i;
        if ((i & 48) == 0) {
            i2 |= wceVar.j(function1) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= wceVar.j(function0) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= wceVar.h(o7lVar) ? 2048 : 1024;
        }
        if (wceVar.t0(i2 & 1, (i2 & 1171) != 1170)) {
            byte b2 = 6;
            x05 x05VarA = v05.a(new j42(8.0f, true, new b31((byte) 25)), jy9.o, wceVar, 6);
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
            jy9.r.y(new apy("Layers and overlays"), null, function0, null, null, false, false, null, null, 0, 0, wceVar, (i2 & 896) | 48, 4088);
            wce wceVar2 = wceVar;
            i43 i43Var = qlmVar.i;
            Integer num = qlmVar.d;
            ykm ykmVar = qlmVar.a;
            n("Base layer", i43Var.name(), wceVar2, 6);
            Set set = qlmVar.j;
            Object objO1 = wceVar2.o0();
            pk5 pk5Var2 = qk5.a;
            if (objO1 == pk5Var2) {
                objO1 = new i1m(HttpConstants.CR);
                wceVar2.R0(objO1);
            }
            String strB0 = CollectionsKt.b0(set, null, null, null, (Function1) objO1, 31);
            if (strB0.length() == 0) {
                strB0 = "None";
            }
            n("Overlays", strB0, wceVar2, 6);
            wceVar2.F0(1191791503);
            for (xkm xkmVar : xkm.getEntries()) {
                apy apyVarF = dpy.f(xkmVar.getLabel());
                boolean zContains = qlmVar.b.contains(xkmVar);
                boolean zF = wceVar2.f(xkmVar.ordinal()) | ((i2 & SyslogConstants.LOG_ALERT) == 32);
                Object objO2 = wceVar2.o0();
                if (zF || objO2 == pk5Var2) {
                    objO2 = new agm((byte) 3, (Object) xkmVar, function1);
                    wceVar2.R0(objO2);
                }
                wce wceVar3 = wceVar2;
                syi.p(apyVarF, zContains, (Function1) objO2, null, wceVar3, 0, 8);
                wceVar2 = wceVar3;
            }
            wceVar2.w(false);
            apy apyVar = new apy("Recording variant (finish hidden)");
            boolean z2 = qlmVar.c;
            int i3 = i2 & SyslogConstants.LOG_ALERT;
            boolean z3 = i3 == 32;
            Object objO3 = wceVar2.o0();
            if (z3 || objO3 == pk5Var2) {
                objO3 = new g5m(function1, b2);
                wceVar2.R0(objO3);
            }
            wce wceVar4 = wceVar2;
            syi.p(apyVar, z2, (Function1) objO3, null, wceVar4, 0, 8);
            wceVar = wceVar4;
            tfg tfgVar = ykmVar.a;
            tfg tfgVar2 = ykmVar.b;
            n("Fixture sizes", u.p(d6e.s(tfgVar.b.size(), tfgVar2.b.size(), "route ", " pts, track ", " pts ("), wu9.r(wu9.o(tfgVar2.b.size() - 1, ykmVar.c)), ")"), wceVar, 6);
            apy apyVar2 = new apy("Selected photo (0 = none)");
            float fIntValue = num != null ? num.intValue() + 1 : 0.0f;
            or4 or4Var = new or4(0.0f, ykmVar.f.b.size());
            boolean z4 = i3 == 32;
            Object objO4 = wceVar.o0();
            if (z4 || objO4 == pk5Var2) {
                objO4 = new g5m(function1, (byte) 7);
                wceVar.R0(objO4);
            }
            syi.o(apyVar2, fIntValue, or4Var, 1.0f, (Function1) objO4, null, wceVar, 3072, 32);
            n("Selected photo", num != null ? fbu.f(num.intValue() + 1, "#") : "None", wceVar, 6);
            apy apyVar3 = new apy("Scrub (elevation marker and overlay pin)");
            float f = qlmVar.f;
            or4 or4Var2 = new or4(0.0f, 1.0f);
            boolean z5 = i3 == 32;
            Object objO5 = wceVar.o0();
            if (z5) {
                pk5Var = pk5Var2;
            } else {
                pk5Var = pk5Var2;
                if (objO5 == pk5Var) {
                }
                pk5 pk5Var3 = pk5Var;
                syi.o(apyVar3, f, or4Var2, 1.0f, (Function1) objO5, null, wceVar, 3072, 32);
                String str = String.format("%.1f", Arrays.copyOf(new Object[]{Float.valueOf(qlmVar.f * 100.0f)}, 1));
                vie vieVar = qlmVar.g;
                n("Scrub", d6e.B(str, "% ", String.format("(%.5f, %.5f)", Arrays.copyOf(new Object[]{Double.valueOf(vieVar.b), Double.valueOf(vieVar.c)}, 2))), wceVar, 6);
                vie vieVar2 = qlmVar.e;
                n("User point", String.format("(%.5f, %.5f)", Arrays.copyOf(new Object[]{Double.valueOf(vieVar2.b), Double.valueOf(vieVar2.c)}, 2)), wceVar, 6);
                apy apyVar4 = new apy("Weather forecast time (overlay stack only; snow depth is always now)");
                float f2 = qlmVar.h;
                or4 or4Var3 = new or4(0.0f, 72.0f);
                if (i3 == 32) {
                    z = true;
                } else {
                    z = false;
                }
                objO0 = wceVar.o0();
                if (z || objO0 == pk5Var3) {
                    objO0 = new g5m(function1, (byte) 9);
                    wceVar.R0(objO0);
                }
                syi.o(apyVar4, f2, or4Var3, 72.0f, (Function1) objO0, null, wceVar, 3072, 32);
                n("Forecast", d6e.B("now + ", String.format("%.1f", Arrays.copyOf(new Object[]{Float.valueOf(qlmVar.h)}, 1)), " h"), wceVar, 6);
                wceVar.w(true);
            }
            objO5 = new g5m(function1, (byte) 8);
            wceVar.R0(objO5);
            pk5 pk5Var4 = pk5Var;
            syi.o(apyVar3, f, or4Var2, 1.0f, (Function1) objO5, null, wceVar, 3072, 32);
            String str2 = String.format("%.1f", Arrays.copyOf(new Object[]{Float.valueOf(qlmVar.f * 100.0f)}, 1));
            vie vieVar3 = qlmVar.g;
            n("Scrub", d6e.B(str2, "% ", String.format("(%.5f, %.5f)", Arrays.copyOf(new Object[]{Double.valueOf(vieVar3.b), Double.valueOf(vieVar3.c)}, 2))), wceVar, 6);
            vie vieVar4 = qlmVar.e;
            n("User point", String.format("(%.5f, %.5f)", Arrays.copyOf(new Object[]{Double.valueOf(vieVar4.b), Double.valueOf(vieVar4.c)}, 2)), wceVar, 6);
            apy apyVar5 = new apy("Weather forecast time (overlay stack only; snow depth is always now)");
            float f3 = qlmVar.h;
            or4 or4Var4 = new or4(0.0f, 72.0f);
            if (i3 == 32) {
                z = true;
            } else {
                z = false;
            }
            objO0 = wceVar.o0();
            if (z) {
                objO0 = new g5m(function1, (byte) 9);
                wceVar.R0(objO0);
            } else {
                objO0 = new g5m(function1, (byte) 9);
                wceVar.R0(objO0);
            }
            syi.o(apyVar5, f3, or4Var4, 72.0f, (Function1) objO0, null, wceVar, 3072, 32);
            n("Forecast", d6e.B("now + ", String.format("%.1f", Arrays.copyOf(new Object[]{Float.valueOf(qlmVar.h)}, 1)), " h"), wceVar, 6);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new omg((Object) qlmVar, (Object) function1, function0, o7lVar, i, (byte) 15);
        }
    }

    public static final ArrayList g0(azt aztVar, long j) {
        p17 p17Var = aztVar.b;
        ArrayList arrayList = p17Var.a;
        ArrayList arrayList2 = new ArrayList(jz4.q(10, arrayList));
        int i = 0;
        int i2 = 0;
        for (Object obj : arrayList) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                iz4.p();
                throw null;
            }
            arrayList2.add(new ira(0L, aztVar.a, wpa.Forward, i2, f0((xz6) obj), j));
            i2 = i3;
        }
        ArrayList arrayList3 = p17Var.b;
        ArrayList arrayList4 = new ArrayList(jz4.q(10, arrayList3));
        Iterator it = arrayList3.iterator();
        while (true) {
            int i4 = i;
            if (!it.hasNext()) {
                return CollectionsKt.s0(arrayList2, arrayList4);
            }
            Object next = it.next();
            i = i4 + 1;
            if (i4 < 0) {
                iz4.p();
                throw null;
            }
            arrayList4.add(new ira(0L, aztVar.a, wpa.Backward, i4, f0((xz6) next), j));
        }
    }

    public static final void h(File file, snn snnVar, Function0 function0, Function0 function1, rk5 rk5Var, int i) {
        int i2;
        Function0 function2;
        Function0 function3;
        file.getClass();
        function0.getClass();
        function1.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1383900527);
        if ((i & 6) == 0) {
            i2 = (wceVar.j(file) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= (i & 64) == 0 ? wceVar.h(snnVar) : wceVar.j(snnVar) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            function2 = function0;
            i2 |= wceVar.j(function2) ? 256 : 128;
        } else {
            function2 = function0;
        }
        if ((i & 3072) == 0) {
            function3 = function1;
            i2 |= wceVar.j(function3) ? 2048 : 1024;
        } else {
            function3 = function1;
        }
        if (wceVar.t0(i2 & 1, (i2 & 1171) != 1170)) {
            b39.a(sao.z((Context) wceVar.n(AndroidCompositionLocals_androidKt.b)), false, null, szr.K(-1229768455, wceVar, new iqf((Object) file, (Object) function2, (Object) snnVar, (Object) function3, (byte) 27)), wceVar, 3120, 4);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new omg((Object) file, (Object) snnVar, (Object) function0, (b4e) function1, i, (byte) 17);
        }
    }

    public static final bqj h0(Bundle bundle) {
        bqj bqjVar = new bqj(bundle.size());
        for (String str : bundle.keySet()) {
            str.getClass();
            bqjVar.put(str, bundle.get(str));
        }
        return bqjVar.b();
    }

    public static final void i(gko gkoVar, lad ladVar, rk5 rk5Var, int i) {
        int i2;
        ladVar.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-674017947);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? wceVar.h(gkoVar) : wceVar.j(gkoVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= (i & 64) == 0 ? wceVar.h(ladVar) : wceVar.j(ladVar) ? 32 : 16;
        }
        byte b2 = 0;
        boolean z = true;
        if (wceVar.t0(i2 & 1, (i2 & 19) != 18)) {
            boolean z2 = (i2 & SyslogConstants.LOG_ALERT) == 32 || ((i2 & 64) != 0 && wceVar.j(ladVar));
            if ((i2 & 14) != 4 && ((i2 & 8) == 0 || !wceVar.j(gkoVar))) {
                z = false;
            }
            boolean z3 = z2 | z;
            Object objO0 = wceVar.o0();
            if (z3 || objO0 == qk5.a) {
                objO0 = new rhm(ladVar, gkoVar, null, (byte) 19);
                wceVar.R0(objO0);
            }
            isg.m(gkoVar, ladVar, (Function2) objO0, wceVar);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new nko(gkoVar, ladVar, i, b2);
        }
    }

    public static final s9j i0(nq2 nq2Var) {
        nq2Var.getClass();
        int i = rvw.a[nq2Var.ordinal()];
        if (i == 1) {
            return pvw.a;
        }
        if (i == 2) {
            return pvw.b;
        }
        k530.a();
        return null;
    }

    public static final void j(wkg wkgVar, Function1 function1, rk5 rk5Var, int i) {
        wkgVar.getClass();
        function1.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1306738608);
        int i2 = (wceVar.h(wkgVar) ? 4 : 2) | i | (wceVar.j(function1) ? 32 : 16);
        if (wceVar.t0(i2 & 1, (i2 & 19) != 18)) {
            boolean z = wkgVar instanceof pkg;
            o7l o7lVarH0 = l7l.b;
            if (z) {
                wceVar.F0(1645357101);
                boolean z2 = ((pkg) wkgVar).a;
                if (z2) {
                    wceVar.F0(-909899264);
                    wceVar.F0(-1789477827);
                    o7lVarH0 = ut3.H0(o7lVarH0, yg8.w(wceVar, R.dimen.space_300), 0.0f, 2);
                    wceVar.w(false);
                    wceVar.w(false);
                } else {
                    wceVar.F0(-909878525);
                    wceVar.w(false);
                }
                if (z2) {
                    wceVar.F0(-909878525);
                    wceVar.w(false);
                } else {
                    wceVar.F0(-909899264);
                    wceVar.F0(-1490322540);
                    o7lVarH0 = ut3.H0(o7lVarH0, 0.0f, yg8.w(wceVar, R.dimen.space_200), 1);
                    wceVar.w(false);
                    wceVar.w(false);
                }
                aij.h(0, 0, wceVar, o7lVarH0, z2);
                wceVar.w(false);
            } else if (wkgVar instanceof rkg) {
                wceVar.F0(1645370228);
                tb20.n(((rkg) wkgVar).a, wceVar, 0);
                wceVar.w(false);
            } else if (wkgVar instanceof skg) {
                wceVar.F0(1645372849);
                skg skgVar = (skg) wkgVar;
                shj.J(skgVar.a, skgVar.b, wceVar, 0);
                wceVar.w(false);
            } else if (wkgVar instanceof tkg) {
                wceVar.F0(1645376324);
                tkg tkgVar = (tkg) wkgVar;
                thj.z(tkgVar.a, tkgVar.c, wceVar, 0);
                wceVar.w(false);
            } else if (wkgVar instanceof okg) {
                wceVar.F0(-532838741);
                List list = ((okg) wkgVar).a;
                ArrayList<fdi> arrayList = new ArrayList();
                for (Object obj : list) {
                    if (((fdi) obj).d == ddi.ContactPhone) {
                        arrayList.add(obj);
                    }
                }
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
                wceVar.F0(1589041607);
                for (fdi fdiVar : arrayList) {
                    boolean zJ = ((i2 & SyslogConstants.LOG_ALERT) == 32) | wceVar.j(fdiVar);
                    Object objO0 = wceVar.o0();
                    if (zJ || objO0 == qk5.a) {
                        objO0 = new eep(function1, fdiVar, (byte) 0);
                        wceVar.R0(objO0);
                    }
                    ghj.F(fdiVar, (Function0) objO0, wceVar, 0);
                }
                jwo.r(wceVar, false, true, false);
            } else {
                if (!(wkgVar instanceof qkg) && !(wkgVar instanceof ukg) && !(wkgVar instanceof vkg)) {
                    throw yjx.p(wceVar, 1645356219, false);
                }
                wceVar.F0(1645393076);
                wceVar.w(false);
            }
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new b4p(wkgVar, function1, i);
        }
    }

    public static boolean j0(LocationManager locationManager, String str, yaj yajVar, v9j v9jVar, Looper looper) {
        try {
            Class<?> cls = a;
            if (cls == null) {
                cls = Class.forName("android.location.LocationRequest");
                a = cls;
            }
            if (b == null) {
                Method declaredMethod = LocationManager.class.getDeclaredMethod("requestLocationUpdates", cls, LocationListener.class, Looper.class);
                b = declaredMethod;
                declaredMethod.setAccessible(true);
            }
            LocationRequest locationRequestD = yajVar.d(str);
            if (locationRequestD == null) {
                return false;
            }
            b.invoke(locationManager, locationRequestD, v9jVar, looper);
            return true;
        } catch (ClassNotFoundException | IllegalAccessException | NoSuchMethodException | UnsupportedOperationException | InvocationTargetException unused) {
            return false;
        }
    }

    public static final void k(c1y c1yVar, rk5 rk5Var, int i) {
        int i2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1740881050);
        if ((i & 6) == 0) {
            i2 = i | (wceVar.h(c1yVar) ? 4 : 2);
        } else {
            i2 = i;
        }
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            vlf vlfVar = vlf.u;
            bpy bpyVar = new bpy(R.string.sync_status_partial_success);
            mx8 mx8Var = zfx.a;
            vlfVar.I(bpyVar, null, null, l29.d, uiy.Size200, 0, 0, null, null, null, wceVar, 24576, 0, 998);
            e78.d(wceVar, phw.g(l7l.b, y29.C));
            e(R.string.sync_status_last_synced_label, c1yVar.a, wceVar, 0);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new y0y(c1yVar, i, (byte) 2);
        }
    }

    public static final bl20 k0(Class cls, ol20 ol20Var, String str, juf jufVar, hw6 hw6Var, rk5 rk5Var) {
        return s9j.A(ol20Var, tos.a.b(cls), str, jufVar, hw6Var);
    }

    public static final void l(zjo zjoVar, Function1 function1, rk5 rk5Var, int i) {
        int i2;
        ex8 ex8Var;
        function1.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-629139933);
        if ((i & 6) == 0) {
            i2 = (wceVar.h(zjoVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar.j(function1) ? 32 : 16;
        }
        byte b2 = 1;
        if (wceVar.t0(i2 & 1, (i2 & 19) != 18)) {
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (objO0 == pk5Var) {
                objO0 = u.d(wceVar);
            }
            lgl lglVar = (lgl) objO0;
            zfx.b.getClass();
            o7l o7lVarN = phw.n(ut3.H0(l7l.b, y29.D, 0.0f, 2), m8g.Medium.mo568getMeasurementD9Ej5fM());
            sig sigVar = (sig) wceVar.n(tig.a);
            String strC = zjoVar.f.c(wceVar, 0);
            put putVar = new put(0);
            boolean z = (i2 & SyslogConstants.LOG_ALERT) == 32;
            Object objO1 = wceVar.o0();
            if (z || objO1 == pk5Var) {
                objO1 = new hxn(function1, (byte) 26);
                wceVar.R0(objO1);
            }
            o7l o7lVarB = b.b(o7lVarN, lglVar, sigVar, false, strC, putVar, (Function0) objO1, 4);
            x05 x05VarA = v05.a(al6.f, jy9.p, wceVar, 54);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarB);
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
            ofj ofjVar = ofj.p;
            if (zjoVar.e) {
                mx8 mx8Var = mx8.a;
                ex8Var = ex8.m;
            } else {
                mx8 mx8Var2 = mx8.a;
                ex8Var = ex8.q;
            }
            ofjVar.o(ex8Var, "Playback control", null, null, null, wceVar, 48, 28);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new svp(zjoVar, function1, i, b2);
        }
    }

    public static long l0(rd50 rd50Var, int i, int i2) {
        rd50Var.j(i);
        if (rd50Var.n() < 5) {
            return -9223372036854775807L;
        }
        int iO = rd50Var.o();
        if ((8388608 & iO) != 0 || ((iO >> 8) & 8191) != i2 || (iO & 32) == 0 || rd50Var.t() < 7 || rd50Var.n() < 7 || (rd50Var.t() & 16) != 16) {
            return -9223372036854775807L;
        }
        byte[] bArr = new byte[6];
        rd50Var.f(bArr, 0, 6);
        long j = bArr[0];
        long j2 = bArr[1];
        long j3 = bArr[2];
        long j4 = bArr[3] & 255;
        return ((j & 255) << 25) | ((j2 & 255) << 17) | ((j3 & 255) << 9) | (j4 + j4) | ((((long) bArr[4]) & 255) >> 7);
    }

    public static final void m(oqk oqkVar, rk5 rk5Var, int i) {
        Iterable iterableJ;
        String strValueOf;
        String str;
        List listJ;
        String str2;
        String strValueOf2;
        n3l n3lVar;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1440747243);
        int i2 = (wceVar.h(oqkVar) ? 4 : 2) | i;
        boolean z = true;
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            x05 x05VarA = v05.a(al6.d, jy9.o, wceVar, 0);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, l7l.b);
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
            wceVar.F0(802037946);
            oqkVar.getClass();
            String str3 = "none";
            if (oqkVar instanceof nqk) {
                nqk nqkVar = (nqk) oqkVar;
                String str4 = nqkVar.a;
                wh20 wh20Var = nqkVar.e;
                String strL = rr4.l("source: ", str4);
                String strConcat = "authority: ".concat(r9j.E(str4));
                String strL2 = rr4.l("copied to: ", nqkVar.c);
                String strI = d6e.i(nqkVar.d, "copied bytes: ");
                String strL3 = rr4.l("clientUid: ", nqkVar.b);
                long j = wh20Var.a;
                vie vieVar = wh20Var.g;
                String strConcat2 = "duration: ".concat(wu9.r(j));
                long j2 = wh20Var.b;
                StringBuilder sbS = rr4.s(j2, "size: ", " bytes (", String.format("%.2f", Arrays.copyOf(new Object[]{Double.valueOf(j2 / 1048576.0d)}, 1)));
                sbS.append(" MB)");
                String string = sbS.toString();
                String strL4 = d6e.l("dimensions: ", wh20Var.c, wh20Var.d, " x ");
                String strF = fbu.f(wh20Var.e, "rotation: ");
                String strP = d6e.p("hasVideoTrack: ", wh20Var.f);
                if (vieVar != null) {
                    str2 = vieVar.b + ", " + vieVar.c;
                } else {
                    str2 = "none";
                }
                String strConcat3 = "location: ".concat(str2);
                if (vieVar == null || (n3lVar = vieVar.d) == null || (strValueOf2 = String.valueOf(n3lVar.a)) == null) {
                    strValueOf2 = "none";
                }
                String strConcat4 = "altitude: ".concat(strValueOf2);
                Instant instant = wh20Var.h;
                Object obj = str3;
                if (instant != null) {
                    obj = instant;
                }
                iterableJ = iz4.j("kind: video", strL, strConcat, strL2, strI, strL3, "---", strConcat2, string, strL4, strF, strP, strConcat3, strConcat4, rr4.j(obj, "recordedAt: "));
            } else if (oqkVar instanceof lqk) {
                lqk lqkVar = (lqk) oqkVar;
                String str5 = lqkVar.a;
                List listJ2 = iz4.j("kind: image", rr4.l("source: ", str5), "authority: ".concat(r9j.E(str5)), "requireOriginal: ".concat(lqkVar.e ? "applied" : "not applicable to this Uri"), "ACCESS_MEDIA_LOCATION: ".concat(lqkVar.f ? "granted" : "denied"), rr4.l("copied to: ", lqkVar.c), d6e.i(lqkVar.d, "copied bytes: "), rr4.l("clientUid: ", lqkVar.b), "---");
                ape apeVar = lqkVar.g;
                if (apeVar == null) {
                    listJ = a.c("exif: unreadable");
                } else {
                    Long l = apeVar.d;
                    if (l == null || (strValueOf = String.valueOf(l.longValue())) == null) {
                        strValueOf = "none";
                    }
                    String strB = d6e.B("dateTime: ", strValueOf, " (epoch ms)");
                    vie vieVar2 = apeVar.e;
                    if (vieVar2 != null) {
                        str = vieVar2.b + ", " + vieVar2.c;
                    } else {
                        str = "none";
                    }
                    String strConcat5 = "location: ".concat(str);
                    n3l n3lVar2 = apeVar.c;
                    String str6 = str3;
                    if (n3lVar2 != null) {
                        String strValueOf3 = String.valueOf(n3lVar2.a);
                        str6 = str3;
                        if (strValueOf3 != null) {
                            str6 = strValueOf3;
                        }
                    }
                    listJ = iz4.j(strB, strConcat5, "altitude: ".concat(str6));
                }
                iterableJ = CollectionsKt.s0(listJ2, listJ);
            } else if (oqkVar instanceof kqk) {
                kqk kqkVar = (kqk) oqkVar;
                String str7 = kqkVar.a;
                String strL5 = rr4.l("source: ", str7);
                String strConcat6 = "authority: ".concat(r9j.E(str7));
                String str8 = kqkVar.d;
                iterableJ = w52.v(new String[]{strL5, strConcat6, str8 != null ? "copied to: ".concat(str8) : null, rr4.l("clientUid: ", kqkVar.b), "FAILED: ".concat(kqkVar.c)});
            } else {
                if (!(oqkVar instanceof mqk)) {
                    k530.a();
                    return;
                }
                iterableJ = iz4.j(rr4.l("source: ", ((mqk) oqkVar).a), "SKIPPED: unsupported mime type");
            }
            Iterator it = iterableJ.iterator();
            while (it.hasNext()) {
                vlf.u.I(dpy.f((String) it.next()), null, null, null, uiy.Size50, 0, 0, null, null, null, wceVar, 24576, 0, 1006);
                z = true;
            }
            wceVar.w(false);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new pbf(oqkVar, i, (byte) 26);
        }
    }

    public static final void n(String str, String str2, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(187899932);
        int i2 = (wceVar.h(str2) ? 32 : 16) | i;
        if (wceVar.t0(i2 & 1, (i2 & 19) != 18)) {
            vlf.u.I(new apy(d6e.B(str, ": ", str2)), null, null, null, null, 0, 0, null, null, null, wceVar, 0, 0, 1022);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new uoh((byte) 1, i, str, str2);
        }
    }

    public static final void o(Function0 function0, Function0 function1, rk5 rk5Var, int i) {
        wce wceVar;
        Function0 function2 = function1;
        function0.getClass();
        function2.getClass();
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(-951804460);
        int i2 = i | (wceVar2.j(function0) ? 4 : 2) | (wceVar2.j(function2) ? 32 : 16);
        if (wceVar2.t0(i2 & 1, (i2 & 19) != 18)) {
            l7l l7lVar = l7l.b;
            o7l o7lVarZ = o41.Z(phw.d(l7lVar, 1.0f));
            zfx.b.getClass();
            float f = y29.G;
            o7l o7lVarH0 = ut3.H0(o7lVarZ, f, 0.0f, 2);
            g42 g42Var = al6.d;
            ia3 ia3Var = jy9.o;
            x05 x05VarA = v05.a(g42Var, ia3Var, wceVar2, 0);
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
            ofj ofjVar = ofj.p;
            String strD0 = uq50.d0(wceVar2, R.string.button_back_on_click_label);
            boolean z = (i2 & 14) == 4;
            Object objO0 = wceVar2.o0();
            pk5 pk5Var = qk5.a;
            if (z || objO0 == pk5Var) {
                objO0 = new zyp(function0, (byte) 15);
                wceVar2.R0(objO0);
            }
            o7l o7lVarC = b.c(l7lVar, false, strD0, null, (Function0) objO0, 13);
            zfx.a.getClass();
            mx8 mx8Var = mx8.a;
            ofjVar.o(bx8.l, uq50.d0(wceVar2, R.string.button_back_content_description), o7lVarC, m8g.Large, null, wceVar2, 3072, 16);
            o7l o7lVarD = phw.d(l7lVar, 1.0f);
            mok mokVarC = rj3.c(jy9.c, false);
            int iHashCode2 = Long.hashCode(wceVar2.T);
            q2q q2qVarP2 = wceVar2.p();
            o7l o7lVarF2 = e78.F(wceVar2, o7lVarD);
            wceVar2.J0();
            if (wceVar2.S) {
                wceVar2.o(vuhVar);
            } else {
                wceVar2.U0();
            }
            h7z.f(wceVar2, mokVarC, wa1Var);
            h7z.f(wceVar2, q2qVarP2, wa1Var2);
            u.A(iHashCode2, wceVar2, wa1Var3, wceVar2, qa0Var);
            h7z.f(wceVar2, o7lVarF2, wa1Var4);
            o7l o7lVarD2 = phw.d(l7lVar, 1.0f);
            x05 x05VarA2 = v05.a(g42Var, ia3Var, wceVar2, 0);
            int iHashCode3 = Long.hashCode(wceVar2.T);
            q2q q2qVarP3 = wceVar2.p();
            o7l o7lVarF3 = e78.F(wceVar2, o7lVarD2);
            wceVar2.J0();
            if (wceVar2.S) {
                wceVar2.o(vuhVar);
            } else {
                wceVar2.U0();
            }
            h7z.f(wceVar2, x05VarA2, wa1Var);
            h7z.f(wceVar2, q2qVarP3, wa1Var2);
            u.A(iHashCode3, wceVar2, wa1Var3, wceVar2, qa0Var);
            h7z.f(wceVar2, o7lVarF3, wa1Var4);
            if (1.0f <= 0.0d) {
                emg.a("invalid weight; must be greater than zero");
            }
            o7l o7lVarE = phw.e(new uvh(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true), 1.0f);
            x05 x05VarA3 = v05.a(al6.e, jy9.p, wceVar2, 54);
            int iHashCode4 = Long.hashCode(wceVar2.T);
            q2q q2qVarP4 = wceVar2.p();
            o7l o7lVarF4 = e78.F(wceVar2, o7lVarE);
            wceVar2.J0();
            if (wceVar2.S) {
                wceVar2.o(vuhVar);
            } else {
                wceVar2.U0();
            }
            h7z.f(wceVar2, x05VarA3, wa1Var);
            h7z.f(wceVar2, q2qVarP4, wa1Var2);
            u.A(iHashCode4, wceVar2, wa1Var3, wceVar2, qa0Var);
            h7z.f(wceVar2, o7lVarF4, wa1Var4);
            Object objO1 = wceVar2.o0();
            if (objO1 == pk5Var) {
                objO1 = new ais((byte) 7);
                wceVar2.R0(objO1);
            }
            oo3.h(cn3.o0(2131230933, wceVar2, 0), null, yhv.c(l7lVar, false, (Function1) objO1), null, null, 0.0f, null, wceVar2, 56, SyslogConstants.LOG_CLOCK);
            e78.d(wceVar2, phw.g(l7lVar, y29.H));
            vlf vlfVar = vlf.u;
            vlfVar.y(new bpy(R.string.rei_connect_account_title), null, new uhy(3), null, riy.Size400, null, null, 0, 0, null, wceVar2, 24576, 0, 1002);
            e78.d(wceVar2, phw.g(l7lVar, y29.E));
            wceVar2.w(true);
            vlfVar.J(new bpy(R.string.rei_connect_account_landing_message), null, new uhy(3), null, viy.Size200, 0, 0, null, null, null, wceVar2, 24576, 1002);
            if (1.0f <= 0.0d) {
                emg.a("invalid weight; must be greater than zero");
            }
            e78.d(wceVar2, new uvh(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true));
            wceVar2.w(true);
            o7l o7lVarA = fk3.a.a(phw.e(l7lVar, 1.0f), jy9.j);
            x05 x05VarA4 = v05.a(g42Var, ia3Var, wceVar2, 0);
            int iHashCode5 = Long.hashCode(wceVar2.T);
            q2q q2qVarP5 = wceVar2.p();
            o7l o7lVarF5 = e78.F(wceVar2, o7lVarA);
            wceVar2.J0();
            if (wceVar2.S) {
                wceVar2.o(vuhVar);
            } else {
                wceVar2.U0();
            }
            h7z.f(wceVar2, x05VarA4, wa1Var);
            h7z.f(wceVar2, q2qVarP5, wa1Var2);
            u.A(iHashCode5, wceVar2, wa1Var3, wceVar2, qa0Var);
            h7z.f(wceVar2, o7lVarF5, wa1Var4);
            function2 = function1;
            jy9.r.E(new bpy(R.string.rei_connect_account_get_started), new bpy(R.string.rei_connect_account_get_started_click_label), function2, phw.e(l7lVar, 1.0f), xp3.MEDIUM, false, false, null, null, 0, 0, wceVar2, ((i2 << 3) & 896) | 27648, 4064);
            wceVar = wceVar2;
            e78.d(wceVar, phw.g(l7lVar, f));
            wceVar.w(true);
            wceVar.w(true);
            wceVar.w(true);
        } else {
            wceVar = wceVar2;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new hqc(function0, function2, i, (byte) 6);
        }
    }

    public static final void p(CharSequence charSequence, boolean z, boolean z2, o7l o7lVar, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-931177045);
        int i2 = i | (wceVar.h(charSequence) ? 4 : 2) | (wceVar.i(z) ? 32 : 16) | (wceVar.i(z2) ? 256 : 128) | (wceVar.h(o7lVar) ? 2048 : 1024);
        if (!wceVar.t0(i2 & 1, (i2 & 1171) != 1170)) {
            wceVar.w0();
        } else if (!z || charSequence == null || StringsKt.T(charSequence)) {
            wceVar.F0(500324887);
            wceVar.w(false);
        } else {
            wceVar.F0(498695992);
            o7l o7lVarN = yg8.n(phw.e(o7lVar, 1.0f), ry8.d.d(wceVar), pwt.b(y29.l));
            mok mokVarC = rj3.c(jy9.c, false);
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
            float f = y29.E;
            l7l l7lVar = l7l.b;
            o7l o7lVarF0 = ut3.F0(l7lVar, f);
            x05 x05VarA = v05.a(al6.d, jy9.o, wceVar, 0);
            int iHashCode2 = Long.hashCode(wceVar.T);
            q2q q2qVarP2 = wceVar.p();
            o7l o7lVarF2 = e78.F(wceVar, o7lVarF0);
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
            idu iduVarA = hdu.a(new j42(y29.C, false, null), jy9.m, wceVar, 48);
            int iHashCode3 = Long.hashCode(wceVar.T);
            q2q q2qVarP3 = wceVar.p();
            o7l o7lVarF3 = e78.F(wceVar, l7lVar);
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, iduVarA, wa1Var);
            h7z.f(wceVar, q2qVarP3, wa1Var2);
            u.A(iHashCode3, wceVar, wa1Var3, wceVar, qa0Var);
            h7z.f(wceVar, o7lVarF3, wa1Var4);
            ofj.p.g(new l8g(R.drawable.ic_denali_first_light), null, null, null, null, wceVar, 48, 28);
            vlf vlfVar = vlf.u;
            bpy bpyVar = new bpy(R.string.first_to_review);
            tiy tiyVar = tiy.Size200;
            byte b2 = 1;
            vlfVar.C(bpyVar, tiyVar, null, null, null, null, 0, 0, null, wceVar, 48, 0, 1020);
            wceVar.w(true);
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (objO0 == pk5Var) {
                objO0 = androidx.compose.runtime.b.b(0);
                wceVar.R0(objO0);
            }
            hqw hqwVar = (hqw) objO0;
            if (z2) {
                wceVar.F0(184327038);
                nh60.d(hqwVar.g(), wceVar, 0);
                wceVar.w(false);
            } else {
                wceVar.F0(183940809);
                o7l o7lVarJ0 = ut3.J0(l7lVar, 0.0f, f, 0.0f, 0.0f, 13);
                apy apyVar = new apy(charSequence);
                Object objO1 = wceVar.o0();
                if (objO1 == pk5Var) {
                    objO1 = new kht(hqwVar, b2);
                    wceVar.R0(objO1);
                }
                vlfVar.C(apyVar, tiyVar, o7lVarJ0, null, null, null, 0, 0, (Function1) objO1, wceVar, 100663344, 0, 760);
                wceVar.w(false);
            }
            jwo.r(wceVar, true, true, false);
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new rnf(charSequence, z, z2, o7lVar, i, (byte) 3);
        }
    }

    public static final void q(q3w q3wVar, gh5 gh5Var, o7l o7lVar, Function1 function1, rk5 rk5Var, int i, int i2) {
        int i3;
        Function1 function2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1341440784);
        if ((i & 6) == 0) {
            i3 = (wceVar.h(q3wVar) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= wceVar.j(gh5Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= wceVar.h(o7lVar) ? 256 : 128;
        }
        int i4 = i2 & 8;
        if (i4 != 0) {
            i3 |= 3072;
        } else if ((i & 3072) == 0) {
            i3 |= wceVar.j(function1) ? 2048 : 1024;
        }
        if (wceVar.t0(i3 & 1, (i3 & 1171) != 1170)) {
            if (i4 != 0) {
                Object objO0 = wceVar.o0();
                if (objO0 == qk5.a) {
                    objO0 = new qhv((byte) 15);
                    wceVar.R0(objO0);
                }
                function1 = (Function1) objO0;
            }
            Function1 function3 = function1;
            int i5 = i3 >> 3;
            s9j.n(q3wVar.a, o7lVar, function3, szr.K(232102844, wceVar, new xun(q3wVar, gh5Var, (byte) 25)), wceVar, (i5 & SyslogConstants.LOG_ALERT) | 3072 | (i5 & 896));
            function2 = function3;
        } else {
            wceVar.w0();
            function2 = function1;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new oq4((t3w) q3wVar, gh5Var, o7lVar, (Object) function2, i, i2, (byte) 12);
        }
    }

    public static final void r(e1y e1yVar, Function0 function0, Function0 function1, o7l o7lVar, rk5 rk5Var, int i) {
        o7l o7lVar2;
        e1yVar.getClass();
        function0.getClass();
        function1.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-679710266);
        int i2 = i | (wceVar.h(e1yVar) ? 4 : 2) | (wceVar.j(function0) ? 32 : 16) | (wceVar.j(function1) ? 256 : 128) | 3072;
        if (wceVar.t0(i2 & 1, (i2 & 1171) != 1170)) {
            l7l l7lVar = l7l.b;
            o7l o7lVarV = szr.V(phw.d(l7lVar, 1.0f), szr.L(wceVar), 14);
            float f = y29.G;
            o7l o7lVarH0 = ut3.H0(o7lVarV, f, 0.0f, 2);
            x05 x05VarA = v05.a(al6.d, jy9.o, wceVar, 6);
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
            int i3 = i2 >> 3;
            a(i3 & 14, wceVar, null, function0);
            e78.d(wceVar, phw.g(l7lVar, y29.E));
            vlf.u.y(new bpy(R.string.sync_status_title), null, null, null, riy.Size400, null, null, 0, 0, Boolean.TRUE, wceVar, 805330944, 0, 494);
            e78.d(wceVar, phw.g(l7lVar, f));
            if (e1yVar.equals(b1y.a)) {
                wceVar.F0(-875338388);
                f(wceVar, 0);
                wceVar.w(false);
            } else if (e1yVar instanceof a1y) {
                wceVar.F0(-875336363);
                d((a1y) e1yVar, wceVar, i2 & 14);
                wceVar.w(false);
            } else if (e1yVar instanceof c1y) {
                wceVar.F0(-875333828);
                k((c1y) e1yVar, wceVar, i2 & 14);
                wceVar.w(false);
            } else if (e1yVar instanceof d1y) {
                wceVar.F0(-875331307);
                s((d1y) e1yVar, wceVar, i2 & 14);
                wceVar.w(false);
            } else {
                if (!(e1yVar instanceof z0y)) {
                    throw yjx.p(wceVar, -875339978, false);
                }
                wceVar.F0(-875329014);
                c((z0y) e1yVar, function1, wceVar, (i2 & 14) | (i3 & SyslogConstants.LOG_ALERT));
                wceVar.w(false);
            }
            wceVar.w(true);
            o7lVar2 = l7lVar;
        } else {
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new xjr((Object) e1yVar, function0, function1, o7lVar2, i, (byte) 27);
        }
    }

    public static final void s(d1y d1yVar, rk5 rk5Var, int i) {
        int i2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1472545912);
        if ((i & 6) == 0) {
            i2 = i | (wceVar.h(d1yVar) ? 4 : 2);
        } else {
            i2 = i;
        }
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            vlf vlfVar = vlf.u;
            bpy bpyVar = new bpy(R.string.sync_status_syncing);
            mx8 mx8Var = zfx.a;
            vlfVar.I(bpyVar, null, null, l29.d, uiy.Size200, 0, 0, null, null, null, wceVar, 24576, 0, 998);
            e78.d(wceVar, phw.g(l7l.b, y29.C));
            e(R.string.sync_status_last_synced_label, d1yVar.a, wceVar, 0);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new y0y(d1yVar, i, (byte) 1);
        }
    }

    public static final void t(int i, rk5 rk5Var, o7l o7lVar, String str) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(312186709);
        int i2 = (wceVar.h(str) ? 4 : 2) | i | (wceVar.h(o7lVar) ? 32 : 16);
        if (wceVar.t0(i2 & 1, (i2 & 19) != 18)) {
            thj.s(str, null, o7lVar, p510.d, null, p510.e, null, null, null, ofj.g, wceVar, (i2 & 14) | 1597488 | ((i2 << 3) & 896), 48, 128936);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new fe4(str, o7lVar, i, (byte) 9);
        }
    }

    public static final void u(o9z o9zVar, int i, Function1 function1, cso csoVar, o7l o7lVar, rk5 rk5Var, int i2) {
        int i3;
        cso csoVar2;
        wce wceVar;
        o9zVar.getClass();
        function1.getClass();
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(1822113723);
        if ((i2 & 6) == 0) {
            i3 = (wceVar2.h(o9zVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= wceVar2.f(i) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= wceVar2.j(function1) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            csoVar2 = csoVar;
            i3 |= wceVar2.h(csoVar2) ? 2048 : 1024;
        } else {
            csoVar2 = csoVar;
        }
        if ((i2 & 24576) == 0) {
            i3 |= wceVar2.h(o7lVar) ? 16384 : 8192;
        }
        if (wceVar2.t0(i3 & 1, (i3 & 9363) != 9362)) {
            ywh ywhVarA = axh.a(wceVar2);
            Integer numValueOf = Integer.valueOf(i);
            boolean zH = ((i3 & SyslogConstants.LOG_ALERT) == 32) | wceVar2.h(ywhVarA);
            Object objO0 = wceVar2.o0();
            pk5 pk5Var = qk5.a;
            if (zH || objO0 == pk5Var) {
                objO0 = new cq7(ywhVarA, i, null, (byte) 8);
                wceVar2.R0(objO0);
            }
            isg.k(wceVar2, numValueOf, (Function2) objO0);
            b5f b5fVar = new b5f(3);
            j42 j42Var = new j42(2.0f, true, new b31((byte) 25));
            j42 j42Var2 = new j42(2.0f, true, new b31((byte) 25));
            boolean z = ((i3 & 14) == 4) | ((i3 & 896) == 256);
            Object objO1 = wceVar2.o0();
            if (z || objO1 == pk5Var) {
                objO1 = new mdw((Object) o9zVar, (Object) function1, (byte) 28);
                wceVar2.R0(objO1);
            }
            wceVar = wceVar2;
            cm60.o(b5fVar, o7lVar, ywhVarA, csoVar2, j42Var, j42Var2, null, false, null, (Function1) objO1, wceVar, ((i3 >> 9) & SyslogConstants.LOG_ALERT) | 1769472 | (i3 & 7168), 0, 912);
        } else {
            wceVar = wceVar2;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new tbe((byte) 3, i, i2, o9zVar, function1, csoVar, o7lVar);
        }
    }

    public static final boolean v(Bundle bundle, String str) {
        str.getClass();
        return bundle.containsKey(str);
    }

    public static boolean w(CharSequence charSequence, CharSequence[] charSequenceArr) {
        charSequence.getClass();
        for (CharSequence charSequence2 : charSequenceArr) {
            if (StringsKt.L(charSequence, charSequence2, false)) {
                return true;
            }
        }
        return false;
    }

    public static final boolean x(Bundle bundle, Bundle bundle2) {
        bundle2.getClass();
        return iaj.U(bundle, bundle2);
    }

    public static final int y(Bundle bundle) {
        return iaj.V(bundle);
    }

    public static yfl z(String str, String str2, t6t t6tVar) {
        t6tVar.getClass();
        StringBuilder sb = new StringBuilder();
        sb.append("form-data; name=");
        usk uskVar = zfl.e;
        s9j.t(str, sb);
        if (str2 != null) {
            sb.append("; filename=");
            s9j.t(str2, sb);
        }
        String string = sb.toString();
        lb1 lb1Var = new lb1((byte) 4);
        lb1Var.h("Content-Disposition", string);
        vkf vkfVarK = lb1Var.k();
        if (vkfVarK.f("Content-Type") != null) {
            k530.l("Unexpected header: Content-Type");
            return null;
        }
        if (vkfVarK.f("Content-Length") == null) {
            return new yfl(vkfVarK, t6tVar);
        }
        k530.l("Unexpected header: Content-Length");
        return null;
    }
}
