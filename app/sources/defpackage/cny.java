package defpackage;

import com.mapbox.common.Cancelable;
import java.util.ArrayList;
import java.util.logging.Level;
import java.util.logging.Logger;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class cny {
    public static final float a(eny enyVar, int i) {
        if (i < 0) {
            return 0.0f;
        }
        dny dnyVar = enyVar.a;
        tel telVar = enyVar.b;
        if (dnyVar.a.c.length() == 0) {
            return 0.0f;
        }
        int iMin = Math.min(telVar.d(i), Math.min(telVar.b - 1, telVar.f - 1));
        if (i > telVar.c(iMin, false)) {
            return 0.0f;
        }
        telVar.l(iMin);
        ArrayList arrayList = telVar.h;
        j2p j2pVar = (j2p) arrayList.get(vbh.x(iMin, arrayList));
        q71 q71Var = j2pVar.a;
        int i2 = iMin - j2pVar.d;
        bny bnyVar = q71Var.d;
        return bnyVar.e(i2) - bnyVar.g(i2);
    }

    public static int b(int i, int i2) {
        if (i > -12 || i2 > -65) {
            return -1;
        }
        return i ^ (i2 << 8);
    }

    public static int c(byte[] bArr, int i, int i2) {
        byte b = bArr[i - 1];
        int i3 = i2 - i;
        if (i3 == 0) {
            if (b > -12) {
                return -1;
            }
            return b;
        }
        if (i3 == 1) {
            return b(b, bArr[i]);
        }
        if (i3 != 2) {
            throw new AssertionError();
        }
        byte b2 = bArr[i];
        byte b3 = bArr[i + 1];
        if (b > -12 || b2 > -65 || b3 > -65) {
            return -1;
        }
        return (b3 << 16) ^ ((b2 << 8) ^ b);
    }

    public static int d(byte[] bArr, int i, int i2) {
        while (i < i2 && bArr[i] >= 0) {
            i++;
        }
        if (i >= i2) {
            return 0;
        }
        while (i < i2) {
            int i3 = i + 1;
            byte b = bArr[i];
            if (b >= 0) {
                i = i3;
            } else if (b < -32) {
                if (i3 >= i2) {
                    return b;
                }
                if (b < -62) {
                    return -1;
                }
                i += 2;
                if (bArr[i3] > -65) {
                    return -1;
                }
            } else if (b < -16) {
                if (i3 >= i2 - 1) {
                    return c(bArr, i3, i2);
                }
                int i4 = i + 2;
                byte b2 = bArr[i3];
                if (b2 > -65) {
                    return -1;
                }
                if (b == -32 && b2 < -96) {
                    return -1;
                }
                if (b == -19 && b2 >= -96) {
                    return -1;
                }
                i += 3;
                if (bArr[i4] > -65) {
                    return -1;
                }
            } else {
                if (i3 >= i2 - 2) {
                    return c(bArr, i3, i2);
                }
                int i5 = i + 2;
                byte b3 = bArr[i3];
                if (b3 > -65) {
                    return -1;
                }
                if ((((b3 + 112) + (b << 28)) >> 30) != 0) {
                    return -1;
                }
                int i6 = i + 3;
                if (bArr[i5] > -65) {
                    return -1;
                }
                i += 4;
                if (bArr[i6] > -65) {
                    return -1;
                }
            }
        }
        return 0;
    }

    public static final Pair e(Object obj, Object obj2) {
        return new Pair(obj, obj2);
    }

    public static void f(fo20 fo20Var, lng lngVar, lo20 lo20Var) {
        ko20.a().increment();
        pny pnyVar = fo20Var.h;
        if (pnyVar instanceof ho20) {
            if (((ho20) pnyVar).g() == lngVar) {
                return;
            }
        } else if ((pnyVar instanceof io20) && ((io20) pnyVar).g() == lngVar) {
            return;
        }
        Cancelable cancelable = fo20Var.d;
        if (cancelable != null) {
            cancelable.cancel();
        }
        fo20Var.d = null;
        zks zksVar = new zks();
        Cancelable cancelableO = lo20Var.o(lngVar, new do20(zksVar, lngVar, fo20Var));
        if (zksVar.b) {
            return;
        }
        fo20Var.d = cancelableO;
        fo20Var.a(new io20(lo20Var, lngVar), jo20.c);
    }

    public static String g(String str, Object... objArr) {
        int length;
        int length2;
        int iIndexOf;
        String strK;
        int i = 0;
        int i2 = 0;
        while (true) {
            length = objArr.length;
            if (i2 >= length) {
                break;
            }
            Object obj = objArr[i2];
            if (obj == null) {
                strK = "null";
            } else {
                try {
                    strK = obj.toString();
                } catch (Exception e) {
                    String strB = d6e.B(obj.getClass().getName(), "@", Integer.toHexString(System.identityHashCode(obj)));
                    Logger.getLogger("com.google.common.base.Strings").logp(Level.WARNING, "com.google.common.base.Strings", "lenientToString", "Exception during lenientFormat for ".concat(strB), (Throwable) e);
                    strK = u.k("<", strB, " threw ", e.getClass().getName(), ">");
                }
            }
            objArr[i2] = strK;
            i2++;
        }
        StringBuilder sb = new StringBuilder(str.length() + (length * 16));
        int i3 = 0;
        while (true) {
            length2 = objArr.length;
            if (i >= length2 || (iIndexOf = str.indexOf("%s", i3)) == -1) {
                break;
            }
            sb.append((CharSequence) str, i3, iIndexOf);
            sb.append(objArr[i]);
            i++;
            i3 = iIndexOf + 2;
        }
        sb.append((CharSequence) str, i3, str.length());
        if (i < length2) {
            sb.append(" [");
            sb.append(objArr[i]);
            for (int i4 = i + 1; i4 < objArr.length; i4++) {
                sb.append(", ");
                sb.append(objArr[i4]);
            }
            sb.append(']');
        }
        return sb.toString();
    }
}
