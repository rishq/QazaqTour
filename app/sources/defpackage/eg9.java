package defpackage;

import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.text.style.TypefaceSpan;
import android.text.style.UnderlineSpan;
import ch.qos.logback.classic.Level;
import io.netty.handler.codec.http.HttpConstants;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class eg9 implements kox, kx30 {
    public static final String i = new String("FIXED_DIMENSION");
    public static final String j = new String("WRAP_DIMENSION");
    public static final String k = new String("SPREAD_DIMENSION");
    public static final String l = new String("PARENT_DIMENSION");
    public static final String m = new String("PERCENT_DIMENSION");
    public static final String n = new String("RATIO_DIMENSION");
    public boolean b;
    public int c;
    public int d;
    public String e;
    public float f;
    public int g;
    public Object h;

    public eg9(List list, byte b) {
        boolean z;
        switch (b) {
            case 2:
                this.h = new rd50();
                if (list.size() == 1 && (((byte[]) list.get(0)).length == 48 || ((byte[]) list.get(0)).length == 53)) {
                    byte[] bArr = (byte[]) list.get(0);
                    this.c = bArr[24];
                    this.d = ((bArr[26] & 255) << 24) | ((bArr[27] & 255) << 16) | ((bArr[28] & 255) << 8) | (bArr[29] & 255);
                    this.e = true != "Serif".equals(new String(bArr, 43, bArr.length + (-43), StandardCharsets.UTF_8)) ? "sans-serif" : "serif";
                    int i2 = bArr[25] * 20;
                    this.g = i2;
                    z = (bArr[0] & HttpConstants.SP) != 0;
                    this.b = z;
                    if (!z) {
                        this.f = 0.85f;
                    } else {
                        this.f = Math.max(0.0f, Math.min(((bArr[11] & 255) | ((bArr[10] & 255) << 8)) / i2, 0.95f));
                    }
                } else {
                    this.c = 0;
                    this.d = -1;
                    this.e = "sans-serif";
                    this.b = false;
                    this.f = 0.85f;
                    this.g = -1;
                }
                break;
            default:
                this.h = new lop();
                if (list.size() == 1 && (((byte[]) list.get(0)).length == 48 || ((byte[]) list.get(0)).length == 53)) {
                    byte[] bArr2 = (byte[]) list.get(0);
                    this.c = bArr2[24];
                    this.d = ((bArr2[26] & 255) << 24) | ((bArr2[27] & 255) << 16) | ((bArr2[28] & 255) << 8) | (bArr2[29] & 255);
                    this.e = "Serif".equals(new String(bArr2, 43, bArr2.length - 43, StandardCharsets.UTF_8)) ? "serif" : "sans-serif";
                    int i3 = bArr2[25] * 20;
                    this.g = i3;
                    z = (bArr2[0] & HttpConstants.SP) != 0;
                    this.b = z;
                    if (!z) {
                        this.f = 0.85f;
                    } else {
                        this.f = va20.i(((bArr2[11] & 255) | ((bArr2[10] & 255) << 8)) / i3, 0.0f, 0.95f);
                    }
                } else {
                    this.c = 0;
                    this.d = -1;
                    this.e = "sans-serif";
                    this.b = false;
                    this.f = 0.85f;
                    this.g = -1;
                }
                break;
        }
    }

    public static void b(SpannableStringBuilder spannableStringBuilder, int i2, int i3, int i4, int i5, int i6) {
        if (i2 != i3) {
            spannableStringBuilder.setSpan(new ForegroundColorSpan((i2 >>> 8) | ((i2 & 255) << 24)), i4, i5, i6 | 33);
        }
    }

    public static void c(SpannableStringBuilder spannableStringBuilder, int i2, int i3, int i4, int i5, int i6) {
        if (i2 != i3) {
            int i7 = i6 | 33;
            boolean z = (i2 & 1) != 0;
            boolean z2 = (i2 & 2) != 0;
            if (z) {
                if (z2) {
                    spannableStringBuilder.setSpan(new StyleSpan(3), i4, i5, i7);
                } else {
                    spannableStringBuilder.setSpan(new StyleSpan(1), i4, i5, i7);
                }
            } else if (z2) {
                spannableStringBuilder.setSpan(new StyleSpan(2), i4, i5, i7);
            }
            boolean z3 = (i2 & 4) != 0;
            if (z3) {
                spannableStringBuilder.setSpan(new UnderlineSpan(), i4, i5, i7);
            }
            if (z3 || z || z2) {
                return;
            }
            spannableStringBuilder.setSpan(new StyleSpan(0), i4, i5, i7);
        }
    }

    public static eg9 d(int i2) {
        eg9 eg9Var = new eg9(i);
        eg9Var.h = null;
        eg9Var.g = i2;
        return eg9Var;
    }

    public static eg9 e(String str) {
        eg9 eg9Var = new eg9();
        eg9Var.c = 0;
        eg9Var.d = Integer.MAX_VALUE;
        eg9Var.f = 1.0f;
        eg9Var.g = 0;
        eg9Var.e = null;
        eg9Var.h = str;
        eg9Var.b = true;
        return eg9Var;
    }

    public static void f(SpannableStringBuilder spannableStringBuilder, int i2, int i3, int i4, int i5, int i6) {
        if (i2 != i3) {
            spannableStringBuilder.setSpan(new ForegroundColorSpan((i2 >>> 8) | ((i2 & 255) << 24)), i4, i5, i6 | 33);
        }
    }

    public static void h(SpannableStringBuilder spannableStringBuilder, int i2, int i3, int i4, int i5, int i6) {
        if (i2 != i3) {
            int i7 = i6 | 33;
            int i8 = i2 & 1;
            int i9 = i2 & 2;
            boolean z = true;
            if (i8 != 0) {
                if (i9 != 0) {
                    spannableStringBuilder.setSpan(new StyleSpan(3), i4, i5, i7);
                } else {
                    spannableStringBuilder.setSpan(new StyleSpan(1), i4, i5, i7);
                    z = false;
                }
            } else if (i9 != 0) {
                spannableStringBuilder.setSpan(new StyleSpan(2), i4, i5, i7);
            } else {
                z = false;
            }
            if ((i2 & 4) != 0) {
                spannableStringBuilder.setSpan(new UnderlineSpan(), i4, i5, i7);
            } else {
                if (i8 != 0 || z) {
                    return;
                }
                spannableStringBuilder.setSpan(new StyleSpan(0), i4, i5, i7);
            }
        }
    }

    public void a(w86 w86Var, int i2) {
        String str = this.e;
        if (str != null) {
            w86Var.L(str);
        }
        boolean z = this.b;
        String str2 = l;
        int i3 = 2;
        String str3 = m;
        String str4 = j;
        if (i2 == 0) {
            if (z) {
                w86Var.P(v86.MATCH_CONSTRAINT);
                String str5 = (String) this.h;
                if (str5 == str4) {
                    i3 = 1;
                } else if (str5 != str3) {
                    i3 = 0;
                }
                w86Var.Q(i3, this.c, this.d, this.f);
                return;
            }
            int i4 = this.c;
            if (i4 > 0) {
                if (i4 < 0) {
                    w86Var.d0 = 0;
                } else {
                    w86Var.d0 = i4;
                }
            }
            int i5 = this.d;
            if (i5 < Integer.MAX_VALUE) {
                w86Var.D[0] = i5;
            }
            String str6 = (String) this.h;
            if (str6 == str4) {
                w86Var.P(v86.WRAP_CONTENT);
                return;
            }
            if (str6 == str2) {
                w86Var.P(v86.MATCH_PARENT);
                return;
            } else {
                if (str6 == null) {
                    w86Var.P(v86.FIXED);
                    w86Var.T(this.g);
                    return;
                }
                return;
            }
        }
        if (z) {
            w86Var.R(v86.MATCH_CONSTRAINT);
            String str7 = (String) this.h;
            if (str7 == str4) {
                i3 = 1;
            } else if (str7 != str3) {
                i3 = 0;
            }
            w86Var.S(i3, this.c, this.d, this.f);
            return;
        }
        int i6 = this.c;
        if (i6 > 0) {
            if (i6 < 0) {
                w86Var.e0 = 0;
            } else {
                w86Var.e0 = i6;
            }
        }
        int i7 = this.d;
        if (i7 < Integer.MAX_VALUE) {
            w86Var.D[1] = i7;
        }
        String str8 = (String) this.h;
        if (str8 == str4) {
            w86Var.R(v86.WRAP_CONTENT);
            return;
        }
        if (str8 == str2) {
            w86Var.R(v86.MATCH_PARENT);
        } else if (str8 == null) {
            w86Var.R(v86.FIXED);
            w86Var.O(this.g);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.kx30
    public void g(int i2, int i3, v42 v42Var, byte[] bArr) {
        String strB;
        float f;
        int i4;
        rd50 rd50Var = (rd50) this.h;
        rd50Var.h(i2 + i3, bArr);
        rd50Var.j(i2);
        int i5 = 0;
        int i6 = 1;
        int i7 = 2;
        i150.d(rd50Var.n() >= 2);
        int iX = rd50Var.x();
        if (iX == 0) {
            strB = "";
        } else {
            int i8 = rd50Var.b;
            Charset charsetC = rd50Var.c();
            int i9 = rd50Var.b - i8;
            if (charsetC == null) {
                charsetC = StandardCharsets.UTF_8;
            }
            strB = rd50Var.b(iX - i9, charsetC);
        }
        if (strB.isEmpty()) {
            m160 m160Var = o160.c;
            v42Var.mo566a(new cx30(-9223372036854775807L, -9223372036854775807L, g260.f));
            return;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(strB);
        h(spannableStringBuilder, this.c, 0, 0, spannableStringBuilder.length(), 16711680);
        f(spannableStringBuilder, this.d, -1, 0, spannableStringBuilder.length(), 16711680);
        String str = this.e;
        int length = spannableStringBuilder.length();
        if (str != "sans-serif") {
            spannableStringBuilder.setSpan(new TypefaceSpan(str), 0, length, 16711713);
        }
        float fMax = this.f;
        while (rd50Var.n() >= 8) {
            int i10 = rd50Var.b;
            int iO = rd50Var.o();
            int iO2 = rd50Var.o();
            if (iO2 == 1937013100) {
                i150.d(rd50Var.n() >= i7 ? i6 : i5);
                int iX2 = rd50Var.x();
                int i11 = i5;
                while (i11 < iX2) {
                    i150.d(rd50Var.n() >= 12 ? i6 : i5);
                    int iX3 = rd50Var.x();
                    int iX4 = rd50Var.x();
                    rd50Var.k(i7);
                    int i12 = i11;
                    int iT = rd50Var.t();
                    rd50Var.k(i6);
                    int iO3 = rd50Var.o();
                    if (iX4 > spannableStringBuilder.length()) {
                        uwm.T("Tx3gParser", fbu.e(iX4, spannableStringBuilder.length(), "Truncating styl end (", ") to cueText.length() (", ")."));
                        iX4 = spannableStringBuilder.length();
                    }
                    if (iX3 >= iX4) {
                        uwm.T("Tx3gParser", fbu.e(iX3, iX4, "Ignoring styl with start (", ") >= end (", ")."));
                    } else {
                        int i13 = iX4;
                        h(spannableStringBuilder, iT, this.c, iX3, i13, 0);
                        f(spannableStringBuilder, iO3, this.d, iX3, i13, 0);
                    }
                    i11 = i12 + 1;
                    fMax = fMax;
                    i5 = 0;
                    i6 = 1;
                    i7 = 2;
                }
                f = fMax;
                i4 = i7;
            } else {
                f = fMax;
                if (iO2 == 1952608120 && this.b) {
                    i4 = 2;
                    i150.d(rd50Var.n() >= 2);
                    float fX = rd50Var.x();
                    int i14 = this.g;
                    int i15 = vi50.a;
                    fMax = Math.max(0.0f, Math.min(fX / i14, 0.95f));
                } else {
                    i4 = 2;
                }
                rd50Var.j(i10 + iO);
                i7 = i4;
                i5 = 0;
                i6 = 1;
            }
            fMax = f;
            rd50Var.j(i10 + iO);
            i7 = i4;
            i5 = 0;
            i6 = 1;
        }
        v42Var.mo566a(new cx30(-9223372036854775807L, -9223372036854775807L, o160.v(new yx40(spannableStringBuilder, null, null, null, fMax, 0, 0, -3.4028235E38f, Level.ALL_INT, Level.ALL_INT, -3.4028235E38f, -3.4028235E38f, -3.4028235E38f, Level.ALL_INT, 0.0f))));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.kox
    public void o(byte[] bArr, int i2, int i3, jox joxVar, q96 q96Var) {
        String strX;
        int i4;
        lop lopVar = (lop) this.h;
        lopVar.K(i2 + i3, bArr);
        lopVar.M(i2);
        int i5 = 1;
        int i6 = 0;
        int i7 = 2;
        ln1.w(lopVar.a() >= 2);
        int iG = lopVar.G();
        if (iG == 0) {
            strX = "";
        } else {
            int i8 = lopVar.b;
            Charset charsetI = lopVar.I();
            int i9 = iG - (lopVar.b - i8);
            if (charsetI == null) {
                charsetI = StandardCharsets.UTF_8;
            }
            strX = lopVar.x(i9, charsetI);
        }
        if (strX.isEmpty()) {
            ofg ofgVar = sfg.c;
            q96Var.accept(new u17(-9223372036854775807L, -9223372036854775807L, cqs.f));
            return;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(strX);
        c(spannableStringBuilder, this.c, 0, 0, spannableStringBuilder.length(), 16711680);
        b(spannableStringBuilder, this.d, -1, 0, spannableStringBuilder.length(), 16711680);
        String str = this.e;
        int length = spannableStringBuilder.length();
        if (str != "sans-serif") {
            spannableStringBuilder.setSpan(new TypefaceSpan(str), 0, length, 16711713);
        }
        float fI = this.f;
        while (lopVar.a() >= 8) {
            int i10 = lopVar.b;
            int iM = lopVar.m();
            int iM2 = lopVar.m();
            if (iM2 == 1937013100) {
                ln1.w(lopVar.a() >= i7 ? i5 : i6);
                int iG2 = lopVar.G();
                int i11 = i6;
                while (i11 < iG2) {
                    ln1.w(lopVar.a() >= 12 ? i5 : i6);
                    int iG3 = lopVar.G();
                    int iG4 = lopVar.G();
                    lopVar.N(i7);
                    int i12 = i11;
                    int iZ = lopVar.z();
                    lopVar.N(i5);
                    int iM3 = lopVar.m();
                    if (iG4 > spannableStringBuilder.length()) {
                        StringBuilder sbO = fbu.o(iG4, "Truncating styl end (", ") to cueText.length() (");
                        sbO.append(spannableStringBuilder.length());
                        sbO.append(").");
                        sm30.I("Tx3gParser", sbO.toString());
                        iG4 = spannableStringBuilder.length();
                    }
                    if (iG3 >= iG4) {
                        sm30.I("Tx3gParser", fbu.e(iG3, iG4, "Ignoring styl with start (", ") >= end (", ")."));
                    } else {
                        int i13 = iG4;
                        c(spannableStringBuilder, iZ, this.c, iG3, i13, 0);
                        b(spannableStringBuilder, iM3, this.d, iG3, i13, 0);
                    }
                    i11 = i12 + 1;
                    i5 = 1;
                    i6 = 0;
                    i7 = 2;
                }
                i4 = i7;
            } else if (iM2 == 1952608120 && this.b) {
                i4 = 2;
                ln1.w(lopVar.a() >= 2);
                fI = va20.i(lopVar.G() / this.g, 0.0f, 0.95f);
            } else {
                i4 = 2;
            }
            lopVar.M(i10 + iM);
            i7 = i4;
            i5 = 1;
            i6 = 0;
        }
        q96Var.accept(new u17(-9223372036854775807L, -9223372036854775807L, sfg.z(new yz6(spannableStringBuilder, null, null, null, fI, 0, 0, -3.4028235E38f, Level.ALL_INT, Level.ALL_INT, -3.4028235E38f, -3.4028235E38f, -3.4028235E38f, false, -16777216, Level.ALL_INT, 0.0f, 0))));
    }

    public eg9(String str) {
        this.c = 0;
        this.d = Integer.MAX_VALUE;
        this.f = 1.0f;
        this.g = 0;
        this.e = null;
        this.b = false;
        this.h = str;
    }
}
