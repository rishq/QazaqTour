package defpackage;

import androidx.media3.common.ParserException;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class lpf {
    public final List a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public final int f;
    public final int g;
    public final int h;
    public final int i;
    public final int j;
    public final int k;
    public final float l;
    public final int m;
    public final String n;
    public final zdk o;

    public lpf(List list, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, float f, int i11, String str, zdk zdkVar) {
        this.a = list;
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.e = i4;
        this.f = i5;
        this.g = i6;
        this.h = i7;
        this.i = i8;
        this.j = i9;
        this.k = i10;
        this.l = f;
        this.m = i11;
        this.n = str;
        this.o = zdkVar;
    }

    public static lpf a(lop lopVar, boolean z, zdk zdkVar) {
        boolean z2;
        ad2 ad2VarK;
        int i = 4;
        try {
            if (z) {
                lopVar.N(4);
            } else {
                lopVar.N(21);
            }
            int iZ = lopVar.z() & 3;
            int iZ2 = lopVar.z();
            int i2 = lopVar.b;
            int i3 = 0;
            int i4 = 0;
            int i5 = 0;
            while (true) {
                z2 = true;
                if (i4 >= iZ2) {
                    break;
                }
                lopVar.N(1);
                int iG = lopVar.G();
                for (int i6 = 0; i6 < iG; i6++) {
                    int iG2 = lopVar.G();
                    i5 += iG2 + 4;
                    lopVar.N(iG2);
                }
                i4++;
            }
            lopVar.M(i2);
            byte[] bArr = new byte[i5];
            zdk zdkVar2 = zdkVar;
            int i7 = -1;
            int i8 = -1;
            int i9 = -1;
            int i10 = -1;
            int i11 = -1;
            int i12 = -1;
            int i13 = -1;
            int i14 = -1;
            int i15 = -1;
            int i16 = -1;
            float f = 1.0f;
            String strA = null;
            int i17 = 0;
            int i18 = 0;
            while (i17 < iZ2) {
                int iZ3 = lopVar.z() & 63;
                int iG3 = lopVar.G();
                int i19 = i3;
                zdk zdkVarM = zdkVar2;
                while (i19 < iG3) {
                    boolean z3 = z2;
                    int iG4 = lopVar.G();
                    int i20 = iZ;
                    System.arraycopy(kf60.k, i3, bArr, i18, i);
                    int i21 = i18 + 4;
                    System.arraycopy(lopVar.a, lopVar.b, bArr, i21, iG4);
                    if (iZ3 == 32 && i19 == 0) {
                        zdkVarM = kf60.M(bArr, i21, i21 + iG4);
                    } else {
                        if (iZ3 == 33 && i19 == 0) {
                            yjl yjlVarL = kf60.L(bArr, i21, i21 + iG4, zdkVarM);
                            i7 = yjlVarL.a + 1;
                            i8 = yjlVarL.g;
                            int i22 = yjlVarL.h;
                            i10 = yjlVarL.c + 8;
                            i11 = yjlVarL.d + 8;
                            int i23 = yjlVarL.k;
                            i9 = i22;
                            int i24 = yjlVarL.l;
                            int i25 = yjlVarL.m;
                            float f2 = yjlVarL.i;
                            int i26 = yjlVarL.j;
                            wjl wjlVar = yjlVarL.b;
                            if (wjlVar != null) {
                                strA = gs4.a(wjlVar.a, wjlVar.b, wjlVar.c, wjlVar.d, wjlVar.e, wjlVar.f);
                            }
                            i16 = i26;
                            f = f2;
                            i14 = i25;
                            i13 = i24;
                            i12 = i23;
                        } else if (iZ3 == 39 && i19 == 0 && (ad2VarK = kf60.K(bArr, i21, i21 + iG4)) != null && zdkVarM != null) {
                            i3 = 0;
                            i15 = ad2VarK.c == ((vjl) ((sfg) zdkVarM.b).get(0)).b ? 4 : 5;
                        }
                        i3 = 0;
                    }
                    i18 = i21 + iG4;
                    lopVar.N(iG4);
                    i19++;
                    z2 = z3;
                    iZ = i20;
                    i = 4;
                }
                i17++;
                zdkVar2 = zdkVarM;
                i = 4;
            }
            return new lpf(i5 == 0 ? Collections.EMPTY_LIST : Collections.singletonList(bArr), iZ + 1, i7, i8, i9, i10, i11, i12, i13, i14, i15, f, i16, strA, zdkVar2);
        } catch (ArrayIndexOutOfBoundsException e) {
            throw ParserException.a("Error parsing".concat(z ? "L-HEVC config" : "HEVC config"), e);
        }
    }
}
