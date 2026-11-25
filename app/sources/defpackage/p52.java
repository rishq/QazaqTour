package defpackage;

import java.util.List;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public class p52 extends z66 {
    public final Function1 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p52(List list, Function1 function1) {
        super(list);
        list.getClass();
        this.b = function1;
    }

    @Override // defpackage.z66
    public final vmh a(z9l z9lVar) {
        z9lVar.getClass();
        vmh vmhVar = (vmh) this.b.invoke(z9lVar);
        if (!zkh.z(vmhVar) && !zkh.G(vmhVar) && !zkh.C(vmhVar, j2x.W.a) && !zkh.C(vmhVar, j2x.X.a) && !zkh.C(vmhVar, j2x.Y.a)) {
            zkh.C(vmhVar, j2x.Z.a);
        }
        return vmhVar;
    }
}
