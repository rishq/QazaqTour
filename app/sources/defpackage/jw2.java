package defpackage;

import androidx.media3.common.ParserException;
import java.io.Serializable;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class jw2 {
    public int a;
    public int b;
    public int c;
    public int d;
    public Serializable e;

    public jw2(int i, int i2, int i3, int i4, String str) {
        this.a = i;
        this.e = str;
        this.b = i2;
        this.c = i3;
        this.d = i4;
    }

    public static String a(int i, int i2, int i3, boolean z) {
        StringBuilder sbO = fbu.o(i, "av01.", ".");
        Object[] objArr = {Integer.valueOf(i2)};
        String str = va20.a;
        Locale locale = Locale.US;
        sbO.append(String.format(locale, "%02d", objArr));
        sbO.append(z ? "H" : "M");
        sbO.append(".");
        sbO.append(String.format(locale, "%02d", Integer.valueOf(i3)));
        return sbO.toString();
    }

    public static jw2 b(byte[] bArr) throws ParserException {
        try {
            xb4 xb4Var = new xb4(bArr, bArr.length, (byte) 1);
            xb4Var.n();
            int iG = xb4Var.g(7);
            if (iG != 1) {
                sm30.I("Av1Config", "Unsupported av1C version: " + iG);
                return null;
            }
            int iG2 = xb4Var.g(3);
            int iG3 = xb4Var.g(5);
            boolean zF = xb4Var.f();
            int i = xb4Var.f() ? xb4Var.f() ? 12 : 10 : 8;
            xb4Var.o(13);
            String strA = a(iG2, iG3, i, zF);
            if (xb4Var.b() <= 0) {
                return new jw2(i, strA);
            }
            xb4Var.n();
            int iG4 = xb4Var.g(4);
            if (iG4 != 1) {
                sm30.y("Av1Config", "Unsupported obu_type: " + iG4);
                return new jw2(i, strA);
            }
            if (xb4Var.f()) {
                sm30.y("Av1Config", "Unsupported obu_extension_flag");
                return new jw2(i, strA);
            }
            boolean zF2 = xb4Var.f();
            xb4Var.n();
            if (zF2 && xb4Var.g(8) > 127) {
                sm30.y("Av1Config", "Excessive obu_size");
                return new jw2(i, strA);
            }
            int iG5 = xb4Var.g(3);
            xb4Var.n();
            if (xb4Var.f()) {
                sm30.y("Av1Config", "Unsupported reduced_still_picture_header");
                return new jw2(i, strA);
            }
            if (xb4Var.f()) {
                sm30.y("Av1Config", "Unsupported timing_info_present_flag");
                return new jw2(i, strA);
            }
            if (xb4Var.f()) {
                sm30.y("Av1Config", "Unsupported initial_display_delay_present_flag");
                return new jw2(i, strA);
            }
            int iG6 = xb4Var.g(5);
            boolean z = false;
            for (int i2 = 0; i2 <= iG6; i2++) {
                xb4Var.o(12);
                if (xb4Var.g(5) > 7) {
                    xb4Var.n();
                }
            }
            int iG7 = xb4Var.g(4);
            int iG8 = xb4Var.g(4);
            xb4Var.o(iG7 + 1);
            xb4Var.o(iG8 + 1);
            if (xb4Var.f()) {
                xb4Var.o(7);
            }
            xb4Var.o(7);
            boolean zF3 = xb4Var.f();
            if (zF3) {
                xb4Var.o(2);
            }
            if ((xb4Var.f() ? 2 : xb4Var.g(1)) > 0 && !xb4Var.f()) {
                xb4Var.o(1);
            }
            if (zF3) {
                xb4Var.o(3);
            }
            xb4Var.o(3);
            boolean zF4 = xb4Var.f();
            if (iG5 == 2 && zF4) {
                xb4Var.n();
            }
            if (iG5 != 1 && xb4Var.f()) {
                z = true;
            }
            if (!xb4Var.f()) {
                return new jw2(i, strA);
            }
            int iG9 = xb4Var.g(8);
            int iG10 = xb4Var.g(8);
            return new jw2(i, xz4.f(iG9), ((z || iG9 != 1 || iG10 != 13 || xb4Var.g(8) != 0) ? xb4Var.g(1) : 1) == 1 ? 1 : 2, xz4.g(iG10), strA);
        } catch (RuntimeException e) {
            throw ParserException.a("Error parsing AV1 config", e);
        }
    }

    public long c() {
        int i = this.c;
        if (i == 0) {
            ea20.f();
            return 0L;
        }
        long[] jArr = (long[]) this.e;
        int i2 = this.a;
        long j = jArr[i2];
        this.a = this.d & (i2 + 1);
        this.c = i - 1;
        return j;
    }

    public jw2(int i, String str) {
        this(i, -1, -1, -1, str);
    }
}
