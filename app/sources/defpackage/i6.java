package defpackage;

import java.io.IOException;
import java.util.Collections;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class i6 implements Function0 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;
    public final Object d;

    public /* synthetic */ i6(Object obj, Object obj2, byte b) {
        this.b = b;
        this.c = obj;
        this.d = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v15 */
    /* JADX WARN: Type inference failed for: r7v16 */
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() throws Throwable {
        byte b = this.b;
        byte b2 = 1;
        Object obj = this.d;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                return new j6((k6) obj2, (fcj) obj);
            case 1:
                t210.c.getClass();
                t210 t210Var = t210.d;
                y210 y210VarF = ((k6) obj2).f();
                List list = Collections.EMPTY_LIST;
                e6 e6Var = new e6(this, b2);
                vbj vbjVar = fcj.e;
                vbjVar.getClass();
                return isg.a0(new s1i(vbjVar, e6Var), t210Var, y210VarF, list, false);
            default:
                v3g v3gVar = (v3g) obj2;
                y3g y3gVar = (y3g) obj;
                eta etaVar = eta.INTERNAL_ERROR;
                IOException iOException = null;
                try {
                    try {
                        try {
                            if (!y3gVar.a(true, this)) {
                                throw new IOException("Required SETTINGS preface not received");
                            }
                            do {
                                try {
                                } catch (Throwable th) {
                                    th = th;
                                }
                            } while (y3gVar.a(false, this));
                            eta etaVar2 = eta.NO_ERROR;
                            try {
                                etaVar = eta.CANCEL;
                                v3gVar.a(etaVar2, etaVar, null);
                                this = etaVar2;
                            } catch (IOException e) {
                                iOException = e;
                                eta etaVar3 = eta.PROTOCOL_ERROR;
                                v3gVar.a(etaVar3, etaVar3, iOException);
                                this = etaVar3;
                            }
                            ua20.d(y3gVar);
                            return Unit.a;
                        } catch (IOException e2) {
                            iOException = e2;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                    }
                    this = etaVar;
                } catch (Throwable th3) {
                    th = th3;
                }
                v3gVar.a(this, etaVar, iOException);
                ua20.d(y3gVar);
                throw th;
        }
    }
}
