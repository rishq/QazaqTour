package defpackage;

import android.content.ClipData;
import android.graphics.Point;
import android.media.metrics.LogSessionId;
import android.net.Uri;
import android.os.Bundle;
import android.view.ContentInfo;
import android.view.ScrollCaptureTarget;
import androidx.compose.runtime.b;
import java.util.Arrays;
import java.util.function.Consumer;
import kotlin.coroutines.CoroutineContext;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class sb6 implements tb6, vb6 {
    public final /* synthetic */ byte a;
    public Object b;

    public sb6(byte b) {
        this.a = b;
        switch (b) {
            case 3:
                this.b = b.d(Boolean.FALSE, vlf.t);
                break;
            default:
                this.b = LogSessionId.LOG_SESSION_ID_NONE;
                break;
        }
    }

    @Override // defpackage.vb6
    public int a() {
        return ((ContentInfo) this.b).getFlags();
    }

    @Override // defpackage.tb6
    public void b(Uri uri) {
        ((ContentInfo.Builder) this.b).setLinkUri(uri);
    }

    @Override // defpackage.tb6
    public wb6 build() {
        return new wb6(new sb6(((ContentInfo.Builder) this.b).build()));
    }

    @Override // defpackage.vb6
    public int c() {
        return ((ContentInfo) this.b).getSource();
    }

    @Override // defpackage.vb6
    public ContentInfo d() {
        return (ContentInfo) this.b;
    }

    @Override // defpackage.vb6
    public ClipData e() {
        return ((ContentInfo) this.b).getClip();
    }

    @Override // defpackage.tb6
    public void f(int i) {
        ((ContentInfo.Builder) this.b).setFlags(i);
    }

    public boolean g() {
        return ((Boolean) ((nqw) ((uhl) this.b)).getValue()).booleanValue();
    }

    public void h(a41 a41Var, fiv fivVar, CoroutineContext coroutineContext, Consumer consumer) {
        cil cilVar = new cil(new cyu[16]);
        shj.a0(fivVar.a(), 0, new ux4(1, cilVar, cil.class, "add", "add(Ljava/lang/Object;)Z", 8, (byte) 16));
        Arrays.sort(cilVar.b, 0, cilVar.d, ed5.a(vxr.k, vxr.l));
        int i = cilVar.d;
        cyu cyuVar = (cyu) (i == 0 ? null : cilVar.b[i - 1]);
        if (cyuVar == null) {
            return;
        }
        qug qugVar = cyuVar.c;
        yj5 yj5Var = new yj5(cyuVar.a, qugVar, al6.J(coroutineContext), this, a41Var);
        w4n w4nVar = cyuVar.d;
        zis zisVarA = szr.t(w4nVar).A(w4nVar, true);
        long jF = qugVar.f();
        ScrollCaptureTarget scrollCaptureTarget = new ScrollCaptureTarget(a41Var, o41.a0(gn1.T(zisVarA)), new Point((int) (jF >> 32), (int) (jF & 4294967295L)), yj5Var);
        scrollCaptureTarget.setScrollBounds(o41.a0(qugVar));
        consumer.accept(scrollCaptureTarget);
    }

    public void i(LogSessionId logSessionId) {
        ln1.F(((LogSessionId) this.b).equals(LogSessionId.LOG_SESSION_ID_NONE));
        this.b = logSessionId;
    }

    @Override // defpackage.tb6
    public void setExtras(Bundle bundle) {
        ((ContentInfo.Builder) this.b).setExtras(bundle);
    }

    public String toString() {
        switch (this.a) {
            case 1:
                return "ContentInfoCompat{" + ((ContentInfo) this.b) + "}";
            default:
                return super.toString();
        }
    }

    public sb6(ContentInfo contentInfo) {
        this.a = (byte) 1;
        contentInfo.getClass();
        this.b = contentInfo;
    }

    public sb6(ClipData clipData, int i) {
        this.a = (byte) 0;
        this.b = r41.f(clipData, i);
    }
}
