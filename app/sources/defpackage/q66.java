package defpackage;

import android.app.Application;
import io.netty.handler.codec.http.HttpConstants;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.concurrent.TimeoutException;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class q66 implements w5b {
    public final m930 a;
    public final dr5 b;

    public q66(Application application, m930 m930Var) {
        application.getClass();
        this.a = m930Var;
        this.b = new dr5(application, (byte) 3);
    }

    public final v5b a() {
        String str;
        Object kcjVar;
        m930 m930Var = this.a;
        fzq fzqVar = new fzq(HttpConstants.CR);
        y31 y31Var = new y31(fzqVar, (byte) 4);
        synchronized (m930Var.d) {
            ((LinkedHashSet) m930Var.e).add(y31Var);
        }
        kag kagVarH = m930Var.h();
        String str2 = kagVarH.b;
        if ((str2 == null || StringsKt.T(str2)) && ((str = kagVarH.a) == null || StringsKt.T(str))) {
            synchronized (fzqVar.c) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                long jCurrentTimeMillis2 = jCurrentTimeMillis;
                while (jCurrentTimeMillis2 - jCurrentTimeMillis < 10000 && ((mcj) fzqVar.d) == null) {
                    try {
                        fzqVar.c.wait(10000L);
                        jCurrentTimeMillis2 = System.currentTimeMillis();
                    } catch (InterruptedException e) {
                        fzqVar.d = new kcj(e);
                    }
                }
                kcjVar = (mcj) fzqVar.d;
                if (kcjVar == null) {
                    kcjVar = new kcj(new TimeoutException("Lock timed out waiting 10000 ms for notify."));
                }
            }
            if (kcjVar instanceof lcj) {
                kagVarH = (kag) ((lcj) kcjVar).l0();
            } else {
                if (!(kcjVar instanceof kcj)) {
                    k530.a();
                    return null;
                }
                if (((kcj) kcjVar).l0() instanceof TimeoutException) {
                    throw new TimeoutException("Timed out waiting for Amplitude Analytics SDK to initialize. You should ensure that the analytics SDK is initialized prior to calling fetch().");
                }
                kagVarH = new kag((String) null, (String) null, 7);
            }
        }
        synchronized (m930Var.d) {
            ((LinkedHashSet) m930Var.e).remove(y31Var);
        }
        u5b u5bVarA = this.b.getUser().a();
        u5bVarA.a = kagVarH.a;
        u5bVarA.b = kagVarH.b;
        Map map = kagVarH.c;
        u5bVarA.p = map != null ? new LinkedHashMap(map) : null;
        return u5bVarA.a();
    }

    @Override // defpackage.w5b
    public final v5b getUser() {
        kag kagVarH = this.a.h();
        u5b u5bVarA = this.b.getUser().a();
        u5bVarA.a = kagVarH.a;
        u5bVarA.b = kagVarH.b;
        Map map = kagVarH.c;
        u5bVarA.p = map != null ? new LinkedHashMap(map) : null;
        return u5bVarA.a();
    }
}
