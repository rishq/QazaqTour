package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class s5l implements Function0 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ d6l c;
    public final /* synthetic */ to6 d;

    public /* synthetic */ s5l(d6l d6lVar, to6 to6Var, byte b) {
        this.b = b;
        this.c = d6lVar;
        this.d = to6Var;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.b;
        to6 to6Var = this.d;
        d6l d6lVar = this.c;
        switch (b) {
            case 0:
                if (((Boolean) d6lVar.b.d.invoke(e6l.Hidden)).booleanValue()) {
                    ln1.f0(to6Var, null, null, new a6l(d6lVar, null, (byte) 0), 3);
                }
                return Unit.a;
            case 1:
                if (((Boolean) d6lVar.b.d.invoke(e6l.Hidden)).booleanValue()) {
                    ln1.f0(to6Var, null, null, new a6l(d6lVar, null, (byte) 1), 3);
                }
                return Boolean.TRUE;
            case 2:
                if (((Boolean) d6lVar.b.d.invoke(e6l.Expanded)).booleanValue()) {
                    ln1.f0(to6Var, null, null, new a6l(d6lVar, null, (byte) 2), 3);
                }
                return Boolean.TRUE;
            default:
                if (((Boolean) d6lVar.b.d.invoke(e6l.HalfExpanded)).booleanValue()) {
                    ln1.f0(to6Var, null, null, new a6l(d6lVar, null, (byte) 3), 3);
                }
                return Boolean.TRUE;
        }
    }
}
