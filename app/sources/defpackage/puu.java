package defpackage;

import android.content.Context;
import com.google.android.filament.Engine;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class puu implements Function0 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Engine c;
    public final /* synthetic */ Context d;

    public /* synthetic */ puu(Engine engine, Context context, byte b) {
        this.b = b;
        this.c = engine;
        this.d = context;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.b;
        Context context = this.d;
        Engine engine = this.c;
        switch (b) {
            case 0:
                vbd vbdVar = ivu.K;
                engine.getClass();
                context.getClass();
                return new wlk(engine, context);
            case 1:
                vbd vbdVar2 = ivu.K;
                engine.getClass();
                context.getClass();
                return new t6l(engine, context);
            default:
                vbd vbdVar3 = ivu.K;
                engine.getClass();
                context.getClass();
                return new ssa(engine, context);
        }
    }
}
