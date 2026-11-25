package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.SurfaceTexture;
import android.os.Build;
import android.os.Handler;
import android.util.ArrayMap;
import android.util.Log;
import android.util.Size;
import android.view.Surface;
import androidx.camera.camera2.internal.compat.quirk.ExcludedSupportedSizesQuirk;
import androidx.camera.camera2.internal.compat.quirk.ExtraSupportedOutputSizeQuirk;
import androidx.fragment.app.Fragment;
import androidx.preference.Preference;
import androidx.preference.PreferenceGroup;
import ch.qos.logback.classic.Level;
import ch.qos.logback.core.CoreConstants;
import com.alltrails.alltrails.R;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import io.netty.handler.codec.http.HttpConstants;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class phm implements lcg, bzq, jb3, pox, hnk, m78, yzw, cp9, t5e, OnCompleteListener {
    public final /* synthetic */ byte b;
    public Object c;
    public Object d;

    public phm(n030 n030Var, byte b) {
        this.b = b;
        switch (b) {
            case 15:
                this.c = myh.b(new p77(n030Var, (byte) 3));
                this.d = myh.b(new w8r(this, (byte) 26));
                break;
            default:
                this.c = n030Var;
                this.d = new DecimalFormatSymbols(Locale.getDefault());
                break;
        }
    }

    public static cpy E(phm phmVar, n3l n3lVar) {
        Pair pair;
        phmVar.getClass();
        if (((n030) phmVar.c).k() == vok.Metric) {
            Integer numValueOf = Integer.valueOf(R.string.distance_meters_label);
            double d = n3lVar.a;
            pair = new Pair(numValueOf, Double.valueOf(d >= 0.0d ? d : 0.0d));
        } else {
            Integer numValueOf2 = Integer.valueOf(R.string.distance_feet_label);
            double dC = n3lVar.c();
            pair = new Pair(numValueOf2, Double.valueOf(dC >= 0.0d ? dC : 0.0d));
        }
        int iIntValue = ((Number) pair.b).intValue();
        String strC = ec10.c(((Number) pair.c).doubleValue());
        strC.getClass();
        return dpy.e(iIntValue, new apy(strC));
    }

    public static cpy F(float f) {
        int iB = gmk.b(f);
        return iB < 1 ? new bpy(R.string.terrain_breakdown_minimum_percent) : new apy(String.format("%d%%", Arrays.copyOf(new Object[]{Integer.valueOf(iB)}, 1)));
    }

    /* JADX WARN: Code duplicated, block: B:15:0x001e A[RETURN] */
    public static int P(al alVar, boolean z) {
        int i = l8t.a[alVar.ordinal()];
        int i2 = 1;
        if (i == 1) {
            return 0;
        }
        if (i != 2) {
            i2 = 3;
            if (i != 3) {
                if (i != 4) {
                    k530.a();
                    return 0;
                }
                if (!z) {
                    return 2;
                }
            } else if (z) {
                return 2;
            }
        }
        return i2;
    }

    public void A(long j) {
        this.c = Long.valueOf(j);
    }

    public void B(int i, int[] iArr) {
        iie iieVar;
        iie iieVar2;
        iie iieVar3;
        hie hieVar = (hie) this.c;
        if (i == 0) {
            k530.l("No error correction bytes");
            return;
        }
        int length = iArr.length - i;
        if (length <= 0) {
            k530.l("No data bytes provided");
            return;
        }
        ArrayList arrayList = (ArrayList) this.d;
        int i2 = 1;
        int i3 = 0;
        if (i >= arrayList.size()) {
            iie iieVar4 = (iie) u.f(1, arrayList);
            int size = arrayList.size();
            while (size <= i) {
                int[] iArr2 = {i2, hieVar.a[(size - 1) + (hieVar.f ? 1 : 0)]};
                if (iArr2[i3] == 0) {
                    int i4 = i2;
                    while (i4 < 2 && iArr2[i4] == 0) {
                        i4++;
                    }
                    if (i4 == 2) {
                        iArr2 = new int[]{i3};
                    } else {
                        int i5 = 2 - i4;
                        int[] iArr3 = new int[i5];
                        System.arraycopy(iArr2, i4, iArr3, i3, i5);
                        iArr2 = iArr3;
                    }
                }
                hie hieVar2 = iieVar4.a;
                if (!hieVar2.equals(hieVar)) {
                    k530.l("GenericGFPolys do not have same GenericGF field");
                    return;
                }
                int[] iArr4 = iieVar4.b;
                if (iArr4[i3] == 0 || iArr2[i3] == 0) {
                    iieVar4 = hieVar2.c;
                } else {
                    int length2 = iArr4.length;
                    int length3 = iArr2.length;
                    int[] iArr5 = new int[(length2 + length3) - i2];
                    int i6 = i3;
                    while (i6 < length2) {
                        int i7 = iArr4[i6];
                        while (i3 < length3) {
                            int i8 = i6 + i3;
                            iArr5[i8] = iArr5[i8] ^ hieVar2.a(i7, iArr2[i3]);
                            i3++;
                            iArr4 = iArr4;
                        }
                        i6++;
                        i3 = 0;
                    }
                    iieVar4 = new iie(hieVar2, iArr5);
                }
                arrayList.add(iieVar4);
                size++;
                i2 = 1;
                i3 = 0;
            }
        }
        iie iieVar5 = (iie) arrayList.get(i);
        int[] iArr6 = new int[length];
        System.arraycopy(iArr, 0, iArr6, 0, length);
        if (length == 0) {
            qfu.e();
            return;
        }
        if (length > 1 && iArr6[0] == 0) {
            int i9 = 1;
            while (i9 < length && iArr6[i9] == 0) {
                i9++;
            }
            if (i9 == length) {
                iArr6 = new int[]{0};
            } else {
                int i10 = length - i9;
                int[] iArr7 = new int[i10];
                System.arraycopy(iArr6, i9, iArr7, 0, i10);
                iArr6 = iArr7;
            }
        }
        if (i < 0) {
            qfu.e();
            return;
        }
        int length4 = iArr6.length;
        int[] iArr8 = new int[length4 + i];
        for (int i11 = 0; i11 < length4; i11++) {
            iArr8[i11] = hieVar.a(iArr6[i11], 1);
        }
        iie iieVar6 = new iie(hieVar, iArr8);
        hie hieVar3 = iieVar5.a;
        int[] iArr9 = iieVar5.b;
        boolean zEquals = hieVar.equals(hieVar3);
        iie iieVar7 = hieVar.c;
        if (!zEquals) {
            k530.l("GenericGFPolys do not have same GenericGF field");
            return;
        }
        if (iArr9[0] == 0) {
            k530.l("Divide by 0");
            return;
        }
        int i12 = iArr9[(iArr9.length - 1) - iieVar5.b()];
        if (i12 == 0) {
            throw new ArithmeticException();
        }
        int i13 = hieVar.a[(hieVar.d - hieVar.b[i12]) - 1];
        iie iieVarA = iieVar7;
        while (true) {
            int[] iArr10 = iieVar6.b;
            if (iieVar6.b() < iieVar5.b() || iArr10[0] == 0) {
                break;
            }
            int iB = iieVar6.b() - iieVar5.b();
            int iA = hieVar.a(iArr10[(iArr10.length - 1) - iieVar6.b()], i13);
            hie hieVar4 = iieVar5.a;
            if (iB < 0) {
                qfu.e();
                return;
            }
            if (iA == 0) {
                iieVar2 = hieVar4.c;
                iieVar = iieVar5;
            } else {
                int length5 = iArr9.length;
                int[] iArr11 = new int[length5 + iB];
                int i14 = 0;
                while (i14 < length5) {
                    iArr11[i14] = hieVar4.a(iArr9[i14], iA);
                    i14++;
                    iieVar5 = iieVar5;
                }
                iieVar = iieVar5;
                iieVar2 = new iie(hieVar4, iArr11);
            }
            if (iB < 0) {
                qfu.e();
                return;
            }
            if (iA == 0) {
                iieVar3 = iieVar7;
            } else {
                int[] iArr12 = new int[iB + 1];
                iArr12[0] = iA;
                iieVar3 = new iie(hieVar, iArr12);
            }
            iieVarA = iieVarA.a(iieVar3);
            iieVar6 = iieVar6.a(iieVar2);
            iieVar5 = iieVar;
        }
        int[] iArr13 = new iie[]{iieVarA, iieVar6}[1].b;
        int length6 = i - iArr13.length;
        for (int i15 = 0; i15 < length6; i15++) {
            iArr[length + i15] = 0;
        }
        System.arraycopy(iArr13, 0, iArr, length + length6, iArr13.length);
    }

    public uoy C(n3l n3lVar) {
        Pair pair;
        String str;
        if (((n030) this.c).k() == vok.Metric) {
            Integer numValueOf = Integer.valueOf(R.string.distance_kilometers_label);
            double dE = n3lVar.e();
            pair = new Pair(numValueOf, Double.valueOf(dE >= 0.0d ? dE : 0.0d));
        } else {
            Integer numValueOf2 = Integer.valueOf(R.string.distance_miles_label);
            double dB = n3lVar.b();
            pair = new Pair(numValueOf2, Double.valueOf(dB >= 0.0d ? dB : 0.0d));
        }
        int iIntValue = ((Number) pair.b).intValue();
        double dDoubleValue = ((Number) pair.c).doubleValue();
        if (dDoubleValue >= 100.0d) {
            str = "#0";
        } else {
            str = dDoubleValue >= 10.0d ? "#0.0" : "#0.00";
        }
        String str2 = new DecimalFormat(str, (DecimalFormatSymbols) this.d).format(dDoubleValue);
        return dpy.e(iIntValue, yjx.g(str2, str2));
    }

    public cpy D(n3l n3lVar) {
        boolean z = ((n030) this.c).k() == vok.Metric;
        lb10 xihVar = z ? new xih(n3lVar.e()) : new w3l(n3lVar.b());
        if (xihVar.getValue() < 0.1d) {
            return z ? new bpy(R.string.terrain_breakdown_minimum_distance_kilometers) : new bpy(R.string.terrain_breakdown_minimum_distance_miles);
        }
        Object objH = chj.H(xihVar, ((fn3) this.d).b, 1);
        ect ectVar = gct.c;
        if (objH instanceof fct) {
            objH = "";
        }
        return new apy((CharSequence) objH);
    }

    public void G(String str, String str2, Function1 function1) {
        LinkedHashMap linkedHashMap = ((x5b) this.d).a;
        ibw ibwVar = new ibw(this, str, str2);
        function1.invoke(ibwVar);
        String str3 = (String) this.c;
        ArrayList arrayList = ibwVar.b;
        ArrayList arrayList2 = new ArrayList(jz4.q(10, arrayList));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add((String) ((Pair) it.next()).b);
        }
        String strD = (String) ibwVar.c.b;
        strD.getClass();
        StringBuilder sb = new StringBuilder(str);
        sb.append(CoreConstants.LEFT_PARENTHESIS_CHAR);
        sb.append(CollectionsKt.b0(arrayList2, "", null, null, mxn.E, 30));
        sb.append(CoreConstants.RIGHT_PARENTHESIS_CHAR);
        if (strD.length() > 1) {
            strD = fbu.d(';', "L", strD);
        }
        sb.append(strD);
        String strE = d6e.e(CoreConstants.DOT, str3, sb.toString());
        f310 f310Var = (f310) ibwVar.c.c;
        ArrayList arrayList3 = new ArrayList(jz4.q(10, arrayList));
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            arrayList3.add((f310) ((Pair) it2.next()).c);
        }
        linkedHashMap.put(strE, new myq(f310Var, arrayList3, ibwVar.a));
    }

    public Long H() {
        return (Long) this.d;
    }

    public Long I() {
        return (Long) this.c;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    public Object J(long j, yk6 yk6Var) {
        ohm ohmVar;
        if (yk6Var instanceof ohm) {
            ohmVar = (ohm) yk6Var;
            int i = ohmVar.j;
            if ((i & Level.ALL_INT) != 0) {
                ohmVar.j = i - Level.ALL_INT;
            } else {
                ohmVar = new ohm(this, yk6Var);
            }
        } else {
            ohmVar = new ohm(this, yk6Var);
        }
        ohm ohmVar2 = ohmVar;
        Object obj = ohmVar2.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = ohmVar2.j;
        if (i2 != 0) {
            if (i2 == 1) {
                hzg.W(obj);
                return ((gct) obj).b;
            }
            k530.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        hzg.W(obj);
        yza yzaVar = (yza) this.d;
        ii1 ii1Var = new ii1(this, j, null, (byte) 19);
        y61 y61Var = new y61(2, nhm.a, nhm.class, "from", "from(Lcom/alltrails/navigator/data/service/EndpointGetTrailNavigatorModalData$Response;)Lcom/alltrails/navigator/domain/navigatormodal/NavigatorModal;", 4, (byte) 12);
        ohmVar2.j = 1;
        Object objA = yzaVar.a(ii1Var, y61Var, ohmVar2);
        return objA == vo6Var ? vo6Var : objA;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object K(long j, yk6 yk6Var) {
        x9n x9nVar;
        Object objA;
        phm phmVar;
        if (yk6Var instanceof x9n) {
            x9nVar = (x9n) yk6Var;
            int i = x9nVar.k;
            if ((i & Level.ALL_INT) != 0) {
                x9nVar.k = i - Level.ALL_INT;
            } else {
                x9nVar = new x9n(this, yk6Var);
            }
        } else {
            x9nVar = new x9n(this, yk6Var);
        }
        Object obj = x9nVar.i;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = x9nVar.k;
        if (i2 == 0) {
            hzg.W(obj);
            yza yzaVar = (yza) this.d;
            Continuation continuation = null;
            ii1 ii1Var = new ii1(this, j, continuation, (byte) 21);
            nm9 nm9Var = new nm9(2, continuation, (byte) 26);
            x9nVar.h = this;
            x9nVar.k = 1;
            objA = yzaVar.a(ii1Var, nm9Var, x9nVar);
            if (objA == vo6Var) {
                return vo6Var;
            }
            phmVar = this;
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            phmVar = x9nVar.h;
            hzg.W(obj);
            objA = ((gct) obj).b;
        }
        phmVar.getClass();
        Throwable thB = gct.b(objA);
        if (thB == null) {
            return new ban((w9n) objA);
        }
        y.i("NotificationPreferencesRepository", "Problem loading notification preferences", thB);
        return aan.a;
    }

    public synchronized List L(String str) {
        List arrayList;
        try {
            if (!((ArrayList) this.c).contains(str)) {
                ((ArrayList) this.c).add(str);
            }
            arrayList = (List) ((HashMap) this.d).get(str);
            if (arrayList == null) {
                arrayList = new ArrayList();
                ((HashMap) this.d).put(str, arrayList);
            }
        } catch (Throwable th) {
            throw th;
        }
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object M(yk6 yk6Var) {
        tnu tnuVar;
        Object objA;
        if (yk6Var instanceof tnu) {
            tnuVar = (tnu) yk6Var;
            int i = tnuVar.j;
            if ((i & Level.ALL_INT) != 0) {
                tnuVar.j = i - Level.ALL_INT;
            } else {
                tnuVar = new tnu(this, yk6Var);
            }
        } else {
            tnuVar = new tnu(this, yk6Var);
        }
        Object obj = tnuVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = tnuVar.j;
        Continuation continuation = null;
        if (i2 == 0) {
            hzg.W(obj);
            yza yzaVar = (yza) this.d;
            hp2 hp2Var = new hp2((Object) this, continuation, (byte) 16);
            lpn lpnVar = new lpn(2, continuation, (byte) 11);
            tnuVar.j = 1;
            objA = yzaVar.a(hp2Var, lpnVar, tnuVar);
            if (objA == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(obj);
            objA = ((gct) obj).b;
        }
        return gct.b(objA) == null ? new p5s((List) objA) : o5s.a;
    }

    public synchronized ArrayList N(Class cls, Class cls2) {
        ArrayList arrayList;
        arrayList = new ArrayList();
        Iterator it = ((ArrayList) this.c).iterator();
        while (it.hasNext()) {
            List<pat> list = (List) ((HashMap) this.d).get((String) it.next());
            if (list != null) {
                for (pat patVar : list) {
                    if ((patVar.a.isAssignableFrom(cls) && cls2.isAssignableFrom(patVar.b)) && !arrayList.contains(patVar.b)) {
                        arrayList.add(patVar.b);
                    }
                }
            }
        }
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0078  */
    /* JADX WARN: Code duplicated, block: B:28:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:31:0x00b9 A[LOOP:0: B:29:0x00b3->B:31:0x00b9, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0057, code lost:
    
        if (r9 == r1) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0091, code lost:
    
        if (r9 == r1) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0093, code lost:
    
        return r1;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x0091 -> B:25:0x0094). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object O(defpackage.yk6 r9) {
        /*
            Method dump skipped, instruction units count: 219
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.phm.O(yk6):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object Q(long j, w9n w9nVar, yk6 yk6Var) {
        y9n y9nVar;
        Object objB;
        phm phmVar;
        if (yk6Var instanceof y9n) {
            y9nVar = (y9n) yk6Var;
            int i = y9nVar.k;
            if ((i & Level.ALL_INT) != 0) {
                y9nVar.k = i - Level.ALL_INT;
            } else {
                y9nVar = new y9n(this, yk6Var);
            }
        } else {
            y9nVar = new y9n(this, yk6Var);
        }
        Object obj = y9nVar.i;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = y9nVar.k;
        if (i2 == 0) {
            hzg.W(obj);
            yza yzaVar = (yza) this.d;
            yye yyeVar = new yye(this, j, w9nVar, null, (byte) 4);
            y9nVar.h = this;
            y9nVar.k = 1;
            objB = yzaVar.b(yyeVar, y9nVar);
            if (objB == vo6Var) {
                return vo6Var;
            }
            phmVar = this;
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            phmVar = y9nVar.h;
            hzg.W(obj);
            objB = ((gct) obj).b;
        }
        phmVar.getClass();
        Throwable thB = gct.b(objB);
        if (thB == null) {
            return can.a;
        }
        y.i("NotificationPreferencesRepository", "Problem updating notification preferences", thB);
        return aan.a;
    }

    @Override // defpackage.hnk
    public void a() {
        ((hnk) this.d).a();
    }

    /* JADX WARN: Code duplicated, block: B:40:0x00e5  */
    @Override // defpackage.jb3
    public ib3 b(d7c d7cVar, long j) {
        int iG;
        long position = d7cVar.getPosition();
        int iMin = (int) Math.min(20000L, d7cVar.getLength() - position);
        lop lopVar = (lop) this.d;
        lopVar.J(iMin);
        d7cVar.J(lopVar.a, 0, iMin);
        int i = -1;
        int i2 = -1;
        long j2 = -9223372036854775807L;
        while (lopVar.a() >= 4) {
            if (q5d.g(lopVar.b, lopVar.a) != 442) {
                lopVar.N(1);
            } else {
                lopVar.N(4);
                long jC = mor.c(lopVar);
                if (jC != -9223372036854775807L) {
                    long jB = ((pvy) this.c).b(jC);
                    if (jB > j) {
                        return j2 == -9223372036854775807L ? new ib3(jB, -1, position) : new ib3(-9223372036854775807L, 0, position + ((long) i2));
                    }
                    long j3 = 100000 + jB;
                    i2 = lopVar.b;
                    if (j3 > j) {
                        return new ib3(-9223372036854775807L, 0, position + ((long) i2));
                    }
                    j2 = jB;
                }
                int i3 = lopVar.c;
                if (lopVar.a() >= 10) {
                    lopVar.N(9);
                    int iZ = lopVar.z() & 7;
                    if (lopVar.a() >= iZ) {
                        lopVar.N(iZ);
                        if (lopVar.a() >= 4) {
                            if (q5d.g(lopVar.b, lopVar.a) != 443) {
                                while (lopVar.a() >= 4) {
                                    iG = q5d.g(lopVar.b, lopVar.a);
                                    if (iG == 442) {
                                        break;
                                    }
                                    break;
                                }
                            }
                            lopVar.N(4);
                            int iG2 = lopVar.G();
                            if (lopVar.a() < iG2) {
                                lopVar.M(i3);
                            } else {
                                lopVar.N(iG2);
                                while (lopVar.a() >= 4) {
                                    iG = q5d.g(lopVar.b, lopVar.a);
                                    if (iG == 442 || iG == 441 || (iG >>> 8) != 1) {
                                        break;
                                    }
                                    lopVar.N(4);
                                    if (lopVar.a() < 2) {
                                        lopVar.M(i3);
                                        break;
                                    }
                                    lopVar.M(Math.min(lopVar.c, lopVar.b + lopVar.G()));
                                }
                            }
                        } else {
                            lopVar.M(i3);
                        }
                    } else {
                        lopVar.M(i3);
                    }
                } else {
                    lopVar.M(i3);
                }
                i = lopVar.b;
            }
        }
        return j2 != -9223372036854775807L ? new ib3(j2, -2, position + ((long) i)) : ib3.d;
    }

    @Override // defpackage.hnk, defpackage.hfw
    public void c(cj9 cj9Var) {
        jj9.replace((ae5) this.c, cj9Var);
    }

    @Override // defpackage.lcg
    public void close() {
        ((wgw) this.c).close();
    }

    @Override // defpackage.lcg
    public int d() {
        return ((wgw) this.c).d();
    }

    @Override // defpackage.lcg
    public icg e() {
        return y(((wgw) this.c).e());
    }

    @Override // defpackage.m78
    public void f(Exception exc) {
        zsw zswVar = (zsw) this.d;
        s6l s6lVar = (s6l) this.c;
        s6l s6lVar2 = zswVar.g;
        if (s6lVar2 == null || s6lVar2 != s6lVar) {
            return;
        }
        zsw zswVar2 = (zsw) this.d;
        s6l s6lVar3 = (s6l) this.c;
        rh8 rh8Var = zswVar2.c;
        b78 b78Var = zswVar2.h;
        n78 n78Var = s6lVar3.c;
        rh8Var.a(b78Var, exc, n78Var, n78Var.b());
    }

    @Override // defpackage.lcg
    public int g() {
        return ((wgw) this.c).g();
    }

    @Override // defpackage.lcg
    public Surface getSurface() {
        return ((wgw) this.c).getSurface();
    }

    @Override // defpackage.lcg
    public int getWidth() {
        return ((wgw) this.c).getWidth();
    }

    @Override // defpackage.lcg
    public void h() {
        ((wgw) this.c).h();
    }

    @Override // defpackage.yzw
    public long i(long j) {
        qjj qjjVar = (qjj) this.c;
        Long lValueOf = (Long) qjjVar.c(j);
        if (lValueOf == null) {
            s5d s5dVar = (s5d) this.d;
            long j2 = s5dVar.b;
            s5dVar.b = 1 + j2;
            lValueOf = Long.valueOf(j2);
            qjjVar.g(j, lValueOf);
        }
        return lValueOf.longValue();
    }

    @Override // defpackage.lcg
    public int j() {
        return ((wgw) this.c).j();
    }

    @Override // defpackage.pox
    public Task k(Object obj) throws Throwable {
        FileWriter fileWriter;
        dr5 dr5Var = (dr5) this.d;
        JSONObject jSONObject = (JSONObject) ((jr6) ((ko40) this.c).e).b.submit(new ve(this, (byte) 12)).get();
        FileWriter fileWriter2 = null;
        if (jSONObject != null) {
            tuv tuvVarC = ((c6j) dr5Var.c).C(jSONObject);
            s0f s0fVar = (s0f) dr5Var.d;
            long j = tuvVarC.c;
            if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                Log.v("FirebaseCrashlytics", "Writing settings to cache file...", null);
            }
            try {
                jSONObject.put("expires_at", j);
                fileWriter = new FileWriter((File) s0fVar.c);
                try {
                    try {
                        fileWriter.write(jSONObject.toString());
                        fileWriter.flush();
                    } catch (Throwable th) {
                        th = th;
                        fileWriter2 = fileWriter;
                        p45.t(fileWriter2, "Failed to close settings writer.");
                        throw th;
                    }
                } catch (Exception e) {
                    e = e;
                    Log.e("FirebaseCrashlytics", "Failed to cache settings", e);
                }
            } catch (Exception e2) {
                e = e2;
                fileWriter = null;
            } catch (Throwable th2) {
                th = th2;
                p45.t(fileWriter2, "Failed to close settings writer.");
                throw th;
            }
            p45.t(fileWriter, "Failed to close settings writer.");
            dr5.i("Loaded settings: ", jSONObject);
            String str = ((nvv) dr5Var.b).f;
            SharedPreferences.Editor editorEdit = ((Context) dr5Var.a).getSharedPreferences("com.google.firebase.crashlytics", 0).edit();
            editorEdit.putString("existing_instance_identifier", str);
            editorEdit.apply();
            ((AtomicReference) dr5Var.g).set(tuvVarC);
            ((hey) ((AtomicReference) dr5Var.h).get()).d(tuvVarC);
        }
        return Tasks.d(null);
    }

    @Override // defpackage.cp9
    public void l() {
        ijs ijsVar = (ijs) this.c;
        synchronized (ijsVar) {
            ijsVar.d = ijsVar.b.length;
        }
    }

    @Override // defpackage.cp9
    public void m(xc3 xc3Var, Bitmap bitmap) throws IOException {
        IOException iOException = ((kza) this.d).c;
        if (iOException != null) {
            if (bitmap == null) {
                throw iOException;
            }
            xc3Var.g(bitmap);
            throw iOException;
        }
    }

    @Override // defpackage.m78
    public void n(Object obj) {
        zsw zswVar = (zsw) this.d;
        s6l s6lVar = (s6l) this.c;
        s6l s6lVar2 = zswVar.g;
        if (s6lVar2 == null || s6lVar2 != s6lVar) {
            return;
        }
        zsw zswVar2 = (zsw) this.d;
        s6l s6lVar3 = (s6l) this.c;
        kh9 kh9Var = zswVar2.b.p;
        if (obj == null || !kh9Var.a(s6lVar3.c.b())) {
            rh8 rh8Var = zswVar2.c;
            wgh wghVar = s6lVar3.a;
            n78 n78Var = s6lVar3.c;
            rh8Var.c(wghVar, obj, n78Var, n78Var.b(), zswVar2.h);
            return;
        }
        zswVar2.f = obj;
        rh8 rh8Var2 = zswVar2.c;
        rh8Var2.t = ph8.SWITCH_TO_SOURCE_SERVICE;
        koa koaVar = rh8Var2.q;
        (koaVar.m ? koaVar.i : koaVar.h).execute(rh8Var2);
    }

    @Override // defpackage.lcg
    public void o(kcg kcgVar, Executor executor) {
        ((wgw) this.c).o(new qoi(this, kcgVar, (byte) 15), executor);
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public void onComplete(Task task) {
        task.getClass();
        zxm zxmVarN = zxm.n(zv20.NearbyTrails.getRoute());
        odz odzVar = (odz) this.c;
        List list = (List) this.d;
        j3h j3hVar = odzVar.k;
        List<ucw> list2 = list;
        ArrayList arrayList = new ArrayList(jz4.q(10, list2));
        for (ucw ucwVar : list2) {
            ucwVar.getClass();
            arrayList.add(new yw20(ucwVar.getTrailRemoteId(), ucwVar.getIo.ktor.http.LinkHeader.Parameters.Title java.lang.String(), ucwVar.getDistance(), ucwVar.getElevationGain(), ucwVar.getProfilePhotoUrl()));
        }
        ((w78) zxmVarN.d).a.put("nearby_trails_data", ((t9h) j3hVar.c).c(new a52(yw20.Companion.serializer(), (byte) 0), arrayList));
        odzVar.c().d(zxmVarN.f());
    }

    @Override // defpackage.hnk, defpackage.hfw
    public void onError(Throwable th) {
        ((hnk) this.d).onError(th);
    }

    @Override // defpackage.t5e
    public void onFailure(Throwable th) {
        throw new IllegalStateException("SurfaceReleaseFuture did not complete nicely.", th);
    }

    @Override // defpackage.hnk, defpackage.hfw
    public void onSuccess(Object obj) {
        switch (this.b) {
            case 21:
                ((hnk) this.d).onSuccess(obj);
                break;
            default:
                oo3.D("Unexpected result from SurfaceRequest. Surface was provided twice.", ((jv2) obj).a != 3);
                chj.D("TextureViewImpl", "SurfaceTexture about to manually be destroyed");
                ((SurfaceTexture) this.c).release();
                tpy tpyVar = ((spy) this.d).b;
                if (tpyVar.j != null) {
                    tpyVar.j = null;
                }
                break;
        }
    }

    @Override // defpackage.jb3
    public void p() {
        lop lopVar = (lop) this.d;
        byte[] bArr = va20.b;
        lopVar.K(bArr.length, bArr);
    }

    @Override // defpackage.lcg
    public icg q() {
        return y(((wgw) this.c).q());
    }

    @Override // defpackage.bzq
    public void r(Preference preference) {
        ((PreferenceGroup) this.c).T = Integer.MAX_VALUE;
        szq szqVar = (szq) this.d;
        Handler handler = szqVar.f;
        vd vdVar = szqVar.g;
        handler.removeCallbacks(vdVar);
        handler.post(vdVar);
    }

    public Size[] s(Size[] sizeArr, int i) {
        ArrayList arrayList;
        List arrayList2;
        ArrayList arrayList3 = new ArrayList(Arrays.asList(sizeArr));
        if (((ExtraSupportedOutputSizeQuirk) this.c) != null) {
            Size[] sizeArr2 = (i == 34 && "motorola".equalsIgnoreCase(Build.BRAND) && "moto e5 play".equalsIgnoreCase(Build.MODEL)) ? new Size[]{new Size(1440, 1080), new Size(960, 720)} : new Size[0];
            if (sizeArr2.length > 0) {
                arrayList3.addAll(Arrays.asList(sizeArr2));
            }
        }
        c860 c860Var = (c860) this.d;
        if (((ExcludedSupportedSizesQuirk) lb9.a.d(ExcludedSupportedSizesQuirk.class)) == null) {
            arrayList2 = new ArrayList();
        } else {
            String str = c860Var.c;
            String str2 = Build.BRAND;
            if ("OnePlus".equalsIgnoreCase(str2) && "OnePlus6".equalsIgnoreCase(Build.DEVICE)) {
                arrayList = new ArrayList();
                if (str.equals("0") && i == 256) {
                    arrayList.add(new Size(4160, 3120));
                    arrayList.add(new Size(4000, 3000));
                }
            } else if ("OnePlus".equalsIgnoreCase(str2) && "OnePlus6T".equalsIgnoreCase(Build.DEVICE)) {
                arrayList = new ArrayList();
                if (str.equals("0") && i == 256) {
                    arrayList.add(new Size(4160, 3120));
                    arrayList.add(new Size(4000, 3000));
                }
            } else if ("HUAWEI".equalsIgnoreCase(str2) && "HWANE".equalsIgnoreCase(Build.DEVICE)) {
                arrayList = new ArrayList();
                if (str.equals("0") && (i == 34 || i == 35)) {
                    arrayList.add(new Size(720, 720));
                    arrayList.add(new Size(400, 400));
                }
            } else if ("SAMSUNG".equalsIgnoreCase(str2) && "ON7XELTE".equalsIgnoreCase(Build.DEVICE)) {
                arrayList = new ArrayList();
                if (str.equals("0")) {
                    if (i == 34) {
                        arrayList.add(new Size(4128, 3096));
                        arrayList.add(new Size(4128, 2322));
                        arrayList.add(new Size(3088, 3088));
                        arrayList.add(new Size(3264, 2448));
                        arrayList.add(new Size(3264, 1836));
                        arrayList.add(new Size(2048, 1536));
                        arrayList.add(new Size(2048, 1152));
                        arrayList.add(new Size(1920, 1080));
                    } else if (i == 35) {
                        arrayList.add(new Size(4128, 2322));
                        arrayList.add(new Size(3088, 3088));
                        arrayList.add(new Size(3264, 2448));
                        arrayList.add(new Size(3264, 1836));
                        arrayList.add(new Size(2048, 1536));
                        arrayList.add(new Size(2048, 1152));
                        arrayList.add(new Size(1920, 1080));
                    }
                } else if (str.equals("1") && (i == 34 || i == 35)) {
                    arrayList.add(new Size(3264, 2448));
                    arrayList.add(new Size(3264, 1836));
                    arrayList.add(new Size(2448, 2448));
                    arrayList.add(new Size(1920, 1920));
                    arrayList.add(new Size(2048, 1536));
                    arrayList.add(new Size(2048, 1152));
                    arrayList.add(new Size(1920, 1080));
                }
            } else if ("SAMSUNG".equalsIgnoreCase(str2) && "J7XELTE".equalsIgnoreCase(Build.DEVICE)) {
                arrayList = new ArrayList();
                if (str.equals("0")) {
                    if (i == 34) {
                        arrayList.add(new Size(4128, 3096));
                        arrayList.add(new Size(4128, 2322));
                        arrayList.add(new Size(3088, 3088));
                        arrayList.add(new Size(3264, 2448));
                        arrayList.add(new Size(3264, 1836));
                        arrayList.add(new Size(2048, 1536));
                        arrayList.add(new Size(2048, 1152));
                        arrayList.add(new Size(1920, 1080));
                    } else if (i == 35) {
                        arrayList.add(new Size(2048, 1536));
                        arrayList.add(new Size(2048, 1152));
                        arrayList.add(new Size(1920, 1080));
                    }
                } else if (str.equals("1") && (i == 34 || i == 35)) {
                    arrayList.add(new Size(2576, 1932));
                    arrayList.add(new Size(2560, 1440));
                    arrayList.add(new Size(1920, 1920));
                    arrayList.add(new Size(2048, 1536));
                    arrayList.add(new Size(2048, 1152));
                    arrayList.add(new Size(1920, 1080));
                }
            } else if ("REDMI".equalsIgnoreCase(str2) && "joyeuse".equalsIgnoreCase(Build.DEVICE)) {
                arrayList = new ArrayList();
                if (str.equals("0") && i == 256) {
                    arrayList.add(new Size(9280, 6944));
                }
            } else if (ExcludedSupportedSizesQuirk.c()) {
                ArrayList arrayList4 = new ArrayList();
                arrayList2 = arrayList4;
                if (i == 35) {
                    arrayList4.add(new Size(3840, 2160));
                    arrayList4.add(new Size(3264, 2448));
                    arrayList4.add(new Size(3200, 2400));
                    arrayList4.add(new Size(2688, 1512));
                    arrayList4.add(new Size(2592, 1944));
                    arrayList4.add(new Size(2592, 1940));
                    arrayList4.add(new Size(1920, 1440));
                    arrayList2 = arrayList4;
                }
            } else if (ExcludedSupportedSizesQuirk.b()) {
                ArrayList arrayList5 = new ArrayList();
                arrayList2 = arrayList5;
                if (i == 35) {
                    arrayList5.add(new Size(4032, 3024));
                    arrayList5.add(new Size(4000, 3000));
                    arrayList5.add(new Size(3264, 2448));
                    arrayList5.add(new Size(3200, 2400));
                    arrayList5.add(new Size(3024, 3024));
                    arrayList5.add(new Size(2976, 2976));
                    arrayList5.add(new Size(2448, 2448));
                    arrayList2 = arrayList5;
                }
            } else {
                chj.c0("ExcludedSupportedSizesQuirk", "Cannot retrieve list of supported sizes to exclude on this device.");
                arrayList2 = Collections.EMPTY_LIST;
            }
            arrayList2 = arrayList;
        }
        if (!arrayList2.isEmpty()) {
            arrayList3.removeAll(arrayList2);
        }
        if (arrayList3.isEmpty()) {
            chj.c0("OutputSizesCorrector", "Sizes array becomes empty after excluding problematic output sizes.");
        }
        return (Size[]) arrayList3.toArray(new Size[0]);
    }

    public exu t() {
        return new exu((exu) this.c, (ArrayList) this.d);
    }

    public rfx u() {
        return new rfx(this);
    }

    public swp v(mk1 mk1Var, jwp jwpVar) {
        jwpVar.getClass();
        return new swp(new owp(mk1Var), jwpVar, (wvp) this.c, (io6) this.d);
    }

    public swp w(Fragment fragment, jwp jwpVar) {
        fragment.getClass();
        jwpVar.getClass();
        return new swp(new pwp(fragment), jwpVar, (wvp) this.c, (io6) this.d);
    }

    public o5u x(n5u n5uVar, double d, int i, String str) {
        double dJ;
        String strB;
        n5uVar.getClass();
        double d2 = d / ((double) i);
        int i2 = p5u.a[((vok) ((v2y) this.c).getValue()).ordinal()];
        if (i2 == 1) {
            dJ = n3l.j(d2);
        } else {
            if (i2 != 2) {
                k530.a();
                return null;
            }
            dJ = n3l.i(d2);
        }
        if (dJ >= 1000.0d) {
            strB = ec10.c(dJ);
            strB.getClass();
        } else {
            strB = ec10.b(dJ);
            strB.getClass();
        }
        return new o5u(n5uVar, i, dpy.e(((Number) ((v2y) this.d).getValue()).intValue(), new apy(strB)), false, str);
    }

    public quv y(icg icgVar) {
        f6y f6yVar;
        if (icgVar == null) {
            return null;
        }
        if (((ubr) this.d) == null) {
            f6yVar = f6y.b;
        } else {
            ubr ubrVar = (ubr) this.d;
            android.util.Pair pair = new android.util.Pair(ubrVar.h, ubrVar.i.get(0));
            f6y f6yVar2 = f6y.b;
            ArrayMap arrayMap = new ArrayMap();
            arrayMap.put((String) pair.first, pair.second);
            f6yVar = new f6y(arrayMap);
        }
        this.d = null;
        return new quv(icgVar, new Size(icgVar.getWidth(), icgVar.d()), new c24(new el30(null, f6yVar, icgVar.S0().b())));
    }

    public void z(long j) {
        this.d = Long.valueOf(j);
    }

    public /* synthetic */ phm(Object obj, Object obj2, boolean z, byte b) {
        this.b = b;
        this.d = obj;
        this.c = obj2;
    }

    public /* synthetic */ phm(boolean z) {
        this.b = (byte) 25;
    }

    public phm(byte b) {
        this.b = b;
        switch (b) {
            case 14:
                this.c = new ArrayList();
                this.d = new HashMap();
                break;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                break;
            default:
                this.c = new Object();
                this.d = new LinkedHashMap();
                break;
        }
    }

    public phm(cgg cggVar, tuc tucVar) {
        this.b = HttpConstants.CR;
        cggVar.getClass();
        this.c = cggVar;
        this.d = tucVar;
    }

    public phm(ean eanVar, yza yzaVar) {
        this.b = (byte) 3;
        yzaVar.getClass();
        this.c = eanVar;
        this.d = yzaVar;
    }

    public phm(wfa wfaVar, yza yzaVar) {
        this.b = (byte) 16;
        wfaVar.getClass();
        yzaVar.getClass();
        this.c = wfaVar;
        this.d = yzaVar;
    }

    public phm(kpv kpvVar, yza yzaVar) {
        this.b = (byte) 0;
        kpvVar.getClass();
        yzaVar.getClass();
        this.c = kpvVar;
        this.d = yzaVar;
    }

    public phm(hn hnVar, s9 s9Var) {
        this.b = (byte) 26;
        hnVar.getClass();
        s9Var.getClass();
        this.c = hnVar;
        this.d = s9Var;
    }

    public phm(anc ancVar, s9 s9Var) {
        this.b = (byte) 4;
        s9Var.getClass();
        this.c = ancVar;
        this.d = s9Var;
    }

    public phm(z3s z3sVar, io6 io6Var) {
        this.b = (byte) 11;
        z3sVar.getClass();
        io6Var.getClass();
        this.c = z3sVar;
        this.d = io6Var;
    }

    public /* synthetic */ phm(Object obj, Object obj2, byte b) {
        this.b = b;
        this.c = obj;
        this.d = obj2;
    }

    public phm(exu exuVar) {
        this.b = (byte) 17;
        this.d = new ArrayList();
        this.c = exuVar;
    }

    public phm(hie hieVar) {
        this.b = (byte) 12;
        this.c = hieVar;
        ArrayList arrayList = new ArrayList();
        this.d = arrayList;
        arrayList.add(new iie(hieVar, new int[]{1}));
    }

    public phm(String str) {
        this.b = (byte) 5;
        this.c = (ExtraSupportedOutputSizeQuirk) lb9.a.d(ExtraSupportedOutputSizeQuirk.class);
        this.d = new c860(str, (byte) 2);
    }

    public phm(wgw wgwVar) {
        this.b = (byte) 2;
        this.c = wgwVar;
    }

    public phm(pvy pvyVar) {
        this.b = (byte) 9;
        this.c = pvyVar;
        this.d = new lop();
    }

    public phm(s5d s5dVar) {
        this.b = (byte) 23;
        this.d = s5dVar;
        this.c = new qjj((Object) null);
    }

    public phm(wvp wvpVar, io6 io6Var) {
        this.b = (byte) 7;
        io6Var.getClass();
        this.c = wvpVar;
        this.d = io6Var;
    }
}
