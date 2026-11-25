package defpackage;

import java.io.File;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class h1t extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public final /* synthetic */ File i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ h1t(File file, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.i = file;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        File file = this.i;
        switch (b) {
            case 0:
                return new h1t(file, continuation, (byte) 0);
            default:
                return new h1t(file, continuation, (byte) 1);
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
        return ((h1t) create(to6Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        byte b = this.h;
        File file = this.i;
        switch (b) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                file.delete();
                y.e("RemoveMemoriesUseCase", "Deleted " + file + ". Exceeds eviction cutoff time");
                break;
            default:
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                try {
                    if (file.exists()) {
                        file.delete();
                        y.e("ShareMemoriesViewModel", "Deleted file " + file);
                    }
                } catch (Exception e) {
                    y.b("ShareMemoriesViewModel", "Failed to delete " + file, e);
                }
                break;
        }
        return Unit.a;
    }
}
