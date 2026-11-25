package defpackage;

import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import ch.qos.logback.core.CoreConstants;
import io.netty.util.AsciiString;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class pt3 implements f7c, ygc, k42 {
    public static final pt3 c = new pt3(0);
    public static final pt3 d = new pt3(1);
    public final /* synthetic */ byte b;

    public /* synthetic */ pt3(byte b) {
        this.b = b;
    }

    public static /* bridge */ /* synthetic */ OnBackInvokedCallback i(Object obj) {
        return (OnBackInvokedCallback) obj;
    }

    public static /* bridge */ /* synthetic */ OnBackInvokedDispatcher j(Object obj) {
        return (OnBackInvokedDispatcher) obj;
    }

    public static /* synthetic */ void m(int i, StringBuilder sb) {
        sb.append(i);
        sb.append(CoreConstants.RIGHT_PARENTHESIS_CHAR);
        throw new IndexOutOfBoundsException(sb.toString());
    }

    public static /* synthetic */ void n(long j, long j2) throws IOException {
        throw new IOException("Out of size: " + j + ((Object) " > ") + j2);
    }

    public static /* synthetic */ void u(AsciiString asciiString) {
        throw new NumberFormatException(asciiString.toString());
    }

    public static /* synthetic */ void v(String str) {
        throw new ArrayIndexOutOfBoundsException(str);
    }

    public static /* synthetic */ void w(String str, Object[] objArr) {
        throw new IndexOutOfBoundsException(String.format(str, objArr));
    }

    @Override // defpackage.f7c
    public c7c[] c() {
        switch (this.b) {
            case 6:
                return new c7c[]{new p6()};
            case 7:
                return new c7c[]{new r6()};
            default:
                return new c7c[]{new dv(0)};
        }
    }

    @Override // defpackage.k42
    public int d(int i, huh huhVar) {
        return Math.round((1.0f + 0.0f) * ((i + 0) / 2.0f));
    }

    @Override // defpackage.ygc
    public void e(boolean z) {
        if (z) {
            us4 us4Var = us4.a;
            if (qp6.a.contains(us4.class)) {
                return;
            }
            try {
                us4.f.set(true);
                return;
            } catch (Throwable th) {
                qp6.a(us4.class, th);
                return;
            }
        }
        us4 us4Var2 = us4.a;
        if (qp6.a.contains(us4.class)) {
            return;
        }
        try {
            us4.f.set(false);
        } catch (Throwable th2) {
            qp6.a(us4.class, th2);
        }
    }

    public void A() {
    }
}
