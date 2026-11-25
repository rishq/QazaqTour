package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import com.google.android.gms.ads.internal.client.zzm;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public abstract /* synthetic */ class cs50 {
    public static ds50 a(int i, Context context) {
        boolean zBooleanValue;
        if (is50.a()) {
            int i2 = i - 2;
            if (i2 != 20 && i2 != 21) {
                switch (i2) {
                    case 2:
                    case 3:
                    case 6:
                    case 7:
                    case 8:
                        zBooleanValue = ((Boolean) xb40.c.e()).booleanValue();
                        break;
                    case 4:
                    case 9:
                    case 10:
                    case 11:
                    case 12:
                    case 13:
                        zBooleanValue = ((Boolean) xb40.d.e()).booleanValue();
                        break;
                    case 5:
                        zBooleanValue = ((Boolean) xb40.b.e()).booleanValue();
                        break;
                }
            } else {
                zBooleanValue = ((Boolean) xb40.e.e()).booleanValue();
            }
            if (zBooleanValue) {
                return new es50(context, i);
            }
        }
        return new vs50();
    }

    public static void b(byte b, byte b2, byte b3, byte b4, char[] cArr, int i) {
        if (!f(b2)) {
            if ((((b2 + 112) + (b << 28)) >> 30) == 0 && !f(b3) && !f(b4)) {
                int i2 = ((b & 7) << 18) | ((b2 & 63) << 12) | ((b3 & 63) << 6) | (b4 & 63);
                cArr[i] = (char) ((i2 >>> 10) + 55232);
                cArr[i + 1] = (char) ((i2 & 1023) + 56320);
                return;
            }
        }
        vf30.j("Protocol message had invalid UTF-8.");
    }

    public static ds50 c(Context context, int i, int i2, zzm zzmVar) {
        boolean zMatches;
        ds50 ds50VarA = a(i, context);
        if (ds50VarA instanceof es50) {
            es50 es50Var = (es50) ds50VarA;
            es50Var.i();
            es50Var.f(i2);
            Bundle bundle = zzmVar.n;
            String str = zzmVar.q;
            es50Var.c(p2j.O(bundle));
            if (TextUtils.isEmpty(str)) {
                zMatches = false;
            } else {
                zMatches = Pattern.matches((String) qb40.d.c.a(xa40.w8), str);
            }
            if (zMatches) {
                es50Var.b0(str);
            }
        }
        return ds50VarA;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0013 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:11:0x0015  */
    /* JADX WARN: Code duplicated, block: B:12:0x0016 A[PHI: r2
  0x0016: PHI (r2v3 byte) = (r2v2 byte), (r2v9 byte) binds: [B:9:0x0011, B:11:0x0015] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:14:0x001c  */
    public static void d(byte b, byte b2, byte b3, char[] cArr, int i) {
        if (!f(b2)) {
            if (b != -32) {
                if (b != -19) {
                    if (!f(b3)) {
                        cArr[i] = (char) (((b & 15) << 12) | ((b2 & 63) << 6) | (b3 & 63));
                        return;
                    }
                } else if (b2 < -96) {
                    b = -19;
                    if (!f(b3)) {
                        cArr[i] = (char) (((b & 15) << 12) | ((b2 & 63) << 6) | (b3 & 63));
                        return;
                    }
                }
            } else if (b2 >= -96) {
                b = -32;
                if (b != -19) {
                    if (!f(b3)) {
                        cArr[i] = (char) (((b & 15) << 12) | ((b2 & 63) << 6) | (b3 & 63));
                        return;
                    }
                } else if (b2 < -96) {
                    b = -19;
                    if (!f(b3)) {
                        cArr[i] = (char) (((b & 15) << 12) | ((b2 & 63) << 6) | (b3 & 63));
                        return;
                    }
                }
            }
        }
        vf30.j("Protocol message had invalid UTF-8.");
    }

    public static void e(byte b, byte b2, char[] cArr, int i) {
        if (b < -62 || f(b2)) {
            vf30.j("Protocol message had invalid UTF-8.");
        } else {
            cArr[i] = (char) (((b & 31) << 6) | (b2 & 63));
        }
    }

    public static boolean f(byte b) {
        return b > -65;
    }
}
