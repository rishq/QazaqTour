package defpackage;

import android.os.Trace;
import java.util.List;
import java.util.Map;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class x83 implements Runnable {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;

    public /* synthetic */ x83(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, byte b) {
        this.b = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
        this.g = obj5;
        this.h = obj6;
    }

    @Override // java.lang.Runnable
    public final void run() {
        shl shlVarC;
        byte b = this.b;
        Object obj = this.h;
        Object obj2 = this.g;
        Object obj3 = this.f;
        Object obj4 = this.e;
        Object obj5 = this.d;
        Object obj6 = this.c;
        switch (b) {
            case 0:
                ioy ioyVar = (ioy) obj6;
                huh huhVar = (huh) obj5;
                List list = (List) obj4;
                vf1 vf1Var = (vf1) obj3;
                j39 j39Var = (j39) obj2;
                fqd fqdVar = (fqd) obj;
                Trace.beginSection("BackgroundTextMeasurement");
                try {
                    wpw wpwVarH = cqw.h();
                    shl shlVar = wpwVarH instanceof shl ? (shl) wpwVarH : null;
                    if (shlVar == null || (shlVarC = shlVar.C(null, null)) == null) {
                        throw new IllegalStateException("Cannot create a mutable snapshot of an read-only snapshot");
                    }
                    try {
                        wpw wpwVarJ = shlVarC.j();
                        try {
                            ioy ioyVarE = koy.e(ioyVar, huhVar);
                            if (list == null) {
                                list = y9a.b;
                            }
                            g7 g7Var = new g7(vf1Var, ioyVarE, list, j39Var, fqdVar);
                            g7Var.c();
                            g7Var.d();
                            Unit unit = Unit.a;
                            wpw.q(wpwVarJ);
                            shlVarC.w().A();
                            shlVarC.c();
                            Trace.endSection();
                            return;
                        } catch (Throwable th) {
                            wpw.q(wpwVarJ);
                            throw th;
                        }
                    } catch (Throwable th2) {
                        try {
                            throw th2;
                        } catch (Throwable th3) {
                            shlVarC.c();
                            throw th3;
                        }
                    }
                } catch (Throwable th4) {
                    Trace.endSection();
                    throw th4;
                }
            default:
                ((zt9) obj6).e((k34) obj5, (k34) obj4, (otx) obj3, (otx) obj2, (Map.Entry) obj);
                return;
        }
    }
}
