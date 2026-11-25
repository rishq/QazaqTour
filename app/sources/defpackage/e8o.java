package defpackage;

import android.content.Context;
import java.io.File;
import java.io.IOException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class e8o extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public final /* synthetic */ g8o i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ e8o(g8o g8oVar, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.i = g8oVar;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        g8o g8oVar = this.i;
        switch (b) {
            case 0:
                return new e8o(g8oVar, continuation, (byte) 0);
            default:
                return new e8o(g8oVar, continuation, (byte) 1);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        to6 to6Var = (to6) obj;
        Continuation continuation = (Continuation) obj2;
        switch (this.h) {
            case 0:
                break;
        }
        return ((e8o) create(to6Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        File file;
        switch (this.h) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                g8o g8oVar = this.i;
                Context context = g8oVar.a;
                tbw tbwVar = new tbw(new File(context.getCacheDir(), "exo"), new m2i(), new z1x(context.getApplicationContext(), "exoplayer_internal.db", null, 1));
                g8oVar.d = tbwVar;
                return tbwVar;
            default:
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                y.a("EducationVideoCache", "Releasing cache");
                tbw tbwVar2 = this.i.d;
                if (tbwVar2 != null) {
                    synchronized (tbwVar2) {
                        if (!tbwVar2.i) {
                            tbwVar2.e.clear();
                            tbwVar2.k();
                            try {
                                try {
                                    tbwVar2.c.I();
                                    file = tbwVar2.a;
                                } catch (IOException e) {
                                    sm30.u("SimpleCache", "Storing index file failed", e);
                                    file = tbwVar2.a;
                                }
                                tbw.n(file);
                                tbwVar2.i = true;
                            } catch (Throwable th) {
                                tbw.n(tbwVar2.a);
                                tbwVar2.i = true;
                                throw th;
                            }
                        }
                    }
                }
                g8o g8oVar2 = this.i;
                g8oVar2.e = null;
                g8oVar2.d = null;
                return Unit.a;
        }
    }
}
