package defpackage;

import ch.qos.logback.core.CoreConstants;
import io.netty.handler.codec.http.HttpConstants;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.text.StringsKt;
import kotlin.text.c;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class y0v {
    public final Function0 a;
    public final Function0 b;
    public final Function0 c;
    public final Function1 d;
    public final Function1 e;
    public volatile String f;
    public volatile Long g;
    public volatile Long h;
    public volatile Long i;
    public volatile Long j;
    public volatile byte[] k;
    public volatile byte[] l;
    public volatile byte[] m;
    public volatile byte[] n;
    public volatile Long o;
    public volatile Long p;

    public y0v() {
        mcu mcuVar = new mcu((byte) 12);
        mcu mcuVar2 = new mcu(HttpConstants.CR);
        mcu mcuVar3 = new mcu((byte) 14);
        x0v x0vVar = x0v.b;
        gru gruVar = new gru(HttpConstants.CR);
        this.a = mcuVar;
        this.b = mcuVar2;
        this.c = mcuVar3;
        this.d = x0vVar;
        this.e = gruVar;
    }

    public static Long c(Long l, Long l2) {
        if (l == null || l2 == null || l2.longValue() < l.longValue()) {
            return null;
        }
        return Long.valueOf(l2.longValue() - l.longValue());
    }

    public static Long d(byte[] bArr) {
        Object next;
        String string;
        try {
            yci yciVar = new yci(c.j(bArr));
            do {
                if (!yciVar.hasNext()) {
                    next = null;
                    break;
                }
                next = yciVar.next();
            } while (!c.t((String) next, "read_bytes:", false));
            String str = (String) next;
            if (str != null && (string = StringsKt.r0(StringsKt.i0(CoreConstants.COLON_CHAR, str, str)).toString()) != null) {
                return Long.valueOf(Long.parseLong(string));
            }
        } catch (Throwable unused) {
        }
        return null;
    }

    public static Long e(byte[] bArr) {
        try {
            String str = (String) CollectionsKt.W(1, StringsKt.b0(StringsKt.r0(c.j(bArr)).toString(), new char[]{' '}));
            if (str != null) {
                return Long.valueOf(Long.parseLong(str));
            }
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }

    public final void a() {
        try {
            this.j = (Long) this.b.invoke();
            this.h = (Long) this.a.invoke();
            String str = this.f;
            this.l = str != null ? (byte[]) this.d.invoke(str) : null;
            this.n = (byte[]) this.d.invoke("/proc/self/io");
            String str2 = (String) this.e.invoke("art.gc.gc-count");
            this.p = str2 != null ? StringsKt.p0(10, str2) : null;
        } catch (Throwable unused) {
        }
    }

    public final void b() {
        try {
            this.i = (Long) this.b.invoke();
            this.g = (Long) this.a.invoke();
            String str = (String) this.c.invoke();
            this.f = str;
            this.k = (byte[]) this.d.invoke(str);
            this.m = (byte[]) this.d.invoke("/proc/self/io");
            String str2 = (String) this.e.invoke("art.gc.gc-count");
            this.o = str2 != null ? StringsKt.p0(10, str2) : null;
        } catch (Throwable unused) {
        }
    }

    public final void f(bqj bqjVar) {
        byte[] bArr = this.m;
        Long lD = bArr != null ? d(bArr) : null;
        byte[] bArr2 = this.n;
        Long lC = c(lD, bArr2 != null ? d(bArr2) : null);
        if (lC != null) {
        }
        Long lC2 = c(this.o, this.p);
        if (lC2 != null) {
        }
    }

    public final void g(bqj bqjVar, long j) {
        Long lC = c(this.g, this.h);
        if (lC != null) {
        }
        byte[] bArr = this.k;
        Long lE = bArr != null ? e(bArr) : null;
        byte[] bArr2 = this.l;
        Long lC2 = c(lE, bArr2 != null ? e(bArr2) : null);
        if (lC2 != null) {
        }
    }
}
