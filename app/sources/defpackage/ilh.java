package defpackage;

import ch.qos.logback.core.CoreConstants;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import kotlin.KotlinNullPointerException;
import retrofit2.HttpException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class ilh implements iw3, hnk, OnCompleteListener {
    public final /* synthetic */ byte b;
    public final /* synthetic */ d74 c;

    public /* synthetic */ ilh(d74 d74Var, byte b) {
        this.b = b;
        this.c = d74Var;
    }

    @Override // defpackage.hnk
    public void a() {
        ect ectVar = gct.c;
        this.c.resumeWith(null);
    }

    @Override // defpackage.hnk, defpackage.hfw
    public void c(cj9 cj9Var) {
        this.c.i(new vz(cj9Var, (byte) 25));
    }

    @Override // defpackage.iw3
    public void d(wv3 wv3Var, lbt lbtVar) {
        byte b = this.b;
        d74 d74Var = this.c;
        switch (b) {
            case 0:
                if (!lbtVar.a.b()) {
                    ect ectVar = gct.c;
                    d74Var.resumeWith(new fct(new HttpException(lbtVar)));
                } else {
                    Object obj = lbtVar.b;
                    if (obj != null) {
                        ect ectVar2 = gct.c;
                        d74Var.resumeWith(obj);
                    } else {
                        Object objCast = x0h.class.cast(wv3Var.e0().e.get(x0h.class));
                        objCast.getClass();
                        x0h x0hVar = (x0h) objCast;
                        KotlinNullPointerException kotlinNullPointerException = new KotlinNullPointerException("Response from " + x0hVar.a.getName() + CoreConstants.DOT + x0hVar.c.getName() + " was null but response body type was declared as non-null");
                        ect ectVar3 = gct.c;
                        d74Var.resumeWith(new fct(kotlinNullPointerException));
                    }
                }
                break;
            default:
                ect ectVar4 = gct.c;
                d74Var.resumeWith(lbtVar);
                break;
        }
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public void onComplete(Task task) {
        Exception exception = task.getException();
        d74 d74Var = this.c;
        if (exception != null) {
            ect ectVar = gct.c;
            d74Var.resumeWith(new fct(exception));
        } else if (task.isCanceled()) {
            d74Var.cancel(null);
        } else {
            ect ectVar2 = gct.c;
            d74Var.resumeWith(task.getResult());
        }
    }

    @Override // defpackage.hnk, defpackage.hfw
    public void onError(Throwable th) {
        ect ectVar = gct.c;
        this.c.resumeWith(hzg.p(th));
    }

    @Override // defpackage.hnk, defpackage.hfw
    public void onSuccess(Object obj) {
        ect ectVar = gct.c;
        this.c.resumeWith(obj);
    }

    @Override // defpackage.iw3
    public void u(wv3 wv3Var, Throwable th) {
        byte b = this.b;
        d74 d74Var = this.c;
        switch (b) {
            case 0:
                ect ectVar = gct.c;
                d74Var.resumeWith(new fct(th));
                break;
            default:
                ect ectVar2 = gct.c;
                d74Var.resumeWith(new fct(th));
                break;
        }
    }
}
