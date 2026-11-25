package defpackage;

import android.os.RemoteException;
import java.io.EOFException;
import java.io.IOException;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class k530 implements nyq {
    public final /* synthetic */ byte b;

    public static /* synthetic */ void a() {
        throw new NoWhenBranchMatchedException();
    }

    public static /* synthetic */ void b(int i, StringBuilder sb) {
        sb.append(i);
        throw new IllegalArgumentException(sb.toString());
    }

    public static /* synthetic */ void d(Object obj) {
        throw new IllegalStateException(obj.toString());
    }

    public static /* synthetic */ void e(Object obj, String str) throws IOException {
        throw new IOException(str + obj);
    }

    public static /* synthetic */ void f(String str) {
        throw new IllegalStateException(str);
    }

    public static /* synthetic */ void g() throws EOFException {
        throw new EOFException();
    }

    public static /* synthetic */ void h(Object obj) {
        throw new AssertionError(obj);
    }

    public static /* synthetic */ void i(Object obj, String str) {
        throw new IllegalArgumentException(str + obj);
    }

    public static /* synthetic */ void j(String str) {
        throw new NullPointerException(str);
    }

    public static /* synthetic */ void k() throws RemoteException {
        throw new RemoteException();
    }

    public static /* synthetic */ void l(String str) {
        throw new IllegalArgumentException(str);
    }

    public static /* synthetic */ void m(String str) {
        throw new RuntimeException(str);
    }

    public static /* synthetic */ void n(String str) throws IOException {
        throw new IOException(str);
    }

    public static /* synthetic */ void o(String str) {
        throw new UnsupportedOperationException(str);
    }

    @Override // defpackage.nyq
    public boolean test(Object obj) {
        switch (this.b) {
            case 1:
                List list = (List) obj;
                return (list == null || list.isEmpty()) ? false : true;
            default:
                return true;
        }
    }
}
