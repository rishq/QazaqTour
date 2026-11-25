package okhttp3.internal.publicsuffix;

import ch.qos.logback.core.CoreConstants;
import defpackage.e9j;
import defpackage.els;
import defpackage.j1s;
import defpackage.k530;
import defpackage.rgf;
import defpackage.t3o;
import defpackage.vbh;
import defpackage.y9a;
import defpackage.yeq;
import defpackage.zlv;
import java.io.IOException;
import java.io.InputStream;
import java.io.InterruptedIOException;
import java.net.IDN;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lokhttp3/internal/publicsuffix/PublicSuffixDatabase;", "", "<init>", "()V", "e9j", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class PublicSuffixDatabase {
    public static final byte[] e = {42};
    public static final List f = a.c("*");
    public static final PublicSuffixDatabase g = new PublicSuffixDatabase();
    public final AtomicBoolean a = new AtomicBoolean(false);
    public final CountDownLatch b = new CountDownLatch(1);
    public byte[] c;
    public byte[] d;

    public static List c(String str) {
        List listB0 = StringsKt.b0(str, new char[]{CoreConstants.DOT});
        return Intrinsics.f(CollectionsKt.d0(listB0), "") ? CollectionsKt.R(1, listB0) : listB0;
    }

    public final String a(String str) {
        String strB;
        String strB2;
        String strB3;
        List listB0;
        List listB1;
        int size;
        int size2;
        String unicode = IDN.toUnicode(str);
        unicode.getClass();
        List listC = c(unicode);
        if (this.a.get() || !this.a.compareAndSet(false, true)) {
            try {
                this.b.await();
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
            }
        } else {
            boolean z = false;
            while (true) {
                try {
                    try {
                        b();
                        break;
                    } catch (InterruptedIOException unused2) {
                        Thread.interrupted();
                        z = true;
                    } catch (IOException e2) {
                        yeq yeqVar = yeq.a;
                        yeq.a.getClass();
                        yeq.i(5, "Failed to read public suffix list", e2);
                        if (z) {
                        }
                    }
                } catch (Throwable th) {
                    if (z) {
                        Thread.currentThread().interrupt();
                    }
                    throw th;
                }
            }
            if (z) {
                Thread.currentThread().interrupt();
            }
        }
        if (this.c == null) {
            k530.f("Unable to load publicsuffixes.gz resource from the classpath.");
            return null;
        }
        int size3 = listC.size();
        byte[][] bArr = new byte[size3][];
        for (int i = 0; i < size3; i++) {
            String str2 = (String) listC.get(i);
            Charset charset = StandardCharsets.UTF_8;
            charset.getClass();
            byte[] bytes = str2.getBytes(charset);
            bytes.getClass();
            bArr[i] = bytes;
        }
        int i2 = 0;
        while (true) {
            if (i2 >= size3) {
                strB = null;
                break;
            }
            byte[] bArr2 = this.c;
            if (bArr2 == null) {
                Intrinsics.l("publicSuffixListBytes");
                throw null;
            }
            strB = e9j.B(bArr2, bArr, i2);
            if (strB != null) {
                break;
            }
            i2++;
        }
        if (size3 <= 1) {
            strB2 = null;
            break;
        }
        byte[][] bArr3 = (byte[][]) bArr.clone();
        int length = bArr3.length - 1;
        int i3 = 0;
        while (true) {
            if (i3 >= length) {
                strB2 = null;
                break;
            }
            bArr3[i3] = e;
            byte[] bArr4 = this.c;
            if (bArr4 == null) {
                Intrinsics.l("publicSuffixListBytes");
                throw null;
            }
            strB2 = e9j.B(bArr4, bArr3, i3);
            if (strB2 != null) {
                break;
            }
            i3++;
        }
        if (strB2 == null) {
            strB3 = null;
            break;
        }
        int i4 = size3 - 1;
        int i5 = 0;
        while (true) {
            if (i5 >= i4) {
                strB3 = null;
                break;
            }
            byte[] bArr5 = this.d;
            if (bArr5 == null) {
                Intrinsics.l("publicSuffixExceptionListBytes");
                throw null;
            }
            strB3 = e9j.B(bArr5, bArr, i5);
            if (strB3 != null) {
                break;
            }
            i5++;
        }
        if (strB3 != null) {
            listB1 = StringsKt.b0("!".concat(strB3), new char[]{CoreConstants.DOT});
        } else if (strB == null && strB2 == null) {
            listB1 = f;
        } else {
            if (strB == null || (listB0 = StringsKt.b0(strB, new char[]{CoreConstants.DOT})) == null) {
                listB0 = y9a.b;
            }
            if (strB2 == null || (listB1 = StringsKt.b0(strB2, new char[]{CoreConstants.DOT})) == null) {
                listB1 = y9a.b;
            }
            if (listB0.size() > listB1.size()) {
                listB1 = listB0;
            }
        }
        if (listC.size() == listB1.size() && ((String) listB1.get(0)).charAt(0) != '!') {
            return null;
        }
        if (((String) listB1.get(0)).charAt(0) == '!') {
            size = listC.size();
            size2 = listB1.size();
        } else {
            size = listC.size();
            size2 = listB1.size() + 1;
        }
        return zlv.m(zlv.g(CollectionsKt.J(c(str)), size - size2), ".");
    }

    public final void b() {
        try {
            els elsVar = new els();
            els elsVar2 = new els();
            InputStream resourceAsStream = PublicSuffixDatabase.class.getResourceAsStream("publicsuffixes.gz");
            if (resourceAsStream != null) {
                j1s j1sVar = new j1s(new rgf(t3o.b(resourceAsStream)));
                try {
                    long j = j1sVar.readInt();
                    j1sVar.n(j);
                    elsVar.b = j1sVar.c.m(j);
                    long j2 = j1sVar.readInt();
                    j1sVar.n(j2);
                    elsVar2.b = j1sVar.c.m(j2);
                    Unit unit = Unit.a;
                    j1sVar.close();
                    synchronized (this) {
                        Object obj = elsVar.b;
                        obj.getClass();
                        this.c = (byte[]) obj;
                        Object obj2 = elsVar2.b;
                        obj2.getClass();
                        this.d = (byte[]) obj2;
                    }
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        vbh.o(j1sVar, th);
                        throw th2;
                    }
                }
            }
            this.b.countDown();
        } catch (Throwable th3) {
            this.b.countDown();
            throw th3;
        }
    }
}
