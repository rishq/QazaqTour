package defpackage;

import com.google.android.filament.Engine;
import com.google.android.filament.Renderer;
import com.google.android.filament.Scene;
import com.google.android.filament.utils.IBLPrefilterContext;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class d6g implements Function0 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Engine c;

    public /* synthetic */ d6g(Engine engine, byte b) {
        this.b = b;
        this.c = engine;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.b;
        Engine engine = this.c;
        switch (b) {
            case 0:
                return new IBLPrefilterContext(engine);
            case 1:
                vbd vbdVar = ivu.K;
                return evu.d(engine);
            case 2:
                vbd vbdVar2 = ivu.K;
                Scene sceneCreateScene = engine.createScene();
                sceneCreateScene.getClass();
                return sceneCreateScene;
            default:
                vbd vbdVar3 = ivu.K;
                Renderer rendererCreateRenderer = engine.createRenderer();
                rendererCreateRenderer.getClass();
                return rendererCreateRenderer;
        }
    }
}
