package defpackage;

import ch.qos.logback.core.CoreConstants;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import io.ktor.sse.ServerSentEventKt;
import io.netty.handler.codec.http.HttpHeaders;
import java.io.Closeable;
import java.io.InterruptedIOException;
import java.net.Socket;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlin.text.c;
import okhttp3.OkHttpClient;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public abstract class ua20 {
    public static final byte[] a;
    public static final vkf b = vbh.Y(new String[0]);
    public static final z1s c;
    public static final r6t d;
    public static final cbo e;
    public static final TimeZone f;
    public static final Regex g;
    public static final String h;

    static {
        byte[] bArr = new byte[0];
        a = bArr;
        pbt.Companion.getClass();
        c = obt.b(bArr, null);
        d = s6t.c(t6t.Companion, bArr, null, 0, 7);
        int i = cbo.e;
        cs3 cs3Var = cs3.e;
        e = j740.O(hct.r("efbbbf"), hct.r("feff"), hct.r("fffe"), hct.r("0000ffff"), hct.r("ffff0000"));
        TimeZone timeZone = TimeZone.getTimeZone("GMT");
        timeZone.getClass();
        f = timeZone;
        g = new Regex("([0-9a-fA-F]*:[0-9a-fA-F:.]*)|([\\d.]+)");
        h = StringsKt.Z(StringsKt.Y("okhttp3.", OkHttpClient.class.getName()), "Client");
    }

    public static final o6s a(pxa pxaVar) {
        pxaVar.getClass();
        return new o6s(pxaVar, (byte) 17);
    }

    public static final boolean b(n5g n5gVar, n5g n5gVar2) {
        n5gVar.getClass();
        return Intrinsics.f(n5gVar.d, n5gVar2.d) && n5gVar.e == n5gVar2.e && Intrinsics.f(n5gVar.a, n5gVar2.a);
    }

    public static final int c(String str, long j, TimeUnit timeUnit) {
        if (j < 0) {
            k530.d(str.concat(" < 0"));
            return 0;
        }
        if (timeUnit == null) {
            k530.f("unit == null");
            return 0;
        }
        long millis = timeUnit.toMillis(j);
        if (millis > 2147483647L) {
            wg3.l(str.concat(" too large."));
            return 0;
        }
        if (millis != 0 || j <= 0) {
            return (int) millis;
        }
        wg3.l(str.concat(" too small."));
        return 0;
    }

    public static final void d(Closeable closeable) {
        closeable.getClass();
        try {
            closeable.close();
        } catch (RuntimeException e2) {
            throw e2;
        } catch (Exception unused) {
        }
    }

    public static final void e(Socket socket) {
        socket.getClass();
        try {
            socket.close();
        } catch (AssertionError e2) {
            throw e2;
        } catch (RuntimeException e3) {
            if (!Intrinsics.f(e3.getMessage(), "bio == null")) {
                throw e3;
            }
        } catch (Exception unused) {
        }
    }

    public static final int f(String str, int i, int i2, char c2) {
        str.getClass();
        while (i < i2) {
            if (str.charAt(i) == c2) {
                return i;
            }
            i++;
        }
        return i2;
    }

    public static final int g(String str, int i, int i2, String str2) {
        str.getClass();
        while (i < i2) {
            if (StringsKt.M(str2, str.charAt(i))) {
                return i;
            }
            i++;
        }
        return i2;
    }

    public static /* synthetic */ int h(String str, char c2, int i, int i2, int i3) {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            i2 = str.length();
        }
        return f(str, i, i2, c2);
    }

    public static final String i(String str, Object... objArr) {
        Locale locale = Locale.US;
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
        return String.format(locale, str, Arrays.copyOf(objArrCopyOf, objArrCopyOf.length));
    }

    public static final boolean j(String[] strArr, String[] strArr2, Comparator comparator) {
        strArr.getClass();
        if (strArr.length != 0 && strArr2 != null && strArr2.length != 0) {
            for (String str : strArr) {
                int i = 0;
                while (true) {
                    if (i < strArr2.length) {
                        int i2 = i + 1;
                        try {
                            if (comparator.compare(str, strArr2[i]) == 0) {
                                return true;
                            }
                            i = i2;
                        } catch (ArrayIndexOutOfBoundsException e2) {
                            wg3.r(e2.getMessage());
                            return false;
                        }
                    }
                }
            }
        }
        return false;
    }

    public static final long k(kbt kbtVar) {
        String strF = kbtVar.g.f("Content-Length");
        if (strF == null) {
            return -1L;
        }
        try {
            return Long.parseLong(strF);
        } catch (NumberFormatException unused) {
            return -1L;
        }
    }

    public static final List l(Object... objArr) {
        Object[] objArr2 = (Object[]) objArr.clone();
        List listUnmodifiableList = Collections.unmodifiableList(iz4.j(Arrays.copyOf(objArr2, objArr2.length)));
        listUnmodifiableList.getClass();
        return listUnmodifiableList;
    }

    public static final int m(String str) {
        int length = str.length();
        for (int i = 0; i < length; i++) {
            char cCharAt = str.charAt(i);
            if (Intrinsics.g(cCharAt, 31) <= 0 || Intrinsics.g(cCharAt, ModuleDescriptor.MODULE_VERSION) >= 0) {
                return i;
            }
        }
        return -1;
    }

    public static final int n(int i, int i2, String str) {
        str.getClass();
        while (i < i2) {
            char cCharAt = str.charAt(i);
            if (cCharAt != '\t' && cCharAt != '\n' && cCharAt != '\f' && cCharAt != '\r' && cCharAt != ' ') {
                return i;
            }
            i++;
        }
        return i2;
    }

    public static final int o(int i, int i2, String str) {
        str.getClass();
        int i3 = i2 - 1;
        if (i <= i3) {
            while (true) {
                char cCharAt = str.charAt(i3);
                if (cCharAt != '\t' && cCharAt != '\n' && cCharAt != '\f' && cCharAt != '\r' && cCharAt != ' ') {
                    return i3 + 1;
                }
                if (i3 != i) {
                    i3--;
                }
            }
        }
        return i;
    }

    public static final String[] p(String[] strArr, String[] strArr2, Comparator comparator) {
        strArr.getClass();
        strArr2.getClass();
        ArrayList arrayList = new ArrayList();
        for (String str : strArr) {
            for (String str2 : strArr2) {
                if (comparator.compare(str, str2) == 0) {
                    arrayList.add(str);
                    break;
                }
            }
        }
        return (String[]) arrayList.toArray(new String[0]);
    }

    public static final boolean q(String str) {
        str.getClass();
        return c.n(str, "Authorization", true) || c.n(str, HttpHeaders.Names.COOKIE, true) || c.n(str, HttpHeaders.Names.PROXY_AUTHORIZATION, true) || c.n(str, HttpHeaders.Names.SET_COOKIE, true);
    }

    public static final int r(char c2) {
        if ('0' <= c2 && c2 < ':') {
            return c2 - '0';
        }
        if ('a' <= c2 && c2 < 'g') {
            return c2 - 'W';
        }
        if ('A' > c2 || c2 >= 'G') {
            return -1;
        }
        return c2 - '7';
    }

    public static final Charset s(ym3 ym3Var, Charset charset) {
        ym3Var.getClass();
        charset.getClass();
        int iT0 = ym3Var.t0(e);
        if (iT0 == -1) {
            return charset;
        }
        if (iT0 == 0) {
            Charset charset2 = StandardCharsets.UTF_8;
            charset2.getClass();
            return charset2;
        }
        if (iT0 == 1) {
            Charset charset3 = StandardCharsets.UTF_16BE;
            charset3.getClass();
            return charset3;
        }
        if (iT0 == 2) {
            Charset charset4 = StandardCharsets.UTF_16LE;
            charset4.getClass();
            return charset4;
        }
        if (iT0 == 3) {
            Charsets.a.getClass();
            Charset charset5 = Charsets.e;
            if (charset5 != null) {
                return charset5;
            }
            Charset charsetForName = Charset.forName("UTF-32BE");
            charsetForName.getClass();
            Charsets.e = charsetForName;
            return charsetForName;
        }
        if (iT0 != 4) {
            throw new AssertionError();
        }
        Charsets.a.getClass();
        Charset charset6 = Charsets.d;
        if (charset6 != null) {
            return charset6;
        }
        Charset charsetForName2 = Charset.forName("UTF-32LE");
        charsetForName2.getClass();
        Charsets.d = charsetForName2;
        return charsetForName2;
    }

    public static final int t(ym3 ym3Var) {
        ym3Var.getClass();
        return (ym3Var.readByte() & 255) | ((ym3Var.readByte() & 255) << 16) | ((ym3Var.readByte() & 255) << 8);
    }

    public static final boolean u(tsw tswVar, int i) {
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        timeUnit.getClass();
        long jNanoTime = System.nanoTime();
        long jC = tswVar.timeout().e() ? tswVar.timeout().c() - jNanoTime : Long.MAX_VALUE;
        tswVar.timeout().d(Math.min(jC, timeUnit.toNanos(i)) + jNanoTime);
        try {
            fm3 fm3Var = new fm3();
            while (tswVar.read(fm3Var, 8192L) != -1) {
                fm3Var.a();
            }
            if (jC == Long.MAX_VALUE) {
                tswVar.timeout().a();
                return true;
            }
            tswVar.timeout().d(jNanoTime + jC);
            return true;
        } catch (InterruptedIOException unused) {
            if (jC == Long.MAX_VALUE) {
                tswVar.timeout().a();
                return false;
            }
            tswVar.timeout().d(jNanoTime + jC);
            return false;
        } catch (Throwable th) {
            if (jC == Long.MAX_VALUE) {
                tswVar.timeout().a();
            } else {
                tswVar.timeout().d(jNanoTime + jC);
            }
            throw th;
        }
    }

    public static final vkf v(List list) {
        ArrayList arrayList = new ArrayList(20);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            rjf rjfVar = (rjf) it.next();
            cs3 cs3Var = rjfVar.a;
            cs3 cs3Var2 = rjfVar.b;
            String strR = cs3Var.r();
            String strR2 = cs3Var2.r();
            arrayList.add(strR);
            arrayList.add(StringsKt.r0(strR2).toString());
        }
        return new vkf((String[]) arrayList.toArray(new String[0]));
    }

    public static final String w(n5g n5gVar, boolean z) {
        int i;
        n5gVar.getClass();
        String strD = n5gVar.d;
        int i2 = n5gVar.e;
        if (StringsKt.L(strD, ServerSentEventKt.COLON, false)) {
            strD = fbu.d(']', "[", strD);
        }
        if (!z) {
            String str = n5gVar.a;
            str.getClass();
            if (str.equals("http")) {
                i = 80;
            } else {
                i = str.equals("https") ? 443 : -1;
            }
            if (i2 == i) {
                return strD;
            }
        }
        return strD + CoreConstants.COLON_CHAR + i2;
    }

    public static final List x(List list) {
        list.getClass();
        List listUnmodifiableList = Collections.unmodifiableList(new ArrayList(list));
        listUnmodifiableList.getClass();
        return listUnmodifiableList;
    }

    public static final int y(int i, String str) {
        if (str == null) {
            return i;
        }
        try {
            long j = Long.parseLong(str);
            if (j > 2147483647L) {
                return Integer.MAX_VALUE;
            }
            if (j < 0) {
                return 0;
            }
            return (int) j;
        } catch (NumberFormatException unused) {
            return i;
        }
    }

    public static final String z(int i, int i2, String str) {
        str.getClass();
        int iN = n(i, i2, str);
        return str.substring(iN, o(iN, i2, str));
    }
}
