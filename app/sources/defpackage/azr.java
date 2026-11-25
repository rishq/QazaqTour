package defpackage;

import android.widget.Toast;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class azr extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public final /* synthetic */ fzr i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ azr(fzr fzrVar, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.i = fzrVar;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        fzr fzrVar = this.i;
        switch (b) {
            case 0:
                return new azr(fzrVar, continuation, (byte) 0);
            case 1:
                return new azr(fzrVar, continuation, (byte) 1);
            case 2:
                return new azr(fzrVar, continuation, (byte) 2);
            default:
                return new azr(fzrVar, continuation, (byte) 3);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        to6 to6Var = (to6) obj;
        Continuation continuation = (Continuation) obj2;
        switch (this.h) {
            case 0:
                break;
            case 1:
                break;
            case 2:
                break;
        }
        return ((azr) create(to6Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        byte b = this.h;
        fzr fzrVar = this.i;
        switch (b) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                Toast.makeText(fzrVar.f, "Downloading gpx", 0).show();
                break;
            case 1:
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                Toast.makeText(fzrVar.f, "Download failed", 0).show();
                break;
            case 2:
                vo6 vo6Var3 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                Toast.makeText(fzrVar.f, "Download complete.", 0).show();
                break;
            default:
                vo6 vo6Var4 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                Toast.makeText(fzrVar.f, "GPX file recorded. Open the Navigator Toolbox to save it!", 1).show();
                break;
        }
        return Unit.a;
    }
}
