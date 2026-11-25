package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class scm implements add {
    public final /* synthetic */ byte b;
    public final /* synthetic */ aum c;

    public /* synthetic */ scm(aum aumVar, byte b) {
        this.b = b;
        this.c = aumVar;
    }

    @Override // defpackage.add
    public final Object emit(Object obj, Continuation continuation) {
        byte b = this.b;
        aum aumVar = this.c;
        switch (b) {
            case 0:
                aumVar.R(u010.b);
                break;
            case 1:
                ((Boolean) obj).booleanValue();
                aumVar.R(s3m.b);
                aumVar.R(wyt.b);
                break;
            case 2:
                aumVar.R(zby.b);
                break;
            case 3:
                if (((f7w) obj) == f7w.Expanded) {
                    aumVar.R(hn5.b);
                }
                break;
            default:
                a4u a4uVar = (a4u) obj;
                aumVar.R(new rkm(a4uVar));
                aumVar.R(new q3u(a4uVar.b()));
                break;
        }
        return Unit.a;
    }
}
