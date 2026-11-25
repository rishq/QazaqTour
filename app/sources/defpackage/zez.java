package defpackage;

import android.opengl.GLES20;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.util.SparseIntArray;
import androidx.media3.common.util.GlUtil$GlException;
import ch.qos.logback.core.net.SyslogConstants;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.text.c;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class zez implements z310, s9v, nz30 {
    public final /* synthetic */ byte b;
    public int c;
    public Object d;
    public Object e;
    public Object f;
    public Object g;

    public zez(String str, String str2) throws GlUtil$GlException {
        this.b = (byte) 3;
        int iGlCreateProgram = GLES20.glCreateProgram();
        this.c = iGlCreateProgram;
        j62.C();
        h(iGlCreateProgram, 35633, str);
        h(iGlCreateProgram, 35632, str2);
        GLES20.glLinkProgram(iGlCreateProgram);
        int[] iArr = {0};
        GLES20.glGetProgramiv(iGlCreateProgram, 35714, iArr, 0);
        j62.D("Unable to link shader program: \n" + GLES20.glGetProgramInfoLog(iGlCreateProgram), iArr[0] == 1);
        GLES20.glUseProgram(iGlCreateProgram);
        this.g = new HashMap();
        int[] iArr2 = new int[1];
        GLES20.glGetProgramiv(iGlCreateProgram, 35721, iArr2, 0);
        this.e = new pv5[iArr2[0]];
        for (int i = 0; i < iArr2[0]; i++) {
            int i2 = this.c;
            int[] iArr3 = new int[1];
            GLES20.glGetProgramiv(i2, 35722, iArr3, 0);
            int i3 = iArr3[0];
            byte[] bArr = new byte[i3];
            GLES20.glGetActiveAttrib(i2, i, i3, new int[1], 0, new int[1], 0, new int[1], 0, bArr, 0);
            for (int i4 = 0; i4 < i3; i4++) {
                if (bArr[i4] == 0) {
                    i3 = i4;
                    break;
                }
            }
            String str3 = new String(bArr, 0, i3);
            GLES20.glGetAttribLocation(i2, str3);
            pv5 pv5Var = new pv5();
            ((pv5[]) this.e)[i] = pv5Var;
            ((HashMap) this.g).put(str3, pv5Var);
        }
        this.d = new HashMap();
        int[] iArr4 = new int[1];
        GLES20.glGetProgramiv(this.c, 35718, iArr4, 0);
        this.f = new hw5[iArr4[0]];
        for (int i5 = 0; i5 < iArr4[0]; i5++) {
            int i6 = this.c;
            int[] iArr5 = new int[1];
            GLES20.glGetProgramiv(i6, 35719, iArr5, 0);
            int i7 = iArr5[0];
            byte[] bArr2 = new byte[i7];
            GLES20.glGetActiveUniform(i6, i5, i7, new int[1], 0, new int[1], 0, new int[1], 0, bArr2, 0);
            for (int i8 = 0; i8 < i7; i8++) {
                if (bArr2[i8] == 0) {
                    i7 = i8;
                    break;
                }
            }
            String str4 = new String(bArr2, 0, i7);
            GLES20.glGetUniformLocation(i6, str4);
            hw5 hw5Var = new hw5();
            ((hw5[]) this.f)[i5] = hw5Var;
            ((HashMap) this.d).put(str4, hw5Var);
        }
        j62.C();
    }

    public static void h(int i, int i2, String str) throws GlUtil$GlException {
        int iGlCreateShader = GLES20.glCreateShader(i2);
        GLES20.glShaderSource(iGlCreateShader, str);
        GLES20.glCompileShader(iGlCreateShader);
        int[] iArr = {0};
        GLES20.glGetShaderiv(iGlCreateShader, 35713, iArr, 0);
        j62.D(GLES20.glGetShaderInfoLog(iGlCreateShader) + ", source: \n" + str, iArr[0] == 1);
        GLES20.glAttachShader(i, iGlCreateShader);
        GLES20.glDeleteShader(iGlCreateShader);
        j62.C();
    }

    public cnl A(cnl cnlVar, c9j c9jVar, boolean z, enl enlVar) {
        cnl cnlVarP;
        unl unlVar = (unl) this.e;
        ArrayList arrayList = new ArrayList();
        wnl wnlVarY = unlVar.h.y();
        while (true) {
            cnlVarP = null;
            if (!wnlVarY.hasNext()) {
                break;
            }
            enl enlVar2 = (enl) wnlVarY.next();
            cnlVarP = Intrinsics.f(enlVar2, enlVar) ? null : enlVar2.k(c9jVar);
            if (cnlVarP != null) {
                arrayList.add(cnlVarP);
            }
        }
        cnl cnlVar2 = (cnl) CollectionsKt.g0(arrayList);
        unl unlVar2 = unlVar.d;
        if (unlVar2 != null && z && !unlVar2.equals(enlVar)) {
            cnlVarP = unlVar2.p(c9jVar, unlVar);
        }
        return (cnl) CollectionsKt.g0(w52.v(new cnl[]{cnlVar, cnlVar2, cnlVarP}));
    }

    public cnl B(String str, boolean z, enl enlVar) {
        cnl cnlVarQ;
        str.getClass();
        unl unlVar = (unl) this.e;
        cnl cnlVarJ = unlVar.c.j(str);
        ArrayList arrayList = new ArrayList();
        wnl wnlVarY = unlVar.h.y();
        while (true) {
            cnlVarQ = null;
            if (!wnlVarY.hasNext()) {
                break;
            }
            enl enlVar2 = (enl) wnlVarY.next();
            if (!Intrinsics.f(enlVar2, enlVar)) {
                if (enlVar2 instanceof unl) {
                    cnlVarQ = ((unl) enlVar2).q(str, false, unlVar);
                } else {
                    enlVar2.getClass();
                    cnlVarQ = enlVar2.c.j(str);
                }
            }
            if (cnlVarQ != null) {
                arrayList.add(cnlVarQ);
            }
        }
        cnl cnlVar = (cnl) CollectionsKt.g0(arrayList);
        unl unlVar2 = unlVar.d;
        if (unlVar2 != null && z && !unlVar2.equals(enlVar)) {
            cnlVarQ = unlVar2.q(str, true, unlVar);
        }
        return (cnl) CollectionsKt.g0(w52.v(new cnl[]{cnlVarJ, cnlVar, cnlVarQ}));
    }

    public void C(String str) {
        this.g = str;
    }

    public void D() {
        G(0);
    }

    public void E(Object obj) {
        obj.getClass();
        egh eghVarG0 = jq6.g0(tos.a.b(obj.getClass()));
        int iJ = zfj.J(eghVarG0);
        enl enlVarJ = j(iJ);
        if (enlVarJ == null) {
            wg3.n("Cannot find startDestination ", eghVarG0.getDescriptor().i(), " from NavGraph. Ensure the starting NavDestination was added with route from KClass.");
            return;
        }
        Map mapF = enlVarJ.f();
        LinkedHashMap linkedHashMap = new LinkedHashMap(rjk.a(mapF.size()));
        for (Map.Entry entry : mapF.entrySet()) {
            linkedHashMap.put(entry.getKey(), ((mml) entry.getValue()).a);
        }
        H(zfj.M(obj, linkedHashMap));
        this.c = iJ;
    }

    public void F(String str) {
        str.getClass();
        H(str);
    }

    public void G(int i) {
        unl unlVar = (unl) this.e;
        if (i != unlVar.c.g) {
            if (((String) this.d) != null) {
                H(null);
            }
            this.c = i;
            this.g = null;
            return;
        }
        throw new IllegalArgumentException(("Start destination " + i + " cannot use the same id as the graph " + unlVar).toString());
    }

    public void H(String str) {
        int iHashCode;
        unl unlVar = (unl) this.e;
        if (str == null) {
            iHashCode = 0;
        } else if (str.equals((String) unlVar.c.e)) {
            bwm.p("Start destination ", str, " cannot use the same route as the graph ", unlVar);
            return;
        } else if (StringsKt.T(str)) {
            k530.l("Cannot have an empty start destination route");
            return;
        } else {
            int i = enl.g;
            iHashCode = "android-app://androidx.navigation/".concat(str).hashCode();
        }
        this.c = iHashCode;
        this.d = str;
    }

    public boolean I(zez zezVar, int i) {
        if (zezVar == null) {
            return false;
        }
        xt60 xt60Var = ((xt60[]) this.e)[i];
        xt60 xt60Var2 = ((xt60[]) zezVar.e)[i];
        int i2 = vi50.a;
        return Objects.equals(xt60Var, xt60Var2) && Objects.equals(((b670[]) this.f)[i], ((b670[]) zezVar.f)[i]);
    }

    public boolean J(int i) {
        return ((xt60[]) this.e)[i] != null;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:42:0x0143  */
    @Override // defpackage.s9v
    public void a(lop lopVar) {
        pvy pvyVar;
        pvy pvyVar2;
        SparseArray sparseArray;
        int i;
        int i2;
        char c;
        SparseArray sparseArray2 = (SparseArray) this.f;
        SparseIntArray sparseIntArray = (SparseIntArray) this.g;
        xb4 xb4Var = (xb4) this.e;
        yz00 yz00Var = (yz00) this.d;
        SparseArray sparseArray3 = yz00Var.h;
        SparseBooleanArray sparseBooleanArray = yz00Var.i;
        hs8 hs8Var = yz00Var.f;
        List list = yz00Var.c;
        byte b = yz00Var.a;
        if (lopVar.z() != 2) {
            return;
        }
        int i3 = 0;
        if (b == 1 || b == 2 || yz00Var.n == 1) {
            pvyVar = (pvy) list.get(0);
        } else {
            pvyVar = new pvy(((pvy) list.get(0)).d());
            list.add(pvyVar);
        }
        if ((lopVar.z() & 128) == 0) {
            return;
        }
        lopVar.N(1);
        int iG = lopVar.G();
        lopVar.N(3);
        lopVar.k(xb4Var.b, 0, 2);
        xb4Var.m(0);
        xb4Var.o(3);
        yz00Var.t = xb4Var.g(13);
        lopVar.k(xb4Var.b, 0, 2);
        xb4Var.m(0);
        xb4Var.o(4);
        lopVar.N(xb4Var.g(12));
        if (b == 2 && yz00Var.r == null) {
            b010 b010VarA = hs8Var.a(21, new uc50(21, null, 0, null, va20.b));
            yz00Var.r = b010VarA;
            if (b010VarA != null) {
                b010VarA.b(pvyVar, yz00Var.m, new a010(iG, 21, (byte) 0, 8192));
            }
        }
        sparseArray2.clear();
        sparseIntArray.clear();
        int iA = lopVar.a();
        while (iA > 0) {
            lopVar.k(xb4Var.b, i3, 5);
            xb4Var.m(i3);
            int iG2 = xb4Var.g(8);
            xb4Var.o(3);
            int iG3 = xb4Var.g(13);
            xb4Var.o(4);
            int iG4 = xb4Var.g(12);
            int i4 = lopVar.b;
            int i5 = i4 + iG4;
            int i6 = -1;
            String strTrim = null;
            ArrayList arrayList = null;
            int iZ = 0;
            while (true) {
                if (lopVar.b >= i5) {
                    i2 = iA;
                    break;
                }
                int iZ2 = lopVar.z();
                i2 = iA;
                int iZ3 = lopVar.b + lopVar.z();
                if (iZ3 > i5) {
                    break;
                }
                xb4 xb4Var2 = xb4Var;
                if (iZ2 == 5) {
                    long jB = lopVar.B();
                    if (jB == 1094921523) {
                        i6 = 129;
                    } else if (jB == 1161904947) {
                        i6 = 135;
                    } else if (jB == 1094921524) {
                        i6 = 172;
                    } else if (jB == 1212503619) {
                        i6 = 36;
                    }
                } else if (iZ2 == 106) {
                    iZ3 = iZ3;
                    i6 = 129;
                } else if (iZ2 == 122) {
                    i6 = 135;
                    iZ3 = iZ3;
                } else if (iZ2 == 127) {
                    int iZ4 = lopVar.z();
                    if (iZ4 == 21) {
                        i6 = 172;
                    } else if (iZ4 == 14) {
                        i6 = SyslogConstants.LOG_LOCAL1;
                    } else if (iZ4 == 33) {
                        i6 = 139;
                    }
                } else if (iZ2 == 123) {
                    i6 = 138;
                } else if (iZ2 == 10) {
                    iZ3 = iZ3;
                    strTrim = lopVar.x(3, StandardCharsets.UTF_8).trim();
                    iZ = lopVar.z();
                } else if (iZ2 == 89) {
                    ArrayList arrayList2 = new ArrayList();
                    while (lopVar.b < iZ3) {
                        String strTrim2 = lopVar.x(3, StandardCharsets.UTF_8).trim();
                        lopVar.z();
                        pvy pvyVar3 = pvyVar;
                        byte[] bArr = new byte[4];
                        lopVar.k(bArr, 0, 4);
                        arrayList2.add(new zz00(strTrim2, bArr));
                        pvyVar = pvyVar3;
                        iZ3 = iZ3;
                        iG = iG;
                    }
                    iZ3 = iZ3;
                    iG = iG;
                    pvyVar = pvyVar;
                    arrayList = arrayList2;
                    i6 = 89;
                } else {
                    iZ3 = iZ3;
                    iG = iG;
                    pvyVar = pvyVar;
                    if (iZ2 == 111) {
                        i6 = 257;
                    }
                }
                lopVar.N(iZ3 - lopVar.b);
                pvyVar = pvyVar;
                iA = i2;
                xb4Var = xb4Var2;
                iG = iG;
            }
            xb4 xb4Var3 = xb4Var;
            int i7 = iG;
            pvy pvyVar4 = pvyVar;
            lopVar.M(i5);
            uc50 uc50Var = new uc50(i6, strTrim, iZ, arrayList, Arrays.copyOfRange(lopVar.a, i4, i5));
            if (iG2 == 6 || iG2 == 5) {
                iG2 = i6;
            }
            int i8 = i2 - (iG4 + 5);
            int i9 = b == 2 ? iG2 : iG3;
            if (sparseBooleanArray.get(i9)) {
                c = 21;
            } else {
                c = 21;
                b010 b010VarA2 = (b == 2 && iG2 == 21) ? yz00Var.r : hs8Var.a(iG2, uc50Var);
                if (b != 2 || iG3 < sparseIntArray.get(i9, 8192)) {
                    sparseIntArray.put(i9, iG3);
                    sparseArray2.put(i9, b010VarA2);
                }
            }
            iA = i8;
            pvyVar = pvyVar4;
            xb4Var = xb4Var3;
            iG = i7;
            i3 = 0;
        }
        int i10 = iG;
        pvy pvyVar5 = pvyVar;
        int size = sparseIntArray.size();
        int i11 = 0;
        while (i11 < size) {
            int iKeyAt = sparseIntArray.keyAt(i11);
            int iValueAt = sparseIntArray.valueAt(i11);
            sparseBooleanArray.put(iKeyAt, true);
            yz00Var.j.put(iValueAt, true);
            b010 b010Var = (b010) sparseArray2.valueAt(i11);
            if (b010Var != null) {
                if (b010Var != yz00Var.r) {
                    i = i10;
                    pvyVar2 = pvyVar5;
                    b010Var.b(pvyVar2, yz00Var.m, new a010(i, iKeyAt, (byte) 0, 8192));
                } else {
                    pvyVar2 = pvyVar5;
                    i = i10;
                }
                sparseArray = sparseArray3;
                sparseArray.put(iValueAt, b010Var);
            } else {
                pvyVar2 = pvyVar5;
                sparseArray = sparseArray3;
                i = i10;
            }
            i11++;
            sparseArray3 = sparseArray;
            i10 = i;
            pvyVar5 = pvyVar2;
        }
        SparseArray sparseArray4 = sparseArray3;
        if (b == 2) {
            if (yz00Var.o) {
                return;
            }
            yz00Var.m.E();
            yz00Var.n = 0;
            yz00Var.o = true;
            return;
        }
        sparseArray4.remove(this.c);
        int i12 = b == 1 ? 0 : yz00Var.n - 1;
        yz00Var.n = i12;
        if (i12 == 0) {
            yz00Var.m.E();
            yz00Var.o = true;
        }
    }

    public void c(enl enlVar) {
        yvw yvwVar = (yvw) this.f;
        unl unlVar = (unl) this.e;
        m050 m050Var = unlVar.c;
        enlVar.getClass();
        m050 m050Var2 = enlVar.c;
        int i = m050Var2.g;
        String str = (String) m050Var2.e;
        if (i == 0 && str == null) {
            k530.l("Destinations must have an id or route. Call setId(), setRoute(), or include an android:id or app:route in your navigation XML.");
            return;
        }
        String str2 = (String) m050Var.e;
        if (str2 != null && Intrinsics.f(str, str2)) {
            bwm.p("Destination ", enlVar, " cannot have the same route as graph ", unlVar);
            return;
        }
        if (i == m050Var.g) {
            bwm.p("Destination ", enlVar, " cannot have the same id as graph ", unlVar);
            return;
        }
        enl enlVar2 = (enl) ut3.h0(yvwVar, i);
        if (enlVar2 == enlVar) {
            return;
        }
        if (enlVar.d != null) {
            k530.f("Destination already has a parent set. Call NavGraph.remove() to remove the previous parent.");
            return;
        }
        if (enlVar2 != null) {
            enlVar2.d = null;
        }
        enlVar.d = unlVar;
        yvwVar.c(m050Var2.g, enlVar);
    }

    /* JADX WARN: Code duplicated, block: B:105:0x0229  */
    /* JADX WARN: Code duplicated, block: B:106:0x023a  */
    /* JADX WARN: Code duplicated, block: B:19:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:22:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:25:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:53:0x015b A[PHI: r27 r28
  0x015b: PHI (r27v4 java.lang.String) = (r27v2 java.lang.String), (r27v1 java.lang.String), (r27v1 java.lang.String) binds: [B:52:0x014c, B:45:0x0131, B:27:0x00fe] A[DONT_GENERATE, DONT_INLINE]
  0x015b: PHI (r28v4 int) = (r28v2 int), (r28v1 int), (r28v1 int) binds: [B:52:0x014c, B:45:0x0131, B:27:0x00fe] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Failed to find 'out' block for switch in B:100:0x0211. Please report as an issue. */
    /* JADX WARN: Failed to find 'out' block for switch in B:101:0x0214. Please report as an issue. */
    @Override // defpackage.nz30
    public void d(rd50 rd50Var) {
        xb4 xb4Var;
        int i;
        int i2;
        int i3;
        char c;
        tz30 jz30Var;
        tz30 jz30Var2;
        byte b;
        tz30 jz30Var3;
        boolean z;
        tz30 jz30Var4;
        int i4;
        rd50 rd50Var2 = rd50Var;
        SparseArray sparseArray = (SparseArray) this.f;
        SparseIntArray sparseIntArray = (SparseIntArray) this.g;
        xb4 xb4Var2 = (xb4) this.e;
        pz30 pz30Var = (pz30) this.d;
        SparseArray sparseArray2 = pz30Var.f;
        SparseBooleanArray sparseBooleanArray = pz30Var.g;
        if (rd50Var2.t() != 2) {
            return;
        }
        int i5 = 0;
        uh50 uh50Var = (uh50) pz30Var.a.get(0);
        if ((rd50Var2.t() & 128) != 0) {
            rd50Var2.k(1);
            int iX = rd50Var2.x();
            int i6 = 3;
            rd50Var2.k(3);
            rd50Var2.f(xb4Var2.b, 0, 2);
            xb4Var2.I(0);
            xb4Var2.K(3);
            int i7 = 13;
            pz30Var.o = xb4Var2.v(13);
            rd50Var2.f(xb4Var2.b, 0, 2);
            xb4Var2.I(0);
            xb4Var2.K(4);
            rd50Var2.k(xb4Var2.v(12));
            sparseArray.clear();
            sparseIntArray.clear();
            int iN = rd50Var2.n();
            while (iN > 0) {
                rd50Var2.f(xb4Var2.b, i5, 5);
                xb4Var2.I(i5);
                int iV = xb4Var2.v(8);
                xb4Var2.K(i6);
                int iV2 = xb4Var2.v(i7);
                xb4Var2.K(4);
                int iV3 = xb4Var2.v(12);
                int i8 = rd50Var2.b;
                int i9 = i8 + iV3;
                String strTrim = null;
                ArrayList arrayList = null;
                int i10 = -1;
                int iT = 0;
                while (true) {
                    xb4Var = xb4Var2;
                    if (rd50Var2.b < i9) {
                        int iT2 = rd50Var2.t();
                        int iT3 = rd50Var2.b + rd50Var2.t();
                        if (iT3 <= i9) {
                            int i11 = iN;
                            if (iT2 == 5) {
                                long jB = rd50Var2.B();
                                if (jB == 1094921523) {
                                    iT3 = iT3;
                                    i4 = iX;
                                    i10 = 129;
                                } else if (jB == 1161904947) {
                                    i4 = iX;
                                    i10 = 135;
                                    iT3 = iT3;
                                } else if (jB == 1094921524) {
                                    iT3 = iT3;
                                    i4 = iX;
                                    i10 = 172;
                                } else if (jB == 1212503619) {
                                    iT3 = iT3;
                                    i4 = iX;
                                    i10 = 36;
                                } else {
                                    i4 = iX;
                                }
                            } else if (iT2 == 106) {
                                iT3 = iT3;
                                i4 = iX;
                                i10 = 129;
                            } else if (iT2 == 122) {
                                i4 = iX;
                                i10 = 135;
                                iT3 = iT3;
                            } else if (iT2 == 127) {
                                int iT4 = rd50Var2.t();
                                if (iT4 == 21) {
                                    iT3 = iT3;
                                    i4 = iX;
                                    i10 = 172;
                                } else if (iT4 == 14) {
                                    i10 = 136;
                                    i4 = iX;
                                } else if (iT4 == 33) {
                                    iT3 = iT3;
                                    i4 = iX;
                                    i10 = 139;
                                } else {
                                    i4 = iX;
                                }
                            } else if (iT2 == 123) {
                                iT3 = iT3;
                                i4 = iX;
                                i10 = 138;
                            } else if (iT2 == 10) {
                                strTrim = rd50Var2.b(3, StandardCharsets.UTF_8).trim();
                                iT = rd50Var2.t();
                                i4 = iX;
                            } else {
                                i4 = iX;
                                int i12 = 3;
                                if (iT2 == 89) {
                                    ArrayList arrayList2 = new ArrayList();
                                    while (rd50Var2.b < iT3) {
                                        String strTrim2 = rd50Var2.b(i12, StandardCharsets.UTF_8).trim();
                                        rd50Var2.t();
                                        int i13 = iT3;
                                        byte[] bArr = new byte[4];
                                        rd50Var2.f(bArr, 0, 4);
                                        arrayList2.add(new qz30(strTrim2, bArr));
                                        i12 = 3;
                                        iT3 = i13;
                                    }
                                    iT3 = iT3;
                                    arrayList = arrayList2;
                                    i10 = 89;
                                } else {
                                    iT3 = iT3;
                                    if (iT2 == 111) {
                                        i10 = 257;
                                    }
                                }
                            }
                            rd50Var2.k(iT3 - rd50Var2.b);
                            xb4Var2 = xb4Var;
                            iN = i11;
                            iX = i4;
                        }
                    }
                }
                int i14 = iN;
                int i15 = iX;
                rd50Var2.j(i9);
                t040 t040Var = new t040(i10, strTrim, iT, arrayList, Arrays.copyOfRange(rd50Var2.a, i8, i9));
                String str = strTrim;
                if (iV == 6 || iV == 5) {
                    iV = i10;
                }
                int i16 = i14 - (iV3 + 5);
                if (sparseBooleanArray.get(iV2)) {
                    i = 0;
                    i15 = i15;
                    i2 = 3;
                    i3 = 13;
                    c = '\f';
                } else {
                    ptr ptrVar = pz30Var.d;
                    if (iV != 2) {
                        i2 = 3;
                        if (iV != 3) {
                            if (iV != 4) {
                                if (iV != 21) {
                                    if (iV == 27) {
                                        iV2 = iV2;
                                        i15 = i15;
                                        i = 0;
                                        i3 = 13;
                                        c = '\f';
                                        jz30Var = new jz30(new cz30(new mxt(ptrVar.b(t040Var))));
                                    } else if (iV == 36) {
                                        iV2 = iV2;
                                        i15 = i15;
                                        i = 0;
                                        i3 = 13;
                                        c = '\f';
                                        jz30Var = new jz30(new bhf(new mxt(ptrVar.b(t040Var))));
                                    } else if (iV == 45) {
                                        i = 0;
                                        i3 = 13;
                                        c = '\f';
                                        jz30Var3 = new jz30(new vcl((byte) 1));
                                    } else if (iV != 89) {
                                        if (iV == 172) {
                                            iV2 = iV2;
                                            i = 0;
                                            i3 = 13;
                                            c = '\f';
                                            jz30Var2 = new jz30(new wy30((byte) 1, t040Var.w(), str, "video/mp2t"));
                                        } else if (iV == 257) {
                                            iV2 = iV2;
                                            i = 0;
                                            i3 = 13;
                                            c = '\f';
                                            jz30Var2 = new oz30(new tnt("application/vnd.dvb.ait"));
                                        } else if (iV == 128) {
                                            i = 0;
                                            i3 = 13;
                                            c = '\f';
                                        } else if (iV == 129) {
                                            iV2 = iV2;
                                            i = 0;
                                            i3 = 13;
                                            c = '\f';
                                            jz30Var2 = new jz30(new wy30((byte) 0, t040Var.w(), str, "video/mp2t"));
                                        } else if (iV == 138) {
                                            iV2 = iV2;
                                            i = 0;
                                            i3 = 13;
                                            c = '\f';
                                            jz30Var2 = new jz30(new yy30(str, t040Var.w(), 4096));
                                        } else if (iV != 139) {
                                            switch (iV) {
                                                case 15:
                                                    i3 = 13;
                                                    c = '\f';
                                                    i = 0;
                                                    jz30Var2 = new jz30(new ev(false, str, t040Var.w(), "video/mp2t", (byte) 1));
                                                    iV2 = iV2;
                                                    break;
                                                case 16:
                                                    z = true;
                                                    jz30Var4 = new jz30(new wgf(new g620(ptrVar.b(t040Var))));
                                                    jz30Var2 = jz30Var4;
                                                    iV2 = iV2;
                                                    i = 0;
                                                    i3 = 13;
                                                    c = '\f';
                                                    break;
                                                case 17:
                                                    z = true;
                                                    jz30Var4 = new jz30(new vqh(str, t040Var.w(), (byte) 1));
                                                    jz30Var2 = jz30Var4;
                                                    iV2 = iV2;
                                                    i = 0;
                                                    i3 = 13;
                                                    c = '\f';
                                                    break;
                                                default:
                                                    switch (iV) {
                                                        case 134:
                                                            jz30Var2 = new oz30(new tnt("application/x-scte35"));
                                                            i = 0;
                                                            i3 = 13;
                                                            c = '\f';
                                                            break;
                                                        case 135:
                                                            iV2 = iV2;
                                                            i = 0;
                                                            i3 = 13;
                                                            c = '\f';
                                                            jz30Var2 = new jz30(new wy30((byte) 0, t040Var.w(), str, "video/mp2t"));
                                                            break;
                                                        case SyslogConstants.LOG_LOCAL1 /* 136 */:
                                                            iV2 = iV2;
                                                            i = 0;
                                                            i3 = 13;
                                                            c = '\f';
                                                            jz30Var2 = new jz30(new yy30(str, t040Var.w(), 4096));
                                                            break;
                                                        default:
                                                            jz30Var2 = null;
                                                            i = 0;
                                                            i3 = 13;
                                                            c = '\f';
                                                            break;
                                                    }
                                                    break;
                                            }
                                        } else {
                                            iV2 = iV2;
                                            i = 0;
                                            i3 = 13;
                                            c = '\f';
                                            jz30Var2 = new jz30(new yy30(str, t040Var.w(), 5408));
                                        }
                                        i2 = 3;
                                    } else {
                                        iV2 = iV2;
                                        i15 = i15;
                                        i = 0;
                                        i3 = 13;
                                        c = '\f';
                                        i2 = 3;
                                        jz30Var2 = new jz30(new pv9((List) t040Var.c, (byte) 3));
                                    }
                                    jz30Var2 = jz30Var;
                                } else {
                                    i = 0;
                                    i3 = 13;
                                    c = '\f';
                                    jz30Var3 = new jz30(new pv9((byte) 4));
                                }
                                jz30Var2 = jz30Var3;
                            } else {
                                i = 0;
                                b = 1;
                                i3 = 13;
                                c = '\f';
                            }
                            sparseIntArray.put(iV2, iV2);
                            sparseArray.put(iV2, jz30Var2);
                        } else {
                            i = 0;
                            b = 1;
                            i3 = 13;
                            c = '\f';
                        }
                        jz30Var2 = new jz30(new tcl(b, t040Var.w(), str, "video/mp2t"));
                        sparseIntArray.put(iV2, iV2);
                        sparseArray.put(iV2, jz30Var2);
                    } else {
                        i = 0;
                        i2 = 3;
                        i3 = 13;
                        c = '\f';
                    }
                    jz30Var = new jz30(new az30(new g620(ptrVar.b(t040Var)), "video/mp2t"));
                    jz30Var2 = jz30Var;
                    sparseIntArray.put(iV2, iV2);
                    sparseArray.put(iV2, jz30Var2);
                }
                rd50Var2 = rd50Var;
                iX = i15;
                i6 = i2;
                iN = i16;
                i5 = i;
                i7 = i3;
                xb4Var2 = xb4Var;
            }
            int i17 = iX;
            int size = sparseIntArray.size();
            while (i5 < size) {
                int iKeyAt = sparseIntArray.keyAt(i5);
                int iValueAt = sparseIntArray.valueAt(i5);
                sparseBooleanArray.put(iKeyAt, true);
                pz30Var.h.put(iValueAt, true);
                tz30 tz30Var = (tz30) sparseArray.valueAt(i5);
                if (tz30Var != null) {
                    tz30Var.e(uh50Var, pz30Var.k, new a010(i17, iKeyAt, (byte) 1, 8192));
                    sparseArray2.put(iValueAt, tz30Var);
                }
                i5++;
            }
            sparseArray2.remove(this.c);
            pz30Var.k.u();
            pz30Var.l = true;
        }
    }

    public void f(ArrayList arrayList) {
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            enl enlVar = (enl) it.next();
            if (enlVar != null) {
                c(enlVar);
            }
        }
    }

    public void g(double d, float f) {
        int length = ((float[]) this.e).length + 1;
        int iBinarySearch = Arrays.binarySearch((double[]) this.f, d);
        if (iBinarySearch < 0) {
            iBinarySearch = (-iBinarySearch) - 1;
        }
        this.f = Arrays.copyOf((double[]) this.f, length);
        this.e = Arrays.copyOf((float[]) this.e, length);
        this.g = new double[length];
        double[] dArr = (double[]) this.f;
        System.arraycopy(dArr, iBinarySearch, dArr, iBinarySearch + 1, (length - iBinarySearch) - 1);
        ((double[]) this.f)[iBinarySearch] = d;
        ((float[]) this.e)[iBinarySearch] = f;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0053  */
    /* JADX WARN: Code duplicated, block: B:72:0x015b  */
    public y620 i(pj00 pj00Var) {
        id20 id20VarO;
        double dA;
        vg9 vg9Var;
        vg9 vg9Var2;
        vg9 vg9Var3;
        vg9 vg9Var4;
        double d;
        vg9 vg9Var5;
        s920 s920Var = (s920) this.e;
        aj3 aj3Var = (aj3) this.g;
        oig oigVar = (oig) CollectionsKt.f0(aj3Var);
        if (oigVar == null) {
            return null;
        }
        List listC = pj00Var.c(8, oigVar);
        if (listC.isEmpty()) {
            this.d = null;
            return null;
        }
        if (aj3Var.b.d < 2 || ((oig) CollectionsKt.d0(aj3Var)).b.c().v(((oig) CollectionsKt.U(aj3Var)).b.c()).m() < s920Var.a) {
            id20VarO = null;
        } else {
            List listV0 = CollectionsKt.V0(aj3Var);
            id20 id20Var = new id20(3, new double[]{0.0d, 0.0d, 0.0d});
            int i = 0;
            for (Object obj : listV0) {
                int i2 = i + 1;
                if (i < 0) {
                    iz4.p();
                    throw null;
                }
                Pair pair = (Pair) obj;
                id20Var = id20Var.x(((oig) pair.c).b.c().v(((oig) pair.b).b.c()).g(Integer.valueOf(i2)));
                i = i2;
            }
            if (id20Var.m() >= 0.1d) {
                id20VarO = id20Var.o();
            } else {
                id20VarO = null;
            }
        }
        if (id20VarO == null) {
            r920 r920Var = (r920) this.d;
            id20VarO = r920Var != null ? r920Var.d : null;
        }
        avm avmVar = (avm) CollectionsKt.U(listC);
        Iterator it = listC.iterator();
        double d2 = Double.NEGATIVE_INFINITY;
        while (true) {
            double dK = 1.0d;
            if (!it.hasNext()) {
                break;
            }
            avm avmVar2 = (avm) it.next();
            double dK2 = id20VarO == null ? 1.0d : ((kd20) avmVar2.a.g.getValue()).k(id20VarO);
            Iterator it2 = it;
            double dExp = Math.exp(-Math.pow(avmVar2.c / 15.0d, 2.0d));
            r920 r920Var2 = (r920) this.d;
            int i3 = avmVar2.e - (r920Var2 != null ? r920Var2.b : 0);
            double direction = (r920Var2 == null || (vg9Var5 = r920Var2.e) == null) ? 1.0d : vg9Var5.getDirection();
            if (i3 == 0) {
                r920 r920Var3 = (r920) this.d;
                double d3 = r920Var3 != null ? r920Var3.c : 0.0d;
                double d4 = direction;
                double d5 = avmVar2.d;
                double d6 = d5 - d3;
                if ((d4 > 0.0d && d5 >= 1.0d) || (d4 < 0.0d && d5 <= 0.0d)) {
                    d = 1.0d;
                } else if ((d6 >= 0.0d) == (d4 >= 0.0d)) {
                    d = 0.0d;
                } else {
                    d = 0.5d;
                }
            } else {
                double d7 = direction;
                if (Math.abs(i3) == 1) {
                    if ((((double) i3) >= 0.0d) == (d7 >= 0.0d)) {
                        d = 0.0d;
                    }
                }
                d = 0.5d;
            }
            double dA2 = phd.a(1.0d, d, 0.7d, 0.3d);
            double d8 = (((dK2 + 1.0d) / 2.0d) * 0.5d) + 0.5d;
            r920 r920Var4 = (r920) this.d;
            if (r920Var4 != null) {
                if (dA2 >= 1.0d) {
                    r920Var4 = null;
                }
                if (r920Var4 != null) {
                    dK = (((((kd20) r920Var4.a.g.getValue()).k((kd20) avmVar2.a.g.getValue()) + 1.0d) / 2.0d) * 0.5d) + 0.5d;
                }
            }
            double d9 = dA2 * dExp * d8 * dK;
            if (d9 > d2) {
                d2 = d9;
                avmVar = avmVar2;
            }
            it = it2;
        }
        aj3 aj3Var2 = (aj3) this.f;
        x42 x42Var = aj3Var2.b;
        q920 q920Var = (q920) CollectionsKt.f0(aj3Var2);
        avm avmVar3 = q920Var != null ? q920Var.b : null;
        int i4 = avmVar3 != null ? avmVar3.e : 0;
        if (avmVar3 == null) {
            dA = Double.MAX_VALUE;
        } else {
            double d10 = avmVar3.d;
            int i5 = avmVar3.e;
            int i6 = avmVar.e;
            double d11 = avmVar.a.c;
            double d12 = avmVar.d;
            if (i5 == i6) {
                dA = Math.abs(d12 - d10) * d11;
            } else {
                double d13 = avmVar3.a.c;
                dA = i6 > i5 ? (d11 * d12) + ((1.0d - d10) * d13) : phd.a(1.0d, d12, d11, d13 * d10);
            }
        }
        if (dA >= 3.5d) {
            int i7 = avmVar.e;
            if (i7 > i4) {
                vg9Var4 = vg9.Forward;
            } else if (i7 < i4) {
                vg9Var4 = vg9.Backward;
            } else {
                double d14 = avmVar.d - (avmVar3 != null ? avmVar3.d : 0.0d);
                vg9Var4 = d14 > 0.0d ? vg9.Forward : d14 < 0.0d ? vg9.Backward : null;
            }
            if (vg9Var4 != null) {
                q920 q920Var2 = new q920(vg9Var4, avmVar);
                if (x42Var.d == 5) {
                    x42Var.removeFirst();
                }
                x42Var.addLast(q920Var2);
            }
        }
        r920 r920Var5 = (r920) this.d;
        if (r920Var5 == null || (vg9Var = r920Var5.e) == null) {
            vg9Var = vg9.Forward;
        }
        q920 q920Var3 = (q920) CollectionsKt.firstOrNull(aj3Var2);
        vg9 vg9Var6 = q920Var3 != null ? q920Var3.a : null;
        if (x42Var.isEmpty()) {
            q920 q920Var4 = (q920) CollectionsKt.f0(aj3Var2);
            vg9Var3 = (q920Var4 != null || (vg9Var2 = q920Var4.a) == null) ? vg9Var : vg9Var2;
        } else {
            Iterator<E> it3 = x42Var.iterator();
            while (true) {
                if (!it3.hasNext()) {
                    q920 q920Var5 = (q920) CollectionsKt.f0(aj3Var2);
                    if (q920Var5 != null) {
                    }
                } else if (((q920) it3.next()).a == vg9Var6) {
                }
            }
        }
        qbv qbvVar = avmVar.a;
        qbv qbvVar2 = avmVar.a;
        this.d = new r920(qbvVar, avmVar.e, avmVar.d, id20VarO, vg9Var3);
        return new y620(pj00Var.a(qbvVar2, avmVar.d), qbvVar2, avmVar.d, vg9Var3, avmVar.c, oigVar);
    }

    public enl j(int i) {
        return m(i, (unl) this.e, null, false);
    }

    public enl k(String str) {
        if (str == null || StringsKt.T(str)) {
            return null;
        }
        return l(str, true);
    }

    public enl l(String str, boolean z) {
        Object next;
        unl unlVar;
        enl enlVar;
        str.getClass();
        Iterator it = vlv.b(new s3((yvw) this.f, (byte) 3)).iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            enlVar = (enl) next;
            if (c.n((String) enlVar.c.e, str, false)) {
                break;
            }
        } while (enlVar.c.j(str) == null);
        enl enlVar2 = (enl) next;
        if (enlVar2 != null) {
            return enlVar2;
        }
        if (!z || (unlVar = ((unl) this.e).d) == null) {
            return null;
        }
        return unlVar.h.k(str);
    }

    public enl m(int i, enl enlVar, enl enlVar2, boolean z) {
        unl unlVar = (unl) this.e;
        yvw yvwVar = (yvw) this.f;
        enl enlVarM = (enl) ut3.h0(yvwVar, i);
        if (enlVar2 != null) {
            if (Intrinsics.f(enlVarM, enlVar2) && Intrinsics.f(enlVarM.d, enlVar2.d)) {
                return enlVarM;
            }
            enlVarM = null;
        } else if (enlVarM != null) {
            return enlVarM;
        }
        if (z) {
            Iterator it = vlv.b(new s3(yvwVar, (byte) 3)).iterator();
            do {
                if (!it.hasNext()) {
                    enlVarM = null;
                    break;
                }
                enl enlVar3 = (enl) it.next();
                enlVarM = (!(enlVar3 instanceof unl) || enlVar3.equals(enlVar)) ? null : ((unl) enlVar3).h.m(i, unlVar, enlVar2, true);
            } while (enlVarM == null);
        }
        if (enlVarM != null) {
            return enlVarM;
        }
        unl unlVar2 = unlVar.d;
        if (unlVar2 == null || unlVar2.equals(enlVar)) {
            return null;
        }
        unl unlVar3 = unlVar.d;
        unlVar3.getClass();
        return unlVar3.h.m(i, unlVar, enlVar2, z);
    }

    public int n(String str) throws GlUtil$GlException {
        int iGlGetAttribLocation = GLES20.glGetAttribLocation(this.c, str);
        GLES20.glEnableVertexAttribArray(iGlGetAttribLocation);
        j62.C();
        return iGlGetAttribLocation;
    }

    @Override // defpackage.z310
    public t310 o(zns znsVar) {
        znsVar.getClass();
        fyh fyhVar = (fyh) ((ccj) this.d).invoke(znsVar);
        return fyhVar != null ? fyhVar : ((z310) ((opv) this.e).c).o(znsVar);
    }

    public String p(String str) {
        str.getClass();
        return ((unl) this.e).c.g != 0 ? str : "the root navigation";
    }

    public yvw q() {
        return (yvw) this.f;
    }

    public String r() {
        String strValueOf = (String) this.g;
        if (strValueOf == null) {
            strValueOf = (String) this.d;
            if (strValueOf == null) {
                strValueOf = String.valueOf(this.c);
            }
            this.g = strValueOf;
        }
        strValueOf.getClass();
        return strValueOf;
    }

    public int s() {
        return this.c;
    }

    public String t() {
        return (String) this.g;
    }

    public String toString() {
        switch (this.b) {
            case 6:
                return "pos =" + Arrays.toString((double[]) this.f) + " period=" + Arrays.toString((float[]) this.e);
            default:
                return super.toString();
        }
    }

    public int u() {
        return this.c;
    }

    public String v() {
        return (String) this.d;
    }

    public boolean w(zez zezVar, int i) {
        return Objects.equals(((x1t[]) this.e)[i], ((x1t[]) zezVar.e)[i]) && Objects.equals(((x2b[]) this.f)[i], ((x2b[]) zezVar.f)[i]);
    }

    public boolean x(int i) {
        return ((x1t[]) this.e)[i] != null;
    }

    public wnl y() {
        return new wnl(this);
    }

    public cnl z(cnl cnlVar, c9j c9jVar) {
        return A(cnlVar, c9jVar, false, (unl) this.e);
    }

    @Override // defpackage.s9v
    public void b(pvy pvyVar, e7c e7cVar, a010 a010Var) {
    }

    @Override // defpackage.nz30
    public void e(uh50 uh50Var, es30 es30Var, a010 a010Var) {
    }

    public zez(eq20 eq20Var, vo30 vo30Var, byte[] bArr, eig[] eigVarArr, int i) {
        this.b = (byte) 9;
        this.e = eq20Var;
        this.f = vo30Var;
        this.g = bArr;
        this.d = eigVarArr;
        this.c = i;
    }

    public zez(mxt mxtVar) {
        this.b = (byte) 11;
        ArrayList arrayList = (ArrayList) mxtVar.c;
        int size = arrayList.size();
        this.e = (String[]) ((ArrayList) mxtVar.b).toArray(new String[size]);
        int size2 = arrayList.size();
        double[] dArr = new double[size2];
        for (int i = 0; i < size2; i++) {
            dArr[i] = ((Double) arrayList.get(i)).doubleValue();
        }
        this.f = dArr;
        ArrayList arrayList2 = (ArrayList) mxtVar.d;
        int size3 = arrayList2.size();
        double[] dArr2 = new double[size3];
        for (int i2 = 0; i2 < size3; i2++) {
            dArr2[i2] = ((Double) arrayList2.get(i2)).doubleValue();
        }
        this.g = dArr2;
        this.d = new int[size];
        this.c = 0;
    }

    public zez(pz30 pz30Var, int i) {
        this.b = (byte) 10;
        this.d = pz30Var;
        this.e = new xb4(new byte[5], 5, (byte) 4);
        this.f = new SparseArray();
        this.g = new SparseIntArray();
        this.c = i;
    }

    public zez(xt60[] xt60VarArr, b670[] b670VarArr, zm40 zm40Var, c670 c670Var) {
        this.b = (byte) 1;
        int length = xt60VarArr.length;
        i150.d(length == b670VarArr.length);
        this.e = xt60VarArr;
        this.f = (b670[]) b670VarArr.clone();
        this.g = zm40Var;
        this.d = c670Var;
        this.c = length;
    }

    public zez(s920 s920Var) {
        this.b = (byte) 8;
        this.e = s920Var;
        x42 x42Var = new x42(5);
        Iterator it = ixr.l(0, 5).iterator();
        while (((oug) it).d) {
            ((hug) it).nextInt();
            x42Var.addLast(new q920(vg9.Forward, null));
        }
        Unit unit = Unit.a;
        this.f = new aj3(x42Var);
        this.g = new aj3(new x42(5));
    }

    public zez(ofy ofyVar, g4y g4yVar) {
        this.b = (byte) 2;
        ofyVar.getClass();
        g4yVar.getClass();
        this.e = ofyVar;
        this.f = g4yVar;
    }

    public zez(unl unlVar) {
        this.b = (byte) 5;
        this.e = unlVar;
        this.f = new yvw(0);
    }

    public zez(opv opvVar, eh8 eh8Var, b7h b7hVar, int i) {
        this.b = (byte) 4;
        opvVar.getClass();
        b7hVar.getClass();
        this.e = opvVar;
        this.f = eh8Var;
        this.c = i;
        ArrayList typeParameters = b7hVar.getTypeParameters();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator it = typeParameters.iterator();
        int i2 = 0;
        while (it.hasNext()) {
            linkedHashMap.put(it.next(), Integer.valueOf(i2));
            i2++;
        }
        this.g = linkedHashMap;
        this.d = ((fcj) ((b00) ((opv) this.e).b).a).c(new c1(this, (byte) 19));
    }

    public zez(x1t[] x1tVarArr, x2b[] x2bVarArr, lfz lfzVar, Object obj) {
        this.b = (byte) 0;
        ln1.w(x1tVarArr.length == x2bVarArr.length);
        this.e = x1tVarArr;
        this.f = (x2b[]) x2bVarArr.clone();
        this.g = lfzVar;
        this.d = obj;
        this.c = x1tVarArr.length;
    }

    public /* synthetic */ zez() {
        this.b = (byte) 6;
    }

    public zez(yz00 yz00Var, int i) {
        this.b = (byte) 7;
        this.d = yz00Var;
        this.e = new xb4(new byte[5], 5, (byte) 1);
        this.f = new SparseArray();
        this.g = new SparseIntArray();
        this.c = i;
    }
}
