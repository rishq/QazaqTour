package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.PathMeasure;
import android.os.Build;
import androidx.compose.runtime.b;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.health.platform.client.proto.InvalidProtocolBufferException;
import androidx.health.platform.client.proto.l;
import androidx.health.platform.client.proto.v;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.net.SyslogConstants;
import com.alltrails.alltrails.R;
import com.google.android.filament.Camera;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import com.mapbox.bindgen.Value;
import com.mapbox.geojson.Feature;
import com.mapbox.geojson.LineString;
import io.ktor.utils.io.ByteChannelKt;
import io.netty.channel.AdaptiveRecvByteBufAllocator;
import io.netty.handler.codec.http.HttpConstants;
import java.io.File;
import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.h;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public abstract class psg {
    public static Context a;
    public static Boolean b;
    public static final gh5 c = new gh5(false, -869197559, new xx4((byte) 14));
    public static final gh5 d = new gh5(false, -233037299, new rh5(26));
    public static final gh5 e = new gh5(false, 820763339, new zh5(28));
    public static final gh5 f;
    public static final gh5 g;
    public static final gfg h;
    public static final Object i;
    public static final v540 j;

    static {
        new gh5(false, -184273007, new zh5((byte) 29));
        f = new gh5(false, -1193953732, new ji5((byte) 6));
        g = new gh5(false, 465177202, new ji5((byte) 7));
        h = new gfg(false);
        i = new Object();
        j = new v540((byte) 26);
    }

    public static int A(iwu iwuVar, int i2, byte[] bArr, int i3, int i4, zvg zvgVar, v42 v42Var) throws InvalidProtocolBufferException {
        l lVarD = iwuVar.d();
        iwu iwuVar2 = iwuVar;
        byte[] bArr2 = bArr;
        int i5 = i4;
        v42 v42Var2 = v42Var;
        int iV = V(lVarD, iwuVar2, bArr2, i3, i5, v42Var2);
        iwuVar2.b(lVarD);
        v42Var2.e = lVarD;
        zvgVar.add(lVarD);
        while (iV < i5) {
            v42 v42Var3 = v42Var2;
            int i6 = i5;
            int iF = F(bArr2, iV, v42Var3);
            if (i2 != v42Var3.c) {
                break;
            }
            byte[] bArr3 = bArr2;
            iwu iwuVar3 = iwuVar2;
            l lVarD2 = iwuVar3.d();
            iV = V(lVarD2, iwuVar3, bArr3, iF, i6, v42Var3);
            iwuVar2 = iwuVar3;
            bArr2 = bArr3;
            i5 = i6;
            v42Var2 = v42Var3;
            iwuVar2.b(lVarD2);
            v42Var2.e = lVarD2;
            zvgVar.add(lVarD2);
        }
        return iV;
    }

    public static int B(byte[] bArr, int i2, v42 v42Var) throws InvalidProtocolBufferException {
        int iF = F(bArr, i2, v42Var);
        int i3 = v42Var.c;
        if (i3 < 0) {
            throw InvalidProtocolBufferException.b();
        }
        if (i3 == 0) {
            v42Var.e = "";
            return iF;
        }
        v42Var.e = new String(bArr, iF, i3, cwg.a);
        return iF + i3;
    }

    public static int C(byte[] bArr, int i2, v42 v42Var) throws InvalidProtocolBufferException {
        int iF = F(bArr, i2, v42Var);
        int i3 = v42Var.c;
        if (i3 < 0) {
            throw InvalidProtocolBufferException.b();
        }
        if (i3 == 0) {
            v42Var.e = "";
            return iF;
        }
        v42Var.e = la20.a.E(bArr, iF, i3);
        return iF + i3;
    }

    public static int D(int i2, byte[] bArr, int i3, int i4, v vVar, v42 v42Var) throws InvalidProtocolBufferException {
        if ((i2 >>> 3) == 0) {
            throw new InvalidProtocolBufferException("Protocol message contained an invalid tag (zero).");
        }
        int i5 = i2 & 7;
        if (i5 == 0) {
            int iH = H(bArr, i3, v42Var);
            vVar.d(i2, Long.valueOf(v42Var.d));
            return iH;
        }
        if (i5 == 1) {
            vVar.d(i2, Long.valueOf(z(i3, bArr)));
            return i3 + 8;
        }
        if (i5 == 2) {
            int iF = F(bArr, i3, v42Var);
            int i6 = v42Var.c;
            if (i6 < 0) {
                throw InvalidProtocolBufferException.b();
            }
            if (i6 > bArr.length - iF) {
                throw InvalidProtocolBufferException.d();
            }
            if (i6 == 0) {
                vVar.d(i2, wr3.d);
            } else {
                vVar.d(i2, wr3.k(bArr, iF, i6));
            }
            return iF + i6;
        }
        if (i5 != 3) {
            if (i5 != 5) {
                throw new InvalidProtocolBufferException("Protocol message contained an invalid tag (zero).");
            }
            vVar.d(i2, Integer.valueOf(y(i3, bArr)));
            return i3 + 4;
        }
        v vVarC = v.c();
        int i7 = (i2 & (-8)) | 4;
        int i8 = 0;
        while (i3 < i4) {
            int iF2 = F(bArr, i3, v42Var);
            int i9 = v42Var.c;
            if (i9 == i7) {
                i8 = i9;
                i3 = iF2;
                break;
            }
            i3 = D(i9, bArr, iF2, i4, vVarC, v42Var);
            i8 = i9;
        }
        if (i3 > i4 || i8 != i7) {
            throw InvalidProtocolBufferException.c();
        }
        vVar.d(i2, vVarC);
        return i3;
    }

    public static int E(int i2, int i3, v42 v42Var, byte[] bArr) {
        int i4 = i2 & ModuleDescriptor.MODULE_VERSION;
        int i5 = i3 + 1;
        byte b2 = bArr[i3];
        if (b2 >= 0) {
            v42Var.c = i4 | (b2 << 7);
            return i5;
        }
        int i6 = i4 | ((b2 & 127) << 7);
        int i7 = i3 + 2;
        byte b3 = bArr[i5];
        if (b3 >= 0) {
            v42Var.c = i6 | (b3 << 14);
            return i7;
        }
        int i8 = i6 | ((b3 & 127) << 14);
        int i9 = i3 + 3;
        byte b4 = bArr[i7];
        if (b4 >= 0) {
            v42Var.c = i8 | (b4 << 21);
            return i9;
        }
        int i10 = i8 | ((b4 & 127) << 21);
        int i11 = i3 + 4;
        byte b5 = bArr[i9];
        if (b5 >= 0) {
            v42Var.c = i10 | (b5 << 28);
            return i11;
        }
        int i12 = i10 | ((b5 & 127) << 28);
        while (true) {
            int i13 = i11 + 1;
            if (bArr[i11] >= 0) {
                v42Var.c = i12;
                return i13;
            }
            i11 = i13;
        }
    }

    public static int F(byte[] bArr, int i2, v42 v42Var) {
        int i3 = i2 + 1;
        byte b2 = bArr[i2];
        if (b2 < 0) {
            return E(b2, i3, v42Var, bArr);
        }
        v42Var.c = b2;
        return i3;
    }

    public static int G(int i2, byte[] bArr, int i3, int i4, zvg zvgVar, v42 v42Var) {
        ztg ztgVar = (ztg) zvgVar;
        int iF = F(bArr, i3, v42Var);
        ztgVar.f(v42Var.c);
        while (iF < i4) {
            int iF2 = F(bArr, iF, v42Var);
            if (i2 != v42Var.c) {
                break;
            }
            iF = F(bArr, iF2, v42Var);
            ztgVar.f(v42Var.c);
        }
        return iF;
    }

    public static int H(byte[] bArr, int i2, v42 v42Var) {
        int i3 = i2 + 1;
        long j2 = bArr[i2];
        if (j2 >= 0) {
            v42Var.d = j2;
            return i3;
        }
        int i4 = i2 + 2;
        byte b2 = bArr[i3];
        long j3 = (j2 & 127) | (((long) (b2 & 127)) << 7);
        int i5 = 7;
        while (b2 < 0) {
            int i6 = i4 + 1;
            byte b3 = bArr[i4];
            i5 += 7;
            j3 |= ((long) (b3 & 127)) << i5;
            b2 = b3;
            i4 = i6;
        }
        v42Var.d = j3;
        return i4;
    }

    public static boolean I(File file) {
        if (!file.isDirectory()) {
            file.delete();
            return true;
        }
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles == null) {
            return false;
        }
        boolean z = true;
        for (File file2 : fileArrListFiles) {
            z = I(file2) && z;
        }
        return z;
    }

    public static void J(Context context, c6j c6jVar) {
        if (I(Build.VERSION.SDK_INT >= 34 ? context.createDeviceProtectedStorageContext().getCacheDir() : context.createDeviceProtectedStorageContext().getCodeCacheDir())) {
            c6jVar.i(14, null);
        } else {
            c6jVar.i(15, null);
        }
    }

    public static final ArrayList K(Map map) {
        Collection collectionValues = map.values();
        ArrayList arrayList = new ArrayList();
        for (Object obj : collectionValues) {
            c8v c8vVar = (c8v) obj;
            if (Intrinsics.f(c8vVar.b, k9v.a) && c8vVar.c == null) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public static final float L(float f2, float f3, float f4) {
        float f5 = f4 - f3;
        if (Math.abs(f5) <= 1.0E-6f) {
            return 0.0f;
        }
        return ixr.c((f2 - f3) / f5, 0.0f, 1.0f);
    }

    public static lc20 M(ckl cklVar, x9l x9lVar) {
        if (cklVar == null) {
            a(19);
            throw null;
        }
        if (x9lVar == null) {
            a(20);
            throw null;
        }
        Collection collectionL = x9lVar.l();
        if (collectionL.size() != 1) {
            return null;
        }
        for (lc20 lc20Var : ((zm4) collectionL.iterator().next()).x()) {
            if (lc20Var.getName().equals(cklVar)) {
                return lc20Var;
            }
        }
        return null;
    }

    public static final int N(m5f m5fVar) {
        if (m5fVar != null) {
            if (m5fVar instanceof j5f) {
                return 3;
            }
            if (m5fVar instanceof k5f) {
                return 3;
            }
            if (m5fVar instanceof l5f) {
                return 3;
            }
        }
        k530.a();
        return 0;
    }

    public static final wkk O(Camera camera) {
        double[] dArr = new double[16];
        camera.getCullingProjectionMatrix(dArr);
        ArrayList arrayList = new ArrayList(16);
        for (int i2 = 0; i2 < 16; i2++) {
            arrayList.add(Float.valueOf((float) dArr[i2]));
        }
        return x2j.o0(CollectionsKt.J0(arrayList));
    }

    public static String P(int i2, int[] iArr, int[] iArr2, String[] strArr) {
        StringBuilder sb = new StringBuilder("$");
        for (int i3 = 0; i3 < i2; i3++) {
            int i4 = iArr[i3];
            if (i4 == 1 || i4 == 2) {
                sb.append('[');
                sb.append(iArr2[i3]);
                sb.append(']');
            } else if (i4 == 3 || i4 == 4 || i4 == 5) {
                sb.append(CoreConstants.DOT);
                String str = strArr[i3];
                if (str != null) {
                    sb.append(str);
                }
            }
        }
        return sb.toString();
    }

    public static jbg Q(Bitmap bitmap, String str) {
        bitmap.getClass();
        skd skdVar = new skd(bitmap, str);
        Unit unit = Unit.a;
        return new jbg(skdVar);
    }

    public static synchronized boolean R(Context context) {
        Boolean bool;
        Context applicationContext = context.getApplicationContext();
        Context context2 = a;
        if (context2 != null && (bool = b) != null && context2 == applicationContext) {
            return bool.booleanValue();
        }
        b = null;
        Boolean boolValueOf = Boolean.valueOf(applicationContext.getPackageManager().isInstantApp());
        b = boolValueOf;
        a = applicationContext;
        return boolValueOf.booleanValue();
    }

    public static final boolean S() {
        return mz1.G0().f.G0();
    }

    public static final boolean T(ktb ktbVar) {
        ktbVar.getClass();
        return ktbVar.b.b.getValue() instanceof atb;
    }

    public static final boolean U(ktb ktbVar) {
        ktbVar.getClass();
        return ktbVar.b.b.getValue() instanceof btb;
    }

    public static int V(Object obj, iwu iwuVar, byte[] bArr, int i2, int i3, v42 v42Var) throws InvalidProtocolBufferException {
        int iE = i2 + 1;
        int i4 = bArr[i2];
        if (i4 < 0) {
            iE = E(i4, iE, v42Var, bArr);
            i4 = v42Var.c;
        }
        int i5 = iE;
        if (i4 < 0 || i4 > i3 - i5) {
            throw InvalidProtocolBufferException.d();
        }
        int i6 = i5 + i4;
        iwuVar.i(obj, bArr, i5, i6, v42Var);
        v42Var.e = obj;
        return i6;
    }

    public static LinkedHashSet Y(ckl cklVar, Collection collection, Collection collection2, x9l x9lVar, zta ztaVar, rqo rqoVar, boolean z) {
        if (collection == null) {
            a(13);
            throw null;
        }
        if (collection2 == null) {
            a(14);
            throw null;
        }
        if (x9lVar == null) {
            a(15);
            throw null;
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        rqoVar.h(cklVar, collection, collection2, x9lVar, new u69(ztaVar, linkedHashSet, z));
        return linkedHashSet;
    }

    public static LinkedHashSet Z(ckl cklVar, AbstractCollection abstractCollection, Collection collection, x9l x9lVar, zta ztaVar, rqo rqoVar) {
        if (collection == null) {
            a(2);
            throw null;
        }
        if (x9lVar != null) {
            return Y(cklVar, abstractCollection, collection, x9lVar, ztaVar, rqoVar, false);
        }
        a(3);
        throw null;
    }

    public static /* synthetic */ void a(int i2) {
        String str = i2 != 18 ? "Argument for @NotNull parameter '%s' of %s.%s must not be null" : "@NotNull method %s.%s must not return null";
        Object[] objArr = new Object[i2 != 18 ? 3 : 2];
        switch (i2) {
            case 1:
            case 7:
            case 13:
                objArr[0] = "membersFromSupertypes";
                break;
            case 2:
            case 8:
            case 14:
                objArr[0] = "membersFromCurrent";
                break;
            case 3:
            case 9:
            case 15:
                objArr[0] = "classDescriptor";
                break;
            case 4:
            case 10:
            case 16:
                objArr[0] = "errorReporter";
                break;
            case 5:
            case 11:
            case 17:
                objArr[0] = "overridingUtil";
                break;
            case 6:
            case 12:
            case 19:
            default:
                objArr[0] = "name";
                break;
            case 18:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/load/java/components/DescriptorResolverUtils";
                break;
            case 20:
                objArr[0] = "annotationClass";
                break;
        }
        if (i2 != 18) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/load/java/components/DescriptorResolverUtils";
        } else {
            objArr[1] = "resolveOverrides";
        }
        switch (i2) {
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
                objArr[2] = "resolveOverridesForStaticMembers";
                break;
            case 12:
            case 13:
            case 14:
            case 15:
            case 16:
            case 17:
                objArr[2] = "resolveOverrides";
                break;
            case 18:
                break;
            case 19:
            case 20:
                objArr[2] = "getAnnotationParameterByName";
                break;
            default:
                objArr[2] = "resolveOverridesForNonStaticMembers";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i2 == 18) {
            throw new IllegalStateException(str2);
        }
    }

    public static LinkedHashSet a0(ckl cklVar, Collection collection, AbstractCollection abstractCollection, x9l x9lVar, rqo rqoVar) {
        hct hctVar = hct.p;
        if (collection == null) {
            a(7);
            throw null;
        }
        if (x9lVar != null) {
            return Y(cklVar, collection, abstractCollection, x9lVar, hctVar, rqoVar, true);
        }
        a(9);
        throw null;
    }

    public static final void b(syc sycVar, Function0 function0, o7l o7lVar, rk5 rk5Var, int i2) {
        wce wceVar;
        cpy cpyVar = sycVar.a;
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(-1698968635);
        int i3 = i2 | (wceVar2.h(sycVar) ? 4 : 2) | (wceVar2.j(function0) ? 32 : 16) | (wceVar2.h(o7lVar) ? 256 : 128);
        if (wceVar2.t0(i3 & 1, (i3 & 147) != 146)) {
            o7l o7lVarE = phw.e(o7lVar, 1.0f);
            idu iduVarA = hdu.a(al6.h, jy9.m, wceVar2, 54);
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
            h7z.f(wceVar2, iduVarA, ik5.g);
            h7z.f(wceVar2, q2qVarP, ik5.f);
            h7z.b(wceVar2, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar2, ik5.k);
            h7z.f(wceVar2, o7lVarF, ik5.d);
            vlf vlfVar = vlf.u;
            zfx.b.getClass();
            vlfVar.I(cpyVar, ut3.H0(l7l.b, 0.0f, y29.D, 1), null, l29.d, uiy.Size200, 0, 0, null, null, null, wceVar2, 24576, 0, 996);
            egc.z.i(cpyVar.c(wceVar2, 0), sycVar.c, null, false, function0, null, wceVar2, (i3 << 9) & 57344, 44);
            wceVar = wceVar2;
            wceVar.w(true);
        } else {
            wceVar = wceVar2;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new b0d(sycVar, function0, o7lVar, i2, (byte) 0);
        }
    }

    public static final void c(vf1 vf1Var, o7l o7lVar, ioy ioyVar, boolean z, int i2, int i3, Function1 function1, d81 d81Var, rk5 rk5Var, int i4) {
        wce wceVar;
        ioy ioyVar2;
        boolean z2;
        int i5;
        int i6;
        Function1 function2;
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(-246609449);
        int i7 = i4 | (wceVar2.h(vf1Var) ? 4 : 2) | (wceVar2.h(o7lVar) ? 32 : 16) | 1797504 | (wceVar2.j(d81Var) ? 8388608 : 4194304);
        byte b2 = 1;
        if (wceVar2.t0(i7 & 1, (4793491 & i7) != 4793490)) {
            ioy ioyVar3 = ioy.d;
            Object objO0 = wceVar2.o0();
            pk5 pk5Var = qk5.a;
            if (objO0 == pk5Var) {
                objO0 = new xi4(b2);
                wceVar2.R0(objO0);
            }
            Function1 function3 = (Function1) objO0;
            Object objO1 = wceVar2.o0();
            if (objO1 == pk5Var) {
                objO1 = b.d(null, vlf.t);
                wceVar2.R0(objO1);
            }
            uhl uhlVar = (uhl) objO1;
            boolean z3 = (29360128 & i7) == 8388608;
            Object objO2 = wceVar2.o0();
            if (z3 || objO2 == pk5Var) {
                objO2 = new y03(uhlVar, d81Var, b2);
                wceVar2.R0(objO2);
            }
            o7l o7lVarD = o7lVar.d(owx.a(l7l.b, d81Var, (PointerInputEventHandler) objO2));
            Object objO3 = wceVar2.o0();
            if (objO3 == pk5Var) {
                objO3 = new ou(uhlVar, function3, (byte) 3);
                wceVar2.R0(objO3);
            }
            wceVar = wceVar2;
            bb20.a(vf1Var, o7lVarD, ioyVar3, (Function1) objO3, 1, true, Integer.MAX_VALUE, 0, null, wceVar, (i7 & 58254) | 1769472, 1920);
            function2 = function3;
            ioyVar2 = ioyVar3;
            i5 = 1;
            z2 = true;
            i6 = Integer.MAX_VALUE;
        } else {
            wceVar = wceVar2;
            wceVar.w0();
            ioyVar2 = ioyVar;
            z2 = z;
            i5 = i2;
            i6 = i3;
            function2 = function1;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ag(vf1Var, o7lVar, ioyVar2, z2, i5, i6, function2, d81Var, i4);
        }
    }

    public static int c0(int i2, byte[] bArr, int i3, int i4, v42 v42Var) throws InvalidProtocolBufferException {
        if ((i2 >>> 3) == 0) {
            throw new InvalidProtocolBufferException("Protocol message contained an invalid tag (zero).");
        }
        int i5 = i2 & 7;
        if (i5 == 0) {
            return H(bArr, i3, v42Var);
        }
        if (i5 == 1) {
            return i3 + 8;
        }
        if (i5 == 2) {
            return F(bArr, i3, v42Var) + v42Var.c;
        }
        if (i5 != 3) {
            if (i5 == 5) {
                return i3 + 4;
            }
            throw new InvalidProtocolBufferException("Protocol message contained an invalid tag (zero).");
        }
        int i6 = (i2 & (-8)) | 4;
        int i7 = 0;
        while (i3 < i4) {
            i3 = F(bArr, i3, v42Var);
            i7 = v42Var.c;
            if (i7 == i6) {
                break;
            }
            i3 = c0(i7, bArr, i3, i4, v42Var);
        }
        if (i3 > i4 || i7 != i6) {
            throw InvalidProtocolBufferException.c();
        }
        return i3;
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
    public static final void d(ip5 ip5Var, Function1 function1, o7l o7lVar, rk5 rk5Var, int i2) {
        Object p1Var;
        hqw hqwVar;
        int i3;
        ip5 ip5Var2 = ip5Var;
        function1.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1094184466);
        int i4 = i2 | (wceVar.h(ip5Var2) ? 4 : 2) | (wceVar.j(function1) ? 32 : 16) | (wceVar.h(o7lVar) ? 256 : 128);
        if (wceVar.t0(i4 & 1, (i4 & 147) != 146)) {
            mok mokVarC = rj3.c(jy9.c, false);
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
            e3o e3oVar = e3o.i;
            tfg tfgVar = ip5Var2.b;
            hai haiVar = opo.a;
            tfg tfgVarG = isg.G(new gbi());
            mx8 mx8Var = zfx.a;
            tfg tfgVarG2 = isg.G(new kbi(vz4.c(ry8.d.d(wceVar), 0.75f), tfgVarG));
            tfg tfgVarG3 = isg.G(new apy(""));
            l7l l7lVar = l7l.b;
            e3oVar.B(tfgVar, haiVar, phw.d(l7lVar, 1.0f), tfgVarG2, null, null, null, null, tfgVarG3, null, null, null, wceVar, 384, 3824);
            wceVar = wceVar;
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (objO0 == pk5Var) {
                objO0 = new fbi(false);
                wceVar.R0(objO0);
            }
            fbi fbiVar = (fbi) objO0;
            Object objO1 = wceVar.o0();
            if (objO1 == pk5Var) {
                Integer num = ip5Var2.f;
                objO1 = b.b(num != null ? num.intValue() : -1);
                wceVar.R0(objO1);
            }
            hqw hqwVar2 = (hqw) objO1;
            tfg tfgVar2 = ip5Var2.a;
            boolean zH = ((i4 & 14) == 4) | wceVar.h(fbiVar);
            Object objO2 = wceVar.o0();
            boolean z = false;
            Continuation continuation = null;
            if (zH || objO2 == pk5Var) {
                hqwVar = hqwVar2;
                i3 = i4;
                p1Var = new p1((Object) fbiVar, (Object) ip5Var2, (Object) hqwVar, continuation, (byte) 25);
                ip5Var2 = ip5Var2;
                wceVar.R0(p1Var);
            } else {
                hqwVar = hqwVar2;
                i3 = i4;
                p1Var = objO2;
            }
            isg.m(fbiVar, tfgVar2, (Function2) p1Var, wceVar);
            boolean zH2 = wceVar.h(fbiVar);
            if ((i3 & SyslogConstants.LOG_ALERT) == 32) {
                z = true;
            }
            boolean z2 = zH2 | z;
            Object objO3 = wceVar.o0();
            if (z2 || objO3 == pk5Var) {
                p1 p1Var2 = new p1((Object) fbiVar, (Object) function1, (Object) hqwVar, continuation, (byte) 26);
                fbiVar = fbiVar;
                wceVar.R0(p1Var2);
                objO3 = p1Var2;
            }
            isg.k(wceVar, fbiVar, (Function2) objO3);
            ss4.m.C(opo.b, phw.d(l7lVar, 1.0f), fbiVar, null, szr.K(-1505695461, wceVar, new uu1(ip5Var2, (byte) 10)), wceVar, 24624, 8);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new me((Object) ip5Var2, (Object) function1, (Object) o7lVar, i2, (byte) 22);
        }
    }

    public static final b5c d0(ArrayList arrayList) {
        a5c a5cVar = new a5c();
        a5cVar.o();
        a5cVar.n();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Pair pair = (Pair) it.next();
            double dDoubleValue = ((Number) pair.b).doubleValue();
            double dDoubleValue2 = ((Number) pair.c).doubleValue();
            a5cVar.f(dDoubleValue);
            a5cVar.f(dDoubleValue2);
        }
        Unit unit = Unit.a;
        return a5cVar.c();
    }

    public static final void e(int i2, rk5 rk5Var, o7l o7lVar, Function0 function0) {
        function0.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1200960489);
        int i3 = i2 | (wceVar.j(function0) ? 4 : 2) | (wceVar.h(o7lVar) ? 32 : 16);
        if (wceVar.t0(i3 & 1, (i3 & 19) != 18)) {
            o7l o7lVarE = phw.e(o7lVar, 1.0f);
            mx8 mx8Var = zfx.a;
            o7l o7lVarF0 = ut3.F0(yg8.n(o7lVarE, py8.d.d(wceVar), bb20.k), y29.E);
            mok mokVarC = rj3.c(jy9.c, false);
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
            h7z.f(wceVar, mokVarC, ik5.g);
            h7z.f(wceVar, q2qVarP, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF, ik5.d);
            vlf vlfVar = vlf.j;
            ka3 ka3Var = jy9.f;
            fk3 fk3Var = fk3.a;
            l7l l7lVar = l7l.b;
            o7l o7lVarA = fk3Var.a(l7lVar, ka3Var);
            zfx.a.getClass();
            mx8 mx8Var2 = mx8.a;
            vlfVar.x(bx8.D, "Close", "Close", o7lVarA, false, a8g.SMALL, d9g.b, null, function0, wceVar, ((i3 << 24) & 234881024) | 1769904, SyslogConstants.LOG_LOCAL2);
            vlf.u.y(new bpy(R.string.menu_crop_activity), fk3Var.a(l7lVar, jy9.g), null, null, riy.Size200, null, null, 0, 0, null, wceVar, 24576, 0, 1004);
            wceVar = wceVar;
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ut(function0, o7lVar, i2, (byte) 7);
        }
    }

    public static final void e0() {
        throw new UnsupportedOperationException();
    }

    public static final void f(o7l o7lVar, rk5 rk5Var, int i2) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1663828481);
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            mx8 mx8Var = zfx.a;
            o7l o7lVarN = yg8.n(o7lVar, ry8.d.d(wceVar), bb20.k);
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
            h7z.f(wceVar, mokVarC, ik5.g);
            h7z.f(wceVar, q2qVarP, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF, ik5.d);
            ofj ofjVar = ofj.p;
            zfx.a.getClass();
            mx8 mx8Var2 = mx8.a;
            ofjVar.o(ex8.n, null, fk3.a.a(l7l.b, jy9.g), null, null, wceVar, 48, 24);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new mg(o7lVar, i2, (byte) 25);
        }
    }

    public static final ubd f0(Camera camera, sbd sbdVar, float f2) {
        vbd vbdVar = new vbd(new ubd((sbdVar.a * 2.0f) - 1.0f, (sbdVar.b * 2.0f) - 1.0f, (f2 * 2.0f) - 1.0f), 1.0f);
        wkk wkkVarO = O(camera);
        float[] fArr = new float[16];
        camera.getViewMatrix(fArr);
        vbd vbdVarA = l3j.I(wkkVarO.b(x2j.o0(fArr))).a(vbdVar);
        float f3 = vbdVarA.d;
        if (Math.abs(f3 - 0.0f) < Math.max(Math.ulp(f3), Math.ulp(0.0f)) * 2.0f) {
            return new ubd(0.0f, 0.0f, 0.0f);
        }
        float f4 = vbdVarA.a;
        float f5 = vbdVarA.b;
        float f6 = vbdVarA.c;
        float f7 = vbdVarA.d;
        return new ubd(f4 / f7, f5 / f7, f6 / f7);
    }

    public static final void g(final e1i e1iVar, final float f2, final int i2, final n0d n0dVar, final h0d h0dVar, final o7l o7lVar, rk5 rk5Var, final int i3) {
        wce wceVar;
        e1iVar.getClass();
        n0dVar.getClass();
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(1692424167);
        int i4 = (i3 & 6) == 0 ? (wceVar2.h(e1iVar) ? 4 : 2) | i3 : i3;
        if ((i3 & 48) == 0) {
            i4 |= wceVar2.e(f2) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            i4 |= wceVar2.f(i2) ? 256 : 128;
        }
        if ((i3 & 3072) == 0) {
            i4 |= wceVar2.h(n0dVar) ? 2048 : 1024;
        }
        if ((i3 & 24576) == 0) {
            i4 |= wceVar2.h(h0dVar) ? 16384 : 8192;
        }
        if ((196608 & i3) == 0) {
            i4 |= wceVar2.h(o7lVar) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
        }
        if (wceVar2.t0(i4 & 1, (74899 & i4) != 74898)) {
            Object objO0 = wceVar2.o0();
            pk5 pk5Var = qk5.a;
            if (objO0 == pk5Var) {
                List filters = n0dVar.getFilters();
                ArrayList<o0d> arrayList = new ArrayList();
                for (Object obj : filters) {
                    if (obj instanceof o0d) {
                        arrayList.add(obj);
                    }
                }
                ArrayList arrayList2 = new ArrayList(jz4.q(10, arrayList));
                for (o0d o0dVar : arrayList) {
                    arrayList2.add(new Pair(Integer.valueOf(o0dVar.a.a.hashCode()), Boolean.valueOf(o0dVar.d)));
                }
                sqw sqwVar = new sqw();
                sqwVar.putAll(sjk.l(arrayList2));
                wceVar2.R0(sqwVar);
                objO0 = sqwVar;
            }
            sqw sqwVar2 = (sqw) objO0;
            o7l o7lVarY = o41.Y(phw.e(o7lVar, 1.0f));
            zfx.b.getClass();
            float f3 = y29.H;
            cso csoVarN = ut3.N(0.0f, f2 + f3, 0.0f, cn1.b0(wceVar2, i2) + f3, 5);
            boolean z = ((i4 & 7168) == 2048) | ((57344 & i4) == 16384);
            Object objO1 = wceVar2.o0();
            if (z || objO1 == pk5Var) {
                objO1 = new gd8(n0dVar, h0dVar, sqwVar2, HttpConstants.CR);
                wceVar2.R0(objO1);
            }
            wceVar = wceVar2;
            p45.d(o7lVarY, e1iVar, csoVarN, null, null, null, false, null, (Function1) objO1, wceVar, (i4 << 3) & SyslogConstants.LOG_ALERT, 504);
        } else {
            wceVar = wceVar2;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new Function2() { // from class: c0d
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    ((Integer) obj3).getClass();
                    psg.g(e1iVar, f2, i2, n0dVar, h0dVar, o7lVar, (rk5) obj2, p45.i0(i3 | 1));
                    return Unit.a;
                }
            };
        }
    }

    public static final void h(apy apyVar, o7l o7lVar, rk5 rk5Var, int i2) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-741589924);
        int i3 = (wceVar.h(apyVar) ? 4 : 2) | i2 | (wceVar.h(o7lVar) ? 32 : 16);
        if (wceVar.t0(i3 & 1, (i3 & 19) != 18)) {
            vlf vlfVar = vlf.u;
            mx8 mx8Var = zfx.a;
            vlfVar.y(apyVar, o7lVar, null, l29.d, riy.Size300, null, null, 0, 0, null, wceVar, (i3 & 14) | 24576 | (i3 & SyslogConstants.LOG_ALERT), 0, 996);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ydc(apyVar, o7lVar, i2, (byte) 4);
        }
    }

    public static final void i(final n2f n2fVar, final o7l o7lVar, rk5 rk5Var, final int i2) {
        final byte b2;
        int i3;
        ufx ufxVar;
        n2fVar.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-794648263);
        int i4 = (wceVar.f(n2fVar.ordinal()) ? 4 : 2) | i2 | (wceVar.h(o7lVar) ? 32 : 16);
        final byte b3 = 0;
        if (wceVar.t0(i4 & 1, (i4 & 19) != 18)) {
            int i5 = g7e.a[n2fVar.ordinal()];
            if (i5 == 1) {
                i3 = R.string.record_control_waiting_for_gps_label;
            } else if (i5 == 2) {
                i3 = R.string.record_control_low_gps_label;
            } else {
                if (i5 != 3) {
                    f6s f6sVarE = wceVar.E();
                    if (f6sVarE != null) {
                        f6sVarE.d = new Function2(n2fVar, o7lVar, i2, b3) { // from class: f7e
                            public final /* synthetic */ byte b;
                            public final /* synthetic */ n2f c;
                            public final /* synthetic */ o7l d;

                            {
                                this.b = b3;
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                byte b4 = this.b;
                                rk5 rk5Var2 = (rk5) obj;
                                ((Integer) obj2).getClass();
                                switch (b4) {
                                    case 0:
                                        psg.i(this.c, this.d, rk5Var2, p45.i0(1));
                                        break;
                                    default:
                                        psg.i(this.c, this.d, rk5Var2, p45.i0(1));
                                        break;
                                }
                                return Unit.a;
                            }
                        };
                        return;
                    }
                    return;
                }
                i3 = R.string.record_control_no_gps_label;
            }
            n2f n2fVar2 = n2f.NO_POINTS;
            if (n2fVar == n2fVar2) {
                mx8 mx8Var = zfx.a;
                ufxVar = e19.d;
            } else {
                mx8 mx8Var2 = zfx.a;
                ufxVar = z09.d;
            }
            o7l o7lVarG0 = ut3.G0(yg8.n(phw.e(o7lVar, 1.0f), (n2fVar == n2fVar2 ? gy8.d : by8.d).a(wceVar, 0).a, pwt.a(50)), 16.0f, 8.0f);
            idu iduVarA = hdu.a(al6.h, jy9.m, wceVar, 54);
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
            h7z.f(wceVar, iduVarA, ik5.g);
            h7z.f(wceVar, q2qVarP, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF, ik5.d);
            ufx ufxVar2 = ufxVar;
            vlf.u.I(new bpy(i3), null, null, ufxVar2, uiy.Size100, 0, 0, null, null, null, wceVar, 24576, 0, 998);
            if (n2fVar == n2f.LOW_ACCURACY) {
                wceVar.F0(778388784);
                ofj.p.o(new w8g(R.drawable.ic_info_lg), "GPS low accuracy icon", null, null, ufxVar2, wceVar, 48, 12);
                wceVar.w(false);
            } else {
                wceVar.F0(778580333);
                wceVar.w(false);
            }
            b2 = 1;
            wceVar.w(true);
        } else {
            b2 = 1;
            wceVar.w0();
        }
        f6s f6sVarE2 = wceVar.E();
        if (f6sVarE2 != null) {
            f6sVarE2.d = new Function2(n2fVar, o7lVar, i2, b2) { // from class: f7e
                public final /* synthetic */ byte b;
                public final /* synthetic */ n2f c;
                public final /* synthetic */ o7l d;

                {
                    this.b = b2;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    byte b4 = this.b;
                    rk5 rk5Var2 = (rk5) obj;
                    ((Integer) obj2).getClass();
                    switch (b4) {
                        case 0:
                            psg.i(this.c, this.d, rk5Var2, p45.i0(1));
                            break;
                        default:
                            psg.i(this.c, this.d, rk5Var2, p45.i0(1));
                            break;
                    }
                    return Unit.a;
                }
            };
        }
    }

    public static final void j(h4k h4kVar, n5f n5fVar, a2k a2kVar, u1o u1oVar, Function1 function1, f6f f6fVar, o7l o7lVar, Function2 function2, Function0 function0, rk5 rk5Var, int i2) {
        wce wceVar;
        int i3;
        pk5 pk5Var;
        l7l l7lVar;
        uhl uhlVar;
        o7l o7lVar2;
        boolean z;
        uhl uhlVar2;
        int i4;
        pk5 pk5Var2;
        int i5;
        wce wceVar2;
        o7l o7lVar3;
        boolean z2;
        yfg yfgVar;
        ka3 ka3Var = jy9.j;
        h4kVar.getClass();
        a2kVar.getClass();
        u1oVar.getClass();
        f6fVar.getClass();
        wce wceVar3 = (wce) rk5Var;
        wceVar3.H0(-883465139);
        byte b2 = 16;
        int i6 = i2 | (wceVar3.j(h4kVar) ? 4 : 2) | (wceVar3.h(n5fVar) ? 32 : 16) | (wceVar3.h(a2kVar) ? 256 : 128) | (wceVar3.j(u1oVar) ? 2048 : 1024) | (wceVar3.j(function1) ? 16384 : 8192) | (wceVar3.h(f6fVar) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM) | (wceVar3.h(o7lVar) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288) | (wceVar3.j(function2) ? 8388608 : 4194304) | (wceVar3.j(function0) ? 67108864 : 33554432);
        if (wceVar3.t0(i6 & 1, (38347923 & i6) != 38347922)) {
            boolean z3 = (234881024 & i6) == 67108864;
            Object objO0 = wceVar3.o0();
            pk5 pk5Var3 = qk5.a;
            if (z3 || objO0 == pk5Var3) {
                objO0 = new qk(function0, b2);
                wceVar3.R0(objO0);
            }
            l7l l7lVar2 = l7l.b;
            o7l o7lVarZ = ln1.Z(l7lVar2, (Function1) objO0);
            Object objO1 = wceVar3.o0();
            if (objO1 == pk5Var3) {
                objO1 = b.d(Boolean.FALSE, vlf.t);
                wceVar3.R0(objO1);
            }
            uhl uhlVar3 = (uhl) objO1;
            int i7 = i6 & 896;
            boolean z4 = i7 == 256;
            Object objO2 = wceVar3.o0();
            if (z4 || objO2 == pk5Var3) {
                objO2 = new q5f(a2kVar);
                wceVar3.R0(objO2);
            }
            q5f q5fVar = (q5f) objO2;
            boolean z5 = i7 == 256;
            Object objO3 = wceVar3.o0();
            if (z5 || objO3 == pk5Var3) {
                i3 = i7;
                pk5Var = pk5Var3;
                l7lVar = l7lVar2;
                uhlVar = uhlVar3;
                o7lVar2 = o7lVarZ;
                z = false;
                objO3 = new q2e(0, a2kVar, a2k.class, "onRetryConnectionClicked", "onRetryConnectionClicked()V", 0, (byte) 8);
                wceVar3.R0(objO3);
            } else {
                l7lVar = l7lVar2;
                uhlVar = uhlVar3;
                o7lVar2 = o7lVarZ;
                i3 = i7;
                pk5Var = pk5Var3;
                z = false;
            }
            Function0 function3 = (Function0) ((dfh) objO3);
            List list = n5fVar != null ? n5fVar.b : null;
            if (list == null) {
                list = y9a.b;
            }
            o7l o7lVarE = phw.e(o7lVar, 1.0f);
            mok mokVarC = rj3.c(jy9.c, z);
            int iHashCode = Long.hashCode(wceVar3.T);
            q2q q2qVarP = wceVar3.p();
            o7l o7lVarF = e78.F(wceVar3, o7lVarE);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            wceVar3.J0();
            if (wceVar3.S) {
                wceVar3.o(vuhVar);
            } else {
                wceVar3.U0();
            }
            h7z.f(wceVar3, mokVarC, ik5.g);
            h7z.f(wceVar3, q2qVarP, ik5.f);
            h7z.b(wceVar3, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar3, ik5.k);
            h7z.f(wceVar3, o7lVarF, ik5.d);
            Object objZ0 = CollectionsKt.z0(list);
            l5f l5fVar = objZ0 instanceof l5f ? (l5f) objZ0 : null;
            if (l5fVar != null) {
                wceVar3.F0(-2131816961);
                tfg tfgVar = l5fVar.a;
                int iA = rjk.a(jz4.q(10, tfgVar));
                if (iA < 16) {
                    iA = 16;
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap(iA);
                for (p5f p5fVar : tfgVar.b) {
                    linkedHashMap.put(p5fVar.a, p5fVar.b);
                }
                yfg yfgVar2 = new yfg(linkedHashMap);
                int i8 = i3;
                i5 = 256;
                boolean z6 = i8 != 256 ? z : true;
                Object objO4 = wceVar3.o0();
                pk5 pk5Var4 = pk5Var;
                if (z6 || objO4 == pk5Var4) {
                    yfgVar = yfgVar2;
                    pk5Var2 = pk5Var4;
                    i4 = i8;
                    rud rudVar = new rud(1, a2kVar, a2k.class, "onEndContentClick", "onEndContentClick(Lcom/alltrails/infra/ui/compose/map/layer/menu/component/layermenuitem/EndContentType;)V", 0, (byte) 19);
                    wceVar3.R0(rudVar);
                    objO4 = rudVar;
                } else {
                    yfgVar = yfgVar2;
                    i4 = i8;
                    pk5Var2 = pk5Var4;
                }
                dfh dfhVar = (dfh) objO4;
                e1i e1iVar = f6fVar.b;
                zfx.b.getClass();
                o7l o7lVarT = e78.T(ut3.H0(l7lVar, y29.G, 0.0f, 2), "MapLayerMenu.LayerMenuCheckboxGroup");
                Function1 function4 = (Function1) dfhVar;
                Object objO5 = wceVar3.o0();
                if (objO5 == pk5Var2) {
                    uhlVar2 = uhlVar;
                    objO5 = new ki7(uhlVar2, (byte) 21);
                    wceVar3.R0(objO5);
                } else {
                    uhlVar2 = uhlVar;
                }
                uf30.p(384, wceVar3, yfgVar, e1iVar, o7lVarT, (Function0) objO5, function4);
                wceVar3.w(false);
                wceVar2 = wceVar3;
            } else {
                uhlVar2 = uhlVar;
                i4 = i3;
                pk5Var2 = pk5Var;
                i5 = 256;
                wceVar3.F0(-2131320558);
                l(list, q5fVar, f6fVar, function2, wceVar3, ((i6 >> 9) & 896) | ((i6 >> 12) & 7168));
                wceVar2 = wceVar3;
                wceVar2.w(false);
            }
            boolean zBooleanValue = ((Boolean) uhlVar2.getValue()).booleanValue();
            fk3 fk3Var = fk3.a;
            if (zBooleanValue) {
                wceVar2.F0(-2131159699);
                Object objO6 = wceVar2.o0();
                if (objO6 == pk5Var2) {
                    objO6 = new ki7(uhlVar2, (byte) 22);
                    wceVar2.R0(objO6);
                }
                o7lVar3 = o7lVar2;
                e9j.a(6, wceVar2, fk3Var.a(o7lVar3, ka3Var), (Function0) objO6);
                z2 = false;
                wceVar2.w(false);
            } else {
                o7lVar3 = o7lVar2;
                z2 = false;
                wceVar2.F0(-2130973265);
                wceVar2.w(false);
            }
            boolean z7 = (h4kVar.e || u1oVar.c) ? true : z2;
            i1r i1rVar = h4kVar.g;
            o7l o7lVarA = fk3Var.a(o7lVar3, ka3Var);
            boolean z8 = i4 != i5 ? z2 : true;
            Object objO7 = wceVar2.o0();
            if (z8 || objO7 == pk5Var2) {
                q2e q2eVar = new q2e(0, a2kVar, a2k.class, "onHideOfflineToast", "onHideOfflineToast()V", 0, (byte) 7);
                wceVar2.R0(q2eVar);
                objO7 = q2eVar;
            }
            dfh dfhVar2 = (dfh) objO7;
            if (!u1oVar.b) {
                function3 = null;
            }
            wce wceVar4 = wceVar2;
            tsi.h(z7, (Function0) dfhVar2, o7lVarA, false, i1rVar, function3, null, function1, wceVar4, (i6 << 9) & 29360128, 72);
            wceVar = wceVar4;
            wceVar.w(true);
        } else {
            wceVar = wceVar3;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new rq(h4kVar, n5fVar, a2kVar, u1oVar, function1, f6fVar, o7lVar, function2, function0, i2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:61:0x01c4 A[EDGE_INSN: B:61:0x01c4->B:62:0x01cd BREAK  A[LOOP:1: B:48:0x0157->B:71:?]] */
    public static final void k(h4k h4kVar, tfg tfgVar, n5f n5fVar, Function1 function1, Function1 function2, o7l o7lVar, rk5 rk5Var, int i2) {
        wce wceVar;
        o7l o7lVar2;
        l7l l7lVar;
        boolean z;
        List list = tfgVar.b;
        h4kVar.getClass();
        function1.getClass();
        function2.getClass();
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(-1405907112);
        int i3 = i2 | (wceVar2.j(h4kVar) ? 4 : 2) | (wceVar2.h(tfgVar) ? 32 : 16) | (wceVar2.h(n5fVar) ? 256 : 128) | (wceVar2.j(function1) ? 2048 : 1024) | (wceVar2.j(function2) ? 16384 : 8192) | 196608;
        if (wceVar2.t0(i3 & 1, (i3 & 74899) != 74898)) {
            l7l l7lVar2 = l7l.b;
            o7l o7lVarE = phw.e(l7lVar2, 1.0f);
            x05 x05VarA = v05.a(al6.d, jy9.o, wceVar2, 0);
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
            h7z.f(wceVar2, x05VarA, ik5.g);
            h7z.f(wceVar2, q2qVarP, ik5.f);
            h7z.b(wceVar2, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar2, ik5.k);
            h7z.f(wceVar2, o7lVarF, ik5.d);
            if (list.size() > 1) {
                wceVar2.F0(-1203067359);
                owt owtVar = qdv.a;
                elv elvVar = elv.q;
                zfx.b.getClass();
                o7l o7lVarE2 = phw.e(ut3.H0(l7lVar2, y29.I, 0.0f, 2), 1.0f);
                ArrayList arrayList = new ArrayList(jz4.q(10, tfgVar));
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(new mbv(((n5f) it.next()).a));
                }
                tfg tfgVarC0 = isg.c0(arrayList);
                int iIndexOf = list.indexOf(n5fVar);
                if (iIndexOf < 0) {
                    iIndexOf = 0;
                }
                wceVar = wceVar2;
                int i4 = iIndexOf;
                l7lVar = l7lVar2;
                z = false;
                elvVar.N(tfgVarC0, i4, function1, o7lVarE2, false, false, false, null, wceVar, (i3 >> 3) & 896, 240);
                wceVar.w(false);
            } else {
                l7lVar = l7lVar2;
                wceVar = wceVar2;
                z = false;
                wceVar.F0(-1202689376);
                wceVar.w(false);
            }
            if (n5fVar == null) {
                wceVar.F0(-1202116992);
                wceVar.w(z);
                break;
            }
            List list2 = n5fVar.b.b;
            if (!list2.isEmpty()) {
                Iterator it2 = list2.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        wceVar.F0(-1202116992);
                        wceVar.w(z);
                        break;
                    }
                    if (((m5f) it2.next()) instanceof j5f) {
                        wceVar.F0(-1202583077);
                        s2l s2lVar = s2l.f;
                        e60 e60Var = h4kVar.h;
                        String str = e60Var != null ? e60Var.a.b : null;
                        List list3 = h4kVar.j;
                        ArrayList arrayList2 = new ArrayList(jz4.q(10, list3));
                        Iterator it3 = list3.iterator();
                        while (it3.hasNext()) {
                            arrayList2.add(((l22) it3.next()).a.b);
                        }
                        zfx.b.getClass();
                        float f2 = y29.G;
                        s2lVar.b(str, arrayList2, function2, ut3.J0(l7lVar, f2, y29.D, f2, 0.0f, 8), wceVar, ((i3 >> 6) & 896) | 24576);
                        wceVar.w(z);
                        break;
                    }
                }
            } else {
                wceVar.F0(-1202116992);
                wceVar.w(z);
                break;
            }
            zfx.b.getClass();
            e78.d(wceVar, ut3.J0(l7lVar, 0.0f, y29.D, 0.0f, 0.0f, 13));
            wceVar.w(true);
            o7lVar2 = l7lVar;
        } else {
            wceVar = wceVar2;
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new fm(h4kVar, tfgVar, n5fVar, function1, function2, o7lVar2, i2, (byte) 9);
        }
    }

    public static final void l(List list, q5f q5fVar, f6f f6fVar, Function2 function2, rk5 rk5Var, int i2) {
        wce wceVar;
        Integer num = 3;
        q5fVar.getClass();
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(-1131010756);
        int i3 = (i2 & 6) == 0 ? ((i2 & 8) == 0 ? wceVar2.h(list) : wceVar2.j(list) ? 4 : 2) | i2 : i2;
        if ((i2 & 48) == 0) {
            i3 |= wceVar2.h(q5fVar) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= wceVar2.h(f6fVar) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= wceVar2.j(function2) ? 2048 : 1024;
        }
        if (wceVar2.t0(i3 & 1, (i3 & 1171) != 1170)) {
            wceVar2.y0();
            if ((i2 & 1) != 0 && !wceVar2.R()) {
                wceVar2.w0();
            }
            wceVar2.x();
            List list2 = list;
            ArrayList arrayList = new ArrayList();
            for (Object obj : list2) {
                if (obj instanceof j5f) {
                    arrayList.add(obj);
                }
            }
            j5f j5fVar = (j5f) CollectionsKt.firstOrNull(arrayList);
            Boolean bool = (Boolean) f6fVar.c.getValue();
            boolean zBooleanValue = bool != null ? bool.booleanValue() : j5fVar != null && j5fVar.d;
            Iterator it = list2.iterator();
            if (it.hasNext()) {
                N((m5f) it.next());
                while (it.hasNext()) {
                    N((m5f) it.next());
                    num.compareTo(num);
                }
            } else {
                num = null;
            }
            int iIntValue = num != null ? num.intValue() : 3;
            Object objO0 = wceVar2.o0();
            pk5 pk5Var = qk5.a;
            if (objO0 == pk5Var) {
                objO0 = isg.y(h.b, wceVar2);
                wceVar2.R0(objO0);
            }
            to6 to6Var = (to6) objO0;
            boolean zH = wceVar2.h(to6Var);
            Object objO1 = wceVar2.o0();
            if (zH || objO1 == pk5Var) {
                objO1 = new b53(to6Var);
                wceVar2.R0(objO1);
            }
            b53 b53Var = (b53) objO1;
            b5f b5fVar = new b5f(iIntValue);
            ywh ywhVar = f6fVar.a;
            o7l o7lVarT = e78.T(l7l.b, "GridMenu.Grid");
            zfx.b.getClass();
            float f2 = y29.E;
            byte b2 = 25;
            j42 j42Var = new j42(f2, true, new b31(b2));
            j42 j42Var2 = new j42(f2, true, new b31(b2));
            float f3 = y29.G;
            cso csoVarN = ut3.N(f3, 0.0f, f3, f3, 2);
            boolean zI = ((i3 & 14) == 4 || ((i3 & 8) != 0 && wceVar2.j(list))) | wceVar2.i(zBooleanValue) | wceVar2.h(b53Var) | ((((i3 & 896) ^ 384) > 256 && wceVar2.h(f6fVar)) || (i3 & 384) == 256) | ((i3 & SyslogConstants.LOG_ALERT) == 32) | ((i3 & 7168) == 2048);
            Object objO2 = wceVar2.o0();
            if (zI || objO2 == pk5Var) {
                hn6 hn6Var = new hn6((byte) 2, list, b53Var, q5fVar, function2, f6fVar, zBooleanValue);
                wceVar2.R0(hn6Var);
                objO2 = hn6Var;
            }
            wceVar = wceVar2;
            cm60.o(b5fVar, o7lVarT, ywhVar, csoVarN, j42Var2, j42Var, null, false, null, (Function1) objO2, wceVar, 48, 0, 912);
        } else {
            wceVar = wceVar2;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ee((Object) list, (Object) q5fVar, (Object) f6fVar, (Object) function2, i2, (byte) 24);
        }
    }

    public static final void m(xje xjeVar, String str, vmf vmfVar, duh duhVar, rk5 rk5Var, int i2) {
        vmf vmfVar2 = vmfVar;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-178232770);
        int i3 = (i2 & 6) == 0 ? (wceVar.h(xjeVar) ? 4 : 2) | i2 : i2;
        if ((i2 & 48) == 0) {
            i3 |= wceVar.h(str) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= wceVar.j(vmfVar2) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= wceVar.h(duhVar) ? 2048 : 1024;
        }
        if (wceVar.t0(i3 & 1, (i3 & 1171) != 1170)) {
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (objO0 == pk5Var) {
                wceVar.R0(str);
                objO0 = str;
            }
            String str2 = (String) objO0;
            Object objD = d6e.d(986585308, -492369756, wceVar);
            if (objD == pk5Var) {
                objD = new ybi();
                wceVar.R0(objD);
            }
            wceVar.w(false);
            ybi ybiVar = (ybi) objD;
            umf umfVar = vmfVar2.a;
            ((nqw) ybiVar.r).setValue(new s05(uq50.d(umfVar.a, umfVar.b, umfVar.c)));
            List<wmf> list = vmfVar2.e;
            ArrayList arrayList = new ArrayList(jz4.q(10, list));
            for (wmf wmfVar : list) {
                ArrayList arrayList2 = arrayList;
                arrayList2.add(new Pair(Double.valueOf(wmfVar.a), Double.valueOf(vmfVar2.b * wmfVar.b)));
                arrayList = arrayList2;
            }
            ((nqw) ybiVar.X).setValue(new rl9((Value) d0(arrayList)));
            List<wmf> list2 = vmfVar2.f;
            ArrayList arrayList3 = new ArrayList(jz4.q(10, list2));
            for (wmf wmfVar2 : list2) {
                arrayList3.add(new Pair(Double.valueOf(wmfVar2.a), Double.valueOf(wmfVar2.b * vmfVar2.c)));
            }
            ((nqw) ybiVar.k).setValue(new rl9((Value) d0(arrayList3)));
            List<wmf> list3 = vmfVar2.g;
            ArrayList arrayList4 = new ArrayList(jz4.q(10, list3));
            for (wmf wmfVar3 : list3) {
                arrayList4.add(new Pair(Double.valueOf(wmfVar3.a), Double.valueOf(Math.min(1.0d, vmfVar2.d * wmfVar3.b))));
                vmfVar2 = vmfVar;
            }
            ((nqw) ybiVar.L).setValue(new rl9((Value) d0(arrayList4)));
            ybiVar.c(wbi.c);
            ybiVar.b(t9i.c);
            duhVar.getClass();
            gf30 gf30Var = duhVar.a;
            if (gf30Var != null) {
                ((nqw) ybiVar.a0).setValue(new ujj((long) gf30Var.a));
            }
            Unit unit = Unit.a;
            yqk.l(xjeVar, str2, ybiVar, wceVar, 56);
            wceVar.w(false);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ee((Object) xjeVar, (Object) str, (Object) vmfVar, (Object) duhVar, i2, (byte) 27);
        }
    }

    public static final void n(tfg tfgVar, boolean z, duh duhVar, rk5 rk5Var, int i2) {
        duh duhVar2;
        tfgVar.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1936646935);
        int i3 = (wceVar.h(tfgVar) ? 4 : 2) | i2 | (wceVar.i(z) ? 32 : 16) | 384;
        if (wceVar.t0(i3 & 1, (i3 & 147) != 146)) {
            duh duhVar3 = new duh(null, 3);
            xmf xmfVar = z ? xmf.d : xmf.c;
            ArrayList arrayList = new ArrayList();
            Iterator it = tfgVar.b.iterator();
            while (it.hasNext()) {
                tfg tfgVar2 = ((y2u) it.next()).b;
                ArrayList arrayList2 = new ArrayList();
                Iterator it2 = tfgVar2.b.iterator();
                while (it2.hasNext()) {
                    LineString lineStringR = u2j.R((cuq) it2.next());
                    Feature featureP = lineStringR != null ? s7j.P(lineStringR) : null;
                    if (featureP != null) {
                        arrayList2.add(featureP);
                    }
                }
                oz4.w(arrayList, arrayList2);
            }
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (objO0 == pk5Var) {
                objO0 = jg3.f(d6e.t("COMPOSE_SOURCE_ID_geojson", '_'), wceVar);
            }
            String str = (String) objO0;
            boolean zH = wceVar.h(null);
            Object objO1 = wceVar.o0();
            Object obj = objO1;
            if (zH || objO1 == pk5Var) {
                xje xjeVar = new xje(str);
                ((nqw) xjeVar.q).setValue(new rl9(0.4d));
                ((nqw) xjeVar.p).setValue(new ujj(272L));
                Unit unit = Unit.a;
                wceVar.R0(xjeVar);
                obj = xjeVar;
            }
            xje xjeVar2 = (xje) obj;
            xjeVar2.j(new lje(new hfj(arrayList)));
            m(xjeVar2, ish.Glow.getId(), xmfVar.a, duhVar3, wceVar, 3072);
            m(xjeVar2, ish.Core.getId(), xmfVar.b, duhVar3, wceVar, 3072);
            duhVar2 = duhVar3;
        } else {
            wceVar.w0();
            duhVar2 = duhVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new dy((Object) tfgVar, z, (Object) duhVar2, i2, (byte) 14);
        }
    }

    public static final void o(final h13 h13Var, final tnh tnhVar, final o7l o7lVar, rk5 rk5Var, final int i2) {
        f6s f6sVarE;
        Function2 function2;
        yiy yiyVar;
        h13Var.getClass();
        tnhVar.getClass();
        o7lVar.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1143878530);
        int i3 = i2 | (wceVar.h(h13Var) ? 4 : 2) | (wceVar.h(tnhVar) ? 32 : 16) | (wceVar.h(o7lVar) ? 256 : 128);
        if (wceVar.t0(i3 & 1, (i3 & 147) != 146)) {
            cpy cpyVar = h13Var.b;
            if (cpyVar == null) {
                f6sVarE = wceVar.E();
                if (f6sVarE == null) {
                    return;
                }
                final byte b2 = 0;
                function2 = new Function2(h13Var, tnhVar, o7lVar, i2, b2) { // from class: qnh
                    public final /* synthetic */ byte b;
                    public final /* synthetic */ h13 c;
                    public final /* synthetic */ tnh d;
                    public final /* synthetic */ o7l e;

                    {
                        this.b = b2;
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        byte b3 = this.b;
                        rk5 rk5Var2 = (rk5) obj;
                        ((Integer) obj2).getClass();
                        switch (b3) {
                            case 0:
                                psg.o(this.c, this.d, this.e, rk5Var2, p45.i0(1));
                                break;
                            default:
                                psg.o(this.c, this.d, this.e, rk5Var2, p45.i0(1));
                                break;
                        }
                        return Unit.a;
                    }
                };
            } else {
                vlf vlfVar = vlf.u;
                boolean z = h13Var.c;
                if (z) {
                    yiyVar = tnhVar.b;
                } else {
                    if (z) {
                        k530.a();
                        return;
                    }
                    yiyVar = tnhVar.a;
                }
                vlfVar.t(cpyVar, yiyVar, o7lVar, false, null, null, null, null, null, null, 0, 0, null, 0, wceVar, i3 & 896, 0, 32760);
            }
            f6sVarE.d = function2;
        }
        wceVar.w0();
        f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            final byte b3 = 1;
            function2 = new Function2(h13Var, tnhVar, o7lVar, i2, b3) { // from class: qnh
                public final /* synthetic */ byte b;
                public final /* synthetic */ h13 c;
                public final /* synthetic */ tnh d;
                public final /* synthetic */ o7l e;

                {
                    this.b = b3;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    byte b4 = this.b;
                    rk5 rk5Var2 = (rk5) obj;
                    ((Integer) obj2).getClass();
                    switch (b4) {
                        case 0:
                            psg.o(this.c, this.d, this.e, rk5Var2, p45.i0(1));
                            break;
                        default:
                            psg.o(this.c, this.d, this.e, rk5Var2, p45.i0(1));
                            break;
                    }
                    return Unit.a;
                }
            };
            f6sVarE.d = function2;
        }
    }

    public static final x71 p() {
        return new x71(new PathMeasure());
    }

    public static final void q(syc sycVar, Function0 function0, o7l o7lVar, rk5 rk5Var, int i2) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1998209828);
        int i3 = i2 | (wceVar.h(sycVar) ? 4 : 2) | (wceVar.j(function0) ? 32 : 16) | (wceVar.h(o7lVar) ? 256 : 128);
        if (wceVar.t0(i3 & 1, (i3 & 147) != 146)) {
            fb20.n.w(sycVar.c, function0, phw.e(o7lVar, 1.0f), false, al6.h, null, false, szr.K(-917837260, wceVar, new r07((Object) sycVar, (byte) 23)), wceVar, (i3 & SyslogConstants.LOG_ALERT) | 12607488, SyslogConstants.LOG_AUDIT);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new b0d(sycVar, function0, o7lVar, i2, (byte) 1);
        }
    }

    public static final vr9 w(hct hctVar, xxg xxgVar) {
        int i2;
        xxgVar.getClass();
        if (hctVar.z(29) && (i2 = Build.VERSION.SDK_INT) != 31 && i2 != 32) {
            return new lm6(xxgVar);
        }
        if (hctVar.z(23)) {
            return new n030(new ox50((byte) 5));
        }
        return null;
    }

    public static int x(byte[] bArr, int i2, v42 v42Var) throws InvalidProtocolBufferException {
        int iF = F(bArr, i2, v42Var);
        int i3 = v42Var.c;
        if (i3 < 0) {
            throw InvalidProtocolBufferException.b();
        }
        if (i3 > bArr.length - iF) {
            throw InvalidProtocolBufferException.d();
        }
        if (i3 == 0) {
            v42Var.e = wr3.d;
            return iF;
        }
        v42Var.e = wr3.k(bArr, iF, i3);
        return iF + i3;
    }

    public static int y(int i2, byte[] bArr) {
        return ((bArr[i2 + 3] & 255) << 24) | (bArr[i2] & 255) | ((bArr[i2 + 1] & 255) << 8) | ((bArr[i2 + 2] & 255) << 16);
    }

    public static long z(int i2, byte[] bArr) {
        return ((((long) bArr[i2 + 7]) & 255) << 56) | (((long) bArr[i2]) & 255) | ((((long) bArr[i2 + 1]) & 255) << 8) | ((((long) bArr[i2 + 2]) & 255) << 16) | ((((long) bArr[i2 + 3]) & 255) << 24) | ((((long) bArr[i2 + 4]) & 255) << 32) | ((((long) bArr[i2 + 5]) & 255) << 40) | ((((long) bArr[i2 + 6]) & 255) << 48);
    }

    public void W(p5 p5Var, p5 p5Var2) {
        p5Var.b = p5Var2;
    }

    public void X(p5 p5Var, Thread thread) {
        p5Var.a = thread;
    }

    public Object b0() {
        return Unit.a;
    }

    public abstract boolean s(Object obj);

    public boolean t(q5 q5Var, l5 l5Var, l5 l5Var2) {
        synchronized (q5Var) {
            try {
                if (q5Var.c != l5Var) {
                    return false;
                }
                q5Var.c = l5Var2;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public boolean u(q5 q5Var, Object obj, Object obj2) {
        synchronized (q5Var) {
            try {
                if (q5Var.b != obj) {
                    return false;
                }
                q5Var.b = obj2;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public boolean v(q5 q5Var, p5 p5Var, p5 p5Var2) {
        synchronized (q5Var) {
            try {
                if (q5Var.d != p5Var) {
                    return false;
                }
                q5Var.d = p5Var2;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void r(Object obj) {
    }
}
