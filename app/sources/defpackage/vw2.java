package defpackage;

import androidx.media3.common.ParserException;
import com.google.android.gms.internal.ads.zzaz;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class vw2 {
    public final ArrayList a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public final int f;
    public final int g;
    public final int h;
    public final int i;
    public final int j;
    public final float k;
    public final String l;

    public /* synthetic */ vw2(ArrayList arrayList, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, float f, String str) {
        this.a = arrayList;
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.e = i4;
        this.f = i5;
        this.g = i6;
        this.h = i7;
        this.i = i8;
        this.j = i9;
        this.k = f;
        this.l = str;
    }

    public static vw2 a(lop lopVar) {
        String str;
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        float f;
        int i7;
        int i8;
        try {
            lopVar.N(4);
            int iZ = (lopVar.z() & 3) + 1;
            if (iZ == 3) {
                throw new IllegalStateException();
            }
            ArrayList arrayList = new ArrayList();
            int iZ2 = lopVar.z() & 31;
            for (int i9 = 0; i9 < iZ2; i9++) {
                int iG = lopVar.G();
                int i10 = lopVar.b;
                lopVar.N(iG);
                byte[] bArr = lopVar.a;
                byte[] bArr2 = new byte[iG + 4];
                System.arraycopy(gs4.a, 0, bArr2, 0, 4);
                System.arraycopy(bArr, i10, bArr2, 4, iG);
                arrayList.add(bArr2);
            }
            int iZ3 = lopVar.z();
            for (int i11 = 0; i11 < iZ3; i11++) {
                int iG2 = lopVar.G();
                int i12 = lopVar.b;
                lopVar.N(iG2);
                byte[] bArr3 = lopVar.a;
                byte[] bArr4 = new byte[iG2 + 4];
                System.arraycopy(gs4.a, 0, bArr4, 0, 4);
                System.arraycopy(bArr3, i12, bArr4, 4, iG2);
                arrayList.add(bArr4);
            }
            if (iZ2 > 0) {
                bkl bklVarN = kf60.N((byte[]) arrayList.get(0), 4, ((byte[]) arrayList.get(0)).length);
                int i13 = bklVarN.e;
                int i14 = bklVarN.f;
                int i15 = bklVarN.h + 8;
                int i16 = bklVarN.i + 8;
                int i17 = bklVarN.p;
                int i18 = bklVarN.q;
                int i19 = bklVarN.r;
                int i20 = bklVarN.s;
                float f2 = bklVarN.g;
                int i21 = bklVarN.a;
                int i22 = bklVarN.b;
                int i23 = bklVarN.c;
                byte[] bArr5 = gs4.a;
                str = String.format("avc1.%02X%02X%02X", Integer.valueOf(i21), Integer.valueOf(i22), Integer.valueOf(i23));
                i4 = i18;
                i5 = i19;
                i6 = i20;
                f = f2;
                i2 = i14;
                i3 = i15;
                i7 = i16;
                i8 = i17;
                i = i13;
            } else {
                str = null;
                i = -1;
                i2 = -1;
                i3 = -1;
                i4 = -1;
                i5 = -1;
                i6 = 16;
                f = 1.0f;
                i7 = -1;
                i8 = -1;
            }
            return new vw2(arrayList, iZ, i, i2, i3, i7, i8, i4, i5, i6, f, str);
        } catch (ArrayIndexOutOfBoundsException e) {
            throw ParserException.a("Error parsing AVC config", e);
        }
    }

    public static vw2 b(rd50 rd50Var) {
        String str;
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        float f;
        int i7;
        int i8;
        try {
            rd50Var.k(4);
            int iT = (rd50Var.t() & 3) + 1;
            if (iT == 3) {
                throw new IllegalStateException();
            }
            ArrayList arrayList = new ArrayList();
            int iT2 = rd50Var.t() & 31;
            for (int i9 = 0; i9 < iT2; i9++) {
                int iX = rd50Var.x();
                int i10 = rd50Var.b;
                rd50Var.k(iX);
                byte[] bArr = rd50Var.a;
                byte[] bArr2 = i250.a;
                byte[] bArr3 = new byte[iX + 4];
                System.arraycopy(i250.a, 0, bArr3, 0, 4);
                System.arraycopy(bArr, i10, bArr3, 4, iX);
                arrayList.add(bArr3);
            }
            int iT3 = rd50Var.t();
            for (int i11 = 0; i11 < iT3; i11++) {
                int iX2 = rd50Var.x();
                int i12 = rd50Var.b;
                rd50Var.k(iX2);
                byte[] bArr4 = rd50Var.a;
                byte[] bArr5 = i250.a;
                byte[] bArr6 = new byte[iX2 + 4];
                System.arraycopy(i250.a, 0, bArr6, 0, 4);
                System.arraycopy(bArr4, i12, bArr6, 4, iX2);
                arrayList.add(bArr6);
            }
            if (iT2 > 0) {
                tq50 tq50VarO = cm60.O((byte[]) arrayList.get(0), 5, ((byte[]) arrayList.get(0)).length);
                int i13 = tq50VarO.e;
                int i14 = tq50VarO.f;
                int i15 = tq50VarO.h + 8;
                int i16 = tq50VarO.i + 8;
                int i17 = tq50VarO.j;
                int i18 = tq50VarO.k;
                int i19 = tq50VarO.l;
                int i20 = tq50VarO.m;
                float f2 = tq50VarO.g;
                int i21 = tq50VarO.a;
                int i22 = tq50VarO.b;
                int i23 = tq50VarO.c;
                byte[] bArr7 = i250.a;
                str = String.format("avc1.%02X%02X%02X", Integer.valueOf(i21), Integer.valueOf(i22), Integer.valueOf(i23));
                i4 = i18;
                i5 = i19;
                i6 = i20;
                f = f2;
                i2 = i14;
                i3 = i15;
                i7 = i16;
                i8 = i17;
                i = i13;
            } else {
                str = null;
                i = -1;
                i2 = -1;
                i3 = -1;
                i4 = -1;
                i5 = -1;
                i6 = 16;
                f = 1.0f;
                i7 = -1;
                i8 = -1;
            }
            return new vw2(arrayList, iT, i, i2, i3, i7, i8, i4, i5, i6, f, str);
        } catch (ArrayIndexOutOfBoundsException e) {
            throw zzaz.a(e, "Error parsing AVC config");
        }
    }
}
