package defpackage;

import com.google.android.filament.Engine;
import com.google.android.filament.utils.IBLPrefilterContext;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class f6g {
    public final v2y a;
    public final v2y b;
    public final v2y c;

    public f6g(Engine engine) {
        engine.getClass();
        final byte b = 0;
        this.a = myh.b(new d6g(engine, (byte) 0));
        this.b = myh.b(new Function0(this) { // from class: e6g
            public final /* synthetic */ f6g c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                byte b2 = b;
                f6g f6gVar = this.c;
                switch (b2) {
                    case 0:
                        return new IBLPrefilterContext.EquirectangularToCubemap((IBLPrefilterContext) f6gVar.a.getValue());
                    default:
                        return new IBLPrefilterContext.SpecularFilter((IBLPrefilterContext) f6gVar.a.getValue());
                }
            }
        });
        final byte b2 = 1;
        this.c = myh.b(new Function0(this) { // from class: e6g
            public final /* synthetic */ f6g c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                byte b3 = b2;
                f6g f6gVar = this.c;
                switch (b3) {
                    case 0:
                        return new IBLPrefilterContext.EquirectangularToCubemap((IBLPrefilterContext) f6gVar.a.getValue());
                    default:
                        return new IBLPrefilterContext.SpecularFilter((IBLPrefilterContext) f6gVar.a.getValue());
                }
            }
        });
    }
}
