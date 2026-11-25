package defpackage;

import android.app.AppOpsManager;
import android.content.Context;
import android.content.Intent;
import android.os.Binder;
import android.os.Build;
import android.os.Process;
import android.util.Base64;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import ch.qos.logback.core.net.SyslogConstants;
import com.alltrails.alltrails.R;
import com.alltrails.alltrails.ui.memories.ShareMemoriesActivity;
import com.alltrails.alltrails.ui.user.contentlist.UserContentListActivity;
import com.google.android.gms.internal.ads.zzaz;
import com.mapbox.maps.LayerPosition;
import io.ktor.sse.ServerSentEventKt;
import io.netty.handler.codec.http.HttpConstants;
import io.opentelemetry.api.trace.StatusCode;
import java.lang.annotation.Annotation;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.StandardCharsets;
import java.time.Instant;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.text.c;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public abstract class b3j {
    public static final /* synthetic */ int a = 0;

    public static Intent A(Context context, u8h u8hVar, qzi qziVar) {
        context.getClass();
        u8hVar.getClass();
        qziVar.getClass();
        Intent intent = new Intent(context, (Class<?>) UserContentListActivity.class);
        nn1.C(intent, u8hVar, new jul(new qs10(qziVar)));
        return intent;
    }

    public static long B() {
        return l7z.a;
    }

    public static long C(byte b, byte b2) {
        int i;
        int i2;
        int i3 = b & 255;
        int i4 = b & 3;
        if (i4 != 0) {
            i = 2;
            if (i4 != 1 && i4 != 2) {
                i = b2 & 63;
            }
        } else {
            i = 1;
        }
        int i5 = i3 >> 3;
        int i6 = i5 & 3;
        if (i5 >= 16) {
            i2 = 2500 << i6;
        } else if (i5 >= 12) {
            i2 = 10000 << (i5 & 1);
        } else {
            i2 = i6 == 3 ? 60000 : 10000 << i6;
        }
        return ((long) i) * ((long) i2);
    }

    public static float D(float f, float f2, float f3) {
        return u.a(f2, f, f3, f);
    }

    public static Intent E(Context context, long j, Long l, jyk jykVar) {
        context.getClass();
        jykVar.getClass();
        Intent intent = new Intent(context, (Class<?>) ShareMemoriesActivity.class);
        intent.putExtra("ShareMemoriesActivity.MapRemoteIdKey", j);
        intent.putExtra("ShareMemoriesActivity.MapUserIdKey", l);
        intent.putExtra("ShareMemoriesActivity.EntryPointKey", jykVar.ordinal());
        return intent;
    }

    public static long F(int i, int i2, int i3, int i4) {
        return (((long) (i2 & 32767)) << 15) | ((long) (i & 32767)) | (((long) (i3 & 32767)) << 30) | (((long) (i4 & 32767)) << 45) | Long.MIN_VALUE;
    }

    public static final gju G(rk5 rk5Var) {
        fju fjuVarO = e78.O(rk5Var);
        wce wceVar = (wce) rk5Var;
        boolean zH = wceVar.h(fjuVarO);
        Object objO0 = wceVar.o0();
        if (zH || objO0 == qk5.a) {
            objO0 = new gju(new kiu(fjuVarO, (byte) 1), new gh5(true, -1320822745, new x4u(fjuVarO, (byte) 2)));
            wceVar.R0(objO0);
        }
        return (gju) objO0;
    }

    public static final double H(double d, int i) {
        int i2 = 1;
        for (int i3 = 0; i3 < i; i3++) {
            i2 *= 10;
        }
        double d2 = i2;
        int iA = gmk.a(d * d2);
        return (((double) (iA % i2)) / d2) + ((double) (iA / i2));
    }

    public static final long[] I(int i) {
        return new long[i];
    }

    public static final z67 J(b40 b40Var) {
        List listP;
        ArrayList arrayList;
        List listJ;
        String name;
        String name2 = b40Var.getName();
        String str = "";
        String str2 = name2 == null ? "" : name2;
        String description = b40Var.getDescription();
        String str3 = description == null ? "" : description;
        xwt xwtVar = (xwt) CollectionsKt.firstOrNull(b40Var.getRoutes());
        if (xwtVar != null) {
            listP = O(xwtVar);
        } else {
            abz abzVar = (abz) CollectionsKt.firstOrNull(b40Var.getTracks());
            listP = abzVar != null ? P(abzVar) : y9a.b;
        }
        List list = listP;
        List<xwt> routes = b40Var.getRoutes();
        if (routes.isEmpty()) {
            routes = null;
        }
        int i = 0;
        if (routes != null) {
            List<xwt> list2 = routes;
            arrayList = new ArrayList(jz4.q(10, list2));
            for (Object obj : list2) {
                int i2 = i + 1;
                if (i < 0) {
                    iz4.p();
                    throw null;
                }
                xwt xwtVar2 = (xwt) obj;
                long remoteId = xwtVar2.getRemoteId();
                String name3 = xwtVar2.getName();
                String str4 = (name3 == null || StringsKt.T(name3)) ? null : name3;
                String description2 = xwtVar2.getDescription();
                String str5 = description2 == null ? "" : description2;
                ArrayList arrayListO = O(xwtVar2);
                vbv vbvVar = wbv.Companion;
                v9i lineDisplayProperty = xwtVar2.getLineDisplayProperty();
                String color = lineDisplayProperty != null ? lineDisplayProperty.getColor() : null;
                vbvVar.getClass();
                wbv wbvVarC = vbv.c(color);
                if (wbvVarC == null) {
                    wbvVarC = vbv.a(i, null);
                }
                arrayList.add(new r0u(remoteId, str4, str5, arrayListO, wbvVarC, xwtVar2.isLinkedToNextSegment(), xwtVar2.isDescriptionAiGenerated(), 288));
                i = i2;
            }
        } else {
            List<abz> tracks = b40Var.getTracks();
            arrayList = new ArrayList(jz4.q(10, tracks));
            for (Object obj2 : tracks) {
                int i3 = i + 1;
                if (i < 0) {
                    iz4.p();
                    throw null;
                }
                abz abzVar2 = (abz) obj2;
                long remoteId2 = abzVar2.getRemoteId();
                String name4 = abzVar2.getName();
                String str6 = (name4 == null || StringsKt.T(name4)) ? null : name4;
                String description3 = abzVar2.getDescription();
                arrayList.add(new r0u(remoteId2, str6, description3 == null ? "" : description3, P(abzVar2), vbv.b(wbv.Companion, i), false, false, 480));
                i = i3;
            }
        }
        ArrayList arrayList2 = arrayList;
        tz tzVar = uz.Companion;
        ggz activity = b40Var.getActivity();
        String uid = activity != null ? activity.getUid() : null;
        tzVar.getClass();
        uz uzVarA = tz.a(uid);
        if (uzVarA == null) {
            uzVarA = uz.Hiking;
        }
        ggz activity2 = b40Var.getActivity();
        if (activity2 != null && (name = activity2.getName()) != null) {
            str = name;
        }
        y67 y67Var = new y67(uzVarA, str);
        ej3 bounds = b40Var.getBounds();
        if (bounds == null || (listJ = iz4.j(new vie(bounds.getTopLeftLatitude(), bounds.getTopLeftLongitude(), (n3l) null), new vie(bounds.getBottomRightLatitude(), bounds.getBottomRightLongitude(), (n3l) null))) == null) {
            listJ = y9a.b;
        }
        return new z67(str2, str3, list, y67Var, listJ, a5i.f(b40Var), arrayList2, 128);
    }

    public static final cuq K(vtq vtqVar) {
        String indexedElevationData = vtqVar.getIndexedElevationData();
        if (indexedElevationData != null) {
            if (StringsKt.T(indexedElevationData)) {
                indexedElevationData = null;
            }
            if (indexedElevationData != null) {
                List listJ = iz4.j(fg9.REFERENCE_INDEX, fg9.ELEVATION);
                Double dValueOf = Double.valueOf(100000.0d);
                cuq cuqVarD = l3j.D(indexedElevationData, new guq(listJ, iz4.j(dValueOf, dValueOf)));
                if (cuqVarD.a.length == 0) {
                    return null;
                }
                return cuqVarD;
            }
        }
        return null;
    }

    public static final ArrayList L(List list) {
        int length;
        list.getClass();
        List<cci> list2 = list;
        ArrayList arrayList = new ArrayList(jz4.q(10, list2));
        for (cci cciVar : list2) {
            bci bciVar = new bci();
            String strM = vzd.m(cciVar.a);
            cuq cuqVar = cciVar.c;
            String strM2 = null;
            if (cuqVar != null && (length = cciVar.a.a.length) != 0) {
                double[][] dArr = cuqVar.a;
                if (dArr.length != 0) {
                    int iA = cuqVar.b.a(fg9.ELEVATION);
                    int i = 1;
                    int length2 = dArr.length - 1;
                    double[][] dArr2 = new double[length][];
                    int i2 = 0;
                    while (i2 < length) {
                        double d = dArr[length2 == 0 ? 0 : length == i ? length2 : ixr.d(gmk.a((((double) i2) / ((double) (length - 1))) * ((double) length2)), 0, length2)][iA];
                        double[] dArr3 = new double[2];
                        dArr3[0] = i2;
                        dArr3[i] = d;
                        dArr2[i2] = dArr3;
                        i2++;
                        i = i;
                        dArr2 = dArr2;
                    }
                    List listJ = iz4.j(fg9.REFERENCE_INDEX, fg9.ELEVATION);
                    Double dValueOf = Double.valueOf(100000.0d);
                    strM2 = vzd.m(new cuq(dArr2, new guq(listJ, iz4.j(dValueOf, dValueOf))));
                }
            }
            bciVar.setPolyline(new vtq(null, strM, strM2, null, 9, null));
            bciVar.setIsFreeDrawSegment(cciVar.b);
            arrayList.add(bciVar);
        }
        return arrayList;
    }

    public static final nt2 M(k92 k92Var) {
        k92Var.getClass();
        if (k92Var.equals(d9x.b)) {
            nt2 nt2Var = nt2.d;
            nt2Var.getClass();
            return nt2Var;
        }
        if (k92Var.equals(c9x.b)) {
            nt2 nt2Var2 = nt2.c;
            nt2Var2.getClass();
            return nt2Var2;
        }
        if (!(k92Var instanceof b9x)) {
            k530.a();
            return null;
        }
        nt2 nt2VarA = e9x.a(StatusCode.ERROR, k92Var.a);
        nt2VarA.getClass();
        return nt2VarA;
    }

    public static final ArrayList N(List list, List list2) {
        list.getClass();
        list2.getClass();
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (!((r0u) obj).f) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(jz4.q(10, arrayList));
        int i = 0;
        for (Object obj2 : arrayList) {
            int i2 = i + 1;
            if (i < 0) {
                iz4.p();
                throw null;
            }
            r0u r0uVar = (r0u) obj2;
            xwt xwtVar = (xwt) CollectionsKt.W(i, list2);
            if (xwtVar == null) {
                xwtVar = new xwt();
            }
            xwtVar.setRemoteId(r0uVar.a);
            xwtVar.setSequenceNum(i);
            xwtVar.setName(r0uVar.b);
            String str = r0uVar.c;
            if (str == null) {
                str = "";
            }
            xwtVar.setDescription(str);
            xwtVar.setLineSegments(L(r0uVar.d));
            v9i v9iVar = new v9i();
            v9iVar.setColor(r0uVar.e.getLineColorHex());
            xwtVar.setLineDisplayProperty(v9iVar);
            xwtVar.setLinkedToNextSegment(r0uVar.g);
            xwtVar.setDescriptionAiGenerated(r0uVar.h);
            arrayList2.add(xwtVar);
            i = i2;
        }
        return arrayList2;
    }

    public static final ArrayList O(xwt xwtVar) {
        cuq polylineData;
        List<bci> lineSegments = xwtVar.getLineSegments();
        lineSegments.getClass();
        ArrayList arrayList = new ArrayList();
        for (bci bciVar : lineSegments) {
            vtq polyline = bciVar.getPolyline();
            cci cciVar = null;
            cciVar = null;
            if (polyline != null && (polylineData = polyline.toPolylineData()) != null) {
                boolean isFreeDrawSegment = bciVar.getIsFreeDrawSegment();
                vtq polyline2 = bciVar.getPolyline();
                cciVar = new cci(polylineData, isFreeDrawSegment, polyline2 != null ? K(polyline2) : null);
            }
            if (cciVar != null) {
                arrayList.add(cciVar);
            }
        }
        return arrayList;
    }

    public static final ArrayList P(abz abzVar) {
        cuq polylineData;
        List<lci> lineTimedSegments = abzVar.getLineTimedSegments();
        lineTimedSegments.getClass();
        ArrayList arrayList = new ArrayList();
        for (lci lciVar : lineTimedSegments) {
            vtq polyline = lciVar.getPolyline();
            cci cciVar = null;
            cciVar = null;
            if (polyline != null && (polylineData = polyline.toPolylineData()) != null) {
                vtq polyline2 = lciVar.getPolyline();
                cciVar = new cci(polylineData, false, polyline2 != null ? K(polyline2) : null);
            }
            if (cciVar != null) {
                arrayList.add(cciVar);
            }
        }
        return arrayList;
    }

    public static void Q(bm3 bm3Var, byte[] bArr) {
        long j;
        bm3Var.getClass();
        bArr.getClass();
        int length = bArr.length;
        int i = 0;
        do {
            byte[] bArr2 = bm3Var.f;
            int i2 = bm3Var.g;
            int i3 = bm3Var.h;
            if (bArr2 != null) {
                while (i2 < i3) {
                    int i4 = i % length;
                    bArr2[i2] = (byte) (bArr2[i2] ^ bArr[i4]);
                    i2++;
                    i = i4 + 1;
                }
            }
            long j2 = bm3Var.e;
            fm3 fm3Var = bm3Var.b;
            fm3Var.getClass();
            if (j2 == fm3Var.c) {
                k530.f("no more bytes");
                return;
            }
            j = bm3Var.e;
        } while (bm3Var.b(j == -1 ? 0L : j + ((long) (bm3Var.h - bm3Var.g))) != -1);
    }

    public static final String R(double d, int i) {
        int iPow = (int) Math.pow(10.0d, i);
        int iFloor = (int) Math.floor(Math.abs(d));
        int iA = gmk.a((Math.abs(d) - ((double) iFloor)) * ((double) iPow));
        if (iA == iPow) {
            iFloor++;
            iA = 0;
        }
        String strJ = sdx.J(i, String.valueOf(iA));
        if (strJ.length() < i) {
            strJ = d6e.m(c.p(i - strJ.length(), "0"), strJ);
        }
        return coi.g((d >= 0.0d || (iFloor == 0 && iA == 0)) ? "" : "-", iFloor, ".", strJ);
    }

    public static final long[] S(long[] jArr, int i, long j) {
        int length = jArr.length;
        long[] jArr2 = new long[length + 1];
        t52.g(jArr, jArr2, 0, 0, i);
        t52.g(jArr, jArr2, i + 1, i, length);
        jArr2[i] = j;
        return jArr2;
    }

    public static final long[] T(int i, long[] jArr) {
        int length = jArr.length;
        int i2 = length - 1;
        if (i2 == 0) {
            return null;
        }
        long[] jArr2 = new long[i2];
        if (i > 0) {
            t52.g(jArr, jArr2, 0, 0, i);
        }
        if (i < i2) {
            t52.g(jArr, jArr2, i, i + 1, length);
        }
        return jArr2;
    }

    public static f440 U(List list) {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < list.size(); i++) {
            String str = (String) list.get(i);
            int i2 = vi50.a;
            String[] strArrSplit = str.split("=", 2);
            if (strArrSplit.length != 2) {
                uwm.T("VorbisUtil", "Failed to parse Vorbis comment: ".concat(str));
            } else if (strArrSplit[0].equals("METADATA_BLOCK_PICTURE")) {
                try {
                    arrayList.add(hu30.b(new rd50(Base64.decode(strArrSplit[1], 0))));
                } catch (RuntimeException e) {
                    uwm.U("VorbisUtil", "Failed to parse vorbis picture", e);
                }
            } else {
                arrayList.add(new kv30(strArrSplit[0], strArrSplit[1]));
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new f440(arrayList);
    }

    public static vo30 V(rd50 rd50Var, boolean z, boolean z2) throws zzaz {
        if (z) {
            W(3, rd50Var, false);
        }
        rd50Var.b((int) rd50Var.z(), StandardCharsets.UTF_8);
        long jZ = rd50Var.z();
        String[] strArr = new String[(int) jZ];
        for (int i = 0; i < jZ; i++) {
            strArr[i] = rd50Var.b((int) rd50Var.z(), StandardCharsets.UTF_8);
        }
        byte b = 1;
        if (z2 && (rd50Var.t() & 1) == 0) {
            throw zzaz.a(null, "framing bit expected to be set");
        }
        return new vo30(strArr, b);
    }

    public static boolean W(int i, rd50 rd50Var, boolean z) throws zzaz {
        if (rd50Var.n() < 7) {
            if (z) {
                return false;
            }
            throw zzaz.a(null, "too short header: " + rd50Var.n());
        }
        if (rd50Var.t() != i) {
            if (z) {
                return false;
            }
            throw zzaz.a(null, "expected header type ".concat(String.valueOf(Integer.toHexString(i))));
        }
        if (rd50Var.t() == 118 && rd50Var.t() == 111 && rd50Var.t() == 114 && rd50Var.t() == 98 && rd50Var.t() == 105 && rd50Var.t() == 115) {
            return true;
        }
        if (z) {
            return false;
        }
        throw zzaz.a(null, "expected characters 'vorbis'");
    }

    public static final void a(qux quxVar, o7l o7lVar, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1070466816);
        int i2 = (wceVar.h(quxVar) ? 4 : 2) | i;
        if (wceVar.t0(i2 & 1, (i2 & 19) != 18)) {
            idu iduVarA = hdu.a(al6.b, jy9.l, wceVar, 0);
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
            h7z.f(wceVar, iduVarA, ik5.g);
            h7z.f(wceVar, q2qVarP, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF, ik5.d);
            vlf vlfVar = vlf.u;
            cpy cpyVar = quxVar.c.b;
            uiy uiyVar = uiy.Size100;
            mx8 mx8Var = zfx.a;
            o29 o29Var = o29.d;
            vlfVar.I(cpyVar, null, null, o29Var, uiyVar, 0, 0, null, null, null, wceVar, 24576, 0, 998);
            vlfVar.I(new bpy(R.string.surface_type_percentage_distance_slash_separator), ut3.H0(l7l.b, 1.0f, 0.0f, 2), null, c29.d, uiyVar, 0, 0, null, null, null, wceVar, 24624, 0, 996);
            vlfVar.I(quxVar.d, null, null, o29Var, uiyVar, 0, 0, null, null, null, wceVar, 24576, 0, 998);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new e4w(quxVar, o7lVar, i, (byte) 18);
        }
    }

    public static final void b(rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-707403993);
        if (wceVar.t0(i & 1, i != 0)) {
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
            h7z.f(wceVar, mokVarC, ik5.g);
            h7z.f(wceVar, q2qVarP, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF, ik5.d);
            hct hctVar = hct.k;
            o7l o7lVarA = fk3.a.a(l7lVar, jy9.g);
            mx8 mx8Var = zfx.a;
            hctVar.g(0, 0, wceVar, o7lVarA, l29.d);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new hpg(i, (byte) 26);
        }
    }

    public static final void c(pal palVar, Function0 function0, Function1 function1, Function0 function2, o7l o7lVar, rk5 rk5Var, int i) {
        function0.getClass();
        function1.getClass();
        function2.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1355139092);
        int i2 = i | (wceVar.h(palVar) ? 4 : 2) | (wceVar.j(function0) ? 32 : 16) | (wceVar.j(function1) ? 256 : 128) | (wceVar.j(function2) ? 2048 : 1024) | (wceVar.h(o7lVar) ? 16384 : 8192);
        if (wceVar.t0(i2 & 1, (i2 & 9363) != 9362)) {
            zfx.b.getClass();
            owt owtVarB = pwt.b(y29.m);
            o7l o7lVarV = phw.v(phw.e(yg8.n(hzg.i(o7lVar, owtVarB), ry8.d.d(wceVar), owtVarB), 1.0f), 3);
            boolean z = (i2 & 7168) == 2048;
            Object objO0 = wceVar.o0();
            if (z || objO0 == qk5.a) {
                objO0 = new k6k(function2, (byte) 5);
                wceVar.R0(objO0);
            }
            Function0 function3 = (Function0) objO0;
            o7lVarV.getClass();
            function3.getClass();
            o7l o7lVarV2 = a930.v(e78.p(o7lVarV, new sbe(palVar, function3, (byte) 6)), null, function0, 3);
            float f = y29.E;
            o7l o7lVarF0 = ut3.F0(o7lVarV2, f);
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
            x05 x05VarA = v05.a(al6.d, jy9.o, wceVar, 0);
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
            h7z.f(wceVar, x05VarA, wa1Var);
            h7z.f(wceVar, q2qVarP2, wa1Var2);
            u.A(iHashCode2, wceVar, wa1Var3, wceVar, qa0Var);
            h7z.f(wceVar, o7lVarF2, wa1Var4);
            o7l o7lVarU0 = ut3.u0(l7lVar, czg.Min);
            idu iduVarA = hdu.a(al6.b, jy9.m, wceVar, 48);
            int iHashCode3 = Long.hashCode(wceVar.T);
            q2q q2qVarP3 = wceVar.p();
            o7l o7lVarF3 = e78.F(wceVar, o7lVarU0);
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
            vlf vlfVar = vlf.u;
            bpy bpyVar = new bpy(R.string.monthly_streaks_title);
            riy riyVar = riy.Size100;
            vlfVar.t(bpyVar, riyVar, null, false, null, null, null, null, null, null, 0, 0, null, 0, wceVar, 48, 0, 32764);
            float f2 = y29.C;
            e78.d(wceVar, phw.r(l7lVar, f2));
            d(null, wceVar, 0);
            e78.d(wceVar, phw.r(l7lVar, f2));
            ofj ofjVar = ofj.p;
            zfx.a.getClass();
            mx8 mx8Var = mx8.a;
            ofjVar.o(cx8.r, null, null, m8g.ExtraSmall, xz8.d, wceVar, 3120, 4);
            e78.d(wceVar, phw.r(l7lVar, y29.A));
            vlfVar.t(dpy.f(String.valueOf(palVar.b)), riyVar, null, false, null, null, null, null, null, null, 0, 0, null, 0, wceVar, 48, 0, 32764);
            wceVar.w(true);
            e78.d(wceVar, phw.n(l7lVar, f));
            c5q.g(phw.e(l7lVar, 1.0f), al6.h, null, null, 7, 1, szr.K(-528310835, wceVar, new sbe(palVar, function1, (byte) 21)), wceVar, 1794102, 12);
            wceVar = wceVar;
            wceVar.w(true);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new bli(palVar, function0, function1, function2, o7lVar, i, (byte) 4);
        }
    }

    public static final void d(o7l o7lVar, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(131948562);
        int i2 = i | 6;
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            o7lVar = l7l.b;
            o7l o7lVarC = phw.c(o7lVar, 1.0f);
            zfx.b.getClass();
            y29 y29Var = y29.a;
            rj3.a(yg8.n(phw.r(o7lVarC, 1.0f), hz8.d.d(wceVar), bb20.k), wceVar, 0);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new zrd(o7lVar, i, (byte) 27);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void e(uad uadVar, Function0 function0, o7l o7lVar, rgm rgmVar, gh5 gh5Var, gh5 gh5Var2, gh5 gh5Var3, rk5 rk5Var, int i) {
        gh5 gh5Var4;
        o7l o7lVar2;
        rgm rgmVar2;
        rgm rgmVar3;
        int i2;
        o7l o7lVar3;
        uadVar.getClass();
        function0.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(32382623);
        int i3 = i | (wceVar.j(uadVar) ? 4 : 2) | (wceVar.j(function0) ? 32 : 16) | 920348032;
        byte b = 0;
        if (wceVar.t0(i3 & 1, (306783379 & i3) != 306783378)) {
            wceVar.y0();
            if ((i & 1) == 0 || wceVar.R()) {
                l7l l7lVar = l7l.b;
                rgmVar3 = rgm.a;
                i2 = i3 & (-7169);
                o7lVar3 = l7lVar;
            } else {
                wceVar.w0();
                rgmVar3 = rgmVar;
                i2 = i3 & (-7169);
                o7lVar3 = o7lVar;
            }
            wceVar.x();
            uhl uhlVarU = hvo.u(uadVar.c.a, wceVar, 0);
            rgm rgmVar4 = rgmVar3;
            uhl uhlVarT = hvo.t(uadVar.h.g, "", null, null, null, wceVar, 48, 14);
            l8i l8iVar = (l8i) wceVar.n(AndroidCompositionLocals_androidKt.getLocalLifecycleOwner());
            mek mekVar = (mek) uhlVarU.getValue();
            String str = (String) uhlVarT.getValue();
            jhk jhkVar = uadVar.n;
            cik cikVar = uadVar.p;
            LayerPosition layerPosition = jxj.c;
            gh5Var4 = gh5Var2;
            ixj ixjVar = new ixj(new jxj(gh5Var4, szr.K(1578906181, wceVar, new ux(gh5Var3, rgmVar4))), b);
            boolean z = ((((i2 & 14) == 4 || wceVar.j(uadVar)) ? (char) 1 : (char) 0) | (wceVar.j(l8iVar) ? 1 : 0) ? 1 : 0) | ((i2 & SyslogConstants.LOG_ALERT) == 32 ? (byte) 1 : (byte) 0);
            Object objO0 = wceVar.o0();
            if (z != 0 || objO0 == qk5.a) {
                objO0 = new ijd(uadVar, l8iVar, function0, (byte) 16);
                wceVar.R0(objO0);
            }
            o7l o7lVar4 = o7lVar3;
            isi.n(mekVar, str, jhkVar, (Function0) objO0, o7lVar4, cikVar, gh5Var, ixjVar, wceVar, 12783622);
            wceVar = wceVar;
            o7lVar2 = o7lVar4;
            rgmVar2 = rgmVar4;
        } else {
            gh5Var4 = gh5Var2;
            wceVar.w0();
            o7lVar2 = o7lVar;
            rgmVar2 = rgmVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new yf((Object) uadVar, (Object) function0, o7lVar2, (Object) rgmVar2, (Object) gh5Var, (Object) gh5Var4, (Object) gh5Var3, i, (byte) 9);
        }
    }

    public static final void f(y8p y8pVar, p7p p7pVar, ahz ahzVar, dol dolVar, rk5 rk5Var, int i) {
        y8pVar.getClass();
        p7pVar.getClass();
        ahzVar.getClass();
        dolVar.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-662207466);
        int i2 = (wceVar.h(y8pVar) ? 4 : 2) | i | (wceVar.h(p7pVar) ? 32 : 16) | (wceVar.h(ahzVar) ? 256 : 128) | (wceVar.j(dolVar) ? 2048 : 1024);
        if (wceVar.t0(i2 & 1, (i2 & 1171) != 1170)) {
            wv7.k(szr.K(-2032234693, wceVar, new d8p(dolVar, y8pVar, p7pVar, ahzVar)), wceVar, 6);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new d8p(y8pVar, p7pVar, ahzVar, dolVar, i);
        }
    }

    /* JADX WARN: Code duplicated, block: B:36:0x0106  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v20, types: [boolean] */
    /* JADX WARN: Type inference failed for: r0v22, types: [boolean] */
    /* JADX WARN: Type inference failed for: r0v25, types: [boolean] */
    /* JADX WARN: Type inference failed for: r0v27 */
    /* JADX WARN: Type inference failed for: r0v29 */
    /* JADX WARN: Type inference failed for: r11v10 */
    /* JADX WARN: Type inference failed for: r11v11 */
    /* JADX WARN: Type inference failed for: r11v12 */
    /* JADX WARN: Type inference failed for: r11v2, types: [wce] */
    /* JADX WARN: Type inference failed for: r11v3, types: [rk5, wce] */
    /* JADX WARN: Type inference failed for: r11v5, types: [wce] */
    /* JADX WARN: Type inference failed for: r11v6, types: [rk5, wce] */
    /* JADX WARN: Type inference failed for: r11v7 */
    /* JADX WARN: Type inference failed for: r11v8 */
    /* JADX WARN: Type inference failed for: r11v9 */
    /* JADX WARN: Type inference failed for: r14v0 */
    /* JADX WARN: Type inference failed for: r14v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r14v3 */
    /* JADX WARN: Type inference failed for: r16v0 */
    /* JADX WARN: Type inference failed for: r1v18, types: [ey8, tfx] */
    /* JADX WARN: Type inference failed for: r1v21, types: [l09, tfx] */
    /* JADX WARN: Type inference failed for: r22v0, types: [rk5] */
    /* JADX WARN: Type inference failed for: r2v2, types: [boolean] */
    /* JADX WARN: Type inference failed for: r6v13, types: [l09, tfx] */
    /* JADX WARN: Type inference failed for: r6v4, types: [ey8, tfx] */
    /* JADX WARN: Type inference failed for: r8v11, types: [tfx, z09] */
    /* JADX WARN: Type inference failed for: r8v2, types: [c29, tfx] */
    /* JADX WARN: Type inference failed for: r8v7, types: [rk5] */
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
    public static final void g(int i, int i2, rk5 rk5Var, o7l o7lVar, List list) {
        ?? r11;
        long jE;
        long jE2;
        Object obj;
        l7l l7lVar;
        int i3;
        ?? r12;
        ?? r0;
        long jE3;
        list.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-41683726);
        int i4 = i2 | (wceVar.h(list) ? 32 : 16) | (wceVar.f(i) ? 256 : 128);
        ?? r14 = 0;
        boolean z = false;
        int i5 = 1;
        if (wceVar.t0(i4 & 1, (i4 & 147) != 146)) {
            idu iduVarA = hdu.a(new j42(16.0f, true, new e42(jy9.p, z ? 1 : 0)), jy9.m, wceVar, 54);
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
            h7z.f(wceVar, iduVarA, ik5.g);
            h7z.f(wceVar, q2qVarP, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF, ik5.d);
            wceVar.F0(-910296230);
            Iterator it = list.iterator();
            int i6 = 0;
            ?? r13 = wceVar;
            while (it.hasNext()) {
                Object next = it.next();
                int i7 = i6 + 1;
                if (i6 < 0) {
                    iz4.p();
                    throw null;
                }
                air airVar = (air) next;
                if (i6 <= i) {
                    r13.F0(1267018057);
                    mx8 mx8Var = zfx.a;
                    jE = l09.d.e(r13);
                    r13.w(r14);
                } else {
                    r13.F0(1267107585);
                    mx8 mx8Var2 = zfx.a;
                    jE = ey8.d.e(r13);
                    r13.w(r14);
                }
                if (i6 <= i) {
                    r13.F0(1267259113);
                    jE2 = z09.d.e(r13);
                    r13.w(r14);
                } else {
                    r13.F0(1267348455);
                    jE2 = c29.d.e(r13);
                    r13.w(r14);
                }
                boolean zG = r13.g(jE);
                Object objO0 = r13.o0();
                if (zG) {
                    jc8 jc8Var = new jc8(jE, (byte) 29);
                    r13.R0(jc8Var);
                    obj = jc8Var;
                } else {
                    obj = objO0;
                    if (objO0 == qk5.a) {
                        jc8 jc8Var2 = new jc8(jE, (byte) 29);
                        r13.R0(jc8Var2);
                        obj = jc8Var2;
                    }
                }
                l7l l7lVar2 = l7l.b;
                o7l o7lVarX = yg8.x(l7lVar2, (Function1) obj);
                if (airVar != null) {
                    if (airVar instanceof yhr) {
                        r13.F0(1267783106);
                        l7lVar = l7lVar2;
                        oo3.h(cn3.o0(R.drawable.ptw_ic_checkmark, r13, r14), null, o7lVarX, null, null, 0.0f, new ee3(jE2, 5), r13, 56, 56);
                        r13.w(r14);
                        r0 = r14;
                        i3 = i5;
                        r12 = r13;
                    } else {
                        l7lVar = l7lVar2;
                        if (airVar instanceof zhr) {
                            r13.F0(1268155106);
                            ioy ioyVar = ((i39) r13.n(b39.c)).p;
                            ?? r22 = r13;
                            boolean z2 = r14 == true ? 1 : 0;
                            i3 = i5;
                            wmy.b(((zhr) airVar).a, o7lVarX, jE2, 0L, null, null, 0L, 0L, 0, false, 0, 0, null, ioyVar, r22, 0, 0, 65528);
                            ?? r15 = r22;
                            r15.w(z2);
                            r0 = z2;
                            r12 = r15;
                        }
                    }
                    if (i6 < list.size() - i3) {
                        r12.F0(1268490340);
                        if (i6 < i) {
                            r12.F0(1268545985);
                            jE3 = l09.d.e(r12);
                            r12.w(r0);
                        } else {
                            r12.F0(1268643449);
                            jE3 = ey8.d.e(r12);
                            r12.w(r0);
                        }
                        j62.i(phw.o(l7lVar, 20.0f, 2.0f), jE3, 0.0f, r12, 6, 12);
                        r12.w(r0);
                    } else {
                        r12.F0(1268914141);
                        r12.w(r0);
                    }
                    r14 = r0;
                    i5 = i3;
                    i6 = i7;
                    it = it;
                    r13 = r12;
                }
                throw yjx.p(r13, -1206032546, r14);
            }
            r13.w(r14);
            r13.w(i5);
            r11 = r13;
        } else {
            wceVar.w0();
            r11 = wceVar;
        }
        f6s f6sVarE = r11.E();
        if (f6sVarE != null) {
            f6sVarE.d = new nko(o7lVar, list, i, i2, HttpConstants.CR);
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
    public static final void h(tfg tfgVar, o7l o7lVar, rk5 rk5Var, int i) {
        o7l o7lVar2;
        String strB0;
        List<qux> list = tfgVar.b;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1768560111);
        int i2 = ((i & 6) == 0 ? (wceVar.h(tfgVar) ? 4 : 2) | i : i) | 48;
        byte b = 3;
        if (wceVar.t0(i2 & 1, (i2 & 19) != 18)) {
            List listF0 = CollectionsKt.F0(3, tfgVar);
            wceVar.F0(-1029118436);
            List<qux> list2 = listF0;
            ArrayList arrayList = new ArrayList(jz4.q(10, list2));
            for (qux quxVar : list2) {
                arrayList.add(uq50.c0(R.string.proportional_bar_accessibility_list_part, new Object[]{quxVar.a.c(wceVar, 0), Integer.valueOf(gmk.b(quxVar.c.a))}, wceVar));
            }
            wceVar.w(false);
            Iterator it = list2.iterator();
            int iB = 0;
            while (it.hasNext()) {
                iB += gmk.b(((qux) it.next()).c.a);
            }
            int i3 = 100 - iB;
            if (i3 < 0) {
                i3 = 0;
            }
            if (list.size() <= 3 || i3 <= 0) {
                wceVar.F0(-1837334289);
                wceVar.w(false);
            } else {
                wceVar.F0(-1837542826);
                arrayList = CollectionsKt.t0(arrayList, uq50.c0(R.string.proportional_bar_accessibility_list_part, new Object[]{uq50.d0(wceVar, R.string.proportional_bar_others_label), Integer.valueOf(i3)}, wceVar));
                wceVar.w(false);
            }
            ArrayList arrayList2 = arrayList;
            String strD0 = uq50.d0(wceVar, R.string.proportional_bar_and_word);
            int size = arrayList2.size();
            if (size == 0) {
                strB0 = "";
            } else if (size == 1) {
                strB0 = (String) arrayList2.get(0);
            } else if (size != 2) {
                strB0 = CollectionsKt.b0(CollectionsKt.R(1, arrayList2), ", ", null, null, null, 62) + ServerSentEventKt.SPACE + strD0 + ServerSentEventKt.SPACE + CollectionsKt.d0(arrayList2);
            } else {
                strB0 = CollectionsKt.b0(arrayList2, d6e.B(ServerSentEventKt.SPACE, strD0, ServerSentEventKt.SPACE), null, null, null, 62);
            }
            String strC0 = uq50.c0(R.string.proportional_bar_accessibility_content, new Object[]{strB0}, wceVar);
            o7lVar2 = l7l.b;
            o7l o7lVarH = phw.h(phw.e(o7lVar2, 1.0f), 38.0f, 38.0f);
            zfx.b.getClass();
            float f = y29.A;
            o7l o7lVarI = hzg.i(o7lVarH, pwt.b(f));
            boolean zH = wceVar.h(strC0);
            Object objO0 = wceVar.o0();
            if (zH || objO0 == qk5.a) {
                objO0 = new nln(strC0, (byte) 29);
                wceVar.R0(objO0);
            }
            o7l o7lVarB = yhv.b(o7lVarI, (Function1) objO0);
            idu iduVarA = hdu.a(new j42(f, true, new b31((byte) 25)), jy9.l, wceVar, 0);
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
            h7z.f(wceVar, iduVarA, ik5.g);
            h7z.f(wceVar, q2qVarP, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF, ik5.d);
            wceVar.F0(1598046185);
            for (qux quxVar2 : list) {
                float f2 = quxVar2.c.a;
                if (f2 < 0.02f) {
                    f2 = 0.02f;
                }
                if (f2 <= 0.0d) {
                    emg.a("invalid weight; must be greater than zero");
                }
                if (f2 > Float.MAX_VALUE) {
                    f2 = Float.MAX_VALUE;
                }
                o7l o7lVarC = phw.c(new uvh(f2, true), 1.0f);
                zfx.b.getClass();
                rj3.a(yg8.n(hzg.i(o7lVarC, pwt.b(y29.A)), quxVar2.b, bb20.k), wceVar, 0);
            }
            wceVar.w(false);
            wceVar.w(true);
        } else {
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new jzp(tfgVar, o7lVar2, i, b);
        }
    }

    public static final void i(cpy cpyVar, cpy cpyVar2, cpy cpyVar3, o7l o7lVar, Function0 function0, adt adtVar, rk5 rk5Var, int i) {
        l7l l7lVar;
        cpyVar.getClass();
        cpyVar2.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(798454051);
        int i2 = i | (wceVar.h(cpyVar) ? 4 : 2) | (wceVar.h(cpyVar2) ? 32 : 16) | (wceVar.h(cpyVar3) ? 256 : 128) | (wceVar.h(o7lVar) ? 2048 : 1024) | (wceVar.j(function0) ? 16384 : 8192);
        if (wceVar.t0(i2 & 1, (74899 & i2) != 74898)) {
            o7l o7lVarI = hzg.i(o7lVar, pwt.b(16.0f));
            mx8 mx8Var = zfx.a;
            o7l o7lVarH0 = ut3.H0(yg8.n(o7lVarI, vy8.d.d(wceVar), bb20.k), 16.0f, 0.0f, 2);
            x05 x05VarA = v05.a(al6.d, jy9.p, wceVar, 48);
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
            l7l l7lVar2 = l7l.b;
            e78.d(wceVar, phw.g(l7lVar2, 32.0f));
            vlf vlfVar = vlf.u;
            vlfVar.y(cpyVar, null, new uhy(3), null, riy.Size400, null, null, 0, 0, null, wceVar, (i2 & 14) | 24576, 0, 1002);
            e78.d(wceVar, phw.g(l7lVar2, 8.0f));
            vlfVar.C(cpyVar2, tiy.Size200, null, null, new uhy(3), o29.d, 0, 0, null, wceVar, ((i2 >> 3) & 14) | 48, 0, 972);
            if (cpyVar3 == null) {
                wceVar.F0(448682361);
                wceVar.w(false);
                wceVar = wceVar;
                l7lVar = l7lVar2;
            } else {
                jwo.q(wceVar, 448682362, l7lVar2, 24.0f, wceVar);
                int i3 = i2 >> 6;
                wceVar = wceVar;
                l7lVar = l7lVar2;
                a3j.n(cpyVar3, adtVar, function0, null, wceVar, (i3 & 896) | (i3 & 14) | 48, 8);
                wceVar.w(false);
            }
            jwo.t(l7lVar, 24.0f, wceVar, true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new fm(cpyVar, cpyVar2, cpyVar3, o7lVar, function0, adtVar, i, (byte) 28);
        }
    }

    public static final void j(sux suxVar, o7l o7lVar, rk5 rk5Var, int i, int i2) {
        int i3;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(640120267);
        if ((i & 6) == 0) {
            i3 = (wceVar.h(suxVar) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i4 = i2 & 2;
        if (i4 != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= wceVar.h(o7lVar) ? 32 : 16;
        }
        if (wceVar.t0(i3 & 1, (i3 & 19) != 18)) {
            if (i4 != 0) {
                o7lVar = l7l.b;
            }
            if (suxVar instanceof rux) {
                wceVar.F0(975259436);
                o7l o7lVarE = phw.e(o7lVar, 1.0f);
                mx8 mx8Var = zfx.a;
                o7l o7lVarN = yg8.n(o7lVarE, py8.d.d(wceVar), bb20.k);
                zfx.b.getClass();
                x05 x05VarA = v05.a(new j42(y29.E, true, new b31((byte) 25)), jy9.o, wceVar, 0);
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
                h7z.f(wceVar, x05VarA, ik5.g);
                h7z.f(wceVar, q2qVarP, ik5.f);
                h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
                h7z.e(wceVar, ik5.k);
                h7z.f(wceVar, o7lVarF, ik5.d);
                rux ruxVar = (rux) suxVar;
                k(ruxVar.a, ruxVar.b, null, wceVar, 0);
                wceVar.w(true);
                wceVar.w(false);
            } else if (suxVar instanceof nux) {
                wceVar.F0(975274783);
                r2j.s(null, wceVar, 0);
                wceVar.w(false);
            } else {
                if (!(suxVar instanceof oux)) {
                    throw yjx.p(wceVar, 975257384, false);
                }
                wceVar.F0(168808273);
                wceVar.w(false);
            }
        } else {
            wceVar.w0();
        }
        o7l o7lVar2 = o7lVar;
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new i32((byte) 6, i, i2, (Object) suxVar, (Object) o7lVar2);
        }
    }

    public static final void k(tfg tfgVar, boolean z, o7l o7lVar, rk5 rk5Var, int i) {
        o7l o7lVar2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-329482957);
        int i2 = (wceVar.h(tfgVar) ? 4 : 2) | i | (wceVar.i(z) ? 32 : 16) | 384;
        if (wceVar.t0(i2 & 1, (i2 & 147) != 146)) {
            l7l l7lVar = l7l.b;
            o7l o7lVarE = phw.e(l7lVar, 1.0f);
            zfx.b.getClass();
            x05 x05VarA = v05.a(new j42(y29.G, true, new b31((byte) 25)), jy9.o, wceVar, 0);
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
            if (z) {
                wceVar.F0(-1828279325);
                h(tfgVar, null, wceVar, i2 & 14);
                wceVar.w(false);
            } else {
                wceVar.F0(-1828185147);
                wceVar.w(false);
            }
            l(tfgVar, null, wceVar, i2 & 14);
            wceVar.w(true);
            o7lVar2 = l7lVar;
        } else {
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new q1r((Object) tfgVar, z, (Object) o7lVar2, i, (byte) 5);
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
    public static final void l(tfg tfgVar, o7l o7lVar, rk5 rk5Var, int i) {
        o7l o7lVar2;
        int i2;
        float f;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1036613572);
        int i3 = 48;
        int i4 = ((i & 6) == 0 ? i | (wceVar.h(tfgVar) ? 4 : 2) : i) | 48;
        boolean z = true;
        int i5 = 0;
        if (wceVar.t0(i4 & 1, (i4 & 19) != 18)) {
            o7lVar2 = l7l.b;
            float f2 = 1.0f;
            o7l o7lVarE = phw.e(o7lVar2, 1.0f);
            zfx.b.getClass();
            x05 x05VarA = v05.a(new j42(y29.E, true, new b31((byte) 25)), jy9.o, wceVar, 0);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarE);
            jk5.j0.getClass();
            Function0 function0 = ik5.b;
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(function0);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, x05VarA, ik5.g);
            h7z.f(wceVar, q2qVarP, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF, ik5.d);
            wceVar.F0(770363792);
            int i6 = 0;
            for (Object obj : tfgVar.b) {
                int i7 = i6 + 1;
                if (i6 < 0) {
                    iz4.p();
                    throw null;
                }
                qux quxVar = (qux) obj;
                String strC0 = uq50.c0(R.string.surface_type_accessibility_row, new Object[]{quxVar.a.c(wceVar, i5), Integer.valueOf(gmk.b(quxVar.c.a)), quxVar.d.c(wceVar, i5)}, wceVar);
                o7l o7lVarE2 = phw.e(o7lVar2, f2);
                boolean zH = wceVar.h(strC0);
                Object objO0 = wceVar.o0();
                if (zH || objO0 == qk5.a) {
                    objO0 = new nln(strC0, (byte) 28);
                    wceVar.R0(objO0);
                }
                o7l o7lVarB = yhv.b(o7lVarE2, (Function1) objO0);
                idu iduVarA = hdu.a(al6.b, jy9.l, wceVar, i5);
                int iHashCode2 = Long.hashCode(wceVar.T);
                q2q q2qVarP2 = wceVar.p();
                o7l o7lVarF2 = e78.F(wceVar, o7lVarB);
                jk5.j0.getClass();
                Function0 function1 = ik5.b;
                wceVar.J0();
                if (wceVar.S) {
                    wceVar.o(function1);
                } else {
                    wceVar.U0();
                }
                h7z.f(wceVar, iduVarA, ik5.g);
                h7z.f(wceVar, q2qVarP2, ik5.f);
                h7z.b(wceVar, Integer.valueOf(iHashCode2), ik5.j);
                h7z.e(wceVar, ik5.k);
                h7z.f(wceVar, o7lVarF2, ik5.d);
                o7l o7lVar3 = o7lVar2;
                o7l o7lVarN = phw.n(ut3.J0(o7lVar2, 0.0f, 1.0f, 0.0f, 0.0f, 13), 18.0f);
                long j = quxVar.b;
                zfx.b.getClass();
                rj3.a(yg8.n(o7lVarN, j, pwt.b(y29.A)), wceVar, i5);
                e78.d(wceVar, phw.r(o7lVar3, y29.E));
                int i8 = i6;
                int i9 = i3;
                vlf.u.I(quxVar.a, ut3.J0(new uvh(f2, z), 0.0f, 0.0f, y29.H, 0.0f, 11), null, null, uiy.Size200, 0, 0, null, null, null, wceVar, 24576, 0, 1004);
                o7lVar2 = o7lVar3;
                a(quxVar, ut3.J0(o7lVar2, 0.0f, 1.0f, 0.0f, 0.0f, 13), wceVar, i9);
                wceVar.w(true);
                if (i8 != tfgVar.size() - 1) {
                    wceVar.F0(819753947);
                    f = 1.0f;
                    i2 = 0;
                    rj3.a(yg8.n(phw.h(phw.e(o7lVar2, 1.0f), 1.0f, 1.0f), hz8.d.d(wceVar), bb20.k), wceVar, 0);
                    wceVar.w(false);
                } else {
                    i2 = 0;
                    f = 1.0f;
                    wceVar.F0(820023988);
                    wceVar.w(false);
                }
                i3 = i9;
                i5 = i2;
                f2 = f;
                z = true;
                i6 = i7;
            }
            wceVar.w(i5);
            wceVar.w(z);
        } else {
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new jzp(tfgVar, o7lVar2, i, (byte) 2);
        }
    }

    public static final float m(long j) {
        int i = (int) (j >> 32);
        if (Float.intBitsToFloat(i) == 0.0f && Float.intBitsToFloat((int) (j & 4294967295L)) == 0.0f) {
            return 0.0f;
        }
        return ((-((float) Math.atan2(Float.intBitsToFloat(i), Float.intBitsToFloat((int) (j & 4294967295L))))) * 180.0f) / 3.1415927f;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0053  */
    /* JADX WARN: Code duplicated, block: B:25:0x0060 A[LOOP:0: B:21:0x0051->B:25:0x0060, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:29:0x0033 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x003b -> B:18:0x003e). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object n(defpackage.swx r7, defpackage.x23 r8) {
        /*
            boolean r0 = r8 instanceof defpackage.but
            if (r0 == 0) goto L13
            r0 = r8
            but r0 = (defpackage.but) r0
            int r1 = r0.j
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.j = r1
            goto L18
        L13:
            but r0 = new but
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.i
            vo6 r1 = defpackage.vo6.COROUTINE_SUSPENDED
            int r2 = r0.j
            r3 = 1
            if (r2 == 0) goto L30
            if (r2 != r3) goto L29
            swx r7 = r0.h
            defpackage.hzg.W(r8)
            goto L3e
        L29:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r7)
            r7 = 0
            return r7
        L30:
            defpackage.hzg.W(r8)
        L33:
            r0.h = r7
            r0.j = r3
            java.lang.Object r8 = defpackage.swx.c(r7, r0)
            if (r8 != r1) goto L3e
            return r1
        L3e:
            msq r8 = (defpackage.msq) r8
            int r2 = r8.d
            java.util.List r8 = r8.a
            r2 = r2 & 66
            if (r2 == 0) goto L33
            r2 = r8
            java.util.Collection r2 = (java.util.Collection) r2
            int r2 = r2.size()
            r4 = 0
            r5 = r4
        L51:
            if (r5 >= r2) goto L63
            java.lang.Object r6 = r8.get(r5)
            ssq r6 = (defpackage.ssq) r6
            boolean r6 = defpackage.a930.r(r6)
            if (r6 != 0) goto L60
            goto L33
        L60:
            int r5 = r5 + 1
            goto L51
        L63:
            java.lang.Object r7 = r8.get(r4)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.b3j.n(swx, x23):java.lang.Object");
    }

    public static final int o(long[] jArr, long j) {
        int length = jArr.length - 1;
        int i = 0;
        while (i <= length) {
            int i2 = (i + length) >>> 1;
            long j2 = jArr[i2];
            if (j > j2) {
                i = i2 + 1;
            } else {
                if (j >= j2) {
                    return i2;
                }
                length = i2 - 1;
            }
        }
        return -(i + 1);
    }

    public static ArrayList p(byte[] bArr) {
        long j = (((long) (((bArr[11] & 255) << 8) | (bArr[10] & 255))) * 1000000000) / 48000;
        ArrayList arrayList = new ArrayList(3);
        arrayList.add(bArr);
        arrayList.add(ByteBuffer.allocate(8).order(ByteOrder.nativeOrder()).putLong(j).array());
        arrayList.add(ByteBuffer.allocate(8).order(ByteOrder.nativeOrder()).putLong(80000000L).array());
        return arrayList;
    }

    public static ArrayList q(Context context, List list) {
        String str;
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Long l = (Long) it.next();
            if (l != null) {
                ri1.a.getClass();
                String strA = ri1.a(context);
                long jLongValue = l.longValue();
                str = new oeg(strA, d6e.j(jLongValue, "v3/profile_photos/", "/image"), heg.c, null, null, false, null, true, false, null, null, null, null, null, null, 65400).p;
            } else {
                str = null;
            }
            if (str != null) {
                arrayList.add(str);
            }
        }
        return arrayList;
    }

    public static final long r(msq msqVar, boolean z) {
        List list = msqVar.a;
        int size = list.size();
        long jI = 0;
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            ssq ssqVar = (ssq) list.get(i2);
            if (ssqVar.d && ssqVar.h) {
                jI = z1o.i(jI, z ? ssqVar.c : ssqVar.g);
                i++;
            }
        }
        if (i == 0) {
            return 9205357640488583168L;
        }
        return z1o.c(jI, i);
    }

    public static final float s(msq msqVar, boolean z) {
        long jR = r(msqVar, z);
        float fE = 0.0f;
        if (z1o.d(jR, 9205357640488583168L)) {
            return 0.0f;
        }
        List list = msqVar.a;
        int size = list.size();
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            ssq ssqVar = (ssq) list.get(i2);
            if (ssqVar.d && ssqVar.h) {
                i++;
                fE = z1o.e(z1o.h(z ? ssqVar.c : ssqVar.g, jR)) + fE;
            }
        }
        return fE / i;
    }

    public static int t(Context context, String str) {
        int iNoteProxyOpNoThrow;
        int iMyPid = Process.myPid();
        int iMyUid = Process.myUid();
        String packageName = context.getPackageName();
        if (context.checkPermission(str, iMyPid, iMyUid) != -1) {
            String strPermissionToOp = AppOpsManager.permissionToOp(str);
            if (strPermissionToOp != null) {
                if (packageName == null) {
                    String[] packagesForUid = context.getPackageManager().getPackagesForUid(iMyUid);
                    if (packagesForUid != null && packagesForUid.length > 0) {
                        packageName = packagesForUid[0];
                    }
                }
                int iMyUid2 = Process.myUid();
                String packageName2 = context.getPackageName();
                if (iMyUid2 == iMyUid && Objects.equals(packageName2, packageName) && Build.VERSION.SDK_INT >= 29) {
                    AppOpsManager appOpsManager = (AppOpsManager) context.getSystemService(AppOpsManager.class);
                    iNoteProxyOpNoThrow = appOpsManager == null ? 1 : appOpsManager.checkOpNoThrow(strPermissionToOp, Binder.getCallingUid(), packageName);
                    if (iNoteProxyOpNoThrow == 0) {
                        iNoteProxyOpNoThrow = appOpsManager != null ? appOpsManager.checkOpNoThrow(strPermissionToOp, iMyUid, j61.a0(context)) : 1;
                    }
                } else {
                    iNoteProxyOpNoThrow = ((AppOpsManager) context.getSystemService(AppOpsManager.class)).noteProxyOpNoThrow(strPermissionToOp, packageName);
                }
                if (iNoteProxyOpNoThrow != 0) {
                    return -2;
                }
            }
            return 0;
        }
        return -1;
    }

    public static final djy u(wt8 wt8Var) {
        pjy pjyVar;
        bjy bjyVar = new bjy();
        gr00.d(wt8Var, fjy.a, new lqw(new lqw((Object) bjyVar, (byte) 11), new ylx(1, bjyVar, bjy.class, "addFilter", "addFilter$foundation(Lkotlin/jvm/functions/Function1;)V", 0, (byte) 8)));
        ygl yglVar = new ygl();
        ygl yglVar2 = bjyVar.a;
        Object[] objArr = yglVar2.a;
        int i = yglVar2.b;
        int i2 = 0;
        boolean z = true;
        cjy cjyVar = null;
        while (true) {
            pjyVar = pjy.b;
            if (i2 >= i) {
                break;
            }
            cjy cjyVar2 = (cjy) objArr[i2];
            if (!z || cjyVar2 != pjyVar) {
                if (cjyVar2 == pjyVar && cjyVar == pjyVar) {
                    z = false;
                } else {
                    if (cjyVar2 != pjyVar) {
                        ygl yglVar3 = bjyVar.b;
                        Object[] objArr2 = yglVar3.a;
                        int i3 = yglVar3.b;
                        int i4 = 0;
                        while (true) {
                            if (i4 < i3) {
                                if (((Boolean) ((Function1) objArr2[i4]).invoke(cjyVar2)).booleanValue()) {
                                    i4++;
                                } else {
                                    z = false;
                                }
                            }
                        }
                    }
                    yglVar.a(cjyVar2);
                    z = false;
                    cjyVar = cjyVar2;
                }
            }
            i2++;
        }
        if (((cjy) (yglVar.j() ? null : yglVar.a[yglVar.b - 1])) == pjyVar) {
            yglVar.m(yglVar.b - 1);
        }
        wgl wglVar = yglVar.c;
        if (wglVar == null) {
            wglVar = new wgl(yglVar);
            yglVar.c = wglVar;
        }
        return new djy(wglVar);
    }

    public static float v(float f, float f2, float f3, float f4, float f5) {
        return D(f, f2, Math.max(0.0f, Math.min(1.0f, f3 == f4 ? 0.0f : (f5 - f3) / (f4 - f3))));
    }

    public static kuk w(Collection collection, String str) {
        kuk dd4Var;
        collection.getClass();
        Collection collection2 = collection;
        ArrayList arrayList = new ArrayList(jz4.q(10, collection2));
        Iterator it = collection2.iterator();
        while (it.hasNext()) {
            arrayList.add(((vmh) it.next()).w());
        }
        ymw ymwVarT = vbh.T(arrayList);
        int i = ymwVarT.b;
        if (i != 0) {
            dd4Var = i != 1 ? new dd4(str, (kuk[]) ymwVarT.toArray(new kuk[0])) : (kuk) ymwVarT.get(0);
        } else {
            dd4Var = juk.b;
        }
        return ymwVarT.b <= 1 ? dd4Var : new i310(dd4Var);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x002a  */
    /* JADX WARN: Code duplicated, block: B:13:0x0030 A[RETURN] */
    public static final ans x(Annotation[] annotationArr, evd evdVar) {
        annotationArr.getClass();
        evdVar.getClass();
        for (Annotation annotation : annotationArr) {
            if (Intrinsics.f(zms.a(vbh.E(vbh.A(annotation))).a(), evdVar)) {
                if (annotation != null) {
                    return new ans(annotation);
                }
                return null;
            }
        }
        annotation = null;
        if (annotation != null) {
            return new ans(annotation);
        }
        return null;
    }

    public static Object y(z58 z58Var) {
        z58Var.getClass();
        try {
            ect ectVar = gct.c;
            String strD = z58Var.d("Keys.VideoUploadWorker.ClientUid");
            if (strD == null) {
                throw new IllegalArgumentException("missing Keys.VideoUploadWorker.ClientUid");
            }
            String strD2 = z58Var.d("Keys.VideoUploadWorker.LocalFilePath");
            if (strD2 == null) {
                throw new IllegalArgumentException("missing Keys.VideoUploadWorker.LocalFilePath");
            }
            String strD3 = z58Var.d("Keys.VideoUploadWorker.ResourceType");
            if (strD3 == null) {
                throw new IllegalArgumentException("missing Keys.VideoUploadWorker.ResourceType");
            }
            long jC = z58Var.c("Keys.VideoUploadWorker.MapRemoteId", 0L);
            if (jC == 0) {
                throw new IllegalArgumentException("missing Keys.VideoUploadWorker.MapRemoteId");
            }
            ji20 ji20VarValueOf = ji20.valueOf(strD3);
            double dB = z58Var.b(Double.MIN_VALUE, "Keys.VideoUploadWorker.Latitude");
            double dB2 = z58Var.b(Double.MIN_VALUE, "Keys.VideoUploadWorker.Longitude");
            vie vieVar = (dB == Double.MIN_VALUE || dB2 == Double.MIN_VALUE) ? null : new vie(dB, dB2, (n3l) null);
            long jC2 = z58Var.c("Keys.VideoUploadWorker.RecordedAt", Long.MIN_VALUE);
            Long lValueOf = Long.valueOf(jC2);
            if (jC2 == Long.MIN_VALUE) {
                lValueOf = null;
            }
            return new wi20(strD, strD2, ji20VarValueOf, jC, vieVar, lValueOf != null ? Instant.ofEpochMilli(lValueOf.longValue()) : null);
        } catch (Throwable th) {
            ect ectVar2 = gct.c;
            return new fct(th);
        }
    }

    public static final ArrayList z(Annotation[] annotationArr) {
        annotationArr.getClass();
        ArrayList arrayList = new ArrayList(annotationArr.length);
        for (Annotation annotation : annotationArr) {
            arrayList.add(new ans(annotation));
        }
        return arrayList;
    }
}
