package defpackage;

import android.content.Context;
import android.net.Uri;
import ch.qos.logback.classic.Level;
import io.netty.handler.codec.http.HttpHeaders;
import java.lang.ref.WeakReference;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class arh {
    public final p3a a;

    public arh(p3a p3aVar) {
        this.a = p3aVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(WeakReference weakReference, yk6 yk6Var) {
        zqh zqhVar;
        Context context;
        String strF;
        if (yk6Var instanceof zqh) {
            zqhVar = (zqh) yk6Var;
            int i = zqhVar.k;
            if ((i & Level.ALL_INT) != 0) {
                zqhVar.k = i - Level.ALL_INT;
            } else {
                zqhVar = new zqh(this, yk6Var);
            }
        } else {
            zqhVar = new zqh(this, yk6Var);
        }
        Object objA = zqhVar.i;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = zqhVar.k;
        String str = null;
        if (i2 == 0) {
            hzg.W(objA);
            Context context2 = (Context) weakReference.get();
            if (context2 == null) {
                ect ectVar = gct.c;
                return new fct(new Exception() { // from class: com.qazaqtour.settings.emailprefs.LaunchEmailPrefsUseCase$EmailPreferencesNotLaunchedException
                });
            }
            zqhVar.h = context2;
            zqhVar.k = 1;
            objA = this.a.a(zqhVar);
            if (objA == vo6Var) {
                return vo6Var;
            }
            context = context2;
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            context = zqhVar.h;
            hzg.W(objA);
        }
        kbt kbtVar = ((lbt) objA).a;
        int i3 = kbtVar.e;
        if (i3 != 307 && i3 != 308) {
            switch (i3) {
                case 300:
                case 301:
                case 302:
                case 303:
                    break;
                default:
                    kbtVar = null;
                    break;
            }
        }
        if (kbtVar != null && (strF = kbtVar.g.f(HttpHeaders.Names.LOCATION)) != null) {
            str = strF;
        }
        if (str == null) {
            ect ectVar2 = gct.c;
            return new fct(new Exception() { // from class: com.qazaqtour.settings.emailprefs.LaunchEmailPrefsUseCase$EmailPreferencesNotLaunchedException
            });
        }
        Uri uri = Uri.parse(str);
        uri.getClass();
        o0n o0nVar = new o0n();
        o0nVar.e(false);
        o0nVar.f();
        o0nVar.d(2);
        o0nVar.a().w(context, uri);
        ect ectVar3 = gct.c;
        return Unit.a;
    }
}
