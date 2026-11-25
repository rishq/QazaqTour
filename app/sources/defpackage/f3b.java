package defpackage;

import java.util.List;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class f3b implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ els c;

    public /* synthetic */ f3b(els elsVar, byte b) {
        this.b = b;
        this.c = elsVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = this.b;
        els elsVar = this.c;
        switch (b) {
            case 0:
                i3b i3bVar = (i3b) obj;
                i3bVar.getClass();
                elsVar.b = i3bVar;
                return Unit.a;
            case 1:
                ((gj9) obj).getClass();
                return new epj(elsVar, (byte) 1);
            case 2:
                fr00 fr00Var = (fr00) obj;
                fr00Var.getClass();
                zzh zzhVar = ((ir00) fr00Var).p;
                List listL = (List) elsVar.b;
                if (listL != null) {
                    listL.add(zzhVar);
                } else {
                    listL = iz4.l(zzhVar);
                }
                elsVar.b = listL;
                return er00.SkipSubtreeAndContinueTraversal;
            case 3:
                ((gj9) obj).getClass();
                return new epj(elsVar, (byte) 2);
            case 4:
                k9h k9hVar = (k9h) obj;
                k9hVar.getClass();
                elsVar.b = k9hVar;
                return Unit.a;
            default:
                Integer num = (Integer) obj;
                num.getClass();
                return Boolean.valueOf(((Set) elsVar.b).contains(num));
        }
    }
}
