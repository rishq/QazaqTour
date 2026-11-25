package defpackage;

import android.content.Context;
import java.util.concurrent.Callable;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class out implements mut {
    public final Context a;
    public final xs5 b;
    public final aih c;
    public final vy2 d;
    public Future e;

    public out(Context context, xs5 xs5Var, aih aihVar, vy2 vy2Var) {
        Future futureSubmit;
        ScheduledExecutorService scheduledExecutorService = vy2Var.a;
        context.getClass();
        xs5Var.getClass();
        aihVar.getClass();
        this.a = context;
        this.b = xs5Var;
        this.c = aihVar;
        this.d = vy2Var;
        if (((zs5) xs5Var).y == mo1.REACT_NATIVE) {
            final byte b = 0;
            futureSubmit = scheduledExecutorService.submit(new Callable(this) { // from class: nut
                public final /* synthetic */ out c;

                {
                    this.c = this;
                }

                @Override // java.util.concurrent.Callable
                public final Object call() {
                    byte b2 = b;
                    out outVar = this.c;
                    switch (b2) {
                        case 0:
                            aih aihVar2 = outVar.c;
                            String strE = ((t4w) aihVar2).e("io.embrace.jsbundle.url");
                            String strE2 = ((t4w) aihVar2).e("io.embrace.jsbundle.id");
                            return (strE == null || strE.length() == 0 || strE2 == null || strE2.length() == 0) ? d3j.y(outVar.a, strE, (String) ((zs5) outVar.b).f.f) : strE2;
                        default:
                            return (String) ((zs5) outVar.b).f.b;
                    }
                }
            });
            futureSubmit.getClass();
        } else {
            final byte b2 = 1;
            futureSubmit = scheduledExecutorService.submit(new Callable(this) { // from class: nut
                public final /* synthetic */ out c;

                {
                    this.c = this;
                }

                @Override // java.util.concurrent.Callable
                public final Object call() {
                    byte b3 = b2;
                    out outVar = this.c;
                    switch (b3) {
                        case 0:
                            aih aihVar2 = outVar.c;
                            String strE = ((t4w) aihVar2).e("io.embrace.jsbundle.url");
                            String strE2 = ((t4w) aihVar2).e("io.embrace.jsbundle.id");
                            return (strE == null || strE.length() == 0 || strE2 == null || strE2.length() == 0) ? d3j.y(outVar.a, strE, (String) ((zs5) outVar.b).f.f) : strE2;
                        default:
                            return (String) ((zs5) outVar.b).f.b;
                    }
                }
            });
            futureSubmit.getClass();
        }
        this.e = futureSubmit;
    }
}
