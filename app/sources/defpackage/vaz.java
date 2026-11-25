package defpackage;

import ch.qos.logback.core.CoreConstants;
import com.mapbox.maps.StylePackLoadProgress;
import com.mapbox.maps.StylePackLoadProgressCallback;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class vaz implements t3e, d6q, f7c, x3e, StylePackLoadProgressCallback {
    public static final vaz c = new vaz((byte) 5);
    public static final vaz d = new vaz((byte) 6);
    public static final vaz e = new vaz((byte) 7);
    public static final vaz f = new vaz((byte) 8);
    public static final vaz g = new vaz((byte) 9);
    public final /* synthetic */ byte b;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void h(int i, int i2) {
        throw new ArrayIndexOutOfBoundsException("Failed writing " + ((char) i) + ((Object) " at index ") + i2);
    }

    public static /* synthetic */ void i(int i, int i2, Object obj, String str) {
        throw new IllegalArgumentException((str + i + obj + i2 + CoreConstants.RIGHT_PARENTHESIS_CHAR).toString());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void j(int i, long j) {
        throw new ArrayIndexOutOfBoundsException("Failed writing " + ((char) i) + ((Object) " at index ") + j);
    }

    public static /* synthetic */ void k(int i, StringBuilder sb) {
        sb.append(i);
        throw new IllegalStateException(sb.toString().toString());
    }

    public static /* synthetic */ void n(String str, Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        throw new IllegalArgumentException(str + obj + obj2 + obj3 + obj4 + obj5);
    }

    @Override // defpackage.t3e
    public Object apply(Object obj) {
        switch (this.b) {
            case 1:
                return Integer.valueOf(((gbz) obj).c);
            case 15:
                ((Throwable) obj).getClass();
                return 0;
            case 17:
                y.b("UserPhotoFragment", "Unable to get user's photos", (Throwable) obj);
                return whn.b;
            default:
                Throwable th = (Throwable) obj;
                th.getClass();
                y.b("UserReviewsPagingSource", "Paging error", th);
                return new s1p(th);
        }
    }

    @Override // defpackage.f7c
    public c7c[] c() {
        pvy pvyVar = new pvy(0L);
        ofg ofgVar = sfg.c;
        return new c7c[]{new yz00(1, 1, iox.R0, pvyVar, new hs8(0, cqs.f))};
    }

    public void q(jp00 jp00Var, lp00 lp00Var, boolean z) {
        switch (this.b) {
            case 5:
                jp00Var.b(lp00Var);
                break;
            case 6:
                jp00Var.g(lp00Var);
                break;
            case 7:
                jp00Var.d(lp00Var);
                break;
            case 8:
                jp00Var.a();
                break;
            default:
                jp00Var.c();
                break;
        }
    }

    @Override // com.mapbox.maps.StylePackLoadProgressCallback
    public void run(StylePackLoadProgress stylePackLoadProgress) {
        stylePackLoadProgress.getClass();
    }

    public /* synthetic */ vaz(byte b) {
        this.b = b;
    }

    @Override // defpackage.d6q
    public void e() {
    }
}
