package defpackage;

import com.google.android.filament.Engine;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public abstract class v1t extends l4n {
    @Override // defpackage.l4n
    public final void a() {
        super.a();
        int i = this.c;
        Engine engine = this.b;
        engine.getClass();
        try {
            ect ectVar = gct.c;
            engine.getRenderableManager().destroy(i);
            Unit unit = Unit.a;
        } catch (Throwable unused) {
            ect ectVar2 = gct.c;
        }
    }
}
