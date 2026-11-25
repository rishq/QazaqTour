package defpackage;

import androidx.fragment.app.Fragment;
import java.util.ConcurrentModificationException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b31 implements ygc, k42 {
    public final /* synthetic */ byte b;

    public /* synthetic */ b31(byte b) {
        this.b = b;
    }

    public static /* synthetic */ void c() {
        throw new ConcurrentModificationException();
    }

    public static /* synthetic */ void f(Fragment fragment, String str) {
        throw new IllegalStateException(str + ((Object) fragment.toString()) + ((Object) " is already attached to a FragmentManager."));
    }

    public static /* synthetic */ void g(String str, Object obj, long j) {
        throw new IllegalStateException((str + j + obj).toString());
    }

    public static /* synthetic */ void h(String str, Object obj, Object obj2) {
        throw new IllegalStateException(str + obj + obj2);
    }

    @Override // defpackage.k42
    public int d(int i, huh huhVar) {
        return Math.round((1.0f + (huhVar == huh.Ltr ? -1.0f : 1.0f)) * (i / 2.0f));
    }

    @Override // defpackage.ygc
    public void e(boolean z) {
        switch (this.b) {
            case 19:
                if (z) {
                    s2l.B();
                }
                break;
            case 20:
                if (z) {
                    cct.a();
                }
                break;
            case 21:
                if (z) {
                    b7l.b();
                }
                break;
            case 22:
                if (z) {
                    gxa.a();
                }
                break;
            case 23:
                if (z) {
                    ihg.a();
                }
                break;
            default:
                if (z) {
                    nn1.v();
                }
                break;
        }
    }
}
